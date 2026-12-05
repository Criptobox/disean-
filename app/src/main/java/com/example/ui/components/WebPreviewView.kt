package com.example.ui.components

import android.annotation.SuppressLint
import android.webkit.ConsoleMessage
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DesktopWindows
import androidx.compose.material.icons.filled.OpenInFull
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.TabletMac
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.model.AgentRole
import com.example.model.GeneratedWebBundle
import com.example.model.PipelineState
import com.example.model.ViewportMode
import com.example.ui.theme.ArchitectAmber
import com.example.ui.theme.ResearcherBlue
import com.example.ui.theme.CriticCrimson
import com.example.ui.theme.DesignerViolet
import com.example.ui.theme.DeveloperCyan
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.ForgeOrange
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.QaEmerald
import com.example.ui.theme.StudioTheme
import com.example.util.WebBundleHelper

/**
 * Integrated IDE Live Preview Container.
 * Serves as the live browser/device viewport inside the IDE layout and updates automatically
 * in real time as the Developer ('Código') agent streams and completes HTML/CSS/JS,
 * and again when QA finishes its audit.
 */
@Composable
fun LiveIdePreviewContainer(
    bundle: GeneratedWebBundle?,
    pipelineState: PipelineState,
    viewportMode: ViewportMode,
    consoleLogs: List<String>,
    onViewportChange: (ViewportMode) -> Unit,
    onConsoleLog: (String) -> Unit,
    onClearConsole: () -> Unit,
    onExpandClick: (() -> Unit)? = null,
    compactHeader: Boolean = false,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    var reloadNonce by remember { mutableIntStateOf(0) }
    var showConsole by remember { mutableStateOf(false) }

    val pulseTransition = rememberInfiniteTransition(label = "live_preview_pulse")
    val liveDotAlpha by pulseTransition.animateFloat(
        initialValue = 0.35f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 750),
            repeatMode = RepeatMode.Reverse
        ),
        label = "live_dot_alpha"
    )

    val (statusLabel, statusColor, isLivePulse) = when (pipelineState) {
        is PipelineState.Running -> when (pipelineState.activeRole) {
            AgentRole.RESEARCHER -> Triple("Investigando...", ResearcherBlue, true)
            AgentRole.ARCHITECT -> Triple("Arquitecto...", ArchitectAmber, true)
            AgentRole.DESIGNER -> Triple("UI/UX...", DesignerViolet, true)
            AgentRole.DEVELOPER -> Triple(
                if (bundle != null) "Código en vivo" else "Programando...",
                DeveloperCyan,
                true
            )
            AgentRole.QA_REVIEWER -> Triple("Auditando QA...", QaEmerald, true)
            AgentRole.CRITIC_JUDGE -> Triple("Juez Crítico...", CriticCrimson, true)
        }
        is PipelineState.Completed -> Triple(
            if (pipelineState.bundle.criticScore > 0) {
                "Juez ${pipelineState.bundle.criticScore}/100"
            } else {
                "QA ${pipelineState.bundle.qaScore}/100"
            },
            if (pipelineState.bundle.criticScore > 0) CriticCrimson else QaEmerald,
            false
        )
        is PipelineState.Error -> Triple(
            if (bundle != null) "Versión previa" else "Error",
            ErrorCoral,
            false
        )
        is PipelineState.Idle -> if (bundle != null) {
            Triple("En vivo", colors.accentLabel, false)
        } else {
            Triple("Vista Previa", colors.textSecondary, false)
        }
    }

    Surface(
        color = colors.surface,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(
            width = 1.dp,
            color = if (isLivePulse) statusColor.copy(alpha = 0.65f) else colors.border
        ),
        modifier = modifier
            .fillMaxWidth()
            .testTag("live_ide_preview_container")
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // IDE Browser Chrome & Live Sync Toolbar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colors.surfaceElevated)
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 6.dp)
                ) {
                    if (!compactHeader) {
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Box(Modifier.size(8.dp).clip(CircleShape).background(ErrorCoral.copy(alpha = 0.85f)))
                            Box(Modifier.size(8.dp).clip(CircleShape).background(ArchitectAmber.copy(alpha = 0.85f)))
                            Box(Modifier.size(8.dp).clip(CircleShape).background(QaEmerald.copy(alpha = 0.85f)))
                        }
                    }

                    Surface(
                        color = statusColor.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, statusColor.copy(alpha = 0.35f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(statusColor.copy(alpha = if (isLivePulse) liveDotAlpha else 1f))
                            )
                            Text(
                                text = statusLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = statusColor,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }

                // Viewport & Utility Controls
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        ViewportMode.entries.forEach { mode ->
                            val selected = viewportMode == mode
                            val icon = when (mode) {
                                ViewportMode.MOBILE -> Icons.Filled.PhoneAndroid
                                ViewportMode.TABLET -> Icons.Filled.TabletMac
                                ViewportMode.DESKTOP -> Icons.Filled.DesktopWindows
                            }
                            Surface(
                                color = if (selected) colors.accentContainer else Color.Transparent,
                                shape = CircleShape,
                                border = if (selected) BorderStroke(1.dp, ForgeOrange.copy(alpha = 0.6f)) else null,
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .clickable { onViewportChange(mode) }
                                    .testTag("viewport_${mode.name.lowercase()}")
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = icon,
                                        contentDescription = mode.label,
                                        tint = if (selected) colors.accentLabel else colors.textSecondary,
                                        modifier = Modifier.size(15.dp)
                                    )
                                }
                            }
                        }
                    }

                    Box(contentAlignment = Alignment.TopEnd) {
                        IconButton(
                            onClick = { showConsole = !showConsole },
                            modifier = Modifier.size(34.dp)
                        ) {
                            Icon(
                                Icons.Filled.Terminal,
                                contentDescription = "Consola JS",
                                tint = if (showConsole) ForgeOrange else colors.textSecondary,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        if (consoleLogs.isNotEmpty()) {
                            Box(
                                modifier = Modifier
                                    .padding(4.dp)
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(QaEmerald)
                            )
                        }
                    }

                    IconButton(
                        onClick = { reloadNonce++ },
                        modifier = Modifier
                            .size(34.dp)
                            .testTag("preview_reload_button")
                    ) {
                        Icon(
                            Icons.Filled.Refresh,
                            contentDescription = "Recargar vista previa",
                            tint = ForgeOrange,
                            modifier = Modifier.size(16.dp)
                        )
                    }

                    if (onExpandClick != null) {
                        IconButton(
                            onClick = onExpandClick,
                            modifier = Modifier
                                .size(34.dp)
                                .testTag("preview_expand_button")
                        ) {
                            Icon(
                                Icons.Filled.OpenInFull,
                                contentDescription = "Expandir vista previa",
                                tint = colors.textPrimary,
                                modifier = Modifier.size(15.dp)
                            )
                        }
                    }
                }
            }

            AnimatedVisibility(visible = showConsole) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(104.dp)
                        .background(colors.bg)
                        .border(1.dp, colors.border)
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "CONSOLA JS (${consoleLogs.size})",
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.accentLabel
                        )
                        Text(
                            text = "Limpiar",
                            style = MaterialTheme.typography.labelSmall,
                            color = ForgeOrange,
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .clickable(onClick = onClearConsole)
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .verticalScroll(rememberScrollState())
                    ) {
                        if (consoleLogs.isEmpty()) {
                            Text(
                                text = "Sin errores ni logs en consola.",
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.textMuted
                            )
                        } else {
                            consoleLogs.forEach { line ->
                                Text(
                                    text = line,
                                    fontFamily = JetBrainsMonoFontFamily,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = QaEmerald
                                )
                            }
                        }
                    }
                }
            }

            // Live WebView Viewport OR Standby IDE Stage
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(colors.bg)
                    .padding(6.dp),
                contentAlignment = Alignment.Center
            ) {
                if (bundle == null) {
                    val standbyTitle = when (pipelineState) {
                        is PipelineState.Running -> when (pipelineState.activeRole) {
                            AgentRole.RESEARCHER -> "Investigador buscando referencias reales..."
                            AgentRole.ARCHITECT -> "Arquitecto diseñando estructura..."
                            AgentRole.DESIGNER -> "UI/UX creando paleta y estilos..."
                            AgentRole.DEVELOPER -> "Código generando HTML, CSS y JS..."
                            AgentRole.QA_REVIEWER -> "QA verificando vista previa..."
                            AgentRole.CRITIC_JUDGE -> "Crítico Juez evaluando veredicto..."
                        }
                        is PipelineState.Error -> "No se pudo renderizar esta ejecución"
                        else -> "Contenedor de Vista Previa IDE"
                    }

                    // Clean IDE wireframe standby (avoids duplicating mascot avatars on screen)
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 12.dp)
                    ) {
                        // Subtle skeleton wireframe preview lines
                        Column(
                            modifier = Modifier
                                .widthIn(max = 260.dp)
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(colors.surface)
                                .border(1.dp, colors.border, RoundedCornerShape(14.dp))
                                .padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(0.55f)
                                    .height(10.dp)
                                    .clip(RoundedCornerShape(50))
                                    .background(statusColor.copy(alpha = if (isLivePulse) 0.45f * liveDotAlpha else 0.25f))
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(42.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(colors.surfaceElevated)
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(26.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(colors.surfaceElevated)
                                )
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(26.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(colors.surfaceElevated)
                                )
                            }
                        }

                        Text(
                            text = standbyTitle,
                            style = MaterialTheme.typography.titleSmall,
                            color = colors.textPrimary,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = if (pipelineState is PipelineState.Running) {
                                "Se actualizará en vivo en cuanto Código emita el resultado."
                            } else {
                                "Aquí se renderizarán en tiempo real tus webs y web apps."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 11.sp,
                            color = colors.textSecondary,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.widthIn(max = 280.dp)
                        )
                    }
                } else {
                    SandboxedWebPreview(
                        title = bundle.title,
                        htmlCode = bundle.htmlCode,
                        cssCode = bundle.cssCode,
                        jsCode = bundle.jsCode,
                        viewportMode = viewportMode,
                        reloadNonce = reloadNonce,
                        onConsoleLog = onConsoleLog,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun SandboxedWebPreview(
    title: String,
    htmlCode: String,
    cssCode: String,
    jsCode: String,
    viewportMode: ViewportMode,
    reloadNonce: Int,
    onConsoleLog: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val fullDocument = remember(title, htmlCode, cssCode, jsCode, viewportMode, reloadNonce) {
        WebBundleHelper.assembleFullHtmlDocument(
            title = title,
            htmlBody = htmlCode,
            cssCode = cssCode,
            jsCode = jsCode,
            viewportWidthPx = viewportMode.widthPx
        )
    }

    var lastLoadedHash by remember { mutableStateOf<Int?>(null) }

    val frameModifier = when (viewportMode) {
        ViewportMode.MOBILE -> Modifier.widthIn(max = 390.dp).fillMaxSize()
        ViewportMode.TABLET -> Modifier.widthIn(max = 768.dp).fillMaxSize()
        ViewportMode.DESKTOP -> Modifier.fillMaxSize()
    }

    val colors = StudioTheme.colors
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(colors.bg),
        contentAlignment = Alignment.TopCenter
    ) {
        Box(
            modifier = frameModifier
                .clip(RoundedCornerShape(14.dp))
                .border(1.dp, colors.borderStrong, RoundedCornerShape(14.dp))
                .background(Color.White)
        ) {
            AndroidView(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("sandboxed_webview_preview"),
                factory = { context ->
                    WebView(context).apply {
                        settings.javaScriptEnabled = true
                        settings.domStorageEnabled = true
                        settings.allowFileAccess = false
                        settings.allowContentAccess = false
                        settings.loadWithOverviewMode = true
                        settings.useWideViewPort = true
                        webViewClient = object : WebViewClient() {
                            override fun shouldOverrideUrlLoading(
                                view: WebView?,
                                request: WebResourceRequest?
                            ): Boolean {
                                val url = request?.url?.toString().orEmpty()
                                return !url.startsWith("https://tallerui.local")
                            }
                        }
                        webChromeClient = object : WebChromeClient() {
                            override fun onConsoleMessage(consoleMessage: ConsoleMessage?): Boolean {
                                consoleMessage?.let { msg ->
                                    onConsoleLog("[${msg.messageLevel().name}] ${msg.message()} (L${msg.lineNumber()})")
                                }
                                return true
                            }
                        }
                    }
                },
                update = { webView ->
                    val currentHash = fullDocument.hashCode() xor reloadNonce
                    if (lastLoadedHash != currentHash) {
                        lastLoadedHash = currentHash
                        webView.loadDataWithBaseURL(
                            "https://tallerui.local/",
                            fullDocument,
                            "text/html",
                            "UTF-8",
                            null
                        )
                    }
                }
            )
        }
    }
}
