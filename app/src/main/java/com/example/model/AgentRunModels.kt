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
    /** Un agente falló o se agotó su tiempo. */
    AGENT_FAILED("Agente fallido", "✕"),
    /** El router registró qué proveedor y modelo respondieron una llamada. */
    PROVIDER_USED("Proveedor usado", "⇄"),
    /** El router cambió de proveedor a mitad de una ejecución (fallback). */
    PROVIDER_FALLBACK("Cambio de proveedor", "↪"),
    /** Se produjo el bundle final (HTML/CSS/JS listo para previsualizar). */
    BUNDLE_READY("Bundle listo", "◼"),
    /** Se guardó el proyecto en la base. */
    SAVED("Proyecto guardado", "💾"),
    /** Cierre de la ejecución con su resultado global. */
    RUN_FINISHED("Ejecución terminada", "■"),
    /** Cancelada por el usuario. */
    RUN_CANCELLED("Ejecución cancelada", "⊘")
}

/** Resultado global de una ejecución, para no recalcularlo recorriendo eventos. */
enum class RunStatus(val label: String) {
    RUNNING("En curso"),
    COMPLETED("Completada"),
    FAILED("Fallida"),
    CANCELLED("Cancelada")
}

/**
 * Cabecera de una ejecución del pipeline. Es lo que se lista en «Ejecuciones».
 */
data class AgentRun(
    val id: String,
    val title: String,
    val prompt: String,
    val category: String,
    /** Modelo usado, para poder comparar dos ejecuciones con modelos distintos. */
    val modelName: String,
    val startedAtMillis: Long,
    val finishedAtMillis: Long = 0L,
    val status: RunStatus = RunStatus.RUNNING,
    /** Mensaje de error si falló; vacío si no. */
    val errorMessage: String = "",
    val projectId: String = "",
    /** Diseños de biblioteca que se usaron (ids), para el fork. */
    val usedComponentIds: List<String> = emptyList(),
    val eventCount: Int = 0
) {
    val durationMillis: Long get() = if (finishedAtMillis > startedAtMillis) finishedAtMillis - startedAtMillis else 0L

    fun durationLabel(): String {
        val ms = durationMillis
        if (ms <= 0L) return "—"
        val totalSeconds = ms / 1000
        return if (totalSeconds < 60) "${totalSeconds}s" else "${totalSeconds / 60}m ${totalSeconds % 60}s"
    }
}

/**
 * Un evento concreto de una ejecución. `payload` guarda el texto (prompt, respuesta,
 * error); para PROMPT_SENT y RESPONSE_RECEIVED se guarda recortado con la marca
 * `truncated = true`, porque un prompt con biblioteca adjunta puede pasar de 20 KB.
 */
data class AgentRunEvent(
    val id: Long = 0L,
    val runId: String,
    val sequence: Int,
    val kind: RunEventKind,
    val agentRole: AgentRole? = null,
    val timestampMillis: Long,
    val durationMillis: Long = 0L,
    /** Texto asociado (prompt, respuesta, mensaje de error). Puede ir vacío. */
    val payload: String = "",
    /** Tamaño real del texto antes de recortar, para no mentir sobre cuánto se envió. */
    val payloadSizeChars: Int = 0,
    val truncated: Boolean = false
) {
    fun preview(maxChars: Int = 160): String {
        val clean = payload.replace('\n', ' ').trim()
        return if (clean.length <= maxChars) clean else clean.take(maxChars).trimEnd() + "…"
    }
}
