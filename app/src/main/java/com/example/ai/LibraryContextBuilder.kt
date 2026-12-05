package com.example.ai

import com.example.model.LibraryComponent

/**
 * Construye el contexto de biblioteca que recibe el Arquitecto.
 *
 * El problema que resuelve: antes se volcaban 5 piezas con 1 500 caracteres de HTML
 * y 1 000 de CSS cada una — unos 12 000 caracteres de prompt para enseñar CINCO
 * diseños de un catálogo de 695. Caro, y el modelo apenas aprovechaba dos.
 *
 * Ahora hay dos niveles:
 *
 *  1. **Índice compacto** (esto): qué hay disponible, en una línea por pieza. Cabe el
 *     catálogo entero en el prompt por menos de lo que costaban cinco piezas.
 *  2. **Contrato de extracción**: el modelo pide las piezas que quiere por id y el
 *     código se encarga de traerlas. Lo que no pide, no viaja.
 *
 * El resultado práctico es que el Arquitecto puede *elegir* de verdad —ve 695
 * opciones— en vez de heredar lo que el Bibliotecario hubiera elegido por él.
 */
object LibraryContextBuilder {

    /** Cuántas líneas de índice como máximo: más que esto y el prompt se hincha. */
    private const val MAX_INDEX_LINES = 220

    /**
     * Índice agrupado por categoría. Se listan primero las piezas más usadas
     * (el feedback loop de `usageCount`), luego el resto. Si hay demasiadas,
     * se recortan por categoría en partes iguales para que ninguna desaparezca.
     */
    fun buildIndex(
        catalog: List<LibraryComponent>,
        maxLines: Int = MAX_INDEX_LINES,
        categoryHint: String? = null
    ): String {
        if (catalog.isEmpty()) return "La biblioteca está vacía."

        val porCategoria = catalog.groupBy { it.parsedCategory().label }

        // Reparto justo: cada categoría recibe al menos una cuota mínima y el resto
        // se reparte según cuántas piezas tenga.
        val cupoPorCategoria = (maxLines / porCategoria.size).coerceAtLeast(6)

        return buildString {
            appendLine("BIBLIOTECA DISPONIBLE (${catalog.size} piezas). Formato: id · nombre · variante")
            if (categoryHint != null) {
                appendLine("La categoría del proyecto es «$categoryHint»: estas piezas encajan especialmente.")
            }
            porCategoria.entries.sortedBy { it.key }.forEach { (categoria, piezas) ->
                appendLine()
                appendLine("[$categoria] ${piezas.size} piezas")
                // Las más usadas primero: es el feedback loop funcionando.
                piezas.sortedWith(
                    compareByDescending<LibraryComponent> { it.usageCount }
                        .thenBy { it.name }
                ).take(cupoPorCategoria).forEach { p ->
                    append("  ${p.id} · ${p.name}")
                    if (p.variantTag.isNotBlank()) append(" · ${p.variantTag}")
                    appendLine()
                }
            }
            appendLine()
            appendLine(
                "Para usar una pieza concreta, pídela por su id en el campo `requestedComponentIds` " +
                    "(máximo 6). Recibirás su HTML/CSS/JS completos. Si no pides ninguna, se usarán " +
                    "las que el Bibliotecario haya preseleccionado."
            )
        }.trim()
    }

    /**
     * Bloque con el **código completo** de las piezas solicitadas. Este es el que
     * sustituye al volcado masivo: solo viaja lo que el modelo pidió.
     */
    fun buildFullSnippets(
        components: List<LibraryComponent>,
        maxHtmlChars: Int = 4_000,
        maxCssChars: Int = 2_500,
        maxJsChars: Int = 1_500
    ): String {
        if (components.isEmpty()) return "Ninguna pieza solicitada."
        return components.joinToString("\n\n") { comp ->
            buildString {
                appendLine("=== ${comp.id} · ${comp.name} (${comp.parsedCategory().label}) ===")
                appendLine("Descripción: ${comp.description}")
                if (comp.variantTag.isNotBlank()) appendLine("Variante: ${comp.variantTag}")
                appendLine("HTML:")
                appendLine(comp.htmlSnippet.take(maxHtmlChars))
                appendLine("CSS:")
                appendLine(comp.cssSnippet.take(maxCssChars))
                if (comp.jsSnippet.isNotBlank()) {
                    appendLine("JS:")
                    appendLine(comp.jsSnippet.take(maxJsChars))
                }
            }
        }
    }

    /**
     * Contexto completo del catálogo para los agentes que NO son el Arquitecto.
     *
     * Los demás agentes (Diseñador, Desarrollador, QA, Crítico) no necesitan elegir:
     * necesitan el código exacto de lo elegido. Así que reciben el bloque completo
     * de las piezas seleccionadas, sin índice.
     */
    fun buildSelectedContext(
        selected: List<LibraryComponent>,
        totalInCatalog: Int
    ): String {
        if (selected.isEmpty()) {
            return "No se seleccionó ninguna pieza de biblioteca. Diseña desde cero, sin plantillas."
        }
        return buildString {
            appendLine(
                "PIEZAS DE BIBLIOTECA SELECCIONADAS (${selected.size} de $totalInCatalog disponibles). " +
                    "Debes reutilizar su estructura y su lenguaje visual, adaptándolas al brief."
            )
            appendLine()
            append(buildFullSnippets(selected))
        }
    }

    /** Resume las variantes presentes, para activar skills por disparador. */
    fun variantTagsOf(components: List<LibraryComponent>): Set<String> =
        components.map { it.variantTag }.filter { it.isNotBlank() }.toSet()
}
