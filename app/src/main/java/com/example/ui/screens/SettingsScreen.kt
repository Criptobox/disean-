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
import com.example.BuildConfig
import com.example.ui.theme.DesignerViolet
import com.example.ui.theme.DeveloperCyan
import com.example.ui.theme.ForgeOrange
import com.example.ui.theme.QaEmerald
import com.example.ui.theme.StudioTheme
import com.example.model.StarterLibraryCatalog
import com.example.update.AppUpdateInfo

/** Estados de la tarjeta de actualización dentro de Ajustes. */
enum class SettingsUpdateState { IDLE, CHECKING, UP_TO_DATE, AVAILABLE, ERROR }

/**
 * Pantalla de Ajustes. De momento su función principal es el control de
 * actualizaciones: comprobar a mano, ver la versión instalada y descargar
 * la nueva sin salir de la app.
 */
@Composable
fun SettingsScreen(
    updateState: SettingsUpdateState,
    availableUpdate: AppUpdateInfo?,
    lastError: String? = null,
    onCheckUpdates: () -> Unit,
    onDownloadUpdate: (AppUpdateInfo) -> Unit,
    onOpenDrawer: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (onOpenDrawer != null) {
                IconButton(onClick = onOpenDrawer) {
                    Icon(Icons.Filled.Menu, contentDescription = "Menú", tint = colors.textPrimary)
                }
            }
            Column {
                Text(
                    text = "Ajustes",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = colors.textPrimary
                )
                Text(
                    text = "Versión y preferencias de la app",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.textSecondary
                )
            }
        }

        // ── Tarjeta de actualizaciones ──
        Surface(
            color = colors.surface,
            shape = RoundedCornerShape(20.dp),
            border = BorderStroke(1.dp, colors.border),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("settings_update_card")
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(ForgeOrange.copy(alpha = 0.14f), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Filled.SystemUpdate,
                            contentDescription = null,
                            tint = ForgeOrange,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Actualizaciones",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = colors.textPrimary
                        )
                        Text(
                            text = "Instalada: v${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})",
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.textSecondary
                        )
                    }
                }

                when (updateState) {
                    SettingsUpdateState.CHECKING -> Row(verticalAlignment = Alignment.CenterVertically) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(16.dp),
                            color = ForgeOrange,
                            strokeWidth = 2.dp
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "Buscando actualizaciones…",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.textSecondary
                        )
                    }
                    
                    SettingsUpdateState.UP_TO_DATE -> InfoRow(
                        text = "Tienes la última versión",
                        tint = QaEmerald,
                        icon = Icons.Filled.CheckCircle
                    )
                    
                    SettingsUpdateState.ERROR -> InfoRow(
                        text = lastError ?: "No se pudo comprobar. Revisa tu conexión.",
                        tint = colors.textMuted,
                        icon = Icons.Filled.Refresh
                    )
                    
                    SettingsUpdateState.AVAILABLE -> {
                        availableUpdate?.let { info ->
                            Surface(
                                color = colors.surfaceElevated,
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, ForgeOrange.copy(alpha = 0.45f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = "Disponible la v${info.versionName}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = colors.textPrimary
                                    )
                                    info.changelog.take(5).forEach { line ->
                                        Text(
                                            text = "· $line",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = colors.textSecondary
                                        )
                                    }
                                }
                            }
                            Button(
                                onClick = { onDownloadUpdate(info) },
                                shape = RoundedCornerShape(50),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = ForgeOrange,
                                    contentColor = Color.White
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("settings_download_update")
                            ) {
                                Icon(Icons.Filled.CloudDownload, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text("Descargar e instalar", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                    
                    SettingsUpdateState.IDLE -> Unit
                }

                if (updateState != SettingsUpdateState.CHECKING && updateState != SettingsUpdateState.AVAILABLE) {
                    Button(
                        onClick = onCheckUpdates,
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colors.surfaceHighest,
                            contentColor = colors.textPrimary
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("settings_check_updates")
                    ) {
                        Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Buscar actualizaciones", fontWeight = FontWeight.SemiBold)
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
            color = colors.surface,
            shape = RoundedCornerShape(20.dp),
            border = BorderStroke(1.dp, colors.border),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Información",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = colors.textPrimary
                )
                InfoLine("Versión", "${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})")
                InfoLine("Canal", if (BuildConfig.DEBUG) "Depuración (APK de GitHub)" else "Producción")
                InfoLine("Aplicación", BuildConfig.APPLICATION_ID)
                InfoLine("Biblioteca", "${StarterLibraryCatalog.totalCount} diseños · ${com.example.model.LibraryCategory.entries.size} categorías", DesignerViolet)
                InfoLine("Exportación", "Web + APK", DeveloperCyan)
            }
        }

        Spacer(Modifier.height(24.dp))
        Text(
            text = "Hecho a mano en el taller · TallerUI",
            style = MaterialTheme.typography.labelSmall,
            color = colors.textMuted,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun InfoRow(
    text: String,
    tint: Color,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    val colors = StudioTheme.colors
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(7.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = colors.textSecondary
        )
    }
}

@Composable
private fun InfoLine(label: String, value: String, valueColor: Color? = null) {
    val colors = StudioTheme.colors
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = colors.textMuted
        )
        Text(
            text = value,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = valueColor ?: colors.textPrimary
        )
    }
}
