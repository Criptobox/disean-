package com.example.data

import com.example.model.AgentTeamSettings
import com.example.model.LibraryComponent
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
        list.map { entity ->
            LibraryComponent(
                id = entity.id,
                name = entity.name,
                category = entity.category,
                description = entity.description,
                htmlSnippet = entity.htmlSnippet,
                cssSnippet = entity.cssSnippet,
                jsSnippet = entity.jsSnippet,
                createdAtMillis = entity.createdAtMillis,
                updatedAtMillis = entity.updatedAtMillis,
                starterTemplate = false
            )
        }
    }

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
            val id = if (item.id.isBlank() || item.starterTemplate) {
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
                updatedAtMillis = now
            )
            dao.upsertLibraryItem(entity)
            Result.success(id)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteLibraryItem(itemId: String): Result<Unit> {
        return try {
            dao.deleteLibraryItemById(itemId)
            Result.success(Unit)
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
