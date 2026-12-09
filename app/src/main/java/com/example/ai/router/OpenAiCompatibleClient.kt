package com.example.ai.router

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.io.IOException
import java.util.concurrent.TimeUnit

/**
 * Cliente HTTP para proveedores compatibles con la API de OpenAI
 * (`POST {baseUrl}/chat/completions`). Es la via por la que el router
 * habla con Groq, Cerebras, Mistral y GLM.
 *
 * La clave del usuario se envia solo como cabecera `Authorization: Bearer`
 * a ese proveedor y nunca se escribe en logs ni en el repositorio.
 */
class OpenAiCompatibleClient(
    private val httpClient: OkHttpClient = defaultClient(),
) {
    sealed class ChatException(message: String) : IOException(message) {
        /** El proveedor no pudo atender ahora: 429, 5xx o error de red. */
        class Retryable(message: String) : ChatException(message)

        /** Error del cliente (clave invalida, modelo desconocido, peticion mal formada). */
        class Fatal(message: String) : ChatException(message)
    }

    /**
     * Una llamada de chat. Si el proveedor rechaza `response_format` con un
     * 400, se reintenta una vez sin el, porque no todos los modelos de la
     * capa gratuita lo aceptan.
     */
    suspend fun chatCompletion(
        provider: ProviderDefinition,
        model: String,
        apiKey: String,
        systemInstruction: String,
        prompt: String,
    ): String = withContext(Dispatchers.IO) {
        val first = runCatching { callOnce(provider, model, apiKey, systemInstruction, prompt, withJsonFormat = true) }
        first.getOrElse { error ->
            val fatal = error as? ChatException.Fatal
            if (fatal != null && fatal.message.orEmpty().contains("HTTP 400")) {
                callOnce(provider, model, apiKey, systemInstruction, prompt, withJsonFormat = false)
            } else {
                throw error
            }
        }
    }

    private fun callOnce(
        provider: ProviderDefinition,
        model: String,
        apiKey: String,
        systemInstruction: String,
        prompt: String,
        withJsonFormat: Boolean,
    ): String {
        val body = JSONObject().apply {
            put("model", model)
            put("temperature", 0.2)
            put(
                "messages",
                org.json.JSONArray().apply {
                    put(JSONObject().apply { put("role", "system"); put("content", systemInstruction) })
                    put(JSONObject().apply { put("role", "user"); put("content", prompt) })
                },
            )
            if (withJsonFormat) {
                put("response_format", JSONObject().apply { put("type", "json_object") })
            }
        }
        val request = Request.Builder()
            .url("${provider.baseUrl.trimEnd('/')}/chat/completions")
            .header("Authorization", "Bearer $apiKey")
            .header("Accept", "application/json")
            .post(body.toString().toRequestBody("application/json; charset=utf-8".toMediaType()))
            .build()
        httpClient.newCall(request).execute().use { response ->
            val raw = response.body?.string().orEmpty()
            if (!response.isSuccessful) {
                val detail = "HTTP ${response.code} de ${provider.id}".take(200)
                when (response.code) {
                    429 -> throw ChatException.Retryable("$detail: limite de peticiones (rate limit)")
                    in 500..599 -> throw ChatException.Retryable("$detail: error del servidor")
                    else -> throw ChatException.Fatal(detail)
                }
            }
            val content = runCatching {
                JSONObject(raw)
                    .getJSONArray("choices")
                    .getJSONObject(0)
                    .getJSONObject("message")
                    .optString("content", "")
            }.getOrDefault("")
            if (content.isBlank()) throw ChatException.Retryable("Respuesta vacia de ${provider.id}")
            return content
        }
    }

    companion object {
        fun defaultClient(): OkHttpClient = OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }
}
