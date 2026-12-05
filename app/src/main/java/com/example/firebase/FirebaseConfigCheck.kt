package com.example.firebase

import android.util.Log
import com.google.firebase.FirebaseApp

/**
 * Comprobación de que Firebase AI Logic está configurado de verdad.
 *
 * El proyecto ya no versiona `google-services.json` (contiene una API key), así que
 * un clon limpio del repo compila pero NO tiene Firebase inicializado. Sin esta
 * comprobación, el primer acceso a `Firebase.ai` lanzaría una excepción de bajo nivel
 * ("Default FirebaseApp is not initialized…") que no le dice nada útil al usuario.
 *
 * Con esto, la app falla con un mensaje accionable en vez de un stacktrace.
 *
 * No necesita Context: `getInstance()` lanza si no hay app inicializada, que es
 * justo la pregunta que queremos responder.
 */
object FirebaseConfigCheck {

    private const val TAG = "FirebaseConfigCheck"

    /** true si hay un FirebaseApp inicializado y, por tanto, `Firebase.ai` es usable. */
    fun isReady(): Boolean = runCatching { FirebaseApp.getInstance() }.isSuccess

    /**
     * Lanza un error legible si Firebase no está configurado.
     * Se llama antes de crear cualquier modelo generativo.
     */
    fun requireReady() {
        if (isReady()) return
        Log.e(TAG, "Firebase no configurado: falta google-services.json")
        throw IllegalStateException(
            "Los agentes necesitan Firebase y este build no lo tiene configurado. " +
                "Coloca el archivo google-services.json del proyecto en app/ " +
                "(git lo ignora a propósito) o define la variable GOOGLE_SERVICES_JSON. " +
                "La biblioteca, el editor y la exportación funcionan igual sin Firebase."
        )
    }
}
