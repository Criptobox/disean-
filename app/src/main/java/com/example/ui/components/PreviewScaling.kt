package com.example.ui.components

/**
 * Escalado de la vista previa HTML de un bloque.
 *
 * El bloque se renderiza a un ancho de diseño fijo (como un teléfono angosto)
 * y luego se escala para que su ancho visual sea EXACTAMENTE el ancho del
 * contenedor (la tarjeta o la hoja de detalle). El alto de renderizado se
 * despeja del alto del contenedor, así el bloque queda centrado en vertical
 * y llena el área de vista previa.
 *
 * Quien lo dibuja debe medir el WebView con requiredWidth/requiredHeight:
 * con width/height comunes Compose lo recorta al tamaño de la tarjeta y al
 * aplicar la escala el bloque queda diminuto en la esquina superior izquierda.
 */
object PreviewScaling {

    data class Layout(
        val scale: Float,
        val renderWidthDp: Float,
        val renderHeightDp: Float,
        val visualWidthDp: Float,
        val visualHeightDp: Float
    )

    fun layout(
        containerWidthDp: Float,
        containerHeightDp: Float,
        renderWidthDp: Float = 390f
    ): Layout {
        val safeRenderWidth = renderWidthDp.coerceAtLeast(1f)
        val safeContainerWidth = containerWidthDp.coerceAtLeast(1f)
        val safeContainerHeight = containerHeightDp.coerceAtLeast(1f)
        val scale = safeContainerWidth / safeRenderWidth
        val renderHeight = safeContainerHeight / scale
        return Layout(
            scale = scale,
            renderWidthDp = safeRenderWidth,
            renderHeightDp = renderHeight,
            visualWidthDp = safeRenderWidth * scale,
            visualHeightDp = renderHeight * scale
        )
    }
}
