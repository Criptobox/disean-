package com.example.ai

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * El parser de respuestas de los agentes: JSON limpio, con vallas de markdown
 * o con prosa alrededor. Si una respuesta válida se pierde por formato, aquí
 * es donde se nota primero.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class AgentJsonParserTest {

    @Test
    fun `json limpio se parsea tal cual`() {
        val parsed = AgentJsonParser.extract("""{"htmlCode":"<p>hola</p>"}""")

        assertEquals("<p>hola</p>", parsed?.optString("htmlCode"))
    }

    @Test
    fun `valla de markdown json se desenvuelve`() {
        val raw = "```json\n{\"cssCode\":\"body{}\"}\n```"

        assertEquals("body{}", AgentJsonParser.extract(raw)?.optString("cssCode"))
    }

    @Test
    fun `valla sin lenguaje tambien vale`() {
        val raw = "```\n{\"jsCode\":\"console.log(1)\"}\n```"

        assertEquals("console.log(1)", AgentJsonParser.extract(raw)?.optString("jsCode"))
    }

    @Test
    fun `prosa alrededor del json no lo rompe`() {
        val raw = "Claro, aquí tienes el resultado:\n{\"htmlCode\":\"<div/>\"}\nCualquier cosa."

        assertEquals("<div/>", AgentJsonParser.extract(raw)?.optString("htmlCode"))
    }

    @Test
    fun `null vacio y basura devuelven null`() {
        assertNull(AgentJsonParser.extract(null))
        assertNull(AgentJsonParser.extract(""))
        assertNull(AgentJsonParser.extract("   "))
        assertNull(AgentJsonParser.extract("no hay json aqui"))
        assertNull(AgentJsonParser.extract("{\"abierto\":"))
    }

    @Test
    fun `objeto con llaves dentro de strings no confunde al parser`() {
        // Con JSON limpio no se recorta nada: el parseo directo es la primera vía.
        val raw = """{"htmlCode":"<p>adios}</p>","cssCode":""}"""
        assertEquals("<p>adios}</p>", AgentJsonParser.extract(raw)?.optString("htmlCode"))
    }
}
