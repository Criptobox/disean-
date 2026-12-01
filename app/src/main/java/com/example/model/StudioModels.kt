package com.example.model

enum class ProjectCategory(
    val label: String,
    val hint: String,
    val architectGuidance: String
) {
    LANDING(
        label = "Landing Page",
        hint = "Página de lanzamiento, producto o servicio",
        architectGuidance = "Estructura orientada a conversión: navbar minimalista, Hero de alto impacto con CTA principal, bloques de beneficios, prueba social o testimonios, planes o comparativa y footer con contacto."
    ),
    WEB_APP(
        label = "Web App",
        hint = "Aplicación interactiva con estado y paneles",
        architectGuidance = "Arquitectura de aplicación web interactiva: shell de app (topbar/sidebar), navegación fluida entre vistas o pestañas sin recargar, estado reactivo en JavaScript (CRUD, filtros o flujos dinámicos), modales y retroalimentación instantánea."
    ),
    BLOG(
        label = "Blog",
        hint = "Revista digital, artículos y categorías",
        architectGuidance = "Estructura editorial completa: cabecera con buscador en vivo y filtros por categoría, artículo destacado (featured post), cuadrícula de artículos con fecha/autor/tiempo de lectura, vista de lectura completa y suscripción."
    ),
    DASHBOARD(
        label = "Dashboard",
        hint = "Panel de métricas, KPIs y gráficos",
        architectGuidance = "Panel analítico profesional: navegación lateral o superior por módulos, fila de tarjetas KPI con variaciones porcentuales, gráficos visuales interactivos (SVG/Canvas o barras), selector de periodo y tabla de registros con búsqueda/ordenación."
    ),
    PORTFOLIO(
        label = "Portafolio",
        hint = "Vitrina creativa de proyectos y perfil",
        architectGuidance = "Vitrina creativa memorable: presentación personal/estudio, galería de proyectos filtrable por disciplina, modal de caso de estudio, trayectoria/habilidades y formulario de contacto."
    ),
    ECOMMERCE(
        label = "Tienda Web",
        hint = "Catálogo con carrito interactivo y filtros",
        architectGuidance = "Comercio electrónico funcional: barra superior con buscador y contador de carrito, catálogo en cuadrícula con filtros por categoría/precio, vista rápida de producto y cajón de carrito con cantidades y total dinámico."
    ),
    TOOL(
        label = "Herramienta",
        hint = "Calculadora, conversor o utilidad web",
        architectGuidance = "Utilidad web enfocada en productividad: panel de entrada con controles y presets rápidos, cálculo o transformación en tiempo real sin recargas, salida copiable/exportable e historial reciente."
    )
}

enum class ComponentTargetPlatform(val label: String) {
    WEB("Web"),
    APK("APK / Móvil"),
    WEB_AND_APK("Web & APK")
}

enum class LibraryCategory(val label: String) {
    TYPOGRAPHY("Tipografía"),
    LOGIN("Inicio de Sesión"),
    BUTTONS("Botones"),
    BOTTOM_BARS("Barras de Abajo"),
    AVATARS("Avatares"),
    CARDS("Tarjetas"),
    HERO("Hero"),
    NAVIGATION("Navegación"),
    FORMS("Formularios"),
    LAYOUT("Layouts"),
    DASHBOARD("Dashboards"),
    WIDGET_JS("Widgets & Modales"),
    APP_SCREENS("Pantallas de App");

    fun toLayoutBlockType(): LayoutBlockType = when (this) {
        TYPOGRAPHY -> LayoutBlockType.TYPOGRAPHY
        LOGIN -> LayoutBlockType.LOGIN
        BUTTONS -> LayoutBlockType.BUTTON
        BOTTOM_BARS -> LayoutBlockType.BOTTOM_BAR
        AVATARS -> LayoutBlockType.AVATAR
        CARDS -> LayoutBlockType.CARD
        HERO -> LayoutBlockType.HERO
        NAVIGATION -> LayoutBlockType.NAVBAR
        FORMS -> LayoutBlockType.FORM
        LAYOUT -> LayoutBlockType.FEATURE_GRID
        DASHBOARD -> LayoutBlockType.KPI_ROW
        WIDGET_JS -> LayoutBlockType.CTA_BANNER
        // Una pantalla completa se coloca en el lienzo como banner de llamada: es el
        // bloque de mayor altura disponible, que es lo que una pantalla necesita.
        APP_SCREENS -> LayoutBlockType.CTA_BANNER
    }
}

enum class CssStrategy(val label: String, val promptDirective: String) {
    TAILWIND_CDN("Tailwind CSS CDN", "Usa utilidades Tailwind CSS vía CDN oficial más estilos personalizados mínimos."),
    PURE_CSS("CSS3 Moderno Puro", "Usa exclusivamente CSS3 moderno con variables CSS, Flexbox y Grid sin dependencias externas."),
    GLASSMORPHISM("Glassmorphism IDE", "Usa CSS3 con paneles translúcidos, desenfoque backdrop-filter, bordes sutiles y acentos neón.")
}

enum class ThemeModePreference(val label: String) {
    DARK("Oscuro"),
    LIGHT("Claro"),
    AUTO("Adaptativo")
}

enum class A11yStrictness(val label: String) {
    STANDARD("Estándar"),
    STRICT("Estricto WCAG")
}

enum class AgentRole(
    val title: String,
    val subtitle: String,
    val responsibility: String
) {
    ARCHITECT(
        title = "Arquitecto",
        subtitle = "Estructura & Flujos",
        responsibility = "Define la arquitectura semántica, secciones, rutas virtuales e interacciones JS."
    ),
    DESIGNER(
        title = "Diseñador UI/UX",
        subtitle = "Sistema Visual & Tokens",
        responsibility = "Diseña la paleta de colores, jerarquía tipográfica, espaciado y diseño responsivo."
    ),
    DEVELOPER(
        title = "Desarrollador Web",
        subtitle = "HTML5 + CSS3 + JS",
        responsibility = "Escribe el código completo funcional integrando componentes de tu biblioteca."
    ),
    QA_REVIEWER(
        title = "Revisor QA",
        subtitle = "Auditoría & Corrección",
        responsibility = "Verifica responsividad móvil, enlaces DOM/JS, accesibilidad y repara fallos."
    ),
    CRITIC_JUDGE(
        title = "Crítico Juez",
        subtitle = "Veredicto & Calidad",
        responsibility = "Evalúa diseño, experiencia de usuario y código final como juez imparcial; aprueba la obra o exige mejoras."
    )
}

enum class AgentStageStatus {
    WAITING,
    RUNNING,
    COMPLETED,
    FAILED
}

enum class ViewportMode(val label: String, val widthPx: Int?) {
    MOBILE("Móvil 375px", 375),
    TABLET("Tablet 768px", 768),
    DESKTOP("Full 100%", null)
}

enum class GenerationDetailMode(val label: String, val promptDirective: String) {
    NORMAL("Normal", "Equilibrio limpio entre velocidad, secciones claras e interactividad completa."),
    CONCISE("Conciso", "Diseño minimalista, directo al grano, código ligero y carga ultrarrápida."),
    DETAILED("Detallado", "Web rica y completa con microinteracciones, animaciones CSS fluidas, datos de ejemplo realistas y detalles avanzados.")
}

data class WebProject(
    val id: String = "",
    val title: String = "",
    val prompt: String = "",
    val category: String = ProjectCategory.LANDING.name,
    val architectureSummary: String = "",
    val designTokensSummary: String = "",
    val htmlCode: String = "",
    val cssCode: String = "",
    val jsCode: String = "",
    val qaReport: String = "",
    val qaPassed: Boolean = false,
    val criticVerdict: String = "",
    val criticScore: Int = 0,
    val criticReport: String = "",
    val createdAtMillis: Long = 0L,
    val updatedAtMillis: Long = 0L
) {
    fun parsedCategory(): ProjectCategory =
        enumValues<ProjectCategory>().firstOrNull { it.name == category } ?: ProjectCategory.LANDING
}

/**
 * De dónde viene una pieza de la biblioteca. Se persiste en Room (`library_items.source`)
 * para poder distinguir el catálogo del sistema de lo que escribe el usuario o la IA.
 */
enum class LibrarySource(val label: String) {
    CATALOG("Catálogo"),
    USER("Mío"),
    AI_GENERATED("Generado por IA");

    companion object {
        fun fromRaw(raw: String): LibrarySource =
            entries.firstOrNull { it.name == raw } ?: USER
    }
}

data class LibraryComponent(
    val id: String = "",
    val name: String = "",
    val category: String = LibraryCategory.HERO.name,
    val description: String = "",
    val htmlSnippet: String = "",
    val cssSnippet: String = "",
    val jsSnippet: String = "",
    val createdAtMillis: Long = 0L,
    val updatedAtMillis: Long = 0L,
    val starterTemplate: Boolean = false,
    val targetPlatform: ComponentTargetPlatform = ComponentTargetPlatform.WEB_AND_APK,
    val variantTag: String = "",
    val source: LibrarySource = LibrarySource.USER,
    val isFavorite: Boolean = false,
    val usageCount: Int = 0
) {
    /** Paleta aproximada extraída del CSS, para pintar las muestras de color de la tarjeta. */
    fun paletteColors(maxColors: Int = 5): List<String> {
        val found = HEX_COLOR_REGEX.findAll(cssSnippet)
            .map { it.value.lowercase() }
            .filter { it.length == 7 }
            .distinct()
            .take(maxColors)
            .toList()
        return found.ifEmpty { listOf("#141724", "#ff6b1a", "#38bdf8") }
    }

    /** Nº de líneas de código, se muestra como pista de complejidad. */
    fun codeLineCount(): Int {
        val jsLines = jsSnippet.lines().count { it.isNotBlank() }
        val htmlLines = htmlSnippet.lines().count { it.isNotBlank() }
        val cssLines = cssSnippet.lines().count { it.isNotBlank() }
        return htmlLines + cssLines + jsLines
    }

    companion object {
        private val HEX_COLOR_REGEX = Regex("#[0-9a-fA-F]{6}")
    }
    fun parsedCategory(): LibraryCategory =
        enumValues<LibraryCategory>().firstOrNull { it.name == category } ?: LibraryCategory.HERO

    fun toLayoutElement(): PredefinedLayoutElement = PredefinedLayoutElement(
        id = id.ifBlank { "lib_${name.hashCode()}" },
        type = parsedCategory().toLayoutBlockType(),
        title = name,
        subtitle = variantTag.ifBlank { parsedCategory().label },
        htmlSnippet = htmlSnippet,
        cssSnippet = cssSnippet,
        jsSnippet = jsSnippet
    )
}

data class AgentTeamSettings(
    val id: String = "default",
    val cssStrategy: String = CssStrategy.PURE_CSS.name,
    val defaultThemeMode: String = ThemeModePreference.DARK.name,
    val contentLanguage: String = "Español",
    val accessibilityStrictness: String = A11yStrictness.STRICT.name,
    val customArchitectRules: String = "",
    val customDesignerRules: String = "",
    val customDevRules: String = "",
    val customQaRules: String = "",
    val customCriticRules: String = "",
    val updatedAtMillis: Long = 0L
) {
    fun parsedCssStrategy(): CssStrategy =
        enumValues<CssStrategy>().firstOrNull { it.name == cssStrategy } ?: CssStrategy.PURE_CSS

    fun parsedThemeMode(): ThemeModePreference =
        enumValues<ThemeModePreference>().firstOrNull { it.name == defaultThemeMode } ?: ThemeModePreference.DARK

    fun parsedA11y(): A11yStrictness =
        enumValues<A11yStrictness>().firstOrNull { it.name == accessibilityStrictness } ?: A11yStrictness.STRICT
}

data class AgentStepProgress(
    val role: AgentRole,
    val status: AgentStageStatus = AgentStageStatus.WAITING,
    val summary: String = "",
    val durationMs: Long = 0L,
    val workloadProgress: Float = 0f,
    val taskTag: String = ""
) {
    fun effectiveTaskLabel(): String = when {
        taskTag.isNotBlank() -> taskTag
        status == AgentStageStatus.WAITING -> "En espera"
        status == AgentStageStatus.FAILED -> "Con error"
        status == AgentStageStatus.COMPLETED -> when (role) {
            AgentRole.ARCHITECT -> "Estructura lista"
            AgentRole.DESIGNER -> "Estilo UI listo"
            AgentRole.DEVELOPER -> "Código compilado"
            AgentRole.QA_REVIEWER -> "Validación QA OK"
            AgentRole.CRITIC_JUDGE -> "Veredicto listo"
        }
        else -> when (role) {
            AgentRole.ARCHITECT -> "Generando Estructura"
            AgentRole.DESIGNER -> "Diseñando UI/UX"
            AgentRole.DEVELOPER -> "Escribiendo Código"
            AgentRole.QA_REVIEWER -> "Validando QA"
            AgentRole.CRITIC_JUDGE -> "Evaluando Veredicto"
        }
    }
}

data class GeneratedWebBundle(
    val title: String = "",
    val prompt: String = "",
    val category: ProjectCategory = ProjectCategory.LANDING,
    val architectureSummary: String = "",
    val designTokensSummary: String = "",
    val htmlCode: String = "",
    val cssCode: String = "",
    val jsCode: String = "",
    val qaReport: String = "",
    val qaScore: Int = 0,
    val qaPassed: Boolean = false,
    val criticVerdict: String = "",
    val criticScore: Int = 0,
    val criticReport: String = "",
    val criticStrengths: List<String> = emptyList(),
    val criticCritiques: List<String> = emptyList()
)

data class AttachedFile(
    val id: String,
    val name: String,
    val mimeType: String,
    val textContent: String? = null,
    val imageBytes: ByteArray? = null
) {
    val isImage: Boolean get() = mimeType.startsWith("image/") || imageBytes != null
}

sealed interface PipelineState {
    data object Idle : PipelineState
    data class Running(
        val activeRole: AgentRole,
        val steps: List<AgentStepProgress>,
        val streamingPreview: String = ""
    ) : PipelineState
    data class Completed(
        val steps: List<AgentStepProgress>,
        val bundle: GeneratedWebBundle
    ) : PipelineState
    data class Error(
        val message: String,
        val steps: List<AgentStepProgress>
    ) : PipelineState
}

sealed interface StudioUiState<out T> {
    data object Loading : StudioUiState<Nothing>
    data class Success<T>(val data: T) : StudioUiState<T>
    data class Error(val message: String) : StudioUiState<Nothing>
}
