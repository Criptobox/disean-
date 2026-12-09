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
                    entry.providerId,
                    entry.model,
                    AiAttemptStatus.SKIPPED_NO_PROVIDER,
                    "Proveedor desconocido",
                )
                continue
            }
            // Solo se cargan los modelos que funcionan: si el proveedor se
            // probo en Claves, se usa el primer modelo que respondio.
            val effectiveModel = settings.workingModelFor(entry.providerId) ?: entry.model
            val attemptPrompt = if (index == 0) {
                request.prompt
            } else {
                AiHandoff.note(lastFailure, request.priorWorkSummary) + "\n\n" + request.prompt
            }
            try {
                val text: String? = if (entry.providerId == ProviderRegistry.GEMINI.id) {
                    val firebaseCall = request.firebaseCall
                        ?: throw IllegalStateException("Sin llamada a Firebase para Gemini")
                    withTimeout(FIREBASE_TIMEOUT_MS) { firebaseCall() }
                } else if (provider.openAiCompatible) {
                    val apiKey = settings.getKey(entry.providerId)
                    if (apiKey.isNullOrBlank()) {
                        attempts += AiAttempt(
                            entry.providerId,
                            effectiveModel,
                            AiAttemptStatus.SKIPPED_NO_KEY,
                            "Sin clave configurada en Ajustes",
                        )
                        continue
                    }
                    openAiClient.chatCompletion(
                        provider = provider,
                        model = effectiveModel,
                        apiKey = apiKey,
                        systemInstruction = request.systemInstruction
                            ?: AiHandoff.systemInstructionFor(request.role),
                        prompt = attemptPrompt,
                        baseUrlOverride = settings.getBaseUrl(provider),
                    )
                } else {
                    throw IllegalStateException("Proveedor ${entry.providerId} sin cliente")
                }
                if (text.isNullOrBlank()) {
                    throw IllegalStateException("Respuesta vacia de ${entry.providerId}")
                }
                settings.recordUsage(entry.providerId)
                attempts += AiAttempt(entry.providerId, effectiveModel, AiAttemptStatus.SUCCEEDED)
                return AiResponse(
                    text = text,
                    providerId = entry.providerId,
                    model = effectiveModel,
                    attempts = attempts,
                    switchedProvider = index > 0,
                )
            } catch (e: CancellationException) {
                if (e is TimeoutCancellationException) {
                    val attempt = AiAttempt(
                        entry.providerId,
                        effectiveModel,
                        AiAttemptStatus.FAILED,
                        "Tiempo de espera agotado en ${entry.providerId}",
                    )
                    attempts += attempt
                    lastFailure = attempt
                } else {
                    throw e
                }
            } catch (e: Exception) {
                val attempt = AiAttempt(
                    entry.providerId,
                    effectiveModel,
                    AiAttemptStatus.FAILED,
                    (e.message ?: e.javaClass.simpleName).take(200),
                )
                attempts += attempt
                lastFailure = attempt
            }
        }
        throw IllegalStateException(
            "Ningun proveedor de la cadena pudo responder" +
                (lastFailure?.let { ": ${it.detail}" } ?: ""),
        )
    }

    /**
     * Streaming del agente Desarrollador: el flujo de Firebase se emite tal
     * cual llega para no perder el progreso en vivo. Si ese flujo falla, el
     * orquestador descarta lo parcial y reintenta con [generate], que si
     * tiene fallback entre proveedores. Sin flujo de Firebase, se emite de
     * una vez el texto de [generate].
     */
    override fun stream(request: AiRequest): Flow<String> = flow {
        val firebaseStream = request.firebaseStream
        if (firebaseStream == null) {
            emit(generate(request).text)
            return@flow
        }
        firebaseStream().collect { chunk -> emit(chunk) }
        settings.recordUsage(ProviderRegistry.GEMINI.id)
    }

    companion object {
        /** El mismo limite que el orquestador aplicaba a cada llamada a Gemini. */
        private const val FIREBASE_TIMEOUT_MS = 60_000L
    }
}

/** Factorias para no repartir por la app la construccion del router. */
object AiRouterFactory {
    fun create(context: Context?): AiRouter = AiRouterImpl(RouterSettingsStore(context))

    fun createSettings(context: Context?): RouterSettingsStore = RouterSettingsStore(context)

    /**
     * Router por defecto con el contexto de la app de Firebase, que ya esta
     * inicializado. Sin Firebase (por ejemplo, en pruebas), el router sigue
     * funcionando con los ajustes en memoria.
     */
    fun createDefault(): AiRouter {
        val context = try {
            FirebaseApp.getInstance().applicationContext
        } catch (e: Exception) {
            null
        }
        return create(context)
    }
}
