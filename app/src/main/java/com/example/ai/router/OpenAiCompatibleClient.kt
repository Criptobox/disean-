package com.example.ai.router

import android.util.Log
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
 * habla con Groq, Cerebras, Mistral, GLM, NVIDIA NIM y Kimi.
 *
 * La clave del usuario se envia solo como cabecera `Authorization: Bearer`
 * a ese proveedor y nunca se escribe en logs ni en el repositorio.
 *
 * La pantalla Claves usa ademas [fetchModels] (`GET {baseUrl}/models`)
 * para cargar el catalogo del proveedor y [testModel] para probar cada
 * modelo con una peticion minima: solo los modelos que responden se
 * quedan en la lista. La URL base puede ser la que el usuario edito en
 * Claves ([baseUrlOverride]); si no hay, se usa la del registro.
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
        baseUrlOverride: String? = null,
    ): String = withContext(Dispatchers.IO) {
        try {
            callOnce(provider, model, apiKey, systemInstruction, prompt, withJsonFormat = true, baseUrlOverride = baseUrlOverride)
        } catch (e: ChatException.Fatal) {
            val msg = e.message.orEmpty()
            if (msg.contains("HTTP 400")) {
                Log.w(TAG, "Reintentando ${provider.id} sin response_format")
                callOnce(provider, model, apiKey, systemInstruction, prompt, withJsonFormat = false, baseUrlOverride = baseUrlOverride)
            } else {
                throw e
            }
        }
    }

    /** Modelos que el proveedor anuncia en `GET {baseUrl}/models`. Vacio si falla. */
    suspend fun fetchModels(
        provider: ProviderDefinition,
        apiKey: String,
        baseUrlOverride: String? = null,
    ): List<String> = withContext(Dispatchers.IO) {
        val url = "${effectiveBaseUrl(provider, baseUrlOverride)}/models"
        try {
            val request = Request.Builder()
                .url(url)
                .header("Authorization", "Bearer $apiKey")
                .get()
                .build()
            httpClient.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    Log.w(TAG, "GET /models de ${provider.id} devolvio HTTP ${response.code}")
                    return@withContext emptyList()
                }
                val body = response.body?.string().orEmpty()
                val data = JSONObject(body).optJSONArray("data") ?: return@withContext emptyList()
                (0 until data.length())
                    .mapNotNull { data.optJSONObject(it)?.optString("id")?.takeIf { id -> id.isNotBlank() } }
            }
        } catch (e: IOException) {
            Log.w(TAG, "No se pudieron cargar los modelos de ${provider.id}", e)
            emptyList()
        }
    }

    /**
     * Prueba minima de un modelo: una peticion de chat de una palabra.
     * Devuelve `true` solo si el proveedor respondio con ese modelo.
     */
    suspend fun testModel(
        provider: ProviderDefinition,
        model: String,
        apiKey: String,
        baseUrlOverride: String? = null,
    ): Boolean {
        return try {
            chatCompletion(
                provider = provider,
                model = model,
                apiKey = apiKey,
                systemInstruction = "Responde solo con la palabra ok.",
                prompt = "ok",
                baseUrlOverride = baseUrlOverride,
            ).isNotBlank()
        } catch (e: Exception) {
            Log.w(TAG, "La prueba del modelo $model de ${provider.id} fallo", e)
            false
        }
    }

    private fun effectiveBaseUrl(provider: ProviderDefinition, baseUrlOverride: String?): String =
        (baseUrlOverride?.takeIf { it.isNotBlank() } ?: provider.baseUrl).trimEnd('/')

    private fun callOnce(
        provider: ProviderDefinition,
        model: String,
        apiKey: String,
        systemInstruction: String,
        prompt: String,
        withJsonFormat: Boolean,
        baseUrlOverride: String? = null,
    ): String {
        val url = "${effectiveBaseUrl(provider, baseUrlOverride)}/chat/completions"
        val payload = JSONObject().apply {
            put("model", model)
            put("temperature", 0.2)
            put("messages", org.json.JSONArray().apply {
                put(JSONObject().apply {
                    put("role", "system")
                    put("content", systemInstruction)
                })
                put(JSONObject().apply {
                    put("role", "user")
                    put("content", prompt)
                })
            })
            if (withJsonFormat) {
                put("response_format", JSONObject().apply { put("type", "json_object") })
            }
        }
        val body = payload.toString().toRequestBody("application/json".toMediaType())
        val request = Request.Builder()
            .url(url)
            .header("Authorization", "Bearer $apiKey")
            .header("Content-Type", "application/json")
            .post(body)
            .build()
        httpClient.newCall(request).execute().use { response ->
            if (!response.isSuccessful) {
                if (response.code == 429 || response.code in 500..599) {
                    throw ChatException.Retryable("HTTP ${response.code} de ${provider.id}: ${response.message}")
                }
                throw ChatException.Fatal("HTTP ${response.code} de ${provider.id}: ${response.message}")
            }
            val text = response.body?.string().orEmpty()
            val content = JSONObject(text)
                .optJSONArray("choices")
                ?.optJSONObject(0)
                ?.optJSONObject("message")
                ?.optString("content")
                .orEmpty()
            if (content.isBlank()) throw ChatException.Retryable("Respuesta vacia de ${provider.id}")
            return content
        }
    }

    companion object {
        private const val TAG = "OpenAiCompatibleClient"
        fun defaultClient(): OkHttpClient = OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }
}
