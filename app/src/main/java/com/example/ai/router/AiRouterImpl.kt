package com.example.ai.router

import android.content.Context
import com.google.firebase.FirebaseApp
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout

/**
 * Router multi-proveedor: recorre la cadena de fallback en orden y se queda
 * con el primer proveedor que responde.
 *
 * - Gemini es el primer intento y usa la llamada original a Firebase AI, asi
 *   que sin claves configuradas el comportamiento es el de siempre.
 * - Un proveedor sin clave configurada se salta y se registra como
 *   [AiAttemptStatus.SKIPPED_NO_KEY].
 * - Ante un HTTP 429, un 5xx, un error de red o un tiempo de espera agotado,
 *   se pasa al siguiente proveedor de la cadena, anteponiendo a la peticion
 *   la nota de traspaso de [AiHandoff] para que el modelo de relevo sepa en
 *   que punto quedo el trabajo.
 * - Cada respuesta con exito suma un uso en [RouterSettingsStore].
 * - Si en Claves se probo un proveedor, el router usa el primer modelo que
 *   respondio en esa prueba ([RouterSettingsStore.workingModelFor]) en vez
 *   del modelo de la cadena, y la URL base que el usuario edito en Claves.
 */
class AiRouterImpl(
    private val settings: RouterSettingsStore,
    private val openAiClient: OpenAiCompatibleClient = OpenAiCompatibleClient(),
) : AiRouter {
    override suspend fun generate(request: AiRequest): AiResponse {
        val chain = settings.getChain()
        val attempts = mutableListOf<AiAttempt>()
        var lastFailure: AiAttempt? = null
        for ((index, entry) in chain.withIndex()) {
            val provider = ProviderRegistry.byId(entry.providerId)
            if (provider == null) {
                attempts += AiAttempt(
                    providerId = entry.providerId,
                    model = entry.model,
                    status = AiAttemptStatus.SKIPPED_NO_KEY,
                    error = "Proveedor desconocido en la cadena",
                )
                continue
            }
            // Solo se cargan los modelos que funcionan: si el proveedor se
            // probo en Claves, se usa el primer modelo que respondio.
            val effectiveModel = settings.workingModelFor(entry.providerId) ?: entry.model
            val response = if (entry.providerId == ProviderRegistry.GEMINI.id) {
                try {
                    val text = withTimeout(FIREBASE_TIMEOUT_MS) {
                        request.firebaseCall(request.prompt)
                    }
                    AiAttempt(
                        providerId = entry.providerId,
                        model = entry.model,
                        status = AiAttemptStatus.SUCCESS,
                        response = text,
                    )
                } catch (e: TimeoutCancellationException) {
                    AiAttempt(
                        providerId = entry.providerId,
                        model = entry.model,
                        status = AiAttemptStatus.TIMEOUT,
                        error = "Gemini (Firebase) tardo mas de ${FIREBASE_TIMEOUT_MS / 1000}s",
                    )
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    AiAttempt(
                        providerId = entry.providerId,
                        model = entry.model,
                        status = AiAttemptStatus.FAILED,
                        error = e.message ?: "Error de Gemini (Firebase)",
                    )
                }
            } else {
                val apiKey = settings.getKey(entry.providerId)
                if (apiKey.isNullOrBlank()) {
                    attempts += AiAttempt(
                        providerId = entry.providerId,
                        model = effectiveModel,
                        status = AiAttemptStatus.SKIPPED_NO_KEY,
                        error = "Sin clave configurada para ${provider.name}",
                    )
                    if (index == 0) {
                        val handoff = AiHandoff.build(request.prompt, null)
                        lastFailure = attempts.last()
                        attempts += AiAttempt(
                            providerId = entry.providerId,
                            model = effectiveModel,
                            status = AiAttemptStatus.SKIPPED_NO_KEY,
                            error = "Handoff: $handoff",
                        )
                    }
                    continue
                }
                try {
                    val handoffNote = if (lastFailure != null) {
                        AiHandoff.build(request.prompt, lastFailure)
                    } else {
                        null
                    }
                    val effectivePrompt = if (handoffNote != null) {
                        "$handoffNote\n\n${request.prompt}"
                    } else {
                        request.prompt
                    }
                    val text = openAiClient.chatCompletion(
                        provider,
                        effectiveModel,
                        apiKey,
                        request.systemInstruction,
                        effectivePrompt,
                        baseUrlOverride = settings.getBaseUrl(provider),
                    )
                    AiAttempt(
                        providerId = entry.providerId,
                        model = effectiveModel,
                        status = AiAttemptStatus.SUCCESS,
                        response = text,
                    )
                } catch (e: OpenAiCompatibleClient.ChatException.Retryable) {
                    AiAttempt(
                        providerId = entry.providerId,
                        model = effectiveModel,
                        status = AiAttemptStatus.RETRYABLE,
                        error = "${entry.providerId}:$effectiveModel devolvio ${e.message}",
                    )
                } catch (e: OpenAiCompatibleClient.ChatException.Fatal) {
                    AiAttempt(
                        providerId = entry.providerId,
                        model = effectiveModel,
                        status = AiAttemptStatus.FAILED,
                        error = "${entry.providerId}:$effectiveModel devolvio HTTP ${e.message}",
                    )
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    AiAttempt(
                        providerId = entry.providerId,
                        model = effectiveModel,
                        status = AiAttemptStatus.RETRYABLE,
                        error = "${entry.providerId}:$effectiveModel fallo: ${e.message}",
                    )
                }
            }
            attempts += response
            if (response.status == AiAttemptStatus.SUCCESS) {
                settings.recordUsage(entry.providerId)
                return AiResponse(
                    text = response.response.orEmpty(),
                    providerId = entry.providerId,
                    model = response.model,
                    attempts = attempts,
                )
            }
            lastFailure = response
        }
        return AiResponse(
            text = "",
            providerId = null,
            model = null,
            attempts = attempts,
            error = "Ningun proveedor de la cadena pudo responder. Revisa las claves en Ajustes > Router.",
        )
    }

    override fun stream(request: AiRequest): Flow<String> = flow {
        val response = generate(request)
        if (response.text.isNotBlank()) {
            emit(response.text)
        } else if (response.error != null) {
            throw IllegalStateException(response.error)
        }
    }

    companion object {
        private const val FIREBASE_TIMEOUT_MS = 60_000L
    }
}

/** Fabrica del router para la app y para Ajustes. */
object AiRouterFactory {
    fun create(context: Context): AiRouter {
        val settings = RouterSettingsStore(context)
        return AiRouterImpl(settings)
    }

    fun createSettings(context: Context): RouterSettingsStore = RouterSettingsStore(context)

    fun createDefault(): AiRouter = AiRouterImpl(RouterSettingsStore(null))
}
