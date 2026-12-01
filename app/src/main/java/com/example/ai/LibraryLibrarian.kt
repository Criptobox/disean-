package com.example.ai

import com.example.model.LibraryCategory
import com.example.model.LibraryComponent
import kotlin.math.ln

/**
 * Un acierto del Bibliotecario: el componente, su puntuación normalizada (0..100),
 * el motivo legible por humanos y los términos que provocaron la coincidencia.
 */
data class LibraryMatch(
    val component: LibraryComponent,
    val score: Int,
    val reason: String,
    val matchedTerms: List<String> = emptyList()
)

/**
 * LibraryLibrarian — agente de búsqueda de diseños de TallerUI.
 *
 * No llama a ningún modelo: construye un índice BM25 en memoria sobre la biblioteca
 * (300 piezas: arranque + Premium + estilos) y devuelve el top-K con una explicación.
 * Con ese resultado el pipeline puede rellenar `attachedComponents` sin que el usuario
 * tenga que adjuntar nada a mano.
 *
 * Coste: 0 tokens y <5 ms para 240 documentos. Si más adelante se quiere afinar la
 * semántica ("panel de control" ≈ "dashboard"), basta con añadir un segundo paso de
 * reranking con Gemini sobre los 12 candidatos que devuelve [search].
 */
object LibraryLibrarian {

    /** Palabras que aparecen en casi todos los briefs y no discriminan nada. */
    private val STOPWORDS: Set<String> = setOf(
        "con", "para", "los", "las", "del", "que", "una", "uno", "unos", "unas", "por", "mis", "sus",
        "tus", "mas", "muy", "sin", "sobre", "entre", "cuando", "donde", "como", "este", "esta", "estos",
        "estas", "ese", "esa", "esos", "esas", "algo", "algun", "alguna", "todo", "toda", "todos", "todas",
        "quiero", "necesito", "hacer", "hazme", "crear", "crea", "genera", "generar", "pagina", "sitio",
        "web", "app", "proyecto", "aplicacion", "and", "the", "for", "with", "from", "that", "this"
    )

    private const val K1 = 1.4
    private const val B = 0.75
    private const val DEFAULT_LIMIT = 8
    private const val MIN_SCORE_TO_INCLUDE = 12.0

    /** Palabras del brief que implican una categoría concreta. */
    private val CATEGORY_HINTS: Map<LibraryCategory, List<String>> = mapOf(
        LibraryCategory.TYPOGRAPHY to listOf("tipografia", "tipografía", "titular", "headline", "texto", "cita", "quote", "cifra", "numero", "número"),
        LibraryCategory.LOGIN to listOf("login", "acceso", "sesion", "sesión", "auth", "registro", "contrasena", "contraseña", "otp", "2fa", "pin", "huella", "biometrico", "biométrico", "sso", "qr"),
        LibraryCategory.BUTTONS to listOf("boton", "botón", "botones", "cta", "accion", "acción", "fab"),
        LibraryCategory.BOTTOM_BARS to listOf("barra inferior", "bottom", "dock", "tab bar", "pie de pagina", "pie", "carrito", "navegacion inferior"),
        LibraryCategory.AVATARS to listOf("avatar", "avatares", "perfil", "usuario", "equipo", "autor", "miembro"),
        LibraryCategory.CARDS to listOf("tarjeta", "tarjetas", "card", "precio", "precios", "pricing", "plan", "planes", "testimonio", "reseña", "producto", "productos", "cupon", "cupón", "tienda", "ecommerce", "blog", "articulo", "artículo", "proyecto", "proyectos"),
        LibraryCategory.HERO to listOf("hero", "portada", "cabecera", "landing", "inicio", "impacto", "descarga", "video", "vídeo", "portafolio", "portfolio"),
        LibraryCategory.NAVIGATION to listOf("nav", "navegacion", "navegación", "menu", "menú", "tabs", "pestañas", "sidebar", "migas", "breadcrumb", "buscador", "stepper", "filtros"),
        LibraryCategory.FORMS to listOf("formulario", "form", "input", "campo", "campos", "contacto", "checkout", "pago", "suscripcion", "suscripción", "newsletter", "direccion", "dirección", "slider", "rango", "rating", "estrellas"),
        LibraryCategory.LAYOUT to listOf("layout", "grid", "bento", "seccion", "sección", "secciones", "estructura", "faq", "timeline", "galeria", "galería", "comparativa", "masonry", "columnas", "portafolio", "portfolio", "casos", "proyectos"),
        LibraryCategory.DASHBOARD to listOf("dashboard", "panel", "metricas", "métricas", "kpi", "grafico", "gráfico", "grafica", "tabla", "analitica", "analítica", "embudo", "funnel", "heatmap", "balance", "alertas"),
        LibraryCategory.WIDGET_JS to listOf("modal", "toast", "widget", "alerta", "timer", "cuenta atras", "cuenta atrás", "carrusel", "snackbar", "loader", "skeleton", "popover", "onboarding", "confirmacion", "confirmación")
    )

    private data class Indexed(
        val component: LibraryComponent,
        val termFrequency: Map<String, Int>,
        val length: Int
    )

    @Volatile
    private var index: List<Indexed> = emptyList()

    @Volatile
    private var documentFrequency: Map<String, Int> = emptyMap()

    @Volatile
    private var averageLength: Double = 1.0

    @Volatile
    private var indexedIds: List<String> = emptyList()

    /** Normaliza, quita acentos y parte en tokens de 3+ caracteres. */
    private fun tokenize(text: String): List<String> = text.lowercase()
        .replace('á', 'a').replace('é', 'e').replace('í', 'i').replace('ó', 'o').replace('ú', 'u')
        .replace('ñ', 'n').replace('ü', 'u')
        .split(Regex("[^a-z0-9]+"))
        .filter { it.length > 2 && it !in STOPWORDS }

    /**
     * Reconstruye el índice si la biblioteca cambió. Es barato: 240 documentos con
     * ~30 tokens cada uno, así que se puede llamar en cada emisión de la BD.
     */
    @Synchronized
    fun rebuildIfNeeded(components: List<LibraryComponent>) {
        val ids = components.map { it.id }
        if (ids == indexedIds) return

        val docs = components.map { component ->
            val weighted = buildString {
                append(component.name).append(' ').append(component.name).append(' ')
                append(component.parsedCategory().label).append(' ')
                append(component.variantTag).append(' ')
                append(component.description)
            }
            val tokens = tokenize(weighted)
            Indexed(
                component = component,
                termFrequency = tokens.groupingBy { it }.eachCount(),
                length = tokens.size
            )
        }

        val df = mutableMapOf<String, Int>()
        docs.forEach { doc ->
            doc.termFrequency.keys.forEach { term -> df[term] = (df[term] ?: 0) + 1 }
        }

        index = docs
        documentFrequency = df
        averageLength = if (docs.isEmpty()) 1.0 else docs.sumOf { it.length }.toDouble() / docs.size
        indexedIds = ids
    }

    private fun idf(term: String): Double {
        val n = index.size.toDouble()
        val df = (documentFrequency[term] ?: 0).toDouble()
        return ln(1.0 + (n - df + 0.5) / (df + 0.5))
    }

    /**
     * Busca en la biblioteca y devuelve los mejores [limit] diseños con su motivo.
     * Pensado para recibir el brief del usuario o la guía del Arquitecto.
     */
    fun search(
        brief: String,
        limit: Int = DEFAULT_LIMIT,
        maxPerCategory: Int = 2
    ): List<LibraryMatch> {
        if (index.isEmpty() || brief.isBlank()) return emptyList()

        val queryTokens = tokenize(brief).distinct().take(24)
        val normalizedBrief = brief.lowercase()
            .replace('á', 'a').replace('é', 'e').replace('í', 'i').replace('ó', 'o').replace('ú', 'u')

        // 1) categorías que "entienden" el brief
        val categoryBoosts = mutableMapOf<LibraryCategory, MutableList<String>>()
        CATEGORY_HINTS.forEach { (category, words) ->
            words.forEach { word ->
                if (normalizedBrief.contains(word)) {
                    categoryBoosts.getOrPut(category) { mutableListOf() }.add(word)
                }
            }
        }
        val prefersApk = Regex("\\b(apk|android|movil|móvil|celular)\\b").containsMatchIn(normalizedBrief)
        val prefersWeb = Regex("\\b(web|landing|pagina|página|sitio|desktop)\\b").containsMatchIn(normalizedBrief)

        val scored = index.mapNotNull { doc ->
            val component = doc.component
            var score = 0.0
            val reasons = mutableListOf<String>()
            val matched = mutableListOf<String>()

            // BM25 sobre nombre + categoría + variante + descripción
            queryTokens.forEach { term ->
                val tf = doc.termFrequency[term] ?: return@forEach
                val numerator = tf * (K1 + 1)
                val denominator = tf + K1 * (1 - B + B * (doc.length / averageLength))
                score += idf(term) * (numerator / denominator)
                matched.add(term)
            }

            // Señal estructural: la categoría responde al brief
            categoryBoosts[component.parsedCategory()]?.let { hits ->
                score += 6.5 * hits.size
                reasons.add("la categoría ${component.parsedCategory().label} cubre «${hits.first()}»")
            }

            if (matched.isNotEmpty()) {
                val nameHit = matched.firstOrNull { component.name.lowercase().contains(it) }
                if (nameHit != null) {
                    score += 4.0
                    reasons.add(0, "el nombre menciona «$nameHit»")
                } else {
                    reasons.add("la descripción encaja con «${matched.first()}»")
                }
            }

            if (prefersApk && component.targetPlatform == com.example.model.ComponentTargetPlatform.APK) {
                score += 2.0
                reasons.add("pensado para APK")
            }
            if (prefersWeb && component.targetPlatform == com.example.model.ComponentTargetPlatform.WEB_AND_APK) {
                score += 1.5
                reasons.add("sirve en web y APK")
            }
            if (component.jsSnippet.isNotBlank()) score += 0.4
            score += (component.usageCount.coerceAtMost(10)) * 0.25
            if (component.isFavorite) score += 0.5

            if (score < MIN_SCORE_TO_INCLUDE) null
            else Triple(component, score, reasons.distinct().take(2) to matched.distinct())
        }.sortedByDescending { it.second }

        // 2) diversidad: máx. N piezas por categoría para que el brief quede cubierto
        val perCategory = mutableMapOf<LibraryCategory, Int>()
        val picked = scored.filter { (component, _, _) ->
            val category = component.parsedCategory()
            val count = (perCategory[category] ?: 0) + 1
            perCategory[category] = count
            count <= maxPerCategory
        }.take(limit)

        // 3) si el brief era muy específico (p. ej. solo un dashboard) y sobró hueco, se rellena
        //    primero con categorías que aún no aparecían (así una landing no acaba con 6 "forms")
        //    y solo después con el resto por relevancia.
        val filled = if (picked.size < limit) {
            val pickedIds = picked.map { it.first.id }.toMutableSet()
            val represented = picked.map { it.first.parsedCategory() }.toMutableSet()
            val rest = scored.filterNot { it.first.id in pickedIds }

            val newCategories = rest.filter { it.first.parsedCategory() !in represented }
                .distinctBy { it.first.parsedCategory() }
            newCategories.forEach { pickedIds.add(it.first.id) }

            val repeated = rest.filterNot { it.first.id in pickedIds }
            val fillers = (newCategories + repeated).take(limit - picked.size)
            picked + fillers
        } else {
            picked
        }

        if (filled.isEmpty()) return emptyList()

        val best = filled.first().second
        return filled.map { (component, raw, extra) ->
            val (reasons, matchedTerms) = extra
            LibraryMatch(
                component = component,
                score = (50 + 48 * (raw / best)).toInt().coerceIn(48, 98),
                reason = reasons.joinToString(" · ").ifBlank {
                    "coincide con el brief del proyecto"
                },
                matchedTerms = matchedTerms
            )
        }
    }

    /** Atajo: solo los componentes, para pasarlos directos a `attachedComponents`. */
    fun pickComponents(
        brief: String,
        limit: Int = 5,
        library: List<LibraryComponent>
    ): List<LibraryComponent> {
        rebuildIfNeeded(library)
        return search(brief, limit = limit).map { it.component }
    }
}
