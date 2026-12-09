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
 * Si el Keystore no esta disponible (por ejemplo, en un emulador sin
 * hardware de seguridad), se cae a SharedPreferences normal y
 * [isEncrypted] queda en `false` para que Ajustes lo avise; las claves
 * siguen sin salir del telefono.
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
        Log.w(TAG, "No se pudo crear EncryptedSharedPreferences; se usa almacenamiento sin cifrar", e)
        null
    }

    private val fallbackPrefs: SharedPreferences? =
        context?.getSharedPreferences(FALLBACK_PREFS_NAME, Context.MODE_PRIVATE)

    private val memory = mutableMapOf<String, String>()

    /** `true` cuando las claves estan cifradas con Android Keystore. */
    val isEncrypted: Boolean get() = encryptedPrefs != null

    fun getKey(providerId: String): String? {
        val key = keyName(providerId)
        return encryptedPrefs?.getString(key, null)
            ?: fallbackPrefs?.getString(key, null)
            ?: memory[key]
    }

    fun hasKey(providerId: String): Boolean = !getKey(providerId).isNullOrBlank()

    fun setKey(providerId: String, apiKey: String) {
        val key = keyName(providerId)
        val value = apiKey.trim()
        if (value.isEmpty()) {
            removeKey(providerId)
            return
        }
        when {
            encryptedPrefs != null -> encryptedPrefs.edit().putString(key, value).apply()
            fallbackPrefs != null -> fallbackPrefs.edit().putString(key, value).apply()
            else -> memory[key] = value
        }
    }

    fun removeKey(providerId: String) {
        val key = keyName(providerId)
        encryptedPrefs?.edit()?.remove(key)?.apply()
        fallbackPrefs?.edit()?.remove(key)?.apply()
        memory.remove(key)
    }

    private fun keyName(providerId: String): String = "api_key_$providerId"

    companion object {
        private const val TAG = "RouterKeyStore"
        private const val PREFS_NAME = "taller_router_keys"
        private const val FALLBACK_PREFS_NAME = "taller_router_keys_plain"
    }
}
