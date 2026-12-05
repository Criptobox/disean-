package com.example.data

import com.example.model.AgentTeamSettings
import com.example.model.LibraryComponent
import com.example.model.LibrarySource
import com.example.model.StarterLibraryCatalog
import com.example.model.WebProject
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID

class StudioRepository(private val dao: StudioDao) {

    fun observeProjects(): Flow<List<WebProject>> = dao.observeProjects().map { list ->
        list.map { entity ->
            WebProject(
                id = entity.id,
                title = entity.title,
                prompt = entity.prompt,
                category = entity.category,
                architectureSummary = entity.architectureSummary,
                designTokensSummary = entity.designTokensSummary,
                htmlCode = entity.htmlCode,
                cssCode = entity.cssCode,
                jsCode = entity.jsCode,
                qaReport = entity.qaReport,
                qaPassed = entity.qaPassed,
                criticVerdict = entity.criticVerdict,
                criticScore = entity.criticScore,
                criticReport = entity.criticReport,
                createdAtMillis = entity.createdAtMillis,
                updatedAtMillis = entity.updatedAtMillis
            )
        }
    }

    fun observeLibraryItems(): Flow<List<LibraryComponent>> = dao.observeLibraryItems().map { list ->
        list.map { it.toModel() }
    }

    fun observeDeletedLibraryItems(): Flow<List<LibraryComponent>> = dao.observeDeletedLibraryItems().map { list ->
        list.map { it.toModel() }
    }

    private fun LibraryComponentEntity.toModel(): LibraryComponent = LibraryComponent(
        id = id,
        name = name,
        category = category,
        description = description,
        htmlSnippet = htmlSnippet,
        cssSnippet = cssSnippet,
        jsSnippet = jsSnippet,
        createdAtMillis = createdAtMillis,
        updatedAtMillis = updatedAtMillis,
        // FIX: antes se forzaba a false y se perdían plataforma y variante.
        starterTemplate = source == LibrarySource.CATALOG.name,
        targetPlatform = runCatching { com.example.model.ComponentTargetPlatform.valueOf(targetPlatform) }
            .getOrDefault(com.example.model.ComponentTargetPlatform.WEB_AND_APK),
        variantTag = variantTag,
        source = LibrarySource.fromRaw(source),
        isFavorite = isFavorite,
        usageCount = usageCount
    )

    fun observeAgentSettings(): Flow<AgentTeamSettings> = dao.observeAgentSettings().map { entity ->
        if (entity == null) {
            AgentTeamSettings()
        } else {
            AgentTeamSettings(
                id = entity.id,
                cssStrategy = entity.cssStrategy,
                defaultThemeMode = entity.defaultThemeMode,
                contentLanguage = entity.contentLanguage,
                accessibilityStrictness = entity.accessibilityStrictness,
                customArchitectRules = entity.customArchitectRules,
                customDesignerRules = entity.customDesignerRules,
                customDevRules = entity.customDevRules,
                customQaRules = entity.customQaRules,
                customCriticRules = entity.customCriticRules,
                webResearchEnabled = entity.webResearchEnabled,
                visualStyle = entity.visualStyle,
                updatedAtMillis = entity.updatedAtMillis
            )
        }
    }

    suspend fun saveProject(project: WebProject): Result<String> {
        return try {
            val now = System.currentTimeMillis()
            val id = project.id.ifBlank { UUID.randomUUID().toString() }
            val createdAt = if (project.createdAtMillis > 0L) project.createdAtMillis else now
            val entity = WebProjectEntity(
                id = id,
                title = project.title.trim().ifBlank { "Proyecto Web" }.take(120),
                prompt = project.prompt.trim().ifBlank { "Proyecto Web" }.take(4000),
                category = project.parsedCategory().name,
                architectureSummary = project.architectureSummary,
                designTokensSummary = project.designTokensSummary,
                htmlCode = project.htmlCode,
                cssCode = project.cssCode,
                jsCode = project.jsCode,
                qaReport = project.qaReport,
                qaPassed = project.qaPassed,
                criticVerdict = project.criticVerdict,
                criticScore = project.criticScore,
                criticReport = project.criticReport,
                createdAtMillis = createdAt,
                updatedAtMillis = now
            )
            dao.upsertProject(entity)
            Result.success(id)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteProject(projectId: String): Result<Unit> {
        return try {
            dao.deleteProjectById(projectId)
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun saveLibraryItem(item: LibraryComponent): Result<String> {
        return try {
            val now = System.currentTimeMillis()
            val id = if (item.id.isBlank() || item.source == LibrarySource.CATALOG) {
                UUID.randomUUID().toString()
            } else {
                item.id
            }
            val createdAt = if (item.createdAtMillis > 0L && !item.starterTemplate) item.createdAtMillis else now
            val entity = LibraryComponentEntity(
                id = id,
                name = item.name.trim().ifBlank { "Componente Web" }.take(100),
                category = item.parsedCategory().name,
                description = item.description.trim().take(600),
                htmlSnippet = item.htmlSnippet,
                cssSnippet = item.cssSnippet,
                jsSnippet = item.jsSnippet,
                createdAtMillis = createdAt,
                updatedAtMillis = now,
                targetPlatform = item.targetPlatform.name,
                variantTag = item.variantTag.take(40),
                source = item.source.name,
                isFavorite = item.isFavorite,
                usageCount = item.usageCount,
                deletedAtMillis = 0L
            )
            dao.upsertLibraryItem(entity)
            Result.success(id)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Borrado recuperable: la pieza deja de verse al instante pero puede restaurarse
     * desde el snackbar "Deshacer". Se purga definitivamente a los 30 días.
     */
    suspend fun deleteLibraryItem(itemId: String): Result<Unit> {
        return try {
            dao.softDeleteLibraryItemById(itemId, System.currentTimeMillis())
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun restoreLibraryItem(itemId: String): Result<Unit> {
        return try {
            dao.restoreLibraryItemById(itemId, System.currentTimeMillis())
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun purgeDeletedLibraryItems(olderThanDays: Int = 30): Result<Unit> {
        return try {
            val cutoff = System.currentTimeMillis() - olderThanDays * 24L * 60L * 60L * 1000L
            dao.purgeDeletedBefore(cutoff)
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun setLibraryItemFavorite(itemId: String, favorite: Boolean): Result<Unit> {
        return try {
            dao.setLibraryItemFavorite(itemId, favorite, System.currentTimeMillis())
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /** Marca las piezas que el pipeline acaba de usar: alimenta el ranking del Bibliotecario. */
    suspend fun registerComponentUsage(componentIds: List<String>): Result<Unit> {
        if (componentIds.isEmpty()) return Result.success(Unit)
        return try {
            dao.incrementUsageCount(componentIds)
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Siembra el catálogo del sistema (240 piezas: 120 originales + 120 Premium) en Room
     * la primera vez que se abre la app. A partir de ahí el catálogo es una fila más de la
     * tabla, así que se puede marcar favorito, ocultar o desinstalar sin código especial.
     *
     * Es idempotente: si ya hay filas con source = CATALOG no vuelve a insertar nada.
     * Se comprueba por origen, no por tabla vacía, para que una instalación que ya tenía
     * componentes personales (v2 -> v3) reciba también el catálogo.
     */
    suspend fun seedCatalogIfNeeded(): Result<Int> {
        return try {
            val now = System.currentTimeMillis()
            // Solo se insertan las piezas que aún no están: así una instalación que ya
            // tenía el catálogo de 240 recibe los 60 nuevos sin duplicar nada ni perder
            // los favoritos y contadores de uso del usuario.
            val existing = dao.catalogIds().toHashSet()
            val pending = StarterLibraryCatalog.starterComponentsAll.filterNot { it.id in existing }
            if (pending.isEmpty()) {
                Result.success(0)
            } else {
                val rows = pending.mapIndexed { index, component ->
                    LibraryComponentEntity(
                        id = component.id,
                        name = component.name,
                        category = component.parsedCategory().name,
                        description = component.description,
                        htmlSnippet = component.htmlSnippet,
                        cssSnippet = component.cssSnippet,
                        jsSnippet = component.jsSnippet,
                        createdAtMillis = now,
                        updatedAtMillis = now - index,
                        targetPlatform = component.targetPlatform.name,
                        variantTag = component.variantTag,
                        source = LibrarySource.CATALOG.name,
                        isFavorite = false,
                        usageCount = 0,
                        deletedAtMillis = 0L
                    )
                }
                dao.upsertLibraryItems(rows)
                Result.success(rows.size)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun saveAgentSettings(settings: AgentTeamSettings): Result<Unit> {
        return try {
            val entity = AgentTeamSettingsEntity(
                id = "default",
                cssStrategy = settings.parsedCssStrategy().name,
                defaultThemeMode = settings.parsedThemeMode().name,
                contentLanguage = settings.contentLanguage.trim().ifBlank { "Español" }.take(40),
                accessibilityStrictness = settings.parsedA11y().name,
                customArchitectRules = settings.customArchitectRules.take(1500),
                customDesignerRules = settings.customDesignerRules.take(1500),
                customDevRules = settings.customDevRules.take(1500),
                customQaRules = settings.customQaRules.take(1500),
                customCriticRules = settings.customCriticRules.take(1500),
                webResearchEnabled = settings.webResearchEnabled,
                visualStyle = settings.parsedVisualStyle().name,
                updatedAtMillis = System.currentTimeMillis()
            )
            dao.upsertAgentSettings(entity)
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
