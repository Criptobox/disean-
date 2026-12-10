package com.example.update

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * Parseo de `update.json`: es el archivo que publica el workflow junto al APK
 * y el que la app descarga para ofrecer actualizaciones. Si el formato cambia,
 * estos tests lo cazan antes de que llegue al móvil.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class UpdateCheckerParseTest {

    @Test
    fun `parsea un manifiesto completo`() {
        val body = """
            {
              "versionCode": 14,
              "versionName": "1.9.3",
              "apkUrl": "https://example.com/TallerUI-v1.9.3.apk",
              "changelog": ["Primera novedad", "Segunda novedad"],
              "mandatory": true
            }
        """.trimIndent()

        val info = UpdateChecker.parse(body)

        assertEquals(14, info?.versionCode)
        assertEquals("1.9.3", info?.versionName)
        assertEquals("https://example.com/TallerUI-v1.9.3.apk", info?.apkUrl)
        assertEquals(listOf("Primera novedad", "Segunda novedad"), info?.changelog)
        assertTrue(info?.mandatory == true)
    }

    @Test
    fun `acepta changelog como string ademas de como array`() {
        // El workflow escribe "changelog": "texto", no un array: la app debe
        // mostrarlo igualmente en el diálogo de actualización.
        val body = """
            {
              "versionCode": 14,
              "apkUrl": "https://example.com/app.apk",
              "changelog": "Correcciones de calidad y seguridad."
            }
        """.trimIndent()

        val info = UpdateChecker.parse(body)

        assertEquals(listOf("Correcciones de calidad y seguridad."), info?.changelog)
        assertFalse(info?.mandatory ?: true)
    }

    @Test
    fun `sin apkUrl no hay actualizacion`() {
        assertNull(UpdateChecker.parse("""{"versionCode": 14}"""))
    }

    @Test
    fun `versionCode cero o negativo no cuenta`() {
        assertNull(UpdateChecker.parse("""{"versionCode": 0, "apkUrl": "https://x/a.apk"}"""))
        assertNull(UpdateChecker.parse("""{"versionCode": -1, "apkUrl": "https://x/a.apk"}"""))
    }

    @Test
    fun `json roto o vacio devuelve null en vez de reventar`() {
        assertNull(UpdateChecker.parse("esto no es json"))
        assertNull(UpdateChecker.parse(""))
    }
}
