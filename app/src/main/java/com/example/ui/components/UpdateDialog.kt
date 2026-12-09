package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.SystemUpdate
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.ui.theme.DeveloperCyan
import com.example.ui.theme.ForgeOrange
import com.example.ui.theme.QaEmerald
import com.example.ui.theme.StudioTheme
import com.example.update.AppUpdateInfo

/** Estado en el que se encuentra el flujo de actualización. */
enum class UpdatePhase { AVAILABLE, DOWNLOADING, READY_TO_INSTALL, NEEDS_PERMISSION, FAILED }

/**
 * Diálogo de actualización: cuenta qué trae la versión nueva, descarga el APK dentro
 * de la app y ofrece instalarlo. No manda a nadie al navegador.
 */
@Composable
fun UpdateDialog(
    info: AppUpdateInfo,
    phase: UpdatePhase,
    progress: Float,
    errorMessage: String? = null,
    onDownload: () -> Unit,
    onInstall: () -> Unit,
    onOpenPermissionSettings: () -> Unit,
    onDismiss: () -> Unit,
    canDismiss: Boolean = true
) {
    val colors = StudioTheme.colors
    Dialog(
        onDismissRequest = { if (canDismiss) onDismiss() },
        properties = DialogProperties(dismissOnBackPress = canDismiss, dismissOnClickOutside = canDismiss)
    ) {
        Surface(
            color = colors.surface,
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, colors.border),
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
                .testTag("update_dialog")
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        color = ForgeOrange.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.SystemUpdate,
                            contentDescription = null,
                            tint = ForgeOrange,
                            modifier = Modifier
                                .padding(10.dp)
                                .size(24.dp)
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Nueva versión ${info.versionName}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = colors.textPrimary
                        )
                        Text(
                            text = if (info.mandatory) "Actualización obligatoria" else "Actualización disponible",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (info.mandatory) ForgeOrange else colors.textSecondary
                        )
                    }
                }

                if (info.changelog.isNotEmpty()) {
                    Surface(
                        color = colors.surfaceElevated,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, colors.border),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "Qué hay de nuevo",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = colors.accentLabel
                            )
                            info.changelog.take(6).forEach { line ->
                                Row {
                                    Text(
                                        text = "·  ",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = ForgeOrange
                                    )
                                    Text(
                                        text = line,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = colors.textSecondary
                                    )
                                }
                            }
                        }
                    }
                }

                when (phase) {
                    UpdatePhase.DOWNLOADING -> {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            LinearProgressIndicator(
                                progress = { progress.coerceIn(0f, 1f) },
                                color = ForgeOrange,
                                trackColor = colors.surfaceHighest,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                            )
                            Text(
                                text = if (progress > 0f) "Descargando… ${(progress * 100).toInt()}%"
                                else "Preparando la descarga…",
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.textSecondary
                            )
                        }
                    }

                    UpdatePhase.READY_TO_INSTALL -> StatusRow(
                        icon = Icons.Filled.CheckCircle,
                        tint = QaEmerald,
                        title = "Descarga completa",
                        subtitle = "Android pedirá confirmación para instalar el APK."
                    )

                    UpdatePhase.NEEDS_PERMISSION -> StatusRow(
                        icon = Icons.Filled.SystemUpdate,
                        tint = DeveloperCyan,
                        title = "Falta un permiso",
                        subtitle = "Permite «Instalar apps desconocidas» para TallerUI y vuelve aquí."
                    )

                    UpdatePhase.FAILED -> StatusRow(
                        icon = Icons.Filled.SystemUpdate,
                        tint = colors.textMuted,
                        title = "No se pudo actualizar",
                        subtitle = errorMessage ?: "Revisa tu conexión e inténtalo otra vez."
                    )

                    UpdatePhase.AVAILABLE -> Unit
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (canDismiss) {
                        TextButton(
                            onClick = onDismiss,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = "Ahora no",
                                color = colors.textSecondary,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Button(
                        onClick = when (phase) {
                            UpdatePhase.READY_TO_INSTALL -> onInstall
                            UpdatePhase.NEEDS_PERMISSION -> onOpenPermissionSettings
                            else -> onDownload
                        },
                        enabled = phase != UpdatePhase.DOWNLOADING,
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (phase == UpdatePhase.READY_TO_INSTALL) QaEmerald else ForgeOrange,
                            contentColor = if (phase == UpdatePhase.READY_TO_INSTALL) Color(0xFF04231A) else Color.White
                        ),
                        modifier = Modifier
                            .weight(1.4f)
                            .testTag("update_action_button")
                    ) {
                        when (phase) {
                            UpdatePhase.DOWNLOADING -> {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(16.dp),
                                    color = Color.White,
                                    strokeWidth = 2.dp
                                )
                            }

                            UpdatePhase.READY_TO_INSTALL -> {
                                Icon(Icons.Filled.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Instalar ahora", fontWeight = FontWeight.Bold)
                            }

                            UpdatePhase.NEEDS_PERMISSION -> {
                                Text("Abrir ajustes", fontWeight = FontWeight.Bold)
                            }

                            else -> {
                                Icon(Icons.Filled.CloudDownload, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = if (phase == UpdatePhase.FAILED) "Reintentar" else "Descargar",
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                Text(
                    text = "Se descarga dentro de la app · APK firmado con la clave generada por CI",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.textMuted
                )
            }
        }
    }
}

@Composable
private fun StatusRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tint: Color,
    title: String,
    subtitle: String
) {
    val colors = StudioTheme.colors
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .background(tint.copy(alpha = 0.14f), RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(18.dp))
        }
        Spacer(Modifier.width(10.dp))
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = colors.textSecondary
            )
        }
    }
}
