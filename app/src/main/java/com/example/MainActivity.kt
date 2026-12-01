package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ai.AgentManager
import com.example.ai.MultiAgentOrchestrator
import com.example.data.ForgeDatabase
import com.example.data.StudioRepository
import com.example.firebase.configureAppCheck
import com.example.model.ComponentDefinition
import com.example.model.StarterLibraryCatalog
import com.example.model.StudioUiState
import com.example.ui.components.StudioDestination
import com.example.ui.components.StudioModalDrawerSheet
import com.example.ui.components.componentDefinitionAccent
import com.example.ui.components.componentDefinitionIcon
import com.example.ui.screens.AgentsScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.ProjectsScreen
import com.example.ui.screens.StudioScreen
import com.example.ui.theme.ForgeOrange
import com.example.ui.theme.ForgeStudioTheme
import com.example.ui.theme.StudioTheme
import com.example.viewmodel.StudioViewModel
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // STEP 1: Mandatory App Check configuration with launch intent before UI/ViewModels/Firebase calls
        configureAppCheck(this, intent)

        setContent {
            val viewModel: StudioViewModel = viewModel(
                factory = viewModelFactory {
                    initializer {
                        val app = checkNotNull(this[APPLICATION_KEY]) {
                            "APPLICATION_KEY missing from CreationExtras"
                        }
                        val db = ForgeDatabase.getInstance(app)
                        val agentManager = AgentManager()
                        StudioViewModel(
                            repository = StudioRepository(db.studioDao()),
                            agentManager = agentManager,
                            orchestrator = MultiAgentOrchestrator(agentManager)
                        )
                    }
                }
            )
            val settingsState by viewModel.settingsState.collectAsStateWithLifecycle()

            ForgeStudioTheme(themeMode = settingsState.parsedThemeMode()) {
                MainStudioScaffold(viewModel = viewModel)
            }
        }
    }
}

private data class ActiveDrawerComponentDrag(
    val definition: ComponentDefinition,
    val pointerPosInRoot: Offset,
    val startDrawerRightEdge: Float,
    val drawerAutoClosed: Boolean = false
)

@Composable
fun MainStudioScaffold(viewModel: StudioViewModel) {
    val workspace by viewModel.workspace.collectAsStateWithLifecycle()
    val projectsState by viewModel.projectsState.collectAsStateWithLifecycle()
    val libraryState by viewModel.libraryState.collectAsStateWithLifecycle()
    val settingsState by viewModel.settingsState.collectAsStateWithLifecycle()

    var currentRoute by rememberSaveable { mutableStateOf(StudioDestination.VisualEditor.route) }
    val currentDest = StudioDestination.fromRoute(currentRoute)

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val coroutineScope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val colors = StudioTheme.colors
    val density = LocalDensity.current

    var rootPosInRoot by remember { mutableStateOf(Offset.Zero) }
    var drawerRightEdgeInRoot by remember { mutableFloatStateOf(with(density) { 310.dp.toPx() }) }
    var canvasBoundsInRoot by remember { mutableStateOf(Rect.Zero) }
    var activeDrawerDrag by remember { mutableStateOf<ActiveDrawerComponentDrag?>(null) }

    val personalLibraryCount = (libraryState as? StudioUiState.Success)?.data?.size ?: 0
    val totalLibraryCount = StarterLibraryCatalog.totalCount.coerceAtLeast(personalLibraryCount)
    val savedProjectsCount = (projectsState as? StudioUiState.Success)?.data?.size ?: 0

    LaunchedEffect(workspace.statusMessage, workspace.lastDeletedComponent) {
        val msg = workspace.statusMessage
        if (!msg.isNullOrBlank()) {
            if (workspace.lastDeletedComponent != null) {
                // Borrado recuperable: ofrecemos "Deshacer" en el propio snackbar.
                val result = snackbarHostState.showSnackbar(
                    message = msg,
                    actionLabel = "Deshacer",
                    duration = SnackbarDuration.Long
                )
                if (result == SnackbarResult.ActionPerformed) {
                    viewModel.undoLastLibraryDeletion()
                } else {
                    viewModel.clearDeletedComponentMemory()
                }
            } else {
                snackbarHostState.showSnackbar(msg)
            }
            viewModel.consumeStatusMessage()
        }
    }

    if (drawerState.isOpen) {
        BackHandler {
            coroutineScope.launch { drawerState.close() }
        }
    } else if (currentDest != StudioDestination.VisualEditor) {
        BackHandler {
            currentRoute = StudioDestination.VisualEditor.route
        }
    }

    val openDrawerAction: () -> Unit = {
        coroutineScope.launch { drawerState.open() }
    }

    val selectDestination: (StudioDestination) -> Unit = { dest ->
        currentRoute = dest.route
        coroutineScope.launch { drawerState.close() }
    }

    val startNewProjectAction: () -> Unit = {
        viewModel.newBlankStudio(workspace.selectedCategory)
        currentRoute = StudioDestination.VisualEditor.route
        coroutineScope.launch { drawerState.close() }
    }

    val isHoveringDropZone = activeDrawerDrag?.let { drag ->
        (canvasBoundsInRoot != Rect.Zero && canvasBoundsInRoot.contains(drag.pointerPosInRoot)) ||
            drag.pointerPosInRoot.x > (drag.startDrawerRightEdge * 0.72f).coerceAtLeast(160f)
    } == true

    Box(
        modifier = Modifier
            .fillMaxSize()
            .onGloballyPositioned { coords ->
                rootPosInRoot = coords.positionInRoot()
            }
    ) {
        ModalNavigationDrawer(
            drawerState = drawerState,
            gesturesEnabled = activeDrawerDrag == null,
            drawerContent = {
                StudioModalDrawerSheet(
                    currentDest = currentDest,
                    workspace = workspace,
                    settings = settingsState,
                    libraryCount = totalLibraryCount,
                    projectsCount = savedProjectsCount,
                    onSelectDestination = selectDestination,
                    onNewProject = startNewProjectAction,
                    onCycleThemeMode = viewModel::cycleThemeMode,
                    onCloseDrawer = { coroutineScope.launch { drawerState.close() } },
                    onDrawerWidthMeasured = { rightEdge ->
                        if (rightEdge > 0f) {
                            drawerRightEdgeInRoot = rightEdge
                        }
                    },
                    onStartDragComponent = { definition, pos ->
                        activeDrawerDrag = ActiveDrawerComponentDrag(
                            definition = definition,
                            pointerPosInRoot = pos,
                            startDrawerRightEdge = drawerRightEdgeInRoot
                        )
                    },
                    onDragComponentMove = { pos ->
                        val current = activeDrawerDrag
                        if (current != null) {
                            val shouldAutoClose = !current.drawerAutoClosed &&
                                pos.x > (current.startDrawerRightEdge * 0.72f).coerceAtLeast(160f)
                            if (shouldAutoClose) {
                                coroutineScope.launch { drawerState.close() }
                            }
                            activeDrawerDrag = current.copy(
                                pointerPosInRoot = pos,
                                drawerAutoClosed = current.drawerAutoClosed || shouldAutoClose
                            )
                        }
                    },
                    onEndDragComponent = {
                        val current = activeDrawerDrag
                        if (current != null) {
                            val droppedOnCanvas = (canvasBoundsInRoot != Rect.Zero &&
                                canvasBoundsInRoot.contains(current.pointerPosInRoot)) ||
                                current.pointerPosInRoot.x > (current.startDrawerRightEdge * 0.72f).coerceAtLeast(160f)
                            if (droppedOnCanvas) {
                                viewModel.addComponentDefinitionFromDrawer(current.definition)
                                currentRoute = StudioDestination.VisualEditor.route
                                coroutineScope.launch { drawerState.close() }
                            }
                        }
                        activeDrawerDrag = null
                    },
                    onCancelDragComponent = {
                        activeDrawerDrag = null
                    },
                    onTapComponent = { definition ->
                        viewModel.addComponentDefinitionFromDrawer(definition)
                        currentRoute = StudioDestination.VisualEditor.route
                        coroutineScope.launch { drawerState.close() }
                    }
                )
            }
        ) {
            Scaffold(
                containerColor = colors.bg,
                contentWindowInsets = WindowInsets.safeDrawing,
                snackbarHost = { SnackbarHost(snackbarHostState) }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(colors.bg)
                        .padding(innerPadding)
                ) {
                    when (currentDest) {
                        StudioDestination.VisualEditor -> StudioScreen(
                            workspace = workspace,
                            agentSettings = settingsState,
                            projectsState = projectsState,
                            onPromptChange = viewModel::updatePrompt,
                            onSelectCategory = viewModel::selectCategory,
                            onSelectDetailMode = viewModel::setDetailMode,
                            onCycleCssStrategy = viewModel::cycleCssStrategy,
                            onCycleThemeMode = viewModel::cycleThemeMode,
                            onDetachComponent = viewModel::detachComponent,
                            onAttachFile = viewModel::attachFile,
                            onDetachFile = viewModel::detachFile,
                            onLoadProject = viewModel::loadProject,
                            onOpenAgents = { currentRoute = StudioDestination.Agents.route },
                            onLaunchTeam = viewModel::launchAgentTeam,
                            onCancelRun = viewModel::cancelActiveRun,
                            onNewProject = { category -> viewModel.newBlankStudio(category) },
                            onIterate = viewModel::iterateCurrentProject,
                            onViewportChange = viewModel::setViewportMode,
                            onConsoleLog = viewModel::appendConsoleLog,
                            onClearConsole = viewModel::clearConsoleLogs,
                            onSaveProjectCloud = { viewModel.saveCurrentProject() },
                            onSaveSnippetToLibrary = { name, cat, desc ->
                                val bundle = workspace.currentBundle
                                if (bundle != null) {
                                    viewModel.saveLibraryComponent(
                                        name = name,
                                        category = cat,
                                        description = desc,
                                        htmlSnippet = bundle.htmlCode,
                                        cssSnippet = bundle.cssCode,
                                        jsSnippet = bundle.jsCode
                                    )
                                }
                            },
                            onShowMessage = viewModel::showMessage,
                            onDropCanvasElement = viewModel::addCanvasBlock,
                            onRemoveCanvasBlock = viewModel::removeCanvasBlock,
                            onMoveCanvasBlock = viewModel::moveCanvasBlock,
                            onSelectCanvasBlock = viewModel::selectCanvasBlock,
                            onUpdateCanvasBlockCss = viewModel::updateCanvasBlockCss,
                            onGenerateColorSchemes = viewModel::generateAiColorSchemesForSelectedBlock,
                            onApplyColorScheme = viewModel::applyAiColorSchemeToBlock,
                            onDismissColorSchemeError = viewModel::dismissAiColorSchemeState,
                            onToggleSnapToGrid = viewModel::toggleSnapToGrid,
                            onCycleGridStep = viewModel::cycleGridStep,
                            onDropCanvasElementAt = viewModel::addCanvasBlockAt,
                            onMoveAndAlignCanvasBlock = viewModel::moveAndAlignCanvasBlock,
                            onUpdateCanvasBlockPlacement = viewModel::updateCanvasBlockPlacement,
                            onClearCanvas = viewModel::clearCanvasBlocks,
                            onApplyCanvasToPreview = viewModel::applyCanvasToPreview,
                            onGenerateFromCanvas = viewModel::generateFromCanvasLayout,
                            externalDraggingComponent = activeDrawerDrag != null,
                            externalHoveringCanvas = isHoveringDropZone,
                            onCanvasBoundsChanged = { canvasBoundsInRoot = it },
                            onOpenDrawer = openDrawerAction
                        )

                        StudioDestination.ComponentLibrary -> LibraryScreen(
                            libraryState = libraryState,
                            onUseInStudio = { comp ->
                                viewModel.attachComponent(comp)
                                currentRoute = StudioDestination.VisualEditor.route
                            },
                            onInsertToCanvas = { comp ->
                                viewModel.insertLibraryComponentToCanvas(comp)
                                currentRoute = StudioDestination.VisualEditor.route
                            },
                            onSaveComponent = { name, cat, desc, html, css, js ->
                                viewModel.saveLibraryComponent(name, cat, desc, html, css, js)
                            },
                            onDeleteComponent = viewModel::deleteLibraryComponent,
                            onToggleFavorite = { comp -> viewModel.toggleLibraryFavorite(comp) },
                            onSearchLibrarian = { brief -> viewModel.searchLibraryForBrief(brief) },
                            onAttachLibrarianPicks = { count -> viewModel.attachLibrarianPicks(count) },
                            librarianMatches = workspace.librarianMatches,
                            librarianLoading = workspace.librarianLoading,
                            librarianQuery = workspace.librarianQuery,
                            onInsertTemplate = { template ->
                                viewModel.insertPageTemplate(template)
                                currentRoute = StudioDestination.VisualEditor.route
                            },
                            onOpenDrawer = openDrawerAction
                        )

                        StudioDestination.Projects -> ProjectsScreen(
                            projectsState = projectsState,
                            onOpenProject = { proj ->
                                viewModel.loadProject(proj)
                                currentRoute = StudioDestination.VisualEditor.route
                            },
                            onDuplicateProject = viewModel::duplicateProject,
                            onDeleteProject = viewModel::deleteProject,
                            onOpenDrawer = openDrawerAction
                        )

                        StudioDestination.Agents -> AgentsScreen(
                            settings = settingsState,
                            onSaveSettings = viewModel::saveAgentSettings,
                            onOpenDrawer = openDrawerAction
                        )
                    }
                }
            }
        }

        activeDrawerDrag?.let { drag ->
            val ghostWidthPx = with(density) { 176.dp.toPx() }
            val ghostHeightPx = with(density) { 56.dp.toPx() }
            val localX = (drag.pointerPosInRoot.x - rootPosInRoot.x - ghostWidthPx / 2f).roundToInt()
            val localY = (drag.pointerPosInRoot.y - rootPosInRoot.y - ghostHeightPx / 2f).roundToInt()
            val accent = componentDefinitionAccent(drag.definition.kind)

            Surface(
                color = colors.surfaceElevated,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(
                    width = 1.6.dp,
                    color = if (isHoveringDropZone) ForgeOrange else accent
                ),
                shadowElevation = 16.dp,
                modifier = Modifier
                    .offset { IntOffset(localX, localY) }
                    .size(width = 176.dp, height = 56.dp)
                    .testTag("drawer_component_drag_ghost")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = componentDefinitionIcon(drag.definition.kind),
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(20.dp)
                    )
                    Column {
                        Text(
                            text = drag.definition.name,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = colors.textPrimary,
                            maxLines = 1
                        )
                        Text(
                            text = if (isHoveringDropZone) "Suelta en el lienzo" else drag.definition.tag,
                            style = MaterialTheme.typography.labelSmall,
                            fontSize = 10.sp,
                            color = if (isHoveringDropZone) ForgeOrange else colors.textSecondary,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}
