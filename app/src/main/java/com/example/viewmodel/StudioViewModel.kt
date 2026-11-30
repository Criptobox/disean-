package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.AgentManager
import com.example.ai.AgentManagerState
import com.example.ai.MultiAgentOrchestrator
import com.example.data.StudioRepository
import com.example.model.AgentRole
import com.example.model.AgentStageStatus
import com.example.model.AgentStepProgress
import com.example.model.AgentTeamSettings
import com.example.model.AttachedFile
import com.example.model.CssStrategy
import com.example.model.GeneratedWebBundle
import com.example.model.GenerationDetailMode
import com.example.model.LibraryCategory
import com.example.model.LibraryComponent
import com.example.model.PipelineState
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
    val activeAgent: AgentRole? = null,
    val pipelineState: PipelineState = PipelineState.Idle,
    val currentBundle: GeneratedWebBundle? = null,
    val viewportMode: ViewportMode = ViewportMode.MOBILE,
    val consoleLogs: List<String> = emptyList(),
    val isSaving: Boolean = false,
    val statusMessage: String? = null
)

class StudioViewModel(
    private val repository: StudioRepository,
    private val agentManager: AgentManager,
    private val orchestrator: MultiAgentOrchestrator
) : ViewModel() {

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
        .map<List<LibraryComponent>, StudioUiState<List<LibraryComponent>>> { StudioUiState.Success(it) }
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

    private val _workspace = MutableStateFlow(StudioWorkspaceState())
    val workspace: StateFlow<StudioWorkspaceState> = _workspace.asStateFlow()

    private var activePipelineJob: Job? = null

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

        activePipelineJob = viewModelScope.launch {
            _workspace.update {
                it.copy(
                    activeProjectId = "",
                    activeProjectCreatedAtMillis = 0L,
                    consoleLogs = emptyList()
                )
            }
            try {
                val bundle = orchestrator.runAutonomousTeamPipeline(
                    userPrompt = currentPrompt,
                    category = selectedCategory,
                    attachedComponents = attached,
                    attachedFiles = uploadedFiles,
                    settings = settings,
                    detailMode = detailMode,
                    onBundleReady = { liveBundle ->
                        _workspace.update { it.copy(currentBundle = liveBundle) }
                    }
                )
                _workspace.update {
                    it.copy(
                        currentBundle = bundle,
                        statusMessage = "¡Equipo completado! Vista previa lista."
                    )
                }
                autoSaveConversationProject(bundle)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                agentManager.failActiveAgent(
                    e.localizedMessage ?: "El equipo de agentes encontró un error."
                )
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
            try {
                val updatedBundle = orchestrator.iterateExistingBundle(
                    current = bundle,
                    refinementInstruction = cleanInstruction,
                    attachedFiles = uploadedFiles,
                    settings = settings,
                    onBundleReady = { liveBundle ->
                        _workspace.update { it.copy(currentBundle = liveBundle) }
                    }
                )
                _workspace.update {
                    it.copy(
                        currentBundle = updatedBundle,
                        statusMessage = "Cambio aplicado y validado por QA."
                    )
                }
                autoSaveConversationProject(updatedBundle)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                agentManager.failActiveAgent(
                    e.localizedMessage ?: "No se pudo aplicar el cambio."
                )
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

    fun deleteLibraryComponent(itemId: String) {
        viewModelScope.launch {
            repository.deleteLibraryItem(itemId)
                .onSuccess {
                    _workspace.update { it.copy(statusMessage = "Componente eliminado de Mi Biblioteca.") }
                }
                .onFailure { err ->
                    _workspace.update { it.copy(statusMessage = err.localizedMessage ?: "Error al eliminar componente.") }
                }
        }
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
