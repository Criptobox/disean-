package com.example.data

import android.content.Context
import androidx.sqlite.db.SupportSQLiteDatabase
import androidx.sqlite.db.SupportSQLiteOpenHelper
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

/**
 * Las migraciones de Room 1→5 ejecutadas sobre el esquema anterior de cada
 * versión. Son los mismos SQL que corre la app al actualizar; si alguien toca
 * una migración o una entidad borra una columna por error, estos tests lo
 * cazan en CI antes de que llegue a un móvil con datos.
 *
 * Cada versión antigua se recrea aquí como "foto" mínima del esquema que esa
 * migración espera encontrar; el SQL de las migraciones es el real de
 * [TallerDatabase].
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class TallerDatabaseMigrationTest {

    // ── fotos de los esquemas antiguos ─────────────────────────────────────

    /** v1-v2: projects y agent_settings sin las columnas del Crítico ni del Investigador. */
    private fun crearProyectosV1(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE projects (
                id TEXT NOT NULL PRIMARY KEY,
                title TEXT NOT NULL,
                prompt TEXT NOT NULL,
                category TEXT NOT NULL,
                architectureSummary TEXT NOT NULL,
                designTokensSummary TEXT NOT NULL,
                htmlCode TEXT NOT NULL,
                cssCode TEXT NOT NULL,
                jsCode TEXT NOT NULL,
                qaReport TEXT NOT NULL,
                qaPassed INTEGER NOT NULL,
                createdAtMillis INTEGER NOT NULL,
                updatedAtMillis INTEGER NOT NULL
            )
            """.trimIndent()
        )
        db.execSQL(
            """
            CREATE TABLE agent_settings (
                id TEXT NOT NULL PRIMARY KEY,
                cssStrategy TEXT NOT NULL,
                defaultThemeMode TEXT NOT NULL,
                contentLanguage TEXT NOT NULL,
                accessibilityStrictness TEXT NOT NULL,
                customArchitectRules TEXT NOT NULL,
                customDesignerRules TEXT NOT NULL,
                customDevRules TEXT NOT NULL,
                customQaRules TEXT NOT NULL,
                updatedAtMillis INTEGER NOT NULL
            )
            """.trimIndent()
        )
    }

    /** v1-v2: library_items sin la metadata añadida en v3. */
    private fun crearLibraryItemsV2(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE library_items (
                id TEXT NOT NULL PRIMARY KEY,
                name TEXT NOT NULL,
                category TEXT NOT NULL,
                description TEXT NOT NULL,
                htmlSnippet TEXT NOT NULL,
                cssSnippet TEXT NOT NULL,
                jsSnippet TEXT NOT NULL,
                createdAtMillis INTEGER NOT NULL,
                updatedAtMillis INTEGER NOT NULL
            )
            """.trimIndent()
        )
    }

    // ── utilidades ─────────────────────────────────────────────────────────

    /** Base SQLite en memoria con el esquema inicial que indica [esquema]. */
    private fun abrirDb(version: Int, esquema: (SupportSQLiteDatabase) -> Unit): SupportSQLiteDatabase {
        val context: Context = RuntimeEnvironment.getApplication()
        val configuration = SupportSQLiteOpenHelper.Configuration.builder(context)
            .name(null)
            .callback(object : SupportSQLiteOpenHelper.Callback(version) {
                override fun onCreate(db: SupportSQLiteDatabase) {
                    esquema(db)
                }

                override fun onUpgrade(db: SupportSQLiteDatabase, oldVersion: Int, newVersion: Int) {
                    // Las migraciones se ejecutan a mano en cada test.
                }
            })
            .build()
        return FrameworkSQLiteOpenHelperFactory().create(configuration).writableDatabase
    }

    private fun columnas(db: SupportSQLiteDatabase, tabla: String): Set<String> =
        db.query("PRAGMA table_info($tabla)").use { cursor ->
            val idx = cursor.getColumnIndexOrThrow("name")
            val resultado = mutableSetOf<String>()
            while (cursor.moveToNext()) resultado += cursor.getString(idx)
            resultado
        }

    private fun filas(db: SupportSQLiteDatabase, sql: String): Int =
        db.query(sql).use { cursor ->
            val idx = cursor.getColumnIndexOrThrow("n")
            cursor.moveToFirst()
            cursor.getInt(idx)
        }

    // ── tests ──────────────────────────────────────────────────────────────

    @Test
    fun `migracion 1 a 2 anade las columnas del critico`() {
        val db = abrirDb(1, ::crearProyectosV1)

        TallerDatabase.MIGRATION_1_2.migrate(db)

        assertTrue(
            columnas(db, "projects")
                .containsAll(listOf("criticVerdict", "criticScore", "criticReport"))
        )
        assertTrue(columnas(db, "agent_settings").contains("customCriticRules"))
        db.close()
    }

    @Test
    fun `migracion 2 a 3 anade la metadata de biblioteca`() {
        val db = abrirDb(2, ::crearLibraryItemsV2)

        TallerDatabase.MIGRATION_2_3.migrate(db)

        assertTrue(
            columnas(db, "library_items").containsAll(
                listOf("targetPlatform", "variantTag", "source", "isFavorite", "usageCount", "deletedAtMillis")
            )
        )
        db.close()
    }

    @Test
    fun `migracion 3 a 4 crea las tablas del log de ejecuciones`() {
        val db = abrirDb(3) { /* el log no existía: no hay esquema previo que crear */ }

        TallerDatabase.MIGRATION_3_4.migrate(db)

        assertEquals(
            1,
            filas(db, "SELECT COUNT(*) AS n FROM sqlite_master WHERE type='table' AND name='agent_runs'")
        )
        assertEquals(
            1,
            filas(db, "SELECT COUNT(*) AS n FROM sqlite_master WHERE type='table' AND name='agent_run_events'")
        )
        assertEquals(
            1,
            filas(db, "SELECT COUNT(*) AS n FROM sqlite_master WHERE type='index' AND name='index_agent_run_events_runId'")
        )
        assertTrue(
            columnas(db, "agent_run_events")
                .containsAll(listOf("runId", "sequence", "kind", "agentRole", "payload", "truncated"))
        )
        db.close()
    }

    @Test
    fun `migracion 4 a 5 anade los ajustes del investigador`() {
        val db = abrirDb(4, ::crearProyectosV1) // agent_settings existe desde v1

        TallerDatabase.MIGRATION_4_5.migrate(db)

        val ajustes = columnas(db, "agent_settings")
        assertTrue(ajustes.contains("webResearchEnabled"))
        assertTrue(ajustes.contains("visualStyle"))
        db.close()
    }

    @Test
    fun `el camino completo 1 a 5 deja el esquema esperado`() {
        val db = abrirDb(1) { crearProyectosV1(it); crearLibraryItemsV2(it) }

        TallerDatabase.MIGRATION_1_2.migrate(db)
        TallerDatabase.MIGRATION_2_3.migrate(db)
        TallerDatabase.MIGRATION_3_4.migrate(db)
        TallerDatabase.MIGRATION_4_5.migrate(db)

        assertTrue(
            columnas(db, "agent_settings")
                .containsAll(listOf("customCriticRules", "webResearchEnabled", "visualStyle"))
        )
        assertTrue(columnas(db, "library_items").contains("deletedAtMillis"))
        assertEquals(
            1,
            filas(db, "SELECT COUNT(*) AS n FROM sqlite_master WHERE type='table' AND name='agent_runs'")
        )
        db.close()
    }
}
