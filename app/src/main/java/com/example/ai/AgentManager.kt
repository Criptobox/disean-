package com.example.ai

import com.example.model.AgentRole
import com.example.model.AgentStageStatus
import com.example.model.AgentStepProgress
import com.example.model.GeneratedWebBundle
import com.example.model.PipelineState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Immutable snapshot of the centralized AgentManager state machine.
 */
data class AgentManagerState(
    val activeAgent: AgentRole? = null,
    val previousAgent: AgentRole? = null,
    val steps: List<AgentStepProgress> = AgentRole.entries.map { AgentStepProgress(it) },
    val pipelineState: PipelineState = PipelineState.Idle,
    val globalProgress: Float = 0f,
    val activeTaskLabel: String = "Equipo listo",
    val streamingPreview: String = ""
)

/**
 * Centralized state manager coordinating transitions between the 5 IDE agents:
 * Architect -> UI/UX Designer -> Code Developer -> QA Reviewer -> Critic Judge.
 */
class AgentManager {

    private val _state = MutableStateFlow(AgentManagerState())
    val state: StateFlow<AgentManagerState> = _state.asStateFlow()

    val currentActiveAgent: AgentRole?
        get() = _state.value.activeAgent

    fun nextAgentFor(role: AgentRole): AgentRole? = when (role) {
        AgentRole.RESEARCHER -> AgentRole.ARCHITECT
        AgentRole.ARCHITECT -> AgentRole.DESIGNER
        AgentRole.DESIGNER -> AgentRole.DEVELOPER
        AgentRole.DEVELOPER -> AgentRole.QA_REVIEWER
        AgentRole.QA_REVIEWER -> AgentRole.CRITIC_JUDGE
        AgentRole.CRITIC_JUDGE -> null
    }

    fun resetToIdle() {
        val freshSteps = AgentRole.entries.map { AgentStepProgress(it) }
        _state.value = AgentManagerState(
            activeAgent = null,
            previousAgent = null,
            steps = freshSteps,
            pipelineState = PipelineState.Idle,
            globalProgress = 0f,
            activeTaskLabel = "Equipo listo",
            streamingPreview = ""
        )
    }

    fun startFullPipeline(
        initialAgent: AgentRole = AgentRole.ARCHITECT,
        taskTag: String = "Generando Estructura",
        summary: String = "Analizando requisitos y estructura..."
    ) {
        val initialSteps = AgentRole.entries.map { role ->
            if (role == initialAgent) {
                AgentStepProgress(
                    role = role,
                    status = AgentStageStatus.RUNNING,
                    summary = summary,
                    workloadProgress = 0.28f,
                    taskTag = taskTag
                )
            } else {
                AgentStepProgress(role = role)
            }
        }
        _state.value = AgentManagerState(
            activeAgent = initialAgent,
            previousAgent = null,
            steps = initialSteps,
            pipelineState = PipelineState.Running(
                activeRole = initialAgent,
                steps = initialSteps,
                streamingPreview = ""
            ),
            globalProgress = computeGlobalProgress(initialSteps),
            activeTaskLabel = taskTag,
            streamingPreview = ""
        )
    }

    fun startIterationPipeline(
        bundle: GeneratedWebBundle,
        taskTag: String = "Ajustando Código",
        summary: String = "Aplicando ajuste solicitado..."
    ) {
        val iterSteps = listOf(
            AgentStepProgress(
                role = AgentRole.ARCHITECT,
                status = AgentStageStatus.COMPLETED,
                summary = bundle.architectureSummary,
                workloadProgress = 1f,
                taskTag = "Estructura lista"
            ),
            AgentStepProgress(
                role = AgentRole.DESIGNER,
                status = AgentStageStatus.COMPLETED,
                summary = bundle.designTokensSummary,
                workloadProgress = 1f,
                taskTag = "Estilo UI listo"
            ),
            AgentStepProgress(
                role = AgentRole.DEVELOPER,
                status = AgentStageStatus.RUNNING,
                summary = summary,
                workloadProgress = 0.20f,
                taskTag = taskTag
            ),
            AgentStepProgress(role = AgentRole.QA_REVIEWER, status = AgentStageStatus.WAITING),
            AgentStepProgress(role = AgentRole.CRITIC_JUDGE, status = AgentStageStatus.WAITING)
        )
        _state.value = AgentManagerState(
            activeAgent = AgentRole.DEVELOPER,
            previousAgent = AgentRole.DESIGNER,
            steps = iterSteps,
            pipelineState = PipelineState.Running(
                activeRole = AgentRole.DEVELOPER,
                steps = iterSteps,
                streamingPreview = ""
            ),
            globalProgress = computeGlobalProgress(iterSteps),
            activeTaskLabel = taskTag,
            streamingPreview = ""
        )
    }

    /**
     * Atomically transitions from the currently active agent to [nextRole],
     * optionally finalizing the outgoing agent's summary, duration, and completion tag.
     */
    fun transitionTo(
        nextRole: AgentRole,
        taskTag: String,
        summary: String,
        workloadProgress: Float = 0.30f,
        completedSummary: String? = null,
        completedDurationMs: Long = 0L,
        completedTaskTag: String? = null
    ) {
        _state.update { current ->
            val outgoing = current.activeAgent
            val updatedSteps = current.steps.map { step ->
                when {
                    outgoing != null && step.role == outgoing && step.role != nextRole -> step.copy(
                        status = AgentStageStatus.COMPLETED,
                        summary = completedSummary ?: step.summary,
                        durationMs = if (completedDurationMs > 0L) completedDurationMs else step.durationMs,
                        workloadProgress = 1f,
                        taskTag = completedTaskTag ?: step.effectiveTaskLabel()
                    )
                    step.role == nextRole -> step.copy(
                        status = AgentStageStatus.RUNNING,
                        summary = summary,
                        workloadProgress = workloadProgress.coerceIn(0.05f, 0.99f),
                        taskTag = taskTag
                    )
                    else -> step
                }
            }
            val label = updatedSteps.firstOrNull { it.role == nextRole }?.effectiveTaskLabel() ?: taskTag
            current.copy(
                activeAgent = nextRole,
                previousAgent = outgoing,
                steps = updatedSteps,
                pipelineState = PipelineState.Running(
                    activeRole = nextRole,
                    steps = updatedSteps,
                    streamingPreview = if (nextRole == AgentRole.DEVELOPER) current.streamingPreview else ""
                ),
                globalProgress = computeGlobalProgress(updatedSteps),
                activeTaskLabel = label,
                streamingPreview = if (nextRole == AgentRole.DEVELOPER) current.streamingPreview else ""
            )
        }
    }

    fun updateActiveProgress(
        role: AgentRole,
        workloadProgress: Float,
        summary: String,
        taskTag: String = "",
        streamingPreview: String = ""
    ) {
        _state.update { current ->
            val updatedSteps = current.steps.map { step ->
                if (step.role == role) {
                    step.copy(
                        status = AgentStageStatus.RUNNING,
                        summary = summary,
                        workloadProgress = workloadProgress.coerceIn(0.05f, 0.99f),
                        taskTag = taskTag.ifBlank { step.taskTag }
                    )
                } else {
                    step
                }
            }
            val activeStep = updatedSteps.firstOrNull { it.role == role }
            val nextPreview = streamingPreview.ifBlank { current.streamingPreview }
            current.copy(
                activeAgent = role,
                steps = updatedSteps,
                pipelineState = PipelineState.Running(
                    activeRole = role,
                    steps = updatedSteps,
                    streamingPreview = nextPreview
                ),
                globalProgress = computeGlobalProgress(updatedSteps),
                activeTaskLabel = activeStep?.effectiveTaskLabel() ?: current.activeTaskLabel,
                streamingPreview = nextPreview
            )
        }
    }

    fun completeAgent(
        role: AgentRole,
        summary: String,
        durationMs: Long,
        taskTag: String
    ) {
        _state.update { current ->
            val updatedSteps = current.steps.map { step ->
                if (step.role == role) {
                    step.copy(
                        status = AgentStageStatus.COMPLETED,
                        summary = summary,
                        durationMs = durationMs,
                        workloadProgress = 1f,
                        taskTag = taskTag
                    )
                } else {
                    step
                }
            }
            val active = current.activeAgent ?: role
            current.copy(
                steps = updatedSteps,
                pipelineState = PipelineState.Running(
                    activeRole = active,
                    steps = updatedSteps,
                    streamingPreview = current.streamingPreview
                ),
                globalProgress = computeGlobalProgress(updatedSteps),
                activeTaskLabel = taskTag
            )
        }
    }

    fun completePipeline(bundle: GeneratedWebBundle) {
        _state.update { current ->
            val finalizedSteps = current.steps.map { step ->
                if (step.status != AgentStageStatus.COMPLETED) {
                    step.copy(
                        status = AgentStageStatus.COMPLETED,
                        workloadProgress = 1f,
                        taskTag = step.effectiveTaskLabel()
                    )
                } else {
                    step
                }
            }
            current.copy(
                activeAgent = null,
                previousAgent = current.activeAgent,
                steps = finalizedSteps,
                pipelineState = PipelineState.Completed(finalizedSteps, bundle),
                globalProgress = 1f,
                activeTaskLabel = "Pipeline completado",
                streamingPreview = ""
            )
        }
    }

    fun loadCompletedProject(steps: List<AgentStepProgress>, bundle: GeneratedWebBundle) {
        _state.value = AgentManagerState(
            activeAgent = null,
            previousAgent = null,
            steps = steps,
            pipelineState = PipelineState.Completed(steps, bundle),
            globalProgress = 1f,
            activeTaskLabel = "Pipeline completado",
            streamingPreview = ""
        )
    }

    fun failActiveAgent(errorMessage: String) {
        _state.update { current ->
            val failedSteps = current.steps.map { step ->
                if (step.status == AgentStageStatus.RUNNING || step.role == current.activeAgent) {
                    step.copy(status = AgentStageStatus.FAILED, taskTag = "Con error")
                } else {
                    step
                }
            }
            current.copy(
                activeAgent = null,
                previousAgent = current.activeAgent,
                steps = failedSteps,
                pipelineState = PipelineState.Error(errorMessage, failedSteps),
                globalProgress = computeGlobalProgress(failedSteps),
                activeTaskLabel = "Incidencia detectada",
                streamingPreview = ""
            )
        }
    }

    fun cancelPipeline(fallbackBundle: GeneratedWebBundle?) {
        if (fallbackBundle != null) {
            val completedSteps = AgentRole.entries.map {
                AgentStepProgress(it, AgentStageStatus.COMPLETED, workloadProgress = 1f)
            }
            loadCompletedProject(completedSteps, fallbackBundle)
        } else {
            resetToIdle()
        }
    }

    private fun computeGlobalProgress(steps: List<AgentStepProgress>): Float {
        if (steps.isEmpty()) return 0f
        val sum = steps.sumOf { s ->
            when (s.status) {
                AgentStageStatus.COMPLETED -> 1.0
                AgentStageStatus.RUNNING -> s.workloadProgress.coerceIn(0.08f, 0.96f).toDouble()
                AgentStageStatus.FAILED -> s.workloadProgress.coerceIn(0.05f, 0.9f).toDouble()
                AgentStageStatus.WAITING -> 0.0
            }
        }.toFloat()
        return (sum / steps.size.toFloat()).coerceIn(0f, 1f)
    }
}
