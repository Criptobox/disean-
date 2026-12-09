package com.example.ai.router

/**
 * Registro de proveedores del router multi-proveedor de TallerUI.
 *
 * Solo datos: ningun proveedor lleva clave, token ni secreto aqui ni en
 * `api/v1/providers.json`. Las claves las introduce cada usuario en Ajustes
 * y se guardan cifradas en el telefono ([RouterKeyStore]).
 * Idea adaptada de FreeLLMAPI (varios proveedores gratuitos detras de una
 * sola interfaz con cadena de fallback): aqui el router vive dentro de la
 * app y llama por HTTP a los proveedores compatibles con la API de OpenAI;
 * Gemini sigue funcionando a traves del Firebase AI ya configurado.
 *
 * La pantalla Claves muestra estos datos: descripcion, pagina para obtener
 * la clave ([ProviderDefinition.keyUrl]), catalogo y documentacion, y el
 * prefijo de la clave cuando el proveedor lo tiene (por ejemplo `nvapi-`).
 * Ningun proveedor es local: todos se consultan por red, en directo
 * ([ProviderDefinition.isLocal] queda en false hasta que exista uno).
 */
data class ProviderDefinition(
    val id: String,
    val name: String,
    val baseUrl: String,
    val openAiCompatible: Boolean,
    val freeTierNote: String,
    val models: List<String>,
    val needsUserKey: Boolean,
    val description: String = "",
    val keyUrl: String = "",
    val docsUrl: String = "",
    val catalogUrl: String = "",
    val keyPrefix: String = "",
    val isLocal: Boolean = false,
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
    val providers: List<ProviderDefinition> = listOf(
        ProviderDefinition(
            id = "gemini",
            name = "Gemini (Firebase)",
            baseUrl = "",
            openAiCompatible = false,
            freeTierNote = "Gratis con tu proyecto Firebase",
            models = listOf("gemini-2.5-flash", "gemini-2.5-flash-lite", "gemini-2.0-flash"),
            needsUserKey = false,
            description = "Gemini a traves del Firebase AI Logic ya configurado, sin clave propia.",
            docsUrl = "https://ai.google.dev/gemini-api/docs",
            catalogUrl = "https://ai.google.dev/gemini-api/docs/models",
        ),
        ProviderDefinition(
            id = "groq",
            name = "Groq",
            baseUrl = "https://api.groq.com/openai/v1",
            openAiCompatible = true,
            freeTierNote = "Tier gratis: 14.400 req/dia en el plan Free",
            models = listOf("llama-3.3-70b-versatile", "openai/gpt-oss-120b", "openai/gpt-oss-20b", "llama-3.1-8b-instant", "qwen/qwen3-32b"),
            needsUserKey = true,
            description = "Inferencias muy rapidas con modelos abiertos.",
            keyUrl = "https://console.groq.com/keys",
            docsUrl = "https://console.groq.com/docs",
            catalogUrl = "https://console.groq.com/docs/models",
            keyPrefix = "gsk_",
        ),
        ProviderDefinition(
            id = "cerebras",
            name = "Cerebras",
            baseUrl = "https://api.cerebras.ai/v1",
            openAiCompatible = true,
            freeTierNote = "Tier gratis: 1M tokens/dia",
            models = listOf("llama-3.3-70b", "gpt-oss-120b", "qwen-3-32b", "llama3.1-8b"),
            needsUserKey = true,
            description = "Inferencias rapidas en hardware Cerebras.",
            keyUrl = "https://cloud.cerebras.ai/",
            docsUrl = "https://inference-docs.cerebras.ai/",
            catalogUrl = "https://inference-docs.cerebras.ai/models",
            keyPrefix = "csk-",
        ),
        ProviderDefinition(
            id = "mistral",
            name = "Mistral",
            baseUrl = "https://api.mistral.ai/v1",
            openAiCompatible = true,
            freeTierNote = "Gratis: 1 EUR de creditos de prueba",
            models = listOf("mistral-small-latest", "mistral-medium-latest", "mistral-large-latest", "devstral-small-latest", "magistral-small-latest"),
            needsUserKey = true,
            description = "Modelos de Mistral AI, incluida la familia Magistral.",
            keyUrl = "https://console.mistral.ai/api-keys",
            docsUrl = "https://docs.mistral.ai/",
            catalogUrl = "https://docs.mistral.ai/getting-started/models/",
        ),
        ProviderDefinition(
            id = "glm",
            name = "GLM (Zhipu)",
            baseUrl = "https://open.bigmodel.cn/api/paas/v4",
            openAiCompatible = true,
            freeTierNote = "Gratis: 2000 tokens/dia del modelo gratis",
            models = listOf("glm-4.5-flash", "glm-4.5", "glm-4.5-air", "glm-4.6"),
            needsUserKey = true,
            description = "Modelos GLM de Zhipu AI.",
            keyUrl = "https://open.bigmodel.cn/usercenter/apikeys",
            docsUrl = "https://docs.bigmodel.cn/",
            catalogUrl = "https://docs.bigmodel.cn/api-reference/%E6%A8%A1%E5%9E%8B%E5%88%97%E8%A1%A8",
        ),
        ProviderDefinition(
            id = "nvidia",
            name = "NVIDIA NIM",
            baseUrl = "https://integrate.api.nvidia.com/v1",
            openAiCompatible = true,
            freeTierNote = "Capa gratuita de NVIDIA Build; la clave empieza por nvapi-.",
            models = listOf("moonshotai/kimi-k3", "deepseek-ai/deepseek-r1", "google/gemma-3-27b-it", "meta/llama-3.3-70b-instruct", "nvidia/nemotron-nano-9b-v2"),
            needsUserKey = true,
            description = "Modelos alojados por NVIDIA NIM, compatibles con la API de OpenAI.",
            keyUrl = "https://build.nvidia.com/explore/discover",
            docsUrl = "https://docs.nvidia.com/nim/",
            catalogUrl = "https://build.nvidia.com/explore/discover",
            keyPrefix = "nvapi-",
        ),
        ProviderDefinition(
            id = "kimi",
            name = "Kimi (Moonshot)",
            baseUrl = "https://api.moonshot.ai/v1",
            openAiCompatible = true,
            freeTierNote = "API oficial de Moonshot AI (Kimi).",
            models = listOf("kimi-k2-0905-preview", "kimi-k2-thinking", "kimi-k2.5", "moonshot-v1-8k", "moonshot-v1-32k"),
            needsUserKey = true,
            description = "API oficial de Moonshot AI (Kimi), compatible con la API de OpenAI.",
            keyUrl = "https://platform.moonshot.ai/console/api-keys",
            docsUrl = "https://platform.moonshot.ai/docs",
            catalogUrl = "https://platform.moonshot.ai/docs",
            keyPrefix = "sk-",
        ),
    )

    fun all(): List<ProviderDefinition> = providers

    fun defaultProviders(): List<String> = providers.map { it.id }

    fun providerById(id: String): ProviderDefinition? = providers.firstOrNull { it.id == id }

    fun providerForModel(model: String): ProviderDefinition? = providers.firstOrNull { model in it.models }

    fun providersForSettings(enabled: Set<String>): List<ProviderDefinition> =
        if (enabled.isEmpty()) all() else all().filter { it.id in enabled }
}
