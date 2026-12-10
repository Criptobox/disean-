package com.example.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Index
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "projects")
data class WebProjectEntity(
    @PrimaryKey val id: String,
    val title: String,
    val prompt: String,
    val category: String,
    val architectureSummary: String,
    val designTokensSummary: String,
    val htmlCode: String,
    val cssCode: String,
    val jsCode: String,
    val qaReport: String,
    val qaPassed: Boolean,
    val criticVerdict: String = "",
    val criticScore: Int = 0,
    val criticReport: String = "",
    val createdAtMillis: Long,
    val updatedAtMillis: Long
)

@Entity(tableName = "library_items")
data class LibraryComponentEntity(
    @PrimaryKey val id: String,
    val name: String,
    val category: String,
    val description: String,
    val htmlSnippet: String,
    val cssSnippet: String,
    val jsSnippet: String,
    val createdAtMillis: Long,
    val updatedAtMillis: Long,
    // v3: metadata que antes se perdía al guardar un componente del catálogo
    val targetPlatform: String = "WEB_AND_APK",
    val variantTag: String = "",
    val source: String = "USER",
    val isFavorite: Boolean = false,
    val usageCount: Int = 0,
    val deletedAtMillis: Long = 0L
)

@Entity(tableName = "agent_settings")
data class AgentTeamSettingsEntity(
    @PrimaryKey val id: String = "default",
    val cssStrategy: String,
    val defaultThemeMode: String,
    val contentLanguage: String,
    val accessibilityStrictness: String,
    val customArchitectRules: String,
    val customDesignerRules: String,
    val customDevRules: String,
    val customQaRules: String,
    val customCriticRules: String = "",
    /** v5: interruptor del Investigador web (Google Search en servidor). */
    val webResearchEnabled: Boolean = true,
    /** v5: dirección de arte del proyecto (ProjectVisualStyle.name). */
    val visualStyle: String = "AUTO",
    val updatedAtMillis: Long
)


/**
 * Cabecera de una ejecución del equipo de agentes.
 *
 * Se guarda aquí —y no solo en memoria— porque el log se consulta días después:
 * «¿por qué falló la generación de ayer?» necesita sobrevivir a cerrar la app.
 */
@Entity(tableName = "agent_runs")
data class AgentRunEntity(
    @PrimaryKey val id: String,
    val title: String,
    val prompt: String,
    val category: String,
    val modelName: String,
    val startedAtMillis: Long,
    val finishedAtMillis: Long,
    val status: String,
    val errorMessage: String,
    val projectId: String,
    /** Ids separados por coma: Room no guarda listas sin converter. */
    val usedComponentIds: String,
    val eventCount: Int
)

/**
 * Un evento del log. Append-only: solo se insertan, nunca se actualizan (salvo
 * cerrar la ejecución en la cabecera). `sequence` ordena dentro de la ejecución.
 */
@Entity(
    tableName = "agent_run_events",
    indices = [Index("runId")]
)
data class AgentRunEventEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val runId: String,
    val sequence: Int,
    val kind: String,
    val agentRole: String,
    val timestampMillis: Long,
    val durationMillis: Long,
    val payload: String,
    val payloadSizeChars: Int,
    val truncated: Boolean
)

@Dao
interface StudioDao {
    @Query("SELECT * FROM projects ORDER BY updatedAtMillis DESC")
    fun observeProjects(): Flow<List<WebProjectEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProject(project: WebProjectEntity)

    @Query("DELETE FROM projects WHERE id = :projectId")
    suspend fun deleteProjectById(projectId: String)

    /** Solo las piezas vivas: las que tienen deletedAtMillis == 0. */
    @Query("SELECT * FROM library_items WHERE deletedAtMillis = 0 ORDER BY updatedAtMillis DESC")
    fun observeLibraryItems(): Flow<List<LibraryComponentEntity>>

    /** Papelera, por si se quiere una pantalla de recuperación. */
    @Query("SELECT * FROM library_items WHERE deletedAtMillis > 0 ORDER BY deletedAtMillis DESC")
    fun observeDeletedLibraryItems(): Flow<List<LibraryComponentEntity>>

    @Query("SELECT * FROM library_items WHERE id = :itemId LIMIT 1")
    suspend fun getLibraryItemById(itemId: String): LibraryComponentEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLibraryItem(item: LibraryComponentEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLibraryItems(items: List<LibraryComponentEntity>)

    @Query("SELECT COUNT(*) FROM library_items")
    suspend fun countLibraryItems(): Int

    @Query("SELECT COUNT(*) FROM library_items WHERE source = :source")
    suspend fun countLibraryItemsBySource(source: String): Int

    /**
     * Ids de todo lo que vino del catálogo, incluidos los marcados como borrados.
     * Se usan para sembrar solo las piezas nuevas sin resucitar las que el usuario borró.
     */
    @Query("SELECT id FROM library_items WHERE source = 'CATALOG'")
    suspend fun catalogIds(): List<String>

    /** Borrado real (se usa solo desde la papelera). */
    @Query("DELETE FROM library_items WHERE id = :itemId")
    suspend fun deleteLibraryItemById(itemId: String)

    /** Borrado recuperable: la fila se queda pero deja de listarse. */
    @Query("UPDATE library_items SET deletedAtMillis = :timestamp, updatedAtMillis = :timestamp WHERE id = :itemId")
    suspend fun softDeleteLibraryItemById(itemId: String, timestamp: Long)

    @Query("UPDATE library_items SET deletedAtMillis = 0, updatedAtMillis = :timestamp WHERE id = :itemId")
    suspend fun restoreLibraryItemById(itemId: String, timestamp: Long)

    @Query("DELETE FROM library_items WHERE deletedAtMillis > 0 AND deletedAtMillis < :cutoffMillis")
    suspend fun purgeDeletedBefore(cutoffMillis: Long)

    @Query("UPDATE library_items SET isFavorite = :favorite, updatedAtMillis = :timestamp WHERE id = :itemId")
    suspend fun setLibraryItemFavorite(itemId: String, favorite: Boolean, timestamp: Long)

    /** Feedback loop: cuántas veces el equipo ha usado esta pieza. */
    @Query("UPDATE library_items SET usageCount = usageCount + 1 WHERE id IN (:itemIds)")
    suspend fun incrementUsageCount(itemIds: List<String>)


    // ─────────────────────── log de ejecuciones ───────────────────────

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAgentRun(run: AgentRunEntity)

    @Query("UPDATE agent_runs SET status = :status, finishedAtMillis = :finishedAt, errorMessage = :errorMessage, projectId = :projectId, eventCount = (SELECT COUNT(*) FROM agent_run_events WHERE runId = :runId) WHERE id = :runId")
    suspend fun finishAgentRun(
        runId: String,
        status: String,
        finishedAt: Long,
        errorMessage: String,
        projectId: String
    )

    @Query("SELECT * FROM agent_runs ORDER BY startedAtMillis DESC LIMIT :limit")
    fun observeAgentRuns(limit: Int = 100): Flow<List<AgentRunEntity>>

    /** Lectura puntual (no Flow) para recargar la lista a petición. */
    @Query("SELECT * FROM agent_runs ORDER BY startedAtMillis DESC LIMIT :limit")
    suspend fun observeAgentRunsOnce(limit: Int): List<AgentRunEntity>

    @Query("SELECT * FROM agent_runs WHERE id = :runId LIMIT 1")
    suspend fun getAgentRun(runId: String): AgentRunEntity?

    @Query("DELETE FROM agent_runs WHERE id = :runId")
    suspend fun deleteAgentRunById(runId: String)

    @Insert
    suspend fun insertAgentRunEvent(event: AgentRunEventEntity): Long

    @Query("SELECT * FROM agent_run_events WHERE runId = :runId ORDER BY sequence ASC")
    suspend fun getAgentRunEvents(runId: String): List<AgentRunEventEntity>

    @Query("SELECT * FROM agent_run_events WHERE runId = :runId ORDER BY sequence ASC")
    fun observeAgentRunEvents(runId: String): Flow<List<AgentRunEventEntity>>

    @Query("DELETE FROM agent_run_events WHERE runId = :runId")
    suspend fun deleteAgentRunEvents(runId: String)

    /** Poda: el log no debe crecer para siempre en el móvil. */
    @Query("DELETE FROM agent_runs WHERE startedAtMillis < :cutoffMillis")
    suspend fun purgeAgentRunsBefore(cutoffMillis: Long)

    @Query("DELETE FROM agent_run_events WHERE runId NOT IN (SELECT id FROM agent_runs)")
    suspend fun purgeOrphanRunEvents()

    @Query("SELECT COUNT(*) FROM agent_run_events WHERE runId = :runId")
    suspend fun countAgentRunEvents(runId: String): Int

    @Query("SELECT * FROM agent_settings WHERE id = 'default' LIMIT 1")
    fun observeAgentSettings(): Flow<AgentTeamSettingsEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAgentSettings(settings: AgentTeamSettingsEntity)
}

@Database(
    entities = [
        WebProjectEntity::class,
        LibraryComponentEntity::class,
        AgentTeamSettingsEntity::class,
        AgentRunEntity::class,
        AgentRunEventEntity::class
    ],
    version = 5,
    // El build exporta el esquema a app/schemas/ (ksp room.schemaLocation):
    // con los JSON en el repo se ven los cambios de esquema en cada PR y se
    // pueden escribir tests de migración con MigrationTestHelper.
    exportSchema = true
)
abstract class TallerDatabase : RoomDatabase() {
    abstract fun studioDao(): StudioDao

    companion object {
        @Volatile
        private var INSTANCE: TallerDatabase? = null

        // internal para que los tests de migración puedan ejecutarlos
        // (TallerDatabaseMigrationTest) contra el esquema anterior de cada versión.
        internal val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE projects ADD COLUMN criticVerdict TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE projects ADD COLUMN criticScore INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE projects ADD COLUMN criticReport TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE agent_settings ADD COLUMN customCriticRules TEXT NOT NULL DEFAULT ''")
            }
        }

        /**
         * v2 -> v3: la biblioteca pasa a guardar plataforma, variante, origen, favoritos,
         * contador de uso y borrado recuperable. Antes esa metadata se perdía al guardar
         * un componente del catálogo (StudioRepository la forzaba a valores por defecto).
         */
        internal val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE library_items ADD COLUMN targetPlatform TEXT NOT NULL DEFAULT 'WEB_AND_APK'")
                db.execSQL("ALTER TABLE library_items ADD COLUMN variantTag TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE library_items ADD COLUMN source TEXT NOT NULL DEFAULT 'USER'")
                db.execSQL("ALTER TABLE library_items ADD COLUMN isFavorite INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE library_items ADD COLUMN usageCount INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE library_items ADD COLUMN deletedAtMillis INTEGER NOT NULL DEFAULT 0")
            }
        }

        /**
         * v3 -> v4: log de ejecuciones del equipo de agentes (append-only).
         * Solo añade tablas; no toca nada de lo que ya existía, así que una
         * actualización no puede perder proyectos ni biblioteca.
         */
        internal val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS agent_runs (
                        id TEXT NOT NULL PRIMARY KEY,
                        title TEXT NOT NULL,
                        prompt TEXT NOT NULL,
                        category TEXT NOT NULL,
                        modelName TEXT NOT NULL,
                        startedAtMillis INTEGER NOT NULL,
                        finishedAtMillis INTEGER NOT NULL,
                        status TEXT NOT NULL,
                        errorMessage TEXT NOT NULL,
                        projectId TEXT NOT NULL,
                        usedComponentIds TEXT NOT NULL,
                        eventCount INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS agent_run_events (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        runId TEXT NOT NULL,
                        sequence INTEGER NOT NULL,
                        kind TEXT NOT NULL,
                        agentRole TEXT NOT NULL,
                        timestampMillis INTEGER NOT NULL,
                        durationMillis INTEGER NOT NULL,
                        payload TEXT NOT NULL,
                        payloadSizeChars INTEGER NOT NULL,
                        truncated INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS index_agent_run_events_runId " +
                        "ON agent_run_events (runId)"
                )
            }
        }

        /**
         * v4 -> v5: dos ajustes nuevos del equipo, ambos con valor por defecto sensato
         * (investigar sí, estilo automático), así que una actualización no cambia el
         * comportamiento de nadie hasta que la persona lo toque.
         */
        internal val MIGRATION_4_5 = object : Migration(4, 5) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "ALTER TABLE agent_settings ADD COLUMN webResearchEnabled INTEGER NOT NULL DEFAULT 1"
                )
                db.execSQL(
                    "ALTER TABLE agent_settings ADD COLUMN visualStyle TEXT NOT NULL DEFAULT 'AUTO'"
                )
            }
        }

        /**
         * La base cambió de nombre al renombrar la app (forgestudio_db -> tallerui_db).
         * Android no mueve el archivo solo, así que antes de abrirla se copia tal cual.
         * Copiar —en vez de migrar— funciona porque el esquema no cambia: solo la ruta.
         */
        private fun adoptarBaseAnterior(context: Context) {
            runCatching {
                val dir = context.getDatabasePath("tallerui_db").parentFile ?: return
                val nueva = java.io.File(dir, "tallerui_db")
                val vieja = java.io.File(dir, "forgestudio_db")
                if (!nueva.exists() && vieja.exists()) {
                    vieja.copyTo(nueva, overwrite = true)
                    // los -wal/-shm contienen las últimas escrituras: sin ellos se perderían
                    listOf("-wal", "-shm").forEach { sufijo ->
                        val v = java.io.File(dir, "forgestudio_db$sufijo")
                        if (v.exists()) v.copyTo(java.io.File(dir, "tallerui_db$sufijo"), overwrite = true)
                    }
                }
            }
        }

        fun getInstance(context: Context): TallerDatabase {
            adoptarBaseAnterior(context.applicationContext)
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    TallerDatabase::class.java,
                    "tallerui_db"
                )
                    .addMigrations(MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4, MIGRATION_4_5)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
