package com.example.ai.router

import android.content.Context
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

/**
 * Contrato del almacén de claves de API. En Robolectric el Android Keystore
 * real no está disponible, así que esto cubre el modo degradado (solo memoria)
 * y la limpieza del archivo antiguo sin cifrar. El cifrado real se verifica en
 * el dispositivo; lo que este test garantiza es que JAMÁS se escribe en claro.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class RouterKeyStoreTest {

    private val context: Context = RuntimeEnvironment.getApplication()

    private fun legacyPrefs() =
        context.getSharedPreferences("taller_router_keys_plain", Context.MODE_PRIVATE)

    @Test
    fun `sin contexto las claves viven solo en memoria`() {
        val store = RouterKeyStore(null)

        assertFalse(store.isEncrypted)
        store.setKey("groq", "  gsk_prueba  ")
        assertEquals("gsk_prueba", store.getKey("groq"))
        assertTrue(store.hasKey("groq"))

        store.removeKey("groq")
        assertNull(store.getKey("groq"))
        assertFalse(store.hasKey("groq"))
    }

    @Test
    fun `valor vacio equivale a borrar la clave`() {
        val store = RouterKeyStore(null)

        store.setKey("cerebras", "csk-abc")
        store.setKey("cerebras", "   ")

        assertNull(store.getKey("cerebras"))
    }

    @Test
    fun `el modo degradado no escribe nunca en texto claro`() {
        // Aunque EncryptedSharedPreferences falle (Keystore ausente), setKey no
        // debe dejar la clave en un archivo de preferencias sin cifrar.
        val store = RouterKeyStore(context)

        store.setKey("mistral", "mt-prueba")

        assertTrue(
            "Una clave no puede acabar en preferencias sin cifrar",
            legacyPrefs().all.isEmpty()
        )
    }

    @Test
    fun `el archivo antiguo sin cifrar se limpia al arrancar`() {
        // Compatibilidad: versiones anteriores guardaban claves en claro aquí.
        // Al construir el almacén, ese archivo debe quedar vacío (las claves se
        // migran al cifrado si es posible y si no se descartan).
        legacyPrefs().edit().putString("api_key_groq", "gsk_vieja").commit()

        RouterKeyStore(context)

        assertTrue(
            "Las claves antiguas en claro deben desaparecer al arrancar",
            legacyPrefs().all.isEmpty()
        )
    }
}
