package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.ai.router.AiRouterFactory
import com.example.ai.router.ProviderRegistry
import com.example.ui.theme.StudioTheme

/**
 * Seccion de Ajustes del router multi-proveedor: claves por proveedor,
 * orden de la cadena de fallback y contadores de uso.
 *
 * Las claves solo se escriben aqui y se guardan cifradas con Android
 * Keystore; nunca aparecen en codigo, en logs ni en el repositorio.
 */
@Composable
fun RouterSettingsSection() {
    val colors = StudioTheme.colors
    val context = LocalContext.current
    val settings = remember { AiRouterFactory.createSettings(context) }
    var chain by remember { mutableStateOf(settings.getChain()) }
    var usage by remember { mutableStateOf(settings.getUsageCounts()) }
    var hasKey by remember {
        mutableStateOf(ProviderRegistry.PROVIDERS.associate { it.id to settings.hasKey(it.id) })
    }
    val keyInputs = remember { mutableStateMapOf<String, String>() }

    fun refresh() {
        chain = settings.getChain()
        usage = settings.getUsageCounts()
        hasKey = ProviderRegistry.PROVIDERS.associate { it.id to settings.hasKey(it.id) }
    }

    Surface(
        modifier = Modifier.fillMaxWidth().testTag("router_settings_section"),
        color = colors.surface,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, colors.border),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Proveedores de IA",
                style = MaterialTheme.typography.titleMedium,
                color = colors.textPrimary,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Varios proveedores gratuitos detras de una sola interfaz. Si uno falla o se limita, el router pasa al siguiente de la cadena.",
                style = MaterialTheme.typography.bodyMedium,
                color = colors.textSecondary,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = if (settings.keysEncrypted) {
                    "Las claves se guardan cifradas en este telefono con Android Keystore."
                } else {
                    "Aviso: el Keystore no esta disponible en este dispositivo; las claves se guardan sin cifrar en el telefono."
                },
                style = MaterialTheme.typography.bodySmall,
                color = colors.textMuted,
            )
            Spacer(modifier = Modifier.height(12.dp))
            chain.forEachIndexed { index, entry ->
                val provider = ProviderRegistry.byId(entry.providerId) ?: return@forEachIndexed
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "${index + 1}. ${provider.name}",
                        style = MaterialTheme.typography.titleSmall,
                        color = colors.textPrimary,
                    )
                    Text(
                        text = provider.freeTierNote,
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textMuted,
                    )
                    Text(
                        text = "Modelo: ${entry.model} · Usos: ${usage[provider.id] ?: 0}",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textMuted,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    if (provider.needsUserKey) {
                        TextField(
                            value = keyInputs[provider.id].orEmpty(),
                            onValueChange = { keyInputs[provider.id] = it },
                            label = { Text("Clave de ${provider.name}") },
                            placeholder = { Text(if (hasKey[provider.id] == true) "Clave guardada" else "Pega tu clave aqui") },
                            visualTransformation = PasswordVisualTransformation(),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("router_key_input_${provider.id}"),
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = {
                                    settings.setKey(provider.id, keyInputs[provider.id].orEmpty())
                                    keyInputs[provider.id] = ""
                                    refresh()
                                },
                                enabled = keyInputs[provider.id].isNullOrBlank().not(),
                                modifier = Modifier.testTag("router_save_key_${provider.id}"),
                            ) {
                                Text("Guardar clave")
                            }
                            if (hasKey[provider.id] == true) {
                                OutlinedButton(
                                    onClick = {
                                        settings.removeKey(provider.id)
                                        refresh()
                                    },
                                    modifier = Modifier.testTag("router_delete_key_${provider.id}"),
                                ) {
                                    Text("Eliminar clave")
                                }
                            }
                        }
                    } else {
                        Text(
                            text = "Sin clave: usa el Firebase AI ya configurado en la app.",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.textMuted,
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = { settings.moveEntry(index, index - 1); refresh() },
                            enabled = index > 0,
                            modifier = Modifier.testTag("router_move_up_${provider.id}"),
                        ) {
                            Text("↑ Subir")
                        }
                        OutlinedButton(
                            onClick = { settings.moveEntry(index, index + 1); refresh() },
                            enabled = index < chain.lastIndex,
                            modifier = Modifier.testTag("router_move_down_${provider.id}"),
                        ) {
                            Text("↓ Bajar")
                        }
                    }
                }
                if (index < chain.lastIndex) Spacer(modifier = Modifier.height(16.dp))
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(
                    onClick = { settings.resetChain(); refresh() },
                    modifier = Modifier.testTag("router_reset_chain"),
                ) {
                    Text("Restablecer orden")
                }
                OutlinedButton(
                    onClick = { settings.resetUsage(); refresh() },
                    modifier = Modifier.testTag("router_reset_usage"),
                ) {
                    Text("Poner contadores a cero")
                }
            }
        }
    }
}
