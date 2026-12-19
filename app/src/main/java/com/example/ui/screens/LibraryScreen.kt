package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.height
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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.AutoAwesomeMosaic
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DashboardCustomize
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.AlertDialog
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
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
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
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.ComponentTargetPlatform
import com.example.model.LibraryCategory
import com.example.ai.LibraryMatch
import com.example.model.LibraryComponent
import com.example.model.LibrarySource
import com.example.model.PageTemplate
import com.example.model.PageTemplatesCatalog
import com.example.model.ProjectCategory
import com.example.model.StarterLibraryCatalog
import com.example.model.StudioUiState
import com.example.model.ViewportMode
import com.example.ui.components.TallerBotHeroStage
import com.example.ui.components.LibraryThumbnail
import com.example.ui.components.TallerBotMood
import com.example.ui.components.SandboxedWebPreview
import com.example.ui.theme.ArchitectAmber
import com.example.ui.theme.DesignerViolet
import com.example.ui.theme.DeveloperCyan
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.ForgeOrange
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.QaEmerald
import com.example.ui.theme.StudioTheme

/** Biblioteca TallerUI crema; secciones anteriores tras filtros. */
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
    onToggleFavorite: (LibraryComponent) -> Unit = {},
    /** Brief que el usuario escribe para el agente Bibliotecario. */
    onSearchLibrarian: (String) -> Unit = {},
    /** Adjunta los N mejores aciertos al estudio. */
    onAttachLibrarianPicks: (Int) -> Unit = {},
    librarianMatches: List<LibraryMatch> = emptyList(),
    librarianLoading: Boolean = false,
    librarianQuery: String = "",
    onInsertTemplate: (PageTemplate) -> Unit = {},
    onInsertToCanvas: (LibraryComponent) -> Unit = {},
    onOpenDrawer: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    onUseBlocksInStudio: (List<LibraryComponent>) -> Unit = { blocks -> blocks.forEach(onUseInStudio) },
    onOpenIdea: () -> Unit = {},
    onOpenProjects: () -> Unit = {},
) {
    var legacyTab by remember { mutableStateOf<Int?>(null) }
    val tab = legacyTab
    if (tab == null) {
        CreamLibraryScreen(
            fallbackComponents = StarterLibraryCatalog.starterComponentsAll,
            onOpenDrawer = { onOpenDrawer?.invoke() },
            onOpenLegacy = { legacyTab = it },
            onUseBlocks = onUseBlocksInStudio,
            onOpenIdea = onOpenIdea,
            onOpenProjects = onOpenProjects,
        )
    } else {
        Column(Modifier.fillMaxSize().background(Color(0xFFF1EBDF))) {
            Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = { legacyTab = null }) { Text("← Biblioteca", color = Color(0xFF211D17), fontWeight = FontWeight.Bold) }
                Text("Plantillas · Mis piezas · Bibliotecario", color = Color(0xFF9E937A), fontSize = 12.sp)
            }
            Box(Modifier.weight(1f)) {
                LegacyLibraryScreen(
                    libraryState = libraryState,
                    onUseInStudio = onUseInStudio,
                    onSaveComponent = onSaveComponent,
                    onDeleteComponent = onDeleteComponent,
                    onToggleFavorite = onToggleFavorite,
                    onSearchLibrarian = onSearchLibrarian,
                    onAttachLibrarianPicks = onAttachLibrarianPicks,
                    librarianMatches = librarianMatches,
                    librarianLoading = librarianLoading,
                    librarianQuery = librarianQuery,
                    onInsertTemplate = onInsertTemplate,
                    onInsertToCanvas = onInsertToCanvas,
                    onOpenDrawer = onOpenDrawer,
                    modifier = modifier,
                    initialTab = tab,
                )
            }
        }
    }
}

@Composable
fun LegacyLibraryScreen(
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
    onToggleFavorite: (LibraryComponent) -> Unit = {},
    /** Brief que el usuario escribe para el agente Bibliotecario. */
    onSearchLibrarian: (String) -> Unit = {},
    /** Adjunta los N mejores aciertos al estudio. */
    onAttachLibrarianPicks: (Int) -> Unit = {},
    librarianMatches: List<LibraryMatch> = emptyList(),
    librarianLoading: Boolean = false,
    librarianQuery: String = "",
    onInsertTemplate: (PageTemplate) -> Unit = {},
    onInsertToCanvas: (LibraryComponent) -> Unit = {},
    onOpenDrawer: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    initialTab: Int = 0,
) {
    val colors = StudioTheme.colors
    var selectedTab by remember { mutableIntStateOf(initialTab) } // 0 = Starter, 1 = Templates, 2 = Personal
    var selectedCategory by remember { mutableStateOf<LibraryCategory?>(null) }
    var selectedPlatform by remember { mutableStateOf<ComponentTargetPlatform?>(null) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedTemplateCategory by remember { mutableStateOf<ProjectCategory?>(null) }
    var inspectingComponent by remember { mutableStateOf<LibraryComponent?>(null) }
    var inspectingTemplate by remember { mutableStateOf<PageTemplate?>(null) }
    var showCreateDialog by remember { mutableStateOf(false) }
    var pendingDelete by remember { mutableStateOf<LibraryComponent?>(null) }
    var librarianBrief by remember { mutableStateOf(librarianQuery) }

    val personalItems = (libraryState as? StudioUiState.Success)?.data.orEmpty()
    val starterItems = StarterLibraryCatalog.starterComponentsAll
    val activeSourceItems = if (selectedTab == 2) personalItems else starterItems

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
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
                Column {
                    Text(
                        text = "Biblioteca de Componentes",
                        style = MaterialTheme.typography.headlineSmall,
                        color = colors.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "${starterItems.size} diseños Web & APK · ${LibraryCategory.entries.size} categorías",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.accentLabel,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            Button(
                onClick = { showCreateDialog = true },
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ForgeOrange,
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("new_library_component_button")
            ) {
                Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Nuevo", fontWeight = FontWeight.Bold)
            }
        }

        // Sleek Pill Tab Selector
        val tabItems = listOf(
            "Catálogo (${starterItems.size})" to "library_tab_starter",
            "Plantillas (${PageTemplatesCatalog.templates.size})" to "library_tab_templates",
            "Mi Biblioteca (${personalItems.size})" to "library_tab_personal",
            "Agente IA" to "library_tab_librarian"
        )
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
                tabItems.forEachIndexed { idx, (label, tag) ->
                    val selected = selectedTab == idx
                    Surface(
                        color = if (selected) colors.accentContainer else Color.Transparent,
                        shape = RoundedCornerShape(50),
                        border = if (selected) BorderStroke(1.dp, ForgeOrange.copy(alpha = 0.65f)) else null,
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(50))
                            .clickable { selectedTab = idx }
                            .testTag(tag)
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                            color = if (selected) colors.accentLabel else colors.textSecondary,
                            textAlign = TextAlign.Center,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp)
                        )
                    }
                }
            }
        }

        if (selectedTab == 1) {
            val templateCategories = remember {
                PageTemplatesCatalog.templates.map { it.category }.distinct()
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = selectedTemplateCategory == null,
                    onClick = { selectedTemplateCategory = null },
                    label = { Text("Todas") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = colors.accentContainer,
                        selectedLabelColor = colors.accentLabel
                    ),
                    modifier = Modifier.testTag("template_filter_all")
                )
                templateCategories.forEach { cat ->
                    FilterChip(
                        selected = selectedTemplateCategory == cat,
                        onClick = {
                            selectedTemplateCategory = if (selectedTemplateCategory == cat) null else cat
                        },
                        label = { Text(cat.label) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = colors.accentContainer,
                            selectedLabelColor = colors.accentLabel
                        ),
                        modifier = Modifier.testTag("template_filter_${cat.name.lowercase()}")
                    )
                }
            }
        } else {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = {
                    Text(
                        text = "Buscar diseño (tipografía, login, barra, avatar, hero...)",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = null,
                        tint = colors.textMuted
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(
                            onClick = { searchQuery = "" },
                            modifier = Modifier.testTag("library_search_clear")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = "Limpiar búsqueda",
                                tint = colors.textSecondary
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ForgeOrange,
                    unfocusedBorderColor = colors.border,
                    focusedContainerColor = colors.surface,
                    unfocusedContainerColor = colors.surface
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("library_search_input")
            )

            // Platform filter row (Web / APK / Web & APK)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = selectedPlatform == null,
                    onClick = { selectedPlatform = null },
                    label = { Text("Todas las plataformas") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = DeveloperCyan.copy(alpha = 0.18f),
                        selectedLabelColor = DeveloperCyan
                    ),
                    modifier = Modifier.testTag("library_platform_all")
                )
                ComponentTargetPlatform.entries.forEach { platform ->
                    val platformTag = "library_platform_${platform.name.lowercase()}"
                    FilterChip(
                        selected = selectedPlatform == platform,
                        onClick = {
                            selectedPlatform = if (selectedPlatform == platform) null else platform
                        },
                        label = { Text(platform.label) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = DeveloperCyan.copy(alpha = 0.18f),
                            selectedLabelColor = DeveloperCyan
                        ),
                        modifier = Modifier.testTag(platformTag)
                    )
                }
            }

            // Category filter row with item counts
            val categoryCounts = remember(activeSourceItems, selectedPlatform) {
                val platformScoped = activeSourceItems.filter {
                    selectedPlatform == null || it.targetPlatform == selectedPlatform
                }
                LibraryCategory.entries.associateWith { cat ->
                    platformScoped.count { it.parsedCategory() == cat }
                }
            }
            val totalScopedCount = categoryCounts.values.sum()

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = selectedCategory == null,
                    onClick = { selectedCategory = null },
                    label = { Text("Todas ($totalScopedCount)") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = colors.accentContainer,
                        selectedLabelColor = colors.accentLabel
                    ),
                    modifier = Modifier.testTag("library_cat_all")
                )
                LibraryCategory.entries.forEach { cat ->
                    val count = categoryCounts[cat] ?: 0
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = { selectedCategory = if (selectedCategory == cat) null else cat },
                        label = { Text("${cat.label} ($count)") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = colors.accentContainer,
                            selectedLabelColor = colors.accentLabel
                        ),
                        modifier = Modifier.testTag("library_cat_${cat.name.lowercase()}")
                    )
                }
            }
        }

        when (selectedTab) {
            0 -> {
                val filtered = remember(starterItems, selectedCategory, selectedPlatform, searchQuery) {
                    filterComponents(
                        items = starterItems,
                        category = selectedCategory,
                        platform = selectedPlatform,
                        query = searchQuery
                    )
                }
                if (filtered.isEmpty()) {
                    EmptyFilteredLibraryState(
                        onResetFilters = {
                            selectedCategory = null
                            selectedPlatform = null
                            searchQuery = ""
                        }
                    )
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(bottom = 24.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.testTag("library_starter_list")
                    ) {
                        items(filtered, key = { it.id }) { item ->
                            LibraryItemCard(
                                item = item,
                                onPreview = { inspectingComponent = item },
                                onInsertToCanvas = { onInsertToCanvas(item) },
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
                }
            }

            1 -> {
                val filteredTemplates = remember(selectedTemplateCategory) {
                    PageTemplatesCatalog.templates.filter {
                        selectedTemplateCategory == null || it.category == selectedTemplateCategory
                    }
                }
                LazyColumn(
                    contentPadding = PaddingValues(bottom = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.testTag("templates_section_list")
                ) {
                    item(key = "templates_header_banner") {
                        Surface(
                            color = colors.surfaceElevated,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, colors.border),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AutoAwesomeMosaic,
                                    contentDescription = null,
                                    tint = ForgeOrange,
                                    modifier = Modifier.size(22.dp)
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Estructuras completas Web y APK",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = colors.textPrimary
                                    )
                                    Text(
                                        text = "Inserta una arquitectura completa directo al Editor Visual y personaliza cada bloque.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = colors.textSecondary
                                    )
                                }
                            }
                        }
                    }
                    items(filteredTemplates, key = { it.id }) { template ->
                        PageTemplateCard(
                            template = template,
                            onPreview = { inspectingTemplate = template },
                            onInsertIntoEditor = { onInsertTemplate(template) }
                        )
                    }
                }
            }

            // ── Pestaña 4: AGENTE BIBLIOTECARIO ──
            3 -> {
                LibrarianPanel(
                    brief = librarianBrief,
                    onBriefChange = { librarianBrief = it },
                    matches = librarianMatches,
                    isLoading = librarianLoading,
                    onSearch = { onSearchLibrarian(librarianBrief) },
                    onAttach = { count -> onAttachLibrarianPicks(count) },
                    onOpenDetail = { match -> inspectingComponent = match.component }
                )
            }
            2 -> {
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
                        val filtered = remember(libraryState.data, selectedCategory, selectedPlatform, searchQuery) {
                            filterComponents(
                                items = libraryState.data,
                                category = selectedCategory,
                                platform = selectedPlatform,
                                query = searchQuery
                            )
                        }
                        if (filtered.isEmpty()) {
                            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.padding(24.dp)
                                ) {
                                    TallerBotHeroStage(
                                        mood = TallerBotMood.DESIGNER_ACTIVE,
                                        speechText = "Guarda aquí tus piezas UI ✨",
                                        avatarSize = 90.dp
                                    )
                                    Text(
                                        text = if (libraryState.data.isEmpty()) {
                                            "Tu biblioteca personal está vacía"
                                        } else {
                                            "No hay coincidencias en tu biblioteca"
                                        },
                                        style = MaterialTheme.typography.titleMedium,
                                        color = colors.textPrimary,
                                        textAlign = TextAlign.Center
                                    )
                                    Text(
                                        text = "Guarda diseños del catálogo o crea tus propios snippets reutilizables.",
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
                                        onInsertToCanvas = { onInsertToCanvas(item) },
                                        onUseInStudio = { onUseInStudio(item) },
                                        onCloneToPersonal = null,
                                        onDelete = { pendingDelete = item },
                                        onToggleFavorite = { onToggleFavorite(item) }
                                    )
                                }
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
            onInsertToCanvas = {
                onInsertToCanvas(item)
                inspectingComponent = null
            },
            onUseInStudio = {
                onUseInStudio(item)
                inspectingComponent = null
            }
        )
    }

    inspectingTemplate?.let { template ->
        PageTemplatePreviewDialog(
            template = template,
            onDismiss = { inspectingTemplate = null },
            onInsertIntoEditor = {
                onInsertTemplate(template)
                inspectingTemplate = null
            }
        )
    }

    pendingDelete?.let { target ->
        ConfirmDeleteComponentDialog(
            component = target,
            onDismiss = { pendingDelete = null },
            onConfirm = {
                onDeleteComponent(target.id)
                pendingDelete = null
            }
        )
    }

    if (showCreateDialog) {
        CreateLibraryComponentDialog(
            onDismiss = { showCreateDialog = false },
            onSave = { name, cat, desc, html, css, js ->
                onSaveComponent(name, cat, desc, html, css, js)
                showCreateDialog = false
                selectedTab = 2
            }
        )
    }
}

private fun filterComponents(
    items: List<LibraryComponent>,
    category: LibraryCategory?,
    platform: ComponentTargetPlatform?,
    query: String
): List<LibraryComponent> {
    val normalized = query.trim().lowercase()
    return items.filter { item ->
        val matchesCategory = category == null || item.parsedCategory() == category
        val matchesPlatform = platform == null || item.targetPlatform == platform
        val matchesQuery = normalized.isEmpty() ||
            item.name.lowercase().contains(normalized) ||
            item.description.lowercase().contains(normalized) ||
            item.variantTag.lowercase().contains(normalized) ||
            item.parsedCategory().label.lowercase().contains(normalized)
        matchesCategory && matchesPlatform && matchesQuery
    }
}

@Composable
private fun EmptyFilteredLibraryState(
    onResetFilters: () -> Unit
) {
    val colors = StudioTheme.colors
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.padding(24.dp)
        ) {
            Text(
                text = "Sin diseños para este filtro",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
            Text(
                text = "Prueba limpiando la búsqueda o cambiando la plataforma seleccionada.",
                style = MaterialTheme.typography.bodySmall,
                color = colors.textSecondary,
                textAlign = TextAlign.Center
            )
            OutlinedButton(
                onClick = onResetFilters,
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, ForgeOrange),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("library_clear_filters_button")
            ) {
                Text("Limpiar filtros", color = ForgeOrange, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun LibraryItemCard(
    item: LibraryComponent,
    onPreview: () -> Unit,
    onInsertToCanvas: () -> Unit,
    onUseInStudio: () -> Unit,
    onCloneToPersonal: (() -> Unit)?,
    onDelete: (() -> Unit)?,
    onToggleFavorite: (() -> Unit)? = null
) {
    val colors = StudioTheme.colors
    val platformColor = when (item.targetPlatform) {
        ComponentTargetPlatform.WEB -> DeveloperCyan
        ComponentTargetPlatform.APK -> QaEmerald
        ComponentTargetPlatform.WEB_AND_APK -> ArchitectAmber
    }
    val palette = remember(item.id, item.cssSnippet) { item.paletteColors(5) }
    val lineCount = remember(item.id, item.htmlSnippet, item.cssSnippet, item.jsSnippet) {
        item.codeLineCount()
    }

    Surface(
        color = colors.surface,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, colors.border),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onPreview)
            .testTag("library_item_card_${item.id}")
    ) {
        Column {
            // ── Miniatura viva del componente (render real, cacheada como Bitmap) ──
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(132.dp)
            ) {
                LibraryThumbnail(
                    component = item,
                    modifier = Modifier.fillMaxSize()
                )
                // Insignias sobre la miniatura
                Row(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    MiniTag(text = item.parsedCategory().label, color = DesignerViolet)
                    MiniTag(text = item.targetPlatform.label, color = platformColor)
                }
                if (item.jsSnippet.isNotBlank()) {
                    Surface(
                        color = Color(0xCC0C0D11),
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, colors.borderStrong),
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(8.dp)
                    ) {
                        Text(
                            text = "JS",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = QaEmerald,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                        )
                    }
                }
                if (onToggleFavorite != null) {
                    IconButton(
                        onClick = onToggleFavorite,
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(4.dp)
                            .minimumInteractiveComponentSize()
                            .testTag("library_fav_${item.id}")
                    ) {
                        Icon(
                            imageVector = if (item.isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                            contentDescription = if (item.isFavorite) "Quitar de favoritos" else "Marcar favorito",
                            tint = if (item.isFavorite) ErrorCoral else colors.textSecondary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier.padding(start = 14.dp, end = 14.dp, top = 10.dp, bottom = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = item.name,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = colors.textPrimary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "$lineCount ln",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.textMuted
                    )
                }

                Text(
                    text = item.description.ifBlank { "Componente reutilizable" },
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                // Paleta extraída del CSS: información de color de un vistazo.
                Row(
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    palette.forEach { hex ->
                        Box(
                            modifier = Modifier
                                .size(14.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(parseHexColor(hex, colors.borderStrong))
                        )
                    }
                    if (item.variantTag.isNotBlank()) {
                        Spacer(Modifier.width(2.dp))
                        Text(
                            text = item.variantTag,
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.textMuted,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Spacer(Modifier.weight(1f))
                    if (item.source == LibrarySource.CATALOG) {
                        Text(
                            text = "Catálogo",
                            style = MaterialTheme.typography.labelSmall,
                            color = QaEmerald
                        )
                    } else if (item.usageCount > 0) {
                        Text(
                            text = "usado ${item.usageCount}×",
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.textMuted
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onPreview,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, colors.border),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                        modifier = Modifier
                            .weight(0.9f)
                            .minimumInteractiveComponentSize()
                            .testTag("library_preview_${item.id}")
                    ) {
                        Icon(Icons.Filled.Visibility, contentDescription = null, modifier = Modifier.size(15.dp), tint = colors.textPrimary)
                        Spacer(Modifier.width(4.dp))
                        Text("Ver", color = colors.textPrimary, maxLines = 1, softWrap = false, fontSize = 12.sp)
                    }
                    OutlinedButton(
                        onClick = onInsertToCanvas,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, DeveloperCyan.copy(alpha = 0.65f)),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                        modifier = Modifier
                            .weight(1.15f)
                            .minimumInteractiveComponentSize()
                            .testTag("library_to_canvas_${item.id}")
                    ) {
                        Icon(Icons.Filled.DashboardCustomize, contentDescription = null, modifier = Modifier.size(15.dp), tint = DeveloperCyan)
                        Spacer(Modifier.width(4.dp))
                        Text("Al Lienzo", color = DeveloperCyan, fontWeight = FontWeight.SemiBold, maxLines = 1, softWrap = false, fontSize = 12.sp)
                    }
                    Button(
                        onClick = onUseInStudio,
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ForgeOrange,
                            contentColor = Color.White
                        ),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                        modifier = Modifier
                            .weight(0.95f)
                            .minimumInteractiveComponentSize()
                            .testTag("library_use_${item.id}")
                    ) {
                        Icon(Icons.Filled.AddLink, contentDescription = null, modifier = Modifier.size(15.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Usar", fontWeight = FontWeight.Bold, maxLines = 1, softWrap = false, fontSize = 12.sp)
                    }
                    if (onCloneToPersonal != null) {
                        IconButton(
                            onClick = onCloneToPersonal,
                            modifier = Modifier.minimumInteractiveComponentSize()
                        ) {
                            Icon(Icons.Filled.BookmarkAdd, contentDescription = "Guardar en Mi Biblioteca", tint = QaEmerald)
                        }
                    }
                    if (onDelete != null) {
                        IconButton(
                            onClick = onDelete,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("library_delete_${item.id}")
                        ) {
                            Icon(Icons.Filled.DeleteOutline, contentDescription = "Eliminar", tint = ErrorCoral)
                        }
                    }
                }
            }
        }
    }
}

/** Etiqueta pequeña sobre la miniatura. */
@Composable
private fun MiniTag(text: String, color: Color) {
    Surface(
        color = Color(0xCC0C0D11),
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, color.copy(alpha = 0.55f))
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = color,
            maxLines = 1,
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
        )
    }
}

/** Convierte "#rrggbb" en Color de Compose sin lanzar si viene mal formado. */
private fun parseHexColor(hex: String, fallback: Color): Color = runCatching {
    Color(android.graphics.Color.parseColor(hex))
}.getOrDefault(fallback)

/**
 * Confirmación antes de borrar. El borrado es recuperable (soft delete + snackbar Deshacer),
 * pero se pide confirmación igualmente porque el botón está junto a "Usar".
 */
@Composable
private fun ConfirmDeleteComponentDialog(
    component: LibraryComponent,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    val colors = StudioTheme.colors
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = colors.surface,
        title = {
            Text(
                text = "¿Eliminar «${component.name}»?",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = if (component.source == LibrarySource.CATALOG) {
                        "Es una pieza del catálogo del sistema: podrás recuperarla desde «Deshacer» o volviendo a sembrar el catálogo."
                    } else {
                        "La pieza saldrá de tu biblioteca. Podrás deshacerlo durante unos segundos desde el aviso inferior."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary
                )
                Text(
                    text = "Proyectos ya creados no se modifican.",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.textMuted
                )
            }
        },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(containerColor = ErrorCoral, contentColor = Color(0xFF2A0707)),
                shape = RoundedCornerShape(50),
                modifier = Modifier.testTag("confirm_delete_component")
            ) {
                Icon(Icons.Filled.DeleteOutline, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text("Eliminar", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar", color = colors.textSecondary)
            }
        }
    )
}


/**
 * Agente Bibliotecario: recibe un brief y devuelve los diseños que mejor lo resuelven,
 * con puntuación y motivo. Todo en local (BM25 sobre los 240 diseños), sin coste de tokens.
 */
@Composable
private fun LibrarianPanel(
    brief: String,
    onBriefChange: (String) -> Unit,
    matches: List<LibraryMatch>,
    isLoading: Boolean,
    onSearch: () -> Unit,
    onAttach: (Int) -> Unit,
    onOpenDetail: (LibraryMatch) -> Unit
) {
    val colors = StudioTheme.colors
    val suggestions = remember {
        listOf(
            "Landing para app de finanzas con precios y testimonios",
            "Dashboard con métricas, gráficos y tabla de usuarios",
            "Tienda con carrito, filtros y ficha de producto",
            "Portafolio con galería de proyectos y contacto"
        )
    }

    LazyColumn(
        contentPadding = PaddingValues(bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.testTag("librarian_panel")
    ) {
        item {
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
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Agente Bibliotecario",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = colors.textPrimary
                        )
                        Spacer(Modifier.weight(1f))
                        Surface(
                            color = colors.accentContainer,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "0 tokens",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = colors.accentLabel,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                    Text(
                        text = "Describe qué necesitas y el agente elige entre los ${StarterLibraryCatalog.totalCount} diseños de la biblioteca.",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textSecondary
                    )
                    OutlinedTextField(
                        value = brief,
                        onValueChange = onBriefChange,
                        placeholder = { Text("Ej: landing con precios, testimonios y login social") },
                        minLines = 2,
                        maxLines = 4,
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ForgeOrange,
                            unfocusedBorderColor = colors.border,
                            focusedTextColor = colors.textPrimary,
                            unfocusedTextColor = colors.textPrimary
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("librarian_brief_input")
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = onSearch,
                            enabled = !isLoading,
                            shape = RoundedCornerShape(50),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ForgeOrange,
                                contentColor = Color.White
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("librarian_search_button")
                        ) {
                            if (isLoading) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(16.dp),
                                    color = Color.White,
                                    strokeWidth = 2.dp
                                )
                            } else {
                                Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Buscar diseños", fontWeight = FontWeight.Bold)
                            }
                        }
                        if (matches.isNotEmpty()) {
                            OutlinedButton(
                                onClick = { onAttach(3) },
                                shape = RoundedCornerShape(50),
                                border = BorderStroke(1.dp, QaEmerald.copy(alpha = 0.6f)),
                                modifier = Modifier.testTag("librarian_attach_button")
                            ) {
                                Text("Adjuntar 3", color = QaEmerald, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }

        if (matches.isEmpty()) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Prueba con:",
                        style = MaterialTheme.typography.labelMedium,
                        color = colors.textMuted
                    )
                    suggestions.forEach { suggestion ->
                        Surface(
                            color = colors.surface,
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, colors.border),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .clickable {
                                    onBriefChange(suggestion)
                                }
                        ) {
                            Text(
                                text = suggestion,
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.textSecondary,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }
            }
        } else {
            item {
                Text(
                    text = "${matches.size} diseños propuestos · mejor coincidencia ${matches.first().score}/100",
                    style = MaterialTheme.typography.labelMedium,
                    color = colors.textMuted
                )
            }
            items(matches, key = { it.component.id }) { match ->
                Surface(
                    color = colors.surface,
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(
                        1.dp,
                        if (match.score >= 85) ForgeOrange.copy(alpha = 0.5f) else colors.border
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable { onOpenDetail(match) }
                        .testTag("librarian_match_${match.component.id}")
                ) {
                    Row(modifier = Modifier.padding(10.dp)) {
                        LibraryThumbnail(
                            component = match.component,
                            modifier = Modifier
                                .width(96.dp)
                                .height(64.dp)
                        )
                        Spacer(Modifier.width(12.dp))
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = match.component.name,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = colors.textPrimary,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = match.reason,
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.textSecondary,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            // Barra de score
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(5.dp)
                                    .clip(RoundedCornerShape(50))
                                    .background(colors.surfaceHighest)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(match.score / 100f)
                                        .height(5.dp)
                                        .clip(RoundedCornerShape(50))
                                        .background(
                                            if (match.score >= 85) ForgeOrange else DeveloperCyan
                                        )
                                )
                            }
                        }
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = match.score.toString(),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (match.score >= 85) ForgeOrange else DeveloperCyan
                        )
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
    onInsertToCanvas: () -> Unit,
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
                .padding(16.dp)
                .testTag("component_inspector_dialog"),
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
                            fontWeight = FontWeight.Bold,
                            color = colors.textPrimary
                        )
                        Text(
                            text = "${component.parsedCategory().label} · ${component.targetPlatform.label} · ${component.codeLineCount()} líneas",
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.accentLabel
                        )
                        // Paleta real extraída del CSS del componente.
                        Row(
                            modifier = Modifier.padding(top = 6.dp),
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            component.paletteColors(6).forEach { hex ->
                                Box(
                                    modifier = Modifier
                                        .size(15.dp)
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(parseHexColor(hex, colors.border))
                                )
                            }
                            if (component.jsSnippet.isNotBlank()) {
                                Spacer(Modifier.width(4.dp))
                                Text("+JS", style = MaterialTheme.typography.labelSmall, color = QaEmerald)
                            }
                        }
                    }
                    val clipboard = androidx.compose.ui.platform.LocalClipboardManager.current
                    IconButton(
                        onClick = {
                            clipboard.setText(
                                androidx.compose.ui.text.AnnotatedString(
                                    buildString {
                                        appendLine("/* ${component.name} — TallerUI */")
                                        appendLine(component.htmlSnippet)
                                        appendLine("<style>")
                                        appendLine(component.cssSnippet)
                                        appendLine("</style>")
                                        if (component.jsSnippet.isNotBlank()) {
                                            appendLine("<script>")
                                            appendLine(component.jsSnippet)
                                            appendLine("</script>")
                                        }
                                    }
                                )
                            )
                        },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("inspector_copy_all")
                    ) {
                        Icon(
                            Icons.Filled.ContentCopy,
                            contentDescription = "Copiar HTML + CSS + JS",
                            tint = colors.textSecondary
                        )
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.minimumInteractiveComponentSize()
                    ) {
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
                    horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.End)
                ) {
                    OutlinedButton(
                        onClick = onInsertToCanvas,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, DeveloperCyan),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("inspector_to_canvas_button")
                    ) {
                        Icon(Icons.Filled.DashboardCustomize, contentDescription = null, modifier = Modifier.size(18.dp), tint = DeveloperCyan)
                        Spacer(Modifier.width(6.dp))
                        Text("Al Lienzo", color = DeveloperCyan, fontWeight = FontWeight.Bold)
                    }
                    Button(
                        onClick = onUseInStudio,
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ForgeOrange,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("inspector_attach_button")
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

@Composable
private fun PageTemplateCard(
    template: PageTemplate,
    onPreview: () -> Unit,
    onInsertIntoEditor: () -> Unit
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
            .testTag("template_card_${template.id}")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = DesignerViolet.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = template.category.label,
                            style = MaterialTheme.typography.labelSmall,
                            color = DesignerViolet,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Surface(
                        color = colors.accentContainer,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = template.tag,
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.accentLabel,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Layers,
                        contentDescription = null,
                        tint = QaEmerald,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = "${template.blocks.size} bloques",
                        style = MaterialTheme.typography.labelSmall,
                        color = QaEmerald,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Text(
                text = template.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
            Text(
                text = template.description,
                style = MaterialTheme.typography.bodySmall,
                color = colors.textSecondary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                template.blocks.forEachIndexed { idx, block ->
                    Surface(
                        color = colors.surfaceElevated,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, colors.border)
                    ) {
                        Text(
                            text = "${idx + 1}. ${block.title}",
                            style = MaterialTheme.typography.labelSmall,
                            fontSize = 11.sp,
                            color = colors.textPrimary,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = onPreview,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, colors.border),
                    modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .testTag("template_preview_${template.id}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Visibility,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = colors.textPrimary
                    )
                    Spacer(Modifier.width(6.dp))
                    Text("Vista Previa", color = colors.textPrimary, maxLines = 1)
                }
                Button(
                    onClick = onInsertIntoEditor,
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ForgeOrange,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .weight(1.25f)
                        .minimumInteractiveComponentSize()
                        .testTag("template_insert_${template.id}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.AddLink,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text("Insertar en Editor", fontWeight = FontWeight.Bold, maxLines = 1)
                }
            }
        }
    }
}

@Composable
private fun PageTemplatePreviewDialog(
    template: PageTemplate,
    onDismiss: () -> Unit,
    onInsertIntoEditor: () -> Unit
) {
    val colors = StudioTheme.colors
    BackHandler(onBack = onDismiss)
    val previewBundle = remember(template.id) { template.toPreviewBundle() }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .testTag("template_preview_dialog"),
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
                            text = template.name,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = colors.textPrimary
                        )
                        Text(
                            text = "${template.category.label} · ${template.blocks.size} bloques",
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.accentLabel
                        )
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("template_dialog_close")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = "Cerrar vista previa de plantilla",
                            tint = colors.textPrimary
                        )
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(colors.surfaceElevated)
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    template.blocks.forEachIndexed { idx, block ->
                        Surface(
                            color = colors.surface,
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, colors.border)
                        ) {
                            Text(
                                text = "${idx + 1}. ${block.title}",
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.textSecondary,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(12.dp)
                ) {
                    SandboxedWebPreview(
                        title = template.name,
                        htmlCode = previewBundle.htmlCode,
                        cssCode = previewBundle.cssCode,
                        jsCode = previewBundle.jsCode,
                        viewportMode = ViewportMode.DESKTOP,
                        reloadNonce = 0,
                        onConsoleLog = {},
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(colors.surface)
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.End
                ) {
                    Button(
                        onClick = onInsertIntoEditor,
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ForgeOrange,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("template_dialog_insert")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.AddLink,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text("Insertar en Editor", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
