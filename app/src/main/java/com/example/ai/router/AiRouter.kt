package com.example.ai.router

import com.example.model.AgentRole
import kotlinx.coroutines.flow.Flow

/** Estado de un intento dentro de la cadena de fallback. */
enum class AiAttemptStatus {
    SUCCEEDED,
    FAILED,
    SKIPPED_NO_KEY,
    SKIPPED_NO_PROVIDER,
}

/** Un intento del router: que proveedor y modelo se probaron, y que paso. */
data class AiAttempt(
    val providerId: String,
    val model: String,
    val status: AiAttemptStatus,
    val detail: String = "",
)

/**
 * Peticion que un agente le hace al router. `firebaseCall` es la llamada
 * original a Gemini (Firebase AI): el router la usa como primer intento
 * para no cambiar el comportamiento actual. `firebaseStream` es la variante
 * en streaming del agente Desarrollador; si es nula, [AiRouter.stream] se
 * apoya en [AiRouter.generate].
 */
data class AiRequest(
    val agentLabel: String,
    val role: AgentRole,
    val prompt: String,
    val systemInstruction: String? = null,
    val priorWorkSummary: String? = null,
    val firebaseCall: (suspend () -> String?)? = null,
    val firebaseStream: (suspend () -> Flow<String>)? = null,
)

/** Respuesta del router: el texto y quien lo contesto de verdad. */
data class AiResponse(
    val text: String,
    val providerId: String,
    val model: String,
    val attempts: List<AiAttempt>,
    val switchedProvider: Boolean,
)

/**
 * Interfaz unica de IA para los 6 agentes de TallerUI. El orquestador ya no
 * llama a un modelo concreto: le pide texto al router y el router recorre
 * la cadena de fallback configurada en Ajustes hasta que un proveedor
 * responde. El primer proveedor sigue siendo Gemini (Firebase AI) cuando
 * el usuario no ha configurado claves, asi que el comportamiento actual
 * no se rompe.
 */
interface AiRouter {
    suspend fun generate(request: AiRequest): AiResponse
    fun stream(request: AiRequest): Flow<String>
}

/**
 * Nota de traspaso de contexto: cuando el modelo cambia a mitad de una
 * ejecucion, el router antepone esta nota a la peticion para que el modelo
 * de relevo sepa en que punto quedo el trabajo y no lo repita desde cero.
 */
object AiHandoff {
    fun note(failedAttempt: AiAttempt?, priorWorkSummary: String?): String = buildString {
        append("[Nota de traspaso del router] ")
        if (failedAttempt != null) {
            append("El proveedor anterior ${failedAttempt.providerId} (modelo ${failedAttempt.model}) no pudo continuar")
            if (failedAttempt.detail.isNotBlank()) append(": ${failedAttempt.detail}")
            append(". ")
        } else {
            append("El proveedor anterior no estaba disponible. ")
        }
        append("Eres el modelo de relevo: continua el trabajo a partir de la peticion siguiente sin repetir lo ya hecho. ")
        if (!priorWorkSummary.isNullOrBlank()) {
            append("Trabajo ya realizado: $priorWorkSummary. ")
        }
        append("Si parte del trabajo ya estaba hecha, aprovechala; si no, empieza desde el principio de la peticion.")
    }

    /**
     * Instruccion de sistema generica para los proveedores de relevo. Los
     * modelos de Firebase llevan su propia instruccion (con su esquema JSON)
     * en su configuracion; los de relevo reciben esta mas la peticion, que
     * ya describe el JSON esperado.
     */
    fun systemInstructionFor(role: AgentRole): String =
        "Eres el agente ${role.title} de TallerUI, un creador de apps Android en el telefono. " +
            "Responde unicamente con el JSON valido que pide la peticion, sin ningun texto fuera del JSON."
}
