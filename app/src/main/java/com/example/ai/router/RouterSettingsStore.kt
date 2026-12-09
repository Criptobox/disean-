package com.example.ai.router

import android.content.Context
import android.content.SharedPreferences

/**
 * Ajustes del router que no son secretos: el orden de la cadena de
 * fallback y los contadores de uso por proveedor. Se guardan en
 * SharedPreferences normales (las claves van aparte, cifradas, en
 * [RouterKeyStore]). Sin contexto, todo queda en memoria.
 */
class RouterSettingsStore(context: Context?) {
    private val prefs: SharedPreferences? =
        context?.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val keyStore = RouterKeyStore(context)

    private var memoryChain: List<ChainEntry>? = null
    private val memoryUsage = mutableMapOf<String, Int>()

    /** Las claves se gestionan aqui para que Ajustes y el router usen lo mismo. */
    fun getKey(providerId: String): String? = keyStore.getKey(providerId)

    fun hasKey(providerId: String): Boolean = keyStore.hasKey(providerId)

    fun setKey(providerId: String, apiKey: String) = keyStore.setKey(providerId, apiKey)

    fun removeKey(providerId: String) = keyStore.removeKey(providerId)

    /** `true` cuando las claves estan cifradas con Android Keystore. */
    val keysEncrypted: Boolean get() = keyStore.isEncrypted

    fun getChain(): List<ChainEntry> {
        val raw = prefs?.getString(KEY_CHAIN, null)
        val stored = raw
            ?.split(",")
            ?.mapNotNull { ChainEntry.parse(it) }
            ?.takeIf { it.isNotEmpty() }
            ?: memoryChain
        return ProviderRegistry.sanitizeChain(stored ?: ProviderRegistry.DEFAULT_CHAIN)
    }

    fun setChain(chain: List<ChainEntry>) {
        val clean = ProviderRegistry.sanitizeChain(chain)
        val raw = clean.joinToString(",") { it.toString() }
        if (prefs != null) {
            prefs.edit().putString(KEY_CHAIN, raw).apply()
        } else {
            memoryChain = clean
        }
    }

    fun resetChain() = setChain(ProviderRegistry.DEFAULT_CHAIN)

    /** Mueve un paso de la cadena; ignora indices fuera de rango. */
    fun moveEntry(fromIndex: Int, toIndex: Int) {
        val chain = getChain().toMutableList()
        if (fromIndex !in chain.indices || toIndex !in chain.indices) return
        val entry = chain.removeAt(fromIndex)
        chain.add(toIndex, entry)
        setChain(chain)
    }

    fun recordUsage(providerId: String) {
        val next = getUsageCount(providerId) + 1
        if (prefs != null) {
            prefs.edit().putInt(usageKey(providerId), next).apply()
        } else {
            memoryUsage[providerId] = next
        }
    }

    fun getUsageCount(providerId: String): Int =
        prefs?.getInt(usageKey(providerId), 0) ?: (memoryUsage[providerId] ?: 0)

    /** Veces que cada proveedor respondio con exito en este telefono. */
    fun getUsageCounts(): Map<String, Int> =
        ProviderRegistry.PROVIDERS.associate { it.id to getUsageCount(it.id) }

    fun resetUsage() {
        if (prefs != null) {
            val editor = prefs.edit()
            ProviderRegistry.PROVIDERS.forEach { editor.remove(usageKey(it.id)) }
            editor.apply()
        } else {
            memoryUsage.clear()
        }
    }

    private fun usageKey(providerId: String): String = "usage_$providerId"

    companion object {
        private const val PREFS_NAME = "taller_router_settings"
        private const val KEY_CHAIN = "fallback_chain"
    }
}
