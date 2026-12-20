package com.example.ui.components

import android.graphics.Color as AndroidColor
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.model.LibraryCategory
import com.example.model.LibraryComponent
import com.example.util.WebBundleHelper

/**
 * Miniatura viva de un componente de la biblioteca.
 *
 * No usa capturas PNG: monta el HTML/CSS real del snippet en un WebView aislado y lo
 * escala con `graphicsLayer` hasta el tamaño de la tarjeta. Ventajas:
 *  - La miniatura siempre coincide con lo que el agente recibirá en el prompt.
 *  - Un componente nuevo (del usuario o de la IA) tiene miniatura al instante.
 *  - Cero assets que versionar o regenerar.
 *
 * Coste controlado:
 *  - `javaScriptEnabled = false`: la miniatura es solo CSS (más rápida y predecible).
 *  - `blockNetworkLoads = true`: ningún snippet puede pedir red desde la biblioteca.
 *  - Se usa SIEMPRE dentro de un LazyColumn con `key`, así que solo existen WebViews
 *    para las tarjetas visibles (4-6 como máximo) y se destruyen con `onRelease`.
 *
 * Si en el futuro se quiere scroll aún más fluido en gama muy baja, el siguiente paso
 * es cachear un Bitmap por `component.id + hash(snippets)`; queda documentado en
 * PROPUESTA-MEJORAS.md.
 */
@Composable
fun LibraryThumbnail(
    component: LibraryComponent,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 12.dp,
    renderWidthDp: Float = 390f
, backgroundHex: String = "#0C0D11", extraCss: String = "") {
    val context = LocalContext.current
    // Las pantallas completas de app miden 560 px de alto: se recortan desde arriba
    // (como una miniatura de Figma) en vez de centrarse, para que se vea la cabecera.
    val isAppScreen = remember(component.id) {
        runCatching { component.parsedCategory() == LibraryCategory.APP_SCREENS }.getOrDefault(false)
    }
    val htmlDocument = remember(component.id, component.htmlSnippet, component.cssSnippet, isAppScreen, backgroundHex, extraCss, renderWidthDp) {
        thumbnailDocument(component, isAppScreen, backgroundHex, extraCss, renderWidthDp)
    }

    BoxWithConstraints(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(Color(AndroidColor.parseColor(backgroundHex))),
        contentAlignment = Alignment.TopStart
    ) {
        val cardWidthDp = if (maxWidth.value.isFinite() && maxWidth.value > 0f) maxWidth.value else renderWidthDp
        val cardHeightDp = if (maxHeight.value.isFinite() && maxHeight.value > 0f) maxHeight.value else 210f
        val previewLayout = PreviewScaling.layout(cardWidthDp, cardHeightDp, renderWidthDp)
        val scale = previewLayout.scale

        AndroidView(
            modifier = Modifier
                .requiredWidth(previewLayout.renderWidthDp.dp)
                .requiredHeight(previewLayout.renderHeightDp.dp)
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                    transformOrigin = TransformOrigin(0f, 0f)
                }
                .testTag("library_thumb_${component.id}"),
            factory = { ctx ->
                WebView(ctx).apply {
                    setBackgroundColor(AndroidColor.parseColor(backgroundHex))
                    settings.javaScriptEnabled = false
                    settings.blockNetworkLoads = true
                    settings.allowFileAccess = false
                    settings.allowContentAccess = false
                    settings.loadWithOverviewMode = false
                    settings.useWideViewPort = false
                    isVerticalScrollBarEnabled = false
                    isHorizontalScrollBarEnabled = false
                    isFocusable = false
                    isClickable = false
                    webViewClient = object : WebViewClient() {
                        override fun shouldOverrideUrlLoading(
                            view: WebView?,
                            request: android.webkit.WebResourceRequest?
                        ): Boolean = true
                    }
                    tag = htmlDocument
                    loadDataWithBaseURL(
                        "https://tallerui.local/",
                        htmlDocument,
                        "text/html",
                        "UTF-8",
                        null
                    )
                }
            },
            update = { webView ->
            if (webView.tag != htmlDocument) {
                webView.tag = htmlDocument
                webView.loadDataWithBaseURL("https://tallerui.local/", htmlDocument, "text/html", "UTF-8", null)
            }
        },
        onRelease = { webView ->
                runCatching {
                    webView.stopLoading()
                    webView.loadUrl("about:blank")
                    webView.destroy()
                }
            }
        )
    }
}

/**
 * Documento mínimo para la miniatura: fondo del estudio, contenido centrado y el CSS
 * del propio componente. El JS se omite a propósito.
 */
private fun thumbnailDocument(component: LibraryComponent, appScreen: Boolean = false, backgroundHex: String = "#0C0D11", extraCss: String = "", renderWidthDp: Float = 390f): String {
    val frameCss = if (appScreen) {
        """
            html, body {
              background: $backgroundHex !important;
              color: #F4F5F8;
              padding: 6px 0 0 0 !important;
              min-height: 100vh;
              display: flex;
              align-items: flex-start;
              justify-content: center; overflow: hidden; box-sizing: border-box;
            }
        """
    } else {
        """
            html, body {
              background: $backgroundHex !important;
              color: #F4F5F8;
              padding: 10px 8px !important;
              min-height: 100vh;
              display: flex;
              align-items: center;
              justify-content: center; overflow: hidden; box-sizing: border-box;
            }
        """
    }
    return WebBundleHelper.assembleFullHtmlDocument(
        title = component.name,
        htmlBody = component.htmlSnippet,
        cssCode = """
            ${frameCss.trimIndent()}
            img, svg { max-width: 100%; }
            ${component.cssSnippet}
body > * { max-width: 100%; box-sizing: border-box; }
            $extraCss
        """.trimIndent(),
        jsCode = "",
        viewportWidthPx = renderWidthDp.toInt().coerceAtLeast(1)
    )
}
