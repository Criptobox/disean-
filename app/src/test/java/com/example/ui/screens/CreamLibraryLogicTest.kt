package com.example.ui.screens

import com.example.model.LibraryCategory
import com.example.model.LibraryComponent
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CreamLibraryLogicTest {
    private fun design(
        id: String,
        name: String,
        category: LibraryCategory,
        tags: List<String> = emptyList(),
    ) = EnrichedDesign(
        component = LibraryComponent(
            id = id,
            name = name,
            category = category.name,
            description = "Descripción de $name",
            htmlSnippet = "<nav class=\"barra-$id\">Inicio</nav>",
            cssSnippet = ".barra-$id { display: flex; }",
        ),
        subcategory = "principal",
        family = "navegacion",
        tags = tags,
    )

    private val designs = listOf(
        design("nav-1", "Barra inferior crema", LibraryCategory.NAVIGATION, listOf("menú", "móvil")),
        design("hero-1", "Hero editorial", LibraryCategory.HERO, listOf("portada")),
        design("card-1", "Tarjeta de precio", LibraryCategory.CARDS, listOf("precio", "oferta")),
    )

    @Test
    fun `busqueda filtra por nombre y etiquetas sin acentos`() {
        val byName = CreamLibraryLogic.filterDesigns(designs, null, "editorial", false, emptySet())
        assertEquals(listOf("hero-1"), byName.map { it.id })
        val byTag = CreamLibraryLogic.filterDesigns(designs, null, "menu", false, emptySet())
        assertEquals(listOf("nav-1"), byTag.map { it.id })
    }

    @Test
    fun `categoria y favoritos se combinan`() {
        val favorites = setOf("nav-1", "hero-1")
        val result = CreamLibraryLogic.filterDesigns(designs, LibraryCategory.HERO, "", true, favorites)
        assertEquals(listOf("hero-1"), result.map { it.id })
        assertEquals(1, CreamLibraryLogic.categoryCounts(designs)[LibraryCategory.NAVIGATION])
    }

    @Test
    fun `favoritos alternan sin duplicar`() {
        val once = CreamLibraryLogic.toggleFavorite(emptySet(), "nav-1")
        assertTrue("nav-1" in once)
        val twice = CreamLibraryLogic.toggleFavorite(once, "nav-1")
        assertFalse("nav-1" in twice)
    }

    @Test
    fun `hay tonos solidos y degradados con primer plano legible`() {
        assertTrue(CreamLibraryLogic.tones.any { it.id == "coral" && !it.isGradient })
        val sunset = CreamLibraryLogic.toneById("atardecer")
        assertTrue(sunset.isGradient)
        assertTrue(sunset.cssBackground.startsWith("linear-gradient"))
        assertTrue(CreamLibraryLogic.tones.all { it.foregroundHex.startsWith("#") })
    }

    @Test
    fun `el tono pinta el bloque y el estilo cambia el radio`() {
        val component = designs.first().component
        val css = CreamLibraryLogic.blockCss(component, CreamLibraryLogic.toneById("oceano"), BlockStyle.PASTILLA)
        assertTrue(css.contains(".barra-nav-1"))
        assertTrue(css.contains("linear-gradient(135deg,#2563EB,#14B8A6)"))
        assertTrue(css.contains("border-radius: 999px"))
        assertFalse(css.contains(CreamLibraryLogic.PREVIEW_BG_HEX))
        val straight = CreamLibraryLogic.blockCss(component, CreamLibraryLogic.toneById("grafito"), BlockStyle.RECTA)
        assertTrue(straight.contains("border-radius: 6px"))
    }

    @Test
    fun `codigo y componente adjunto llevan tono y estilo`() {
        val design = designs.first()
        val tone = CreamLibraryLogic.toneById("uva")
        val code = CreamLibraryLogic.codeSnippet(design, tone, BlockStyle.ISLA)
        assertTrue(code.contains(design.component.htmlSnippet))
        assertTrue(code.contains("border-radius: 22px"))
        val styled = CreamLibraryLogic.styledComponent(design, tone, BlockStyle.ISLA)
        assertEquals("nav-1-tallerui-uva-isla", styled.id)
        assertTrue(styled.cssSnippet.contains("linear-gradient"))
    }

    @Test
    fun `la paleta usa los tonos cálidos de la maqueta aprobada`() {
        val solids = CreamLibraryLogic.tones.filter { !it.cssBackground.startsWith("linear-gradient") }
        assertEquals(
            listOf("#F3EAD6", "#F4632F", "#7D9B63", "#5B8DB8", "#D97B68", "#8F76BD", "#3A362E"),
            solids.map { it.cssBackground },
        )
        assertEquals(
            listOf("Atardecer", "Océano", "Bosque", "Uva", "Oro", "Medianoche"),
            CreamLibraryLogic.tones.filter { it.cssBackground.startsWith("linear-gradient") }.map { it.label },
        )
    }

    @Test
    fun `los puntos de tono caben en dos filas dentro de la tarjeta`() {
        // Tarjeta de la cuadrícula en un teléfono angosto: unos 152dp útiles.
        val dot = CreamLibraryLogic.toneDotSizeDp(availableWidthDp = 152f, maxDotDp = 22f)
        val rowWidth = dot * CreamLibraryLogic.TONE_DOTS_PER_ROW + 7f * (CreamLibraryLogic.TONE_DOTS_PER_ROW - 1)
        assertTrue(rowWidth <= 152f)
        assertEquals(13, CreamLibraryLogic.tones.size)
        assertEquals(2, CreamLibraryLogic.tones.chunked(CreamLibraryLogic.TONE_DOTS_PER_ROW).size)
        // En la hoja de detalle sobra ancho: se respeta el tamaño pedido.
        assertEquals(38f, CreamLibraryLogic.toneDotSizeDp(availableWidthDp = 350f, maxDotDp = 38f), 0.01f)
    }
}
