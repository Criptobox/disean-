package com.example.ai.router

import com.example.model.AgentRole
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Cadena de fallback del router: la nota de traspaso de contexto entre
 * proveedores y el parseo de la cadena configurada en Ajustes. Todo puro, sin
 * Android ni red.
 */
class AiHandoffTest {

    private val fallo = AiAttempt(
        "gemini", "gemini-3.8-flash", AiAttemptStatus.FAILED, "429 Too Many Requests"
    )

    @Test
    fun `la nota de traspaso incluye el proveedor que fallo`() {
        val nota = AiHandoff.note(fallo, null)

        assertTrue(nota.startsWith("[Nota de traspaso del router]"))
        assertTrue(nota.contains("gemini"))
        assertTrue(nota.contains("429 Too Many Requests"))
    }

    @Test
    fun `sin proveedor previo la nota sigue siendo valida`() {
        val nota = AiHandoff.note(null, null)

        assertTrue(nota.contains("Eres el modelo de relevo"))
        assertFalse(nota.contains("null"))
    }

    @Test
    fun `el resumen de trabajo previo viaja en la nota`() {
        val nota = AiHandoff.note(fallo, "Arquitecto ya definió 3 secciones")

        assertTrue(nota.contains("Trabajo ya realizado: Arquitecto ya definió 3 secciones"))
    }

    @Test
    fun `la instruccion de sistema pide solo json`() {
        val instruccion = AiHandoff.systemInstructionFor(AgentRole.DEVELOPER)

        assertTrue(instruccion.contains(AgentRole.DEVELOPER.title))
        assertTrue(instruccion.contains("JSON"))
    }

    @Test
    fun `parseo de la cadena de fallback`() {
        assertEquals(ChainEntry("groq", "llama-3-70b"), ChainEntry.parse("groq:llama-3-70b"))
        assertNull(ChainEntry.parse("groq"))
        assertNull(ChainEntry.parse("groq:modelo:extra"))
        assertNull(ChainEntry.parse(":modelo"))
        assertNull(ChainEntry.parse("groq:"))
        assertNull(ChainEntry.parse(""))
    }
}
