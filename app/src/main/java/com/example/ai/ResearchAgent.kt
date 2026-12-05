package com.example.ai

import android.util.Log
import com.example.firebase.FirebaseConfigCheck
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend
import com.google.firebase.ai.type.GoogleSearch
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.Tool
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

/**
 * Agente Investigador: busca en la web **desde el servidor** de Firebase AI.
 *
 * Cómo funciona, que es lo importante: no hay ninguna API key en el teléfono ni
 * ninguna llamada a Google desde el dispositivo. Se le pasa al modelo la herramienta
 * `Tool.googleSearch()` y es Google quien resuelve la búsqueda y devuelve el texto ya
 * destilado con sus fuentes. La app solo ve el resultado final.
 *
 * Qué aporta al diseño, en concreto:
 *  - Tendencias reales del sector en vez de la media del entrenamiento.
 *  - Referencias y cifras que el modelo puede citar (`sources`).
 *  - Convenciones del sector para el tipo de proyecto (precios, jerga, secciones).
 *
 * Qué NO hace, para no vender humo: no lee URLs arbitrarias (eso sería `urlContext`,
 * más lento y más caro) y no navega en la app del usuario. Es una consulta puntual,
 * una sola vez por proyecto, con timeout propio.
 */
class ResearchAgent(
    private val modelName: String = MODEL_NAME
) {

    companion object {
        private const val TAG = "ResearchAgent"
        private const val TIMEOUT_MS = 45_000L
    }

    /** Lo que el Investigador devuelve al pipeline. */
    data class Research(
        val summary: String = "",
        /** Convenciones del sector, en viñetas. */
        val conventions: List<String> = emptyList(),
        /** Referencias con nombre, para que el Diseñador las cite en los textos. */
        val references: List<String> = emptyList(),
        /** Fuentes reales devueltas por la búsqueda. */
        val sources: List<String> = emptyList(),
        val failed: Boolean = false,
        val error: String = ""
    ) {
        val isEmpty: Boolean get() = summary.isBlank() && conventions.isEmpty() && references.isEmpty()

        /** Bloque para inyectar en el prompt del Arquitecto y el Diseñador. */
        fun toPromptBlock(): String {
            if (isEmpty) return ""
            return buildString {
                appendLine("INVESTIGACIÓN DE MERCADO (búsqueda web real, hecha hace un momento):")
                if (summary.isNotBlank()) appendLine("Resumen: $summary")
                if (conventions.isNotEmpty()) {
                    appendLine("Convenciones del sector que el usuario espera encontrar:")
                    conventions.forEach { appendLine("- $it") }
                }
                if (references.isNotEmpty()) {
                    appendLine("Referencias reales para usar en los textos (no inventes otras):")
                    references.forEach { appendLine("- $it") }
                }
                if (sources.isNotEmpty()) {
                    appendLine("Fuentes: ${sources.take(4).joinToString(" · ")}")
                }
            }.trim()
        }

        /**
         * Versión de una sola línea para el log de ejecuciones: resume qué se buscó,
         * cuántas convenciones y fuentes salieron. Nunca lanza.
         */
        fun toPlainSummary(): String = when {
            failed -> "Investigación no disponible: ${error.ifBlank { "sin respuesta" }}"
            isEmpty -> "La búsqueda no devolvió nada útil; el equipo sigue sin ella."
            else -> buildString {
                append("Resumen: ").appendLine(summary.take(400))
                append("Convenciones: ").append(conventions.size)
                append(" · Referencias: ").append(references.size)
                append(" · Fuentes: ").append(sources.size)
                if (sources.isNotEmpty()) {
                    appendLine()
                    append(sources.take(4).joinToString("\n") { "· $it" })
                }
            }
        }
    }

    private val researchModel by lazy {
        FirebaseConfigCheck.requireReady()
        val schema = Schema.obj(
            properties = mapOf(
                "summary" to Schema.string(
                    "Resumen de 2-3 frases sobre el estado actual de ese tipo de producto o web: " +
                        "qué se lleva ahora, qué espera el usuario."
                ),
                "conventions" to Schema.array(
                    Schema.string(),
                    "Entre 4 y 6 convenciones concretas del sector que un buen diseño debe cumplir " +
                        "(secciones típicas, información obligatoria, tono, elementos de confianza)."
                ),
                "references" to Schema.array(
                    Schema.string(),
                    "Entre 3 y 5 referencias reales y verificables (marcas, productos o webs conocidas " +
                        "de ese sector) que sirvan de inspiración. Nombres reales, nada inventado."
                )
            )
        )
        Firebase.ai(backend = GenerativeBackend.agentPlatform()).generativeModel(
            modelName = modelName,
            // La clave: búsqueda en el servidor, sin clave en el dispositivo.
            tools = listOf(Tool.googleSearch()),
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = schema
                temperature = 0.3f
            },
            systemInstruction = content {
                text(
                    "Eres el Agente Investigador de TallerUI. Antes de que el equipo diseñe, " +
                        "averiguas cómo es ese tipo de producto HOY: qué estructura tiene, qué información " +
                        "no puede faltar, qué tono usa y qué referencias existen. Busca en la web antes de " +
                        "responder y no inventes datos: si algo no lo encuentras, no lo pongas. " +
                        "Responde en el idioma configurado."
                )
            }
        )
    }

    /**
     * Ejecuta la investigación. **Nunca lanza**: si falla (sin red, cuota, timeout),
     * devuelve un `Research` con `failed = true` y el pipeline sigue sin ella. Un
     * proyecto sin investigación es peor; un proyecto que no se genera, inaceptable.
     */
    suspend fun investigate(
        userPrompt: String,
        categoryLabel: String,
        language: String
    ): Research {
        val brief = """
            Tipo de proyecto: $categoryLabel
            Petición del usuario: $userPrompt
            Idioma de la respuesta: $language

            Investiga en la web y devuelve el JSON pedido.
        """.trimIndent()

        return try {
            val response = withTimeout(TIMEOUT_MS) {
                researchModel.generateContent(brief)
            }
            val text = response.text
            if (text.isNullOrBlank()) {
                Research(failed = true, error = "La búsqueda devolvió una respuesta vacía.")
            } else {
                val json = JSONObject(text)
                Research(
                    summary = json.optString("summary", ""),
                    conventions = json.optJSONArray("conventions").toStringList(),
                    references = json.optJSONArray("references").toStringList(),
                    sources = extractSources(response)
                )
            }
        } catch (e: TimeoutCancellationException) {
            Log.w(TAG, "Búsqueda agotada", e)
            Research(failed = true, error = "La búsqueda superó los 45 segundos y se omitió.")
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.w(TAG, "Búsqueda fallida", e)
            Research(failed = true, error = e.localizedMessage ?: "La búsqueda falló y se omitió.")
        }
    }

    /**
     * URLs de las fuentes que devolvió el grounding. Puede venir vacío: no todas las
     * respuestas con búsqueda traen metadatos de atribución.
     */
    private fun extractSources(response: com.google.firebase.ai.type.GenerateContentResponse): List<String> =
        runCatching {
            response.candidates
                .firstOrNull()
                ?.groundingMetadata
                ?.groundingChunks
                ?.mapNotNull { it.web?.uri }
                ?.distinct()
                .orEmpty()
        }.getOrDefault(emptyList())

    private fun org.json.JSONArray?.toStringList(): List<String> {
        if (this == null) return emptyList()
        return (0 until length()).mapNotNull { i -> optString(i).takeIf { it.isNotBlank() } }
    }
}
