package com.example.model

import androidx.compose.ui.geometry.Offset
import java.util.UUID
import kotlin.math.roundToInt

enum class LayoutBlockType(
    val label: String,
    val tag: String,
    val description: String
) {
    NAVBAR(
        label = "Navbar",
        tag = "Cabecera",
        description = "Barra superior con logo y enlaces"
    ),
    HERO(
        label = "Hero",
        tag = "Portada",
        description = "Titular de impacto, subtítulo y CTA"
    ),
    FEATURE_GRID(
        label = "Tarjetas",
        tag = "Grid 3x",
        description = "Cuadrícula responsiva de 3 columnas"
    ),
    KPI_ROW(
        label = "Métricas",
        tag = "KPIs",
        description = "Fila de indicadores y variaciones"
    ),
    FORM(
        label = "Formulario",
        tag = "Contacto",
        description = "Campos de entrada y botón enviar"
    ),
    CTA_BANNER(
        label = "Banner CTA",
        tag = "Conversión",
        description = "Bloque destacado con llamada a la acción"
    ),
    FOOTER(
        label = "Footer",
        tag = "Pie",
        description = "Enlaces finales y copyright"
    ),
    BUTTON(
        label = "Button",
        tag = "<button>",
        description = "Botón interactivo primario y secundario"
    ),
    TEXT_FIELD(
        label = "TextField",
        tag = "<input>",
        description = "Campo de entrada con etiqueta"
    ),
    IMAGE(
        label = "Image",
        tag = "<img>",
        description = "Contenedor multimedia responsivo"
    ),
    CARD(
        label = "Card",
        tag = "<article>",
        description = "Tarjeta modular de contenido"
    ),
    BADGE(
        label = "Badge",
        tag = "<span>",
        description = "Etiqueta de estado o categoría"
    ),
    TYPOGRAPHY(
        label = "Tipografía",
        tag = "<h1>/Aa",
        description = "Escala tipográfica y encabezados"
    ),
    LOGIN(
        label = "Inicio Sesión",
        tag = "Auth",
        description = "Pantalla o tarjeta de acceso Web/APK"
    ),
    BOTTOM_BAR(
        label = "Barra Abajo",
        tag = "BottomNav",
        description = "Barra de navegación inferior o dock"
    ),
    AVATAR(
        label = "Avatar",
        tag = "Perfil",
        description = "Avatar circular, estado y equipo"
    )
}

data class PredefinedLayoutElement(
    val id: String,
    val type: LayoutBlockType,
    val title: String,
    val subtitle: String,
    val htmlSnippet: String,
    val cssSnippet: String,
    val jsSnippet: String = ""
)

data class CustomCssProperties(
    val paddingPx: Int? = null,
    val marginPx: Int? = null,
    val borderRadiusPx: Int? = null,
    val backgroundHex: String = "",
    val textColorHex: String = "",
    val accentColorHex: String = "",
    val borderColorHex: String = "",
    val schemeName: String = "",
    val customDeclarations: String = ""
) {
    val hasColorScheme: Boolean
        get() = backgroundHex.isNotBlank() ||
            textColorHex.isNotBlank() ||
            accentColorHex.isNotBlank() ||
            borderColorHex.isNotBlank()

    val hasOverrides: Boolean
        get() = paddingPx != null ||
            marginPx != null ||
            borderRadiusPx != null ||
            hasColorScheme ||
            customDeclarations.isNotBlank()

    val overrideCount: Int
        get() = listOfNotNull(
            paddingPx,
            marginPx,
            borderRadiusPx,
            backgroundHex.takeIf { it.isNotBlank() },
            textColorHex.takeIf { it.isNotBlank() },
            accentColorHex.takeIf { it.isNotBlank() },
            borderColorHex.takeIf { it.isNotBlank() },
            customDeclarations.takeIf { it.isNotBlank() }
        ).size

    fun toDeclarationList(): List<String> = buildList {
        paddingPx?.let { add("padding: ${it}px;") }
        marginPx?.let { add("margin: ${it}px;") }
        borderRadiusPx?.let { add("border-radius: ${it}px;") }
        if (backgroundHex.isNotBlank()) {
            add("background-color: ${backgroundHex.trim()};")
        }
        if (textColorHex.isNotBlank()) {
            add("color: ${textColorHex.trim()};")
        }
        if (borderColorHex.isNotBlank()) {
            add("border: 1px solid ${borderColorHex.trim()};")
        }
        if (accentColorHex.isNotBlank()) {
            add("--fs-accent: ${accentColorHex.trim()};")
        }
        if (customDeclarations.isNotBlank()) {
            customDeclarations
                .split(';')
                .map { it.trim() }
                .filter { it.isNotBlank() }
                .forEach { decl -> add("$decl;") }
        }
    }

    fun toInlineCssString(): String = toDeclarationList().joinToString(" ")
}

data class AiColorSchemeOption(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val rationale: String,
    val backgroundHex: String,
    val surfaceHex: String,
    val textHex: String,
    val accentHex: String,
    val borderHex: String
) {
    fun toCustomCssProperties(existing: CustomCssProperties = CustomCssProperties()): CustomCssProperties =
        existing.copy(
            backgroundHex = normalizeHexColor(backgroundHex, "#151722"),
            textColorHex = normalizeHexColor(textHex, "#F8FAFC"),
            accentColorHex = normalizeHexColor(accentHex, "#FF6B2C"),
            borderColorHex = normalizeHexColor(borderHex, "#334155"),
            schemeName = name.trim().take(40)
        )
}

sealed interface AiColorSchemeUiState {
    data object Idle : AiColorSchemeUiState
    data object Loading : AiColorSchemeUiState
    data class Success(
        val targetBlockId: String,
        val moodPrompt: String,
        val schemes: List<AiColorSchemeOption>
    ) : AiColorSchemeUiState

    data class Error(val message: String) : AiColorSchemeUiState
}

fun normalizeHexColor(raw: String, fallback: String = "#FF6B2C"): String {
    val cleaned = raw.trim().removePrefix("#").uppercase()
    val validHex = when (cleaned.length) {
        6 -> if (cleaned.all { it in '0'..'9' || it in 'A'..'F' }) cleaned else null
        3 -> if (cleaned.all { it in '0'..'9' || it in 'A'..'F' }) {
            cleaned.map { "$it$it" }.joinToString("")
        } else null
        else -> null
    }
    return if (validHex != null) "#$validHex" else fallback
}

enum class GridSnapAlignment(
    val label: String,
    val cssRule: String
) {
    FULL("100%", ""),
    LEFT("Izquierda", "margin-right: auto; max-width: 90%;"),
    CENTER("Centro", "margin-left: auto; margin-right: auto; max-width: 90%;"),
    RIGHT("Derecha", "margin-left: auto; max-width: 90%;")
}

data class GridPlacement(
    val gridStepPx: Int = CanvasGridSnapper.DEFAULT_GRID_STEP_PX,
    val snappedX: Int = 0,
    val snappedY: Int = 0,
    val alignment: GridSnapAlignment = GridSnapAlignment.FULL,
    val isSnapped: Boolean = true
) {
    val hasCustomAlignment: Boolean
        get() = alignment != GridSnapAlignment.FULL || snappedX != 0
}

object CanvasGridSnapper {
    const val DEFAULT_GRID_STEP_PX = 16
    val availableStepsPx: List<Int> = listOf(8, 16, 24)

    fun nextStep(currentStepPx: Int): Int {
        val idx = availableStepsPx.indexOf(currentStepPx)
        return if (idx < 0) DEFAULT_GRID_STEP_PX else availableStepsPx[(idx + 1) % availableStepsPx.size]
    }

    fun snapFloat(value: Float, step: Float): Float {
        if (step <= 0f) return value
        return (value / step).roundToInt() * step
    }

    fun snapInt(value: Int, step: Int): Int {
        if (step <= 0) return value
        return (value.toFloat() / step).roundToInt() * step
    }

    fun snapOffset(offset: Offset, stepPx: Float, enabled: Boolean): Offset {
        if (!enabled || stepPx <= 0f) return offset
        return Offset(
            x = snapFloat(offset.x, stepPx),
            y = snapFloat(offset.y, stepPx)
        )
    }

    fun computeAlignmentForX(localX: Float, containerWidth: Float): GridSnapAlignment {
        if (containerWidth <= 0f) return GridSnapAlignment.FULL
        val ratio = (localX / containerWidth).coerceIn(0f, 1f)
        return when {
            ratio < 0.30f -> GridSnapAlignment.LEFT
            ratio > 0.70f -> GridSnapAlignment.RIGHT
            else -> GridSnapAlignment.CENTER
        }
    }

    fun computeInsertionIndex(
        localY: Float,
        blockCount: Int,
        estimatedSlotHeightPx: Float
    ): Int {
        if (blockCount <= 0 || estimatedSlotHeightPx <= 0f) return 0
        return (localY / estimatedSlotHeightPx).roundToInt().coerceIn(0, blockCount)
    }
}

data class CanvasLayoutBlock(
    val instanceId: String = UUID.randomUUID().toString(),
    val element: PredefinedLayoutElement,
    val customCss: CustomCssProperties = CustomCssProperties(),
    val gridPlacement: GridPlacement = GridPlacement()
)

object PredefinedLayoutCatalog {
    val elements: List<PredefinedLayoutElement> = listOf(
        PredefinedLayoutElement(
            id = "navbar",
            type = LayoutBlockType.NAVBAR,
            title = "Navbar",
            subtitle = "Menú superior",
            htmlSnippet = """
                <header class="fs-layout-nav">
                  <div class="fs-layout-brand">MiMarca<span>Studio</span></div>
                  <nav class="fs-layout-links">
                    <a href="#inicio">Inicio</a>
                    <a href="#funciones">Funciones</a>
                    <a href="#contacto" class="fs-layout-nav-btn">Empezar</a>
                  </nav>
                </header>
            """.trimIndent(),
            cssSnippet = """
                .fs-layout-nav { display: flex; justify-content: space-between; align-items: center; padding: 14px 20px; background: rgba(15, 23, 42, 0.88); border-bottom: 1px solid rgba(148, 163, 184, 0.16); position: sticky; top: 0; z-index: 20; }
                .fs-layout-brand { font-weight: 700; font-size: 1.1rem; color: #f8fafc; }
                .fs-layout-brand span { color: #ff6b2c; }
                .fs-layout-links { display: flex; align-items: center; gap: 14px; }
                .fs-layout-links a { color: #cbd5e1; text-decoration: none; font-size: 0.9rem; }
                .fs-layout-nav-btn { background: #ff6b2c; color: #fff !important; padding: 7px 14px; border-radius: 999px; font-weight: 600; }
            """.trimIndent()
        ),
        PredefinedLayoutElement(
            id = "hero",
            type = LayoutBlockType.HERO,
            title = "Hero",
            subtitle = "Portada + CTA",
            htmlSnippet = """
                <section id="inicio" class="fs-layout-hero">
                  <span class="fs-layout-pill">Nuevo Diseño 2026</span>
                  <h1>Construye experiencias web memorables en minutos</h1>
                  <p>Organiza bloques visuales, personaliza cada sección y publica tu sitio responsivo con código limpio.</p>
                  <div class="fs-layout-hero-actions">
                    <button class="fs-btn-accent" onclick="alert('¡Acción principal activada!')">Comenzar Ahora</button>
                    <button class="fs-btn-outline">Explorar</button>
                  </div>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-layout-hero { text-align: center; padding: 52px 20px; background: radial-gradient(circle at top, rgba(255, 107, 44, 0.18), transparent 62%); }
                .fs-layout-pill { display: inline-block; padding: 5px 12px; border-radius: 999px; background: rgba(255, 107, 44, 0.15); border: 1px solid rgba(255, 107, 44, 0.4); color: #ffb347; font-size: 0.8rem; margin-bottom: 14px; }
                .fs-layout-hero h1 { font-size: clamp(1.7rem, 4.5vw, 2.8rem); margin: 0 auto 12px; max-width: 680px; color: #f8fafc; line-height: 1.15; }
                .fs-layout-hero p { color: #94a3b8; max-width: 520px; margin: 0 auto 22px; line-height: 1.55; }
                .fs-layout-hero-actions { display: flex; justify-content: center; gap: 10px; flex-wrap: wrap; }
                .fs-btn-accent { background: #ff6b2c; color: #fff; border: none; padding: 11px 20px; border-radius: 12px; font-weight: 700; cursor: pointer; }
                .fs-btn-outline { background: transparent; color: #e2e8f0; border: 1px solid #334155; padding: 11px 20px; border-radius: 12px; font-weight: 600; cursor: pointer; }
            """.trimIndent()
        ),
        PredefinedLayoutElement(
            id = "cards",
            type = LayoutBlockType.FEATURE_GRID,
            title = "Tarjetas",
            subtitle = "Grid 3 cols",
            htmlSnippet = """
                <section id="funciones" class="fs-layout-grid-wrap">
                  <h2>Características Clave</h2>
                  <div class="fs-layout-grid">
                    <article class="fs-layout-card"><h3>Diseño Modular</h3><p>Combina bloques reutilizables con espaciado consistente.</p></article>
                    <article class="fs-layout-card"><h3>100% Responsivo</h3><p>Adaptado automáticamente a móvil, tablet y escritorio.</p></article>
                    <article class="fs-layout-card"><h3>Código Limpio</h3><p>Exporta HTML5 y CSS3 listo para producción.</p></article>
                  </div>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-layout-grid-wrap { padding: 34px 20px; max-width: 980px; margin: 0 auto; }
                .fs-layout-grid-wrap h2 { color: #f8fafc; margin-bottom: 16px; font-size: 1.35rem; }
                .fs-layout-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(210px, 1fr)); gap: 14px; }
                .fs-layout-card { background: #151722; border: 1px solid #26293b; border-radius: 16px; padding: 18px; }
                .fs-layout-card h3 { color: #f8fafc; margin: 0 0 6px; font-size: 1.02rem; }
                .fs-layout-card p { color: #94a3b8; margin: 0; font-size: 0.9rem; line-height: 1.45; }
            """.trimIndent()
        ),
        PredefinedLayoutElement(
            id = "kpi",
            type = LayoutBlockType.KPI_ROW,
            title = "KPIs",
            subtitle = "Métricas",
            htmlSnippet = """
                <section class="fs-layout-kpis">
                  <div class="fs-kpi-box"><span>Usuarios</span><strong>14.8K</strong><small>+18%</small></div>
                  <div class="fs-kpi-box"><span>Conversión</span><strong>4.9%</strong><small>+0.7%</small></div>
                  <div class="fs-kpi-box"><span>Velocidad</span><strong>99/100</strong><small>Óptimo</small></div>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-layout-kpis { display: grid; grid-template-columns: repeat(auto-fit, minmax(160px, 1fr)); gap: 12px; padding: 20px; max-width: 980px; margin: 0 auto; }
                .fs-kpi-box { background: #11131d; border: 1px solid #252a3a; border-radius: 14px; padding: 16px; display: flex; flex-direction: column; gap: 4px; }
                .fs-kpi-box span { color: #94a3b8; font-size: 0.82rem; }
                .fs-kpi-box strong { color: #f8fafc; font-size: 1.55rem; }
                .fs-kpi-box small { color: #34d399; font-weight: 600; }
            """.trimIndent()
        ),
        PredefinedLayoutElement(
            id = "form",
            type = LayoutBlockType.FORM,
            title = "Formulario",
            subtitle = "Contacto",
            htmlSnippet = """
                <section id="contacto" class="fs-layout-form-wrap">
                  <form class="fs-layout-form" id="fsCanvasForm">
                    <h3>Contáctanos</h3>
                    <input type="text" placeholder="Tu nombre" required />
                    <input type="email" placeholder="correo@ejemplo.com" required />
                    <textarea rows="3" placeholder="Mensaje o consulta..."></textarea>
                    <button type="submit" class="fs-btn-accent">Enviar Mensaje</button>
                    <p id="fsCanvasFormMsg" class="fs-form-ok"></p>
                  </form>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-layout-form-wrap { padding: 28px 20px; }
                .fs-layout-form { max-width: 480px; margin: 0 auto; background: #151722; border: 1px solid #26293b; border-radius: 16px; padding: 20px; display: flex; flex-direction: column; gap: 10px; }
                .fs-layout-form h3 { margin: 0 0 4px; color: #f8fafc; }
                .fs-layout-form input, .fs-layout-form textarea { background: #0c0d11; border: 1px solid #2d3348; color: #f8fafc; padding: 10px 12px; border-radius: 10px; font-family: inherit; }
                .fs-form-ok { margin: 0; color: #34d399; font-size: 0.85rem; }
            """.trimIndent(),
            jsSnippet = """
                const f = document.getElementById('fsCanvasForm');
                if (f) {
                  f.addEventListener('submit', (e) => {
                    e.preventDefault();
                    const msg = document.getElementById('fsCanvasFormMsg');
                    if (msg) msg.textContent = 'Mensaje enviado correctamente.';
                    f.reset();
                  });
                }
            """.trimIndent()
        ),
        PredefinedLayoutElement(
            id = "footer",
            type = LayoutBlockType.FOOTER,
            title = "Footer",
            subtitle = "Pie de página",
            htmlSnippet = """
                <footer class="fs-layout-footer">
                  <span>© 2026 Creado en ForgeStudio</span>
                  <div class="fs-footer-links">
                    <a href="#inicio">Arriba</a>
                    <a href="#funciones">Funciones</a>
                    <a href="#contacto">Contacto</a>
                  </div>
                </footer>
            """.trimIndent(),
            cssSnippet = """
                .fs-layout-footer { margin-top: 24px; padding: 22px 20px; border-top: 1px solid #232636; display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; gap: 12px; color: #94a3b8; font-size: 0.85rem; }
                .fs-footer-links { display: flex; gap: 14px; }
                .fs-footer-links a { color: #cbd5e1; text-decoration: none; }
            """.trimIndent()
        )
    )

    private fun customBlockClassName(block: CanvasLayoutBlock): String {
        val sanitized = block.instanceId
            .lowercase()
            .filter { it.isLetterOrDigit() }
            .take(8)
            .ifBlank { "blk" }
        return "fs-custom-$sanitized"
    }

    private fun renderBlockHtml(block: CanvasLayoutBlock): String {
        if (!block.customCss.hasOverrides && !block.gridPlacement.hasCustomAlignment) {
            return block.element.htmlSnippet
        }
        val className = customBlockClassName(block)
        val inner = block.element.htmlSnippet
            .lines()
            .joinToString("\n") { line -> "  $line" }
        return "<div class=\"$className\">\n$inner\n</div>"
    }

    private fun renderBlockCustomCssRule(block: CanvasLayoutBlock): String? {
        val hasCss = block.customCss.hasOverrides
        val hasAlign = block.gridPlacement.hasCustomAlignment
        if (!hasCss && !hasAlign) return null

        val className = customBlockClassName(block)
        val declarations = buildList {
            addAll(block.customCss.toDeclarationList())
            if (block.gridPlacement.alignment != GridSnapAlignment.FULL) {
                add(block.gridPlacement.alignment.cssRule)
            }
        }.joinToString(" ")

        return buildString {
            appendLine(".$className { $declarations overflow: hidden; }")
            if (block.customCss.backgroundHex.isNotBlank()) {
                appendLine(".$className > header, .$className > section, .$className > footer, .$className > div, .$className > form { background-color: ${block.customCss.backgroundHex.trim()}; }")
            }
            if (block.customCss.textColorHex.isNotBlank()) {
                val txt = block.customCss.textColorHex.trim()
                appendLine(".$className h1, .$className h2, .$className h3, .$className p, .$className label, .$className a { color: $txt; }")
            }
            if (block.customCss.accentColorHex.isNotBlank()) {
                val acc = block.customCss.accentColorHex.trim()
                appendLine(".$className button, .$className .fs-btn-accent, .$className .fs-layout-nav-btn, .$className .fs-layout-pill { background-color: $acc; border-color: $acc; }")
                appendLine(".$className .fs-layout-brand span { color: $acc; }")
            }
            if (block.customCss.borderRadiusPx != null) {
                append(".$className > * { border-radius: inherit; }")
            }
        }.trim()
    }

    fun compileCanvasToBundle(
        blocks: List<CanvasLayoutBlock>,
        category: ProjectCategory
    ): GeneratedWebBundle {
        val baseCss = """
            * { box-sizing: border-box; }
            body { margin: 0; font-family: system-ui, -apple-system, sans-serif; background: #0c0d11; color: #f4f5f8; }
        """.trimIndent()

        val htmlBody = blocks.joinToString("\n\n") { renderBlockHtml(it) }
        val combinedCss = buildString {
            appendLine(baseCss)
            blocks.distinctBy { it.element.id }.forEach { block ->
                appendLine()
                appendLine(block.element.cssSnippet)
            }
            blocks.forEach { block ->
                renderBlockCustomCssRule(block)?.let { customRule ->
                    appendLine()
                    appendLine(customRule)
                }
            }
        }.trim()
        val combinedJs = blocks
            .mapNotNull { it.element.jsSnippet.takeIf { js -> js.isNotBlank() } }
            .distinct()
            .joinToString("\n\n")

        val sectionNames = blocks.joinToString(" → ") { it.element.title }
        return GeneratedWebBundle(
            title = "Layout Visual (${blocks.size} bloques)",
            prompt = "Layout construido visualmente con bloques: $sectionNames",
            category = category,
            architectureSummary = "Estructura armada en Lienzo Visual: $sectionNames",
            designTokensSummary = "Tema oscuro Obsidian (#0C0D11) con acento ForgeOrange (#FF6B2C)",
            htmlCode = htmlBody,
            cssCode = combinedCss,
            jsCode = combinedJs,
            qaReport = "Layout modular ensamblado desde el Lienzo Visual.",
            qaScore = 95,
            qaPassed = true
        )
    }

    fun exportCanvasLayoutToHtmlCss(
        blocks: List<CanvasLayoutBlock>,
        title: String = "ForgeStudio Layout"
    ): String {
        val safeTitle = title.ifBlank { "ForgeStudio Layout" }
            .replace("<", "&lt;")
            .replace(">", "&gt;")

        val baseCss = """
            * { box-sizing: border-box; }
            body { margin: 0; font-family: system-ui, -apple-system, sans-serif; background: #0c0d11; color: #f4f5f8; }
        """.trimIndent()

        val combinedCss = buildString {
            appendLine(baseCss)
            blocks.distinctBy { it.element.id }.forEach { block ->
                if (block.element.cssSnippet.isNotBlank()) {
                    appendLine()
                    appendLine(block.element.cssSnippet.trim())
                }
            }
            blocks.forEach { block ->
                renderBlockCustomCssRule(block)?.let { customRule ->
                    appendLine()
                    appendLine(customRule)
                }
            }
        }.trim()

        val htmlBody = if (blocks.isEmpty()) {
            "  <!-- Lienzo vacío: añade elementos en ForgeStudio -->\n  <main class=\"fs-empty-layout\"></main>"
        } else {
            blocks.joinToString("\n\n") { block ->
                renderBlockHtml(block)
                    .lines()
                    .joinToString("\n") { line -> "  $line" }
            }
        }

        val indentedCss = combinedCss
            .lines()
            .joinToString("\n") { line -> "    $line" }

        return buildString {
            appendLine("<!DOCTYPE html>")
            appendLine("<html lang=\"es\">")
            appendLine("<head>")
            appendLine("  <meta charset=\"UTF-8\" />")
            appendLine("  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\" />")
            appendLine("  <title>$safeTitle</title>")
            appendLine("  <style>")
            appendLine(indentedCss)
            appendLine("  </style>")
            appendLine("</head>")
            appendLine("<body>")
            appendLine(htmlBody)
            appendLine("</body>")
            append("</html>")
        }
    }
}
