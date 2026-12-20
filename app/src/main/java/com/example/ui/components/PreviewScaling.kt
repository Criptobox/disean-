package com.example.ui.components

import java.util.Locale

/**
 * Ajuste determinista de la vista previa HTML de un bloque.
 *
 * El diseño siempre se maqueta en una página de [DESIGN_WIDTH_CSS_PX] px CSS de
 * ancho (como un teléfono angosto) y el WebView la muestra con
 * `initial-scale = anchoDeLaVistaPrevia / 360`. Así, 360 px CSS ocupan
 * exactamente el ancho medido de la tarjeta, la hoja de detalle o la
 * combinación, sin transformar el WebView desde Compose: el WebView mide
 * exactamente lo que mide el área de vista previa y todo el escalado ocurre
 * dentro de la página, que es donde el motor web sí lo respeta.
 *
 * El alto de la página en px CSS se despeja del alto del área
 * (`alto / escala`), de modo que la página llena el área completa y el bloque
 * se centra en horizontal y en vertical sobre el fondo crema. Si el bloque es
 * más alto que la página, el excedente se recorta de forma simétrica arriba y
 * abajo, nunca mostrando solo una esquina.
 */
object PreviewScaling {

    /** Ancho fijo de diseño, en px CSS, al que se maqueta cada bloque. */
    const val DESIGN_WIDTH_CSS_PX = 360

    data class Fit(
        /** Escala que se declara como `initial-scale` en el viewport. */
        val scale: Float,
        val designWidthCssPx: Int,
        /** Alto de la página en px CSS: llena el alto del área al escalar. */
        val designHeightCssPx: Float,
        /** Ancho visual resultante, en dp: debe ser el ancho del área. */
        val visualWidthDp: Float,
        /** Alto visual resultante, en dp: debe ser el alto del área. */
        val visualHeightDp: Float,
        /** Desplazamiento horizontal de la página dentro del área, en dp. */
        val offsetXDp: Float,
        /** Desplazamiento vertical de la página dentro del área, en dp. */
        val offsetYDp: Float
    ) {
        /** Escala con punto decimal y precisión suficiente para el meta viewport. */
        val initialScaleText: String
            get() = String.format(Locale.US, "%.6f", scale)
    }

    fun fit(
        previewWidthDp: Float,
        previewHeightDp: Float,
        designWidthCssPx: Int = DESIGN_WIDTH_CSS_PX
    ): Fit {
        val safeDesignWidth = designWidthCssPx.coerceAtLeast(1)
        val safePreviewWidth = previewWidthDp.coerceAtLeast(1f)
        val safePreviewHeight = previewHeightDp.coerceAtLeast(1f)
        val scale = safePreviewWidth / safeDesignWidth.toFloat()
        val designHeightCssPx = safePreviewHeight / scale
        val visualWidthDp = safeDesignWidth.toFloat() * scale
        val visualHeightDp = designHeightCssPx * scale
        return Fit(
            scale = scale,
            designWidthCssPx = safeDesignWidth,
            designHeightCssPx = designHeightCssPx,
            visualWidthDp = visualWidthDp,
            visualHeightDp = visualHeightDp,
            offsetXDp = centeredOffset(safePreviewWidth, visualWidthDp),
            offsetYDp = centeredOffset(safePreviewHeight, visualHeightDp)
        )
    }

    /**
     * Desplazamiento para centrar un contenido de [contentSizeDp] dentro de un
     * área de [areaSizeDp]. Es negativo cuando el contenido es más grande que
     * el área, y en ese caso el recorte queda repartido en ambos lados.
     */
    fun centeredOffset(areaSizeDp: Float, contentSizeDp: Float): Float =
        (areaSizeDp - contentSizeDp) / 2f

    /** Desplazamiento vertical, en dp, de un bloque de [contentHeightCssPx] centrado. */
    fun contentOffsetYDp(previewHeightDp: Float, contentHeightCssPx: Float, scale: Float): Float =
        centeredOffset(previewHeightDp, contentHeightCssPx * scale)

    /** Desplazamiento horizontal, en dp, de un bloque de [contentWidthCssPx] centrado. */
    fun contentOffsetXDp(previewWidthDp: Float, contentWidthCssPx: Float, scale: Float): Float =
        centeredOffset(previewWidthDp, contentWidthCssPx * scale)
}
