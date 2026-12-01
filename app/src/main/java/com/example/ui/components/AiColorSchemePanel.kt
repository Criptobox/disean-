package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AiColorSchemeOption
import com.example.model.AiColorSchemeUiState
import com.example.model.CanvasLayoutBlock
import com.example.ui.theme.DesignerViolet
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.ForgeOrange
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.QaEmerald
import com.example.ui.theme.StudioTheme

internal fun parseHexColorOrNull(hex: String): Color? {
    val trimmed = hex.trim()
    if (trimmed.isBlank()) return null
    val normalized = if (trimmed.startsWith("#")) trimmed else "#$trimmed"
    return runCatching { Color(android.graphics.Color.parseColor(normalized)) }.getOrNull()
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AiColorSchemeGeneratorSection(
    selectedBlock: CanvasLayoutBlock,
    colorSchemeState: AiColorSchemeUiState,
    onGenerateColorSchemes: (String) -> Unit,
    onApplyColorScheme: (String, AiColorSchemeOption) -> Unit,
    onDismissColorSchemeError: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    var moodPrompt by rememberSaveable { mutableStateOf("") }
    val isLoading = colorSchemeState is AiColorSchemeUiState.Loading

    Surface(
        color = colors.surface,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, DesignerViolet.copy(alpha = 0.45f)),
        modifier = modifier
            .fillMaxWidth()
            .testTag("ai_color_scheme_section")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Filled.AutoAwesome,
                        contentDescription = null,
                        tint = DesignerViolet,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "Esquema de color con IA",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = colors.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                if (selectedBlock.customCss.schemeName.isNotBlank()) {
                    Surface(
                        color = DesignerViolet.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, DesignerViolet.copy(alpha = 0.4f))
                    ) {
                        Text(
                            text = selectedBlock.customCss.schemeName,
                            style = MaterialTheme.typography.labelSmall,
                            color = DesignerViolet,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
            }

            OutlinedTextField(
                value = moodPrompt,
                onValueChange = { moodPrompt = it.take(140) },
                label = { Text("Estilo o ambiente (ej. Ciber neón, Editorial cálido)") },
                singleLine = true,
                enabled = !isLoading,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = DesignerViolet,
                    unfocusedBorderColor = colors.border
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("ai_color_mood_input")
            )

            val quickMoods = listOf(
                "neon" to "Neón Tech",
                "editorial" to "Editorial Cálido",
                "minimal" to "Minimal Claro",
                "obsidian" to "Lujo Obsidian"
            )
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                quickMoods.forEach { (slug, label) ->
                    val selected = moodPrompt.equals(label, ignoreCase = true)
                    Surface(
                        onClick = { moodPrompt = label },
                        enabled = !isLoading,
                        color = if (selected) DesignerViolet.copy(alpha = 0.18f) else colors.surfaceElevated,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(
                            1.dp,
                            if (selected) DesignerViolet else colors.border
                        ),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("ai_color_mood_chip_$slug")
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (selected) DesignerViolet else colors.textSecondary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }
            }

            Button(
                onClick = { onGenerateColorSchemes(moodPrompt) },
                enabled = !isLoading,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = DesignerViolet,
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("ai_color_generate_button")
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        color = Color.White,
                        strokeWidth = 2.dp,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Generando esquemas con IA...", fontWeight = FontWeight.Bold)
                } else {
                    Icon(
                        imageVector = Icons.Filled.Palette,
                        contentDescription = null,
                        modifier = Modifier.size(17.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "Generar paletas para ${selectedBlock.element.title}",
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            when (colorSchemeState) {
                is AiColorSchemeUiState.Error -> {
                    Surface(
                        color = ErrorCoral.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, ErrorCoral.copy(alpha = 0.5f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("ai_color_error_banner")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = colorSchemeState.message,
                                style = MaterialTheme.typography.bodySmall,
                                color = ErrorCoral,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(
                                onClick = onDismissColorSchemeError,
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("ai_color_error_dismiss")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Close,
                                    contentDescription = "Cerrar error de paleta IA",
                                    tint = ErrorCoral,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }

                is AiColorSchemeUiState.Success -> {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("ai_color_results_list"),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        colorSchemeState.schemes.forEachIndexed { idx, scheme ->
                            val isApplied = selectedBlock.customCss.schemeName == scheme.name &&
                                selectedBlock.customCss.backgroundHex.equals(scheme.backgroundHex, ignoreCase = true)
                            AiColorSchemeOptionCard(
                                index = idx,
                                scheme = scheme,
                                isApplied = isApplied,
                                onApply = { onApplyColorScheme(selectedBlock.instanceId, scheme) }
                            )
                        }
                    }
                }

                AiColorSchemeUiState.Idle, AiColorSchemeUiState.Loading -> Unit
            }
        }
    }
}

@Composable
private fun AiColorSchemeOptionCard(
    index: Int,
    scheme: AiColorSchemeOption,
    isApplied: Boolean,
    onApply: () -> Unit
) {
    val colors = StudioTheme.colors
    val swatches = listOf(
        scheme.backgroundHex,
        scheme.surfaceHex,
        scheme.accentHex,
        scheme.textHex,
        scheme.borderHex
    )

    Surface(
        color = colors.surfaceElevated,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(
            width = if (isApplied) 1.5.dp else 1.dp,
            color = if (isApplied) QaEmerald else colors.border
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("ai_color_scheme_card_$index")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = scheme.name,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = colors.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = scheme.rationale,
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textSecondary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(Modifier.width(8.dp))
                Surface(
                    onClick = onApply,
                    color = if (isApplied) QaEmerald.copy(alpha = 0.16f) else ForgeOrange,
                    shape = RoundedCornerShape(50),
                    border = if (isApplied) BorderStroke(1.dp, QaEmerald.copy(alpha = 0.6f)) else null,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("ai_color_apply_$index")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        if (isApplied) {
                            Icon(
                                imageVector = Icons.Filled.Check,
                                contentDescription = null,
                                tint = QaEmerald,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                        Text(
                            text = if (isApplied) "Aplicado" else "Aplicar",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (isApplied) QaEmerald else Color.White
                        )
                    }
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                swatches.forEach { hex ->
                    val swatchColor = parseHexColorOrNull(hex) ?: colors.surfaceHighest
                    Box(
                        modifier = Modifier
                            .size(18.dp)
                            .clip(CircleShape)
                            .background(swatchColor)
                            .border(1.dp, colors.borderStrong, CircleShape)
                    )
                }
                Spacer(Modifier.width(4.dp))
                Text(
                    text = "${scheme.backgroundHex} · ${scheme.accentHex} · ${scheme.textHex}",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 10.sp,
                    color = colors.textMuted,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
