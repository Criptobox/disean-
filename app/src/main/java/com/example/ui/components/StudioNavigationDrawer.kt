package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ViewList
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.DesignServices
import androidx.compose.material.icons.filled.DragIndicator
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.FolderCopy
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Label
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.SmartButton
import androidx.compose.material.icons.filled.TextFields
import androidx.compose.material.icons.filled.Title
import androidx.compose.material.icons.filled.ViewStream
import androidx.compose.material.icons.filled.WebAsset
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material.icons.outlined.DesignServices
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.FolderCopy
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Widgets
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.AgentTeamSettings
import com.example.model.ComponentDefinition
import com.example.model.ThemeModePreference
import com.example.model.WebComponentDefinitionsCatalog
import com.example.model.WebElementKind
import com.example.ui.theme.ArchitectAmber
import com.example.ui.theme.DesignerViolet
import com.example.ui.theme.DeveloperCyan
import com.example.ui.theme.ForgeOrange
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.QaEmerald
import com.example.ui.theme.SpaceGroteskFontFamily
import com.example.ui.theme.StudioTheme
import com.example.viewmodel.StudioWorkspaceState

sealed class StudioDestination(
    val route: String,
    val label: String,
    val subtitle: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    data object VisualEditor : StudioDestination(
        route = "visual_editor",
        label = "Editor Visual",
        subtitle = "Estudio IA, vista previa y código",
        selectedIcon = Icons.Filled.DesignServices,
        unselectedIcon = Icons.Outlined.DesignServices
    )

    data object ComponentLibrary : StudioDestination(
        route = "library",
        label = "Biblioteca de Componentes",
        subtitle = "Plantillas base y snippets UI",
        selectedIcon = Icons.Filled.Widgets,
        unselectedIcon = Icons.Outlined.Widgets
    )

    data object Projects : StudioDestination(
        route = "projects",
        label = "Mis Proyectos",
        subtitle = "Historial y webs guardadas",
        selectedIcon = Icons.Filled.FolderCopy,
        unselectedIcon = Icons.Outlined.FolderCopy
    )

    data object Settings : StudioDestination(
        route = "settings",
        label = "Ajustes",
        subtitle = "Actualizaciones y preferencias",
        selectedIcon = Icons.Filled.Settings,
        unselectedIcon = Icons.Outlined.Settings
    )

    data object Runs : StudioDestination(
        route = "runs",
        label = "Ejecuciones",
        subtitle = "Log de cada pasada del equipo",
        selectedIcon = Icons.Filled.History,
        unselectedIcon = Icons.Outlined.History
    )

    data object Trash : StudioDestination(
        route = "trash",
        label = "Papelera",
        subtitle = "Recuperar lo que borraste",
        selectedIcon = Icons.Filled.DeleteOutline,
        unselectedIcon = Icons.Outlined.DeleteOutline
    )

    data object Agents : StudioDestination(
        route = "agents",
        label = "Agentes IA",
        subtitle = "Configuración del equipo",
        selectedIcon = Icons.Filled.Groups,
        unselectedIcon = Icons.Outlined.Groups
    )

    companion object {
        val primaryDestinations: List<StudioDestination> by lazy {
            listOf(
                VisualEditor,
                ComponentLibrary
            )
        }

        val secondaryDestinations: List<StudioDestination> by lazy {
            listOf(
                Projects,
                Trash,
                Runs,
                Agents,
                Settings
            )
        }

        fun fromRoute(route: String): StudioDestination = when (route) {
            ComponentLibrary.route -> ComponentLibrary
            Projects.route -> Projects
            Trash.route -> Trash
            Agents.route -> Agents
            Runs.route -> Runs
            Settings.route -> Settings
            else -> VisualEditor
        }
    }
}

@Composable
fun StudioModalDrawerSheet(
    currentDest: StudioDestination,
    workspace: StudioWorkspaceState,
    settings: AgentTeamSettings,
    libraryCount: Int,
    projectsCount: Int,
    /** Cuántas piezas hay en la papelera: si es 0, el destino no muestra número. */
    trashCount: Int = 0,
    onSelectDestination: (StudioDestination) -> Unit,
    onNewProject: () -> Unit,
    onCycleThemeMode: () -> Unit,
    onCloseDrawer: () -> Unit,
    componentDefinitions: List<ComponentDefinition> = WebComponentDefinitionsCatalog.items,
    onStartDragComponent: (ComponentDefinition, Offset) -> Unit = { _, _ -> },
    onDragComponentMove: (Offset) -> Unit = {},
    onEndDragComponent: () -> Unit = {},
    onCancelDragComponent: () -> Unit = {},
    onTapComponent: (ComponentDefinition) -> Unit = {},
    onDrawerWidthMeasured: (Float) -> Unit = {}
) {
    val colors = StudioTheme.colors
    ModalDrawerSheet(
        drawerContainerColor = colors.surface,
        drawerContentColor = colors.textPrimary,
        windowInsets = WindowInsets.safeDrawing,
        modifier = Modifier
            .width(310.dp)
            .onGloballyPositioned { coords ->
                onDrawerWidthMeasured(coords.positionInRoot().x + coords.size.width.toFloat())
            }
            .testTag("studio_navigation_drawer_sheet")
    ) {
        StudioDrawerContent(
            currentDest = currentDest,
            workspace = workspace,
            settings = settings,
            libraryCount = libraryCount,
            projectsCount = projectsCount,
            trashCount = trashCount,
            componentDefinitions = componentDefinitions,
            onSelectDestination = onSelectDestination,
            onNewProject = onNewProject,
            onCycleThemeMode = onCycleThemeMode,
            onCloseDrawer = onCloseDrawer,
            onStartDragComponent = onStartDragComponent,
            onDragComponentMove = onDragComponentMove,
            onEndDragComponent = onEndDragComponent,
            onCancelDragComponent = onCancelDragComponent,
            onTapComponent = onTapComponent
        )
    }
}

@Composable
private fun StudioDrawerContent(
    currentDest: StudioDestination,
    workspace: StudioWorkspaceState,
    settings: AgentTeamSettings,
    libraryCount: Int,
    projectsCount: Int,
    trashCount: Int,
    componentDefinitions: List<ComponentDefinition>,
    onSelectDestination: (StudioDestination) -> Unit,
    onNewProject: () -> Unit,
    onCycleThemeMode: () -> Unit,
    onCloseDrawer: () -> Unit,
    onStartDragComponent: (ComponentDefinition, Offset) -> Unit,
    onDragComponentMove: (Offset) -> Unit,
    onEndDragComponent: () -> Unit,
    onCancelDragComponent: () -> Unit,
    onTapComponent: (ComponentDefinition) -> Unit
) {
    val colors = StudioTheme.colors
    var isGridView by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxHeight()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 14.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                // Logo de marca (VectorDrawable de la celda + chispa). El bot se queda
                // para el hero y los estados de los agentes, no para la identidad.
                Image(
                    painter = painterResource(R.drawable.brand_logo),
                    contentDescription = null,
                    modifier = Modifier
                        .size(40.dp)
                        .testTag("brand_logo_drawer")
                )
                Column {
                    Text(
                        text = stringResource(R.string.app_name),
                        fontFamily = SpaceGroteskFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 19.sp,
                        color = colors.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "Editor Visual & Biblioteca",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.accentLabel,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            IconButton(
                onClick = onCloseDrawer,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("drawer_close_button")
            ) {
                Icon(
                    imageVector = Icons.Filled.Close,
                    contentDescription = stringResource(R.string.drawer_close_menu),
                    tint = colors.textSecondary
                )
            }
        }

        Surface(
            color = colors.surfaceElevated,
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, colors.borderStrong),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = workspace.currentBundle?.title?.ifBlank { workspace.selectedCategory.label }
                        ?: "Borrador · ${workspace.selectedCategory.label}",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.textPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = colors.accentContainer,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = if (workspace.currentBundle != null) "Con vista previa" else "Listo para crear",
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.accentLabel,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    if (workspace.attachedComponents.isNotEmpty()) {
                        Surface(
                            color = DesignerViolet.copy(alpha = 0.16f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "${workspace.attachedComponents.size} adj.",
                                style = MaterialTheme.typography.labelSmall,
                                color = DesignerViolet,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                }
            }
        }

        Button(
            onClick = onNewProject,
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = ForgeOrange,
                contentColor = Color.White
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("drawer_new_project_button")
        ) {
            Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.drawer_new_project),
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            text = stringResource(R.string.drawer_section_workspace),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = colors.textMuted,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
        )

        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            StudioDestination.primaryDestinations.forEach { dest ->
                val badgeText = when (dest) {
                    StudioDestination.ComponentLibrary -> libraryCount.toString()
                    else -> null
                }
                DrawerDestinationItem(
                    destination = dest,
                    selected = currentDest == dest,
                    badgeText = badgeText,
                    onClick = { onSelectDestination(dest) }
                )
            }
        }

        HorizontalDivider(color = colors.border)

        Text(
            text = stringResource(R.string.drawer_section_management),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = colors.textMuted,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
        )

        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            StudioDestination.secondaryDestinations.forEach { dest ->
                val badgeText = when (dest) {
                    StudioDestination.Projects -> if (projectsCount > 0) projectsCount.toString() else null
                    StudioDestination.Trash -> if (trashCount > 0) trashCount.toString() else null
                    else -> null
                }
                DrawerDestinationItem(
                    destination = dest,
                    selected = currentDest == dest,
                    badgeText = badgeText,
                    onClick = { onSelectDestination(dest) }
                )
            }
        }

        HorizontalDivider(color = colors.border)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 8.dp, end = 2.dp, top = 2.dp, bottom = 2.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.drawer_section_web_elements),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = colors.textMuted
                )
                Text(
                    text = "Arrastrar al lienzo",
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 10.sp,
                    color = colors.accentLabel
                )
            }

            DrawerComponentViewToggle(
                isGridView = isGridView,
                onSelectGridView = { isGridView = it }
            )
        }

        if (isGridView) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("drawer_web_components_grid"),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                componentDefinitions.chunked(2).forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        rowItems.forEach { definition ->
                            DraggableDrawerComponentGridCard(
                                definition = definition,
                                onStartDrag = onStartDragComponent,
                                onDragMove = onDragComponentMove,
                                onEndDrag = onEndDragComponent,
                                onCancelDrag = onCancelDragComponent,
                                onTap = { onTapComponent(definition) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        repeat(2 - rowItems.size) {
                            Spacer(Modifier.weight(1f))
                        }
                    }
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("drawer_web_components_list"),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                componentDefinitions.forEach { definition ->
                    DraggableDrawerComponentItem(
                        definition = definition,
                        onStartDrag = onStartDragComponent,
                        onDragMove = onDragComponentMove,
                        onEndDrag = onEndDragComponent,
                        onCancelDrag = onCancelDragComponent,
                        onTap = { onTapComponent(definition) }
                    )
                }
            }
        }

        Spacer(Modifier.weight(1f))

        HorizontalDivider(color = colors.border)

        val themeMode = settings.parsedThemeMode()
        Surface(
            onClick = onCycleThemeMode,
            color = colors.surfaceElevated,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, colors.border),
            modifier = Modifier
                .fillMaxWidth()
                .minimumInteractiveComponentSize()
                .testTag("drawer_theme_toggle")
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = if (themeMode == ThemeModePreference.LIGHT) {
                            Icons.Filled.LightMode
                        } else {
                            Icons.Filled.DarkMode
                        },
                        contentDescription = null,
                        tint = if (themeMode == ThemeModePreference.LIGHT) ForgeOrange else colors.accentLabel,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "Tema: ${themeMode.label}",
                        style = MaterialTheme.typography.labelLarge,
                        color = colors.textPrimary
                    )
                }
                Text(
                    text = settings.parsedCssStrategy().label.substringBefore(" "),
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.textMuted
                )
            }
        }
    }
}

@Composable
private fun DrawerDestinationItem(
    destination: StudioDestination,
    selected: Boolean,
    badgeText: String?,
    onClick: () -> Unit
) {
    val colors = StudioTheme.colors
    NavigationDrawerItem(
        selected = selected,
        onClick = onClick,
        icon = {
            Icon(
                imageVector = if (selected) destination.selectedIcon else destination.unselectedIcon,
                contentDescription = null,
                modifier = Modifier.size(22.dp)
            )
        },
        label = {
            Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                Text(
                    text = destination.label,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = destination.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    fontSize = 11.sp,
                    color = if (selected) colors.accentLabel else colors.textMuted,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        },
        badge = badgeText?.let { count ->
            {
                Surface(
                    color = if (selected) ForgeOrange.copy(alpha = 0.22f) else colors.surfaceHighest,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = count,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (selected) ForgeOrange else colors.textSecondary,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
            }
        },
        shape = RoundedCornerShape(16.dp),
        colors = NavigationDrawerItemDefaults.colors(
            selectedContainerColor = colors.accentContainer,
            selectedIconColor = ForgeOrange,
            selectedTextColor = colors.textPrimary,
            unselectedContainerColor = Color.Transparent,
            unselectedIconColor = colors.textMuted,
            unselectedTextColor = colors.textSecondary
        ),
        modifier = Modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize()
            .testTag("drawer_nav_${destination.route}")
    )
}

fun componentDefinitionIcon(kind: WebElementKind): ImageVector = when (kind) {
    WebElementKind.BUTTON -> Icons.Filled.SmartButton
    WebElementKind.TEXT_FIELD -> Icons.Filled.TextFields
    WebElementKind.IMAGE -> Icons.Filled.Image
    WebElementKind.CARD -> Icons.Filled.CreditCard
    WebElementKind.BADGE -> Icons.Filled.Label
    WebElementKind.TYPOGRAPHY -> Icons.Filled.Title
    WebElementKind.LOGIN -> Icons.Filled.Lock
    WebElementKind.BOTTOM_BAR -> Icons.Filled.ViewStream
    WebElementKind.AVATAR -> Icons.Filled.AccountCircle
    WebElementKind.NAVBAR -> Icons.Filled.WebAsset
    WebElementKind.HERO -> Icons.Filled.AutoAwesome
}

fun componentDefinitionAccent(kind: WebElementKind): Color = when (kind) {
    WebElementKind.BUTTON -> ForgeOrange
    WebElementKind.TEXT_FIELD -> DeveloperCyan
    WebElementKind.IMAGE -> DesignerViolet
    WebElementKind.CARD -> QaEmerald
    WebElementKind.BADGE -> ArchitectAmber
    WebElementKind.TYPOGRAPHY -> DesignerViolet
    WebElementKind.LOGIN -> ForgeOrange
    WebElementKind.BOTTOM_BAR -> DeveloperCyan
    WebElementKind.AVATAR -> QaEmerald
    WebElementKind.NAVBAR -> DeveloperCyan
    WebElementKind.HERO -> ForgeOrange
}

@Composable
private fun DraggableDrawerComponentItem(
    definition: ComponentDefinition,
    onStartDrag: (ComponentDefinition, Offset) -> Unit,
    onDragMove: (Offset) -> Unit,
    onEndDrag: () -> Unit,
    onCancelDrag: () -> Unit,
    onTap: () -> Unit
) {
    val colors = StudioTheme.colors
    val accent = componentDefinitionAccent(definition.kind)
    var itemPositionInRoot by remember { mutableStateOf(Offset.Zero) }

    Surface(
        color = colors.surfaceElevated,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.28f)),
        modifier = Modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize()
            .onGloballyPositioned { coords ->
                itemPositionInRoot = coords.positionInRoot()
            }
            .pointerInput(definition.id) {
                detectDragGestures(
                    onDragStart = { localStart ->
                        onStartDrag(definition, itemPositionInRoot + localStart)
                    },
                    onDrag = { change, _ ->
                        change.consume()
                        onDragMove(itemPositionInRoot + change.position)
                    },
                    onDragEnd = onEndDrag,
                    onDragCancel = onCancelDrag
                )
            }
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onTap)
            .testTag("drawer_component_item_${definition.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .then(
                        Modifier
                    ),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    color = accent.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.size(34.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = componentDefinitionIcon(definition.kind),
                            contentDescription = null,
                            tint = accent,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = definition.name,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = colors.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Surface(
                        color = colors.surfaceHighest,
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = definition.tag,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 10.sp,
                            color = accent,
                            modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                        )
                    }
                }
                Text(
                    text = definition.description,
                    style = MaterialTheme.typography.bodySmall,
                    fontSize = 11.sp,
                    color = colors.textMuted,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Icon(
                imageVector = Icons.Filled.DragIndicator,
                contentDescription = "Arrastrar ${definition.name}",
                tint = colors.textMuted,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
private fun DrawerComponentViewToggle(
    isGridView: Boolean,
    onSelectGridView: (Boolean) -> Unit
) {
    val colors = StudioTheme.colors
    Surface(
        color = colors.surfaceElevated,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, colors.border),
        modifier = Modifier.testTag("drawer_components_view_toggle")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(2.dp)
        ) {
            val listBg by animateColorAsState(
                targetValue = if (!isGridView) colors.accentContainer else Color.Transparent,
                label = "drawer_view_list_bg"
            )
            val listTint by animateColorAsState(
                targetValue = if (!isGridView) ForgeOrange else colors.textMuted,
                label = "drawer_view_list_tint"
            )
            val gridBg by animateColorAsState(
                targetValue = if (isGridView) colors.accentContainer else Color.Transparent,
                label = "drawer_view_grid_bg"
            )
            val gridTint by animateColorAsState(
                targetValue = if (isGridView) ForgeOrange else colors.textMuted,
                label = "drawer_view_grid_tint"
            )

            Surface(
                onClick = { onSelectGridView(false) },
                color = listBg,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("drawer_view_mode_list")
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ViewList,
                        contentDescription = stringResource(R.string.drawer_view_list),
                        tint = listTint,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Surface(
                onClick = { onSelectGridView(true) },
                color = gridBg,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("drawer_view_mode_grid")
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.GridView,
                        contentDescription = stringResource(R.string.drawer_view_grid),
                        tint = gridTint,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun DraggableDrawerComponentGridCard(
    definition: ComponentDefinition,
    onStartDrag: (ComponentDefinition, Offset) -> Unit,
    onDragMove: (Offset) -> Unit,
    onEndDrag: () -> Unit,
    onCancelDrag: () -> Unit,
    onTap: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    val accent = componentDefinitionAccent(definition.kind)
    var itemPositionInRoot by remember { mutableStateOf(Offset.Zero) }

    Surface(
        color = colors.surfaceElevated,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.30f)),
        modifier = modifier
            .minimumInteractiveComponentSize()
            .onGloballyPositioned { coords ->
                itemPositionInRoot = coords.positionInRoot()
            }
            .pointerInput(definition.id) {
                detectDragGestures(
                    onDragStart = { localStart ->
                        onStartDrag(definition, itemPositionInRoot + localStart)
                    },
                    onDrag = { change, _ ->
                        change.consume()
                        onDragMove(itemPositionInRoot + change.position)
                    },
                    onDragEnd = onEndDrag,
                    onDragCancel = onCancelDrag
                )
            }
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onTap)
            .testTag("drawer_component_item_${definition.id}")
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
                Surface(
                    color = accent.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.size(32.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = componentDefinitionIcon(definition.kind),
                            contentDescription = null,
                            tint = accent,
                            modifier = Modifier.size(17.dp)
                        )
                    }
                }
                Icon(
                    imageVector = Icons.Filled.DragIndicator,
                    contentDescription = "Arrastrar ${definition.name}",
                    tint = colors.textMuted,
                    modifier = Modifier.size(16.dp)
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = definition.name,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = colors.textPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Surface(
                    color = colors.surfaceHighest,
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = definition.tag,
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 10.sp,
                        color = accent,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }
        }
    }
}
