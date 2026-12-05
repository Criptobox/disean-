package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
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
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp
import com.example.model.AgentRole
import com.example.model.AgentStageStatus
import com.example.ui.theme.ArchitectAmber
import com.example.ui.theme.ResearcherBlue
import com.example.ui.theme.CriticCrimson
import com.example.ui.theme.CriticGold
import com.example.ui.theme.DesignerViolet
import com.example.ui.theme.DeveloperCyan
import com.example.ui.theme.ForgeAmber
import com.example.ui.theme.ForgeOrange
import com.example.ui.theme.QaEmerald
import com.example.ui.theme.StudioTheme
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Unified 5-act interactive workshop diorama where each agent physically works on
 * the shared Web Wall ("El Muro") without a generic spinning ring around the bot:
 * - Architect: Stacking bricks to build the wall structure
 * - Designer: Painting the wall with a sweeping paint roller
 * - Developer: Coding on an open glowing laptop in front of the wall
 * - QA Reviewer: Inspecting details across the wall with a magnifying glass (lupa)
 * - Critic Judge: Magistrate with crown, monocle, scale & gavel judging the finished wall
 */
@Composable
fun AgentWorkshopDiorama(
    role: AgentRole,
    status: AgentStageStatus,
    speechText: String,
    workloadProgress: Float,
    modifier: Modifier = Modifier
) {
    val colors = StudioTheme.colors
    val accent = roleAccentColor(role)
    val isRunning = status == AgentStageStatus.RUNNING
    val isCompleted = status == AgentStageStatus.COMPLETED

    val infiniteTransition = rememberInfiniteTransition(label = "workshop_diorama_${role.name}")
    val phase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = when (role) {
                    AgentRole.RESEARCHER,
                    AgentRole.ARCHITECT -> 2600
                    AgentRole.DESIGNER -> 2400
                    AgentRole.DEVELOPER -> 1900
                    AgentRole.QA_REVIEWER -> 2800
                    AgentRole.CRITIC_JUDGE -> 2400
                },
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "diorama_phase"
    )
    val swing by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "diorama_swing"
    )

    val stageMood = when {
        isRunning -> roleMood(role)
        isCompleted -> TallerBotMood.COMPLETED
        status == AgentStageStatus.FAILED -> TallerBotMood.FAILED
        else -> roleMood(role)
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        if (speechText.isNotBlank()) {
            TallerBotSpeechBubble(text = speechText, accent = accent)
        }

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .height(176.dp)
        ) {
            val boxW = maxWidth
            val boxH = maxHeight
            val botSize = 104.dp

            // Layer 1: Shared Web Wall & Role Environment behind the robot
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                val floorY = h * 0.88f

                // Workshop floor line
                drawLine(
                    brush = Brush.horizontalGradient(
                        listOf(Color.Transparent, accent.copy(alpha = 0.45f), Color.Transparent)
                    ),
                    start = Offset(w * 0.06f, floorY),
                    end = Offset(w * 0.94f, floorY),
                    strokeWidth = 1.5.dp.toPx(),
                    cap = StrokeCap.Round
                )

                when (role) {
                    AgentRole.RESEARCHER,
                    AgentRole.ARCHITECT -> drawArchitectWallBack(w, h, floorY, phase, colors.surfaceElevated)
                    AgentRole.DESIGNER -> drawDesignerPaintedWallBack(w, h, floorY, swing, colors.surfaceElevated)
                    AgentRole.DEVELOPER -> drawDeveloperConnectedWallBack(w, h, floorY, phase, colors.surfaceElevated)
                    AgentRole.QA_REVIEWER -> drawQaInspectWallBack(w, h, floorY, swing, colors.surfaceElevated)
                    AgentRole.CRITIC_JUDGE -> drawCriticShowcaseWallBack(w, h, floorY, swing, colors.surfaceElevated)
                }
            }

            // Layer 2: Positioned TallerBot (NO generic spinning ring!)
            val botOffsetX = when (role) {
                AgentRole.RESEARCHER,
                AgentRole.ARCHITECT -> boxW * 0.08f
                AgentRole.DESIGNER -> boxW * 0.09f
                AgentRole.DEVELOPER -> boxW * 0.06f
                AgentRole.QA_REVIEWER -> boxW * (0.06f + swing * 0.09f)
                AgentRole.CRITIC_JUDGE -> (boxW - botSize) / 2f
            }
            val botOffsetY = when (role) {
                AgentRole.CRITIC_JUDGE -> boxH * 0.24f
                else -> boxH * 0.26f
            }

            Box(
                modifier = Modifier
                    .offset(x = botOffsetX, y = botOffsetY)
            ) {
                TallerBotAvatar(
                    mood = stageMood,
                    roleHint = role,
                    size = botSize,
                    showAura = false,
                    workloadLevel = workloadProgress,
                    showWorkloadRing = false,
                    showRoleProps = role == AgentRole.CRITIC_JUDGE
                )
            }

            // Layer 3: Foreground Physical Tools (Bricks, Paint Roller, Laptop, Magnifying Glass)
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                val floorY = h * 0.88f

                when (role) {
                    AgentRole.RESEARCHER,
                    AgentRole.ARCHITECT -> drawArchitectForegroundBrick(w, h, floorY, phase)
                    AgentRole.DESIGNER -> drawDesignerPaintRollerForeground(w, h, floorY, swing)
                    AgentRole.DEVELOPER -> drawDeveloperLaptopForeground(w, h, floorY, phase)
                    AgentRole.QA_REVIEWER -> drawQaMagnifyingGlassForeground(w, h, floorY, swing, phase)
                    AgentRole.CRITIC_JUDGE -> drawCriticBalanceScaleForeground(w, h, swing)
                }
            }
        }
    }
}

private fun DrawScope.drawBrickGrid(
    wallLeft: Float,
    wallTop: Float,
    wallW: Float,
    wallH: Float,
    rows: Int,
    cols: Int,
    fillBrush: (row: Int, col: Int) -> Brush,
    strokeColor: Color
) {
    val gap = 3.dp.toPx()
    val brickH = (wallH - gap * (rows - 1)) / rows
    for (r in 0 until rows) {
        val stagger = if (r % 2 == 1) wallW * 0.07f else 0f
        val rowY = wallTop + r * (brickH + gap)
        val usableW = wallW - gap * (cols - 1)
        val brickW = usableW / cols
        for (c in 0 until cols) {
            val x = wallLeft + c * (brickW + gap) + (if (c == 0) 0f else stagger * 0.4f)
            val bw = if (c == cols - 1) (wallLeft + wallW - x).coerceAtLeast(brickW * 0.5f) else brickW
            drawRoundRect(
                brush = fillBrush(r, c),
                topLeft = Offset(x, rowY),
                size = Size(bw, brickH),
                cornerRadius = CornerRadius(4f, 4f)
            )
            drawRoundRect(
                color = strokeColor,
                topLeft = Offset(x, rowY),
                size = Size(bw, brickH),
                cornerRadius = CornerRadius(4f, 4f),
                style = Stroke(width = 1.dp.toPx())
            )
        }
    }
}

/**
 * STAGE 1 — ARCHITECT: Building the wall brick by brick with blueprint measurement lines.
 */
private fun DrawScope.drawArchitectWallBack(
    w: Float,
    h: Float,
    floorY: Float,
    phase: Float,
    baseSurface: Color
) {
    val wallLeft = w * 0.43f
    val wallW = w * 0.49f
    val wallH = h * 0.60f
    val wallTop = floorY - wallH

    // Dashed blueprint outline for the full target wall
    drawRoundRect(
        color = ArchitectAmber.copy(alpha = 0.28f),
        topLeft = Offset(wallLeft, wallTop),
        size = Size(wallW, wallH),
        cornerRadius = CornerRadius(8f, 8f),
        style = Stroke(
            width = 1.2.dp.toPx(),
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f), 0f)
        )
    )

    // Bottom 3 rows already built (4 rows total, top row actively being laid!)
    val rows = 4
    val cols = 4
    val gap = 3.dp.toPx()
    val brickH = (wallH - gap * (rows - 1)) / rows
    val brickW = (wallW - gap * (cols - 1)) / cols

    for (r in 1 until rows) {
        val rowY = wallTop + r * (brickH + gap)
        for (c in 0 until cols) {
            val x = wallLeft + c * (brickW + gap)
            drawRoundRect(
                brush = Brush.verticalGradient(
                    listOf(ArchitectAmber.copy(alpha = 0.34f), baseSurface)
                ),
                topLeft = Offset(x, rowY),
                size = Size(brickW, brickH),
                cornerRadius = CornerRadius(4f, 4f)
            )
            drawRoundRect(
                color = ArchitectAmber.copy(alpha = 0.65f),
                topLeft = Offset(x, rowY),
                size = Size(brickW, brickH),
                cornerRadius = CornerRadius(4f, 4f),
                style = Stroke(width = 1.1.dp.toPx())
            )
        }
    }
    // First brick in top row already placed
    drawRoundRect(
        brush = Brush.verticalGradient(listOf(ArchitectAmber.copy(alpha = 0.42f), baseSurface)),
        topLeft = Offset(wallLeft, wallTop),
        size = Size(brickW, brickH),
        cornerRadius = CornerRadius(4f, 4f)
    )
    drawRoundRect(
        color = ArchitectAmber.copy(alpha = 0.8f),
        topLeft = Offset(wallLeft, wallTop),
        size = Size(brickW, brickH),
        cornerRadius = CornerRadius(4f, 4f),
        style = Stroke(width = 1.2.dp.toPx())
    )
}

private fun DrawScope.drawArchitectForegroundBrick(
    w: Float,
    h: Float,
    floorY: Float,
    phase: Float
) {
    val wallLeft = w * 0.43f
    val wallW = w * 0.49f
    val wallH = h * 0.60f
    val wallTop = floorY - wallH
    val gap = 3.dp.toPx()
    val brickH = (wallH - gap * 3) / 4f
    val brickW = (wallW - gap * 3) / 4f

    // Active brick traveling smoothly from Architect's hand into slot (row 0, col 1..2)
    val startX = w * 0.28f
    val startY = h * 0.46f
    val targetX = wallLeft + (brickW + gap)
    val targetY = wallTop

    val moveT = (phase * 1.25f).coerceIn(0f, 1f)
    val smoothT = moveT * moveT * (3f - 2f * moveT)
    val curX = startX + (targetX - startX) * smoothT
    val curY = startY + (targetY - startY) * smoothT - sin(smoothT * PI.toFloat()) * h * 0.16f

    // Guide line from bot hand to brick
    drawLine(
        color = ArchitectAmber.copy(alpha = 0.45f),
        start = Offset(w * 0.25f, h * 0.54f),
        end = Offset(curX + brickW * 0.2f, curY + brickH * 0.5f),
        strokeWidth = 1.5.dp.toPx(),
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f), 0f)
    )

    drawRoundRect(
        brush = Brush.linearGradient(listOf(Color(0xFFFDE68A), ArchitectAmber)),
        topLeft = Offset(curX, curY),
        size = Size(brickW, brickH),
        cornerRadius = CornerRadius(4f, 4f)
    )
    drawRoundRect(
        color = Color.White.copy(alpha = 0.6f),
        topLeft = Offset(curX, curY),
        size = Size(brickW, brickH),
        cornerRadius = CornerRadius(4f, 4f),
        style = Stroke(width = 1.2.dp.toPx())
    )
}

/**
 * STAGE 2 — DESIGNER: Painting the constructed wall with vibrant gradients and a paint roller.
 */
private fun DrawScope.drawDesignerPaintedWallBack(
    w: Float,
    h: Float,
    floorY: Float,
    swing: Float,
    baseSurface: Color
) {
    val wallLeft = w * 0.43f
    val wallW = w * 0.49f
    val wallH = h * 0.62f
    val wallTop = floorY - wallH

    // Painted surface rising smoothly as the roller paints!
    val paintLevelY = wallTop + wallH * (0.20f + 0.60f * (1f - swing))
    drawBrickGrid(
        wallLeft = wallLeft,
        wallTop = wallTop,
        wallW = wallW,
        wallH = wallH,
        rows = 4,
        cols = 4,
        fillBrush = { r, c ->
            val rowMidY = wallTop + (r + 0.5f) * (wallH / 4f)
            if (rowMidY >= paintLevelY - wallH * 0.15f || c < 2) {
                val colorA = when ((r + c) % 3) {
                    0 -> DesignerViolet.copy(alpha = 0.65f)
                    1 -> ForgeOrange.copy(alpha = 0.55f)
                    else -> DeveloperCyan.copy(alpha = 0.50f)
                }
                Brush.linearGradient(listOf(colorA, DesignerViolet.copy(alpha = 0.30f)))
            } else {
                Brush.verticalGradient(listOf(baseSurface, baseSurface.copy(alpha = 0.7f)))
            }
        },
        strokeColor = DesignerViolet.copy(alpha = 0.45f)
    )
}

private fun DrawScope.drawDesignerPaintRollerForeground(
    w: Float,
    h: Float,
    floorY: Float,
    swing: Float
) {
    val wallLeft = w * 0.43f
    val wallW = w * 0.49f
    val wallH = h * 0.62f
    val wallTop = floorY - wallH

    val handAnchor = Offset(w * 0.28f, h * 0.56f)
    val rollerX = wallLeft + wallW * (0.35f + 0.35f * sin(swing * PI.toFloat()))
    val rollerY = wallTop + wallH * (0.18f + 0.62f * (1f - swing))

    // Fresh paint stripe left behind the roller
    drawRoundRect(
        brush = Brush.verticalGradient(
            listOf(DesignerViolet.copy(alpha = 0.75f), ForgeOrange.copy(alpha = 0.65f))
        ),
        topLeft = Offset(rollerX - 10.dp.toPx(), rollerY),
        size = Size(20.dp.toPx(), (floorY - rollerY).coerceAtLeast(10f)),
        cornerRadius = CornerRadius(6f, 6f)
    )

    // Roller extension pole from Designer's hand to the roller
    drawLine(
        color = Color(0xFFD1D5DB),
        start = handAnchor,
        end = Offset(rollerX, rollerY + 8.dp.toPx()),
        strokeWidth = 2.6.dp.toPx(),
        cap = StrokeCap.Round
    )
    // Paint roller cylinder
    drawRoundRect(
        brush = Brush.horizontalGradient(listOf(ForgeOrange, DesignerViolet, Color(0xFFFDE68A))),
        topLeft = Offset(rollerX - 14.dp.toPx(), rollerY - 6.dp.toPx()),
        size = Size(28.dp.toPx(), 12.dp.toPx()),
        cornerRadius = CornerRadius(6f, 6f)
    )
    drawRoundRect(
        color = Color.White.copy(alpha = 0.65f),
        topLeft = Offset(rollerX - 14.dp.toPx(), rollerY - 6.dp.toPx()),
        size = Size(28.dp.toPx(), 12.dp.toPx()),
        cornerRadius = CornerRadius(6f, 6f),
        style = Stroke(width = 1.dp.toPx())
    )
}

/**
 * STAGE 3 — DEVELOPER: Standing/sitting in front of the painted wall with a glowing Laptop.
 */
private fun DrawScope.drawDeveloperConnectedWallBack(
    w: Float,
    h: Float,
    floorY: Float,
    phase: Float,
    baseSurface: Color
) {
    val wallLeft = w * 0.50f
    val wallW = w * 0.44f
    val wallH = h * 0.66f
    val wallTop = floorY - wallH

    // Painted wall with web layout panels coming alive
    drawRoundRect(
        brush = Brush.verticalGradient(
            listOf(
                DesignerViolet.copy(alpha = 0.28f),
                DeveloperCyan.copy(alpha = 0.22f),
                baseSurface
            )
        ),
        topLeft = Offset(wallLeft, wallTop),
        size = Size(wallW, wallH),
        cornerRadius = CornerRadius(12f, 12f)
    )
    drawRoundRect(
        color = DeveloperCyan.copy(alpha = 0.65f),
        topLeft = Offset(wallLeft, wallTop),
        size = Size(wallW, wallH),
        cornerRadius = CornerRadius(12f, 12f),
        style = Stroke(width = 1.5.dp.toPx())
    )

    // Animated UI modules lighting up on the wall
    val pulse = (sin(phase * 2f * PI.toFloat()) + 1f) / 2f
    val pad = 8.dp.toPx()
    // Header bar
    drawRoundRect(
        color = ForgeOrange.copy(alpha = 0.45f + 0.3f * pulse),
        topLeft = Offset(wallLeft + pad, wallTop + pad),
        size = Size(wallW - pad * 2, 10.dp.toPx()),
        cornerRadius = CornerRadius(5f, 5f)
    )
    // Hero & dual cards
    drawRoundRect(
        color = DeveloperCyan.copy(alpha = 0.30f + 0.25f * pulse),
        topLeft = Offset(wallLeft + pad, wallTop + pad + 15.dp.toPx()),
        size = Size(wallW - pad * 2, wallH * 0.34f),
        cornerRadius = CornerRadius(7f, 7f)
    )
    val cardW = (wallW - pad * 3) / 2f
    drawRoundRect(
        color = DesignerViolet.copy(alpha = 0.38f),
        topLeft = Offset(wallLeft + pad, wallTop + pad + 19.dp.toPx() + wallH * 0.36f),
        size = Size(cardW, wallH * 0.24f),
        cornerRadius = CornerRadius(6f, 6f)
    )
    drawRoundRect(
        color = QaEmerald.copy(alpha = 0.38f),
        topLeft = Offset(wallLeft + pad * 2 + cardW, wallTop + pad + 19.dp.toPx() + wallH * 0.36f),
        size = Size(cardW, wallH * 0.24f),
        cornerRadius = CornerRadius(6f, 6f)
    )

    // Code packets traveling from laptop toward the wall
    for (i in 0..2) {
        val t = (phase + i * 0.33f) % 1f
        val sx = w * 0.44f + (wallLeft + wallW * 0.25f - w * 0.44f) * t
        val sy = h * 0.62f - sin(t * PI.toFloat()) * h * 0.22f
        drawCircle(
            color = if (i % 2 == 0) DeveloperCyan else ForgeOrange,
            radius = 3.dp.toPx(),
            center = Offset(sx, sy)
        )
    }
}

private fun DrawScope.drawDeveloperLaptopForeground(
    w: Float,
    h: Float,
    floorY: Float,
    phase: Float
) {
    // Open glowing laptop right in front of Developer's hands!
    val baseLeft = w * 0.24f
    val baseW = w * 0.22f
    val baseY = floorY - 6.dp.toPx()

    // Small desk pedestal under laptop
    drawRoundRect(
        color = Color(0xFF283044),
        topLeft = Offset(baseLeft - 4.dp.toPx(), baseY + 4.dp.toPx()),
        size = Size(baseW + 8.dp.toPx(), 5.dp.toPx()),
        cornerRadius = CornerRadius(3f, 3f)
    )

    // Laptop angled screen (tilted slightly right, glowing cyan)
    val screenPath = Path().apply {
        moveTo(baseLeft + baseW * 0.16f, baseY)
        lineTo(baseLeft + baseW * 0.30f, baseY - 34.dp.toPx())
        lineTo(baseLeft + baseW * 0.96f, baseY - 34.dp.toPx())
        lineTo(baseLeft + baseW * 0.82f, baseY)
        close()
    }
    drawPath(
        path = screenPath,
        brush = Brush.verticalGradient(listOf(Color(0xFF0E2A3F), Color(0xFF123E5C)))
    )
    drawPath(
        path = screenPath,
        color = DeveloperCyan,
        style = Stroke(width = 1.6.dp.toPx(), join = StrokeJoin.Round)
    )

    // Animated code lines inside the laptop screen
    val linePulse = (phase * 3f) % 1f
    for (lineIdx in 0..2) {
        val ly = baseY - 26.dp.toPx() + lineIdx * 8.dp.toPx()
        val lw = (baseW * 0.42f) * (0.45f + 0.55f * ((linePulse + lineIdx * 0.25f) % 1f))
        drawLine(
            color = if (lineIdx == 1) ForgeOrange else DeveloperCyan,
            start = Offset(baseLeft + baseW * 0.34f, ly),
            end = Offset(baseLeft + baseW * 0.34f + lw, ly),
            strokeWidth = 2.dp.toPx(),
            cap = StrokeCap.Round
        )
    }

    // Laptop keyboard base
    drawRoundRect(
        color = Color(0xFF94A3B8),
        topLeft = Offset(baseLeft, baseY - 2.dp.toPx()),
        size = Size(baseW * 0.86f, 5.dp.toPx()),
        cornerRadius = CornerRadius(3f, 3f)
    )
}

/**
 * STAGE 4 — QA REVIEWER: Inspecting the wall details with a sweeping Magnifying Glass (lupa).
 */
private fun DrawScope.drawQaInspectWallBack(
    w: Float,
    h: Float,
    floorY: Float,
    swing: Float,
    baseSurface: Color
) {
    val wallLeft = w * 0.41f
    val wallW = w * 0.52f
    val wallH = h * 0.64f
    val wallTop = floorY - wallH

    drawBrickGrid(
        wallLeft = wallLeft,
        wallTop = wallTop,
        wallW = wallW,
        wallH = wallH,
        rows = 4,
        cols = 4,
        fillBrush = { r, c ->
            val inspected = ((r + c) / 6f) <= swing + 0.2f
            if (inspected) {
                Brush.linearGradient(listOf(QaEmerald.copy(alpha = 0.28f), DeveloperCyan.copy(alpha = 0.16f)))
            } else {
                Brush.verticalGradient(listOf(DesignerViolet.copy(alpha = 0.22f), baseSurface))
            }
        },
        strokeColor = QaEmerald.copy(alpha = 0.45f)
    )
}

private fun DrawScope.drawQaMagnifyingGlassForeground(
    w: Float,
    h: Float,
    floorY: Float,
    swing: Float,
    phase: Float
) {
    val wallLeft = w * 0.41f
    val wallW = w * 0.52f
    val wallH = h * 0.64f
    val wallTop = floorY - wallH

    val lensCenter = Offset(
        x = wallLeft + wallW * (0.20f + 0.62f * swing),
        y = wallTop + wallH * (0.45f + 0.18f * sin(phase * 2f * PI.toFloat()))
    )
    val lensR = 24.dp.toPx()

    // Handle extending from QA bot's hand to the lens rim
    val botHand = Offset(w * (0.26f + swing * 0.08f), h * 0.58f)
    val rimEdge = Offset(lensCenter.x - lensR * 0.72f, lensCenter.y + lensR * 0.68f)
    drawLine(
        color = Color(0xFF94A3B8),
        start = botHand,
        end = rimEdge,
        strokeWidth = 4.dp.toPx(),
        cap = StrokeCap.Round
    )

    // Illuminated crystal glass lens
    drawCircle(
        brush = Brush.radialGradient(
            listOf(QaEmerald.copy(alpha = 0.34f), DeveloperCyan.copy(alpha = 0.14f))
        ),
        radius = lensR,
        center = lensCenter
    )
    // Metallic rim of magnifying glass
    drawCircle(
        color = QaEmerald,
        radius = lensR,
        center = lensCenter,
        style = Stroke(width = 3.2.dp.toPx())
    )
    // Specular glare arc inside lens
    drawArc(
        color = Color.White.copy(alpha = 0.65f),
        startAngle = 210f,
        sweepAngle = 55f,
        useCenter = false,
        topLeft = Offset(lensCenter.x - lensR * 0.68f, lensCenter.y - lensR * 0.68f),
        size = Size(lensR * 1.36f, lensR * 1.36f),
        style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
    )

    // Emerald checkmark inside the magnifying lens confirming detail quality!
    val checkPath = Path().apply {
        moveTo(lensCenter.x - 8.dp.toPx(), lensCenter.y)
        lineTo(lensCenter.x - 2.dp.toPx(), lensCenter.y + 6.dp.toPx())
        lineTo(lensCenter.x + 9.dp.toPx(), lensCenter.y - 6.dp.toPx())
    }
    drawPath(
        path = checkPath,
        color = QaEmerald,
        style = Stroke(width = 2.6.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
    )
}

/**
 * STAGE 5 — CRITIC JUDGE: Admiring & judging the completed wall with his current magistrate persona.
 */
private fun DrawScope.drawCriticShowcaseWallBack(
    w: Float,
    h: Float,
    floorY: Float,
    swing: Float,
    baseSurface: Color
) {
    val wallLeft = w * 0.14f
    val wallW = w * 0.72f
    val wallH = h * 0.56f
    val wallTop = floorY - wallH

    // Subtle finished masterpiece wall behind the Judge
    drawRoundRect(
        brush = Brush.verticalGradient(
            listOf(
                CriticCrimson.copy(alpha = 0.14f),
                CriticGold.copy(alpha = 0.10f),
                baseSurface.copy(alpha = 0.65f)
            )
        ),
        topLeft = Offset(wallLeft, wallTop),
        size = Size(wallW, wallH),
        cornerRadius = CornerRadius(14f, 14f)
    )
    drawRoundRect(
        color = CriticGold.copy(alpha = 0.25f + 0.15f * swing),
        topLeft = Offset(wallLeft, wallTop),
        size = Size(wallW, wallH),
        cornerRadius = CornerRadius(14f, 14f),
        style = Stroke(width = 1.2.dp.toPx())
    )
}

private fun DrawScope.drawCriticBalanceScaleForeground(
    w: Float,
    h: Float,
    swing: Float
) {
    val cx = w * 0.5f
    val tilt = (swing - 0.5f) * 14f
    rotate(degrees = tilt, pivot = Offset(cx, h * 0.10f)) {
        drawLine(
            color = CriticGold.copy(alpha = 0.72f),
            start = Offset(cx - w * 0.16f, h * 0.10f),
            end = Offset(cx + w * 0.16f, h * 0.10f),
            strokeWidth = 2.2.dp.toPx(),
            cap = StrokeCap.Round
        )
        drawCircle(CriticGold.copy(alpha = 0.7f), radius = 4.5.dp.toPx(), center = Offset(cx - w * 0.16f, h * 0.10f))
        drawCircle(CriticCrimson.copy(alpha = 0.75f), radius = 4.5.dp.toPx(), center = Offset(cx + w * 0.16f, h * 0.10f))
    }
}
