package com.example.ai

import com.example.model.GenerationDetailMode
import com.example.model.LibraryCategory
import com.example.model.ProjectCategory

/**
 * Una «skill»: una directiva de oficio que se inyecta en el prompt del Diseñador
 * (y en el del Crítico para que la sepa evaluar).
 *
 * Por qué existen: un modelo genérico escribe CSS correcto y diseño mediocre. Las
 * skills no le dicen «hazlo bonito» — eso no funciona —, le dan **reglas medibles**:
 * «máximo dos familias tipográficas», «contraste ≥ 4,5:1 en texto normal», «el cristal
 * necesita fondo detrás o no se ve el desenfoque». Son las que de verdad mueven la
 * aguja en piezas generadas por IA.
 *
 * Cada skill declara cuándo aplica (`appliesTo`) para no inflar el prompt: con las 15
 * activas siempre, el prompt crecería y el modelo empezaría a ignorarlas. Se activan
 * entre 3 y 6 por proyecto.
 */
data class DesignSkill(
    val id: String,
    val name: String,
    /** Una línea: qué problema resuelve. Se muestra en la UI. */
    val summary: String,
    /** La directiva real que entra en el prompt. Concreta y accionable. */
    val directive: String,
    /** Categorías de proyecto donde se activa sola. Vacío = cualquiera. */
    val appliesTo: Set<ProjectCategory> = emptySet(),
    /** Estilos o etiquetas de biblioteca que la activan (p. ej. "Glass"). */
    val triggers: Set<String> = emptySet(),
    /** Solo en modo detallado/ultra, donde hay presupuesto de tokens. */
    val advancedOnly: Boolean = false,
    /** Peso: las primeras ocupan sitio antes si hay que recortar. */
    val priority: Int = 50
)

/**
 * Catálogo de skills. Escritas para que un modelo las pueda *cumplir o incumplir*,
 * no para que suenen bien.
 */
object DesignSkillsCatalog {

    val all: List<DesignSkill> = listOf(

        DesignSkill(
            id = "type_hierarchy",
            name = "Jerarquía tipográfica",
            summary = "Tres tamaños, dos familias como máximo, escala clara.",
            directive = "TIPOGRAFÍA: usa como máximo DOS familias (una para titulares, una para texto). " +
                "Define una escala de tres o cuatro tamaños y respétala en toda la página: " +
                "titular 2–2,5× el cuerpo, subtítulo 1,25×, cuerpo 16–17 px, apoyo 13–14 px. " +
                "No uses más de dos pesos. Altura de línea 1,15–1,25 en titulares y 1,5–1,65 en cuerpo. " +
                "Ancho de línea del cuerpo entre 60 y 75 caracteres.",
            priority = 100
        ),

        DesignSkill(
            id = "contrast_aa",
            name = "Contraste accesible",
            summary = "Texto legible de verdad: 4,5:1 mínimo.",
            directive = "CONTRASTE: el texto normal debe llegar a 4,5:1 contra su fondo y el texto grande " +
                "(≥24 px o ≥19 px en negrita) a 3:1. El texto secundario NO puede ser gris claro sobre gris: " +
                "si el fondo es oscuro usa #A8B0C0 o más claro; si es claro, #5A6070 o más oscuro. " +
                "Nunca texto naranja sobre blanco para párrafos. Los bordes decorativos no necesitan 4,5:1, " +
                "pero los de un input sí (3:1).",
            priority = 95
        ),

        DesignSkill(
            id = "mobile_first",
            name = "Móvil primero",
            summary = "375 px sin desbordes; luego crece.",
            directive = "RESPONSIVE: parte de 375 px de ancho. Ningún elemento puede provocar scroll horizontal: " +
                "usa max-width:100%, flex-wrap, minmax() y grid con auto-fit. Zonas táctiles de al menos 44×44 px " +
                "con 8 px de separación. Tipografía fluida con clamp() en titulares. " +
                "Las tablas se convierten en tarjetas por debajo de 640 px, no se dejan desbordar.",
            priority = 100
        ),

        DesignSkill(
            id = "glass_real",
            name = "Cristal que no parece plástico",
            summary = "backdrop-filter + borde especular + fondo detrás.",
            directive = "CRISTAL: usa backdrop-filter: blur(14–20px) saturate(150–180%) además de un fondo " +
                "semitransparente (rgba blanco 8–14 % o negro 30–40 %). Añade el filo con " +
                "box-shadow: inset 0 1px 0 rgba(255,255,255,.45). NUNCA pongas cristal sobre un fondo liso: " +
                "sin algo detrás (degradado, formas, imagen) el desenfoque no se ve y queda un rectángulo gris. " +
                "Cuida el texto encima: el desenfoque cambia el contraste, así que sube el peso o añade sombra suave.",
            triggers = setOf("Glass", "glass", "cristal"),
            priority = 90
        ),

        DesignSkill(
            id = "spacing_rhythm",
            name = "Ritmo de espaciado",
            summary = "Escala de 4/8 px; el aire es parte del diseño.",
            directive = "ESPACIADO: elige una escala (4, 8, 12, 16, 24, 32, 48, 64, 96) y usa SOLO esos valores. " +
                "Secciones separadas por 64–96 px en escritorio y 40–56 en móvil. Entre un titular y su párrafo, " +
                "8–12 px; entre bloques hermanos, 24–32 px. El interior de una tarjeta, 16–24 px. " +
                "Si dos elementos están a menos de 8 px, o van pegados a propósito o sobra uno.",
            priority = 85
        ),

        DesignSkill(
            id = "micro_interactions",
            name = "Microinteracciones con freno",
            summary = "Transiciones de 140–240 ms, sin excepciones raras.",
            directive = "MOVIMIENTO: transiciones de 140–240 ms con cubic-bezier(.2,.8,.2,1) para hover y " +
                "cambios de estado; 40–80 ms para feedback inmediato (pulsación). Anima solo transform y opacity " +
                "(no width/height/top). Todo hover debe tener su equivalente táctil (:active). " +
                "Envuelve las animaciones en @media (prefers-reduced-motion: reduce) y desactívalas ahí.",
            priority = 80
        ),

        DesignSkill(
            id = "states_complete",
            name = "Estados completos",
            summary = "Vacío, cargando, error y éxito: siempre los cuatro.",
            directive = "ESTADOS: cada componente con datos tiene cuatro estados implementados, no solo el feliz: " +
                "vacío (con explicación y acción), cargando (skeleton o spinner, nunca un hueco en blanco), " +
                "error (qué pasó y cómo reintentar) y éxito. Los botones tienen hover, active, focus-visible y " +
                "disabled visibles. focus-visible con outline de 2 px y offset de 2 px, nunca outline:none sin sustituto.",
            priority = 90
        ),

        DesignSkill(
            id = "color_system",
            name = "Sistema de color cerrado",
            summary = "Una base, un acento, y el acento se usa poco.",
            directive = "COLOR: define de 5 a 8 variables CSS. Un color de acento que ocupe como máximo el 10 % de " +
                "la superficie: si todo es naranja, nada destaca. Usa el acento para la acción principal y el foco. " +
                "Los grises deben tener la misma temperatura (todos cálidos o todos fríos), no mezcles. " +
                "Para estados usa semántica fija: éxito verde, aviso ámbar, error rojo, información azul.",
            priority = 85
        ),

        DesignSkill(
            id = "depth_layers",
            name = "Profundidad con criterio",
            summary = "Sombras en dos capas, no una mancha difusa.",
            directive = "PROFUNDIDAD: cada elevación usa dos sombras — una corta y definida (0 1px 2px rgba(0,0,0,.16)) " +
                "y otra larga y suave (0 12px 32px rgba(0,0,0,.12)). Usa como máximo tres niveles de elevación " +
                "en toda la página. Sobre fondo oscuro las sombras casi no se ven: ahí la profundidad se consigue " +
                "con un borde superior claro (inset 0 1px 0) o con diferencia de luminosidad del fondo.",
            priority = 75
        ),

        DesignSkill(
            id = "copy_real",
            name = "Contenido creíble",
            summary = "Nada de lorem ipsum ni «Título 1».",
            directive = "TEXTOS: escribe contenido real y específico del tema, en el idioma configurado. " +
                "Prohibido lorem ipsum, «Título», «Texto de ejemplo», «Botón 1». Nombres propios, cifras concretas " +
                "y verbos en las llamadas a la acción («Reservar mesa», no «Enviar»). Los precios llevan moneda y " +
                "formato local. Los textos de relleno se detectan a simple vista y hunden la percepción de calidad.",
            priority = 100
        ),

        DesignSkill(
            id = "a11y_base",
            name = "Base de accesibilidad",
            summary = "alt, labels, landmarks y orden de lectura.",
            directive = "ACCESIBILIDAD: un solo <h1> por página y jerarquía de encabezados sin saltos. " +
                "Todo <img> con alt (vacío solo si es decorativa). Todo input con <label> asociado (for/id), " +
                "nunca solo placeholder. Landmarks: header, nav, main, footer. Los iconos que son botones llevan " +
                "aria-label. El orden del DOM debe coincidir con el orden visual.",
            priority = 80
        ),

        DesignSkill(
            id = "data_density",
            name = "Densidad de datos",
            summary = "Tablas y paneles que aguantan cifras reales.",
            directive = "DATOS: en tablas, alinea números a la derecha y texto a la izquierda; usa cifras tabulares " +
                "(font-variant-numeric: tabular-nums) para que las columnas no bailen. Cabecera de tabla fija al " +
                "hacer scroll si hay muchas filas. Los gráficos deben tener eje o referencia, no solo la forma. " +
                "Los valores negativos, en rojo, y los positivos, en verde, con el signo siempre visible.",
            appliesTo = setOf(ProjectCategory.DASHBOARD, ProjectCategory.TOOL, ProjectCategory.ECOMMERCE),
            priority = 70
        ),

        DesignSkill(
            id = "conversion_path",
            name = "Camino a la conversión",
            summary = "Una acción principal por pantalla, sin competencia.",
            directive = "CONVERSIÓN: una sola acción principal por pantalla, con el mayor peso visual. " +
                "La CTA se repite al menos dos veces en páginas largas (arriba y al final), nunca dos CTA distintas " +
                "compitiendo en el mismo bloque. Añade prueba social cerca de la decisión (cifra, testimonio, sello), " +
                "no en un pie lejano. Los formularios piden lo mínimo: cada campo extra cuesta envíos.",
            appliesTo = setOf(ProjectCategory.LANDING, ProjectCategory.ECOMMERCE, ProjectCategory.PORTFOLIO),
            priority = 90
        ),

        DesignSkill(
            id = "empty_polish",
            name = "Pulido del vacío y el borde",
            summary = "Lo primero y lo último pesan más que el centro.",
            directive = "PULIDO: cuida los extremos. Nada de elementos pegados al borde del viewport: mínimo 16 px " +
                "en móvil, 24–32 en escritorio. Las listas vacías explican para qué sirve el espacio. " +
                "Los números grandes llevan separador de miles. Las fechas y horas, con formato local y coherente. " +
                "Revisa que no queden enlaces href=\"#\" en acciones que deberían hacer algo.",
            priority = 75
        ),

        DesignSkill(
            id = "perf_budget",
            name = "Presupuesto de rendimiento",
            summary = "Sin librerías externas; animaciones que no cuestan.",
            directive = "RENDIMIENTO: cero dependencias externas (ni CDN, ni fuentes remotas, ni frameworks). " +
                "Usa fuentes del sistema con una pila bien elegida. Evita animar propiedades que fuerzan layout. " +
                "Nada de filter o backdrop-filter sobre áreas enormes o en elementos que se muevan: cuesta GPU y " +
                "en móvil se nota. Las imágenes, como máximo 2 y con width/height declarados.",
            advancedOnly = true,
            priority = 60
        )
    )

    val byId: Map<String, DesignSkill> = all.associateBy { it.id }

    /**
     * Elige qué skills entran en este proyecto.
     *
     * Reglas:
     *  - Solo las que aplican por categoría o por disparador (no se manda el catálogo entero).
     *  - Las avanzadas solo en modo detallado o superior: en modo rápido el prompt ya es
     *    largo y meter 15 directivas hace que el modelo ignore la mitad.
     *  - Tope de 6, ordenadas por prioridad. Más de seis directivas seguidas se diluyen.
     */
    fun selectFor(
        category: ProjectCategory,
        detailMode: GenerationDetailMode,
        libraryTags: Set<String> = emptySet(),
        maxSkills: Int = 6
    ): List<DesignSkill> {
        val permitidas = all.filter { skill ->
            val porCategoria = skill.appliesTo.isEmpty() || category in skill.appliesTo
            val porEstilo = skill.triggers.isEmpty() || skill.triggers.any { libraryTags.contains(it) }
            val porDetalle = !skill.advancedOnly || detailMode != GenerationDetailMode.CONCISE
            porCategoria && porEstilo && porDetalle
        }
        return permitidas.sortedByDescending { it.priority }.take(maxSkills)
    }

    /**
     * Bloque de texto que se inyecta en el prompt. Devuelve vacío si no hay skills,
     * para que el prompt no lleve un encabezado huérfano.
     */
    fun buildPromptBlock(skills: List<DesignSkill>): String {
        if (skills.isEmpty()) return ""
        return buildString {
            appendLine("REGLAS DE OFICIO OBLIGATORIAS (el Crítico Juez comprobará en el código que se cumplen):")
            skills.forEachIndexed { index, skill ->
                appendLine("${index + 1}. ${skill.name} — ${skill.directive}")
            }
        }.trim()
    }

    /** Etiquetas de estilo de las piezas adjuntas, para activar skills por disparador. */
    fun styleTagsOf(variantTags: Collection<String>): Set<String> =
        variantTags.mapNotNull { tag ->
            all.firstOrNull { skill -> skill.triggers.any { t -> tag.contains(t, ignoreCase = true) } }
                ?.triggers?.firstOrNull { t -> tag.contains(t, ignoreCase = true) }
        }.toSet()

    /** Para la pantalla de Agentes: qué skills se van a usar con la config actual. */
    fun previewFor(category: ProjectCategory, detailMode: GenerationDetailMode): List<DesignSkill> =
        selectFor(category, detailMode)
}
