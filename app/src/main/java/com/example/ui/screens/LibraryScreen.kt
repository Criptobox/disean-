package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddLink
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.LibraryCategory
import com.example.model.LibraryComponent
import com.example.model.StarterLibraryCatalog
import com.example.model.StudioUiState
import com.example.model.ViewportMode
import com.example.ui.components.ForgeBotHeroStage
import com.example.ui.components.ForgeBotMood
import com.example.ui.components.SandboxedWebPreview
import com.example.ui.theme.DesignerViolet
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.ForgeOrange
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.QaEmerald
import com.example.ui.theme.StudioTheme

@Composable
fun LibraryScreen(
    libraryState: StudioUiState<List<LibraryComponent>>,
    onUseInStudio: (LibraryComponent) -> Unit,
    onSaveComponent: (
        name: String,
        category: LibraryCategory,
        description: String,
        html: String,
        css: String,
        js: String
    ) -> Unit,
    onDeleteComponent: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    var selectedTab by remember { mutableIntStateOf(0) } // 0 = Starter, 1 = Personal
    var selectedCategory by remember { mutableStateOf<LibraryCategory?>(null) }
    var inspectingComponent by remember { mutableStateOf<LibraryComponent?>(null) }
    var showCreateDialog by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Biblioteca de Diseño",
                style = MaterialTheme.typography.headlineSmall,
                color = colors.textPrimary
            )
            Button(
                onClick = { showCreateDialog = true },
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ForgeOrange,
                    contentColor = Color.White
                ),
                modifier = Modifier.testTag("new_library_component_button")
            ) {
                Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Nuevo", fontWeight = FontWeight.Bold)
            }
        }

        // Sleek Pill Tab Selector
        val personalCount = (libraryState as? StudioUiState.Success)?.data?.size ?: 0
        Surface(
            color = colors.surface,
            shape = RoundedCornerShape(50),
            border = BorderStroke(1.dp, colors.border),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                listOf("Plantillas Base", "Mi Biblioteca ($personalCount)").forEachIndexed { idx, label ->
                    val selected = selectedTab == idx
                    Surface(
                        color = if (selected) colors.accentContainer else Color.Transparent,
                        shape = RoundedCornerShape(50),
                        border = if (selected) BorderStroke(1.dp, ForgeOrange.copy(alpha = 0.65f)) else null,
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(50))
                            .clickable { selectedTab = idx }
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (selected) colors.accentLabel else colors.textSecondary,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(vertical = 9.dp)
                        )
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = selectedCategory == null,
                onClick = { selectedCategory = null },
                label = { Text("Todas") },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = colors.accentContainer,
                    selectedLabelColor = colors.accentLabel
                )
            )
            LibraryCategory.entries.forEach { cat ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = if (selectedCategory == cat) null else cat },
                    label = { Text(cat.label) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = colors.accentContainer,
                        selectedLabelColor = colors.accentLabel
                    )
                )
            }
        }

        if (selectedTab == 0) {
            val filtered = remember(selectedCategory) {
                StarterLibraryCatalog.starterComponents.filter {
                    selectedCategory == null || it.parsedCategory() == selectedCategory
                }
            }
            LazyColumn(
                contentPadding = PaddingValues(bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filtered, key = { it.id }) { item ->
                    LibraryItemCard(
                        item = item,
                        onPreview = { inspectingComponent = item },
                        onUseInStudio = { onUseInStudio(item) },
                        onCloneToPersonal = {
                            onSaveComponent(
                                item.name,
                                item.parsedCategory(),
                                item.description,
                                item.htmlSnippet,
                                item.cssSnippet,
                                item.jsSnippet
                            )
                        },
                        onDelete = null
                    )
                }
            }
        } else {
            when (libraryState) {
                is StudioUiState.Loading -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = ForgeOrange)
                    }
                }
                is StudioUiState.Error -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(libraryState.message, color = ErrorCoral)
                    }
                }
                is StudioUiState.Success -> {
                    val filtered = remember(libraryState.data, selectedCategory) {
                        libraryState.data.filter {
                            selectedCategory == null || it.parsedCategory() == selectedCategory
                        }
                    }
                    if (filtered.isEmpty()) {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.padding(24.dp)
                            ) {
                                ForgeBotHeroStage(
                                    mood = ForgeBotMood.DESIGNER_ACTIVE,
                                    speechText = "Guarda aquí tus piezas UI ✨",
                                    avatarSize = 90.dp
                                )
                                Text(
                                    text = "Tu biblioteca personal está vacía",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = colors.textPrimary,
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = "Guarda plantillas base o crea tus propios snippets reutilizables.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = colors.textSecondary,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(bottom = 24.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(filtered, key = { it.id }) { item ->
                                LibraryItemCard(
                                    item = item,
                                    onPreview = { inspectingComponent = item },
                                    onUseInStudio = { onUseInStudio(item) },
                                    onCloneToPersonal = null,
                                    onDelete = { onDeleteComponent(item.id) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    inspectingComponent?.let { item ->
        ComponentInspectorDialog(
            component = item,
            onDismiss = { inspectingComponent = null },
            onUseInStudio = {
                onUseInStudio(item)
                inspectingComponent = null
            }
        )
    }

    if (showCreateDialog) {
        CreateLibraryComponentDialog(
            onDismiss = { showCreateDialog = false },
            onSave = { name, cat, desc, html, css, js ->
                onSaveComponent(name, cat, desc, html, css, js)
                showCreateDialog = false
                selectedTab = 1
            }
        )
    }
}

@Composable
private fun LibraryItemCard(
    item: LibraryComponent,
    onPreview: () -> Unit,
    onUseInStudio: () -> Unit,
    onCloneToPersonal: (() -> Unit)?,
    onDelete: (() -> Unit)?
) {
    val colors = StudioTheme.colors
    Surface(
        color = colors.surface,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, colors.border),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onPreview)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = DesignerViolet.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = item.parsedCategory().label,
                        style = MaterialTheme.typography.labelSmall,
                        color = DesignerViolet,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                if (item.starterTemplate) {
                    Text("Plantilla Base", style = MaterialTheme.typography.labelSmall, color = colors.textMuted)
                } else {
                    Text("Guardado", style = MaterialTheme.typography.labelSmall, color = QaEmerald)
                }
            }

            Text(
                text = item.name,
                style = MaterialTheme.typography.titleMedium,
                color = colors.textPrimary
            )
            Text(
                text = item.description.ifBlank { "Componente reutilizable" },
                style = MaterialTheme.typography.bodySmall,
                color = colors.textSecondary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = onPreview,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, colors.border),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Filled.Visibility, contentDescription = null, modifier = Modifier.size(16.dp), tint = colors.textPrimary)
                    Spacer(Modifier.width(6.dp))
                    Text("Ver", color = colors.textPrimary)
                }
                Button(
                    onClick = onUseInStudio,
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ForgeOrange,
                        contentColor = Color.White
                    ),
                    modifier = Modifier.weight(1.2f)
                ) {
                    Icon(Icons.Filled.AddLink, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Usar", fontWeight = FontWeight.Bold)
                }
                if (onCloneToPersonal != null) {
                    IconButton(onClick = onCloneToPersonal) {
                        Icon(Icons.Filled.BookmarkAdd, contentDescription = "Guardar en Mi Biblioteca", tint = QaEmerald)
                    }
                }
                if (onDelete != null) {
                    IconButton(onClick = onDelete) {
                        Icon(Icons.Filled.DeleteOutline, contentDescription = "Eliminar", tint = ErrorCoral)
                    }
                }
            }
        }
    }
}

@Composable
private fun ComponentInspectorDialog(
    component: LibraryComponent,
    onDismiss: () -> Unit,
    onUseInStudio: () -> Unit
) {
    val colors = StudioTheme.colors
    BackHandler(onBack = onDismiss)
    var tab by remember { mutableIntStateOf(0) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            shape = RoundedCornerShape(22.dp),
            color = colors.bg,
            border = BorderStroke(1.dp, colors.border)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(colors.surface)
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = component.name,
                            style = MaterialTheme.typography.titleMedium,
                            color = colors.textPrimary
                        )
                        Text(
                            text = component.parsedCategory().label,
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.accentLabel
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Filled.Close, contentDescription = "Cerrar", tint = colors.textPrimary)
                    }
                }

                TabRow(selectedTabIndex = tab, containerColor = colors.surface) {
                    Tab(selected = tab == 0, onClick = { tab = 0 }, text = { Text("Vista Previa") })
                    Tab(selected = tab == 1, onClick = { tab = 1 }, text = { Text("HTML") })
                    Tab(selected = tab == 2, onClick = { tab = 2 }, text = { Text("CSS") })
                    Tab(selected = tab == 3, onClick = { tab = 3 }, text = { Text("JS") })
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(12.dp)
                ) {
                    if (tab == 0) {
                        SandboxedWebPreview(
                            title = component.name,
                            htmlCode = component.htmlSnippet,
                            cssCode = "body{background:#0c0d11;color:#f4f5f8;padding:12px;}\n" + component.cssSnippet,
                            jsCode = component.jsSnippet,
                            viewportMode = ViewportMode.DESKTOP,
                            reloadNonce = 0,
                            onConsoleLog = {},
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        val codeText = when (tab) {
                            1 -> component.htmlSnippet
                            2 -> component.cssSnippet
                            else -> component.jsSnippet.ifBlank { "// Sin JavaScript" }
                        }
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(RoundedCornerShape(14.dp))
                                .background(colors.surfaceElevated)
                                .padding(12.dp)
                                .verticalScroll(rememberScrollState())
                        ) {
                            Text(
                                text = codeText,
                                fontFamily = JetBrainsMonoFontFamily,
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.textPrimary
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(colors.surface)
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.End
                ) {
                    Button(
                        onClick = onUseInStudio,
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ForgeOrange,
                            contentColor = Color.White
                        )
                    ) {
                        Icon(Icons.Filled.AddLink, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Adjuntar al Estudio", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun CreateLibraryComponentDialog(
    onDismiss: () -> Unit,
    onSave: (String, LibraryCategory, String, String, String, String) -> Unit
) {
    val colors = StudioTheme.colors
    BackHandler(onBack = onDismiss)
    var name by remember { mutableStateOf("") }
    var category by remember { mutableStateOf(LibraryCategory.WIDGET_JS) }
    var description by remember { mutableStateOf("") }
    var html by remember { mutableStateOf("<div class=\"card\">Nuevo componente</div>") }
    var css by remember { mutableStateOf(".card { padding: 16px; border-radius: 12px; background: #15161d; color: #f4f5f8; }") }
    var js by remember { mutableStateOf("") }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(22.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.border)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Guardar Componente en Biblioteca",
                    style = MaterialTheme.typography.titleLarge,
                    color = colors.textPrimary
                )

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it.take(100) },
                    label = { Text("Nombre del componente") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ForgeOrange, unfocusedBorderColor = colors.border),
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    LibraryCategory.entries.forEach { cat ->
                        FilterChip(
                            selected = category == cat,
                            onClick = { category = cat },
                            label = { Text(cat.label) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = colors.accentContainer,
                                selectedLabelColor = colors.accentLabel
                            )
                        )
                    }
                }

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it.take(600) },
                    label = { Text("Descripción") },
                    maxLines = 2,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ForgeOrange, unfocusedBorderColor = colors.border),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = html,
                    onValueChange = { html = it },
                    label = { Text("HTML") },
                    maxLines = 4,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ForgeOrange, unfocusedBorderColor = colors.border),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = css,
                    onValueChange = { css = it },
                    label = { Text("CSS") },
                    maxLines = 4,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ForgeOrange, unfocusedBorderColor = colors.border),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = js,
                    onValueChange = { js = it },
                    label = { Text("JavaScript (opcional)") },
                    maxLines = 4,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = ForgeOrange, unfocusedBorderColor = colors.border),
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    OutlinedButton(onClick = onDismiss) { Text("Cancelar") }
                    Spacer(Modifier.width(8.dp))
                    Button(
                        onClick = { onSave(name, category, description, html, css, js) },
                        enabled = name.isNotBlank(),
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(containerColor = ForgeOrange, contentColor = Color.White)
                    ) {
                        Text("Guardar", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
