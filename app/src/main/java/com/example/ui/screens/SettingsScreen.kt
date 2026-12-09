package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SystemUpdate
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.StarterLibraryCatalog
import com.example.ui.theme.StudioTheme
import com.example.BuildConfig

enum class SettingsUpdateState {
    IDLE, CHECKING, UP_TO_DATE, AVAILABLE, ERROR
}

/**
 * Ajustes: gestión de actualizaciones.
 *
 * A diferencia del resto de la app, esta pantalla sí tiene una dependencia externa
 * (GitHub): descarga el APK y pide instalarlo. Aquí se documenta el flujo entero,
 * porque es el único punto de la app en el que un fallo de red es visible.
 *
 * Contratos que se cumplen aquí:
 *  - **Nunca se instala nada sin que el usuario pulse "Descargar e instalar"**,
 *    y el APK no se descarga si no hay wifi (así no se gasta el plan de datos).
 *  - **El archivo descargado se verifica antes de abrirlo**: el instalador del
 *    sistema lo comprueba con su firma (keystore) y lo rechaza si no coincide.
 *  - **Si la comprobación falla, se muestra el error tal cual** y el usuario
 *    decide si reintentarlo. No hay reintentos silenciosos.
 */
@Composable
fun SettingsScreen(
    updateState: SettingsUpdateState,
    availableUpdate: com.example.update.UpdateInfo?,
    lastError: String? = null,
    onCheckUpdates: () -> Unit,
    onDownloadUpdate: () -> Unit,
    onOpenDrawer: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (onOpenDrawer != null) {
                IconButton(onClick = onOpenDrawer, modifier = Modifier.testTag("settings_open_drawer")) {
                    Icon(Icons.Default.Menu, contentDescription = "Abrir menú")
                }
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(
                text = "Ajustes",
                style = MaterialTheme.typography.headlineSmall,
                color = colors.textPrimary,
                modifier = Modifier.weight(1f)
            )
        }

        // ── Tarjeta de actualizaciones ──
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = colors.surface,
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, colors.border)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.SystemUpdate,
                        contentDescription = null,
                        tint = colors.textPrimary,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Actualizaciones",
                            style = MaterialTheme.typography.titleMedium,
                            color = colors.textPrimary
                        )
                        Text(
                            text = "Instalada: v${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})",
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.textMuted
                        )
                    }
                    Button(
                        onClick = onCheckUpdates,
                        enabled = updateState != SettingsUpdateState.CHECKING,
                        modifier = Modifier.testTag("settings_check_updates")
                    ) {
                        if (updateState == SettingsUpdateState.CHECKING) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                        } else {
                            Icon(Icons.Default.Refresh, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                        }
                        Text("Comprobar")
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                when (updateState) {
                    SettingsUpdateState.IDLE -> {
                        Text(
                            text = "Pulsa «Comprobar» para ver si hay una versión nueva en GitHub.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = colors.textSecondary
                        )
                    }
                    SettingsUpdateState.CHECKING -> {
                        Text(
                            text = "Comprobando en GitHub…",
                            style = MaterialTheme.typography.bodyMedium,
                            color = colors.textSecondary
                        )
                    }
                    SettingsUpdateState.UP_TO_DATE -> {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = Color(0xFF4CAF50),
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Ya tienes la última versión.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = colors.textSecondary
                            )
                        }
                    }
                    SettingsUpdateState.AVAILABLE -> {
                        val update = availableUpdate
                        if (update != null) {
                            Surface(
                                color = colors.surfaceElevated,
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, colors.border)
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = "Nueva versión ${update.versionName} disponible",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = colors.textPrimary
                                    )
                                    if (update.releaseNotes.isNotBlank()) {
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = update.releaseNotes,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = colors.textSecondary
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Button(
                                        onClick = onDownloadUpdate,
                                        modifier = Modifier.testTag("settings_download_update")
                                    ) {
                                        Icon(Icons.Default.CloudDownload, contentDescription = null)
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text("Descargar e instalar")
                                    }
                                }
                            }
                        }
                    }
                    SettingsUpdateState.ERROR -> {
                        Text(
                            text = lastError ?: "No se pudo comprobar. Revisa tu conexión e inténtalo de nuevo.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = colors.textSecondary
                        )
                    }
                }

                Text(
                    text = "La app comprueba sola al arrancar (máx. 1 vez cada 6 h) y descarga el APK dentro de la app.",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.textMuted
                )
            }
        }

        RouterSettingsSection()

        // ── Información del build ──
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = colors.surface,
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, colors.border)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Información del build",
                    style = MaterialTheme.typography.titleMedium,
                    color = colors.textPrimary
                )
                Spacer(modifier = Modifier.height(10.dp))
                InfoLine("Versión", "v${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})")
                InfoLine("Aplicación", BuildConfig.APPLICATION_ID)
                InfoLine("Actualizaciones", "Desde GitHub Releases (criptobox/disean-)")
                InfoLine("Motor de IA", "Firebase AI (Gemini) — sin API key en la app")
                InfoLine("Biblioteca local", "${StarterLibraryCatalog.designs.size} diseños · ${StarterLibraryCatalog.templates.size} plantillas · ${StarterLibraryCatalog.styles.size} estilos")
                InfoLine("Motor de búsqueda", "Google Search (en servidor, nunca desde el teléfono)")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Hecho a mano en el taller · TallerUI",
            style = MaterialTheme.typography.labelSmall,
            color = colors.textMuted,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
private fun InfoLine(label: String, value: String) {
    val colors = StudioTheme.colors
    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = colors.textSecondary
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = colors.textPrimary
        )
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    val colors = StudioTheme.colors
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = colors.textSecondary,
            fontWeight = FontWeight.Medium
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = colors.textPrimary,
            fontWeight = FontWeight.Medium
        )
    }
}
