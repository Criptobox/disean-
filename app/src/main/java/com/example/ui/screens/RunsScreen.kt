package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.model.AgentRun
import com.example.model.AgentRunEvent
import com.example.model.RunEventKind
import com.example.model.RunStatus
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.ForgeOrange
import com.example.ui.theme.QaEmerald
import com.example.ui.theme.StudioTheme
import com.example.viewmodel.StudioViewModel

/**
 * Pantalla «Ejecuciones»: el log de todo lo que ha hecho el equipo de agentes.
 *
 * Es la parte visible de la idea que copiamos de DeepSeek Harness: no se guarda solo
 * el resultado, sino la secuencia de hechos que lo produjo. Lo que resuelve, en
 * concreto:
 *
 *  - **«¿por qué falló?»** — se abre la ejecución fallida y se ve el prompt exacto,
 *    la respuesta cruda del modelo y el error de esquema, sin relanzar nada.
 *  - **«¿qué le mandé a este agente?»** — el prompt se guarda recortado a 6 000
 *    caracteres, pero indicando el tamaño real, así que no hay ambigüedad.
 *  - **Copiar una traza** para pegarla al pedir ayuda o al comparar dos intentos.
 */
@Composable
fun RunsScreen(
    viewModel: StudioViewModel,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    val runs by viewModel.runs.collectAsStateWithLifecycle()
    val detail by viewModel.runDetail.collectAsStateWithLifecycle()
    val events by viewModel.runEvents.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) { viewModel.refreshRuns() }

    Box(modifier.fillMaxSize().background(colors.bg)) {
        val current = detail
        if (current != null) {
            RunDetailView(
                run = current,
                events = events,
                onBack = viewModel::closeRunDetail,
                onDelete = { viewModel.deleteRun(current.id) }
            )
        } else {
            Column(Modifier.fillMaxSize()) {
                RunsHeader(total = runs.size)
                if (runs.isEmpty()) {
                    EmptyRunsState()
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize().testTag("runs_list"),
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(runs, key = { it.id }) { run ->
                            RunRow(run = run, onClick = { viewModel.openRun(run) })
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RunsHeader(total: Int) {
    val colors = StudioTheme.colors
    Column(Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 8.dp)) {
        Text(
            text = "Ejecuciones",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = colors.textPrimary
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = if (total == 0) {
                "Aquí queda el registro de cada vez que el equipo de agentes trabaja."
            } else {
                "$total ejecuciones guardadas en este dispositivo. Toca una para ver qué pasó paso a paso."
            },
            fontSize = 13.sp,
            color = colors.textMuted
        )
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun EmptyRunsState() {
    val colors = StudioTheme.colors
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("◼", fontSize = 34.sp, color = colors.textMuted)
        Spacer(Modifier.height(12.dp))
        Text(
            text = "Todavía no hay ejecuciones",
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = colors.textPrimary
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = "Lanza el equipo desde el Editor Visual y aparecerá aquí, con el prompt " +
                "enviado a cada agente y su respuesta.",
            fontSize = 13.sp,
            color = colors.textMuted
        )
    }
}

@Composable
private fun RunRow(run: AgentRun, onClick: () -> Unit) {
    val colors = StudioTheme.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(colors.surface)
            .clickable(onClick = onClick)
            .padding(14.dp)
            .testTag("run_row_${run.id}"),
        verticalAlignment = Alignment.Top
    ) {
        // Punto de estado: el color dice en un vistazo si salió bien.
        Box(
            Modifier
                .padding(top = 5.dp)
                .size(9.dp)
                .clip(RoundedCornerShape(99.dp))
                .background(statusColor(run.status))
        )
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(
                text = run.title.ifBlank { "Sin título" },
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = colors.textPrimary,
                maxLines = 2
            )
            Spacer(Modifier.height(3.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "${run.status.label} · ${run.durationLabel()}",
                    fontSize = 11.sp,
                    color = statusColor(run.status)
                )
                Text(" · ", fontSize = 11.sp, color = colors.textMuted)
                Text(
                    text = "${run.eventCount} eventos · ${run.category}",
                    fontSize = 11.sp,
                    color = colors.textMuted
                )
            }
            if (run.errorMessage.isNotBlank()) {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = run.errorMessage,
                    fontSize = 11.sp,
                    color = ErrorCoral,
                    maxLines = 2
                )
            }
        }
        Text(
            text = "›",
            fontSize = 20.sp,
            color = colors.textMuted,
            modifier = Modifier.padding(start = 8.dp)
        )
    }
}

@Composable
private fun RunDetailView(
    run: AgentRun,
    events: List<AgentRunEvent>,
    onBack: () -> Unit,
    onDelete: () -> Unit
) {
    val colors = StudioTheme.colors
    val clipboard = LocalClipboardManager.current

    Column(Modifier.fillMaxSize()) {
        Row(
            Modifier.fillMaxWidth().padding(start = 8.dp, end = 8.dp, top = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) { Text("‹ Volver", color = ForgeOrange) }
            Spacer(Modifier.weight(1f))
            IconButton(
                onClick = {
                    clipboard.setText(AnnotatedString(events.toPlainTrace(run)))
                }
            ) {
                Icon(Icons.Filled.Replay, contentDescription = "Copiar traza", tint = colors.textMuted)
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Filled.Delete, contentDescription = "Borrar ejecución", tint = colors.textMuted)
            }
        }

        Column(Modifier.padding(horizontal = 20.dp)) {
            Text(
                text = run.title.ifBlank { "Sin título" },
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "${run.status.label} · ${run.durationLabel()} · ${run.modelName}",
                fontSize = 12.sp,
                color = statusColor(run.status)
            )
            if (run.errorMessage.isNotBlank()) {
                Spacer(Modifier.height(8.dp))
                Box(
                    Modifier.fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(ErrorCoral.copy(alpha = 0.12f))
                        .padding(10.dp)
                ) {
                    Text(run.errorMessage, fontSize = 12.sp, color = ErrorCoral)
                }
            }
            Spacer(Modifier.height(12.dp))
        }

        if (events.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = ForgeOrange)
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().testTag("run_events_list"),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(
                    start = 16.dp, end = 16.dp, bottom = 28.dp
                ),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(events, key = { it.id }) { event -> EventCard(event) }
            }
        }
    }
}

@Composable
private fun EventCard(event: AgentRunEvent) {
    val colors = StudioTheme.colors
    val accent = when (event.kind) {
        RunEventKind.AGENT_FAILED, RunEventKind.SCHEMA_FAILED -> ErrorCoral
        RunEventKind.AGENT_COMPLETED, RunEventKind.BUNDLE_READY -> QaEmerald
        RunEventKind.RUN_FINISHED -> QaEmerald
        RunEventKind.RUN_CANCELLED -> colors.textMuted
        else -> ForgeOrange
    }
    Column(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(colors.surface)
            .padding(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(event.kind.symbol, fontSize = 13.sp, color = accent)
            Spacer(Modifier.width(8.dp))
            Text(
                text = event.kind.label,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = accent
            )
            if (event.agentRole != null) {
                Text(
                    text = " · ${event.agentRole.name.lowercase().replace('_', ' ')}",
                    fontSize = 11.sp,
                    color = colors.textMuted
                )
            }
            Spacer(Modifier.weight(1f))
            if (event.durationMillis > 0) {
                Text(
                    text = "${event.durationMillis / 1000}s",
                    fontSize = 10.sp,
                    color = colors.textMuted
                )
            }
        }
        if (event.payload.isNotBlank()) {
            Spacer(Modifier.height(6.dp))
            Box(
                Modifier.fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(colors.bg.copy(alpha = 0.6f))
                    .horizontalScroll(rememberScrollState())
                    .padding(8.dp)
            ) {
                Text(
                    text = event.payload.take(900),
                    fontSize = 10.5.sp,
                    fontFamily = FontFamily.Monospace,
                    color = colors.textMuted,
                    modifier = Modifier.width(progressWidth(event))
                )
            }
            if (event.truncated || event.payloadSizeChars > 900) {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Mostrando ${minOf(900, event.payload.length)} de " +
                        "${event.payloadSizeChars} caracteres" +
                        if (event.truncated) " · guardado recortado" else "",
                    fontSize = 10.sp,
                    color = colors.textMuted
                )
            }
        }
    }
}

/** Ancho fijo razonable para el bloque de texto monoespaciado con scroll. */
private fun progressWidth(event: AgentRunEvent) = 320.dp

private fun statusColor(status: RunStatus): Color = when (status) {
    RunStatus.COMPLETED -> QaEmerald
    RunStatus.FAILED -> ErrorCoral
    RunStatus.CANCELLED -> Color(0xFF9AA3B8)
    RunStatus.RUNNING -> ForgeOrange
}

/**
 * Convierte el log en texto plano, para copiarlo y pegarlo donde haga falta
 * (un issue, un chat de ayuda, una comparación entre dos intentos).
 */
private fun List<AgentRunEvent>.toPlainTrace(run: AgentRun): String = buildString {
    appendLine("TallerUI · ejecución ${run.id}")
    appendLine("${run.title} · ${run.status.label} · ${run.durationLabel()} · ${run.modelName}")
    if (run.errorMessage.isNotBlank()) appendLine("Error: ${run.errorMessage}")
    appendLine("─".repeat(48))
    // Ojo: dentro de buildString el receptor es el StringBuilder; hay que calificar.
    this@toPlainTrace.forEach { e ->
        append("#${e.sequence} ${e.kind.label}")
        e.agentRole?.let { append(" [${it.name}]") }
        if (e.durationMillis > 0) append(" (${e.durationMillis} ms)")
        appendLine()
        if (e.payload.isNotBlank()) {
            appendLine(e.payload)
            if (e.truncated) appendLine("… (recortado de ${e.payloadSizeChars} caracteres)")
        }
        appendLine()
    }
}
