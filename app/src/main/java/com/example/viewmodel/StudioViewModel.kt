package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.AgentManager
import com.example.ai.AgentManagerState
import com.example.ai.LibraryLibrarian
import com.example.ai.LibraryMatch
import com.example.ai.AgentRunRecorder
import com.example.ai.MultiAgentOrchestrator
import com.example.model.AgentRun
import com.example.model.AgentRunEvent
import com.example.model.RunStatus
import com.example.data.StudioRepository
import com.example.model.AgentRole
import com.example.model.AgentStageStatus
import com.example.model.AgentStepProgress
import com.example.model.AgentTeamSettings
import com.example.model.AiColorSchemeOption
import com.example.model.AiColorSchemeUiState
import com.example.model.AttachedFile
import com.example.model.CanvasGridSnapper
import com.example.model.CanvasLayoutBlock
import com.example.model.ComponentDefinition
import com.example.model.CssStrategy
import com.example.model.CustomCssProperties
import com.example.model.GeneratedWebBundle
import com.example.model.GenerationDetailMode
import com.example.model.GridPlacement
import com.example.model.LibraryCategory
import com.example.model.LibraryComponent
import com.example.model.PageTemplate
import com.example.model.PipelineState
import com.example.model.PredefinedLayoutCatalog
import com.example.model.PredefinedLayoutElement
import com.example.model.StarterLibraryCatalog
import com.example.model.ProjectCategory
import com.example.model.StudioUiState
import com.example.model.ThemeModePreference
import com.example.model.ViewportMode
import com.example.model.WebProject
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class StudioWorkspaceState(
    val activeProjectId: String = "",
    val activeProjectCreatedAtMillis: Long = 0L,
    val promptInput: String = "",
    val selectedCategory: ProjectCategory = ProjectCategory.LANDING,
    val detailMode: GenerationDetailMode = GenerationDetailMode.NORMAL,
    val attachedComponents: List<LibraryComponent> = emptyList(),
    val attachedFiles: List<AttachedFile> = emptyList(),
    val canvasBlocks: List<CanvasLayoutBlock> = emptyList(),
    val selectedCanvasBlockId: String? = null,
    val colorSchemeState: AiColorSchemeUiState = AiColorSchemeUiState.Idle,
    val snapToGridEnabled: Boolean = true,
    val gridStepPx: Int = CanvasGridSnapper.DEFAULT_GRID_STEP_PX,
    val focusCanvasTrigger: Int = 0,
    val activeAgent: AgentRole? = null,
    val pipelineState: PipelineState = PipelineState.Idle,
    val currentBundle: GeneratedWebBundle? = null,
    val viewportMode: ViewportMode = ViewportMode.MOBILE,
    val consoleLogs: List<String> = emptyList(),
    val isSaving: Boolean = false,
    val statusMessage: String? = null,
    /** Componente recién eliminado, para ofrecer "Deshacer" en el snackbar. */
    val lastDeletedComponent: LibraryComponent? = null,
    /** Resultado del agente Bibliotecario para el brief actual. */
    val librarianMatches: List<LibraryMatch> = emptyList(),
    val librarianQuery: String = "",
    val librarianLoading: Boolean = false
)

class StudioViewModel(
    private val repository: StudioRepository,
    private val agentManager: AgentManager,
    private val orchestrator: MultiAgentOrchestrator,
    /** Log de ejecuciones. Opcional: sin él la app funciona igual, solo no se graba. */
    private val runRecorder: AgentRunRecorder? = null,
    /** Investigador web del equipo autónomo (Google Search en servidor). */
    private val researchAgent: com.example.ai.ResearchAgent? = null
) : ViewModel() {

    // ─────────────────── log de ejecuciones (pantalla «Ejecuciones») ─────────

    private val _runs = MutableStateFlow<List<AgentRun>>(emptyList())
    val runs: StateFlow<List<AgentRun>> = _runs.asStateFlow()

    private val _runDetail = MutableStateFlow<AgentRun?>(null)
    val runDetail: StateFlow<AgentRun?> = _runDetail.asStateFlow()

    private val _runEvents = MutableStateFlow<List<AgentRunEvent>>(emptyList())
    val runEvents: StateFlow<List<AgentRunEvent>> = _runEvents.asStateFlow()

    /** Recarga la lista de ejecuciones. Se llama al abrir la pantalla. */
    fun refreshRuns() {
        val recorder = runRecorder ?: return
        viewModelScope.launch {
            _runs.value = recorder.loadRuns()
        }
    }

    /** Abre el detalle de una ejecución y carga sus eventos. */
    fun openRun(run: AgentRun) {
        _runDetail.value = run
        val recorder = runRecorder ?: return
        viewModelScope.launch {
            _runEvents.value = recorder.loadEvents(run.id)
        }
    }

    fun closeRunDetail() {
        _runDetail.value = null
        _runEvents.value = emptyList()
    }

    /** Borra una ejecución y su log. */
    fun deleteRun(runId: String) {
        val recorder = runRecorder ?: return
        viewModelScope.launch {
            recorder.deleteRun(runId)
            _runs.value = recorder.loadRuns()
            if (_runDetail.value?.id == runId) closeRunDetail()
        }
    }

    val agentManagerState: StateFlow<AgentManagerState> = agentManager.state

    val projectsState: StateFlow<StudioUiState<List<WebProject>>> = repository.observeProjects()
        .map<List<WebProject>, StudioUiState<List<WebProject>>> { StudioUiState.Success(it) }
        .catch { error ->
            if (error is CancellationException) throw error
            Log.w(TAG, "Error observing projects", error)
            emit(StudioUiState.Error(error.localizedMessage ?: "No se pudieron cargar los proyectos."))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = StudioUiState.Loading
        )

    val libraryState: StateFlow<StudioUiState<List<LibraryComponent>>> = repository.observeLibraryItems()
        .map<List<LibraryComponent>, StudioUiState<List<LibraryComponent>>> { items ->
            // Mantiene el índice BM25 del Bibliotecario al día con la biblioteca real.
            LibraryLibrarian.rebuildIfNeeded(items)
            StudioUiState.Success(items)
        }
        .catch { error ->
            if (error is CancellationException) throw error
            Log.w(TAG, "Error observing library", error)
            emit(StudioUiState.Error(error.localizedMessage ?: "No se pudo cargar la biblioteca."))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = StudioUiState.Loading
        )

    /**
     * Papelera: piezas borradas que aún se pueden recuperar.
     * Va aparte de `libraryState` para que la biblioteca viva nunca muestre nada borrado,
     * ni siquiera durante un frame.
     */
    val trashedLibraryState: StateFlow<StudioUiState<List<LibraryComponent>>> =
        repository.observeDeletedLibraryItems()
            .map<List<LibraryComponent>, StudioUiState<List<LibraryComponent>>> { StudioUiState.Success(it) }
            .catch { error ->
                if (error is CancellationException) throw error
                emit(StudioUiState.Error(error.localizedMessage ?: "No se pudo leer la papelera."))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000L),
                initialValue = StudioUiState.Loading
            )

    val settingsState: StateFlow<AgentTeamSettings> = repository.observeAgentSettings()
        .catch { error ->
            if (error is CancellationException) throw error
            Log.w(TAG, "Error observing agent settings", error)
            emit(AgentTeamSettings())
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = AgentTeamSettings()
        )

    init {
        viewModelScope.launch {
            // Siembra el catálogo del sistema (240 piezas) la primera vez.
            repository.seedCatalogIfNeeded()
            // Limpia la papelera con más de 30 días.
            repository.purgeDeletedLibraryItems(olderThanDays = 30)
        }
    }

    private val _workspace = MutableStateFlow(StudioWorkspaceState())
    val workspace: StateFlow<StudioWorkspaceState> = _workspace.asStateFlow()

    private var activePipelineJob: Job? = null
    private var activeColorSchemeJob: Job? = null

    init {
        viewModelScope.launch {
            agentManager.state.collect { managerState ->
                _workspace.update { current ->
                    current.copy(
                        activeAgent = managerState.activeAgent,
                        pipelineState = managerState.pipelineState
                    )
                }
            }
        }
    }

    fun updatePrompt(prompt: String) {
        _workspace.update { it.copy(promptInput = prompt.take(4000)) }
    }

    fun selectCategory(category: ProjectCategory) {
        _workspace.update { it.copy(selectedCategory = category) }
    }

    fun setDetailMode(mode: GenerationDetailMode) {
        _workspace.update { it.copy(detailMode = mode) }
    }

    fun cycleCssStrategy() {
        val current = settingsState.value
        val entries = CssStrategy.entries
        val next = entries[(entries.indexOf(current.parsedCssStrategy()) + 1) % entries.size]
        viewModelScope.launch {
            repository.saveAgentSettings(current.copy(cssStrategy = next.name))
                .onSuccess {
                    _workspace.update { it.copy(statusMessage = "CSS: ${next.label}") }
                }
        }
    }

    fun cycleThemeMode() {
        val current = settingsState.value
        val entries = ThemeModePreference.entries
        val next = entries[(entries.indexOf(current.parsedThemeMode()) + 1) % entries.size]
        viewModelScope.launch {
            repository.saveAgentSettings(current.copy(defaultThemeMode = next.name))
                .onSuccess {
                    _workspace.update { it.copy(statusMessage = "Tema: ${next.label}") }
                }
        }
    }

    fun setViewportMode(mode: ViewportMode) {
        _workspace.update { it.copy(viewportMode = mode) }
    }

    fun appendConsoleLog(logLine: String) {
        _workspace.update { state ->
            val updated = (state.consoleLogs + logLine).takeLast(40)
            state.copy(consoleLogs = updated)
        }
    }

    fun clearConsoleLogs() {
        _workspace.update { it.copy(consoleLogs = emptyList()) }
    }

    fun consumeStatusMessage() {
        _workspace.update { it.copy(statusMessage = null) }
    }

    fun showMessage(message: String) {
        _workspace.update { it.copy(statusMessage = message) }
    }

    fun attachComponent(component: LibraryComponent) {
        _workspace.update { state ->
            if (state.attachedComponents.any { it.id == component.id && it.name == component.name }) {
                state.copy(statusMessage = "\"${component.name}\" ya está adjunto al Estudio.")
            } else {
                state.copy(
                    attachedComponents = state.attachedComponents + component,
                    statusMessage = "Componente \"${component.name}\" adjuntado para el equipo."
                )
            }
        }
    }

    fun detachComponent(component: LibraryComponent) {
        _workspace.update { state ->
            state.copy(
                attachedComponents = state.attachedComponents.filterNot {
                    it.id == component.id && it.name == component.name
                }
            )
        }
    }

    fun attachFile(file: AttachedFile) {
        _workspace.update { state ->
            val trimmed = (state.attachedFiles.filterNot { it.name == file.name } + file).takeLast(4)
            state.copy(
                attachedFiles = trimmed,
                statusMessage = "Archivo adjuntado: ${file.name}"
            )
        }
    }

    fun detachFile(fileId: String) {
        _workspace.update { state ->
            state.copy(attachedFiles = state.attachedFiles.filterNot { it.id == fileId })
        }
    }

    fun toggleSnapToGrid() {
        _workspace.update { state ->
            val next = !state.snapToGridEnabled
            state.copy(
                snapToGridEnabled = next,
                statusMessage = if (next) {
                    "Ajuste a cuadrícula (${state.gridStepPx}px) activado."
                } else {
                    "Ajuste a cuadrícula desactivado."
                }
            )
        }
    }

    fun cycleGridStep() {
        _workspace.update { state ->
            val nextStep = CanvasGridSnapper.nextStep(state.gridStepPx)
            state.copy(
                gridStepPx = nextStep,
                snapToGridEnabled = true,
                statusMessage = "Cuadrícula ajustada a ${nextStep}px."
            )
        }
    }

    fun addCanvasBlock(element: PredefinedLayoutElement) {
        addCanvasBlockAt(element = element, insertIndex = null, gridPlacement = null)
    }

    fun addCanvasBlockAt(
        element: PredefinedLayoutElement,
        insertIndex: Int?,
        gridPlacement: GridPlacement?
    ) {
        _workspace.update { state ->
            val resolvedPlacement = gridPlacement ?: GridPlacement(
                gridStepPx = state.gridStepPx,
                snappedX = 0,
                snappedY = state.canvasBlocks.size * state.gridStepPx,
                isSnapped = state.snapToGridEnabled
            )
            val newBlock = CanvasLayoutBlock(
                element = element,
                gridPlacement = resolvedPlacement
            )
            val mutable = state.canvasBlocks.toMutableList()
            val targetIdx = insertIndex?.coerceIn(0, mutable.size) ?: mutable.size
            mutable.add(targetIdx, newBlock)
            state.copy(
                canvasBlocks = mutable,
                selectedCanvasBlockId = newBlock.instanceId,
                statusMessage = if (resolvedPlacement.isSnapped) {
                    "\"${element.title}\" alineado a la cuadrícula (${resolvedPlacement.alignment.label})."
                } else {
                    "\"${element.title}\" añadido al lienzo."
                }
            )
        }
    }

    fun addComponentDefinitionFromDrawer(definition: ComponentDefinition) {
        _workspace.update { state ->
            val resolvedPlacement = GridPlacement(
                gridStepPx = state.gridStepPx,
                snappedX = 0,
                snappedY = state.canvasBlocks.size * state.gridStepPx,
                isSnapped = state.snapToGridEnabled
            )
            val newBlock = CanvasLayoutBlock(
                element = definition.toLayoutElement(),
                gridPlacement = resolvedPlacement
            )
            state.copy(
                canvasBlocks = state.canvasBlocks + newBlock,
                selectedCanvasBlockId = newBlock.instanceId,
                focusCanvasTrigger = state.focusCanvasTrigger + 1,
                statusMessage = "\"${definition.name}\" añadido al lienzo."
            )
        }
    }

    fun insertLibraryComponentToCanvas(component: LibraryComponent) {
        _workspace.update { state ->
            val resolvedPlacement = GridPlacement(
                gridStepPx = state.gridStepPx,
                snappedX = 0,
                snappedY = state.canvasBlocks.size * state.gridStepPx,
                isSnapped = state.snapToGridEnabled
            )
            val newBlock = CanvasLayoutBlock(
                element = component.toLayoutElement(),
                gridPlacement = resolvedPlacement
            )
            state.copy(
                canvasBlocks = state.canvasBlocks + newBlock,
                selectedCanvasBlockId = newBlock.instanceId,
                focusCanvasTrigger = state.focusCanvasTrigger + 1,
                statusMessage = "\"${component.name}\" insertado en el lienzo."
            )
        }
    }

    fun selectCanvasBlock(instanceId: String) {
        _workspace.update { state ->
            if (state.canvasBlocks.any { it.instanceId == instanceId }) {
                state.copy(selectedCanvasBlockId = instanceId)
            } else {
                state
            }
        }
    }

    fun updateCanvasBlockCss(instanceId: String, customCss: CustomCssProperties) {
        _workspace.update { state ->
            val updatedBlocks = state.canvasBlocks.map { block ->
                if (block.instanceId == instanceId) block.copy(customCss = customCss) else block
            }
            state.copy(
                canvasBlocks = updatedBlocks,
                selectedCanvasBlockId = instanceId
            )
        }
    }

    fun updateCanvasBlockPlacement(instanceId: String, gridPlacement: GridPlacement) {
        _workspace.update { state ->
            val updatedBlocks = state.canvasBlocks.map { block ->
                if (block.instanceId == instanceId) block.copy(gridPlacement = gridPlacement) else block
            }
            state.copy(
                canvasBlocks = updatedBlocks,
                selectedCanvasBlockId = instanceId
            )
        }
    }

    fun removeCanvasBlock(instanceId: String) {
        _workspace.update { state ->
            val remaining = state.canvasBlocks.filterNot { it.instanceId == instanceId }
            val nextSelected = if (state.selectedCanvasBlockId == instanceId) {
                remaining.firstOrNull()?.instanceId
            } else {
                state.selectedCanvasBlockId
            }
            state.copy(
                canvasBlocks = remaining,
                selectedCanvasBlockId = nextSelected
            )
        }
    }

    fun moveCanvasBlock(index: Int, delta: Int) {
        _workspace.update { state ->
            val targetIndex = index + delta
            if (index !in state.canvasBlocks.indices || targetIndex !in state.canvasBlocks.indices) {
                state
            } else {
                val mutable = state.canvasBlocks.toMutableList()
                val moved = mutable.removeAt(index)
                mutable.add(targetIndex, moved)
                state.copy(canvasBlocks = mutable)
            }
        }
    }

    fun moveAndAlignCanvasBlock(fromIndex: Int, toIndex: Int, gridPlacement: GridPlacement) {
        _workspace.update { state ->
            if (fromIndex !in state.canvasBlocks.indices) {
                state
            } else {
                val mutable = state.canvasBlocks.toMutableList()
                val moved = mutable.removeAt(fromIndex).copy(gridPlacement = gridPlacement)
                val clampedTarget = toIndex.coerceIn(0, mutable.size)
                mutable.add(clampedTarget, moved)
                state.copy(
                    canvasBlocks = mutable,
                    selectedCanvasBlockId = moved.instanceId,
                    statusMessage = "Bloque alineado a cuadrícula (${gridPlacement.alignment.label})."
                )
            }
        }
    }

    fun clearCanvasBlocks() {
        activeColorSchemeJob?.cancel()
        _workspace.update {
            it.copy(
                canvasBlocks = emptyList(),
                selectedCanvasBlockId = null,
                colorSchemeState = AiColorSchemeUiState.Idle
            )
        }
    }

    fun generateAiColorSchemesForSelectedBlock(moodPrompt: String) {
        val currentState = _workspace.value
        val targetBlock = currentState.canvasBlocks.firstOrNull {
            it.instanceId == currentState.selectedCanvasBlockId
        } ?: currentState.canvasBlocks.firstOrNull()

        if (targetBlock == null) {
            _workspace.update {
                it.copy(
                    colorSchemeState = AiColorSchemeUiState.Error(
                        "Añade y selecciona un componente en el lienzo primero."
                    )
                )
            }
            return
        }

        activeColorSchemeJob?.cancel()
        val cleanMood = moodPrompt.trim()
        activeColorSchemeJob = viewModelScope.launch {
            _workspace.update {
                it.copy(
                    selectedCanvasBlockId = targetBlock.instanceId,
                    colorSchemeState = AiColorSchemeUiState.Loading
                )
            }
            try {
                val schemes = orchestrator.generateComponentColorSchemes(
                    block = targetBlock,
                    category = currentState.selectedCategory,
                    moodPrompt = cleanMood
                )
                _workspace.update {
                    it.copy(
                        colorSchemeState = AiColorSchemeUiState.Success(
                            targetBlockId = targetBlock.instanceId,
                            moodPrompt = cleanMood,
                            schemes = schemes
                        ),
                        statusMessage = "${schemes.size} esquemas de color generados para ${targetBlock.element.title}."
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Failed to generate AI color schemes", e)
                _workspace.update {
                    it.copy(
                        colorSchemeState = AiColorSchemeUiState.Error(
                            e.localizedMessage ?: "No se pudieron generar los esquemas de color."
                        )
                    )
                }
            }
        }
    }

    fun applyAiColorSchemeToBlock(blockId: String, scheme: AiColorSchemeOption) {
        _workspace.update { state ->
            val idx = state.canvasBlocks.indexOfFirst { it.instanceId == blockId }
            if (idx < 0) return@update state
            val targetBlock = state.canvasBlocks[idx]
            val updatedBlock = targetBlock.copy(
                customCss = scheme.toCustomCssProperties(targetBlock.customCss)
            )
            val updatedList = state.canvasBlocks.toMutableList().apply {
                this[idx] = updatedBlock
            }
            state.copy(
                canvasBlocks = updatedList,
                selectedCanvasBlockId = blockId,
                statusMessage = "Paleta \"${scheme.name}\" aplicada a ${targetBlock.element.title}."
            )
        }
    }

    fun dismissAiColorSchemeState() {
        activeColorSchemeJob?.cancel()
        _workspace.update { it.copy(colorSchemeState = AiColorSchemeUiState.Idle) }
    }

    fun applyCanvasToPreview() {
        val blocks = _workspace.value.canvasBlocks
        if (blocks.isEmpty()) return
        val bundle = PredefinedLayoutCatalog.compileCanvasToBundle(
            blocks = blocks,
            category = _workspace.value.selectedCategory
        )
        val steps = listOf(
            AgentStepProgress(AgentRole.ARCHITECT, AgentStageStatus.COMPLETED, bundle.architectureSummary, workloadProgress = 1f),
            AgentStepProgress(AgentRole.DESIGNER, AgentStageStatus.COMPLETED, bundle.designTokensSummary, workloadProgress = 1f),
            AgentStepProgress(AgentRole.DEVELOPER, AgentStageStatus.COMPLETED, "Código ensamblado desde el Lienzo Visual.", workloadProgress = 1f),
            AgentStepProgress(AgentRole.QA_REVIEWER, AgentStageStatus.COMPLETED, bundle.qaReport, workloadProgress = 1f),
            AgentStepProgress(AgentRole.CRITIC_JUDGE, AgentStageStatus.COMPLETED, "Layout visual listo para previsualizar.", workloadProgress = 1f)
        )
        _workspace.update {
            it.copy(
                currentBundle = bundle,
                consoleLogs = emptyList(),
                statusMessage = "Layout aplicado a Vista Previa."
            )
        }
        agentManager.loadCompletedProject(steps, bundle)
    }

    fun insertPageTemplate(template: PageTemplate) {
        val newBlocks = template.toCanvasBlocks()
        val compiledBundle = template.toPreviewBundle()
        val steps = listOf(
            AgentStepProgress(AgentRole.ARCHITECT, AgentStageStatus.COMPLETED, compiledBundle.architectureSummary, workloadProgress = 1f),
            AgentStepProgress(AgentRole.DESIGNER, AgentStageStatus.COMPLETED, compiledBundle.designTokensSummary, workloadProgress = 1f),
            AgentStepProgress(AgentRole.DEVELOPER, AgentStageStatus.COMPLETED, "Plantilla \"${template.name}\" ensamblada en el Lienzo.", workloadProgress = 1f),
            AgentStepProgress(AgentRole.QA_REVIEWER, AgentStageStatus.COMPLETED, compiledBundle.qaReport, workloadProgress = 1f),
            AgentStepProgress(AgentRole.CRITIC_JUDGE, AgentStageStatus.COMPLETED, "Estructura de página completa lista.", workloadProgress = 1f)
        )
        _workspace.update { state ->
            state.copy(
                selectedCategory = template.category,
                canvasBlocks = newBlocks,
                selectedCanvasBlockId = newBlocks.firstOrNull()?.instanceId,
                currentBundle = compiledBundle,
                focusCanvasTrigger = state.focusCanvasTrigger + 1,
                consoleLogs = emptyList(),
                statusMessage = "Plantilla \"${template.name}\" insertada en el editor (${newBlocks.size} bloques)."
            )
        }
        agentManager.loadCompletedProject(steps, compiledBundle)
    }

    fun generateFromCanvasLayout() {
        val blocks = _workspace.value.canvasBlocks
        if (blocks.isEmpty()) {
            _workspace.update { it.copy(statusMessage = "Arrastra al menos un bloque al lienzo primero.") }
            return
        }
        val structureSummary = blocks.mapIndexed { idx, block ->
            val cssHint = block.customCss.toInlineCssString()
            if (cssHint.isNotBlank()) {
                "${idx + 1}. ${block.element.title} (${block.element.subtitle}, CSS: $cssHint)"
            } else {
                "${idx + 1}. ${block.element.title} (${block.element.subtitle})"
            }
        }.joinToString(", ")
        val generatedPrompt = "Crea una ${_workspace.value.selectedCategory.label.lowercase()} moderna respetando este layout visual en orden: $structureSummary."
        _workspace.update { it.copy(promptInput = generatedPrompt) }
        launchAgentTeam()
    }

    fun newBlankStudio(category: ProjectCategory = ProjectCategory.LANDING) {
        activePipelineJob?.cancel()
        agentManager.resetToIdle()
        _workspace.update {
            StudioWorkspaceState(
                selectedCategory = category,
                viewportMode = it.viewportMode
            )
        }
    }

    fun loadProject(project: WebProject) {
        activePipelineJob?.cancel()
        val bundle = GeneratedWebBundle(
            title = project.title,
            prompt = project.prompt,
            category = project.parsedCategory(),
            architectureSummary = project.architectureSummary,
            designTokensSummary = project.designTokensSummary,
            htmlCode = project.htmlCode,
            cssCode = project.cssCode,
            jsCode = project.jsCode,
            qaReport = project.qaReport,
            qaScore = if (project.qaPassed) 95 else 75,
            qaPassed = project.qaPassed,
            criticVerdict = project.criticVerdict,
            criticScore = project.criticScore,
            criticReport = project.criticReport
        )
        val completedSteps = listOf(
            AgentStepProgress(AgentRole.ARCHITECT, AgentStageStatus.COMPLETED, project.architectureSummary, workloadProgress = 1f),
            AgentStepProgress(AgentRole.DESIGNER, AgentStageStatus.COMPLETED, project.designTokensSummary, workloadProgress = 1f),
            AgentStepProgress(AgentRole.DEVELOPER, AgentStageStatus.COMPLETED, "Código cargado desde almacenamiento local.", workloadProgress = 1f),
            AgentStepProgress(AgentRole.QA_REVIEWER, AgentStageStatus.COMPLETED, project.qaReport, workloadProgress = 1f),
            AgentStepProgress(AgentRole.CRITIC_JUDGE, AgentStageStatus.COMPLETED, project.criticReport.ifBlank { "Veredicto guardado del proyecto." }, workloadProgress = 1f)
        )
        _workspace.update {
            it.copy(
                activeProjectId = project.id,
                activeProjectCreatedAtMillis = project.createdAtMillis,
                promptInput = project.prompt,
                selectedCategory = project.parsedCategory(),
                currentBundle = bundle,
                consoleLogs = emptyList()
            )
        }
        agentManager.loadCompletedProject(completedSteps, bundle)
    }

    fun launchAgentTeam() {
        val currentPrompt = _workspace.value.promptInput.trim()
        if (currentPrompt.isBlank()) {
            _workspace.update { it.copy(statusMessage = "Describe primero qué página o app web deseas crear.") }
            return
        }
        activePipelineJob?.cancel()
        val selectedCategory = _workspace.value.selectedCategory
        val detailMode = _workspace.value.detailMode
        val attached = _workspace.value.attachedComponents
        val uploadedFiles = _workspace.value.attachedFiles
        val settings = settingsState.value
        // Catálogo completo para que el Bibliotecario elija si no hay adjuntos manuales.
        val catalog = (libraryState.value as? StudioUiState.Success)?.data
            ?.takeIf { it.isNotEmpty() }
            ?: StarterLibraryCatalog.starterComponentsAll

        activePipelineJob = viewModelScope.launch {
            _workspace.update {
                it.copy(
                    activeProjectId = "",
                    activeProjectCreatedAtMillis = 0L,
                    consoleLogs = emptyList()
                )
            }
            // Arranca el log antes del pipeline. Si no hay grabador, es null y todo sigue igual.
            val runId = runRecorder?.start(
                title = currentPrompt.take(60),
                prompt = currentPrompt,
                category = selectedCategory.label,
                modelName = com.example.ai.MODEL_NAME,
                usedComponentIds = attached.map { it.id }
            )
            try {
                val bundle = orchestrator.runAutonomousTeamPipeline(
                    userPrompt = currentPrompt,
                    category = selectedCategory,
                    attachedComponents = attached,
                    attachedFiles = uploadedFiles,
                    settings = settings,
                    detailMode = detailMode,
                    libraryCatalog = catalog,
                    onLibrarianPicked = { picks ->
                        if (picks.isNotEmpty()) {
                            _workspace.update {
                                it.copy(
                                    attachedComponents = picks,
                                    statusMessage = "El Bibliotecario adjuntó ${picks.size} diseños al brief."
                                )
                            }
                        }
                    },
                    onBundleReady = { liveBundle ->
                        _workspace.update { it.copy(currentBundle = liveBundle) }
                        runId?.let {
                            runRecorder?.event(
                                runId = it,
                                kind = com.example.model.RunEventKind.BUNDLE_READY,
                                payload = "HTML ${liveBundle.htmlCode.length} · CSS ${liveBundle.cssCode.length} · JS ${liveBundle.jsCode.length} caracteres"
                            )
                        }
                    },
                    runId = runId,
                    // El Investigador se crea aquí, no en el orquestador: así la
                    // generación de un solo agente (sin equipo) nunca sale a la red.
                    researchAgent = researchAgent,
                    allowWebResearch = settings.webResearchEnabled
                )
                // Feedback loop: las piezas usadas suben en el ranking la próxima vez.
                runCatching {
                    repository.registerComponentUsage(
                        _workspace.value.attachedComponents.map { it.id }
                    )
                }
                _workspace.update {
                    it.copy(
                        currentBundle = bundle,
                        statusMessage = "¡Equipo completado! Vista previa lista."
                    )
                }
                autoSaveConversationProject(bundle)
                runId?.let {
                    runRecorder?.finish(
                        runId = it,
                        status = RunStatus.COMPLETED,
                        projectId = _workspace.value.activeProjectId
                    )
                    refreshRuns()
                }
            } catch (e: CancellationException) {
                // Cancelación del usuario: queda registrada como tal, no como error.
                runId?.let { runRecorder?.finish(it, RunStatus.CANCELLED) }
                throw e
            } catch (e: Exception) {
                val message = e.localizedMessage ?: "El equipo de agentes encontró un error."
                agentManager.failActiveAgent(message)
                runId?.let {
                    runRecorder?.finish(it, RunStatus.FAILED, errorMessage = message)
                    refreshRuns()
                }
            }
        }
    }

    fun iterateCurrentProject(instruction: String) {
        val cleanInstruction = instruction.trim()
        val bundle = _workspace.value.currentBundle ?: return
        if (cleanInstruction.isBlank()) return

        activePipelineJob?.cancel()
        val settings = settingsState.value
        val uploadedFiles = _workspace.value.attachedFiles

        activePipelineJob = viewModelScope.launch {
            _workspace.update { it.copy(consoleLogs = emptyList()) }
            // Cada iteración es su propia ejecución en el log: así se ve qué instrucción
            // cambió qué, y se puede comparar con la generación original.
            val runId = runRecorder?.start(
                title = "Ajuste: ${cleanInstruction.take(50)}",
                prompt = cleanInstruction,
                category = bundle.category.label,
                modelName = com.example.ai.MODEL_NAME,
                usedComponentIds = _workspace.value.attachedComponents.map { it.id }
            )
            try {
                val updatedBundle = orchestrator.iterateExistingBundle(
                    current = bundle,
                    refinementInstruction = cleanInstruction,
                    attachedFiles = uploadedFiles,
                    settings = settings,
                    onBundleReady = { liveBundle ->
                        _workspace.update { it.copy(currentBundle = liveBundle) }
                        runId?.let {
                            runRecorder?.event(
                                runId = it,
                                kind = com.example.model.RunEventKind.BUNDLE_READY,
                                payload = "HTML ${liveBundle.htmlCode.length} · CSS ${liveBundle.cssCode.length} · JS ${liveBundle.jsCode.length} caracteres"
                            )
                        }
                    },
                    runId = runId
                )
                _workspace.update {
                    it.copy(
                        currentBundle = updatedBundle,
                        statusMessage = "Cambio aplicado y validado por QA."
                    )
                }
                autoSaveConversationProject(updatedBundle)
                runId?.let {
                    runRecorder?.finish(it, RunStatus.COMPLETED, projectId = _workspace.value.activeProjectId)
                    refreshRuns()
                }
            } catch (e: CancellationException) {
                runId?.let { runRecorder?.finish(it, RunStatus.CANCELLED) }
                throw e
            } catch (e: Exception) {
                val message = e.localizedMessage ?: "No se pudo aplicar el cambio."
                agentManager.failActiveAgent(message)
                runId?.let {
                    runRecorder?.finish(it, RunStatus.FAILED, errorMessage = message)
                    refreshRuns()
                }
            }
        }
    }

    fun cancelActiveRun() {
        activePipelineJob?.cancel()
        agentManager.cancelPipeline(_workspace.value.currentBundle)
        _workspace.update { state ->
            state.copy(statusMessage = "Ejecución cancelada.")
        }
    }

    fun saveCurrentProject(customTitle: String? = null) {
        val bundle = _workspace.value.currentBundle ?: return
        val existingId = _workspace.value.activeProjectId
        val existingCreated = _workspace.value.activeProjectCreatedAtMillis
        viewModelScope.launch {
            _workspace.update { it.copy(isSaving = true) }
            val project = WebProject(
                id = existingId,
                title = (customTitle?.trim()?.takeIf { it.isNotBlank() } ?: bundle.title).take(120),
                prompt = bundle.prompt.ifBlank { _workspace.value.promptInput }.take(4000),
                category = bundle.category.name,
                architectureSummary = bundle.architectureSummary,
                designTokensSummary = bundle.designTokensSummary,
                htmlCode = bundle.htmlCode,
                cssCode = bundle.cssCode,
                jsCode = bundle.jsCode,
                qaReport = bundle.qaReport,
                qaPassed = bundle.qaPassed,
                criticVerdict = bundle.criticVerdict,
                criticScore = bundle.criticScore,
                criticReport = bundle.criticReport,
                createdAtMillis = existingCreated
            )
            repository.saveProject(project)
                .onSuccess { docId ->
                    _workspace.update {
                        it.copy(
                            activeProjectId = docId,
                            activeProjectCreatedAtMillis = if (existingCreated > 0L) existingCreated else System.currentTimeMillis(),
                            currentBundle = bundle.copy(title = project.title),
                            isSaving = false,
                            statusMessage = "Proyecto guardado en Mis Proyectos."
                        )
                    }
                }
                .onFailure { err ->
                    _workspace.update {
                        it.copy(
                            isSaving = false,
                            statusMessage = err.localizedMessage ?: "Error al guardar el proyecto."
                        )
                    }
                }
        }
    }

    private suspend fun autoSaveConversationProject(bundle: GeneratedWebBundle) {
        val existingId = _workspace.value.activeProjectId
        val existingCreated = _workspace.value.activeProjectCreatedAtMillis
        val project = WebProject(
            id = existingId,
            title = bundle.title.ifBlank { "Proyecto Web" }.take(120),
            prompt = bundle.prompt.ifBlank { _workspace.value.promptInput }.take(4000),
            category = bundle.category.name,
            architectureSummary = bundle.architectureSummary,
            designTokensSummary = bundle.designTokensSummary,
            htmlCode = bundle.htmlCode,
            cssCode = bundle.cssCode,
            jsCode = bundle.jsCode,
            qaReport = bundle.qaReport,
            qaPassed = bundle.qaPassed,
            criticVerdict = bundle.criticVerdict,
            criticScore = bundle.criticScore,
            criticReport = bundle.criticReport,
            createdAtMillis = existingCreated
        )
        repository.saveProject(project).onSuccess { docId ->
            _workspace.update {
                it.copy(
                    activeProjectId = docId,
                    activeProjectCreatedAtMillis = if (existingCreated > 0L) existingCreated else System.currentTimeMillis()
                )
            }
        }
    }

    fun duplicateProject(project: WebProject) {
        viewModelScope.launch {
            val copy = project.copy(
                id = "",
                title = "${project.title} (Copia)".take(120),
                createdAtMillis = 0L,
                updatedAtMillis = 0L
            )
            repository.saveProject(copy)
                .onSuccess {
                    _workspace.update { it.copy(statusMessage = "Proyecto duplicado.") }
                }
                .onFailure { err ->
                    _workspace.update { it.copy(statusMessage = err.localizedMessage ?: "Error al duplicar.") }
                }
        }
    }

    fun deleteProject(projectId: String) {
        viewModelScope.launch {
            repository.deleteProject(projectId)
                .onSuccess {
                    _workspace.update { state ->
                        val clearId = if (state.activeProjectId == projectId) "" else state.activeProjectId
                        state.copy(activeProjectId = clearId, statusMessage = "Proyecto eliminado.")
                    }
                }
                .onFailure { err ->
                    _workspace.update { it.copy(statusMessage = err.localizedMessage ?: "Error al eliminar.") }
                }
        }
    }

    fun saveLibraryComponent(
        name: String,
        category: LibraryCategory,
        description: String,
        htmlSnippet: String,
        cssSnippet: String,
        jsSnippet: String,
        existingId: String = ""
    ) {
        if (name.isBlank()) {
            _workspace.update { it.copy(statusMessage = "El componente necesita un nombre.") }
            return
        }
        viewModelScope.launch {
            val component = LibraryComponent(
                id = existingId,
                name = name.trim().take(100),
                category = category.name,
                description = description.trim().take(600),
                htmlSnippet = htmlSnippet.take(100000),
                cssSnippet = cssSnippet.take(60000),
                jsSnippet = jsSnippet.take(60000)
            )
            repository.saveLibraryItem(component)
                .onSuccess {
                    _workspace.update { it.copy(statusMessage = "Componente guardado en Mi Biblioteca.") }
                }
                .onFailure { err ->
                    _workspace.update { it.copy(statusMessage = err.localizedMessage ?: "Error al guardar componente.") }
                }
        }
    }

    /**
     * Borrado recuperable: la pieza desaparece de la lista y se guarda en
     * [StudioWorkspaceState.lastDeletedComponent] para poder deshacer desde el snackbar.
     */
    fun deleteLibraryComponent(itemId: String) {
        viewModelScope.launch {
            val snapshot = (libraryState.value as? StudioUiState.Success)?.data
                ?.firstOrNull { it.id == itemId }
            repository.deleteLibraryItem(itemId)
                .onSuccess {
                    _workspace.update {
                        it.copy(
                            lastDeletedComponent = snapshot,
                            statusMessage = snapshot?.let { c -> "«${c.name}» eliminado de la biblioteca." }
                                ?: "Componente eliminado de la biblioteca."
                        )
                    }
                }
                .onFailure { err ->
                    _workspace.update { it.copy(statusMessage = err.localizedMessage ?: "Error al eliminar componente.") }
                }
        }
    }

    /** Deshace el último borrado. Devuelve false si no había nada que restaurar. */
    fun undoLastLibraryDeletion(): Boolean {
        val snapshot = _workspace.value.lastDeletedComponent ?: return false
        viewModelScope.launch {
            repository.restoreLibraryItem(snapshot.id)
                .onSuccess {
                    _workspace.update {
                        it.copy(lastDeletedComponent = null, statusMessage = "«${snapshot.name}» restaurado.")
                    }
                }
                .onFailure { err ->
                    _workspace.update { it.copy(statusMessage = err.localizedMessage ?: "No se pudo restaurar.") }
                }
        }
        return true
    }

    /** Restaura una pieza concreta de la papelera. */
    fun restoreTrashedComponent(itemId: String, name: String = "") {
        viewModelScope.launch {
            repository.restoreLibraryItem(itemId)
                .onSuccess {
                    _workspace.update {
                        it.copy(statusMessage = "«${name.ifBlank { "Pieza" }}» recuperada de la papelera.")
                    }
                }
                .onFailure { err ->
                    _workspace.update { it.copy(statusMessage = err.localizedMessage ?: "No se pudo restaurar.") }
                }
        }
    }

    /** Vacía la papelera: borrado real, sin vuelta atrás. */
    fun emptyTrash() {
        viewModelScope.launch {
            repository.purgeDeletedLibraryItems(olderThanDays = 0)
                .onSuccess {
                    _workspace.update { it.copy(statusMessage = "Papelera vaciada.") }
                }
                .onFailure { err ->
                    _workspace.update { it.copy(statusMessage = err.localizedMessage ?: "No se pudo vaciar la papelera.") }
                }
        }
    }

    fun clearDeletedComponentMemory() {
        _workspace.update { it.copy(lastDeletedComponent = null) }
    }

    fun toggleLibraryFavorite(component: LibraryComponent) {
        viewModelScope.launch {
            repository.setLibraryItemFavorite(component.id, !component.isFavorite)
        }
    }

    // ───────────────────────── Agente Bibliotecario ─────────────────────────

    /** Busca en la biblioteca los diseños que mejor resuelven el brief. Sin coste de tokens. */
    fun searchLibraryForBrief(brief: String) {
        val query = brief.ifBlank { _workspace.value.promptInput }
        if (query.isBlank()) {
            _workspace.update { it.copy(statusMessage = "Escribe un brief para que el Bibliotecario busque.") }
            return
        }
        viewModelScope.launch {
            _workspace.update { it.copy(librarianLoading = true, librarianQuery = query) }
            val library = (libraryState.value as? StudioUiState.Success)?.data
                ?: StarterLibraryCatalog.starterComponentsAll
            LibraryLibrarian.rebuildIfNeeded(library)
            val matches = LibraryLibrarian.search(query, limit = 8)
            _workspace.update {
                it.copy(
                    librarianLoading = false,
                    librarianMatches = matches,
                    statusMessage = if (matches.isEmpty()) {
                        "El Bibliotecario no encontró diseños para ese brief."
                    } else {
                        "El Bibliotecario propone ${matches.size} diseños."
                    }
                )
            }
        }
    }

    /** Adjunta al estudio los N mejores aciertos del Bibliotecario. */
    fun attachLibrarianPicks(count: Int = 3) {
        val picks = _workspace.value.librarianMatches.take(count).map { it.component }
        if (picks.isEmpty()) return
        _workspace.update { state ->
            val merged = state.attachedComponents + picks.filterNot { pick ->
                state.attachedComponents.any { it.id == pick.id }
            }
            state.copy(
                attachedComponents = merged,
                statusMessage = "${picks.size} diseños adjuntados por el Bibliotecario."
            )
        }
    }

    /** Limpia el resultado del Bibliotecario al cambiar de brief. */
    fun clearLibrarianMatches() {
        _workspace.update { it.copy(librarianMatches = emptyList()) }
    }

    fun saveAgentSettings(updated: AgentTeamSettings) {
        viewModelScope.launch {
            repository.saveAgentSettings(updated)
                .onSuccess {
                    _workspace.update { it.copy(statusMessage = "Configuración del equipo guardada.") }
                }
                .onFailure { err ->
                    _workspace.update { it.copy(statusMessage = err.localizedMessage ?: "No se pudo guardar la configuración.") }
                }
        }
    }

    private companion object {
        const val TAG = "StudioViewModel"
    }
}
