package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.ai.router.AiRouterFactory
import com.example.ai.router.ChainEntry
import com.example.ai.router.OpenAiCompatibleClient
import com.example.ai.router.ProviderDefinition
import com.example.ai.router.ProviderRegistry
import com.example.ui.theme.StudioTheme
import kotlinx.coroutines.launch

private enum class ClavesFiltro { TODOS, LISTOS, LOCAL }

/**
 * Pantalla Claves: una tarjeta desplegable por proveedor con su clave,
 * su URL de la API, sus modelos y su conexion.
 *
 * - La busqueda filtra proveedores y modelos por nombre.
 * - "Listos" muestra los proveedores con clave que funciona (o que no
 *   piden clave, como Gemini con Firebase); "Local", los proveedores que
 *   corren en el dispositivo (de momento, ninguno).
 * - "Cargar modelos" trae el catalogo del proveedor (`GET /models`).
 * - "Probar modelos" prueba cada modelo con una peticion minima y deja
 *   en la lista solo los que responden; los que fallan se ocultan y se
 *   muestra cuantos se ocultaron, para que nada desaparezca en silencio.
 * - "Probar" comprueba la conexion del proveedor con su primer modelo. Sin clave, un proveedor con
 *   modo anónimo (OpenCode Zen) lo intenta en modo anónimo y carga solo los
 *   modelos "-free" del catálogo vivo; si exige clave, hay que crearla gratis
 *   y pegarla. Gemini no usa la API de OpenAI: no muestra estos botones y se
 *   prueba con la próxima respuesta del taller.
 * - Un proveedor sin clave o con la ultima prueba fallida queda marcado
 *   como no listo. El interruptor lo mete o lo saca de la cadena de
 *   fallback; la cadena en si no cambia: Gemini (Firebase) primero y
 *   despues Groq, Cerebras, Mistral y GLM.
 * - Conexion: Directa por defecto, la app habla directamente con cada
 *   proveedor. La opcion Proxy se muestra desactivada porque no hay
 *   servidor proxy en TallerUI.
 * - Las claves se guardan cifradas en el telefono ([RouterKeyStore]) y
 *   nunca salen de el; aqui solo se escriben en el campo de la clave.
 */
@Composable
fun RouterSettingsSection() {
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    val scope = rememberCoroutineScope()
    val settings = remember { AiRouterFactory.createSettings(context) }
    val client = remember { OpenAiCompatibleClient() }
    val colors = StudioTheme.colors

    var query by remember { mutableStateOf("") }
    var filtro by remember { mutableStateOf(ClavesFiltro.TODOS) }
    var chipSeleccionado by remember { mutableStateOf<String?>(null) }
    var expandedId by remember { mutableStateOf<String?>(null) }
    var busy by remember { mutableStateOf("") }
    var chain by remember { mutableStateOf(settings.getChain()) }
    var chainVersion by remember { mutableStateOf(0) }
    var keysVersion by remember { mutableStateOf(0) }
    val usageCounts by remember(chainVersion) { mutableStateOf(settings.getUsageCounts()) }

    val keyInputs = remember {
        mutableStateMapOf<String, String>().apply {
            ProviderRegistry.PROVIDERS.forEach { put(it.id, settings.getKey(it.id).orEmpty()) }
        }
    }
    val baseUrlInputs = remember {
        mutableStateMapOf<String, String>().apply {
            ProviderRegistry.PROVIDERS.forEach { put(it.id, settings.getBaseUrl(it)) }
        }
    }
    val savedKeys = remember { mutableStateMapOf<String, Boolean>() }
    val showKey = remember { mutableStateMapOf<String, Boolean>() }
    val statusByProvider = remember { mutableStateMapOf<String, String>() }
    val testOkByProvider = remember {
        mutableStateMapOf<String, Boolean>().apply {
            ProviderRegistry.PROVIDERS.forEach { put(it.id, settings.isProviderTestOk(it.id)) }
        }
    }
    val hiddenByProvider = remember {
        mutableStateMapOf<String, Int>().apply {
            ProviderRegistry.PROVIDERS.forEach { put(it.id, settings.hiddenModelCount(it.id)) }
        }
    }
    val modelsByProvider = remember {
        mutableStateMapOf<String, List<String>>().apply {
            ProviderRegistry.PROVIDERS.forEach { provider ->
                val tested = settings.testedModels(provider.id)
                val fetched = settings.fetchedModels(provider.id)
                put(
                    provider.id,
                    when {
                        tested.isNotEmpty() -> tested
                        fetched.isNotEmpty() -> fetched
                        else -> provider.models
                    },
                )
            }
        }
    }

    fun modelosVisibles(provider: ProviderDefinition): List<String> =
        modelsByProvider[provider.id] ?: provider.models

    fun estaEnCadena(providerId: String): Boolean = chain.any { it.providerId == providerId }

    fun estaListo(provider: ProviderDefinition): Boolean {
        if (!provider.needsUserKey) return true
        if (provider.allowsAnonymous && !settings.hasKey(provider.id)) {
            return testOkByProvider[provider.id] == true
        }
        return settings.hasKey(provider.id) && (testOkByProvider[provider.id] == true)
    }

    fun estadoTexto(provider: ProviderDefinition): String {
        if (!provider.needsUserKey) return "Listo"
        if (!settings.hasKey(provider.id)) return if (provider.allowsAnonymous) "Sin probar" else "Sin clave"
        if (!settings.hasProviderTest(provider.id)) return "Sin probar"
        return if (testOkByProvider[provider.id] == true) "Listo" else "Fallo la ultima prueba"
    }

    fun refrescarCadena() {
        chain = settings.getChain()
        chainVersion++
    }

    fun cambiarEnCadena(provider: ProviderDefinition, activar: Boolean) {
        val actual = settings.getChain()
        val nueva = if (activar) {
            if (actual.any { it.providerId == provider.id }) actual
            else actual + ChainEntry(provider.id, provider.models.firstOrNull().orEmpty())
        } else {
            actual.filterNot { it.providerId == provider.id }
        }
        settings.setChain(nueva)
        refrescarCadena()
    }

    fun moverEnCadena(providerId: String, delta: Int) {
        val actual = settings.getChain()
        val index = actual.indexOfFirst { it.providerId == providerId }
        if (index == -1) return
        settings.moveEntry(index, index + delta)
        refrescarCadena()
    }

    fun cargarModelos(provider: ProviderDefinition) {
        val key = settings.getKey(provider.id).orEmpty()
        if (!provider.openAiCompatible || (key.isBlank() && !provider.allowsAnonymous)) return
        busy = "cargar:${provider.id}"
        scope.launch {
            val fetched = client.fetchModels(provider, key, settings.getBaseUrl(provider))
            val list = if (key.isBlank()) fetched.filter { it.endsWith("-free") } else fetched
            if (list.isEmpty()) {
                statusByProvider[provider.id] = if (key.isBlank()) {
                    "El modo anónimo no devolvió modelos \"-free\". Si el proveedor exige clave, créala gratis y pégala aquí."
                } else {
                    "No se pudieron cargar los modelos. Revisa la clave y la URL de la API."
                }
            } else {
                settings.setFetchedModels(provider.id, list)
                settings.clearTestedModels(provider.id)
                modelsByProvider[provider.id] = list
                hiddenByProvider[provider.id] = 0
                statusByProvider[provider.id] = if (key.isBlank()) {
                    "Modo anónimo: ${list.size} modelos gratuitos (-free) del catálogo vivo."
                } else {
                    "Se cargaron ${list.size} modelos."
                }
            }
            busy = ""
        }
    }

    fun probarModelos(provider: ProviderDefinition) {
        val key = settings.getKey(provider.id).orEmpty()
        if (!provider.openAiCompatible || (key.isBlank() && !provider.allowsAnonymous)) return
        busy = "probar-modelos:${provider.id}"
        scope.launch {
            val candidates = if (key.isBlank()) modelosVisibles(provider).filter { it.endsWith("-free") } else modelosVisibles(provider)
            val working = mutableListOf<String>()
            for (model in candidates) {
                if (client.testModel(provider, model, key, settings.getBaseUrl(provider))) {
                    working += model
                }
            }
            val hidden = candidates.size - working.size
            settings.setTestedModels(provider.id, working, hidden)
            modelsByProvider[provider.id] = working
            hiddenByProvider[provider.id] = hidden
            val ok = working.isNotEmpty()
            settings.setProviderTestOk(provider.id, ok)
            testOkByProvider[provider.id] = ok
            statusByProvider[provider.id] = if (working.isEmpty()) {
                if (key.isBlank()) {
                    "Ningún modelo \"-free\" pasó la prueba anónima. Si el proveedor exige clave, créala gratis y pégala aquí."
                } else {
                    "Ningun modelo respondio. Revisa la clave y la URL de la API."
                }
            } else {
                "Solo quedan los modelos que funcionan: ${working.size} de ${candidates.size}. Se ocultaron $hidden que no respondieron."
            }
            busy = ""
        }
    }

    fun probarProveedor(provider: ProviderDefinition) {
        val key = settings.getKey(provider.id).orEmpty()
        if (!provider.openAiCompatible || (key.isBlank() && !provider.allowsAnonymous)) return
        busy = "probar:${provider.id}"
        scope.launch {
            val first = if (key.isBlank()) {
                val fetched = client.fetchModels(provider, key, settings.getBaseUrl(provider))
                val free = fetched.filter { it.endsWith("-free") }
                if (free.isNotEmpty()) {
                    settings.setFetchedModels(provider.id, free)
                    settings.clearTestedModels(provider.id)
                    modelsByProvider[provider.id] = free
                    hiddenByProvider[provider.id] = 0
                }
                free.firstOrNull().orEmpty()
            } else {
                modelosVisibles(provider).firstOrNull().orEmpty()
            }
            val ok = first.isNotBlank() && client.testModel(provider, first, key, settings.getBaseUrl(provider))
            settings.setProviderTestOk(provider.id, ok)
            testOkByProvider[provider.id] = ok
            statusByProvider[provider.id] = if (ok) {
                if (key.isBlank()) "Conexion correcta con ${provider.name} ($first) en modo anónimo." else "Conexion correcta con ${provider.name} ($first)."
            } else if (key.isBlank() && first.isBlank()) {
                "El modo anónimo no devolvió modelos \"-free\". Si el proveedor exige clave, créala gratis y pégala aquí."
            } else if (key.isBlank()) {
                "La prueba anónima falló. Si el proveedor exige clave para este modelo, créala gratis y pégala aquí."
            } else {
                "La prueba fallo. Revisa la clave y la URL de la API."
            }
            busy = ""
        }
    }

    val listosCount = ProviderRegistry.PROVIDERS.count { estaListo(it) }
    val visibleProviders = ProviderRegistry.PROVIDERS.filter { provider ->
        val porChip = chipSeleccionado == null || chipSeleccionado == provider.id
        val porFiltro = when (filtro) {
            ClavesFiltro.TODOS -> true
            ClavesFiltro.LISTOS -> estaListo(provider)
            ClavesFiltro.LOCAL -> provider.isLocal
        }
        val porBusqueda = query.isBlank() ||
            (listOf(provider.name, provider.description, provider.freeTierNote) + modelosVisibles(provider))
                .any { it.contains(query, ignoreCase = true) }
        porChip && porFiltro && porBusqueda
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Claves", color = colors.textPrimary, style = MaterialTheme.typography.titleLarge)
        Text(
            "Todo se guarda solo en este dispositivo. Sin cuentas, sin nube.",
            color = colors.textSecondary,
            style = MaterialTheme.typography.bodyMedium,
        )
        if (settings.keysEncrypted) {
            Text("Claves cifradas en el dispositivo", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodySmall)
        }

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier.fillMaxWidth().testTag("Buscar proveedor o modelo"),
            placeholder = { Text("Buscar proveedor o modelo...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Buscar") },
            singleLine = true,
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = filtro == ClavesFiltro.TODOS,
                onClick = { filtro = ClavesFiltro.TODOS },
                label = { Text("Todos") },
            )
            FilterChip(
                selected = filtro == ClavesFiltro.LISTOS,
                onClick = { filtro = ClavesFiltro.LISTOS },
                label = { Text("Listos ($listosCount)") },
            )
            FilterChip(
                selected = filtro == ClavesFiltro.LOCAL,
                onClick = { filtro = ClavesFiltro.LOCAL },
                label = { Text("Local") },
            )
        }

        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            ProviderRegistry.PROVIDERS.forEach { provider ->
                FilterChip(
                    selected = chipSeleccionado == provider.id,
                    onClick = {
                        chipSeleccionado = if (chipSeleccionado == provider.id) null else provider.id
                    },
                    leadingIcon = { Box(modifier = Modifier.size(8.dp).background(Color(provider.colorHex), CircleShape)) }, label = { Text(provider.name) }, border = BorderStroke(if (chipSeleccionado == provider.id) 2.dp else 1.dp, if (chipSeleccionado == provider.id) Color(0xFFFF6B00) else colors.border),
                )
            }
        }

        if (visibleProviders.isEmpty()) {
            Text(
                if (filtro == ClavesFiltro.LOCAL) {
                    "Todavia no hay proveedores locales en este dispositivo."
                } else {
                    "Ningun proveedor coincide con la busqueda."
                },
                color = colors.textMuted,
                style = MaterialTheme.typography.bodyMedium,
            )
        }

        visibleProviders.forEach { provider ->
            val expanded = expandedId == provider.id
            val hasKey = settings.hasKey(provider.id)
            val listo = estaListo(provider)
            Surface(
                color = colors.surface,
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, colors.border),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .background(Color(provider.colorHex), CircleShape)
                        )
                        Text(provider.name, color = colors.textPrimary, style = MaterialTheme.typography.titleMedium)
                    }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                if (provider.badge.isNotBlank()) {
                                    Surface(
                                        color = Color(0xFFFF6B00),
                                        shape = RoundedCornerShape(4.dp),
                                    ) {
                                        Text(
                                            provider.badge,
                                            color = Color.White,
                                            style = MaterialTheme.typography.labelSmall,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                        )
                                    }
                                }
                                Surface(
                                    color = if (listo) Color(0xFF2E7D32) else Color(0xFF616161),
                                    shape = RoundedCornerShape(4.dp),
                                ) {
                                    Text(
                                        if (listo) "LISTO" else estadoTexto(provider).uppercase(),
                                        color = Color.White,
                                        style = MaterialTheme.typography.labelSmall,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                    )
                                }
                            }
                        }
                        Text(
                            "Usos: ${usageCounts[provider.id] ?: 0}",
                            color = colors.textMuted,
                            style = MaterialTheme.typography.bodySmall,
                        )
                        Switch(
                            checked = estaEnCadena(provider.id),
                            onCheckedChange = { cambiarEnCadena(provider, it) },
                        )
                        IconButton(onClick = { expandedId = if (expanded) null else provider.id }) {
                            Icon(
                                if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                contentDescription = if (expanded) "Contraer" else "Expandir",
                            )
                        }
                    }
                    Text(provider.description, color = colors.textSecondary, style = MaterialTheme.typography.bodySmall)
                    Text(provider.freeTierNote, color = colors.textMuted, style = MaterialTheme.typography.bodySmall)

                    if (expanded) {
                        if (provider.needsUserKey) {
                            OutlinedTextField(
                                value = keyInputs[provider.id].orEmpty(),
                                onValueChange = {
                                    keyInputs[provider.id] = it
                                    savedKeys.remove(provider.id)
                                },
                                modifier = Modifier.fillMaxWidth().testTag("Clave ${provider.name}"),
                                label = { Text("API key") },
                                placeholder = {
                                    Text(if (provider.keyPrefix.isNotBlank()) provider.keyPrefix + "..." else "Pega tu clave aqui")
                                },
                                singleLine = true,
                                visualTransformation = if (showKey[provider.id] == true) {
                                    VisualTransformation.None
                                } else {
                                    PasswordVisualTransformation()
                                },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                                trailingIcon = {
                                    IconButton(onClick = {
                                        showKey[provider.id] = showKey[provider.id] != true
                                    }) {
                                        Icon(
                                            if (showKey[provider.id] == true) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                            contentDescription = if (showKey[provider.id] == true) "Ocultar clave" else "Mostrar clave",
                                        )
                                    }
                                },
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(onClick = {
                                    settings.setKey(provider.id, keyInputs[provider.id].orEmpty())
                                    savedKeys[provider.id] = true
                                    keysVersion++
                                    statusByProvider[provider.id] = "Clave guardada en este dispositivo."
                                }) { Text("Guardar clave") }
                                OutlinedButton(onClick = {
                                    settings.removeKey(provider.id)
                                    keyInputs[provider.id] = ""
                                    savedKeys.remove(provider.id)
                                    keysVersion++
                                    statusByProvider[provider.id] = "Clave eliminada."
                                }) { Text("Eliminar") }
                            }
                            if (savedKeys[provider.id] == true) {
                                Text("Clave guardada", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodySmall)
                            }
                        // Sin clave: el proveedor ya viene configurado; la descripción de arriba lo dice.
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            if (provider.keyUrl.isNotBlank()) {                TextButton(
                                onClick = { uriHandler.openUri(provider.keyUrl) },
                                enabled = provider.keyUrl.isNotBlank(),
                            ) { Text("Obtener clave") } }
                            TextButton(
                                onClick = { uriHandler.openUri(provider.catalogUrl) },
                                enabled = provider.catalogUrl.isNotBlank(),
                            ) { Text("Catalogo") }
                            TextButton(
                                onClick = { uriHandler.openUri(provider.docsUrl) },
                                enabled = provider.docsUrl.isNotBlank(),
                            ) { Text("Docs") }
                        }

                        if (provider.openAiCompatible) { if (provider.allowsAnonymous) { Text("Pulsa «Probar» sin clave: lo intenta en modo anónimo y carga solo los «-free» del catálogo vivo; si exige clave, créala gratis y pégala aquí.", color = colors.textSecondary, style = MaterialTheme.typography.bodySmall) }
                            OutlinedTextField(
                                value = baseUrlInputs[provider.id].orEmpty(),
                                onValueChange = {
                                    baseUrlInputs[provider.id] = it
                                    settings.setBaseUrl(provider.id, it)
                                },
                                modifier = Modifier.fillMaxWidth(),
                                label = { Text("URL de la API") },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri),
                            )
                        }

                        if (provider.openAiCompatible) { Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = { cargarModelos(provider) },
                                enabled = (hasKey || provider.allowsAnonymous) && busy.isEmpty(),
                            ) {
                                Text(if (busy == "cargar:${provider.id}") "Cargando..." else "Cargar modelos")
                            }
                            OutlinedButton(
                                onClick = { probarModelos(provider) },
                                enabled = (hasKey || provider.allowsAnonymous) && busy.isEmpty(),
                            ) {
                                Text(if (busy == "probar-modelos:${provider.id}") "Probando..." else "Probar modelos")
                            }
                            }
                            Button(modifier = Modifier.fillMaxWidth(),
                                onClick = { probarProveedor(provider) },
                                enabled = (hasKey || provider.allowsAnonymous) && busy.isEmpty(),
                            ) {
                                Text(if (busy == "probar:${provider.id}") "Probando..." else "Probar")
                            }
                        }
                        if (!provider.openAiCompatible) {
                            Text(
                                "Gemini se prueba con la proxima respuesta del taller; no usa la API de OpenAI.",
                                color = colors.textMuted,
                                style = MaterialTheme.typography.bodySmall,
                            )
                        }

                        statusByProvider[provider.id]?.let { status ->
                            Text(status, color = colors.textSecondary, style = MaterialTheme.typography.bodySmall)
                        }

                        Text("Modelos", color = colors.textPrimary, style = MaterialTheme.typography.titleSmall)
                        modelosVisibles(provider).forEach { model ->
                            val enCadena = chain.any { it.model == model }
                            Text(
                                "- $model" + if (enCadena) " (en la cadena)" else "",
                                color = colors.textSecondary,
                                style = MaterialTheme.typography.bodySmall,
                            )
                        }
                        val hidden = hiddenByProvider[provider.id] ?: 0
                        if (hidden > 0) {
                            Text(
                                "Se ocultaron $hidden modelos que no respondieron en la prueba.",
                                color = colors.textMuted,
                                style = MaterialTheme.typography.bodySmall,
                            )
                        }

                        Text("Conexion", color = colors.textPrimary, style = MaterialTheme.typography.titleSmall)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Button(onClick = {}) { Text("Directa") }
                            Spacer(modifier = Modifier.width(8.dp))
                            OutlinedButton(onClick = {}, enabled = false) { Text("Proxy") }
                        }
                        Text(
                            "Sin servidor: no hay proxy en TallerUI; la app habla directamente con cada proveedor.",
                            color = colors.textMuted,
                            style = MaterialTheme.typography.bodySmall,
                        )

                        if (estaEnCadena(provider.id)) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                TextButton(onClick = { moverEnCadena(provider.id, -1) }) { Text("Subir") }
                                TextButton(onClick = { moverEnCadena(provider.id, 1) }) { Text("Bajar") }
                            }
                        }
                    }
                }
            }
        }

        Text(
            "Si un proveedor falla, el router pasa al siguiente de la cadena con la nota de traspaso.",
            color = colors.textMuted,
            style = MaterialTheme.typography.bodySmall,
        )
        Text(
            "Orden actual: ${chain.joinToString(" -> ") { it.toString() }}",
            color = colors.textMuted,
            style = MaterialTheme.typography.bodySmall,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = {
                settings.resetChain()
                refrescarCadena()
            }) { Text("Restablecer orden") }
            OutlinedButton(onClick = {
                settings.resetUsage()
                chainVersion++
            }) { Text("Poner contadores a cero") }
        }
        Spacer(modifier = Modifier.height(4.dp))
    }
}
