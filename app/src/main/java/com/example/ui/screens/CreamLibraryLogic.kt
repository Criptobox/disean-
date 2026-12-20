package com.example.ui.screens

import android.content.Context
import com.example.model.ComponentTargetPlatform
import com.example.model.LibraryCategory
import com.example.model.LibraryComponent
import com.example.model.LibrarySource
import java.text.Normalizer
import org.json.JSONArray
import org.json.JSONObject

/** Diseño del catálogo enriquecido (api/v1/designs.json, empaquetado en assets). */
data class EnrichedDesign(
    val component: LibraryComponent,
    val subcategory: String = "",
    val family: String = "",
    val tags: List<String> = emptyList(),
    val visualTreatment: String = "",
    val palette: List<String> = emptyList(),
    val version: String = "1.0.0",
) {
    val id: String get() = component.id
    val category: LibraryCategory get() = component.parsedCategory()
}

/** Estilo de esquinas del bloque elegido. */
enum class BlockStyle(val label: String, val radiusPx: Int) {
    PASTILLA("Pastilla", 999),
    ISLA("Isla", 22),
    RECTA("Recta", 6),
}

/**
 * Tono del BLOQUE (nunca del fondo de la vista previa, que se queda crema).
 * [cssBackground] es el valor CSS listo para inyectar en el bloque real.
 */
data class BlockTone(
    val id: String,
    val label: String,
    val cssBackground: String,
    val foregroundHex: String,
    val swatchStartHex: String,
    val swatchEndHex: String = swatchStartHex,
    val isGradient: Boolean = false,
)

object CreamLibraryLogic {
    const val PAGE_BG_HEX = "#F1EBDF"
    const val CARD_BG_HEX = "#FAF5EA"
    const val PREVIEW_BG_HEX = "#EFE6D2"
    const val INK_HEX = "#211D17"
    const val MUTED_HEX = "#9E937A"
    const val CORAL_HEX = "#F4632F"

    val tones: List<BlockTone> = listOf(
        BlockTone("crema", "Crema", "#F3EAD6", "#211D17", "#F3EAD6"),
        BlockTone("coral", "Coral", "#F4632F", "#FFF7EE", "#F4632F"),
        BlockTone("salvia", "Salvia", "#7D9B63", "#1E2A1A", "#7D9B63"),
        BlockTone("cielo", "Cielo", "#5B8DB8", "#FFF7EE", "#5B8DB8"),
        BlockTone("rosa", "Rosa", "#D97B68", "#FFF7EE", "#D97B68"),
        BlockTone("lavanda", "Lavanda", "#8F76BD", "#FFF7EE", "#8F76BD"),
        BlockTone("grafito", "Grafito", "#3A362E", "#FAF5EA", "#3A362E"),
        BlockTone("atardecer", "Atardecer", "linear-gradient(135deg,#D96C4A,#E0A458)", "#FFF7EE", "#D96C4A", "#E0A458", true),
        BlockTone("oceano", "Océano", "linear-gradient(135deg,#2E5E7E,#5FA8A0)", "#EFFAFF", "#2E5E7E", "#5FA8A0", true),
        BlockTone("bosque", "Bosque", "linear-gradient(135deg,#4A7A52,#A8B86B)", "#F4FBEA", "#4A7A52", "#A8B86B", true),
        BlockTone("uva", "Uva", "linear-gradient(135deg,#7A5C8F,#C47A8A)", "#FDF2F8", "#7A5C8F", "#C47A8A", true),
        BlockTone("oro", "Oro", "linear-gradient(135deg,#C08A3E,#E3C878)", "#3A2603", "#C08A3E", "#E3C878", true),
        BlockTone("medianoche", "Medianoche", "linear-gradient(135deg,#3D4468,#4A463F)", "#EDEBFF", "#3D4468", "#4A463F", true),
    )

    fun toneById(id: String?): BlockTone = tones.firstOrNull { it.id == id } ?: tones.first()

    /** Puntos por fila: 13 tonos en dos filas (7 + 6), siempre dentro de la tarjeta. */
    const val TONE_DOTS_PER_ROW = 7

    /** Diámetro del punto para que una fila completa quepa en el ancho dado. */
    fun toneDotSizeDp(availableWidthDp: Float, maxDotDp: Float, spacingDp: Float = 7f): Float {
        val fitted = (availableWidthDp - spacingDp * (TONE_DOTS_PER_ROW - 1)) / TONE_DOTS_PER_ROW
        return fitted.coerceIn(12f, maxDotDp)
    }

    fun normalize(value: String): String =
        Normalizer.normalize(value.lowercase(), Normalizer.Form.NFD)
            .replace(Regex("\\p{Mn}+"), "")
            .trim()

    fun filterDesigns(
        designs: List<EnrichedDesign>,
        category: LibraryCategory?,
        query: String,
        favoritesOnly: Boolean,
        favoriteIds: Set<String>,
    ): List<EnrichedDesign> {
        val q = normalize(query)
        return designs.filter { design ->
            (category == null || design.category == category) &&
                (!favoritesOnly || design.id in favoriteIds) &&
                (q.isEmpty() || normalize(design.component.name).contains(q) ||
                    design.tags.any { normalize(it).contains(q) } ||
                    normalize(design.subcategory).contains(q) ||
                    normalize(design.family).contains(q))
        }
    }

    fun toggleFavorite(favoriteIds: Set<String>, designId: String): Set<String> =
        if (designId in favoriteIds) favoriteIds - designId else favoriteIds + designId

    fun categoryCounts(designs: List<EnrichedDesign>): Map<LibraryCategory, Int> =
        designs.groupingBy { it.category }.eachCount()

    /** Selector CSS de la raíz del bloque, a partir de su primera clase. */
    fun rootSelector(htmlSnippet: String): String {
        val match = Regex("""class\s*=\s*["']([^"']+)["']""").find(htmlSnippet)
        val firstClass = match?.groupValues?.getOrNull(1)?.trim()?.split(Regex("\\s+"))?.firstOrNull()
        return if (firstClass.isNullOrBlank()) "body > *:first-child" else ".$firstClass"
    }

    /**
     * Regla que pinta el BLOQUE con el tono y el radio elegidos.
     * El fondo de la vista previa no se toca: sigue crema.
     */
    fun blockCss(component: LibraryComponent, tone: BlockTone, style: BlockStyle): String {
        val selector = rootSelector(component.htmlSnippet)
        return """
            /* TallerUI · tono ${tone.label} · estilo ${style.label} */
            $selector {
              background: ${tone.cssBackground} !important;
              color: ${tone.foregroundHex} !important;
              border-radius: ${style.radiusPx}px !important;
            }
            $selector :where(h1,h2,h3,h4,p,span,strong,small,label,li,a,button) {
              color: ${tone.foregroundHex} !important;
            }
        """.trimIndent()
    }

    fun codeSnippet(design: EnrichedDesign, tone: BlockTone, style: BlockStyle): String {
        val component = design.component
        val js = if (component.jsSnippet.isBlank()) "" else "\n<script>\n${component.jsSnippet}\n</script>"
        return "${component.htmlSnippet}\n<style>\n${component.cssSnippet}\n${blockCss(component, tone, style)}\n</style>$js"
    }

    /** Copia lista para adjuntar al chat, con el tono/estilo ya aplicados en su CSS. */
    fun styledComponent(design: EnrichedDesign, tone: BlockTone, style: BlockStyle): LibraryComponent =
        design.component.copy(
            id = "${design.id}-tallerui-${tone.id}-${style.name.lowercase()}",
            cssSnippet = design.component.cssSnippet + "\n" + blockCss(design.component, tone, style),
            description = listOf(design.component.description, "TallerUI: tono ${tone.label}, estilo ${style.label}")
                .filter { it.isNotBlank() }.joinToString(" · "),
            variantTag = "TallerUI · ${tone.label} · ${style.label}",
        )

    private fun JSONArray.toStringList(): List<String> =
        (0 until length()).mapNotNull { optString(it).takeIf { value -> value.isNotBlank() } }

    /**
     * Parsea api/v1/designs.json y lo fusiona con el catálogo ya cargado
     * (mismos ids), conservando favorito/fuente locales. Así el bibliotecario
     * BM25 sigue trabajando sobre el mismo catálogo.
     */
    fun parseDesigns(json: String, fallback: List<LibraryComponent>): List<EnrichedDesign> {
        val fallbackById = fallback.associateBy { it.id }
        val array = JSONArray(json)
        return (0 until array.length()).mapNotNull { index ->
            val item: JSONObject = array.optJSONObject(index) ?: return@mapNotNull null
            val id = item.optString("id")
            if (id.isBlank()) return@mapNotNull null
            val base = fallbackById[id]
            val component = LibraryComponent(
                id = id,
                name = item.optString("name", base?.name ?: id),
                category = item.optString("category", base?.category ?: LibraryCategory.HERO.name),
                description = item.optString("description", base?.description ?: ""),
                htmlSnippet = item.optString("html", base?.htmlSnippet ?: ""),
                cssSnippet = item.optString("css", base?.cssSnippet ?: ""),
                jsSnippet = item.optString("js", base?.jsSnippet ?: ""),
                targetPlatform = runCatching { ComponentTargetPlatform.valueOf(item.optString("targetPlatform")) }.getOrNull() ?: base?.targetPlatform ?: ComponentTargetPlatform.WEB_AND_APK,
                variantTag = item.optString("variantTag", base?.variantTag ?: ""),
                source = base?.source ?: LibrarySource.CATALOG,
                isFavorite = base?.isFavorite ?: false,
                usageCount = base?.usageCount ?: 0,
            )
            EnrichedDesign(
                component = component,
                subcategory = item.optString("subcategory"),
                family = item.optString("family"),
                tags = item.optJSONArray("tags")?.toStringList() ?: emptyList(),
                visualTreatment = item.optString("visualTreatment"),
                palette = item.optJSONArray("palette")?.toStringList() ?: emptyList(),
                version = item.optString("version", "1.0.0"),
            )
        }
    }

    /** Carga el catálogo enriquecido empaquetado en assets (sin red). */
    fun loadBundledDesigns(context: Context, fallback: List<LibraryComponent>): List<EnrichedDesign> =
        runCatching {
            val json = context.assets.open("v1/designs.json").bufferedReader().use { it.readText() }
            parseDesigns(json, fallback).takeIf { it.isNotEmpty() }
        }.getOrNull() ?: fallback.map { EnrichedDesign(component = it) }
}
