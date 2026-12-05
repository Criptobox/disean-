package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.model.AgentRole
import com.example.model.AgentStageStatus
import com.example.ui.theme.ArchitectAmber
import com.example.ui.theme.ResearcherBlue
import com.example.ui.theme.CriticCrimson
import com.example.ui.theme.CriticGold
import com.example.ui.theme.DesignerViolet
import com.example.ui.theme.DeveloperCyan
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.ForgeAmber
import com.example.ui.theme.ForgeOrange
import com.example.ui.theme.QaEmerald
import com.example.ui.theme.StudioTheme
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

enum class TallerBotMood {
    IDLE,
    RESEARCHER_ACTIVE,
    ARCHITECT_ACTIVE,
    DESIGNER_ACTIVE,
    DEVELOPER_ACTIVE,
    QA_ACTIVE,
    CRITIC_ACTIVE,
    COMPLETED,
    FAILED,
    WAITING
}

fun resolveBotMood(role: AgentRole, status: AgentStageStatus): TallerBotMood = when (status) {
    AgentStageStatus.WAITING -> TallerBotMood.WAITING
    AgentStageStatus.FAILED -> TallerBotMood.FAILED
    AgentStageStatus.COMPLETED -> TallerBotMood.COMPLETED
    AgentStageStatus.RUNNING -> roleMood(role)
}

fun roleMood(role: AgentRole): TallerBotMood = when (role) {
    AgentRole.RESEARCHER -> TallerBotMood.RESEARCHER_ACTIVE
    AgentRole.ARCHITECT -> TallerBotMood.ARCHITECT_ACTIVE
    AgentRole.DESIGNER -> TallerBotMood.DESIGNER_ACTIVE
    AgentRole.DEVELOPER -> TallerBotMood.DEVELOPER_ACTIVE
    AgentRole.QA_REVIEWER -> TallerBotMood.QA_ACTIVE
    AgentRole.CRITIC_JUDGE -> TallerBotMood.CRITIC_ACTIVE
}

fun roleAccentColor(role: AgentRole): Color = when (role) {
    AgentRole.RESEARCHER -> ResearcherBlue
    AgentRole.ARCHITECT -> ArchitectAmber
    AgentRole.DESIGNER -> DesignerViolet
    AgentRole.DEVELOPER -> DeveloperCyan
    AgentRole.QA_REVIEWER -> QaEmerald
    AgentRole.CRITIC_JUDGE -> CriticCrimson
}

fun moodAccentColor(mood: TallerBotMood, roleHint: AgentRole? = null): Color = when {
    mood == TallerBotMood.FAILED -> ErrorCoral
    roleHint != null -> roleAccentColor(roleHint)
    mood == TallerBotMood.ARCHITECT_ACTIVE -> ArchitectAmber
    mood == TallerBotMood.DESIGNER_ACTIVE -> DesignerViolet
    mood == TallerBotMood.DEVELOPER_ACTIVE -> DeveloperCyan
    mood == TallerBotMood.QA_ACTIVE -> QaEmerald
    mood == TallerBotMood.CRITIC_ACTIVE -> CriticCrimson
    mood == TallerBotMood.COMPLETED -> QaEmerald
    mood == TallerBotMood.IDLE -> ForgeOrange
    else -> Color(0xFF7B8199)
}

@Composable
fun TallerBotHeroStage(
    mood: TallerBotMood,
    speechText: String,
    roleHint: AgentRole? = null,
    avatarSize: Dp = 112.dp,
    workloadLevel: Float = 0f,
    showWorkloadRing: Boolean = true,
    showRoleProps: Boolean = true,
    modifier: Modifier = Modifier
) {
    val accent = moodAccentColor(mood, roleHint)
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        if (speechText.isNotBlank()) {
            TallerBotSpeechBubble(text = speechText, accent = accent)
        }
        TallerBotAvatar(
            mood = mood,
            roleHint = roleHint,
            size = avatarSize,
            showAura = true,
            workloadLevel = workloadLevel,
            showWorkloadRing = showWorkloadRing,
            showRoleProps = showRoleProps
        )
    }
}

@Composable
fun TallerBotSpeechBubble(
    text: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            color = colors.surfaceElevated,
            shape = RoundedCornerShape(50),
            border = BorderStroke(1.dp, accent.copy(alpha = 0.5f)),
            shadowElevation = 6.dp
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Medium,
                color = colors.textPrimary,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
            )
        }
        Canvas(modifier = Modifier.size(width = 14.dp, height = 7.dp)) {
            val pointer = Path().apply {
                moveTo(0f, 0f)
                lineTo(size.width, 0f)
                lineTo(size.width / 2f, size.height)
                close()
            }
            drawPath(pointer, color = colors.surfaceElevated)
            drawLine(
                color = accent.copy(alpha = 0.5f),
                start = Offset(0f, 0f),
                end = Offset(size.width / 2f, size.height),
                strokeWidth = 1.dp.toPx()
            )
            drawLine(
                color = accent.copy(alpha = 0.5f),
                start = Offset(size.width, 0f),
                end = Offset(size.width / 2f, size.height),
                strokeWidth = 1.dp.toPx()
            )
        }
    }
}

@Composable
fun TallerBotAvatar(
    mood: TallerBotMood,
    roleHint: AgentRole? = null,
    size: Dp = 56.dp,
    showAura: Boolean = false,
    workloadLevel: Float = 0f,
    showWorkloadRing: Boolean = true,
    showRoleProps: Boolean = true,
    modifier: Modifier = Modifier
) {
    val effectiveRole = roleHint ?: when (mood) {
        TallerBotMood.ARCHITECT_ACTIVE -> AgentRole.ARCHITECT
        TallerBotMood.DESIGNER_ACTIVE -> AgentRole.DESIGNER
        TallerBotMood.DEVELOPER_ACTIVE -> AgentRole.DEVELOPER
        TallerBotMood.QA_ACTIVE -> AgentRole.QA_REVIEWER
        TallerBotMood.CRITIC_ACTIVE -> AgentRole.CRITIC_JUDGE
        else -> null
    }
    val accent = moodAccentColor(mood, effectiveRole)
    val transition = rememberInfiniteTransition(label = "forge_bot_anim")

    val bobPhase by transition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = when (mood) {
                    TallerBotMood.DEVELOPER_ACTIVE -> 780
                    TallerBotMood.CRITIC_ACTIVE -> 1250
                    TallerBotMood.IDLE, TallerBotMood.COMPLETED -> 2400
                    TallerBotMood.WAITING -> 3200
                    else -> 1350
                },
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "bob_phase"
    )

    val workloadAngle by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = when (mood) {
                    TallerBotMood.DEVELOPER_ACTIVE -> 1100
                    TallerBotMood.QA_ACTIVE -> 1400
                    TallerBotMood.CRITIC_ACTIVE -> 1600
                    else -> 1800
                },
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "workload_ring_angle"
    )

    val pulseAlpha by transition.animateFloat(
        initialValue = 0.55f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_alpha"
    )

    val scanProgress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scan_progress"
    )

    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f

        val isWaiting = mood == TallerBotMood.WAITING
        val isRunning = mood == TallerBotMood.ARCHITECT_ACTIVE ||
            mood == TallerBotMood.DESIGNER_ACTIVE ||
            mood == TallerBotMood.DEVELOPER_ACTIVE ||
            mood == TallerBotMood.QA_ACTIVE ||
            mood == TallerBotMood.CRITIC_ACTIVE
        val isCompleted = mood == TallerBotMood.COMPLETED
        val isFailed = mood == TallerBotMood.FAILED

        val bobAmp = when {
            isWaiting || isFailed -> h * 0.010f
            effectiveRole == AgentRole.DEVELOPER && isRunning -> h * 0.036f
            isRunning -> h * 0.028f
            else -> h * 0.024f
        }
        val normPhase = (bobPhase / (2f * PI.toFloat())).coerceIn(0f, 1f)
        // Role-specific body physics: each agent moves in a completely distinct pattern!
        val motionX = when {
            !isRunning -> 0f
            effectiveRole == AgentRole.ARCHITECT -> {
                // Plotter-like lateral alignment glide
                val s = sin(bobPhase)
                (s * s * s) * w * 0.048f
            }
            effectiveRole == AgentRole.DESIGNER -> {
                // Artistic figure-8 painterly sway
                sin(bobPhase) * w * 0.052f
            }
            effectiveRole == AgentRole.DEVELOPER -> {
                // Energetic subtle keystroke jitter
                sin(bobPhase * 6f) * w * 0.010f
            }
            effectiveRole == AgentRole.QA_REVIEWER -> {
                // Wide side-to-side diagnostic inspection scan
                sin(bobPhase) * w * 0.062f
            }
            effectiveRole == AgentRole.CRITIC_JUDGE -> 0f
            else -> 0f
        }
        val bobY = when {
            !isRunning -> sin(bobPhase) * bobAmp
            effectiveRole == AgentRole.ARCHITECT -> {
                val c = cos(bobPhase * 2f)
                (c * c * c) * bobAmp * 0.85f
            }
            effectiveRole == AgentRole.DESIGNER -> sin(bobPhase * 2f) * bobAmp * 0.9f
            effectiveRole == AgentRole.DEVELOPER -> -abs(sin(bobPhase * 3f)) * bobAmp * 1.15f
            effectiveRole == AgentRole.QA_REVIEWER -> sin(bobPhase * 2f) * bobAmp * 0.55f
            effectiveRole == AgentRole.CRITIC_JUDGE -> {
                // Crisp judicial nod on gavel downbeat (last 28% of cycle)
                if (normPhase > 0.72f) h * 0.026f else -sin(normPhase * PI.toFloat()) * bobAmp * 0.7f
            }
            else -> sin(bobPhase) * bobAmp
        }
        val bodyCx = cx + motionX

        // Ambient Aura Glow tinted per unique agent/state
        if (showAura || isRunning) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        accent.copy(alpha = (if (isRunning) 0.42f else if (isWaiting) 0.14f else 0.32f) * pulseAlpha),
                        accent.copy(alpha = 0.10f),
                        Color.Transparent
                    ),
                    center = Offset(bodyCx, h * 0.54f),
                    radius = w * 0.54f
                ),
                radius = w * 0.54f,
                center = Offset(bodyCx, h * 0.54f)
            )
        } else {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        accent.copy(alpha = if (isWaiting) 0.12f else 0.25f),
                        Color.Transparent
                    ),
                    center = Offset(bodyCx, h * 0.54f),
                    radius = w * 0.46f
                ),
                radius = w * 0.46f,
                center = Offset(bodyCx, h * 0.54f)
            )
        }

        // Active Workload Orbital Ring around the bot while processing a task (optional so diorama scenes have no generic circle)
        if (isRunning && showWorkloadRing) {
            val ringPad = w * 0.05f
            val ringStroke = (w * 0.036f).coerceAtLeast(2f)
            val ringTopLeft = Offset(ringPad, ringPad)
            val ringSize = Size(w - ringPad * 2f, h - ringPad * 2f)

            drawArc(
                color = accent.copy(alpha = 0.18f),
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = ringTopLeft,
                size = ringSize,
                style = Stroke(width = ringStroke * 0.7f)
            )

            val activeSweep = if (workloadLevel > 0.05f) {
                (60f + 260f * workloadLevel.coerceIn(0f, 1f))
            } else {
                125f
            }
            drawArc(
                brush = Brush.sweepGradient(
                    colors = listOf(
                        accent.copy(alpha = 0.05f),
                        accent.copy(alpha = 0.65f),
                        accent
                    )
                ),
                startAngle = workloadAngle - 90f,
                sweepAngle = activeSweep,
                useCenter = false,
                topLeft = ringTopLeft,
                size = ringSize,
                style = Stroke(width = ringStroke, cap = StrokeCap.Round)
            )
        }

        // Ground shadow follows bot horizontal scan/sway
        drawOval(
            color = Color.Black.copy(alpha = 0.42f),
            topLeft = Offset(bodyCx - w * 0.22f, h * 0.88f),
            size = Size(w * 0.44f, h * 0.075f)
        )

        val headTilt = when {
            isFailed -> -8f
            effectiveRole == AgentRole.DESIGNER && isRunning -> sin(bobPhase) * 8.5f
            effectiveRole == AgentRole.DESIGNER -> sin(bobPhase) * 3.5f
            effectiveRole == AgentRole.ARCHITECT && isRunning -> cos(bobPhase) * 4.5f
            effectiveRole == AgentRole.DEVELOPER && isRunning -> sin(bobPhase * 3f) * 3.5f
            effectiveRole == AgentRole.QA_REVIEWER && isRunning -> cos(bobPhase) * 7f
            effectiveRole == AgentRole.CRITIC_JUDGE && isRunning -> if (normPhase > 0.72f) 6f else -3f
            mood == TallerBotMood.IDLE -> sin(bobPhase) * 2.5f
            else -> 0f
        }

        // Distinct subtle shell tint per agent so each bot looks custom-built
        val (shellHighlight, shellMid, shellShadow) = when {
            isWaiting -> Triple(Color(0xFFC5CAD8), Color(0xFF9399AD), Color(0xFF63687B))
            effectiveRole == AgentRole.ARCHITECT -> Triple(Color(0xFFFFFBF0), Color(0xFFF3E6C4), Color(0xFFB39C6A))
            effectiveRole == AgentRole.DESIGNER -> Triple(Color(0xFFFDF7FF), Color(0xFFE7D9F7), Color(0xFF9D82C4))
            effectiveRole == AgentRole.DEVELOPER -> Triple(Color(0xFFF2FAFF), Color(0xFFD2E9F7), Color(0xFF729BB8))
            effectiveRole == AgentRole.QA_REVIEWER -> Triple(Color(0xFFF2FFF9), Color(0xFFD2F2E4), Color(0xFF6FA890))
            effectiveRole == AgentRole.CRITIC_JUDGE -> Triple(Color(0xFFFFF4F6), Color(0xFFF6D5DF), Color(0xFFB77B8E))
            else -> Triple(Color(0xFFFFFFFF), Color(0xFFE5E8F2), Color(0xFF9AA2BA))
        }

        // Feet
        val footW = w * 0.11f
        val footH = h * 0.075f
        val footY = h * 0.81f + bobY * 0.4f
        drawRoundRect(
            brush = Brush.verticalGradient(listOf(shellMid, shellShadow)),
            topLeft = Offset(bodyCx - w * 0.15f, footY),
            size = Size(footW, footH),
            cornerRadius = CornerRadius(footW * 0.5f, footW * 0.5f)
        )
        drawRoundRect(
            brush = Brush.verticalGradient(listOf(shellMid, shellShadow)),
            topLeft = Offset(bodyCx + w * 0.04f, footY),
            size = Size(footW, footH),
            cornerRadius = CornerRadius(footW * 0.5f, footW * 0.5f)
        )

        // Arms (tailored choreography per role & workload state)
        val armW = w * 0.095f
        val armH = h * 0.19f
        val armY = h * 0.62f + bobY

        val leftArmAngle = when {
            isCompleted -> 132f + sin(bobPhase) * 10f
            mood == TallerBotMood.IDLE -> 18f + sin(bobPhase) * 8f
            effectiveRole == AgentRole.DEVELOPER && isRunning -> 38f + sin(bobPhase * 4f) * 32f
            effectiveRole == AgentRole.ARCHITECT && isRunning -> 65f + sin(bobPhase * 2f) * 18f
            effectiveRole == AgentRole.DESIGNER && isRunning -> 48f + cos(bobPhase * 2f) * 24f
            effectiveRole == AgentRole.QA_REVIEWER && isRunning -> 72f + sin(bobPhase) * 16f
            effectiveRole == AgentRole.CRITIC_JUDGE && isRunning -> 24f + sin(bobPhase) * 8f
            effectiveRole == AgentRole.ARCHITECT -> 38f + sin(bobPhase) * 5f
            effectiveRole == AgentRole.DESIGNER -> 34f + cos(bobPhase) * 10f
            effectiveRole == AgentRole.QA_REVIEWER -> 48f
            effectiveRole == AgentRole.CRITIC_JUDGE -> 32f
            else -> 16f
        }
        val rightArmAngle = when {
            isCompleted -> -132f - sin(bobPhase) * 10f
            mood == TallerBotMood.IDLE -> -48f - sin(bobPhase) * 18f
            effectiveRole == AgentRole.DEVELOPER && isRunning -> -38f + sin(bobPhase * 4f) * 32f
            effectiveRole == AgentRole.ARCHITECT && isRunning -> -44f - cos(bobPhase * 2f) * 22f
            effectiveRole == AgentRole.DESIGNER && isRunning -> -78f - sin(bobPhase * 2f) * 34f
            effectiveRole == AgentRole.QA_REVIEWER && isRunning -> -52f - cos(bobPhase) * 20f
            effectiveRole == AgentRole.CRITIC_JUDGE && isRunning -> {
                // Authoritative gavel raise then snap strike
                if (normPhase < 0.72f) -115f + (normPhase / 0.72f) * 25f else -28f
            }
            effectiveRole == AgentRole.ARCHITECT -> -28f
            effectiveRole == AgentRole.DESIGNER -> -44f - sin(bobPhase) * 10f
            effectiveRole == AgentRole.QA_REVIEWER -> -24f
            effectiveRole == AgentRole.CRITIC_JUDGE -> -38f
            else -> -16f
        }

        rotate(degrees = leftArmAngle, pivot = Offset(bodyCx - w * 0.16f, armY + armH * 0.2f)) {
            drawRoundRect(
                brush = Brush.linearGradient(listOf(shellHighlight, shellShadow)),
                topLeft = Offset(bodyCx - w * 0.24f, armY),
                size = Size(armW, armH),
                cornerRadius = CornerRadius(armW * 0.5f, armW * 0.5f)
            )
        }
        rotate(degrees = rightArmAngle, pivot = Offset(bodyCx + w * 0.16f, armY + armH * 0.2f)) {
            drawRoundRect(
                brush = Brush.linearGradient(listOf(shellHighlight, shellShadow)),
                topLeft = Offset(bodyCx + w * 0.145f, armY),
                size = Size(armW, armH),
                cornerRadius = CornerRadius(armW * 0.5f, armW * 0.5f)
            )
        }

        // Torso
        val torsoW = w * 0.34f
        val torsoH = h * 0.23f
        val torsoLeft = bodyCx - torsoW / 2f
        val torsoTop = h * 0.60f + bobY
        drawRoundRect(
            brush = Brush.radialGradient(
                colors = listOf(shellHighlight, shellMid, shellShadow),
                center = Offset(bodyCx - torsoW * 0.18f, torsoTop + torsoH * 0.25f),
                radius = torsoW * 0.9f
            ),
            topLeft = Offset(torsoLeft, torsoTop),
            size = Size(torsoW, torsoH),
            cornerRadius = CornerRadius(torsoW * 0.36f, torsoW * 0.36f)
        )

        // Chest Core Emblem — unique per role!
        val coreCenter = Offset(bodyCx, torsoTop + torsoH * 0.52f)
        val coreR = w * 0.048f
        when (effectiveRole) {
            AgentRole.RESEARCHER -> {
                // Lente de aumento: cristal + mango
                drawCircle(
                    color = accent.copy(alpha = 0.9f),
                    radius = coreR * 0.85f,
                    center = coreCenter.copy(y = coreCenter.y - coreR * 0.15f),
                    style = Stroke(width = coreR * 0.34f)
                )
                drawLine(
                    color = accent.copy(alpha = 0.9f),
                    start = Offset(coreCenter.x + coreR * 0.6f, coreCenter.y + coreR * 0.55f),
                    end = Offset(coreCenter.x + coreR * 1.25f, coreCenter.y + coreR * 1.2f),
                    strokeWidth = coreR * 0.34f,
                    cap = StrokeCap.Round
                )
            }
            AgentRole.QA_REVIEWER -> {
                val shield = Path().apply {
                    moveTo(coreCenter.x, coreCenter.y - coreR * 1.25f)
                    lineTo(coreCenter.x + coreR * 1.15f, coreCenter.y - coreR * 0.65f)
                    lineTo(coreCenter.x + coreR * 0.95f, coreCenter.y + coreR * 0.55f)
                    lineTo(coreCenter.x, coreCenter.y + coreR * 1.25f)
                    lineTo(coreCenter.x - coreR * 0.95f, coreCenter.y + coreR * 0.55f)
                    lineTo(coreCenter.x - coreR * 1.15f, coreCenter.y - coreR * 0.65f)
                    close()
                }
                drawPath(shield, color = accent.copy(alpha = if (isWaiting) 0.55f else 0.95f))
            }
            AgentRole.ARCHITECT -> {
                // Golden blueprint diamond core
                val diamond = Path().apply {
                    moveTo(coreCenter.x, coreCenter.y - coreR * 1.2f)
                    lineTo(coreCenter.x + coreR * 1.2f, coreCenter.y)
                    lineTo(coreCenter.x, coreCenter.y + coreR * 1.2f)
                    lineTo(coreCenter.x - coreR * 1.2f, coreCenter.y)
                    close()
                }
                drawPath(diamond, color = accent.copy(alpha = if (isWaiting) 0.55f else 0.95f))
            }
            AgentRole.DESIGNER -> {
                // Trio palette dot crest
                drawCircle(color = ForgeOrange, radius = coreR * 0.45f, center = Offset(coreCenter.x - coreR * 0.7f, coreCenter.y + coreR * 0.2f))
                drawCircle(color = DesignerViolet, radius = coreR * 0.52f, center = Offset(coreCenter.x, coreCenter.y - coreR * 0.35f))
                drawCircle(color = DeveloperCyan, radius = coreR * 0.45f, center = Offset(coreCenter.x + coreR * 0.7f, coreCenter.y + coreR * 0.2f))
            }
            AgentRole.DEVELOPER -> {
                // Glowing code pill core
                drawRoundRect(
                    color = accent.copy(alpha = if (isWaiting) 0.5f else 0.95f),
                    topLeft = Offset(coreCenter.x - coreR * 1.3f, coreCenter.y - coreR * 0.65f),
                    size = Size(coreR * 2.6f, coreR * 1.3f),
                    cornerRadius = CornerRadius(coreR * 0.6f, coreR * 0.6f)
                )
            }
            AgentRole.CRITIC_JUDGE -> {
                // Judicial scales triangle crest in gold & crimson
                drawLine(
                    color = CriticGold,
                    start = Offset(coreCenter.x - coreR * 1.2f, coreCenter.y - coreR * 0.45f),
                    end = Offset(coreCenter.x + coreR * 1.2f, coreCenter.y - coreR * 0.45f),
                    strokeWidth = (w * 0.02f).coerceAtLeast(1.4f),
                    cap = StrokeCap.Round
                )
                drawCircle(
                    color = accent.copy(alpha = if (isWaiting) 0.5f else 0.95f),
                    radius = coreR * 0.68f,
                    center = Offset(coreCenter.x, coreCenter.y + coreR * 0.35f)
                )
            }
            null -> {
                drawCircle(
                    color = accent.copy(alpha = if (isWaiting) 0.3f else 0.45f * pulseAlpha),
                    radius = coreR * 1.55f,
                    center = coreCenter
                )
                drawCircle(color = accent, radius = coreR, center = coreCenter)
            }
        }

        // Head + Visor + Unique Role Headgear
        val headW = w * 0.48f
        val headH = h * 0.36f
        val headLeft = bodyCx - headW / 2f
        val headTop = h * 0.25f + bobY

        rotate(degrees = headTilt, pivot = Offset(bodyCx, headTop + headH * 0.7f)) {
            // Antenna stem (for roles without full helmet or holding beacon)
            val antTopY = headTop - h * 0.11f
            drawLine(
                color = shellShadow,
                start = Offset(bodyCx, headTop + h * 0.02f),
                end = Offset(bodyCx, antTopY + h * 0.02f),
                strokeWidth = (w * 0.026f).coerceAtLeast(1.5f),
                cap = StrokeCap.Round
            )

            // Signature Flame or Role Beacon on Antenna
            when {
                effectiveRole == null -> {
                    drawCircle(
                        color = ForgeAmber.copy(alpha = 0.35f * pulseAlpha),
                        radius = w * 0.075f,
                        center = Offset(bodyCx, antTopY)
                    )
                    val flamePath = Path().apply {
                        moveTo(bodyCx, antTopY - h * 0.068f)
                        cubicTo(
                            bodyCx + w * 0.055f, antTopY - h * 0.015f,
                            bodyCx + w * 0.042f, antTopY + h * 0.032f,
                            bodyCx, antTopY + h * 0.032f
                        )
                        cubicTo(
                            bodyCx - w * 0.042f, antTopY + h * 0.032f,
                            bodyCx - w * 0.055f, antTopY - h * 0.015f,
                            bodyCx, antTopY - h * 0.068f
                        )
                        close()
                    }
                    drawPath(
                        flamePath,
                        brush = Brush.verticalGradient(listOf(Color(0xFFFFE082), ForgeOrange))
                    )
                }
                effectiveRole == AgentRole.ARCHITECT -> {
                    // Drafting golden diamond beacon
                    val dR = w * 0.048f
                    val diamond = Path().apply {
                        moveTo(bodyCx, antTopY - dR)
                        lineTo(bodyCx + dR, antTopY)
                        lineTo(bodyCx, antTopY + dR)
                        lineTo(bodyCx - dR, antTopY)
                        close()
                    }
                    drawPath(diamond, color = accent)
                }
                else -> {
                    drawCircle(
                        color = accent.copy(alpha = if (isWaiting) 0.25f else 0.45f * pulseAlpha),
                        radius = w * 0.065f,
                        center = Offset(bodyCx, antTopY)
                    )
                    drawCircle(
                        color = if (isWaiting) accent.copy(alpha = 0.6f) else accent,
                        radius = w * 0.036f,
                        center = Offset(bodyCx, antTopY)
                    )
                }
            }

            // DEVELOPER: Sleek Coding Headphones (persistent identity!)
            if (effectiveRole == AgentRole.DEVELOPER) {
                val bandStroke = (w * 0.03f).coerceAtLeast(2f)
                drawArc(
                    color = accent.copy(alpha = if (isWaiting) 0.55f else 0.95f),
                    startAngle = 195f,
                    sweepAngle = 150f,
                    useCenter = false,
                    topLeft = Offset(headLeft - w * 0.025f, headTop - headH * 0.14f),
                    size = Size(headW + w * 0.05f, headH * 0.72f),
                    style = Stroke(width = bandStroke, cap = StrokeCap.Round)
                )
                val earW = w * 0.06f
                val earH = headH * 0.44f
                val earY = headTop + headH * 0.28f
                drawRoundRect(
                    color = accent,
                    topLeft = Offset(headLeft - earW * 0.75f, earY),
                    size = Size(earW, earH),
                    cornerRadius = CornerRadius(earW * 0.5f, earW * 0.5f)
                )
                drawRoundRect(
                    color = accent,
                    topLeft = Offset(headLeft + headW - earW * 0.25f, earY),
                    size = Size(earW, earH),
                    cornerRadius = CornerRadius(earW * 0.5f, earW * 0.5f)
                )
            }

            // QA REVIEWER: Protective scanner ear-nodes
            if (effectiveRole == AgentRole.QA_REVIEWER) {
                val nodeR = w * 0.036f
                drawCircle(color = accent, radius = nodeR, center = Offset(headLeft, headTop + headH * 0.48f))
                drawCircle(color = accent, radius = nodeR, center = Offset(headLeft + headW, headTop + headH * 0.48f))
            }

            // Head 3D Pearl Shell
            drawRoundRect(
                brush = Brush.radialGradient(
                    colors = listOf(shellHighlight, shellMid, shellShadow),
                    center = Offset(bodyCx - headW * 0.2f, headTop + headH * 0.22f),
                    radius = headW * 0.95f
                ),
                topLeft = Offset(headLeft, headTop),
                size = Size(headW, headH),
                cornerRadius = CornerRadius(headH * 0.36f, headH * 0.36f)
            )

            // ARCHITECT: Golden Hardhat Cap Rim (persistent identity!)
            if (effectiveRole == AgentRole.ARCHITECT) {
                drawArc(
                    brush = Brush.verticalGradient(listOf(Color(0xFFFDE68A), ArchitectAmber)),
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = true,
                    topLeft = Offset(headLeft + headW * 0.04f, headTop - headH * 0.16f),
                    size = Size(headW * 0.92f, headH * 0.36f)
                )
                drawRoundRect(
                    color = ArchitectAmber,
                    topLeft = Offset(headLeft - headW * 0.04f, headTop + headH * 0.005f),
                    size = Size(headW * 1.08f, headH * 0.09f),
                    cornerRadius = CornerRadius(headH * 0.05f, headH * 0.05f)
                )
            }

            // DESIGNER: Tilted Violet Artist Beret (persistent identity!)
            if (effectiveRole == AgentRole.DESIGNER) {
                rotate(degrees = -14f, pivot = Offset(bodyCx - headW * 0.1f, headTop)) {
                    drawOval(
                        brush = Brush.linearGradient(listOf(DesignerViolet, Color(0xFF7E22CE))),
                        topLeft = Offset(headLeft + headW * 0.06f, headTop - headH * 0.15f),
                        size = Size(headW * 0.72f, headH * 0.28f)
                    )
                }
            }

            // CRITIC_JUDGE: Judicial Gold Magistrate Crown Bar (persistent identity!)
            if (effectiveRole == AgentRole.CRITIC_JUDGE) {
                val crownPath = Path().apply {
                    moveTo(headLeft + headW * 0.18f, headTop + headH * 0.01f)
                    lineTo(headLeft + headW * 0.28f, headTop - headH * 0.14f)
                    lineTo(bodyCx, headTop - headH * 0.05f)
                    lineTo(headLeft + headW * 0.72f, headTop - headH * 0.14f)
                    lineTo(headLeft + headW * 0.82f, headTop + headH * 0.01f)
                    close()
                }
                drawPath(
                    crownPath,
                    brush = Brush.verticalGradient(listOf(Color(0xFFFDE68A), CriticGold))
                )
            }

            // Dark Glossy Visor Screen
            val visorPadX = headW * 0.12f
            val visorPadY = headH * 0.18f
            val visorLeft = headLeft + visorPadX
            val visorTop = headTop + visorPadY
            val visorW = headW - visorPadX * 2f
            val visorH = headH - visorPadY * 2f
            drawRoundRect(
                brush = Brush.verticalGradient(listOf(Color(0xFF171A26), Color(0xFF0A0C12))),
                topLeft = Offset(visorLeft, visorTop),
                size = Size(visorW, visorH),
                cornerRadius = CornerRadius(visorH * 0.34f, visorH * 0.34f)
            )
            drawRoundRect(
                color = accent.copy(alpha = if (isWaiting) 0.28f else 0.45f),
                topLeft = Offset(visorLeft, visorTop),
                size = Size(visorW, visorH),
                cornerRadius = CornerRadius(visorH * 0.34f, visorH * 0.34f),
                style = Stroke(width = (w * 0.013f).coerceAtLeast(1f))
            )

            // Personalized Visor Expressions
            drawVisorExpression(
                mood = mood,
                role = effectiveRole,
                accent = accent,
                visorLeft = visorLeft,
                visorTop = visorTop,
                visorW = visorW,
                visorH = visorH,
                pulseAlpha = pulseAlpha,
                scanProgress = scanProgress
            )
        }

        // Orbiting Role Props (distinct active tools per agent unless rendered externally by workshop diorama)
        if (showRoleProps) {
            drawRoleOrbitProps(
                mood = mood,
                role = effectiveRole,
                accent = accent,
                cx = bodyCx,
                cy = h * 0.45f + bobY,
                w = w,
                h = h,
                bobPhase = bobPhase,
                pulseAlpha = pulseAlpha,
                scanProgress = scanProgress
            )
        }
    }
}

private fun DrawScope.drawVisorExpression(
    mood: TallerBotMood,
    role: AgentRole?,
    accent: Color,
    visorLeft: Float,
    visorTop: Float,
    visorW: Float,
    visorH: Float,
    pulseAlpha: Float,
    scanProgress: Float
) {
    val eyeCy = visorTop + visorH * 0.46f
    val leftEyeCx = visorLeft + visorW * 0.31f
    val rightEyeCx = visorLeft + visorW * 0.69f
    val strokeW = (visorW * 0.095f).coerceAtLeast(1.8f)

    if (mood == TallerBotMood.FAILED) {
        val xr = visorH * 0.14f
        listOf(leftEyeCx, rightEyeCx).forEach { ex ->
            drawLine(accent, Offset(ex - xr, eyeCy - xr), Offset(ex + xr, eyeCy + xr), strokeW, StrokeCap.Round)
            drawLine(accent, Offset(ex + xr, eyeCy - xr), Offset(ex - xr, eyeCy + xr), strokeW, StrokeCap.Round)
        }
        return
    }

    if (mood == TallerBotMood.WAITING && role != null) {
        // Role-styled calm ready eyes (subtle so each waiting avatar still looks distinct!)
        val eyeAlpha = 0.68f
        when (role) {
            AgentRole.RESEARCHER,
            AgentRole.ARCHITECT -> {
                val eW = visorW * 0.14f
                val eH = visorH * 0.16f
                drawRoundRect(accent.copy(alpha = eyeAlpha), Offset(leftEyeCx - eW / 2f, eyeCy - eH / 2f), Size(eW, eH), CornerRadius(3f, 3f))
                drawRoundRect(accent.copy(alpha = eyeAlpha), Offset(rightEyeCx - eW / 2f, eyeCy - eH / 2f), Size(eW, eH), CornerRadius(3f, 3f))
            }
            AgentRole.DESIGNER -> {
                val starR = visorH * 0.14f
                listOf(leftEyeCx, rightEyeCx).forEach { ex ->
                    drawCircle(accent.copy(alpha = eyeAlpha), radius = starR, center = Offset(ex, eyeCy))
                }
            }
            AgentRole.DEVELOPER -> {
                val cW = visorW * 0.09f
                val cH = visorH * 0.14f
                drawPath(Path().apply {
                    moveTo(leftEyeCx + cW * 0.5f, eyeCy - cH); lineTo(leftEyeCx - cW * 0.5f, eyeCy); lineTo(leftEyeCx + cW * 0.5f, eyeCy + cH)
                }, color = accent.copy(alpha = eyeAlpha), style = Stroke(width = strokeW * 0.85f, cap = StrokeCap.Round))
                drawPath(Path().apply {
                    moveTo(rightEyeCx - cW * 0.5f, eyeCy - cH); lineTo(rightEyeCx + cW * 0.5f, eyeCy); lineTo(rightEyeCx - cW * 0.5f, eyeCy + cH)
                }, color = accent.copy(alpha = eyeAlpha), style = Stroke(width = strokeW * 0.85f, cap = StrokeCap.Round))
            }
            AgentRole.QA_REVIEWER -> {
                val r = visorH * 0.13f
                drawCircle(accent.copy(alpha = eyeAlpha), radius = r, center = Offset(leftEyeCx, eyeCy), style = Stroke(width = strokeW * 0.75f))
                drawCircle(accent.copy(alpha = eyeAlpha), radius = r, center = Offset(rightEyeCx, eyeCy), style = Stroke(width = strokeW * 0.75f))
            }
            AgentRole.CRITIC_JUDGE -> {
                val eyeW = visorW * 0.16f
                drawLine(accent.copy(alpha = eyeAlpha), Offset(leftEyeCx - eyeW * 0.5f, eyeCy), Offset(leftEyeCx + eyeW * 0.5f, eyeCy), strokeW * 0.85f, StrokeCap.Round)
                drawCircle(CriticGold.copy(alpha = eyeAlpha), radius = visorH * 0.15f, center = Offset(rightEyeCx, eyeCy), style = Stroke(width = strokeW * 0.75f))
            }
        }
        return
    }

    when (role) {
        AgentRole.RESEARCHER -> {
            // Retícula de búsqueda: cruz fina y órbita
            drawLine(
                color = accent.copy(alpha = 0.3f),
                start = Offset(visorLeft + visorW * 0.5f, visorTop + visorH * 0.1f),
                end = Offset(visorLeft + visorW * 0.5f, visorTop + visorH * 0.9f),
                strokeWidth = 1f
            )
            drawLine(
                color = accent.copy(alpha = 0.3f),
                start = Offset(visorLeft + visorW * 0.1f, visorTop + visorH * 0.5f),
                end = Offset(visorLeft + visorW * 0.9f, visorTop + visorH * 0.5f),
                strokeWidth = 1f
            )
            drawCircle(
                color = accent.copy(alpha = 0.22f),
                radius = visorH * 0.34f,
                center = Offset(visorLeft + visorW * 0.5f, visorTop + visorH * 0.5f),
                style = Stroke(width = 1f)
            )
        }
        AgentRole.ARCHITECT -> {
            drawLine(
                color = accent.copy(alpha = 0.25f),
                start = Offset(visorLeft + visorW * 0.5f, visorTop + visorH * 0.14f),
                end = Offset(visorLeft + visorW * 0.5f, visorTop + visorH * 0.86f),
                strokeWidth = 1f
            )
            drawLine(
                color = accent.copy(alpha = 0.25f),
                start = Offset(visorLeft + visorW * 0.12f, visorTop + visorH * 0.5f),
                end = Offset(visorLeft + visorW * 0.88f, visorTop + visorH * 0.5f),
                strokeWidth = 1f
            )
            val eW = visorW * 0.18f
            val eH = visorH * 0.23f
            drawRoundRect(accent, Offset(leftEyeCx - eW / 2f, eyeCy - eH / 2f), Size(eW, eH), CornerRadius(eH * 0.3f, eH * 0.3f))
            drawRoundRect(accent, Offset(rightEyeCx - eW / 2f, eyeCy - eH / 2f), Size(eW, eH), CornerRadius(eH * 0.3f, eH * 0.3f))
        }
        AgentRole.DESIGNER -> {
            val starR = visorH * 0.20f
            listOf(leftEyeCx, rightEyeCx).forEach { ex ->
                val star = Path().apply {
                    moveTo(ex, eyeCy - starR)
                    quadraticTo(ex, eyeCy, ex + starR, eyeCy)
                    quadraticTo(ex, eyeCy, ex, eyeCy + starR)
                    quadraticTo(ex, eyeCy, ex - starR, eyeCy)
                    quadraticTo(ex, eyeCy, ex, eyeCy - starR)
                    close()
                }
                drawPath(star, color = accent.copy(alpha = pulseAlpha))
            }
            val smile = Path().apply {
                moveTo(visorLeft + visorW * 0.41f, visorTop + visorH * 0.70f)
                quadraticTo(visorLeft + visorW * 0.50f, visorTop + visorH * 0.79f, visorLeft + visorW * 0.59f, visorTop + visorH * 0.70f)
            }
            drawPath(smile, color = ForgeAmber, style = Stroke(width = strokeW * 0.75f, cap = StrokeCap.Round))
        }
        AgentRole.DEVELOPER -> {
            val cW = visorW * 0.11f
            val cH = visorH * 0.20f
            val leftChevron = Path().apply {
                moveTo(leftEyeCx + cW * 0.5f, eyeCy - cH)
                lineTo(leftEyeCx - cW * 0.6f, eyeCy)
                lineTo(leftEyeCx + cW * 0.5f, eyeCy + cH)
            }
            val rightChevron = Path().apply {
                moveTo(rightEyeCx - cW * 0.5f, eyeCy - cH)
                lineTo(rightEyeCx + cW * 0.6f, eyeCy)
                lineTo(rightEyeCx - cW * 0.5f, eyeCy + cH)
            }
            drawPath(leftChevron, color = accent, style = Stroke(width = strokeW, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawPath(rightChevron, color = accent, style = Stroke(width = strokeW, cap = StrokeCap.Round, join = StrokeJoin.Round))
            drawLine(
                color = accent.copy(alpha = pulseAlpha),
                start = Offset(visorLeft + visorW * 0.44f, visorTop + visorH * 0.74f),
                end = Offset(visorLeft + visorW * 0.56f, visorTop + visorH * 0.74f),
                strokeWidth = strokeW * 0.85f,
                cap = StrokeCap.Round
            )
        }
        AgentRole.QA_REVIEWER -> {
            if (mood == TallerBotMood.QA_ACTIVE) {
                val scanX = visorLeft + visorW * (0.14f + 0.72f * scanProgress)
                drawLine(
                    color = accent.copy(alpha = 0.75f),
                    start = Offset(scanX, visorTop + visorH * 0.14f),
                    end = Offset(scanX, visorTop + visorH * 0.86f),
                    strokeWidth = (strokeW * 0.6f).coerceAtLeast(1.5f),
                    cap = StrokeCap.Round
                )
            }
            if (mood == TallerBotMood.COMPLETED) {
                val r = visorH * 0.14f
                listOf(leftEyeCx, rightEyeCx).forEach { ex ->
                    val check = Path().apply {
                        moveTo(ex - r, eyeCy)
                        lineTo(ex - r * 0.2f, eyeCy + r * 0.8f)
                        lineTo(ex + r, eyeCy - r * 0.7f)
                    }
                    drawPath(check, color = accent, style = Stroke(width = strokeW * 0.9f, cap = StrokeCap.Round, join = StrokeJoin.Round))
                }
            } else {
                val r = visorH * 0.16f
                drawCircle(color = accent, radius = r, center = Offset(leftEyeCx, eyeCy), style = Stroke(width = strokeW * 0.85f))
                drawCircle(color = accent, radius = r, center = Offset(rightEyeCx, eyeCy), style = Stroke(width = strokeW * 0.85f))
            }
        }
        AgentRole.CRITIC_JUDGE -> {
            // Sharp judge gaze + golden monocle lens on right eye
            if (mood == TallerBotMood.CRITIC_ACTIVE) {
                val scanY = visorTop + visorH * (0.20f + 0.60f * scanProgress)
                drawLine(
                    color = CriticGold.copy(alpha = 0.55f),
                    start = Offset(visorLeft + visorW * 0.12f, scanY),
                    end = Offset(visorLeft + visorW * 0.88f, scanY),
                    strokeWidth = (strokeW * 0.45f).coerceAtLeast(1.2f),
                    cap = StrokeCap.Round
                )
            }
            val eyeW = visorW * 0.16f
            drawLine(
                color = accent,
                start = Offset(leftEyeCx - eyeW * 0.6f, eyeCy - visorH * 0.05f),
                end = Offset(leftEyeCx + eyeW * 0.6f, eyeCy + visorH * 0.04f),
                strokeWidth = strokeW,
                cap = StrokeCap.Round
            )
            val monoR = visorH * 0.19f
            drawCircle(
                color = CriticGold,
                radius = monoR,
                center = Offset(rightEyeCx, eyeCy),
                style = Stroke(width = strokeW * 0.85f)
            )
            drawCircle(
                color = accent.copy(alpha = pulseAlpha),
                radius = monoR * 0.42f,
                center = Offset(rightEyeCx, eyeCy)
            )
        }
        null -> {
            val eyeW = visorW * 0.13f
            val eyeH = visorH * 0.18f
            listOf(leftEyeCx, rightEyeCx).forEach { ex ->
                val arcPath = Path().apply {
                    moveTo(ex - eyeW, eyeCy + eyeH * 0.3f)
                    quadraticTo(ex, eyeCy - eyeH, ex + eyeW, eyeCy + eyeH * 0.3f)
                }
                drawPath(arcPath, color = accent, style = Stroke(width = strokeW, cap = StrokeCap.Round))
            }
            val smilePath = Path().apply {
                moveTo(visorLeft + visorW * 0.38f, visorTop + visorH * 0.66f)
                quadraticTo(visorLeft + visorW * 0.50f, visorTop + visorH * 0.80f, visorLeft + visorW * 0.62f, visorTop + visorH * 0.66f)
            }
            drawPath(smilePath, color = accent, style = Stroke(width = strokeW * 0.85f, cap = StrokeCap.Round))
        }
    }
}

private fun DrawScope.drawRoleOrbitProps(
    mood: TallerBotMood,
    role: AgentRole?,
    accent: Color,
    cx: Float,
    cy: Float,
    w: Float,
    h: Float,
    bobPhase: Float,
    pulseAlpha: Float,
    scanProgress: Float
) {
    if (mood == TallerBotMood.WAITING) return
    val isActive = mood == TallerBotMood.ARCHITECT_ACTIVE ||
        mood == TallerBotMood.DESIGNER_ACTIVE ||
        mood == TallerBotMood.DEVELOPER_ACTIVE ||
        mood == TallerBotMood.QA_ACTIVE ||
        mood == TallerBotMood.CRITIC_ACTIVE

    when {
        role == AgentRole.DESIGNER -> {
            // Sweeping palette ribbon + orbiting 4-swatch orbs
            if (isActive) {
                drawArc(
                    brush = Brush.sweepGradient(listOf(ForgeOrange, DesignerViolet, DeveloperCyan, QaEmerald)),
                    startAngle = (bobPhase * 57.3f) % 360f,
                    sweepAngle = 210f,
                    useCenter = false,
                    topLeft = Offset(cx - w * 0.40f, cy - h * 0.26f),
                    size = Size(w * 0.80f, h * 0.50f),
                    style = Stroke(width = (w * 0.022f).coerceAtLeast(1.8f), cap = StrokeCap.Round)
                )
            }
            val swatches = listOf(ForgeOrange, DesignerViolet, DeveloperCyan, QaEmerald)
            swatches.forEachIndexed { idx, color ->
                val angle = bobPhase + idx * (PI.toFloat() / 2f)
                val ox = cx + cos(angle) * w * 0.39f
                val oy = cy + sin(angle) * h * 0.23f
                drawCircle(color = color.copy(alpha = 0.25f), radius = w * 0.048f, center = Offset(ox, oy))
                drawCircle(color = color.copy(alpha = 0.95f), radius = w * 0.030f, center = Offset(ox, oy))
            }
        }
        role == AgentRole.ARCHITECT -> {
            // Stacked blueprint wireframe cards locking together
            val cardW = w * 0.16f
            val cardH = h * 0.11f
            val lift = sin(bobPhase * 2f) * h * 0.03f
            val rightX = cx + w * 0.27f
            val topY = cy - h * 0.22f + lift
            drawRoundRect(accent.copy(alpha = 0.26f), Offset(rightX, topY), Size(cardW, cardH), CornerRadius(4f, 4f))
            drawRoundRect(accent, Offset(rightX, topY), Size(cardW, cardH), CornerRadius(4f, 4f), style = Stroke(width = (w * 0.013f).coerceAtLeast(1.2f)))
            if (isActive) {
                val leftX = cx - w * 0.43f
                val bottomY = cy - h * 0.02f - lift
                drawRoundRect(accent.copy(alpha = 0.22f), Offset(leftX, bottomY), Size(cardW, cardH * 0.85f), CornerRadius(4f, 4f))
                drawRoundRect(accent.copy(alpha = 0.9f), Offset(leftX, bottomY), Size(cardW, cardH * 0.85f), CornerRadius(4f, 4f), style = Stroke(width = (w * 0.012f).coerceAtLeast(1.1f)))
                drawLine(accent.copy(alpha = 0.55f), Offset(leftX + cardW, bottomY + cardH * 0.4f), Offset(rightX, topY + cardH * 0.5f), strokeWidth = (w * 0.010f).coerceAtLeast(1f))
            }
        }
        role == AgentRole.DEVELOPER -> {
            // Floating holographic mini terminal bar + rising code sparks
            if (isActive) {
                val termW = w * 0.44f
                val termH = h * 0.07f
                val termLeft = cx - termW / 2f
                val termTop = cy + h * 0.23f
                drawRoundRect(
                    color = DeveloperCyan.copy(alpha = 0.22f),
                    topLeft = Offset(termLeft, termTop),
                    size = Size(termW, termH),
                    cornerRadius = CornerRadius(termH * 0.4f, termH * 0.4f)
                )
                drawRoundRect(
                    color = DeveloperCyan.copy(alpha = 0.85f),
                    topLeft = Offset(termLeft, termTop),
                    size = Size(termW, termH),
                    cornerRadius = CornerRadius(termH * 0.4f, termH * 0.4f),
                    style = Stroke(width = (w * 0.012f).coerceAtLeast(1f))
                )
            }
            val ox = cx - w * 0.36f
            val oy = cy - h * 0.16f + cos(bobPhase * 3f) * h * 0.045f
            drawCircle(color = ForgeOrange.copy(alpha = pulseAlpha), radius = w * 0.028f, center = Offset(ox, oy))
            drawCircle(
                color = DeveloperCyan.copy(alpha = pulseAlpha),
                radius = w * 0.028f,
                center = Offset(cx + w * 0.36f, cy - h * 0.16f - cos(bobPhase * 3f) * h * 0.045f)
            )
        }
        role == AgentRole.QA_REVIEWER -> {
            // Sweeping emerald diagnostic radar pulse
            val badgeCenter = Offset(cx + w * 0.33f, cy - h * 0.14f + sin(bobPhase) * h * 0.025f)
            drawCircle(color = QaEmerald.copy(alpha = 0.22f), radius = w * (0.055f + 0.03f * scanProgress), center = badgeCenter)
            drawCircle(color = QaEmerald.copy(alpha = pulseAlpha), radius = w * 0.032f, center = badgeCenter)
            if (isActive) {
                val beamX = cx - w * 0.38f + scanProgress * w * 0.76f
                drawLine(
                    color = QaEmerald.copy(alpha = 0.55f),
                    start = Offset(beamX, cy - h * 0.26f),
                    end = Offset(beamX, cy + h * 0.32f),
                    strokeWidth = (w * 0.016f).coerceAtLeast(1.4f),
                    cap = StrokeCap.Round
                )
            }
        }
        role == AgentRole.CRITIC_JUDGE -> {
            // Authoritative gavel strike + golden impact ripple
            val normPhase = (bobPhase / (2f * PI.toFloat())).coerceIn(0f, 1f)
            val gavelPivot = Offset(cx + w * 0.34f, cy - h * 0.04f)
            val swing = when {
                mood != TallerBotMood.CRITIC_ACTIVE -> -15f
                normPhase < 0.72f -> -58f + (normPhase / 0.72f) * 20f
                else -> 18f
            }
            if (mood == TallerBotMood.CRITIC_ACTIVE && normPhase > 0.72f) {
                val impactFrac = ((normPhase - 0.72f) / 0.28f).coerceIn(0f, 1f)
                drawCircle(
                    color = CriticGold.copy(alpha = (1f - impactFrac) * 0.75f),
                    radius = w * (0.06f + 0.12f * impactFrac),
                    center = Offset(gavelPivot.x - w * 0.04f, gavelPivot.y + h * 0.05f),
                    style = Stroke(width = (w * 0.016f).coerceAtLeast(1.2f))
                )
            }
            rotate(degrees = swing, pivot = gavelPivot) {
                drawLine(
                    color = CriticGold,
                    start = gavelPivot,
                    end = Offset(gavelPivot.x - w * 0.07f, gavelPivot.y - h * 0.11f),
                    strokeWidth = (w * 0.024f).coerceAtLeast(1.6f),
                    cap = StrokeCap.Round
                )
                drawRoundRect(
                    color = CriticCrimson,
                    topLeft = Offset(gavelPivot.x - w * 0.12f, gavelPivot.y - h * 0.15f),
                    size = Size(w * 0.11f, h * 0.06f),
                    cornerRadius = CornerRadius(3f, 3f)
                )
            }
        }
        mood == TallerBotMood.COMPLETED -> {
            val points = listOf(
                Offset(cx - w * 0.34f, cy - h * 0.20f),
                Offset(cx + w * 0.34f, cy - h * 0.22f),
                Offset(cx - w * 0.38f, cy + h * 0.06f),
                Offset(cx + w * 0.38f, cy + h * 0.08f)
            )
            points.forEachIndexed { i, p ->
                val c = if (i % 2 == 0) ForgeAmber else QaEmerald
                drawCircle(color = c.copy(alpha = pulseAlpha), radius = w * 0.025f, center = p.copy(y = p.y + sin(bobPhase + i) * h * 0.02f))
            }
        }
    }
}
