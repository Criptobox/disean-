package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.A11yStrictness
import com.example.model.AgentRole
import com.example.model.AgentTeamSettings
import com.example.model.CssStrategy
import com.example.model.ThemeModePreference
import com.example.ui.components.TallerBotAvatar
import com.example.ui.components.roleAccentColor
import com.example.ui.components.roleMood
import com.example.ui.theme.ForgeOrange
import com.example.ui.theme.StudioTheme

@Composable
fun AgentsScreen(
    settings: AgentTeamSettings,
    onSaveSettings: (AgentTeamSettings) -> Unit,
    onOpenDrawer: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var cssStrategy by remember(settings) { mutableStateOf(settings.parsedCssStrategy()) }
    var themeMode by remember(settings) { mutableStateOf(settings.parsedThemeMode()) }
    var a11yMode by remember(settings) { mutableStateOf(settings.parsedA11y()) }
    var language by remember(settings) { mutableStateOf(settings.contentLanguage.ifBlank { "Español" }) }
    var archRules by remember(settings) { mutableStateOf(settings.customArchitectRules) }
    var designRules by remember(settings) { mutableStateOf(settings.customDesignerRules) }
    var devRules by remember(settings) { mutableStateOf(settings.customDevRules) }
    var qaRules by remember(settings) { mutableStateOf(settings.customQaRules) }
    var criticRules by remember(settings) { mutableStateOf(settings.customCriticRules) }

    LaunchedEffect(settings) {
        cssStrategy = settings.parsedCssStrategy()
        themeMode = settings.parsedThemeMode()
        a11yMode = settings.parsedA11y()
        language = settings.contentLanguage.ifBlank { "Español" }
        archRules = settings.customArchitectRules
        designRules = settings.customDesignerRules
        devRules = settings.customDevRules
        qaRules = settings.customQaRules
        criticRules = settings.customCriticRules
    }

    val colors = StudioTheme.colors
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            if (onOpenDrawer != null) {
                IconButton(
                    onClick = onOpenDrawer,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("drawer_menu_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Menu,
                        contentDescription = "Abrir menú lateral",
                        tint = colors.textPrimary
                    )
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Equipo de Agentes & Stack",
                    style = MaterialTheme.typography.headlineSmall,
                    color = colors.textPrimary
                )
                Text(
                    text = "Cada especialista tiene su propio rol y personalidad al construir tu web.",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary
                )
            }
        }

        Surface(
            color = colors.surface,
            shape = RoundedCornerShape(20.dp),
            border = BorderStroke(1.dp, colors.border),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Estrategia CSS por defecto", style = MaterialTheme.typography.titleSmall, color = colors.accentLabel)
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CssStrategy.entries.forEach { strategy ->
                        FilterChip(
                            selected = cssStrategy == strategy,
                            onClick = { cssStrategy = strategy },
                            label = { Text(strategy.label) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = colors.accentContainer,
                                selectedLabelColor = colors.accentLabel
                            )
                        )
                    }
                }

                Text("Tema visual (App y webs)", style = MaterialTheme.typography.titleSmall, color = colors.accentLabel)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ThemeModePreference.entries.forEach { mode ->
                        FilterChip(
                            selected = themeMode == mode,
                            onClick = { themeMode = mode },
                            label = { Text(mode.label) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = colors.accentContainer,
                                selectedLabelColor = colors.accentLabel
                            )
                        )
                    }
                }

                Text("Rigor de Accesibilidad (QA)", style = MaterialTheme.typography.titleSmall, color = colors.accentLabel)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    A11yStrictness.entries.forEach { strict ->
                        FilterChip(
                            selected = a11yMode == strict,
                            onClick = { a11yMode = strict },
                            label = { Text(strict.label) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = colors.accentContainer,
                                selectedLabelColor = colors.accentLabel
                            )
                        )
                    }
                }

                OutlinedTextField(
                    value = language,
                    onValueChange = { language = it.take(40) },
                    label = { Text("Idioma de contenido generado") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ForgeOrange,
                        unfocusedBorderColor = colors.border,
                        focusedContainerColor = colors.surfaceElevated,
                        unfocusedContainerColor = colors.surfaceElevated
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        AgentConfigCard(
            role = AgentRole.ARCHITECT,
            customRules = archRules,
            onCustomRulesChange = { archRules = it.take(1500) }
        )
        AgentConfigCard(
            role = AgentRole.DESIGNER,
            customRules = designRules,
            onCustomRulesChange = { designRules = it.take(1500) }
        )
        AgentConfigCard(
            role = AgentRole.DEVELOPER,
            customRules = devRules,
            onCustomRulesChange = { devRules = it.take(1500) }
        )
        AgentConfigCard(
            role = AgentRole.QA_REVIEWER,
            customRules = qaRules,
            onCustomRulesChange = { qaRules = it.take(1500) }
        )
        AgentConfigCard(
            role = AgentRole.CRITIC_JUDGE,
            customRules = criticRules,
            onCustomRulesChange = { criticRules = it.take(1500) }
        )

        Button(
            onClick = {
                onSaveSettings(
                    settings.copy(
                        cssStrategy = cssStrategy.name,
                        defaultThemeMode = themeMode.name,
                        contentLanguage = language.ifBlank { "Español" },
                        accessibilityStrictness = a11yMode.name,
                        customArchitectRules = archRules,
                        customDesignerRules = designRules,
                        customDevRules = devRules,
                        customQaRules = qaRules,
                        customCriticRules = criticRules
                    )
                )
            },
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = ForgeOrange, contentColor = Color.White),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("save_agent_settings_button")
        ) {
            Icon(Icons.Filled.Save, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text("Guardar Configuración", fontWeight = FontWeight.Bold)
        }

        Spacer(Modifier.height(16.dp))
    }
}

@Composable
private fun AgentConfigCard(
    role: AgentRole,
    customRules: String,
    onCustomRulesChange: (String) -> Unit
) {
    val colors = StudioTheme.colors
    val tint = roleAccentColor(role)
    Surface(
        color = colors.surface,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, tint.copy(alpha = 0.35f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TallerBotAvatar(
                    mood = roleMood(role),
                    roleHint = role,
                    size = 54.dp,
                    showAura = true
                )
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(role.title, style = MaterialTheme.typography.titleMedium, color = colors.textPrimary)
                    Surface(
                        color = tint.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = role.subtitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = tint,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }
            }
            Text(role.responsibility, style = MaterialTheme.typography.bodySmall, color = colors.textSecondary)
            OutlinedTextField(
                value = customRules,
                onValueChange = onCustomRulesChange,
                label = { Text("Directivas personalizadas (opcional)") },
                placeholder = { Text("Ej. Prioriza animaciones sutiles y tarjetas limpias...") },
                maxLines = 3,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = tint,
                    unfocusedBorderColor = colors.border,
                    focusedContainerColor = colors.surfaceElevated,
                    unfocusedContainerColor = colors.surfaceElevated
                ),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
