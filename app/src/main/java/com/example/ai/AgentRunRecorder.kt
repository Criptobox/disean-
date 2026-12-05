package com.example.ai

import android.util.Log
import com.example.data.StudioDao
import com.example.data.AgentRunEntity
import com.example.data.AgentRunEventEntity
import com.example.model.AgentRole
import com.example.model.AgentRun
import com.example.model.AgentRunEvent
import com.example.model.RunEventKind
import com.example.model.RunStatus
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.util.UUID

/**
 * Graba el log de una ejecución del equipo de agentes.
 *
 * Diseño, en tres decisiones que importan:
 *
 * 1. **Nunca frena al pipeline.** Escribir en disco dentro del bucle de agentes
 *    añadiría latencia a algo que el usuario está mirando en vivo. La API es
 *    `suspend` solo por comodidad de llamada; internamente encola en un scope
 *    propio y devuelve. Si el disco falla, la generación sigue.
 *
 * 2. **Nunca rompe nada.** Todo va envuelto en `runCatching`: un log que tumba la
 *    app sería peor que no tener log.
 *
 * 3. **Recorta en vez de mentir.** Un prompt con la biblioteca adjunta puede pasar
 *    de 20 KB. Se guarda un prefijo y `payloadSizeChars` con el tamaño real, para
 *    que la UI pueda decir «20 431 caracteres (mostrando 6 000)» y nadie confunda
 *    lo mostrado con lo enviado.
 *
 * Uso típico (ver MultiAgentOrchestrator):
 * ```
 * val recorder = AgentRunRecorder(dao)
 * val runId = recorder.start(...)
 * recorder.event(runId, RunEventKind.PROMPT_SENT, role = AgentRole.ARCHITECT, payload = prompt)
 * ...
 * recorder.finish(runId, RunStatus.COMPLETED)
 * ```
 */
class AgentRunRecorder(
    private val dao: StudioDao,
    private val scope: CoroutineScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
) {

    private val mutex = Mutex()
    private val sequences = mutableMapOf<String, Int>()

    companion object {
        private const val TAG = "AgentRunRecorder"

        /** Tope de caracteres guardados por evento. El resto se marca como recortado. */
        const val MAX_PAYLOAD_CHARS = 6_000

        /** Tope de eventos por ejecución: más que esto no aporta y ocupa. */
        const val MAX_EVENTS_PER_RUN = 200
    }

    /** Crea la cabecera y devuelve el id con el que se referencian los eventos. */
    suspend fun start(
        title: String,
        prompt: String,
        category: String,
        modelName: String,
        usedComponentIds: List<String> = emptyList()
    ): String {
        val runId = "run_" + UUID.randomUUID().toString().take(13).replace("-", "")
        val now = System.currentTimeMillis()
        runCatching {
            dao.upsertAgentRun(
                AgentRunEntity(
                    id = runId,
                    title = title.take(120),
                    prompt = prompt.take(MAX_PAYLOAD_CHARS),
                    category = category,
                    modelName = modelName,
                    startedAtMillis = now,
                    finishedAtMillis = 0L,
                    status = RunStatus.RUNNING.name,
                    errorMessage = "",
                    projectId = "",
                    usedComponentIds = usedComponentIds.joinToString(","),
                    eventCount = 0
                )
            )
        }.onFailure { Log.w(TAG, "No se pudo crear la cabecera de la ejecución", it) }

        event(
            runId = runId,
            kind = RunEventKind.RUN_STARTED,
            payload = "Brief: ${prompt.take(400)}\nCategoría: $category\nModelo: $modelName",
            timestamp = now
        )
        return runId
    }

    /**
     * Anota un evento. Devuelve enseguida: el acceso a disco ocurre en segundo plano.
     * Si algo falla, se registra en logcat y se sigue.
     */
    fun event(
        runId: String,
        kind: RunEventKind,
        role: AgentRole? = null,
        payload: String = "",
        durationMillis: Long = 0L,
        timestamp: Long = System.currentTimeMillis()
    ) {
        scope.launch {
            runCatching {
                val sequence = mutex.withLock {
                    val next = (sequences[runId] ?: 0) + 1
                    sequences[runId] = next
                    next
                }
                if (sequence > MAX_EVENTS_PER_RUN) return@launch

                val size = payload.length
                val recortado = size > MAX_PAYLOAD_CHARS
                dao.insertAgentRunEvent(
                    AgentRunEventEntity(
                        runId = runId,
                        sequence = sequence,
                        kind = kind.name,
                        agentRole = role?.name.orEmpty(),
                        timestampMillis = timestamp,
                        durationMillis = durationMillis,
                        payload = if (recortado) payload.take(MAX_PAYLOAD_CHARS) else payload,
                        payloadSizeChars = size,
                        truncated = recortado
                    )
                )
            }.onFailure { Log.w(TAG, "No se pudo anotar el evento ${kind.name}", it) }
        }
    }

    /** Cierra la ejecución. `projectId` se rellena si se llegó a guardar el proyecto. */
    suspend fun finish(
        runId: String,
        status: RunStatus,
        errorMessage: String = "",
        projectId: String = ""
    ) {
        val now = System.currentTimeMillis()
        event(
            runId = runId,
            kind = when (status) {
                RunStatus.COMPLETED -> RunEventKind.RUN_FINISHED
                RunStatus.CANCELLED -> RunEventKind.RUN_CANCELLED
                RunStatus.FAILED -> RunEventKind.RUN_FINISHED
                RunStatus.RUNNING -> RunEventKind.RUN_FINISHED
            },
            payload = errorMessage,
            timestamp = now
        )
        // Pequeña espera: los eventos van en otro scope y queremos que el conteo
        // los incluya. No bloquea al usuario (esto corre al final del pipeline).
        kotlinx.coroutines.delay(60)
        runCatching {
            dao.finishAgentRun(
                runId = runId,
                status = status.name,
                finishedAt = now,
                errorMessage = errorMessage.take(1_000),
                projectId = projectId
            )
        }.onFailure { Log.w(TAG, "No se pudo cerrar la ejecución", it) }
    }

    // ─────────────────────────── lectura ───────────────────────────

    suspend fun loadRuns(limit: Int = 100): List<AgentRun> = runCatching {
        dao.observeAgentRunsOnce(limit).map { it.toModel() }
    }.getOrDefault(emptyList())

    suspend fun loadEvents(runId: String): List<AgentRunEvent> = runCatching {
        dao.getAgentRunEvents(runId).map { e ->
            AgentRunEvent(
                id = e.id,
                runId = e.runId,
                sequence = e.sequence,
                kind = runCatching { RunEventKind.valueOf(e.kind) }.getOrDefault(RunEventKind.RUN_STARTED),
                agentRole = runCatching { AgentRole.valueOf(e.agentRole) }.getOrNull(),
                timestampMillis = e.timestampMillis,
                durationMillis = e.durationMillis,
                payload = e.payload,
                payloadSizeChars = e.payloadSizeChars,
                truncated = e.truncated
            )
        }
    }.getOrDefault(emptyList())

    suspend fun deleteRun(runId: String) = runCatching {
        dao.deleteAgentRunEvents(runId)
        dao.deleteAgentRunById(runId)
    }

    /** Poda de mantenimiento: borra ejecuciones más viejas que `days`. */
    suspend fun prune(days: Int = 30) = runCatching {
        val cutoff = System.currentTimeMillis() - days * 24L * 60L * 60L * 1000L
        dao.purgeAgentRunsBefore(cutoff)
        dao.purgeOrphanRunEvents()
    }

    private fun AgentRunEntity.toModel(): AgentRun = AgentRun(
        id = id,
        title = title,
        prompt = prompt,
        category = category,
        modelName = modelName,
        startedAtMillis = startedAtMillis,
        finishedAtMillis = finishedAtMillis,
        status = runCatching { RunStatus.valueOf(status) }.getOrDefault(RunStatus.RUNNING),
        errorMessage = errorMessage,
        projectId = projectId,
        usedComponentIds = usedComponentIds.split(",").filter { it.isNotBlank() },
        eventCount = eventCount
    )
}
