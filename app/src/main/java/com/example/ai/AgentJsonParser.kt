package com.example.ai

import org.json.JSONObject

/**
 * Extrae el primer objeto JSON de la respuesta cruda de un agente.
 *
 * Los modelos a veces envuelven el JSON en vallas de markdown (```json ... ```)
 * o le añaden una frase antes y otra después. org.json es estricto: un solo
 * carácter de más y la respuesta entera se pierde como "fallo de esquema",
 * gastando una ejecución completa por algo que sí contenía el JSON.
 *
 * Estrategia, en orden:
 *  1. El texto tal cual (el caso bueno).
 *  2. El contenido de la primera valla de markdown, con o sin lenguaje.
 *  3. Del primer `{` al último `}` (prosa alrededor).
 *
 * Devuelve null si no hay JSON recuperable: el llamador registra el fallo de
 * esquema con el texto crudo y relanza.
 */
object AgentJsonParser {

    fun extract(raw: String?): JSONObject? {
        if (raw.isNullOrBlank()) return null
        val trimmed = raw.trim()

        // 1) Respuesta limpia: sin tocar nada.
        runCatching { return JSONObject(trimmed) }

        // 2) Valla de markdown: ```json ... ``` (con o sin lenguaje).
        val fence = Regex("```(?:json)?\\s*([\\s\\S]*?)\\s*```", RegexOption.IGNORE_CASE)
            .find(trimmed)?.groupValues?.get(1)?.trim()
        if (!fence.isNullOrBlank()) {
            runCatching { return JSONObject(fence) }
        }

        // 3) Prosa alrededor: del primer { al último }.
        val start = trimmed.indexOf('{')
        val end = trimmed.lastIndexOf('}')
        if (start >= 0 && end > start) {
            runCatching { return JSONObject(trimmed.substring(start, end + 1)) }
        }

        return null
    }
}
