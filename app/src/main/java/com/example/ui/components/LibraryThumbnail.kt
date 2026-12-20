package com.example.ui.components

import android.graphics.Color as AndroidColor
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.model.LibraryComponent
import com.example.util.WebBundleHelper

/**
 * Vista previa viva de un bloque de la biblioteca.
 *
 * El WebView mide exactamente el área de vista previa que le da el llamador
 * (tarjeta, hoja de detalle o combinación) y NO se transforma desde Compose.
 * El ajuste ocurre dentro de la página: el diseño se maqueta en una página de
 * [PreviewScaling.DESIGN_WIDTH_CSS_PX] px CSS de ancho y el meta viewport
 * declara `initial-scale = anchoDelÁrea / 360`, así que esos 360 px CSS
 * ocupan justo el ancho medido del área. El alto de la página se despeja del
 * alto del área y el bloque queda centrado en horizontal y en vertical sobre
 * el fondo; si es más alto que el área, el recorte es simétrico arriba y
 * abajo. Ver [PreviewScaling.fit].
 *
 * Intentos anteriores: en la 1.9.4 el WebView se medía con el ancho de la
 * tarjeta y además se escalaba con `graphicsLayer`, con lo que el bloque
 * quedaba diminuto en una esquina; en la 1.9.5 se forzó un WebView de 320 dp
 * con `requiredWidth` confiando en que `graphicsLayer` lo redujera, pero la
 * superficie del WebView no sigue esa transformación y el diseño se veía
 * enorme y recortado. Por eso aquí no hay `graphicsLayer` ni tamaños
 * forzados: la única escala es la del viewport, dentro de la página.
 */
@Composable
fun LibraryThumbnail(
    component: LibraryComponent,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 12.dp,
    backgroundColor: Color? = null,
    backgroundHex: String = "#0C0D11",
    extraCss: String? = null
) {
    val context = LocalContext.current; val effectiveBackgroundColor = backgroundColor ?: runCatching { Color(AndroidColor.parseColor(backgroundHex)) }.getOrDefault(Color(0xFF0C0D11))
    BoxWithConstraints(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(effectiveBackgroundColor)
    ) {
        val previewWidthDp = if (maxWidth.value.isFinite() && maxWidth.value > 0f) maxWidth.value else 360f
        val previewHeightDp = if (maxHeight.value.isFinite() && maxHeight.value > 0f) maxHeight.value else 180f
        val fit = PreviewScaling.fit(previewWidthDp, previewHeightDp)
        val htmlDocument = remember(
            component.id,
            component.htmlSnippet,
            component.cssSnippet,
            backgroundHex,
            extraCss,
            fit.initialScaleText,
            fit.designHeightCssPx.toInt()
        ) {
            thumbnailDocument(component, backgroundHex, extraCss, fit)
        }
        Box(modifier = Modifier.fillMaxSize().background(effectiveBackgroundColor)) {
            AndroidView(
                factory = {
                    WebView(context).apply {
                        webViewClient = object : WebViewClient() { override fun shouldOverrideUrlLoading(view: WebView?, request: android.webkit.WebResourceRequest?): Boolean = true }
                        settings.javaScriptEnabled = false
                        settings.domStorageEnabled = false
                        settings.allowFileAccess = false
                        settings.allowContentAccess = false
                        settings.blockNetworkLoads = true
                        // El meta viewport manda: ancho de diseño fijo y la
                        // escala inicial calculada para esta área concreta.
                        settings.useWideViewPort = true
                        settings.loadWithOverviewMode = false
                        settings.setSupportZoom(false)
                        settings.builtInZoomControls = false
                        settings.displayZoomControls = false
                        settings.textZoom = 100
                        isHorizontalScrollBarEnabled = false
                        isVerticalScrollBarEnabled = false
                        overScrollMode = WebView.OVER_SCROLL_NEVER; isFocusable = false; isClickable = false
                        setBackgroundColor(runCatching { AndroidColor.parseColor(backgroundHex) }.getOrDefault(AndroidColor.TRANSPARENT))
                        tag = htmlDocument
                        loadDataWithBaseURL("https://tallerui.local/", htmlDocument, "text/html", "UTF-8", null)
                    }
                },
                update = { webView ->
                    if (webView.tag != htmlDocument) {
                        webView.tag = htmlDocument
                        webView.loadDataWithBaseURL("https://tallerui.local/", htmlDocument, "text/html", "UTF-8", null)
                    }
                },
                onRelease = { webView -> runCatching { webView.stopLoading(); webView.loadUrl("about:blank"); webView.destroy() } }, modifier = Modifier
                    .fillMaxSize()
                    .testTag("library_thumb_${component.id}")
            )
        }
    }
}

private fun thumbnailDocument(
    component: LibraryComponent,
    backgroundHex: String,
    extraCss: String?,
    fit: PreviewScaling.Fit
): String {
    val foregroundHex = if (isLightHex(backgroundHex)) "#2B2118" else "#F4F5F8"
    val frameCss = """
        body { color: $foregroundHex; }
        img, svg { max-width: 100%; height: auto; }
    """.trimIndent()
    val cssCode = listOf(component.cssSnippet, extraCss.orEmpty(), frameCss)
        .filter { it.isNotBlank() }
        .joinToString("\n")
    return WebBundleHelper.assembleFullHtmlDocument(
        title = component.name,
        htmlBody = component.htmlSnippet,
        cssCode = cssCode,
        jsCode = "",
        viewportWidthPx = fit.designWidthCssPx,
        viewportInitialScale = fit.scale,
        previewHeightCssPx = fit.designHeightCssPx,
        previewBackgroundHex = backgroundHex
    )
}

private fun isLightHex(hex: String): Boolean {
    val clean = hex.trim().removePrefix("#")
    if (clean.length < 6) return false
    val red = clean.substring(0, 2).toIntOrNull(16) ?: return false
    val green = clean.substring(2, 4).toIntOrNull(16) ?: return false
    val blue = clean.substring(4, 6).toIntOrNull(16) ?: return false
    val luminance = (0.299 * red + 0.587 * green + 0.114 * blue) / 255.0
    return luminance > 0.6
}
