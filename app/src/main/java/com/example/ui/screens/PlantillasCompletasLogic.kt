package com.example.ui.screens



import com.example.model.LibraryComponent



// Plantillas completas: proyectos enteros armados con piezas reales de la

// biblioteca (designs.json / templates.json). Logica pura, sin Android, para

// poder probarla con unit tests.



enum class ProjectTemplate(val label: String, val short: String, val keywords: List<String>, val greeting: String, val heroTitle: String, val heroValue: String, val heroSub: String, val actions: List<String>, val products: List<String>, val prices: List<String>, val categories: List<String>) {

 BANCO("Banco / Finanzas", "Banco", listOf("banco", "finanza", "saldo", "tarjeta", "pago"), "Hola, Valen", "Saldo disponible", "\$ 248.500", "Cuenta corriente ····4821", listOf("Transferir", "Pagar", "Recargar", "Más"), listOf("Tarjeta de crédito", "Préstamo personal", "Caja de ahorro", "Seguro de hogar"), listOf("Sin costo", "Desde 12,9%", "0,4% mensual", "\$ 3.990/mes"), listOf("Cuentas", "Tarjetas", "Créditos", "Seguros")),

 TIENDA("Tienda", "Tienda", listOf("tienda", "producto", "oferta", "compra", "carrito"), "Hola, Valen", "Oferta de la semana", "Hasta 40% off", "Envío gratis desde \$ 20.000", listOf("Ofertas", "Pedidos", "Cupones", "Más"), listOf("Zapatillas urbanas", "Mochila de cuero", "Reloj clásico", "Audífonos pro"), listOf("\$ 59.990", "\$ 42.990", "\$ 89.990", "\$ 34.990"), listOf("Nuevo", "Ropa", "Calzado", "Accesorios")),

 SALUD("Salud", "Salud", listOf("salud", "cita", "medico", "clinica", "bienestar"), "Hola, Valen", "Próxima cita", "Dra. Rojas · 10:30", "Control general, mañana", listOf("Reservar", "Recetas", "Exámenes", "Más"), listOf("Control general", "Dental", "Kinesiología", "Nutrición"), listOf("\$ 15.000", "\$ 25.000", "\$ 20.000", "\$ 18.000"), listOf("Citas", "Especialistas", "Farmacia", "Planes")),

 MUSICA("Música", "Música", listOf("musica", "playlist", "album", "reproductor"), "Hola, Valen", "Tu mezcla diaria", "42 canciones", "Hecha para ti, hoy", listOf("Playlists", "Radio", "Descargas", "Más"), listOf("Lo-fi para estudiar", "Rock clásico", "Jazz de noche", "Pop latino"), listOf("32 temas", "48 temas", "26 temas", "40 temas"), listOf("Para ti", "Géneros", "Artistas", "Álbumes")),

 COMIDA("Comida", "Comida", listOf("comida", "restaurante", "delivery", "menu", "pedido"), "Hola, Valen", "Envío gratis hoy", "En tu zona", "Pide en menos de 30 min", listOf("Pedir", "Cupones", "Favoritos", "Más"), listOf("Burger clásica", "Sushi 24 piezas", "Pizza familiar", "Ensalada fresca"), listOf("\$ 8.990", "\$ 14.990", "\$ 12.990", "\$ 7.490"), listOf("Todo", "Burgers", "Sushi", "Pizza"))

}



enum class ProjectPage(val label: String) { INICIO("Inicio"), EXPLORAR("Explorar"), DETALLE("Detalle"), PERFIL("Perfil"), AJUSTES("Ajustes"), LOGIN("Login") }



enum class ProjectStyle(val label: String) { CREMA("Crema"), CRISTAL("Cristal · Glass"), SUAVE3D("3D suave"), NEON("Neón oscuro"), EDITORIAL("Editorial"), BRUTALISTA("Brutalista") }



enum class ProjectPalette(val label: String, val accent: String, val accent2: String) {

 CORAL("Coral cálido", "#FF6B4A", "#FFB347"), SALVIA("Salvia", "#7FA98C", "#C4D8B8"), OCEANO("Océano", "#1F7FB8", "#39C2D7"), UVA("Uva", "#7B4FA6", "#C86DD7"), CIELO("Cielo", "#2E9CCA", "#7ED3E8"), ROSA("Rosa", "#E85D8A", "#F6A8BE"), ORO("Oro", "#C99700", "#E8C547"), GRAFITO("Grafito", "#3A3A3C", "#8E8E93")

}



enum class ProjectTypography(val label: String, val cssFamily: String) {

 REDONDA("Redonda", "ui-rounded, system-ui, sans-serif"), CLASICA("Clásica", "Georgia, serif"), CONDENSADA("Condensada", "Arial Narrow, system-ui, sans-serif"), MONO("Mono", "ui-monospace, monospace")

}



enum class ProjectCorners(val label: String, val radiusDp: Int) { SUAVES("Suaves", 18), PASTILLA("Pastilla", 32), RECTAS("Rectas", 2) }



enum class PartSlot(val label: String) { TARJETA("Tarjeta principal"), FILA("Fila"), BARRA("Barra inferior") }



data class PartChoice(val slot: PartSlot, val designId: String, val title: String)



data class ProjectState(

 val template: ProjectTemplate = ProjectTemplate.BANCO,

 val style: ProjectStyle = ProjectStyle.CREMA,

 val palette: ProjectPalette = ProjectPalette.SALVIA,

 val typography: ProjectTypography = ProjectTypography.REDONDA,

 val corners: ProjectCorners = ProjectCorners.SUAVES,

 val pages: Set<ProjectPage> = setOf(ProjectPage.INICIO, ProjectPage.EXPLORAR, ProjectPage.PERFIL),

 val currentPage: ProjectPage = ProjectPage.INICIO,

 val parts: Map<PartSlot, PartChoice> = emptyMap()

) {

 fun missingPages(): List<ProjectPage> = ProjectPage.entries.filter { it !in pages }

 fun isComplete(): Boolean = missingPages().isEmpty()

 fun progressLabel(): String = if (isComplete()) "App completa" else "${pages.size} de ${ProjectPage.entries.size} · falta: ${missingPages().joinToString(", ") { it.label }}"

 fun withPage(page: ProjectPage): ProjectState = copy(pages = pages + page, currentPage = page)

 fun withPart(choice: PartChoice): ProjectState = copy(parts = parts + (choice.slot to choice))

 fun partTitle(slot: PartSlot): String? = parts[slot]?.title

}



data class ProjectTokens(

 val background: String, val background2: String, val card: String, val cardAlpha: Float,

 val ink: String, val muted: String, val border: String, val borderWidthDp: Int,

 val radiusDp: Int, val shadowDp: Int, val hardShadow: Boolean, val accent: String, val accent2: String, val dark: Boolean

)



fun projectTokens(style: ProjectStyle, palette: ProjectPalette, corners: ProjectCorners): ProjectTokens {

 val baseRadius = corners.radiusDp

 return when (style) {

  ProjectStyle.CREMA -> ProjectTokens("#FFF6E9", "#FFEEDD", "#FFFFFF", 1f, "#2B2118", "#8A7A68", "#F0DFC8", 1, baseRadius, 4, false, palette.accent, palette.accent2, false)

  ProjectStyle.CRISTAL -> ProjectTokens("#DCEEFF", "#FFE3F1", "#FFFFFF", 0.55f, "#22303C", "#5E7484", "#FFFFFF", 1, maxOf(baseRadius, 20), 10, false, palette.accent, palette.accent2, false)

  ProjectStyle.SUAVE3D -> ProjectTokens("#F3EFE8", "#E8E2D6", "#FFFFFF", 1f, "#2B2620", "#8A8174", "#FFFFFF", 0, maxOf(baseRadius, 22), 16, false, palette.accent, palette.accent2, false)

  ProjectStyle.NEON -> ProjectTokens("#0B0F1A", "#141B30", "#151C2E", 1f, "#F2F6FF", "#93A4C4", palette.accent, 1, baseRadius, 12, false, palette.accent, palette.accent2, true)

  ProjectStyle.EDITORIAL -> ProjectTokens("#FBF8F1", "#F3EDE0", "#FFFDF7", 1f, "#1C1A17", "#6E675C", "#1C1A17", 1, minOf(baseRadius, 6), 0, false, palette.accent, palette.accent2, false)

  ProjectStyle.BRUTALISTA -> ProjectTokens("#FFF3D6", "#FFE8A8", "#FFFFFF", 1f, "#111111", "#444444", "#111111", 2, 0, 0, true, palette.accent, palette.accent2, false)

 }

}



data class SavedProject(val name: String, val state: ProjectState)



fun autoProjectName(state: ProjectState, existing: List<SavedProject>): String {

 val base = "${state.template.short} ${state.style.label.substringBefore(" ·")}"

 var n = 1

 while (existing.any { it.name == "$base $n" }) n++

 return "$base $n"

}



private fun esc(s: String): String = s.replace("%", "%25").replace("|", "%7C").replace(";", "%3B").replace(",", "%2C").replace("\n", "%0A")

private fun unesc(s: String): String = s.replace("%0A", "\n").replace("%2C", ",").replace("%3B", ";").replace("%7C", "|").replace("%25", "%")



fun serializeSavedProject(saved: SavedProject): String {

 val s = saved.state

 val parts = s.parts.values.joinToString(";") { "${it.slot.name},${esc(it.designId)},${esc(it.title)}" }

 return listOf(esc(saved.name), s.template.name, s.style.name, s.palette.name, s.typography.name, s.corners.name, s.pages.joinToString(",") { it.name }, s.currentPage.name, parts).joinToString("|")

}



fun deserializeSavedProject(raw: String): SavedProject? {

 val f = raw.split("|")

 if (f.size < 9) return null

 return runCatching {

  val pages = f[6].split(",").filter { it.isNotBlank() }.map { ProjectPage.valueOf(it) }.toSet()

  val parts = f[8].split(";").filter { it.isNotBlank() }.map { p ->

   val c = p.split(",")

   val slot = PartSlot.valueOf(c[0])

   slot to PartChoice(slot, unesc(c.getOrElse(1) { "" }), unesc(c.getOrElse(2) { "" }))

  }.toMap()

  SavedProject(unesc(f[0]), ProjectState(ProjectTemplate.valueOf(f[1]), ProjectStyle.valueOf(f[2]), ProjectPalette.valueOf(f[3]), ProjectTypography.valueOf(f[4]), ProjectCorners.valueOf(f[5]), pages, ProjectPage.valueOf(f[7]), parts))

 }.getOrNull()

}



fun serializeSavedProjects(list: List<SavedProject>): String = list.joinToString("\n") { serializeSavedProject(it) }

fun deserializeSavedProjects(raw: String?): List<SavedProject> = raw.orEmpty().lines().mapNotNull { deserializeSavedProject(it.trim()) }



// Piezas reales de la biblioteca para cada ranura reemplazable.

fun alternativesFor(slot: PartSlot, components: List<LibraryComponent>): List<LibraryComponent> {

 val wanted = when (slot) {

  PartSlot.TARJETA -> listOf("CARDS", "HERO", "STATS")

  PartSlot.FILA -> listOf("LISTS", "PRODUCT_CARDS", "PRICING")

  PartSlot.BARRA -> listOf("BOTTOM_BARS", "NAVIGATION")

 }

 val labels = when (slot) {

  PartSlot.TARJETA -> listOf("saldo", "oferta", "ventas", "tarjeta", "hero", "panel")

  PartSlot.FILA -> listOf("compra", "pago", "fila", "lista", "pedido")

  PartSlot.BARRA -> listOf("esencial", "flotante", "isla", "barra", "nav")

 }

 fun score(c: LibraryComponent): Int {

  val hay = (c.name + " " + c.description).lowercase()

  return labels.count { hay.contains(it) } * 2 + if (c.category in wanted) 3 else 0

 }

 val ranked = components.filter { it.category in wanted }.sortedByDescending { score(it) }

 return (ranked + components.sortedByDescending { score(it) }).distinctBy { it.id }.take(6)

}



fun templateComponents(template: ProjectTemplate, components: List<LibraryComponent>): List<LibraryComponent> {

 fun score(c: LibraryComponent): Int {

  val hay = (c.name + " " + c.description).lowercase()

  return template.keywords.count { hay.contains(it) }

 }

 return components.sortedByDescending { score(it) }.filter { score(it) > 0 }.take(8)

}



fun projectSummaryLines(state: ProjectState): List<Pair<String, String>> = listOf(

 "Plantilla" to state.template.label,

 "Estilo" to state.style.label,

 "Paleta" to state.palette.label,

 "Tipografía" to state.typography.label,

 "Esquinas" to state.corners.label,

 "Páginas" to state.pages.sortedBy { it.ordinal }.joinToString(", ") { it.label },

 "Falta" to if (state.missingPages().isEmpty()) "Nada, app completa" else state.missingPages().joinToString(", ") { it.label }

)



// Referencia que viaja al chat del taller por el mecanismo existente

// (onUseBlocks -> StudioViewModel.attachComponent).

fun projectReferenceComponent(state: ProjectState, components: List<LibraryComponent>): LibraryComponent {

 val t = projectTokens(state.style, state.palette, state.corners)

 val pieces = templateComponents(state.template, components)

 val swapped = state.parts.values.joinToString("; ") { "${it.slot.label}: ${it.title} (${it.designId})" }

 val desc = "Plantilla completa ${state.template.label}. Estilo ${state.style.label}, paleta ${state.palette.label} (${state.palette.accent} a ${state.palette.accent2}), tipografía ${state.typography.label}, esquinas ${state.corners.label} (${t.radiusDp}dp). Páginas: ${state.pages.sortedBy { it.ordinal }.joinToString(", ") { it.label }}. ${state.progressLabel()}. Piezas reemplazadas: ${swapped.ifBlank { "ninguna" }}. Piezas reales de biblioteca: ${pieces.joinToString(", ") { it.name }}. Construye la app completa con este estilo, paleta, tipografía y esquinas en todas las páginas."

 val css = ":root{--fondo:${t.background};--fondo2:${t.background2};--tarjeta:${t.card};--tinta:${t.ink};--suave:${t.muted};--borde:${t.border};--acento:${t.accent};--acento2:${t.accent2};--radio:${t.radiusDp}px;--borde-ancho:${t.borderWidthDp}px;font-family:${state.typography.cssFamily}}"

 val html = "<section class=proyecto data-plantilla=\"${state.template.label}\" data-estilo=\"${state.style.label}\" data-paleta=\"${state.palette.label}\">" + state.pages.sortedBy { it.ordinal }.joinToString("") { "<article data-pagina=\"${it.label}\"><h2>${it.label}</h2></article>" } + "</section>"

 return LibraryComponent(id = "plantilla-completa-${state.template.name.lowercase()}-${state.style.name.lowercase()}", name = "Proyecto ${state.template.short} · ${state.style.label}", category = "PLANTILLAS_COMPLETAS", description = desc, htmlSnippet = html, cssSnippet = css, jsSnippet = "")

}
// Cada plantilla tiene composicion propia: estos bloques describen que
// contiene cada pagina segun el tipo de proyecto, no solo sus textos.
enum class TemplateBlockKind {
 BALANCE_HERO, QUICK_ACTIONS, MOVEMENT_ROWS, SPENDING_CHART, ACCOUNT_NOTICE,
 BANK_PRODUCTS, MOVEMENT_DETAIL, ACCOUNT_HOLDER, BANK_LOGIN, BANK_SETTINGS,
 OFFER_BANNER, CATEGORY_CHIPS, PRODUCT_GRID, CATALOG_SEARCH, PRODUCT_DETAIL,
 ORDERS_FAVORITES, SHOP_LOGIN, SHOP_SETTINGS,
 APPOINTMENT_HERO, HEALTH_ACTIONS, DOCTOR_LIST, VITALS_CARDS, CALENDAR_STRIP,
 SPECIALTIES, DOCTOR_DETAIL, HEALTH_PROFILE, HEALTH_LOGIN, HEALTH_SETTINGS,
 NOW_PLAYING, PLAYLIST_ROWS, ALBUM_GRID, MINI_PLAYER, GENRE_GRID, ALBUM_DETAIL,
 MUSIC_PROFILE, MUSIC_LOGIN, MUSIC_SETTINGS,
 RESTAURANT_HERO, MENU_CHIPS, DISH_CARDS, POPULAR_DISHES, ORDER_BAR,
 RESTAURANT_LIST, DISH_DETAIL, FOOD_PROFILE, FOOD_LOGIN, FOOD_SETTINGS
}

fun templateDefaultPalette(template: ProjectTemplate): ProjectPalette = when (template) {
 ProjectTemplate.BANCO -> ProjectPalette.SALVIA
 ProjectTemplate.TIENDA -> ProjectPalette.CORAL
 ProjectTemplate.SALUD -> ProjectPalette.CIELO
 ProjectTemplate.MUSICA -> ProjectPalette.UVA
 ProjectTemplate.COMIDA -> ProjectPalette.ROSA
}

// Al elegir una plantilla el proyecto arranca con su paleta propia; despues
// el usuario puede cambiar paleta, estilo, tipografia y esquinas.
fun applyTemplate(state: ProjectState, template: ProjectTemplate): ProjectState =
 state.copy(template = template, palette = templateDefaultPalette(template), currentPage = ProjectPage.INICIO)

fun templatePageBlocks(template: ProjectTemplate, page: ProjectPage): List<TemplateBlockKind> = when (template) {
 ProjectTemplate.BANCO -> when (page) {
  ProjectPage.INICIO -> listOf(TemplateBlockKind.BALANCE_HERO, TemplateBlockKind.QUICK_ACTIONS, TemplateBlockKind.MOVEMENT_ROWS, TemplateBlockKind.SPENDING_CHART, TemplateBlockKind.ACCOUNT_NOTICE)
  ProjectPage.EXPLORAR -> listOf(TemplateBlockKind.BANK_PRODUCTS)
  ProjectPage.DETALLE -> listOf(TemplateBlockKind.MOVEMENT_DETAIL)
  ProjectPage.PERFIL -> listOf(TemplateBlockKind.ACCOUNT_HOLDER)
  ProjectPage.AJUSTES -> listOf(TemplateBlockKind.BANK_SETTINGS)
  ProjectPage.LOGIN -> listOf(TemplateBlockKind.BANK_LOGIN)
 }
 ProjectTemplate.TIENDA -> when (page) {
  ProjectPage.INICIO -> listOf(TemplateBlockKind.OFFER_BANNER, TemplateBlockKind.CATEGORY_CHIPS, TemplateBlockKind.PRODUCT_GRID)
  ProjectPage.EXPLORAR -> listOf(TemplateBlockKind.CATALOG_SEARCH, TemplateBlockKind.CATEGORY_CHIPS, TemplateBlockKind.PRODUCT_GRID)
  ProjectPage.DETALLE -> listOf(TemplateBlockKind.PRODUCT_DETAIL)
  ProjectPage.PERFIL -> listOf(TemplateBlockKind.ORDERS_FAVORITES)
  ProjectPage.AJUSTES -> listOf(TemplateBlockKind.SHOP_SETTINGS)
  ProjectPage.LOGIN -> listOf(TemplateBlockKind.SHOP_LOGIN)
 }
 ProjectTemplate.SALUD -> when (page) {
  ProjectPage.INICIO -> listOf(TemplateBlockKind.APPOINTMENT_HERO, TemplateBlockKind.CALENDAR_STRIP, TemplateBlockKind.HEALTH_ACTIONS, TemplateBlockKind.VITALS_CARDS, TemplateBlockKind.DOCTOR_LIST)
  ProjectPage.EXPLORAR -> listOf(TemplateBlockKind.SPECIALTIES, TemplateBlockKind.DOCTOR_LIST)
  ProjectPage.DETALLE -> listOf(TemplateBlockKind.DOCTOR_DETAIL)
  ProjectPage.PERFIL -> listOf(TemplateBlockKind.HEALTH_PROFILE)
  ProjectPage.AJUSTES -> listOf(TemplateBlockKind.HEALTH_SETTINGS)
  ProjectPage.LOGIN -> listOf(TemplateBlockKind.HEALTH_LOGIN)
 }
 ProjectTemplate.MUSICA -> when (page) {
  ProjectPage.INICIO -> listOf(TemplateBlockKind.NOW_PLAYING, TemplateBlockKind.PLAYLIST_ROWS, TemplateBlockKind.ALBUM_GRID, TemplateBlockKind.MINI_PLAYER)
  ProjectPage.EXPLORAR -> listOf(TemplateBlockKind.GENRE_GRID, TemplateBlockKind.ALBUM_GRID)
  ProjectPage.DETALLE -> listOf(TemplateBlockKind.ALBUM_DETAIL, TemplateBlockKind.MINI_PLAYER)
  ProjectPage.PERFIL -> listOf(TemplateBlockKind.MUSIC_PROFILE)
  ProjectPage.AJUSTES -> listOf(TemplateBlockKind.MUSIC_SETTINGS)
  ProjectPage.LOGIN -> listOf(TemplateBlockKind.MUSIC_LOGIN)
 }
 ProjectTemplate.COMIDA -> when (page) {
  ProjectPage.INICIO -> listOf(TemplateBlockKind.RESTAURANT_HERO, TemplateBlockKind.MENU_CHIPS, TemplateBlockKind.DISH_CARDS, TemplateBlockKind.POPULAR_DISHES, TemplateBlockKind.ORDER_BAR)
  ProjectPage.EXPLORAR -> listOf(TemplateBlockKind.RESTAURANT_LIST)
  ProjectPage.DETALLE -> listOf(TemplateBlockKind.DISH_DETAIL, TemplateBlockKind.ORDER_BAR)
  ProjectPage.PERFIL -> listOf(TemplateBlockKind.FOOD_PROFILE)
  ProjectPage.AJUSTES -> listOf(TemplateBlockKind.FOOD_SETTINGS)
  ProjectPage.LOGIN -> listOf(TemplateBlockKind.FOOD_LOGIN)
 }
}

fun templateInicioBlocks(template: ProjectTemplate): List<TemplateBlockKind> =
 templatePageBlocks(template, ProjectPage.INICIO)


/** Etiqueta amigable en español para la categoría cruda de una pieza (p. ej. BOTTOM_BARS). */
fun pickerCategoryLabelEs(category: String): String = when (category.trim().uppercase()) {
    "NAVIGATION" -> "Navegación"
    "BOTTOM_BARS" -> "Barras inferiores"
    "CARDS" -> "Tarjetas"
    "BUTTONS" -> "Botones"
    "LISTS" -> "Listas"
    "FORMS" -> "Formularios"
    "HEADERS" -> "Encabezados"
    "CHARTS" -> "Gráficos"
    "PROFILES" -> "Perfiles"
    "SEARCH" -> "Búsqueda"
    "MEDIA" -> "Multimedia"
    "PRICING" -> "Precios"
    "DASHBOARD" -> "Paneles"
    "AUTH" -> "Acceso"
    "ECOMMERCE" -> "Comercio"
    "SETTINGS" -> "Ajustes"; "HERO" -> "Destacadas"; "STATS" -> "Estadísticas"; "PRODUCT_CARDS" -> "Productos"
    else -> category.trim().lowercase().replace('_', ' ').replaceFirstChar { it.uppercase() }
}

/** True si [designId] es la pieza que el proyecto ya tiene puesta en [slot]. */
fun pickerIsCurrentPart(state: ProjectState, slot: PartSlot, designId: String): Boolean =
    state.parts[slot]?.designId == designId

/** Filas de la cuadrícula de dos columnas del selector de reemplazo. */
fun <T> pickerGridRows(items: List<T>, columns: Int = 2): List<List<T>> =
    items.chunked(columns.coerceAtLeast(1))
