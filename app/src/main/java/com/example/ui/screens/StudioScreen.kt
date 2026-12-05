package com.example.ui.screens

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.provider.OpenableColumns
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Article
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.InputChip
import androidx.compose.material3.InputChipDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AgentRole
import com.example.model.AgentStageStatus
import com.example.model.AgentStepProgress
import com.example.model.AgentTeamSettings
import com.example.model.AiColorSchemeOption
import com.example.model.AiColorSchemeUiState
import com.example.model.AttachedFile
import com.example.model.CanvasGridSnapper
import com.example.model.CustomCssProperties
import com.example.model.GenerationDetailMode
import com.example.model.GridPlacement
import com.example.model.LibraryCategory
import com.example.model.LibraryComponent
import com.example.model.PipelineState
import com.example.model.PredefinedLayoutElement
import com.example.model.ProjectCategory
import com.example.model.StudioUiState
import com.example.model.ThemeModePreference
import com.example.model.ViewportMode
import com.example.model.WebProject
import com.example.ui.components.AgentWorkshopDiorama
import com.example.ui.components.TallerBotAvatar
import com.example.ui.components.TallerBotHeroStage
import com.example.ui.components.TallerBotMood
import com.example.ui.components.LiveIdePreviewContainer
import com.example.ui.components.VisualLayoutBuilderPane
import com.example.ui.components.moodAccentColor
import com.example.ui.components.resolveBotMood
import com.example.ui.components.roleAccentColor
import com.example.ui.components.roleMood
import com.example.ui.theme.CriticCrimson
import com.example.ui.theme.CriticGold
import com.example.ui.theme.DesignerViolet
import com.example.ui.theme.DeveloperCyan
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.ForgeAmber
import com.example.ui.theme.ForgeOrange
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.QaEmerald
import com.example.ui.theme.SpaceGroteskFontFamily
import com.example.ui.theme.StudioTheme
import com.example.util.WebBundleHelper
import com.example.viewmodel.StudioWorkspaceState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.UUID
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private enum class ConversationsSheetMode {
    HISTORY,
    SELECT_PROJECT_TYPE
}

private data class ProjectCategoryUiMeta(
    val icon: ImageVector,
    val accent: Color,
    val architectTag: String
)

private fun projectCategoryMeta(category: ProjectCategory): ProjectCategoryUiMeta = when (category) {
    ProjectCategory.LANDING -> ProjectCategoryUiMeta(
        icon = Icons.Filled.Public,
        accent = ForgeOrange,
        architectTag = "Hero • Beneficios • CTA"
    )
    ProjectCategory.WEB_APP -> ProjectCategoryUiMeta(
        icon = Icons.Filled.Apps,
        accent = DeveloperCyan,
        architectTag = "Vistas • Estado • Flujos JS"
    )
    ProjectCategory.BLOG -> ProjectCategoryUiMeta(
        icon = Icons.Filled.Article,
        accent = DesignerViolet,
        architectTag = "Artículos • Filtros • Lectura"
    )
    ProjectCategory.DASHBOARD -> ProjectCategoryUiMeta(
        icon = Icons.Filled.Dashboard,
        accent = QaEmerald,
        architectTag = "KPIs • Gráficos • Tablas"
    )
    ProjectCategory.PORTFOLIO -> ProjectCategoryUiMeta(
        icon = Icons.Filled.Palette,
        accent = ForgeAmber,
        architectTag = "Galería • Casos • Contacto"
    )
    ProjectCategory.ECOMMERCE -> ProjectCategoryUiMeta(
        icon = Icons.Filled.ShoppingCart,
        accent = ForgeOrange,
        architectTag = "Catálogo • Filtros • Carrito"
    )
    ProjectCategory.TOOL -> ProjectCategoryUiMeta(
        icon = Icons.Filled.Build,
        accent = DeveloperCyan,
        architectTag = "Inputs • Cálculo • Salida"
    )
}

private data class HeroSuggestionPill(
    val label: String,
    val icon: ImageVector,
    val iconTint: Color,
    val highlighted: Boolean = false,
    val prompt: String = "",
    val category: ProjectCategory = ProjectCategory.LANDING,
    val opensLibrary: Boolean = false
)

private fun heroSuggestionsFor(category: ProjectCategory): List<HeroSuggestionPill> = when (category) {
    ProjectCategory.LANDING -> listOf(
        HeroSuggestionPill(
            label = "Web para mi barbería",
            icon = Icons.Filled.Public,
            iconTint = ForgeOrange,
            highlighted = true,
            prompt = "Diseña una landing page elegante para mi barbería con catálogo de cortes, precios, reseñas y reserva de citas.",
            category = ProjectCategory.LANDING
        ),
        HeroSuggestionPill(
            label = "Lanzamiento de app SaaS",
            icon = Icons.Filled.Bolt,
            iconTint = DeveloperCyan,
            prompt = "Crea una landing page de lanzamiento para una app SaaS de productividad con hero interactivo, tabla de planes y FAQ.",
            category = ProjectCategory.LANDING
        ),
        HeroSuggestionPill(
            label = "Estudio de arquitectura",
            icon = Icons.Filled.AutoAwesome,
            iconTint = ForgeAmber,
            prompt = "Diseña una landing page minimalista para un estudio de arquitectura con proyectos destacados y formulario de contacto.",
            category = ProjectCategory.LANDING
        )
    )
    ProjectCategory.WEB_APP -> listOf(
        HeroSuggestionPill(
            label = "App para mi cafetería",
            icon = Icons.Filled.LocalCafe,
            iconTint = ForgeOrange,
            highlighted = true,
            prompt = "Crea una web app moderna para mi cafetería con menú de especialidad, carrito interactivo y reservas.",
            category = ProjectCategory.WEB_APP
        ),
        HeroSuggestionPill(
            label = "Gestor Kanban de tareas",
            icon = Icons.Filled.Apps,
            iconTint = DeveloperCyan,
            prompt = "Construye una web app de tablero Kanban con columnas Por Hacer, En Curso y Hecho, creación de tarjetas y filtros.",
            category = ProjectCategory.WEB_APP
        ),
        HeroSuggestionPill(
            label = "Tracker de hábitos diarios",
            icon = Icons.Filled.CheckCircle,
            iconTint = QaEmerald,
            prompt = "Crea una web app para registrar hábitos diarios con rachas, progreso semanal y almacenamiento local.",
            category = ProjectCategory.WEB_APP
        )
    )
    ProjectCategory.BLOG -> listOf(
        HeroSuggestionPill(
            label = "Blog de tecnología e IA",
            icon = Icons.Filled.Article,
            iconTint = DesignerViolet,
            highlighted = true,
            prompt = "Crea un blog editorial moderno sobre tecnología e inteligencia artificial con artículo destacado, filtros por tema, buscador y vista de lectura.",
            category = ProjectCategory.BLOG
        ),
        HeroSuggestionPill(
            label = "Revista de diseño UX",
            icon = Icons.Filled.Palette,
            iconTint = ForgeOrange,
            prompt = "Diseña un blog de diseño UI/UX limpio con tarjetas de artículos, tiempo de lectura, modo lectura y suscripción.",
            category = ProjectCategory.BLOG
        ),
        HeroSuggestionPill(
            label = "Diario de gastronomía",
            icon = Icons.Filled.LocalCafe,
            iconTint = ForgeAmber,
            prompt = "Construye un blog culinario con recetas categorizadas, búsqueda en vivo y vista detallada de cada entrada.",
            category = ProjectCategory.BLOG
        )
    )
    ProjectCategory.DASHBOARD -> listOf(
        HeroSuggestionPill(
            label = "Dashboard SaaS de ventas",
            icon = Icons.Filled.Dashboard,
            iconTint = QaEmerald,
            highlighted = true,
            prompt = "Crea un dashboard SaaS de ventas con 4 tarjetas KPI, gráfico interactivo de ingresos mensuales, filtro por trimestre y tabla de pedidos.",
            category = ProjectCategory.DASHBOARD
        ),
        HeroSuggestionPill(
            label = "Panel de analítica web",
            icon = Icons.Filled.Bolt,
            iconTint = DeveloperCyan,
            prompt = "Diseña un dashboard de analítica web en tiempo real con métricas de tráfico, fuentes de adquisición y tabla filtrable de páginas.",
            category = ProjectCategory.DASHBOARD
        ),
        HeroSuggestionPill(
            label = "Control financiero personal",
            icon = Icons.Filled.AutoAwesome,
            iconTint = ForgeAmber,
            prompt = "Construye un dashboard de finanzas personales con balance, desglose de gastos por categoría, metas de ahorro y movimientos.",
            category = ProjectCategory.DASHBOARD
        )
    )
    ProjectCategory.PORTFOLIO -> listOf(
        HeroSuggestionPill(
            label = "Portafolio interactivo",
            icon = Icons.Filled.Palette,
            iconTint = ForgeAmber,
            highlighted = true,
            prompt = "Construye un portafolio interactivo de estudio creativo con galería filtrable, casos de estudio y formulario de contacto.",
            category = ProjectCategory.PORTFOLIO
        ),
        HeroSuggestionPill(
            label = "Portafolio de fotógrafo",
            icon = Icons.Filled.Image,
            iconTint = DesignerViolet,
            prompt = "Diseña un portafolio visual para fotógrafo con colección filtrable, lightbox de detalle y sección sobre mí.",
            category = ProjectCategory.PORTFOLIO
        )
    )
    ProjectCategory.ECOMMERCE -> listOf(
        HeroSuggestionPill(
            label = "Tienda de zapatillas",
            icon = Icons.Filled.ShoppingCart,
            iconTint = ForgeOrange,
            highlighted = true,
            prompt = "Crea una tienda web moderna de zapatillas urbanas con filtros por talla/categoría y carrito lateral interactivo.",
            category = ProjectCategory.ECOMMERCE
        ),
        HeroSuggestionPill(
            label = "Catálogo de electrónica",
            icon = Icons.Filled.Bolt,
            iconTint = DeveloperCyan,
            prompt = "Diseña una tienda de gadgets minimalista con comparativa rápida, buscador y cálculo dinámico en carrito.",
            category = ProjectCategory.ECOMMERCE
        )
    )
    ProjectCategory.TOOL -> listOf(
        HeroSuggestionPill(
            label = "Calculadora de presupuestos",
            icon = Icons.Filled.Build,
            iconTint = DeveloperCyan,
            highlighted = true,
            prompt = "Crea una herramienta web interactiva para calcular presupuestos freelance con horas, tarifas, impuestos y resumen copiable.",
            category = ProjectCategory.TOOL
        ),
        HeroSuggestionPill(
            label = "Generador de paletas UI",
            icon = Icons.Filled.Palette,
            iconTint = ForgeOrange,
            prompt = "Construye una utilidad web para generar paletas de colores accesibles con contraste WCAG y copia rápida en CSS.",
            category = ProjectCategory.TOOL
        )
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudioScreen(
    workspace: StudioWorkspaceState,
    agentSettings: AgentTeamSettings,
    projectsState: StudioUiState<List<WebProject>>,
    onPromptChange: (String) -> Unit,
    onSelectCategory: (ProjectCategory) -> Unit,
    onSelectDetailMode: (GenerationDetailMode) -> Unit,
    onCycleCssStrategy: () -> Unit,
    onCycleThemeMode: () -> Unit,
    onDetachComponent: (LibraryComponent) -> Unit,
    onAttachFile: (AttachedFile) -> Unit,
    onDetachFile: (String) -> Unit,
    onLoadProject: (WebProject) -> Unit,
    onOpenAgents: () -> Unit,
    onLaunchTeam: () -> Unit,
    onCancelRun: () -> Unit,
    onNewProject: (ProjectCategory) -> Unit,
    onIterate: (String) -> Unit,
    onViewportChange: (ViewportMode) -> Unit,
    onConsoleLog: (String) -> Unit,
    onClearConsole: () -> Unit,
    onSaveProjectCloud: () -> Unit,
    onSaveSnippetToLibrary: (String, LibraryCategory, String) -> Unit,
    onShowMessage: (String) -> Unit,
    onDropCanvasElement: (PredefinedLayoutElement) -> Unit = {},
    onRemoveCanvasBlock: (String) -> Unit = {},
    onMoveCanvasBlock: (Int, Int) -> Unit = { _, _ -> },
    onSelectCanvasBlock: (String) -> Unit = {},
    onUpdateCanvasBlockCss: (String, CustomCssProperties) -> Unit = { _, _ -> },
    onGenerateColorSchemes: (String) -> Unit = {},
    onApplyColorScheme: (String, AiColorSchemeOption) -> Unit = { _, _ -> },
    onDismissColorSchemeError: () -> Unit = {},
    onToggleSnapToGrid: () -> Unit = {},
    onCycleGridStep: () -> Unit = {},
    onDropCanvasElementAt: (PredefinedLayoutElement, Int?, GridPlacement) -> Unit = { el, _, _ -> onDropCanvasElement(el) },
    onMoveAndAlignCanvasBlock: (Int, Int, GridPlacement) -> Unit = { from, to, _ ->
        if (from != to) onMoveCanvasBlock(from, to - from)
    },
    onUpdateCanvasBlockPlacement: (String, GridPlacement) -> Unit = { _, _ -> },
    onClearCanvas: () -> Unit = {},
    onApplyCanvasToPreview: () -> Unit = {},
    onGenerateFromCanvas: () -> Unit = {},
    externalDraggingComponent: Boolean = false,
    externalHoveringCanvas: Boolean = false,
    onCanvasBoundsChanged: (Rect) -> Unit = {},
    onOpenDrawer: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    val context = LocalContext.current
    var compactTab by remember { mutableIntStateOf(0) } // 0 = Estudio, 1 = Lienzo, 2 = Preview, 3 = Código
    var expandedTab by remember { mutableIntStateOf(0) } // 0 = Lienzo Visual, 1 = Vista Previa, 2 = Código
    var lastAutoSwitchedBundleHash by remember { mutableStateOf<Int?>(null) }
    var inspectingAgent by remember { mutableStateOf<AgentStepProgress?>(null) }
    var showConversationsSheet by remember { mutableStateOf(false) }
    var conversationsSheetMode by remember { mutableStateOf(ConversationsSheetMode.HISTORY) }
    var iterateMode by remember(workspace.currentBundle) { mutableStateOf(workspace.currentBundle != null) }

    LaunchedEffect(workspace.focusCanvasTrigger) {
        if (workspace.focusCanvasTrigger > 0) {
            compactTab = 1
            expandedTab = 0
        }
    }

    LaunchedEffect(workspace.pipelineState) {
        val state = workspace.pipelineState
        if (state is PipelineState.Running) {
            compactTab = 0
        } else if (state is PipelineState.Completed) {
            val hash = state.bundle.htmlCode.hashCode() xor state.bundle.cssCode.hashCode()
            if (lastAutoSwitchedBundleHash != hash && state.bundle.htmlCode.isNotBlank()) {
                lastAutoSwitchedBundleHash = hash
                iterateMode = true
                expandedTab = 1
            }
        }
    }

    val currentBundle = workspace.currentBundle
    val isHeroWelcome = currentBundle == null && workspace.pipelineState is PipelineState.Idle
    val exportAction: () -> Unit = {
        if (currentBundle != null) {
            WebBundleHelper.shareHtmlBundle(context, currentBundle)
                .onFailure { onShowMessage(it.localizedMessage ?: "Error al exportar HTML.") }
        }
    }
    // ZIP con index.html + styles.css + script.js separados, para seguir editando fuera.
    val exportZipAction: () -> Unit = {
        if (currentBundle != null) {
            WebBundleHelper.shareZipBundle(context, currentBundle)
                .onFailure { onShowMessage(it.localizedMessage ?: "Error al exportar el ZIP.") }
        }
    }

    val heroAccent = resolveHeroAccent(workspace.pipelineState)
    val currentSteps = remember(workspace.pipelineState) {
        when (val s = workspace.pipelineState) {
            is PipelineState.Idle -> AgentRole.entries.map { AgentStepProgress(it) }
            is PipelineState.Running -> s.steps
            is PipelineState.Completed -> s.steps
            is PipelineState.Error -> s.steps
        }
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg)
            .drawBehind {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            heroAccent.copy(alpha = if (isHeroWelcome) 0.14f else 0.09f),
                            ForgeAmber.copy(alpha = 0.04f),
                            Color.Transparent
                        ),
                        center = Offset(size.width * 0.5f, size.height * 0.28f),
                        radius = size.minDimension * 0.72f
                    ),
                    radius = size.minDimension * 0.72f,
                    center = Offset(size.width * 0.5f, size.height * 0.28f)
                )
            }
    ) {
        val isWide = maxWidth >= 840.dp

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 14.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            StudioFloatingTopBar(
                workspace = workspace,
                agentSettings = agentSettings,
                onOpenDrawer = onOpenDrawer,
                onOpenConversations = {
                    conversationsSheetMode = ConversationsSheetMode.HISTORY
                    showConversationsSheet = true
                },
                onSelectCategory = onSelectCategory,
                onCycleThemeMode = onCycleThemeMode,
                onCycleCssStrategy = onCycleCssStrategy
            )

            if (isWide) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .weight(0.47f)
                            .fillMaxHeight(),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                                .clipToBounds()
                        ) {
                            if (isHeroWelcome) {
                                StudioHeroWelcomeContent(
                                    selectedCategory = workspace.selectedCategory,
                                    onSuggestionClick = { suggestion ->
                                        onSelectCategory(suggestion.category)
                                        onPromptChange(suggestion.prompt)
                                    },
                                    modifier = Modifier.fillMaxSize()
                                )
                            } else {
                                ActiveAgentStageAndPipeline(
                                    workspace = workspace,
                                    steps = currentSteps,
                                    onOpenPreview = { expandedTab = 1 },
                                    onInspectAgent = { inspectingAgent = it },
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }

                        val runningState = workspace.pipelineState as? PipelineState.Running
                        AnimatedVisibility(
                            visible = runningState != null,
                            enter = fadeIn() + expandVertically(),
                            exit = fadeOut() + shrinkVertically()
                        ) {
                            if (runningState != null) {
                                val activeStep = runningState.steps.firstOrNull { it.role == runningState.activeRole }
                                val activeWorkload = activeStep?.workloadProgress ?: 0.5f
                                RunningPipelineControlBar(
                                    activeRole = runningState.activeRole,
                                    activeTaskTag = activeStep?.effectiveTaskLabel() ?: runningState.activeRole.subtitle,
                                    workloadProgress = activeWorkload,
                                    onCancelRun = onCancelRun
                                )
                            }
                        }

                        AnimatedVisibility(
                            visible = runningState == null,
                            enter = fadeIn() + expandVertically(),
                            exit = fadeOut() + shrinkVertically()
                        ) {
                            StudioBottomComposerDock(
                                workspace = workspace,
                                iterateMode = iterateMode,
                                onToggleIterateMode = { iterateMode = it },
                                onPromptChange = onPromptChange,
                                onSelectDetailMode = onSelectDetailMode,
                                onDetachComponent = onDetachComponent,
                                onAttachFile = onAttachFile,
                                onDetachFile = onDetachFile,
                                onShowMessage = onShowMessage,
                                onLaunchTeam = onLaunchTeam,
                                onIterate = onIterate,
                                onCancelRun = onCancelRun
                            )
                        }
                    }

                    Column(
                        modifier = Modifier
                            .weight(0.53f)
                            .fillMaxHeight(),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        StudioPillTabSwitcher(
                            tabs = listOf("Lienzo Visual", "Vista Previa", "Código"),
                            selectedIndex = expandedTab,
                            onSelectTab = { expandedTab = it },
                            testTags = listOf("studio_wide_tab_canvas", "studio_wide_tab_preview", "studio_wide_tab_code")
                        )
                        when (expandedTab) {
                            0 -> VisualLayoutBuilderPane(
                                blocks = workspace.canvasBlocks,
                                onDropElement = onDropCanvasElement,
                                onRemoveBlock = onRemoveCanvasBlock,
                                onMoveBlock = onMoveCanvasBlock,
                                onClearCanvas = onClearCanvas,
                                onApplyToPreview = {
                                    onApplyCanvasToPreview()
                                    expandedTab = 1
                                },
                                onGenerateWithAi = onGenerateFromCanvas,
                                selectedBlockId = workspace.selectedCanvasBlockId,
                                onSelectBlock = onSelectCanvasBlock,
                                onUpdateBlockCss = onUpdateCanvasBlockCss,
                                colorSchemeState = workspace.colorSchemeState,
                                onGenerateColorSchemes = onGenerateColorSchemes,
                                onApplyColorScheme = onApplyColorScheme,
                                onDismissColorSchemeError = onDismissColorSchemeError,
                                snapToGridEnabled = workspace.snapToGridEnabled,
                                gridStepPx = workspace.gridStepPx,
                                onToggleSnapToGrid = onToggleSnapToGrid,
                                onCycleGridStep = onCycleGridStep,
                                onDropElementAt = onDropCanvasElementAt,
                                onMoveAndAlignBlock = onMoveAndAlignCanvasBlock,
                                onUpdateBlockPlacement = onUpdateCanvasBlockPlacement,
                                selectedCategory = workspace.selectedCategory,
                                viewportMode = workspace.viewportMode,
                                onViewportChange = onViewportChange,
                                externalDragging = externalDraggingComponent,
                                externalHoveringCanvas = externalHoveringCanvas,
                                onCanvasBoundsChanged = onCanvasBoundsChanged,
                                modifier = Modifier.weight(1f)
                            )

                            1 -> LiveIdePreviewContainer(
                                bundle = currentBundle,
                                pipelineState = workspace.pipelineState,
                                viewportMode = workspace.viewportMode,
                                consoleLogs = workspace.consoleLogs,
                                onViewportChange = onViewportChange,
                                onConsoleLog = onConsoleLog,
                                onClearConsole = onClearConsole,
                                compactHeader = false,
                                modifier = Modifier.weight(1f)
                            )

                            else -> if (currentBundle == null) {
                                EmptyPreviewPlaceholder(modifier = Modifier.weight(1f))
                            } else {
                                CodeWorkbenchPane(
                                    bundle = currentBundle,
                                    isSavingCloud = workspace.isSaving,
                                    onSaveProject = onSaveProjectCloud,
                                    onExportHtml = exportAction,
                                    onExportZip = exportZipAction,
                                    onSaveToLibrary = onSaveSnippetToLibrary,
                                    onCopiedNotice = onShowMessage,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            } else {
                if (compactTab != 0) {
                    BackHandler { compactTab = 0 }
                }

                StudioPillTabSwitcher(
                    tabs = listOf("Estudio", "Lienzo", "Preview", "Código"),
                    selectedIndex = compactTab,
                    onSelectTab = { compactTab = it },
                    testTags = listOf("studio_tab_team", "studio_tab_canvas", "studio_tab_preview", "studio_tab_code")
                )

                when (compactTab) {
                    0 -> {
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxWidth()
                                    .clipToBounds()
                            ) {
                                if (isHeroWelcome) {
                                    StudioHeroWelcomeContent(
                                        selectedCategory = workspace.selectedCategory,
                                        onSuggestionClick = { suggestion ->
                                            onSelectCategory(suggestion.category)
                                            onPromptChange(suggestion.prompt)
                                        },
                                        modifier = Modifier.fillMaxSize()
                                    )
                                } else {
                                    ActiveAgentStageAndPipeline(
                                        workspace = workspace,
                                        steps = currentSteps,
                                        onOpenPreview = { compactTab = 2 },
                                        onInspectAgent = { inspectingAgent = it },
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                            }

                            val runningState = workspace.pipelineState as? PipelineState.Running
                            AnimatedVisibility(
                                visible = runningState != null,
                                enter = fadeIn() + expandVertically(),
                                exit = fadeOut() + shrinkVertically()
                            ) {
                                if (runningState != null) {
                                    val activeStep = runningState.steps.firstOrNull { it.role == runningState.activeRole }
                                    val activeWorkload = activeStep?.workloadProgress ?: 0.5f
                                    RunningPipelineControlBar(
                                        activeRole = runningState.activeRole,
                                        activeTaskTag = activeStep?.effectiveTaskLabel() ?: runningState.activeRole.subtitle,
                                        workloadProgress = activeWorkload,
                                        onCancelRun = onCancelRun
                                    )
                                }
                            }

                            AnimatedVisibility(
                                visible = runningState == null,
                                enter = fadeIn() + expandVertically(),
                                exit = fadeOut() + shrinkVertically()
                            ) {
                                StudioBottomComposerDock(
                                    workspace = workspace,
                                    iterateMode = iterateMode,
                                    onToggleIterateMode = { iterateMode = it },
                                    onPromptChange = onPromptChange,
                                    onSelectDetailMode = onSelectDetailMode,
                                    onDetachComponent = onDetachComponent,
                                    onAttachFile = onAttachFile,
                                    onDetachFile = onDetachFile,
                                    onShowMessage = onShowMessage,
                                    onLaunchTeam = onLaunchTeam,
                                    onIterate = onIterate,
                                    onCancelRun = onCancelRun
                                )
                            }
                        }
                    }

                    1 -> {
                        VisualLayoutBuilderPane(
                            blocks = workspace.canvasBlocks,
                            onDropElement = onDropCanvasElement,
                            onRemoveBlock = onRemoveCanvasBlock,
                            onMoveBlock = onMoveCanvasBlock,
                            onClearCanvas = onClearCanvas,
                            onApplyToPreview = {
                                onApplyCanvasToPreview()
                                compactTab = 2
                            },
                            onGenerateWithAi = {
                                onGenerateFromCanvas()
                                compactTab = 0
                            },
                            selectedBlockId = workspace.selectedCanvasBlockId,
                            onSelectBlock = onSelectCanvasBlock,
                            onUpdateBlockCss = onUpdateCanvasBlockCss,
                            colorSchemeState = workspace.colorSchemeState,
                            onGenerateColorSchemes = onGenerateColorSchemes,
                            onApplyColorScheme = onApplyColorScheme,
                            onDismissColorSchemeError = onDismissColorSchemeError,
                            snapToGridEnabled = workspace.snapToGridEnabled,
                            gridStepPx = workspace.gridStepPx,
                            onToggleSnapToGrid = onToggleSnapToGrid,
                            onCycleGridStep = onCycleGridStep,
                            onDropElementAt = onDropCanvasElementAt,
                            onMoveAndAlignBlock = onMoveAndAlignCanvasBlock,
                            onUpdateBlockPlacement = onUpdateCanvasBlockPlacement,
                            selectedCategory = workspace.selectedCategory,
                            viewportMode = workspace.viewportMode,
                            onViewportChange = onViewportChange,
                            externalDragging = externalDraggingComponent,
                            externalHoveringCanvas = externalHoveringCanvas,
                            onCanvasBoundsChanged = onCanvasBoundsChanged,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                        )
                    }

                    2 -> {
                        LiveIdePreviewContainer(
                            bundle = currentBundle,
                            pipelineState = workspace.pipelineState,
                            viewportMode = workspace.viewportMode,
                            consoleLogs = workspace.consoleLogs,
                            onViewportChange = onViewportChange,
                            onConsoleLog = onConsoleLog,
                            onClearConsole = onClearConsole,
                            compactHeader = false,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                        )
                    }

                    else -> {
                        if (currentBundle == null) {
                            EmptyPreviewPlaceholder(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxWidth()
                            )
                        } else {
                            CodeWorkbenchPane(
                                bundle = currentBundle,
                                isSavingCloud = workspace.isSaving,
                                onSaveProject = onSaveProjectCloud,
                                onExportHtml = exportAction,
                                onExportZip = exportZipAction,
                                onSaveToLibrary = onSaveSnippetToLibrary,
                                onCopiedNotice = onShowMessage,
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxWidth()
                            )
                        }
                    }
                }
            }
        }
    }

    inspectingAgent?.let { step ->
        ModalBottomSheet(
            onDismissRequest = { inspectingAgent = null },
            containerColor = colors.surface,
            contentColor = colors.textPrimary
        ) {
            val accent = roleAccentColor(step.role)
            val customRule = when (step.role) {
                AgentRole.RESEARCHER,
                AgentRole.ARCHITECT -> agentSettings.customArchitectRules
                AgentRole.DESIGNER -> agentSettings.customDesignerRules
                AgentRole.DEVELOPER -> agentSettings.customDevRules
                AgentRole.QA_REVIEWER -> agentSettings.customQaRules
                AgentRole.CRITIC_JUDGE -> agentSettings.customCriticRules
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                TallerBotHeroStage(
                    mood = if (step.status == AgentStageStatus.WAITING) roleMood(step.role) else resolveBotMood(step.role, step.status),
                    speechText = step.role.subtitle,
                    roleHint = step.role,
                    avatarSize = 96.dp
                )
                Text(
                    text = step.role.title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = colors.textPrimary
                )
                Surface(
                    color = accent.copy(alpha = 0.14f),
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, accent.copy(alpha = 0.4f))
                ) {
                    Text(
                        text = when (step.status) {
                            AgentStageStatus.WAITING -> "Listo en el equipo IDE"
                            AgentStageStatus.RUNNING -> "Procesando tarea ahora..."
                            AgentStageStatus.COMPLETED -> "Etapa completada"
                            AgentStageStatus.FAILED -> "Con incidencias"
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = accent,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
                Text(
                    text = step.summary.ifBlank { step.role.responsibility },
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.textSecondary,
                    textAlign = TextAlign.Center
                )
                if (step.role == AgentRole.CRITIC_JUDGE && currentBundle != null && currentBundle.criticScore > 0) {
                    Surface(
                        color = colors.surfaceElevated,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, CriticCrimson.copy(alpha = 0.45f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "VEREDICTO DEL JUEZ",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = CriticCrimson,
                                    fontWeight = FontWeight.Bold
                                )
                                Surface(
                                    color = CriticGold.copy(alpha = 0.18f),
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = "${currentBundle.criticScore}/100",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = CriticGold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                                    )
                                }
                            }
                            if (currentBundle.criticStrengths.isNotEmpty()) {
                                Text("Aciertos destacados", style = MaterialTheme.typography.labelSmall, color = QaEmerald)
                                currentBundle.criticStrengths.forEach { point ->
                                    Text("• $point", style = MaterialTheme.typography.bodySmall, color = colors.textPrimary)
                                }
                            }
                            if (currentBundle.criticCritiques.isNotEmpty()) {
                                Text("Observaciones críticas", style = MaterialTheme.typography.labelSmall, color = CriticGold)
                                currentBundle.criticCritiques.forEach { item ->
                                    Text("• $item", style = MaterialTheme.typography.bodySmall, color = colors.textSecondary)
                                }
                            }
                        }
                    }
                }
                if (customRule.isNotBlank()) {
                    Surface(
                        color = colors.surfaceElevated,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, colors.border),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("Directiva activa:", style = MaterialTheme.typography.labelSmall, color = accent)
                            Text(customRule, style = MaterialTheme.typography.bodySmall, color = colors.textPrimary)
                        }
                    }
                }
                Button(
                    onClick = {
                        inspectingAgent = null
                        onOpenAgents()
                    },
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(containerColor = ForgeOrange, contentColor = Color.White),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Filled.Tune, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Personalizar este agente", fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(14.dp))
            }
        }
    }

    if (showConversationsSheet) {
        ModalBottomSheet(
            onDismissRequest = {
                showConversationsSheet = false
                conversationsSheetMode = ConversationsSheetMode.HISTORY
            },
            containerColor = colors.surface,
            contentColor = colors.textPrimary
        ) {
            AnimatedContent(
                targetState = conversationsSheetMode,
                transitionSpec = {
                    (fadeIn(tween(200)) + slideInHorizontally { if (targetState == ConversationsSheetMode.SELECT_PROJECT_TYPE) it / 4 else -it / 4 }) togetherWith
                        (fadeOut(tween(150)) + slideOutHorizontally { if (targetState == ConversationsSheetMode.SELECT_PROJECT_TYPE) -it / 4 else it / 4 })
                },
                label = "conversations_sheet_mode"
            ) { mode ->
                when (mode) {
                    ConversationsSheetMode.HISTORY -> {
                        ConversationsHistorySheetContent(
                            activeProjectId = workspace.activeProjectId,
                            projectsState = projectsState,
                            onNewConversation = {
                                conversationsSheetMode = ConversationsSheetMode.SELECT_PROJECT_TYPE
                            },
                            onSelectProject = { proj ->
                                showConversationsSheet = false
                                conversationsSheetMode = ConversationsSheetMode.HISTORY
                                onLoadProject(proj)
                            }
                        )
                    }

                    ConversationsSheetMode.SELECT_PROJECT_TYPE -> {
                        NewConversationProjectTypeSelector(
                            currentCategory = workspace.selectedCategory,
                            onBack = {
                                conversationsSheetMode = ConversationsSheetMode.HISTORY
                            },
                            onSelectCategory = { category ->
                                showConversationsSheet = false
                                conversationsSheetMode = ConversationsSheetMode.HISTORY
                                onNewProject(category)
                            }
                        )
                    }
                }
            }
        }
    }
}

/**
 * Visual Global Progress Panel with cumulative loading bar, active task tags
 * (e.g. 'Generando Estructura', 'Validando QA'), and 5 compact stage status chips.
 */
@Composable
private fun GlobalPipelineProgressPanel(
    steps: List<AgentStepProgress>,
    pipelineState: PipelineState,
    selectedRole: AgentRole?,
    onSelectStep: (AgentStepProgress) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    val pulseTransition = rememberInfiniteTransition(label = "rail_pulse")
    val activeGlow by pulseTransition.animateFloat(
        initialValue = 0.45f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 700, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "rail_glow"
    )

    val runningStep = steps.firstOrNull { it.status == AgentStageStatus.RUNNING }
    val completedCount = steps.count { it.status == AgentStageStatus.COMPLETED }
    val rawGlobalProgress = when (pipelineState) {
        is PipelineState.Completed -> 1f
        is PipelineState.Idle -> 0f
        else -> {
            val totalUnits = steps.size.coerceAtLeast(1).toFloat()
            val accumulated = steps.sumOf { s ->
                when (s.status) {
                    AgentStageStatus.COMPLETED -> 1.0
                    AgentStageStatus.RUNNING -> s.workloadProgress.coerceIn(0.08f, 0.96f).toDouble()
                    AgentStageStatus.FAILED -> s.workloadProgress.coerceIn(0.05f, 0.9f).toDouble()
                    AgentStageStatus.WAITING -> 0.0
                }
            }.toFloat()
            (accumulated / totalUnits).coerceIn(0f, 1f)
        }
    }
    val animatedGlobalProgress by animateFloatAsState(
        targetValue = rawGlobalProgress,
        animationSpec = tween(durationMillis = 380, easing = FastOutSlowInEasing),
        label = "global_progress_anim"
    )
    val percentText = "${(animatedGlobalProgress * 100f).toInt().coerceIn(0, 100)}%"
    val activeRole = runningStep?.role ?: selectedRole ?: AgentRole.ARCHITECT
    val globalAccent = when (pipelineState) {
        is PipelineState.Completed -> QaEmerald
        is PipelineState.Error -> ErrorCoral
        else -> roleAccentColor(activeRole)
    }
    val activeStatusTag = when (pipelineState) {
        is PipelineState.Completed -> "Pipeline completado"
        is PipelineState.Error -> "Incidencia detectada"
        is PipelineState.Idle -> "Equipo listo"
        is PipelineState.Running -> runningStep?.effectiveTaskLabel() ?: "Procesando..."
    }
    val stepIndex = ((steps.indexOfFirst { it.role == activeRole }).takeIf { it >= 0 } ?: 0) + 1

    Surface(
        color = colors.surface,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, globalAccent.copy(alpha = if (runningStep != null) 0.45f else 0.25f)),
        modifier = modifier
            .fillMaxWidth()
            .testTag("global_pipeline_progress_panel")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 9.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Header: Global Status Tag + Overall Percentage
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = globalAccent.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, globalAccent.copy(alpha = 0.45f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        when (pipelineState) {
                            is PipelineState.Completed -> Icon(
                                Icons.Filled.CheckCircle,
                                contentDescription = null,
                                tint = QaEmerald,
                                modifier = Modifier.size(12.dp)
                            )
                            is PipelineState.Error -> Icon(
                                Icons.Filled.ErrorOutline,
                                contentDescription = null,
                                tint = ErrorCoral,
                                modifier = Modifier.size(12.dp)
                            )
                            else -> Box(
                                modifier = Modifier
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(globalAccent.copy(alpha = activeGlow))
                            )
                        }
                        Text(
                            text = activeStatusTag,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = globalAccent,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Text(
                    text = if (pipelineState is PipelineState.Completed) {
                        "5/5 · 100%"
                    } else {
                        "Paso $stepIndex/${steps.size} · $percentText"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    fontFamily = JetBrainsMonoFontFamily,
                    fontWeight = FontWeight.Bold,
                    color = colors.textPrimary
                )
            }

            // Global Segmented Progress Bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(50))
                    .background(colors.surfaceElevated)
                    .testTag("global_progress_bar")
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(animatedGlobalProgress.coerceAtLeast(0.03f))
                        .clip(RoundedCornerShape(50))
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    ForgeOrange,
                                    globalAccent,
                                    globalAccent.copy(alpha = 0.85f)
                                )
                            )
                        )
                )
                // Subtle stage segment ticks
                Row(modifier = Modifier.fillMaxSize()) {
                    for (i in 1 until steps.size) {
                        Spacer(modifier = Modifier.weight(1f))
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .fillMaxHeight()
                                .background(colors.bg.copy(alpha = 0.55f))
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                }
            }

            // 5 Compact Agent Nodes with Micro Task Tag
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                steps.forEach { step ->
                    val accent = roleAccentColor(step.role)
                    val isRunning = step.status == AgentStageStatus.RUNNING
                    val isCompleted = step.status == AgentStageStatus.COMPLETED
                    val isFailed = step.status == AgentStageStatus.FAILED
                    val isFocused = selectedRole == step.role
                    val shortLabel = when (step.role) {
                        AgentRole.RESEARCHER,
                        AgentRole.ARCHITECT -> "Arq."
                        AgentRole.DESIGNER -> "UI"
                        AgentRole.DEVELOPER -> "Código"
                        AgentRole.QA_REVIEWER -> "QA"
                        AgentRole.CRITIC_JUDGE -> "Juez"
                    }
                    val microTag = when {
                        isRunning -> when (step.role) {
                            AgentRole.RESEARCHER,
                            AgentRole.ARCHITECT -> "Estructura"
                            AgentRole.DESIGNER -> "Estilo"
                            AgentRole.DEVELOPER -> "Código"
                            AgentRole.QA_REVIEWER -> "Validando"
                            AgentRole.CRITIC_JUDGE -> "Juzgando"
                        }
                        isCompleted -> "Listo"
                        isFailed -> "Error"
                        else -> "Espera"
                    }

                    val pillScale by animateFloatAsState(
                        targetValue = if (isRunning) 1.04f else 1f,
                        animationSpec = tween(240),
                        label = "rail_pill_scale"
                    )

                    Surface(
                        color = when {
                            isRunning -> accent.copy(alpha = 0.18f)
                            isFocused -> accent.copy(alpha = 0.12f)
                            else -> colors.surfaceElevated
                        },
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(
                            width = if (isRunning || isFocused) 1.4.dp else 1.dp,
                            color = when {
                                isRunning -> accent.copy(alpha = activeGlow)
                                isFocused -> accent.copy(alpha = 0.7f)
                                isCompleted -> QaEmerald.copy(alpha = 0.45f)
                                isFailed -> ErrorCoral.copy(alpha = 0.6f)
                                else -> colors.border
                            }
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .graphicsLayer {
                                scaleX = pillScale
                                scaleY = pillScale
                            }
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onSelectStep(step) }
                            .testTag("ide_agent_node_${step.role.name.lowercase()}")
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 2.dp, vertical = 5.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            TallerBotAvatar(
                                mood = resolveBotMood(step.role, step.status),
                                roleHint = step.role,
                                size = 28.dp,
                                showAura = isRunning,
                                workloadLevel = step.workloadProgress
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                when (step.status) {
                                    AgentStageStatus.RUNNING -> Box(
                                        modifier = Modifier
                                            .size(5.dp)
                                            .clip(CircleShape)
                                            .background(accent.copy(alpha = activeGlow))
                                    )
                                    AgentStageStatus.COMPLETED -> Icon(
                                        Icons.Filled.CheckCircle,
                                        contentDescription = "Listo",
                                        tint = QaEmerald,
                                        modifier = Modifier.size(9.dp)
                                    )
                                    AgentStageStatus.FAILED -> Icon(
                                        Icons.Filled.ErrorOutline,
                                        contentDescription = "Error",
                                        tint = ErrorCoral,
                                        modifier = Modifier.size(9.dp)
                                    )
                                    AgentStageStatus.WAITING -> Unit
                                }
                                Text(
                                    text = shortLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontSize = 10.sp,
                                    fontWeight = if (isRunning || isFocused) FontWeight.Bold else FontWeight.Medium,
                                    color = when {
                                        isRunning -> accent
                                        isCompleted -> colors.textPrimary
                                        else -> colors.textMuted
                                    },
                                    maxLines = 1
                                )
                            }
                            Text(
                                text = microTag,
                                fontSize = 8.sp,
                                color = when {
                                    isRunning -> accent
                                    isCompleted -> QaEmerald
                                    isFailed -> ErrorCoral
                                    else -> colors.textMuted
                                },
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

@Composable
private fun ConversationsHistorySheetContent(
    activeProjectId: String,
    projectsState: StudioUiState<List<WebProject>>,
    onNewConversation: () -> Unit,
    onSelectProject: (WebProject) -> Unit
) {
    val colors = StudioTheme.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Conversaciones",
                    style = MaterialTheme.typography.titleLarge,
                    color = colors.textPrimary
                )
                Text(
                    text = "Retoma una web anterior o inicia una nueva",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary
                )
            }
            Button(
                onClick = onNewConversation,
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = ForgeOrange, contentColor = Color.White),
                modifier = Modifier.testTag("new_project_button")
            ) {
                Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text("Nueva", fontWeight = FontWeight.Bold)
            }
        }

        val projects = (projectsState as? StudioUiState.Success)?.data.orEmpty()
        if (projects.isEmpty()) {
            Surface(
                color = colors.surfaceElevated,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, colors.border),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Aún no hay conversaciones guardadas. Crea tu primera web y aparecerá aquí.",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary,
                    modifier = Modifier.padding(16.dp)
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 360.dp),
                contentPadding = PaddingValues(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(projects, key = { it.id }) { proj ->
                    val isSelected = proj.id == activeProjectId && activeProjectId.isNotBlank()
                    val dateLabel = remember(proj.updatedAtMillis, proj.createdAtMillis) {
                        val ms = if (proj.updatedAtMillis > 0L) proj.updatedAtMillis else proj.createdAtMillis
                        if (ms > 0L) SimpleDateFormat("dd MMM, HH:mm", Locale.getDefault()).format(Date(ms)) else "Reciente"
                    }
                    Surface(
                        color = if (isSelected) colors.accentContainer else colors.surfaceElevated,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(
                            width = if (isSelected) 1.4.dp else 1.dp,
                            color = if (isSelected) ForgeOrange else colors.border
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onSelectProject(proj) }
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = proj.title.ifBlank { "Proyecto Web" },
                                    style = MaterialTheme.typography.titleSmall,
                                    color = if (isSelected) colors.accentLabel else colors.textPrimary,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = dateLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = colors.textMuted
                                )
                            }
                            Text(
                                text = proj.prompt.ifBlank { proj.parsedCategory().label },
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.textSecondary,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(10.dp))
    }
}

@Composable
private fun NewConversationProjectTypeSelector(
    currentCategory: ProjectCategory,
    onBack: () -> Unit,
    onSelectCategory: (ProjectCategory) -> Unit
) {
    val colors = StudioTheme.colors
    val primaryCategories = remember {
        listOf(
            ProjectCategory.LANDING,
            ProjectCategory.WEB_APP,
            ProjectCategory.BLOG,
            ProjectCategory.DASHBOARD
        )
    }
    val secondaryCategories = remember {
        listOf(
            ProjectCategory.PORTFOLIO,
            ProjectCategory.ECOMMERCE,
            ProjectCategory.TOOL
        )
    }

    BackHandler(onBack = onBack)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("project_selector_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Volver a conversaciones",
                    tint = colors.textPrimary
                )
            }
            TallerBotAvatar(
                mood = roleMood(AgentRole.ARCHITECT),
                roleHint = AgentRole.ARCHITECT,
                size = 38.dp,
                showAura = false
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Tipo de proyecto",
                    style = MaterialTheme.typography.titleLarge,
                    color = colors.textPrimary
                )
                Text(
                    text = "Elige la estructura base para guiar al Arquitecto",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary
                )
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            primaryCategories.chunked(2).forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    rowItems.forEach { category ->
                        val meta = projectCategoryMeta(category)
                        val isCurrent = currentCategory == category
                        Surface(
                            color = if (isCurrent) meta.accent.copy(alpha = 0.12f) else colors.surfaceElevated,
                            shape = RoundedCornerShape(18.dp),
                            border = BorderStroke(
                                width = if (isCurrent) 1.5.dp else 1.dp,
                                color = if (isCurrent) meta.accent.copy(alpha = 0.78f) else colors.borderStrong
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(18.dp))
                                .clickable { onSelectCategory(category) }
                                .testTag("project_type_card_${category.name.lowercase()}")
                        ) {
                            Column(
                                modifier = Modifier.padding(13.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(34.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(meta.accent.copy(alpha = 0.16f))
                                            .border(1.dp, meta.accent.copy(alpha = 0.35f), RoundedCornerShape(10.dp)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = meta.icon,
                                            contentDescription = null,
                                            tint = meta.accent,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                    if (isCurrent) {
                                        Surface(
                                            color = meta.accent.copy(alpha = 0.18f),
                                            shape = RoundedCornerShape(50)
                                        ) {
                                            Text(
                                                text = "Actual",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontSize = 10.sp,
                                                color = meta.accent,
                                                fontWeight = FontWeight.SemiBold,
                                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                }

                                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    Text(
                                        text = category.label,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = colors.textPrimary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = category.hint,
                                        style = MaterialTheme.typography.bodySmall,
                                        fontSize = 11.sp,
                                        lineHeight = 15.sp,
                                        color = colors.textSecondary,
                                        minLines = 2,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }

                                Surface(
                                    color = colors.surface,
                                    shape = RoundedCornerShape(8.dp),
                                    border = BorderStroke(1.dp, colors.border)
                                ) {
                                    Text(
                                        text = meta.architectTag,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontSize = 10.sp,
                                        color = meta.accent,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = "Otros formatos disponibles",
                style = MaterialTheme.typography.labelMedium,
                color = colors.textMuted
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                secondaryCategories.forEach { category ->
                    val meta = projectCategoryMeta(category)
                    val isCurrent = currentCategory == category
                    Surface(
                        color = if (isCurrent) meta.accent.copy(alpha = 0.14f) else colors.surfaceElevated,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(
                            width = 1.dp,
                            color = if (isCurrent) meta.accent.copy(alpha = 0.7f) else colors.borderStrong
                        ),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(50))
                            .clickable { onSelectCategory(category) }
                            .testTag("project_type_card_${category.name.lowercase()}")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 13.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = meta.icon,
                                contentDescription = null,
                                tint = meta.accent,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = category.label,
                                style = MaterialTheme.typography.labelLarge,
                                color = colors.textPrimary
                            )
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(10.dp))
    }
}

@Composable
private fun StudioFloatingTopBar(
    workspace: StudioWorkspaceState,
    agentSettings: AgentTeamSettings,
    onOpenDrawer: (() -> Unit)?,
    onOpenConversations: () -> Unit,
    onSelectCategory: (ProjectCategory) -> Unit,
    onCycleThemeMode: () -> Unit,
    onCycleCssStrategy: () -> Unit
) {
    val colors = StudioTheme.colors
    var categoryMenuOpen by remember { mutableStateOf(false) }

    Surface(
        color = colors.surface,
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, colors.border),
        shadowElevation = 8.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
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

                IconButton(
                    onClick = onOpenConversations,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("studio_conversations_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Forum,
                        contentDescription = "Conversaciones y nueva",
                        tint = colors.textPrimary
                    )
                }

                Box {
                    Surface(
                        color = colors.surfaceElevated,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, colors.borderStrong),
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .clickable { categoryMenuOpen = true }
                            .testTag("studio_category_pill")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                Icons.Filled.AutoAwesome,
                                contentDescription = null,
                                tint = ForgeOrange,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = workspace.currentBundle?.title?.ifBlank { workspace.selectedCategory.label }
                                    ?: workspace.selectedCategory.label,
                                style = MaterialTheme.typography.labelLarge,
                                color = colors.textPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.widthIn(max = 140.dp)
                            )
                            Icon(
                                Icons.Filled.KeyboardArrowDown,
                                contentDescription = "Cambiar tipo",
                                tint = colors.textSecondary,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }

                    DropdownMenu(
                        expanded = categoryMenuOpen,
                        onDismissRequest = { categoryMenuOpen = false },
                        containerColor = colors.surfaceElevated
                    ) {
                        ProjectCategory.entries.forEach { cat ->
                            DropdownMenuItem(
                                text = {
                                    Column {
                                        Text(
                                            text = cat.label,
                                            color = if (workspace.selectedCategory == cat) ForgeOrange else colors.textPrimary,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                        Text(cat.hint, style = MaterialTheme.typography.bodySmall, color = colors.textSecondary)
                                    }
                                },
                                onClick = {
                                    onSelectCategory(cat)
                                    categoryMenuOpen = false
                                }
                            )
                        }
                    }
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                val themeIcon = when (agentSettings.parsedThemeMode()) {
                    ThemeModePreference.LIGHT -> Icons.Filled.LightMode
                    else -> Icons.Filled.DarkMode
                }
                IconButton(
                    onClick = onCycleThemeMode,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("studio_theme_button")
                ) {
                    Icon(
                        imageVector = themeIcon,
                        contentDescription = "Tema: ${agentSettings.parsedThemeMode().label}",
                        tint = if (agentSettings.parsedThemeMode() == ThemeModePreference.LIGHT) ForgeOrange else colors.textSecondary,
                        modifier = Modifier.size(18.dp)
                    )
                }

                Surface(
                    color = colors.surfaceElevated,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, colors.borderStrong),
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable(onClick = onCycleCssStrategy)
                        .testTag("studio_css_strategy_pill")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            Icons.Filled.Bolt,
                            contentDescription = "Estrategia CSS",
                            tint = colors.accentLabel,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = when (agentSettings.parsedCssStrategy().name) {
                                "TAILWIND_CDN" -> "Tailwind"
                                "GLASSMORPHISM" -> "Glass"
                                else -> "Auto"
                            },
                            style = MaterialTheme.typography.labelMedium,
                            color = colors.textPrimary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StudioHeroWelcomeContent(
    selectedCategory: ProjectCategory,
    onSuggestionClick: (HeroSuggestionPill) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    val categoryMeta = remember(selectedCategory) { projectCategoryMeta(selectedCategory) }
    val suggestions = remember(selectedCategory) { heroSuggestionsFor(selectedCategory) }
    val greeting = remember {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        when {
            hour in 5..11 -> "Buenos días"
            hour in 12..19 -> "Buenas tardes"
            else -> "Buenas noches"
        }
    }

    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 6.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(Modifier.height(6.dp))

        Text(
            text = greeting,
            style = MaterialTheme.typography.bodyMedium,
            color = colors.textSecondary
        )

        Spacer(Modifier.height(6.dp))

        TallerBotHeroStage(
            mood = TallerBotMood.IDLE,
            speechText = "¿Creamos algo? ✨",
            avatarSize = 112.dp
        )

        Spacer(Modifier.height(10.dp))

        Surface(
            color = categoryMeta.accent.copy(alpha = 0.12f),
            shape = RoundedCornerShape(50),
            border = BorderStroke(1.dp, categoryMeta.accent.copy(alpha = 0.38f))
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = categoryMeta.icon,
                    contentDescription = null,
                    tint = categoryMeta.accent,
                    modifier = Modifier.size(14.dp)
                )
                Text(
                    text = "Arquitecto listo para ${selectedCategory.label}",
                    style = MaterialTheme.typography.labelMedium,
                    color = categoryMeta.accent,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Spacer(Modifier.height(8.dp))

        Text(
            text = buildAnnotatedString {
                append("¿Qué quieres crear ")
                withStyle(SpanStyle(color = ForgeOrange)) {
                    append("hoy")
                }
                append("?")
            },
            fontFamily = SpaceGroteskFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 27.sp,
            lineHeight = 32.sp,
            color = colors.textPrimary,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "Describe tu ${selectedCategory.label.lowercase()} y nuestro equipo autónomo lo diseña, programa y evalúa en segundos.",
            style = MaterialTheme.typography.bodySmall,
            color = colors.textSecondary,
            textAlign = TextAlign.Center,
            modifier = Modifier.widthIn(max = 310.dp)
        )

        Spacer(Modifier.height(16.dp))

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            suggestions.forEach { item ->
                Surface(
                    color = if (item.highlighted) colors.accentContainer else colors.surfaceElevated,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(
                        width = 1.dp,
                        color = if (item.highlighted) ForgeOrange.copy(alpha = 0.65f) else colors.borderStrong
                    ),
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable { onSuggestionClick(item) }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = null,
                            tint = item.iconTint,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = item.label,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (item.highlighted) colors.accentLabel else colors.textPrimary
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun ActiveAgentStageAndPipeline(
    workspace: StudioWorkspaceState,
    steps: List<AgentStepProgress>,
    onOpenPreview: () -> Unit,
    onInspectAgent: (AgentStepProgress) -> Unit,
    modifier: Modifier = Modifier
) {
    val pipelineState = workspace.pipelineState
    var manualSelectedRole by remember { mutableStateOf<AgentRole?>(null) }

    val runningRole = workspace.activeAgent ?: (pipelineState as? PipelineState.Running)?.activeRole
    LaunchedEffect(runningRole) {
        if (runningRole != null) {
            manualSelectedRole = null
        }
    }

    val focusedRole = runningRole
        ?: manualSelectedRole
        ?: steps.lastOrNull { it.status == AgentStageStatus.COMPLETED || it.status == AgentStageStatus.FAILED }?.role
        ?: AgentRole.ARCHITECT

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        GlobalPipelineProgressPanel(
            steps = steps,
            pipelineState = pipelineState,
            selectedRole = focusedRole,
            onSelectStep = { step ->
                if (runningRole == null) {
                    manualSelectedRole = step.role
                } else {
                    onInspectAgent(step)
                }
            }
        )

        if (pipelineState is PipelineState.Error) {
            Surface(
                color = ErrorCoral.copy(alpha = 0.14f),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, ErrorCoral.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = pipelineState.message,
                    style = MaterialTheme.typography.bodySmall,
                    color = ErrorCoral,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }

        AnimatedContent(
            targetState = focusedRole,
            transitionSpec = {
                val enter = when (targetState) {
                    AgentRole.RESEARCHER,
                    AgentRole.ARCHITECT -> slideInVertically(tween(340)) { -it / 5 } + fadeIn(tween(300))
                    AgentRole.DESIGNER -> scaleIn(initialScale = 0.88f, animationSpec = tween(360)) + fadeIn(tween(300))
                    AgentRole.DEVELOPER -> slideInHorizontally(tween(320)) { it / 4 } + fadeIn(tween(260))
                    AgentRole.QA_REVIEWER -> slideInHorizontally(tween(320)) { -it / 4 } + fadeIn(tween(260))
                    AgentRole.CRITIC_JUDGE -> slideInVertically(tween(360)) { it / 4 } + scaleIn(initialScale = 0.94f, animationSpec = tween(340)) + fadeIn(tween(300))
                }
                val exit = when (targetState) {
                    AgentRole.DEVELOPER -> slideOutHorizontally(tween(220)) { -it / 5 } + fadeOut(tween(200))
                    AgentRole.QA_REVIEWER -> slideOutHorizontally(tween(220)) { it / 5 } + fadeOut(tween(200))
                    else -> scaleOut(targetScale = 0.96f, animationSpec = tween(220)) + fadeOut(tween(200))
                }
                enter togetherWith exit
            },
            label = "agent_stage_transition",
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) { targetRole ->
            val targetStep = steps.firstOrNull { it.role == targetRole } ?: AgentStepProgress(targetRole)
            val stepIndex = (steps.indexOfFirst { it.role == targetRole } + 1).coerceAtLeast(1)
            AgentLaborAnimatedStage(
                step = targetStep,
                stepIndex = stepIndex,
                totalSteps = steps.size,
                bundle = workspace.currentBundle,
                streamingPreview = (pipelineState as? PipelineState.Running)?.streamingPreview.orEmpty(),
                isCompletedRun = pipelineState is PipelineState.Completed,
                onInspectAgent = { onInspectAgent(targetStep) },
                onOpenPreview = onOpenPreview,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

/**
 * Full-height custom animated labor theater for whichever agent is currently active or selected.
 * Each agent renders a completely distinct animated scene & robot motion tailored to its labor.
 */
@Composable
private fun AgentLaborAnimatedStage(
    step: AgentStepProgress,
    stepIndex: Int,
    totalSteps: Int,
    bundle: com.example.model.GeneratedWebBundle?,
    streamingPreview: String,
    isCompletedRun: Boolean,
    onInspectAgent: () -> Unit,
    onOpenPreview: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    val accent = roleAccentColor(step.role)
    val isRunning = step.status == AgentStageStatus.RUNNING
    val isCompleted = step.status == AgentStageStatus.COMPLETED

    val infiniteTransition = rememberInfiniteTransition(label = "labor_theater_${step.role.name}")
    val scenePhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = when (step.role) {
                    AgentRole.DEVELOPER -> 2100
                    AgentRole.QA_REVIEWER -> 2000
                    AgentRole.CRITIC_JUDGE -> 2400
                    AgentRole.DESIGNER -> 3200
                    AgentRole.RESEARCHER,
                    AgentRole.ARCHITECT -> 2800
                },
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "scene_phase"
    )
    val breathAlpha by infiniteTransition.animateFloat(
        initialValue = 0.45f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 950, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "breath_alpha"
    )

    val speechLine = when {
        isRunning -> when (step.role) {
            AgentRole.RESEARCHER,
            AgentRole.ARCHITECT -> "Construyendo el muro y la estructura..."
            AgentRole.DESIGNER -> "Pintando la pared con paleta y estilo..."
            AgentRole.DEVELOPER -> "Programando en la laptop frente al muro..."
            AgentRole.QA_REVIEWER -> "Revisando con lupa cada detalle del muro..."
            AgentRole.CRITIC_JUDGE -> "Evaluando calidad y dictando veredicto..."
        }
        isCompleted && step.role == AgentRole.CRITIC_JUDGE && (bundle?.criticScore ?: 0) > 0 ->
            "Veredicto final: ${bundle?.criticScore}/100 ✨"
        isCompleted -> "${step.effectiveTaskLabel()} ✓"
        step.status == AgentStageStatus.FAILED -> "Se detectó un fallo en esta etapa"
        else -> step.role.subtitle
    }

    val stageMood = when {
        isRunning -> roleMood(step.role)
        isCompleted -> TallerBotMood.COMPLETED
        step.status == AgentStageStatus.FAILED -> TallerBotMood.FAILED
        else -> roleMood(step.role)
    }

    Surface(
        color = colors.surface,
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(
            width = if (isRunning) 1.5.dp else 1.dp,
            color = accent.copy(alpha = if (isRunning) 0.65f * breathAlpha else 0.35f)
        ),
        modifier = modifier
            .clip(RoundedCornerShape(24.dp))
            .testTag("agent_labor_stage_${step.role.name.lowercase()}")
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Soft Ambient Spotlight + Subtle Role Atmosphere (no uniform circles around the robot)
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                val cx = w / 2f
                val cy = h * 0.42f

                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            accent.copy(alpha = 0.14f * breathAlpha),
                            accent.copy(alpha = 0.03f),
                            Color.Transparent
                        ),
                        center = Offset(cx, cy),
                        radius = w * 0.65f
                    ),
                    radius = w * 0.65f,
                    center = Offset(cx, cy)
                )

                if (step.role == AgentRole.ARCHITECT) {
                    val stepPx = 28.dp.toPx()
                    val gridColor = accent.copy(alpha = 0.07f)
                    var gx = (scenePhase * stepPx) % stepPx
                    while (gx < w) {
                        drawLine(gridColor, Offset(gx, 0f), Offset(gx, h), 1f)
                        gx += stepPx
                    }
                    var gy = 0f
                    while (gy < h) {
                        drawLine(gridColor, Offset(0f, gy), Offset(w, gy), 1f)
                        gy += stepPx
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Top Stage Status Tag + Duration
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = accent.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, accent.copy(alpha = 0.45f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(if (isRunning) accent.copy(alpha = breathAlpha) else accent)
                            )
                            Text(
                                text = "PASO $stepIndex/$totalSteps · ${step.effectiveTaskLabel().uppercase()}",
                                style = MaterialTheme.typography.labelSmall,
                                color = accent,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    Text(
                        text = if (step.durationMs > 0L) String.format("%.1fs", step.durationMs / 1000f) else "Detalles",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.textSecondary,
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .clickable(onClick = onInspectAgent)
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }

                // Center Interactive Workshop Diorama (Wall construction, Paint roller, Laptop, Magnifying glass, Judge)
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.clickable(onClick = onInspectAgent)
                ) {
                    AgentWorkshopDiorama(
                        role = step.role,
                        status = step.status,
                        speechText = speechLine,
                        workloadProgress = step.workloadProgress
                    )

                    Text(
                        text = step.role.title,
                        fontFamily = SpaceGroteskFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = colors.textPrimary
                    )

                    Text(
                        text = step.summary.ifBlank { step.role.responsibility },
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textSecondary,
                        textAlign = TextAlign.Center,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.widthIn(max = 300.dp)
                    )
                }

                // Role-Specific Interactive Visual Labor Scene + Bottom CTA/Progress
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    RoleSpecificLaborScene(
                        role = step.role,
                        scenePhase = scenePhase,
                        breathAlpha = breathAlpha,
                        streamingPreview = streamingPreview,
                        bundle = bundle,
                        isCompleted = isCompleted,
                        onInspectAgent = onInspectAgent
                    )

                    if (isRunning) {
                        LinearProgressIndicator(
                            progress = { step.workloadProgress.coerceIn(0.12f, 0.96f) },
                            color = accent,
                            trackColor = accent.copy(alpha = 0.16f),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(5.dp)
                                .clip(RoundedCornerShape(50))
                        )
                    } else if (isCompletedRun && bundle != null) {
                        Button(
                            onClick = onOpenPreview,
                            shape = RoundedCornerShape(50),
                            colors = ButtonDefaults.buttonColors(containerColor = ForgeOrange, contentColor = Color.White),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("open_preview_from_agents_button")
                        ) {
                            Icon(Icons.Filled.Visibility, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Abrir Vista Previa en Vivo", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

/**
 * Distinct live visual vignette inside the active agent stage showing what that exact agent is doing.
 */
@Composable
private fun RoleSpecificLaborScene(
    role: AgentRole,
    scenePhase: Float,
    breathAlpha: Float,
    streamingPreview: String,
    bundle: com.example.model.GeneratedWebBundle?,
    isCompleted: Boolean,
    onInspectAgent: () -> Unit
) {
    val colors = StudioTheme.colors
    val accent = roleAccentColor(role)

    Surface(
        color = colors.surfaceElevated,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.35f)),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onInspectAgent)
    ) {
        when (role) {
            AgentRole.RESEARCHER -> {
                // Radar de búsqueda: ondas concéntricas con un punto que late
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(modifier = Modifier.size(30.dp), contentAlignment = Alignment.Center) {
                        listOf(1f, 0.66f, 0.36f).forEach { factor ->
                            Box(
                                modifier = Modifier
                                    .size(30.dp * factor)
                                    .clip(CircleShape)
                                    .border(
                                        width = 1.dp,
                                        color = accent.copy(alpha = 0.18f + 0.22f * (1f - factor)),
                                        shape = CircleShape
                                    )
                            )
                        }
                        Box(
                            modifier = Modifier
                                .size(7.dp)
                                .clip(CircleShape)
                                .background(accent.copy(alpha = 0.9f))
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Investigador web",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = colors.textPrimary
                        )
                        Text(
                            text = when {
                                isCompleted -> "Referencias reales listas"
                                scenePhase > 0.01f -> "Google Search en servidor"
                                else -> "Se activa al generar"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.textSecondary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Surface(
                        color = accent.copy(alpha = 0.18f),
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, accent.copy(alpha = 0.5f))
                    ) {
                        Text(
                            text = "Web",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = accent,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            AgentRole.ARCHITECT -> {
                // Self-assembling wireframe blueprint blocks
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Canvas(modifier = Modifier.size(width = 96.dp, height = 56.dp)) {
                        val w = size.width
                        val h = size.height
                        val step1 = (scenePhase * 3f).coerceIn(0f, 1f)
                        val step2 = ((scenePhase - 0.25f) * 3f).coerceIn(0f, 1f)
                        val step3 = ((scenePhase - 0.50f) * 3f).coerceIn(0f, 1f)

                        drawRoundRect(
                            color = accent.copy(alpha = 0.28f * step1),
                            topLeft = Offset(0f, 0f),
                            size = Size(w * step1, h * 0.20f),
                            cornerRadius = CornerRadius(6f, 6f)
                        )
                        drawRoundRect(
                            color = accent.copy(alpha = 0.20f * step2),
                            topLeft = Offset(0f, h * 0.28f),
                            size = Size(w, h * 0.34f * step2),
                            cornerRadius = CornerRadius(8f, 8f),
                            style = Stroke(width = 1.5.dp.toPx())
                        )
                        drawRoundRect(
                            color = accent.copy(alpha = 0.24f * step3),
                            topLeft = Offset(0f, h * 0.70f),
                            size = Size(w * 0.46f, h * 0.28f * step3),
                            cornerRadius = CornerRadius(6f, 6f)
                        )
                        drawRoundRect(
                            color = accent.copy(alpha = 0.24f * step3),
                            topLeft = Offset(w * 0.54f, h * 0.70f),
                            size = Size(w * 0.46f, h * 0.28f * step3),
                            cornerRadius = CornerRadius(6f, 6f)
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(
                            text = "Plano Estructural",
                            style = MaterialTheme.typography.labelMedium,
                            color = accent,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Navbar · Hero · Grid modular · Flujos JS",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.textSecondary,
                            maxLines = 2
                        )
                    }
                }
            }

            AgentRole.DESIGNER -> {
                // Live Chromatic Swatches + Typography Specimen Card
                val swatches = listOf(ForgeOrange, DesignerViolet, DeveloperCyan, QaEmerald)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(
                                    Brush.linearGradient(
                                        listOf(DesignerViolet.copy(alpha = 0.35f), ForgeOrange.copy(alpha = 0.35f))
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Aa",
                                fontFamily = SpaceGroteskFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = colors.textPrimary
                            )
                        }
                        Column {
                            Text("Tokens Visuales", style = MaterialTheme.typography.labelMedium, color = accent, fontWeight = FontWeight.Bold)
                            Text("Paleta · Contraste · Tipografía", style = MaterialTheme.typography.bodySmall, color = colors.textSecondary)
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                        swatches.forEachIndexed { idx, c ->
                            val wave = (sin(scenePhase * 2f * PI.toFloat() + idx * 1.1f) + 1f) / 2f
                            Box(
                                modifier = Modifier
                                    .size((14 + (wave * 6)).dp)
                                    .clip(CircleShape)
                                    .background(c)
                                    .border(1.dp, Color.White.copy(alpha = 0.45f), CircleShape)
                            )
                        }
                    }
                }
            }

            AgentRole.DEVELOPER -> {
                // Live Streaming Code Console or Animated Typing Tracks
                Surface(
                    color = colors.codeSurface,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(6.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "index.html · styles.css · app.js",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 10.sp,
                                color = DeveloperCyan
                            )
                            Text(
                                text = if (breathAlpha > 0.7f) "● REC" else "○ REC",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 10.sp,
                                color = ForgeOrange
                            )
                        }
                        if (streamingPreview.isNotBlank()) {
                            Text(
                                text = streamingPreview,
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 10.sp,
                                lineHeight = 14.sp,
                                color = colors.textPrimary,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        } else {
                            val snippetSamples = listOf(
                                "<main class=\"hero-grid\">",
                                "  display: grid; gap: 1.5rem;",
                                "  initInteractiveControls();"
                            )
                            val activeIdx = (scenePhase * 3f).toInt().coerceIn(0, 2)
                            Text(
                                text = snippetSamples[activeIdx] + if (breathAlpha > 0.7f) " ▌" else "",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 11.sp,
                                color = colors.textPrimary,
                                maxLines = 1
                            )
                        }
                    }
                }
            }

            AgentRole.QA_REVIEWER -> {
                // Sequential Laser Diagnostic Checklist
                val checks = listOf("Móvil 375px", "DOM & JS", "A11y WCAG")
                val activeCheckIdx = (scenePhase * 3f).toInt().coerceIn(0, 2)
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Scanner de Diagnóstico QA",
                        style = MaterialTheme.typography.labelMedium,
                        color = accent,
                        fontWeight = FontWeight.Bold
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        checks.forEachIndexed { idx, label ->
                            val lit = isCompleted || idx <= activeCheckIdx
                            Surface(
                                color = if (lit) QaEmerald.copy(alpha = 0.18f) else colors.surface,
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, if (lit) QaEmerald.copy(alpha = 0.65f) else colors.border),
                                modifier = Modifier.weight(1f)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        Icons.Filled.CheckCircle,
                                        contentDescription = null,
                                        tint = if (lit) QaEmerald else colors.textMuted,
                                        modifier = Modifier.size(11.dp)
                                    )
                                    Text(
                                        text = label,
                                        fontSize = 10.sp,
                                        color = if (lit) colors.textPrimary else colors.textMuted,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }

            AgentRole.CRITIC_JUDGE -> {
                // Judicial Score & Verdict Meter
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            Icons.Filled.Gavel,
                            contentDescription = null,
                            tint = CriticGold,
                            modifier = Modifier.size(20.dp)
                        )
                        Column {
                            Text(
                                text = "Tribunal de Calidad",
                                style = MaterialTheme.typography.labelMedium,
                                color = CriticCrimson,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isCompleted && (bundle?.criticScore ?: 0) > 0) {
                                    "Dictamen cerrado · Toca para leer informe"
                                } else {
                                    "Sopesando estética, fluidez y acabado"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.textSecondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    Surface(
                        color = CriticGold.copy(alpha = 0.18f),
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, CriticGold.copy(alpha = 0.55f))
                    ) {
                        Text(
                            text = if (isCompleted && (bundle?.criticScore ?: 0) > 0) {
                                "${bundle?.criticScore}/100"
                            } else {
                                "Juez"
                            },
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = CriticGold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun RunningPipelineControlBar(
    activeRole: AgentRole,
    activeTaskTag: String,
    workloadProgress: Float,
    onCancelRun: () -> Unit
) {
    val colors = StudioTheme.colors
    val accent = roleAccentColor(activeRole)
    Surface(
        color = colors.surface,
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.55f)),
        shadowElevation = 6.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 10.dp, end = 6.dp, top = 5.dp, bottom = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                TallerBotAvatar(
                    mood = roleMood(activeRole),
                    roleHint = activeRole,
                    size = 30.dp,
                    showAura = true,
                    workloadLevel = workloadProgress
                )
                Text(
                    text = "${activeRole.title} · $activeTaskTag",
                    style = MaterialTheme.typography.labelLarge,
                    color = colors.textPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Surface(
                color = ErrorCoral.copy(alpha = 0.16f),
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, ErrorCoral.copy(alpha = 0.55f)),
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .clickable(onClick = onCancelRun)
                    .testTag("cancel_pipeline_button")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Stop,
                        contentDescription = "Detener equipo",
                        tint = ErrorCoral,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "Detener",
                        style = MaterialTheme.typography.labelMedium,
                        color = ErrorCoral,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@Composable
private fun StudioBottomComposerDock(
    workspace: StudioWorkspaceState,
    iterateMode: Boolean,
    onToggleIterateMode: (Boolean) -> Unit,
    onPromptChange: (String) -> Unit,
    onSelectDetailMode: (GenerationDetailMode) -> Unit,
    onDetachComponent: (LibraryComponent) -> Unit,
    onAttachFile: (AttachedFile) -> Unit,
    onDetachFile: (String) -> Unit,
    onShowMessage: (String) -> Unit,
    onLaunchTeam: () -> Unit,
    onIterate: (String) -> Unit,
    onCancelRun: () -> Unit
) {
    val colors = StudioTheme.colors
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val isRunning = workspace.pipelineState is PipelineState.Running
    val hasBundle = workspace.currentBundle != null
    var iterationDraft by remember { mutableStateOf("") }
    var uploadMenuOpen by remember { mutableStateOf(false) }

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            scope.launch {
                val attached = withContext(Dispatchers.IO) { readImageAttachment(context, uri) }
                if (attached != null) {
                    onAttachFile(attached)
                } else {
                    onShowMessage("No se pudo leer la imagen seleccionada.")
                }
            }
        }
    }

    val documentPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            scope.launch {
                val attached = withContext(Dispatchers.IO) { readDocumentAttachment(context, uri) }
                if (attached != null) {
                    onAttachFile(attached)
                } else {
                    onShowMessage("No se pudo leer el archivo seleccionado.")
                }
            }
        }
    }

    val activeText = if (hasBundle && iterateMode) iterationDraft else workspace.promptInput
    val borderBrush = Brush.linearGradient(
        colors = listOf(
            ForgeOrange.copy(alpha = 0.72f),
            ForgeAmber.copy(alpha = 0.30f),
            ForgeOrange.copy(alpha = 0.65f)
        )
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        val hasAttachments = workspace.attachedFiles.isNotEmpty() || workspace.attachedComponents.isNotEmpty()
        AnimatedVisibility(visible = hasAttachments) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                workspace.attachedFiles.forEach { file ->
                    InputChip(
                        selected = true,
                        onClick = { onDetachFile(file.id) },
                        leadingIcon = {
                            Icon(
                                imageVector = if (file.isImage) Icons.Filled.Image else Icons.Filled.Description,
                                contentDescription = null,
                                tint = DeveloperCyan,
                                modifier = Modifier.size(14.dp)
                            )
                        },
                        label = { Text(file.name, style = MaterialTheme.typography.labelSmall, maxLines = 1) },
                        trailingIcon = {
                            Icon(Icons.Filled.Close, contentDescription = "Quitar archivo", modifier = Modifier.size(14.dp))
                        },
                        colors = InputChipDefaults.inputChipColors(
                            selectedContainerColor = DeveloperCyan.copy(alpha = 0.16f),
                            selectedLabelColor = colors.textPrimary
                        )
                    )
                }
                workspace.attachedComponents.forEach { comp ->
                    InputChip(
                        selected = true,
                        onClick = { onDetachComponent(comp) },
                        label = { Text(comp.name, style = MaterialTheme.typography.labelSmall) },
                        trailingIcon = {
                            Icon(Icons.Filled.Close, contentDescription = "Quitar", modifier = Modifier.size(14.dp))
                        },
                        colors = InputChipDefaults.inputChipColors(
                            selectedContainerColor = DesignerViolet.copy(alpha = 0.18f),
                            selectedLabelColor = colors.textPrimary
                        )
                    )
                }
            }
        }

        Surface(
            color = colors.surface,
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.2.dp, borderBrush),
            shadowElevation = 10.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.AutoAwesome,
                        contentDescription = null,
                        tint = ForgeOrange,
                        modifier = Modifier
                            .padding(top = 3.dp)
                            .size(18.dp)
                    )

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .padding(top = 1.dp)
                    ) {
                        if (activeText.isEmpty()) {
                            val newPromptPlaceholder = when (workspace.selectedCategory) {
                                ProjectCategory.LANDING -> "Describe tu Landing Page (producto, oferta, CTA...)"
                                ProjectCategory.WEB_APP -> "Describe tu Web App (vistas, funciones, estado...)"
                                ProjectCategory.BLOG -> "Describe tu Blog (temática, categorías, estilo...)"
                                ProjectCategory.DASHBOARD -> "Describe tu Dashboard (KPIs, gráficos, tablas...)"
                                ProjectCategory.PORTFOLIO -> "Describe tu Portafolio (especialidad, galería...)"
                                ProjectCategory.ECOMMERCE -> "Describe tu Tienda Web (productos, filtros, carrito...)"
                                ProjectCategory.TOOL -> "Describe tu Herramienta (cálculo, entradas, resultado...)"
                            }
                            Text(
                                text = if (hasBundle && iterateMode) {
                                    "Pide un ajuste (ej. Cambia los botones a dorado...)"
                                } else {
                                    newPromptPlaceholder
                                },
                                style = MaterialTheme.typography.bodyLarge,
                                color = colors.textMuted
                            )
                        }
                        BasicTextField(
                            value = activeText,
                            onValueChange = { value ->
                                if (hasBundle && iterateMode) {
                                    iterationDraft = value.take(2000)
                                } else {
                                    onPromptChange(value)
                                }
                            },
                            textStyle = MaterialTheme.typography.bodyLarge.copy(color = colors.textPrimary),
                            cursorBrush = SolidColor(ForgeOrange),
                            maxLines = 4,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag(if (hasBundle && iterateMode) "iterate_input" else "studio_prompt_input")
                        )
                    }

                    if (hasBundle && !isRunning) {
                        Surface(
                            color = if (iterateMode) DesignerViolet.copy(alpha = 0.2f) else colors.accentContainer,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .clickable { onToggleIterateMode(!iterateMode) }
                        ) {
                            Text(
                                text = if (iterateMode) "Ajustar" else "Nueva",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (iterateMode) DesignerViolet else colors.accentLabel,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box {
                        ComposerCircleIcon(
                            icon = Icons.Filled.AttachFile,
                            contentDescription = "Subir archivo o imagen",
                            badgeCount = workspace.attachedFiles.size,
                            onClick = { uploadMenuOpen = true },
                            testTag = "attach_file_button"
                        )
                        DropdownMenu(
                            expanded = uploadMenuOpen,
                            onDismissRequest = { uploadMenuOpen = false },
                            containerColor = colors.surfaceElevated
                        ) {
                            DropdownMenuItem(
                                leadingIcon = {
                                    Icon(Icons.Filled.Image, contentDescription = null, tint = ForgeOrange)
                                },
                                text = {
                                    Text("Subir imagen / diseño", color = colors.textPrimary)
                                },
                                onClick = {
                                    uploadMenuOpen = false
                                    imagePickerLauncher.launch(
                                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                    )
                                }
                            )
                            DropdownMenuItem(
                                leadingIcon = {
                                    Icon(Icons.Filled.Description, contentDescription = null, tint = DeveloperCyan)
                                },
                                text = {
                                    Text("Subir archivo (HTML, CSS, JS, TXT)", color = colors.textPrimary)
                                },
                                onClick = {
                                    uploadMenuOpen = false
                                    documentPickerLauncher.launch(
                                        arrayOf("text/*", "application/json", "application/javascript")
                                    )
                                }
                            )
                        }
                    }

                    Box(
                        modifier = Modifier.weight(1f),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Surface(
                            color = colors.surfaceElevated,
                            shape = RoundedCornerShape(50),
                            border = BorderStroke(1.dp, colors.border)
                        ) {
                            Row(
                                modifier = Modifier
                                    .horizontalScroll(rememberScrollState())
                                    .padding(3.dp),
                                horizontalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                GenerationDetailMode.entries.forEach { mode ->
                                    val selected = workspace.detailMode == mode
                                    Surface(
                                        color = if (selected) colors.surfaceHighest else Color.Transparent,
                                        shape = RoundedCornerShape(50),
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(50))
                                            .clickable { onSelectDetailMode(mode) }
                                    ) {
                                        Text(
                                            text = mode.label,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                                            color = if (selected) colors.textPrimary else colors.textMuted,
                                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    if (isRunning) {
                        IconButton(
                            onClick = onCancelRun,
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(ErrorCoral.copy(alpha = 0.22f))
                                .border(1.dp, ErrorCoral.copy(alpha = 0.6f), CircleShape)
                                .testTag("cancel_pipeline_button")
                        ) {
                            Icon(Icons.Filled.Stop, contentDescription = "Detener equipo", tint = ErrorCoral)
                        }
                    } else {
                        val canSend = activeText.isNotBlank()
                        IconButton(
                            onClick = {
                                if (hasBundle && iterateMode) {
                                    val req = iterationDraft.trim()
                                    if (req.isNotBlank()) {
                                        iterationDraft = ""
                                        onIterate(req)
                                    }
                                } else {
                                    onLaunchTeam()
                                }
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(if (canSend) ForgeOrange else colors.surfaceElevated)
                                .border(
                                    width = 1.dp,
                                    color = if (canSend) ForgeAmber else colors.borderStrong,
                                    shape = CircleShape
                                )
                                .testTag(if (hasBundle && iterateMode) "iterate_send_button" else "launch_agents_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Send,
                                contentDescription = if (hasBundle && iterateMode) "Aplicar ajuste" else "Lanzar equipo de agentes",
                                tint = if (canSend) Color.White else colors.textMuted,
                                modifier = Modifier.size(19.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ComposerCircleIcon(
    icon: ImageVector,
    contentDescription: String,
    badgeCount: Int = 0,
    onClick: () -> Unit,
    testTag: String
) {
    val colors = StudioTheme.colors
    Box(contentAlignment = Alignment.TopEnd) {
        Surface(
            color = colors.surfaceElevated,
            shape = CircleShape,
            border = BorderStroke(1.dp, colors.borderStrong),
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .clickable(onClick = onClick)
                .testTag(testTag)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = contentDescription,
                    tint = if (badgeCount > 0) ForgeOrange else colors.textSecondary,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
        if (badgeCount > 0) {
            Surface(
                color = ForgeOrange,
                shape = CircleShape,
                modifier = Modifier.size(16.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = badgeCount.toString(),
                        style = MaterialTheme.typography.labelSmall,
                        fontSize = 9.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun StudioPillTabSwitcher(
    tabs: List<String>,
    selectedIndex: Int,
    onSelectTab: (Int) -> Unit,
    testTags: List<String> = emptyList()
) {
    val colors = StudioTheme.colors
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
            tabs.forEachIndexed { idx, label ->
                val selected = selectedIndex == idx
                val tag = testTags.getOrNull(idx)
                Surface(
                    color = if (selected) colors.accentContainer else Color.Transparent,
                    shape = RoundedCornerShape(50),
                    border = if (selected) BorderStroke(1.dp, ForgeOrange.copy(alpha = 0.65f)) else null,
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(50))
                        .clickable { onSelectTab(idx) }
                        .let { m -> if (tag != null) m.testTag(tag) else m }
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
}

@Composable
private fun EmptyPreviewPlaceholder(modifier: Modifier = Modifier) {
    val colors = StudioTheme.colors
    Surface(
        color = colors.surface,
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(1.dp, colors.border),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            TallerBotHeroStage(
                mood = TallerBotMood.IDLE,
                speechText = "Vista previa lista aquí ✨",
                avatarSize = 92.dp
            )
            Spacer(Modifier.height(10.dp))
            Text(
                text = "Vista Previa en Vivo",
                style = MaterialTheme.typography.titleLarge,
                color = colors.textPrimary
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "Describe tu web o web app y lanza al equipo de 4 agentes + Crítico Juez para verla cobrar vida aquí.",
                style = MaterialTheme.typography.bodyMedium,
                color = colors.textSecondary,
                textAlign = TextAlign.Center,
                modifier = Modifier.widthIn(max = 320.dp)
            )
        }
    }
}

private fun resolveHeroAccent(pipelineState: PipelineState): Color = when (pipelineState) {
    is PipelineState.Idle -> ForgeOrange
    is PipelineState.Running -> roleAccentColor(pipelineState.activeRole)
    is PipelineState.Completed -> QaEmerald
    is PipelineState.Error -> ErrorCoral
}

private fun queryDisplayName(context: Context, uri: Uri, fallback: String): String {
    return runCatching {
        context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { c ->
            if (c.moveToFirst()) c.getString(0)?.takeIf { it.isNotBlank() } else null
        }
    }.getOrNull() ?: fallback
}

private fun readImageAttachment(context: Context, uri: Uri): AttachedFile? {
    return runCatching {
        val name = queryDisplayName(context, uri, "imagen.jpg")
        val mime = context.contentResolver.getType(uri) ?: "image/jpeg"
        val rawBytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() } ?: return null
        val decoded = BitmapFactory.decodeByteArray(rawBytes, 0, rawBytes.size) ?: return null
        val maxDim = 1024
        val scaled = if (decoded.width > maxDim || decoded.height > maxDim) {
            val ratio = minOf(maxDim.toFloat() / decoded.width, maxDim.toFloat() / decoded.height)
            Bitmap.createScaledBitmap(
                decoded,
                (decoded.width * ratio).toInt().coerceAtLeast(1),
                (decoded.height * ratio).toInt().coerceAtLeast(1),
                true
            )
        } else {
            decoded
        }
        val out = ByteArrayOutputStream()
        scaled.compress(Bitmap.CompressFormat.JPEG, 85, out)
        AttachedFile(
            id = UUID.randomUUID().toString(),
            name = name,
            mimeType = mime,
            imageBytes = out.toByteArray()
        )
    }.getOrNull()
}

private fun readDocumentAttachment(context: Context, uri: Uri): AttachedFile? {
    return runCatching {
        val name = queryDisplayName(context, uri, "archivo.txt")
        val mime = context.contentResolver.getType(uri) ?: "text/plain"
        val text = context.contentResolver.openInputStream(uri)?.bufferedReader(Charsets.UTF_8)?.use { reader ->
            val buf = CharArray(16_000)
            val count = reader.read(buf)
            if (count > 0) String(buf, 0, count) else ""
        } ?: return null
        if (text.isBlank()) return null
        AttachedFile(
            id = UUID.randomUUID().toString(),
            name = name,
            mimeType = mime,
            textContent = text
        )
    }.getOrNull()
}
