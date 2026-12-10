package com.example.ai.router

import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

/**
 * Guarda las claves de API que el usuario introduce en Ajustes.
 *
 * Las claves se cifran con Android Keystore a traves de
 * EncryptedSharedPreferences (clave maestra AES256_GCM, claves AES256_SIV,
 * valores AES256_GCM). Nunca se escriben en codigo, en logs ni en el
 * repositorio, y nunca se suben a ningun servidor salvo al propio proveedor
 * como cabecera `Authorization: Bearer` cuando el usuario usa ese proveedor.
 *
 * Contrato tras eliminar el fallback antiguo: si el Keystore no esta
 * disponible (por ejemplo tras restaurar un backup en otro movil, donde la
 * clave maestra no viaja), las claves viven SOLO en memoria durante la sesion
 * y [isEncrypted] queda en `false`. Nunca se persiste una clave en texto
 * claro: antes se caia a SharedPreferences sin cifrar, y ese archivo en claro
 * era justo lo que aparecia al restaurar la app en un dispositivo nuevo.
 *
 * Compatibilidad: al arrancar se limpia el archivo antiguo sin cifrar
 * ([LEGACY_PREFS_NAME]). Si el Keystore esta disponible, sus claves se
 * migran primero al almacenamiento cifrado; si no, se descartan y el usuario
 * las vuelve a introducir en Ajustes.
 */
class RouterKeyStore(context: Context?) {
    private val encryptedPrefs: SharedPreferences? = try {
        if (context == null) null else {
            val masterKey = MasterKey.Builder(context)
                .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                .build()
            EncryptedSharedPreferences.create(
                context,
                PREFS_NAME,
                masterKey,
                EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM,
            )
        }
    } catch (e: Exception) {
        Log.w(
            TAG,
            "Android Keystore no disponible: las claves solo se guardaran en memoria durante esta sesion",
            e
        )
        null
    }

    private val memory = mutableMapOf<String, String>()

    /** `true` cuando las claves estan cifradas con Android Keystore. */
    val isEncrypted: Boolean get() = encryptedPrefs != null

    init {
        migrarArchivoAntiguo(context)
    }

    fun getKey(providerId: String): String? {
        val key = keyName(providerId)
        return encryptedPrefs?.getString(key, null) ?: memory[key]
    }

    fun hasKey(providerId: String): Boolean = !getKey(providerId).isNullOrBlank()

    fun setKey(providerId: String, apiKey: String) {
        val key = keyName(providerId)
        val value = apiKey.trim()
        if (value.isEmpty()) {
            removeKey(providerId)
            return
        }
        if (encryptedPrefs != null) {
            encryptedPrefs.edit().putString(key, value).apply()
        } else {
            // Modo degradado: solo memoria. No hay escritura en disco.
            memory[key] = value
        }
    }

    fun removeKey(providerId: String) {
        val key = keyName(providerId)
        encryptedPrefs?.edit()?.remove(key)?.apply()
        memory.remove(key)
    }

    /**
     * El archivo "taller_router_keys_plain" era el fallback sin cifrar de las
     * versiones anteriores y quedo eliminado: se vacia al arrancar, migrando
     * sus claves al almacenamiento cifrado si el Keystore funciona.
     */
    private fun migrarArchivoAntiguo(context: Context?) {
        if (context == null) return
        try {
            val legacy = context.getSharedPreferences(LEGACY_PREFS_NAME, Context.MODE_PRIVATE)
            val entries = legacy.all.filterKeys { it.startsWith("api_key_") }
            if (entries.isEmpty()) return
            if (encryptedPrefs != null) {
                var moved = 0
                for ((rawKey, value) in entries) {
                    (value as? String)?.takeIf { it.isNotBlank() }?.let {
                        encryptedPrefs.edit().putString(rawKey, it).apply()
                        moved++
                    }
                }
                Log.i(TAG, "Migradas $moved claves del almacenamiento antiguo al cifrado")
            } else {
                Log.w(
                    TAG,
                    "Keystore no disponible: se descartan las claves que quedaban en claro; " +
                        "vuelven a introducirse en Ajustes"
                )
            }
            legacy.edit().clear().apply()
        } catch (e: Exception) {
            Log.w(TAG, "No se pudo limpiar el almacenamiento antiguo de claves", e)
        }
    }

    private fun keyName(providerId: String): String = "api_key_$providerId"

    companion object {
        private const val TAG = "RouterKeyStore"
        private const val PREFS_NAME = "taller_router_keys"
        private const val LEGACY_PREFS_NAME = "taller_router_keys_plain"
    }
}
