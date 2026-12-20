package com.example.ui.components

import com.example.util.WebBundleHelper
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PreviewScalingTest {

    @Test
    fun `360 px CSS ocupan exactamente el ancho de la tarjeta`() {
        // Tarjeta de la cuadrícula: unos 170dp de ancho por 118dp de alto.
        val fit = PreviewScaling.fit(previewWidthDp = 170f, previewHeightDp = 118f)
        assertEquals(360, fit.designWidthCssPx)
        assertEquals(170f / 360f, fit.scale, 0.0001f)
        assertEquals("0.472222", fit.initialScaleText)
        assertEquals(170f, fit.visualWidthDp, 0.001f)
        assertEquals(118f, fit.visualHeightDp, 0.001f)
        assertEquals(118f / fit.scale, fit.designHeightCssPx, 0.001f)
        assertEquals(0f, fit.offsetXDp, 0.001f)
        assertEquals(0f, fit.offsetYDp, 0.001f)
    }

    @Test
    fun `una vista previa angosta reduce la escala y alarga la página`() {
        val fit = PreviewScaling.fit(previewWidthDp = 120f, previewHeightDp = 90f)
        assertEquals(1f / 3f, fit.scale, 0.0001f)
        assertEquals(270f, fit.designHeightCssPx, 0.001f)
        assertEquals(120f, fit.visualWidthDp, 0.001f)
        assertEquals(90f, fit.visualHeightDp, 0.001f)
    }

    @Test
    fun `detalle combinación y vista ancha llenan su área`() {
        val detail = PreviewScaling.fit(previewWidthDp = 350f, previewHeightDp = 210f)
        assertEquals(350f / 360f, detail.scale, 0.0001f)
        assertEquals(216f, detail.designHeightCssPx, 0.001f)
        assertEquals(350f, detail.visualWidthDp, 0.001f)
        assertEquals(210f, detail.visualHeightDp, 0.001f)

        val combination = PreviewScaling.fit(previewWidthDp = 300f, previewHeightDp = 76f)
        assertEquals(300f / 360f, combination.scale, 0.0001f)
        assertEquals(91.2f, combination.designHeightCssPx, 0.001f)
        assertEquals(300f, combination.visualWidthDp, 0.001f)
        assertEquals(76f, combination.visualHeightDp, 0.001f)

        val wide = PreviewScaling.fit(previewWidthDp = 720f, previewHeightDp = 300f)
        assertEquals(2f, wide.scale, 0.0001f)
        assertEquals(150f, wide.designHeightCssPx, 0.001f)
        assertEquals(720f, wide.visualWidthDp, 0.001f)
        assertEquals(300f, wide.visualHeightDp, 0.001f)
    }

    @Test
    fun `un bloque más angosto que el diseño queda centrado en horizontal`() {
        val fit = PreviewScaling.fit(previewWidthDp = 170f, previewHeightDp = 118f)
        // Un login de 340 px CSS dentro de la página de 360: sobra lo mismo
        // a izquierda y a derecha.
        val offset = PreviewScaling.contentOffsetXDp(170f, 340f, fit.scale)
        assertEquals((170f - 340f * fit.scale) / 2f, offset, 0.001f)
        assertTrue(offset > 0f)
    }

    @Test
    fun `un bloque más alto que el área se recorta simétrico arriba y abajo`() {
        val fit = PreviewScaling.fit(previewWidthDp = 170f, previewHeightDp = 118f)
        val offset = PreviewScaling.contentOffsetYDp(118f, 320f, fit.scale)
        assertEquals((118f - 320f * fit.scale) / 2f, offset, 0.001f)
        assertTrue(offset < 0f)
        // El excedente total se reparte en dos mitades iguales.
        assertEquals(320f * fit.scale - 118f, -2f * offset, 0.001f)
    }

    @Test
    fun `ningún tamaño de área produce una escala inválida`() {
        val fit = PreviewScaling.fit(previewWidthDp = 0f, previewHeightDp = 0f)
        assertTrue(fit.scale > 0f)
        assertTrue(fit.designHeightCssPx > 0f)
        assertTrue(fit.visualWidthDp > 0f)
        assertTrue(fit.visualHeightDp > 0f)
    }

    @Test
    fun `el documento declara el viewport de diseño y centra sobre crema`() {
        val fit = PreviewScaling.fit(previewWidthDp = 170f, previewHeightDp = 118f)
        val document = WebBundleHelper.assembleFullHtmlDocument(
            title = "Inicio de Sesión Clásico",
            htmlBody = "<div class=\"login\">Hola</div>",
            cssCode = ".login { width: 340px; }",
            jsCode = "",
            viewportWidthPx = fit.designWidthCssPx,
            viewportInitialScale = fit.scale,
            previewHeightCssPx = fit.designHeightCssPx,
            previewBackgroundHex = "#EFE6D2"
        )
        assertTrue(document.contains("width=360, initial-scale=0.4722"))
        assertTrue(document.contains("width:360px!important"))
        assertTrue(document.contains("max-width:none!important"))
        assertTrue(document.contains("background:#EFE6D2!important"))
        assertTrue(document.contains("align-items:center"))
        assertTrue(document.contains("justify-content:center"))
        assertTrue(document.contains("overflow:hidden!important"))
        // Sin el viejo recorte que pegaba el bloque a una esquina.
        assertFalse(document.contains("body > * { max-width: 100%"))
    }
}
