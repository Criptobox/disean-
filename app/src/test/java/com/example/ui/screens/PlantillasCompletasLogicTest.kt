package com.example.ui.screens



import com.example.model.LibraryComponent

import org.junit.Assert.*

import org.junit.Test



class PlantillasCompletasLogicTest {

 private fun comp(id: String, name: String, category: String) = LibraryComponent(id = id, name = name, category = category, description = name, htmlSnippet = "", cssSnippet = "", jsSnippet = "")



 @Test fun stylesChangeWholeProjectTokens() {

  val crema = projectTokens(ProjectStyle.CREMA, ProjectPalette.CORAL, ProjectCorners.SUAVES)

  val neon = projectTokens(ProjectStyle.NEON, ProjectPalette.CORAL, ProjectCorners.SUAVES)

  val brutal = projectTokens(ProjectStyle.BRUTALISTA, ProjectPalette.CORAL, ProjectCorners.PASTILLA)

  val glass = projectTokens(ProjectStyle.CRISTAL, ProjectPalette.CORAL, ProjectCorners.SUAVES)

  val editorial = projectTokens(ProjectStyle.EDITORIAL, ProjectPalette.CORAL, ProjectCorners.PASTILLA)

  assertTrue(neon.dark); assertEquals(neon.accent, neon.border)

  assertTrue(brutal.hardShadow); assertEquals(0, brutal.radiusDp); assertEquals(2, brutal.borderWidthDp)

  assertTrue(glass.cardAlpha < 1f); assertTrue(editorial.radiusDp <= 6)

  assertNotEquals(crema.background, neon.background)

 }



 @Test fun paletteAndCornersAreIndependent() {

  val a = projectTokens(ProjectStyle.CREMA, ProjectPalette.OCEANO, ProjectCorners.PASTILLA)

  val b = projectTokens(ProjectStyle.CREMA, ProjectPalette.UVA, ProjectCorners.RECTAS)

  assertEquals(ProjectPalette.OCEANO.accent, a.accent); assertEquals(32, a.radiusDp)

  assertEquals(ProjectPalette.UVA.accent, b.accent); assertEquals(2, b.radiusDp)

  assertEquals(a.background, b.background)

 }



 @Test fun typographyFamiliesDiffer() {

  assertEquals(4, ProjectTypography.entries.map { it.cssFamily }.distinct().size)

  assertTrue(ProjectTypography.MONO.cssFamily.contains("mono"))

 }



 @Test fun addingPagesUpdatesProgress() {

  var s = ProjectState()

  assertEquals(3, s.pages.size); assertTrue(s.progressLabel().contains("3 de 6"))

  s = s.withPage(ProjectPage.DETALLE).withPage(ProjectPage.AJUSTES)

  assertEquals(listOf(ProjectPage.LOGIN), s.missingPages())

  s = s.withPage(ProjectPage.LOGIN)

  assertTrue(s.isComplete()); assertEquals("App completa", s.progressLabel())

  assertEquals(ProjectPage.LOGIN, s.currentPage)

 }



 @Test fun swappingPartsKeepsStyleAndPalette() {

  val pieces = listOf(comp("c1", "Tarjeta de saldo", "CARDS"), comp("c2", "Héroe de oferta", "HERO"), comp("b1", "Barra isla grafito", "BOTTOM_BARS"), comp("r1", "Fila de compra", "LISTS"))

  assertEquals("c1", alternativesFor(PartSlot.TARJETA, pieces).first().id)

  assertEquals("b1", alternativesFor(PartSlot.BARRA, pieces).first().id)

  var s = ProjectState(style = ProjectStyle.NEON, palette = ProjectPalette.OCEANO)

  s = s.withPart(PartChoice(PartSlot.TARJETA, "c2", "Héroe de oferta"))

  assertEquals("Héroe de oferta", s.partTitle(PartSlot.TARJETA))

  assertEquals(ProjectStyle.NEON, s.style); assertEquals(ProjectPalette.OCEANO, s.palette)

 }



 @Test fun saveAndRestoreRoundTrip() {

  val state = ProjectState(ProjectTemplate.TIENDA, ProjectStyle.CRISTAL, ProjectPalette.SALVIA, ProjectTypography.MONO, ProjectCorners.PASTILLA, ProjectPage.entries.toSet(), ProjectPage.DETALLE, mapOf(PartSlot.BARRA to PartChoice(PartSlot.BARRA, "b1", "Isla, grafito; flotante")))

  val saved = SavedProject("Tienda Cristal 1", state)

  val restored = deserializeSavedProjects(serializeSavedProjects(listOf(saved)))

  assertEquals(1, restored.size); assertEquals(saved, restored.first())

  assertEquals("Banco Crema 2", autoProjectName(ProjectState(), listOf(SavedProject("Banco Crema 1", ProjectState()))))

  assertTrue(deserializeSavedProjects("basura").isEmpty())

 }



 @Test fun referenceCarriesStylePaletteAndPages() {

  val ref = projectReferenceComponent(ProjectState(style = ProjectStyle.BRUTALISTA, palette = ProjectPalette.ORO), listOf(comp("c1", "Tarjeta de saldo banco", "CARDS")))

  assertTrue(ref.description.contains("Brutalista")); assertTrue(ref.description.contains("Oro"))

  assertTrue(ref.description.contains("Inicio")); assertTrue(ref.cssSnippet.contains(ProjectPalette.ORO.accent))

  assertTrue(ref.htmlSnippet.contains("data-pagina"))

 }


    @Test fun inicioBlocksAreDistinctPerTemplate() {
        val inicios = ProjectTemplate.entries.map { templateInicioBlocks(it).toSet() }
        assertEquals(ProjectTemplate.entries.size, inicios.toSet().size)
        assertTrue(templateInicioBlocks(ProjectTemplate.BANCO).contains(TemplateBlockKind.BALANCE_HERO))
        assertTrue(templateInicioBlocks(ProjectTemplate.BANCO).contains(TemplateBlockKind.MOVEMENT_ROWS))
        assertTrue(!templateInicioBlocks(ProjectTemplate.TIENDA).contains(TemplateBlockKind.BALANCE_HERO))
        assertTrue(!templateInicioBlocks(ProjectTemplate.TIENDA).contains(TemplateBlockKind.MOVEMENT_ROWS))
        assertTrue(templateInicioBlocks(ProjectTemplate.TIENDA).contains(TemplateBlockKind.PRODUCT_GRID))
        assertTrue(templateInicioBlocks(ProjectTemplate.SALUD).contains(TemplateBlockKind.APPOINTMENT_HERO))
        assertTrue(templateInicioBlocks(ProjectTemplate.SALUD).contains(TemplateBlockKind.VITALS_CARDS))
        assertTrue(templateInicioBlocks(ProjectTemplate.MUSICA).contains(TemplateBlockKind.NOW_PLAYING))
        assertTrue(templateInicioBlocks(ProjectTemplate.MUSICA).contains(TemplateBlockKind.MINI_PLAYER))
        assertTrue(templateInicioBlocks(ProjectTemplate.COMIDA).contains(TemplateBlockKind.DISH_CARDS))
        assertTrue(templateInicioBlocks(ProjectTemplate.COMIDA).contains(TemplateBlockKind.ORDER_BAR))
    }

    @Test fun everyPageStructureDiffersPerTemplate() {
        for (page in ProjectPage.entries) {
            val structures = ProjectTemplate.entries.map { templatePageBlocks(it, page) }
            assertEquals(page.name, ProjectTemplate.entries.size, structures.toSet().size)
        }
    }

    @Test fun eachTemplateStartsWithItsOwnPalette() {
        assertEquals(ProjectPalette.SALVIA, templateDefaultPalette(ProjectTemplate.BANCO))
        assertEquals(ProjectPalette.CORAL, templateDefaultPalette(ProjectTemplate.TIENDA))
        assertEquals(ProjectPalette.CIELO, templateDefaultPalette(ProjectTemplate.SALUD))
        assertEquals(ProjectPalette.UVA, templateDefaultPalette(ProjectTemplate.MUSICA))
        assertEquals(ProjectPalette.ROSA, templateDefaultPalette(ProjectTemplate.COMIDA))
        assertEquals(ProjectPalette.SALVIA, ProjectState().palette)
        val salud = applyTemplate(ProjectState(palette = ProjectPalette.CORAL, currentPage = ProjectPage.DETALLE), ProjectTemplate.SALUD)
        assertEquals(ProjectTemplate.SALUD, salud.template)
        assertEquals(ProjectPalette.CIELO, salud.palette)
        assertEquals(ProjectPage.INICIO, salud.currentPage)
        assertEquals(ProjectPalette.GRAFITO, salud.copy(palette = ProjectPalette.GRAFITO).palette)
    }
}

class PlantillasPickerPreviewTest {
    @Test fun pickerCategoryLabelsAreFriendlySpanish() {
        assertEquals("Barras inferiores", pickerCategoryLabelEs("BOTTOM_BARS"))
        assertEquals("Navegación", pickerCategoryLabelEs("NAVIGATION"))
        assertEquals("Tarjetas", pickerCategoryLabelEs("CARDS"))
        assertEquals("Productos", pickerCategoryLabelEs("PRODUCT_CARDS"))
        assertEquals("Algo nuevo", pickerCategoryLabelEs("ALGO_NUEVO"))
    }
    @Test fun pickerMarksOnlyTheCurrentPart() {
        val state = ProjectState(parts = mapOf(PartSlot.BARRA to PartChoice(PartSlot.BARRA, "dock", "Dock")))
        assertTrue(pickerIsCurrentPart(state, PartSlot.BARRA, "dock"))
        assertFalse(pickerIsCurrentPart(state, PartSlot.BARRA, "pill"))
        assertFalse(pickerIsCurrentPart(state, PartSlot.TARJETA, "dock"))
        assertFalse(pickerIsCurrentPart(ProjectState(), PartSlot.BARRA, "dock"))
    }
    @Test fun pickerGridHasTwoColumns() {
        assertEquals(listOf(listOf(1, 2), listOf(3, 4), listOf(5)), pickerGridRows(listOf(1, 2, 3, 4, 5)))
        assertEquals(emptyList<List<Int>>(), pickerGridRows(emptyList<Int>()))
    }
}
