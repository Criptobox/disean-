package com.example.model

/**
 * Un evento de una ejecución del equipo de agentes.
 *
 * Esto es el «log append-only» del que hablábamos: la app no guarda solo el resultado
 * final (el bundle), sino la **secuencia de hechos** que lo produjo. Cada fila es
 * inmutable una vez escrita; las actualizaciones de estado (terminado/fallido) solo
 * tocan las filas ya cerradas.
 * Para qué sirve, en la práctica:
 *  - **Reproducir una generación fallida** sin volver a gastar tokens: se ve el prompt
 *    exacto que recibió el agente, su respuesta cruda y el error de esquema.
 *  - **Comparar dos configuraciones** sobre el mismo brief (fork de trayectoria).
 *  - **Saber qué costó** cada paso (duración, tamaño de prompt y de respuesta).
 * Nada de esto sale del dispositivo: se guarda en Room y se puede borrar.
 */
enum class RunEventKind(val label: String, val symbol: String) {
    /** Arranque de la ejecución: brief, categoría, modelos y ajustes del equipo. */
    RUN_STARTED("Ejecución iniciada", "▶"),
    /** El Bibliotecario eligió diseños de la biblioteca (0 tokens, BM25 local). */
    LIBRARIAN_PICKED("Bibliotecario eligió diseños", "🔎"),
    /** El Investigador consultó la web (Google Search en servidor) para el Arquitecto. */
    RESEARCH_DONE("Investigación web", "🌐"),
    /** Prompt completo enviado a un agente. Se recorta si es enorme, marcándolo. */
    PROMPT_SENT("Prompt enviado", "↗"),
    /** Respuesta cruda del modelo, antes de validar el JSON contra el esquema. */
    RESPONSE_RECEIVED("Respuesta recibida", "↙"),
    /** La respuesta no casó con el esquema esperado (o llegó vacía). */
    SCHEMA_FAILED("Respuesta no válida", "⚠"),
    /** Un agente terminó su parte. */
    AGENT_COMPLETED("Agente completado", "✓"),
    /** Un agente falló y el usuario puede reintentarlo. */
    AGENT_FAILED("Agente fallido", "✕"),
    /** Llamada cancelada por límite de tiempo. */
    TIMEOUT("Tiempo de espera agotado", "◷"),
    /** El orquestador volvió a intentar una llamada. */
    RETRY("Reintento", "↻"),
    /** El router registro que proveedor y modelo respondieron una llamada. */
    PROVIDER_USED("Proveedor usado", "⇄"),
    /** El router cambio de proveedor a mitad de una ejecucion (fallback). */
    PROVIDER_FALLBACK("Cambio de proveedor", "↪"),
    CODE_WRITTEN("Código escrito", "💻"),
    FILE_WRITTEN("Archivo escrito", "🗎"),
    FILE_DELETED("Archivo eliminado", "🗑"),
    VALIDATION_FAILED("Validación fallida", "⚠"),
    VALIDATION_PASSED("Validación superada", "✓"),
    USER_FEEDBACK("Comentario del usuario", "✎"),
    REVISION_STARTED("Revisión iniciada", "↺"),
    REVISION_COMPLETED("Revisión completada", "✓"),
    CANCELLED("Ejecución cancelada", "■"),
    PROJECT_SAVED("Proyecto guardado", "💾"),
    EXPORTED("Proyecto exportado", "⤓"),
    UNKNOWN("Evento desconocido", "?"),
    PROJECT_CREATED("Proyecto creado", "＋"),
    PROJECT_DELETED("Proyecto eliminado", "🗑"),
    PROJECT_RENAMED("Proyecto renombrado", "✎"),
    PROJECT_DUPLICATED("Proyecto duplicado", "⧉"),
}

enum class AgentStatus {
    IDLE,
    RUNNING,
    DONE,
    FAILED,
}

data class AgentRun(
    val id: String,
    val title: String,
    val prompt: String,
    val modelName: String,
    val startedAt: Long,
    val finishedAt: Long,
    val status: String,
    val errorMessage: String,
    val projectId: String,
    val usedComponentIds: String,
    val events: List<AgentRunEvent> = emptyList(),
)

data class AgentRunEvent(
    val id: String,
    val runId: String,
    val timestamp: Long,
    val role: Role,
    val kind: RunEventKind,
    val payload: String,
    val durationMillis: Long = 0,
)

data class AgentRoleModel(
    val role: Role,
    val status: AgentStatus,
    val progress: Float,
    val detail: String = "",
    val durationMillis: Long = 0L,
)

fun statusLabel(status: String): String = when (status) {
    "DONE" -> "Completada"
    "FAILED" -> "Fallida"
    "CANCELLED" -> "Cancelada"
    "RUNNING" -> "En curso"
    else -> status
}

fun AgentRun.durationMillis(now: Long = System.currentTimeMillis()): Long {
    val end = if (finishedAt > 0) finishedAt else now
    return (end - startedAt).coerceAtLeast(0)
}

fun AgentRun.durationLabel(now: Long = System.currentTimeMillis()): String {
    val totalSeconds = durationMillis(now) / 1000
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return if (minutes > 0) "${minutes}m ${seconds}s" else "${seconds}s"
}
