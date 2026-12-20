package com.example.ui.components

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PreviewScalingTest {

    @Test
    fun `la vista previa llena el ancho de la tarjeta de la cuadrícula`() {
        // Tarjeta de dos columnas: unos 160dp de ancho por 118dp de alto.
        val layout = PreviewScaling.layout(containerWidthDp = 160f, containerHeightDp = 118f, renderWidthDp = 320f)
        assertEquals(0.5f, layout.scale, 0.001f)
        assertEquals(160f, layout.visualWidthDp, 0.001f)
        assertEquals(118f, layout.visualHeightDp, 0.001f)
        // El WebView se mide a tamaño de diseño, no recortado a la tarjeta:
        // si se midiera a 160dp y se escalara, el bloque quedaría diminuto.
        assertEquals(320f, layout.renderWidthDp, 0.001f)
        assertEquals(236f, layout.renderHeightDp, 0.001f)
    }

    @Test
    fun `la hoja de detalle y la combinación llenan su contenedor`() {
        val detail = PreviewScaling.layout(containerWidthDp = 350f, containerHeightDp = 210f, renderWidthDp = 320f)
        assertEquals(350f, detail.visualWidthDp, 0.001f)
        assertEquals(210f, detail.visualHeightDp, 0.001f)
        val combination = PreviewScaling.layout(containerWidthDp = 300f, containerHeightDp = 76f, renderWidthDp = 320f)
        assertEquals(300f, combination.visualWidthDp, 0.001f)
        assertEquals(76f, combination.visualHeightDp, 0.001f)
    }

    @Test
    fun `ningún tamaño de contenedor produce escala inválida`() {
        val layout = PreviewScaling.layout(containerWidthDp = 0f, containerHeightDp = 0f, renderWidthDp = 0f)
        assertTrue(layout.scale > 0f)
        assertTrue(layout.visualWidthDp > 0f)
        assertTrue(layout.visualHeightDp > 0f)
    }
}
