package com.example.ai.router

import android.content.Context
import android.content.SharedPreferences

/**
 * Ajustes del router que no son secretos: el orden de la cadena de
 * fallback y los contadores de uso por proveedor. Se guardan en
 * SharedPreferences normales (las claves van aparte, cifradas, en
 * [RouterKeyStore]). Sin contexto, todo queda en memoria.
 *
 * La pantalla Claves guarda aqui tambien, por proveedor: la URL base
 * elegida por el usuario, los modelos que respondieron en la ultima
 * prueba (solo esos se usan despues), cuantos modelos se ocultaron por
 * no responder, la lista cargada desde el catalogo del proveedor y si
 * la ultima prueba de conexion fue bien. Nada de esto es secreto.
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

    /** URL base elegida por el usuario para un proveedor; si no hay, la del registro. */
    fun getBaseUrl(provider: ProviderDefinition): String =
        prefs?.getString(KEY_BASE_URL + provider.id, null)?.takeIf { it.isNotBlank() }
            ?: provider.baseUrl

    fun setBaseUrl(providerId: String, baseUrl: String) {
        val editor = prefs?.edit() ?: return
        if (baseUrl.isBlank()) editor.remove(KEY_BASE_URL + providerId)
        else editor.putString(KEY_BASE_URL + providerId, baseUrl.trim())
        editor.apply()
    }

    /**
     * Modelos que respondieron en la ultima prueba de un proveedor.
     * Despues de probar, el router solo usa estos: los que fallaron se
     * ocultan de la lista (y se guarda cuantos fueron, para que nada
     * desaparezca en silencio).
     */
    fun setTestedModels(providerId: String, workingModels: List<String>, hiddenCount: Int) {
        prefs?.edit()
            ?.putString(KEY_TESTED_MODELS + providerId, workingModels.joinToString("\n"))
            ?.putInt(KEY_HIDDEN_MODELS + providerId, hiddenCount)
            ?.apply()
    }

    fun testedModels(providerId: String): List<String> =
        prefs?.getString(KEY_TESTED_MODELS + providerId, null)
            ?.split("\n")?.map { it.trim() }?.filter { it.isNotEmpty() } ?: emptyList()

    fun hiddenModelCount(providerId: String): Int =
        prefs?.getInt(KEY_HIDDEN_MODELS + providerId, 0) ?: 0

    fun clearTestedModels(providerId: String) {
        prefs?.edit()?.remove(KEY_TESTED_MODELS + providerId)
            ?.remove(KEY_HIDDEN_MODELS + providerId)?.apply()
    }

    /** Primer modelo que respondio en la ultima prueba, o null si aun no se probo. */
    fun workingModelFor(providerId: String): String? = testedModels(providerId).firstOrNull()

    /** Modelos cargados desde el catalogo del proveedor (`GET /models`). */
    fun setFetchedModels(providerId: String, models: List<String>) {
        prefs?.edit()?.putString(KEY_FETCHED_MODELS + providerId, models.joinToString("\n"))?.apply()
    }

    fun fetchedModels(providerId: String): List<String> =
        prefs?.getString(KEY_FETCHED_MODELS + providerId, null)
            ?.split("\n")?.map { it.trim() }?.filter { it.isNotEmpty() } ?: emptyList()

    /** Resultado de la ultima prueba de conexion del proveedor. */
    fun setProviderTestOk(providerId: String, ok: Boolean) {
        prefs?.edit()?.putBoolean(KEY_TEST_OK + providerId, ok)?.apply()
    }

    fun isProviderTestOk(providerId: String): Boolean =
        prefs?.getBoolean(KEY_TEST_OK + providerId, false) ?: false

    fun hasProviderTest(providerId: String): Boolean =
        prefs?.contains(KEY_TEST_OK + providerId) ?: false

    companion object {
        private const val PREFS_NAME = "taller_router_settings"
        private const val KEY_CHAIN = "fallback_chain"
        private const val KEY_BASE_URL = "router_base_url_"
        private const val KEY_TESTED_MODELS = "router_tested_models_"
        private const val KEY_HIDDEN_MODELS = "router_hidden_models_"
        private const val KEY_FETCHED_MODELS = "router_fetched_models_"
        private const val KEY_TEST_OK = "router_test_ok_"
    }
}
