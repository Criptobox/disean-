package com.example.util

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import com.example.model.GeneratedWebBundle
import com.example.model.ProjectCategory
import java.io.BufferedOutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream
import java.io.FileOutputStream
import java.io.File

object WebBundleHelper {

    fun assembleFullHtmlDocument(
        title: String,
        htmlBody: String,
        cssCode: String,
        jsCode: String,
        viewportWidthPx: Int? = null, viewportInitialScale: Float? = null, previewHeightCssPx: Float? = null, previewBackgroundHex: String? = null
    ): String {
        val safeTitle = title.ifBlank { "TallerUI Preview" }
            .replace("<", "&lt;")
            .replace(">", "&gt;")

        val viewportContent = if (viewportWidthPx != null) {
            "width=$viewportWidthPx, initial-scale=${viewportInitialScale ?: 1.0f}, user-scalable=no"
        } else {
            "width=device-width, initial-scale=1.0"
        }

        val cleanBody = extractBodyIfFullDoc(htmlBody)
        val extraHeadLinks = extractHeadLinks(htmlBody); val previewCss = if (previewHeightCssPx != null) "html,body{width:${viewportWidthPx ?: 360}px!important;height:${previewHeightCssPx}px!important;max-width:none!important;margin:0!important;padding:0!important;overflow:hidden!important;background:${previewBackgroundHex ?: \"#EFE6D2\"}!important}body{position:relative;display:flex!important;flex-direction:column;align-items:center;justify-content:center}body>*{flex:0 0 auto}" else ""

        return """
            <!DOCTYPE html>
            <html lang="es">
            <head>
              <meta charset="UTF-8" />
              <meta name="viewport" content="$viewportContent" />
              <title>$safeTitle</title>
              $extraHeadLinks
              <style>
                *, *::before, *::after { box-sizing: border-box; }
                html, body { margin: 0; padding: 0; max-width: 100%; overflow-x: hidden; font-family: system-ui, -apple-system, sans-serif; }
                $cssCode $previewCss
              </style>
            </head>
            <body>
              $cleanBody
              <script>
                (function() {
                  try {
                    $jsCode
                  } catch (err) {
                    console.error('TallerUI JS Error:', err && err.message ? err.message : err);
                  }
                })();
              </script>
            </body>
            </html>
        """.trimIndent()
    }

    /**
     * Safely extracts partial htmlCode / cssCode / jsCode from a streaming JSON buffer
     * while the Developer ('Código') agent is still writing tokens, so the IDE Live Preview
     * can render progressive updates in real time.
     */
    fun tryBuildPartialWebBundle(
        partialJson: String,
        title: String,
        prompt: String,
        category: ProjectCategory,
        architectureSummary: String,
        designTokensSummary: String
    ): GeneratedWebBundle? {
        if (partialJson.isBlank()) return null
        val html = extractPartialJsonStringField(partialJson, "htmlCode")
        if (html.length < 24 || !html.contains('<')) return null
        val css = extractPartialJsonStringField(partialJson, "cssCode")
        val js = extractPartialJsonStringField(partialJson, "jsCode")
        return GeneratedWebBundle(
            title = title,
            prompt = prompt,
            category = category,
            architectureSummary = architectureSummary,
            designTokensSummary = designTokensSummary,
            htmlCode = html,
            cssCode = css,
            jsCode = js,
            qaReport = "Generando código en tiempo real...",
            qaScore = 0,
            qaPassed = false
        )
    }

    internal fun extractPartialJsonStringField(json: String, fieldName: String): String {
        val pattern = Regex("\"${Regex.escape(fieldName)}\"\\s*:\\s*\"")
        val match = pattern.find(json) ?: return ""
        val sb = StringBuilder()
        var i = match.range.last + 1
        while (i < json.length) {
            val ch = json[i]
            if (ch == '\\') {
                if (i + 1 >= json.length) break
                val next = json[i + 1]
                when (next) {
                    '"' -> sb.append('"')
                    '\\' -> sb.append('\\')
                    '/' -> sb.append('/')
                    'b' -> sb.append('\b')
                    'f' -> sb.append('\u000C')
                    'n' -> sb.append('\n')
                    'r' -> sb.append('\r')
                    't' -> sb.append('\t')
                    'u' -> {
                        if (i + 5 < json.length) {
                            val hex = json.substring(i + 2, i + 6)
                            val code = hex.toIntOrNull(16)
                            if (code != null) {
                                sb.append(code.toChar())
                                i += 4
                            }
                        } else {
                            break
                        }
                    }
                    else -> sb.append(next)
                }
                i += 2
            } else if (ch == '"') {
                break
            } else {
                sb.append(ch)
                i++
            }
        }
        return sb.toString()
    }

    fun shareHtmlBundle(context: Context, bundle: GeneratedWebBundle): Result<Unit> {
        return try {
            val exportDir = File(context.cacheDir, "exports").apply { mkdirs() }
            val safeFileName = bundle.title
                .lowercase()
                .replace(Regex("[^a-z0-9]+"), "_")
                .trim('_')
                .ifBlank { "tallerui_web" } + ".html"

            val outFile = File(exportDir, safeFileName)
            val fullHtml = assembleFullHtmlDocument(
                title = bundle.title,
                htmlBody = bundle.htmlCode,
                cssCode = bundle.cssCode,
                jsCode = bundle.jsCode
            )
            outFile.writeText(fullHtml, Charsets.UTF_8)

            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                outFile
            )
            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/html"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_SUBJECT, bundle.title)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            val chooser = Intent.createChooser(sendIntent, "Exportar ${bundle.title}")
            chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(chooser)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Exporta el proyecto como ZIP con los tres archivos SEPARADOS (index.html, styles.css,
     * script.js) más un README corto.
     *
     * Por qué separado y no el HTML único que ya compartimos: el HTML único es para
     * enseñar el resultado; el ZIP es para seguir trabajando. Quien lo abra en VS Code
     * quiere tres archivos que pueda editar, no uno de 40 KB con todo dentro.
     *
     * Sin dependencias: `java.util.zip` de la stdlib. Se escribe en cacheDir y se comparte
     * con FileProvider, igual que el HTML, así que no hace falta ningún permiso nuevo.
     */
    fun shareZipBundle(context: Context, bundle: GeneratedWebBundle): Result<Unit> {
        return try {
            val exportDir = File(context.cacheDir, "exports").apply { mkdirs() }
            val base = bundle.title
                .lowercase()
                .replace(Regex("[^a-z0-9]+"), "_")
                .trim('_')
                .ifBlank { "tallerui_web" }
            val zipFile = File(exportDir, "$base.zip")

            val htmlDoc = assembleFullHtmlDocument(
                title = bundle.title,
                htmlBody = bundle.htmlCode,
                cssCode = bundle.cssCode,
                jsCode = bundle.jsCode
            )
            // En el ZIP el CSS y el JS van fuera: index.html los referencia.
            val indexHtml = htmlDoc
                .replace(Regex("(?is)<style>.*?</style>"), "<link rel=\"stylesheet\" href=\"styles.css\">")
                .replace(Regex("(?is)<script>.*?</script>"), "<script src=\"script.js\" defer></script>")

            val readme = buildString {
                appendLine("# ${bundle.title}")
                appendLine()
                appendLine("Proyecto generado con TallerUI.")
                appendLine()
                appendLine("## Cómo verlo")
                appendLine("Abre `index.html` en el navegador. No necesita servidor ni instalar nada.")
                appendLine()
                appendLine("## Archivos")
                appendLine("- `index.html` — estructura y contenido")
                appendLine("- `styles.css` — estilos (${bundle.cssCode.length} caracteres)")
                appendLine("- `script.js` — interacción (${bundle.jsCode.length} caracteres)")
            }

            ZipOutputStream(BufferedOutputStream(FileOutputStream(zipFile))).use { zip ->
                fun add(nombre: String, contenido: String) {
                    zip.putNextEntry(ZipEntry(nombre))
                    zip.write(contenido.toByteArray(Charsets.UTF_8))
                    zip.closeEntry()
                }
                add("index.html", indexHtml)
                add("styles.css", bundle.cssCode)
                add("script.js", bundle.jsCode.ifBlank { "// Sin JavaScript adicional\n" })
                add("README.md", readme)
            }

            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                zipFile
            )
            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                type = "application/zip"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_SUBJECT, bundle.title)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            val chooser = Intent.createChooser(sendIntent, "Exportar ${bundle.title} (.zip)")
            chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(chooser)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun extractBodyIfFullDoc(rawHtml: String): String {
        val bodyStart = rawHtml.indexOf("<body", ignoreCase = true)
        if (bodyStart == -1) return rawHtml
        val openEnd = rawHtml.indexOf('>', bodyStart)
        val bodyClose = rawHtml.lastIndexOf("</body>", ignoreCase = true)
        return if (openEnd != -1 && bodyClose > openEnd) {
            rawHtml.substring(openEnd + 1, bodyClose).trim()
        } else {
            rawHtml
        }
    }

    private fun extractHeadLinks(rawHtml: String): String {
        val matches = Regex("<(script|link)\\b[^>]*tailwind[^>]*>(</script>)?", RegexOption.IGNORE_CASE)
            .findAll(rawHtml)
            .map { it.value }
            .toList()
        return matches.joinToString("\n")
    }
}
