package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.FolderCopy
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.FolderCopy
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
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
import com.example.model.PipelineState
import com.example.ui.screens.AgentsScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.ProjectsScreen
import com.example.ui.screens.StudioScreen
import com.example.ui.theme.ForgeOrange
import com.example.ui.theme.ForgeStudioTheme
import com.example.ui.theme.StudioTheme
import com.example.viewmodel.StudioViewModel

private enum class StudioNavDestination(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    STUDIO("studio", "Estudio", Icons.Filled.AutoAwesome, Icons.Outlined.AutoAwesome),
    PROJECTS("projects", "Proyectos", Icons.Filled.FolderCopy, Icons.Outlined.FolderCopy),
    LIBRARY("library", "Biblioteca", Icons.Filled.Bookmarks, Icons.Outlined.Bookmarks),
    AGENTS("agents", "Agentes", Icons.Filled.Groups, Icons.Outlined.Groups)
}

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

@Composable
fun MainStudioScaffold(viewModel: StudioViewModel) {
    val workspace by viewModel.workspace.collectAsStateWithLifecycle()
    val projectsState by viewModel.projectsState.collectAsStateWithLifecycle()
    val libraryState by viewModel.libraryState.collectAsStateWithLifecycle()
    val settingsState by viewModel.settingsState.collectAsStateWithLifecycle()

    var currentDest by remember { mutableStateOf(StudioNavDestination.STUDIO) }
    val snackbarHostState = remember { SnackbarHostState() }
    val colors = StudioTheme.colors

    LaunchedEffect(workspace.statusMessage) {
        val msg = workspace.statusMessage
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg)
            viewModel.consumeStatusMessage()
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.bg)
    ) {
        val useNavRail = maxWidth >= 600.dp
        val isAgentsRunning = workspace.pipelineState is PipelineState.Running && currentDest == StudioNavDestination.STUDIO

        Scaffold(
            containerColor = colors.bg,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            bottomBar = {
                AnimatedVisibility(
                    visible = !useNavRail && !isAgentsRunning,
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically()
                ) {
                    StudioFloatingBottomBar(
                        currentDest = currentDest,
                        onSelectDest = { currentDest = it }
                    )
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavRail) {
                    NavigationRail(containerColor = colors.surface) {
                        StudioNavDestination.entries.forEach { dest ->
                            val selected = currentDest == dest
                            NavigationRailItem(
                                selected = selected,
                                onClick = { currentDest = dest },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.label
                                    )
                                },
                                label = { Text(dest.label) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = ForgeOrange,
                                    selectedTextColor = colors.accentLabel,
                                    indicatorColor = colors.accentContainer,
                                    unselectedIconColor = colors.textMuted,
                                    unselectedTextColor = colors.textMuted
                                ),
                                modifier = Modifier.testTag("rail_${dest.route}")
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    when (currentDest) {
                        StudioNavDestination.STUDIO -> StudioScreen(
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
                            onOpenAgents = { currentDest = StudioNavDestination.AGENTS },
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
                            onShowMessage = viewModel::showMessage
                        )

                        StudioNavDestination.PROJECTS -> ProjectsScreen(
                            projectsState = projectsState,
                            onOpenProject = { proj ->
                                viewModel.loadProject(proj)
                                currentDest = StudioNavDestination.STUDIO
                            },
                            onDuplicateProject = viewModel::duplicateProject,
                            onDeleteProject = viewModel::deleteProject
                        )

                        StudioNavDestination.LIBRARY -> LibraryScreen(
                            libraryState = libraryState,
                            onUseInStudio = { comp ->
                                viewModel.attachComponent(comp)
                                currentDest = StudioNavDestination.STUDIO
                            },
                            onSaveComponent = { name, cat, desc, html, css, js ->
                                viewModel.saveLibraryComponent(name, cat, desc, html, css, js)
                            },
                            onDeleteComponent = viewModel::deleteLibraryComponent
                        )

                        StudioNavDestination.AGENTS -> AgentsScreen(
                            settings = settingsState,
                            onSaveSettings = viewModel::saveAgentSettings
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StudioFloatingBottomBar(
    currentDest: StudioNavDestination,
    onSelectDest: (StudioNavDestination) -> Unit
) {
    val colors = StudioTheme.colors
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(colors.bg)
            .navigationBarsPadding()
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Surface(
            color = colors.surface,
            shape = RoundedCornerShape(26.dp),
            border = BorderStroke(1.dp, colors.borderStrong),
            shadowElevation = 10.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 6.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                StudioNavDestination.entries.forEach { dest ->
                    val selected = currentDest == dest
                    val containerColor by animateColorAsState(
                        targetValue = if (selected) colors.accentContainer else colors.surface,
                        label = "nav_pill_bg"
                    )
                    val contentColor by animateColorAsState(
                        targetValue = if (selected) colors.accentLabel else colors.textMuted,
                        label = "nav_pill_fg"
                    )

                    Surface(
                        color = containerColor,
                        shape = RoundedCornerShape(20.dp),
                        border = if (selected) BorderStroke(1.dp, ForgeOrange.copy(alpha = 0.45f)) else null,
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(20.dp))
                            .clickable { onSelectDest(dest) }
                            .testTag("nav_${dest.route}")
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 7.dp, horizontal = 4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Icon(
                                imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                contentDescription = dest.label,
                                tint = if (selected) ForgeOrange else contentColor,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = dest.label,
                                style = MaterialTheme.typography.labelSmall,
                                fontSize = 11.sp,
                                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                                color = contentColor,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}
