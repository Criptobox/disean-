package com.example.ai.router

/**
 * Registro de proveedores del router multi-proveedor de TallerUI.
 *
 * Solo datos: ningun proveedor lleva clave, token ni secreto aqui ni en
 * `api/v1/providers.json`. Las claves las introduce cada usuario en Ajustes
 * y se guardan cifradas en el telefono ([RouterKeyStore]).
 *
 * Idea adaptada de FreeLLMAPI (varios proveedores gratuitos detras de una
 * sola interfaz con cadena de fallback): aqui el router vive dentro de la
 * app y llama por HTTP a los proveedores compatibles con la API de OpenAI;
 * Gemini sigue funcionando a traves del Firebase AI ya configurado.
 */
data class ProviderDefinition(
    val id: String,
    val name: String,
    val baseUrl: String,
    val openAiCompatible: Boolean,
    val freeTierNote: String,
    val models: List<String>,
    val needsUserKey: Boolean,
)

/** Un paso de la cadena de fallback: proveedor + modelo concreto. */
data class ChainEntry(val providerId: String, val model: String) {
    override fun toString(): String = "$providerId:$model"

    companion object {
        fun parse(raw: String): ChainEntry? {
            val parts = raw.split(":")
            if (parts.size != 2) return null
            val providerId = parts[0].trim()
            val model = parts[1].trim()
            if (providerId.isEmpty() || model.isEmpty()) return null
            return ChainEntry(providerId, model)
        }
    }
}

object ProviderRegistry {
    val GEMINI = ProviderDefinition(
        id = "gemini",
        name = "Gemini (Google AI Studio)",
        baseUrl = "https://generativelanguage.googleapis.com/v1beta",
        openAiCompatible = false,
        freeTierNote = "Proveedor por defecto. Funciona con el Firebase AI ya configurado en la app; no pide clave al usuario.",
        models = listOf("gemini-3.8-flash"),
        needsUserKey = false,
    )
    val GROQ = ProviderDefinition(
        id = "groq",
        name = "Groq",
        baseUrl = "https://api.groq.com/openai/v1",
        openAiCompatible = true,
        freeTierNote = "Capa gratuita con limites por minuto y por dia; modelos Llama muy rapidos.",
        models = listOf("llama-3.3-70b-versatile", "llama-3.1-8b-instant"),
        needsUserKey = true,
    )
    val CEREBRAS = ProviderDefinition(
        id = "cerebras",
        name = "Cerebras",
        baseUrl = "https://api.cerebras.ai/v1",
        openAiCompatible = true,
        freeTierNote = "Capa gratuita con limites por minuto y por dia; inferencia muy rapida.",
        models = listOf("llama-3.3-70b", "llama3.1-8b"),
        needsUserKey = true,
    )
    val MISTRAL = ProviderDefinition(
        id = "mistral",
        name = "Mistral",
        baseUrl = "https://api.mistral.ai/v1",
        openAiCompatible = true,
        freeTierNote = "Capa gratuita de La Plateforme con limites de peticiones; requiere clave propia.",
        models = listOf("mistral-small-latest", "mistral-large-latest"),
        needsUserKey = true,
    )
    val GLM = ProviderDefinition(
        id = "glm",
        name = "GLM (Zhipu AI)",
        baseUrl = "https://open.bigmodel.cn/api/paas/v4",
        openAiCompatible = true,
        freeTierNote = "GLM-4-Flash es gratuito; otros modelos GLM tienen creditos gratuitos limitados.",
        models = listOf("glm-4-flash", "glm-4.5-flash"),
        needsUserKey = true,
    )

    val PROVIDERS: List<ProviderDefinition> = listOf(GEMINI, GROQ, CEREBRAS, MISTRAL, GLM)

    /**
     * Cadena de fallback por defecto: primero Gemini (sin clave), y despues
     * los proveedores que el usuario haya configurado en Ajustes, en este orden.
     */
    val DEFAULT_CHAIN: List<ChainEntry> = listOf(
        ChainEntry("gemini", "gemini-3.8-flash"),
        ChainEntry("groq", "llama-3.3-70b-versatile"),
        ChainEntry("cerebras", "llama-3.3-70b"),
        ChainEntry("mistral", "mistral-small-latest"),
        ChainEntry("glm", "glm-4-flash"),
    )

    fun byId(id: String): ProviderDefinition? = PROVIDERS.firstOrNull { it.id == id }

    /**
     * Limpia una cadena guardada: descarta proveedores o modelos desconocidos
     * y, si no queda nada valido, devuelve la cadena por defecto.
     */
    fun sanitizeChain(chain: List<ChainEntry>): List<ChainEntry> {
        val known = chain.filter { entry ->
            byId(entry.providerId)?.models?.contains(entry.model) == true
        }
        return if (known.isEmpty()) DEFAULT_CHAIN else known
    }
}
