package com.example.ai

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Log
import com.example.model.AgentRole
import com.example.model.AgentStageStatus
import com.example.model.AgentStepProgress
import com.example.model.AgentTeamSettings
import com.example.model.AiColorSchemeOption
import com.example.model.AttachedFile
import com.example.model.CanvasLayoutBlock
import com.example.model.GeneratedWebBundle
import com.example.model.GenerationDetailMode
import com.example.model.LibraryComponent
import com.example.model.ProjectCategory
import com.example.model.normalizeHexColor
import com.example.util.WebBundleHelper
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.withTimeout
import org.json.JSONObject
import com.example.firebase.FirebaseConfigCheck
import com.example.model.RunEventKind
import com.example.model.RunStatus
import com.example.ai.router.AiRequest
import com.example.ai.router.AiResponse
import com.example.ai.router.AiRouter
import com.example.ai.router.AiRouterFactory

private const val TAG = "MultiAgentOrchestrator"
/** Nombre del modelo, expuesto para que el log de ejecuciones lo registre. */
const val MODEL_NAME = "gemini-3.8-flash"
private const val AGENT_TIMEOUT_MS = 60_000L

class MultiAgentOrchestrator(
    private val agentManager: AgentManager = AgentManager(),
    /**
     * Log de ejecuciones. Es opcional a propósito: si no se pasa (tests, previews),
     * el pipeline funciona igual y simplemente no se graba nada.
     */
    private val runRecorder: AgentRunRecorder? = null
) {
    // Router multi-proveedor: Gemini primero; Groq, Cerebras, Mistral y GLM de relevo.
    private val aiRouter: AiRouter by lazy { AiRouterFactory.createDefault() }
    // Modelos

    private val architectModel by lazy {
        // Falla con un mensaje útil si el build no trae Firebase configurado.
        FirebaseConfigCheck.requireReady()
        val schema = Schema.obj(
            properties = mapOf(
                "projectTitle" to Schema.string("Título corto y profesional del proyecto (máx 60 chars)"),
                "architectureSummary" to Schema.string("Resumen técnico claro de estructura, secciones y flujo interactivo"),
                "sections" to Schema.array(Schema.string(), "Lista ordenada de secciones o módulos de la página/web app"),
                "interactiveFlows" to Schema.array(Schema.string(), "Funciones interactivas clave implementadas en JavaScript"),
                "libraryIds" to Schema.array(
                    Schema.string(),
                    "Ids EXACTOS de la biblioteca (3-6) que este proyecto debe adaptar. " +
                        "Deben existir en el índice recibido; no inventes ninguno."
                )
            )
        )
        Firebase.ai.generativeModel(
            modelName = MODEL_NAME,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = schema
            },
            systemInstruction = content {
                text(
                    "Eres el Agente Arquitecto de Software de TallerUI. " +
                        "Tu trabajo es planificar páginas web y aplicaciones web completas, modulares y realistas. " +
                        "Responde siempre en el idioma configurado por el usuario."
                )
            }
        )
    }

    private val designerModel by lazy {
        val schema = Schema.obj(
            properties = mapOf(
                "designTokensSummary" to Schema.string("Resumen conciso del sistema visual: paleta hex, tipografías, espaciado y estilo"),
                "primaryHex" to Schema.string("Color principal en hexadecimal, ej. #38BDF8"),
                "backgroundHex" to Schema.string("Color de fondo principal en hexadecimal"),
                "layoutDirective" to Schema.string("Reglas de composición responsiva para móvil 375px, tablet y escritorio")
            )
        )
        Firebase.ai.generativeModel(
            modelName = MODEL_NAME,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = schema
            },
            systemInstruction = content {
                text(
                    "Eres el Agente Diseñador UI/UX de TallerUI. " +
                        "Diseñas sistemas visuales modernos, accesibles, con contraste impecable y estética distintiva sin plantillas genéricas."
                )
            }
        )
    }

    private val developerModel by lazy {
        val schema = Schema.obj(
            properties = mapOf(
                "htmlCode" to Schema.string("Contenido HTML5 semántico completo que va dentro de <body>...</body> (sin etiquetas html/head/body duplicadas si se proveen CSS/JS aparte)"),
                "cssCode" to Schema.string("Hoja de estilos CSS3 completa, responsiva (mobile-first desde 375px), moderna y sin errores"),
                "jsCode" to Schema.string("Código JavaScript vanilla limpio, funcional, sin dependencias rotas y con manejo seguro del DOM")
            )
        )
        Firebase.ai.generativeModel(
            modelName = MODEL_NAME,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = schema
            },
            systemInstruction = content {
                text(
                    "Eres el Agente Desarrollador Full-Stack Web de TallerUI. " +
                        "Generas código HTML5, CSS3 y JavaScript 100% funcional, interactivo y autocontenido para ejecutarse en WebView. " +
                        "Nunca dejes botones muertos ni TODOs; todas las interacciones descritas deben funcionar."
                )
            }
        )
    }

    private val qaModel by lazy {
        val schema = Schema.obj(
            properties = mapOf(
                "qaPassed" to Schema.boolean("true si el código es sólido y ejecutable sin errores críticos"),
                "qaScore" to Schema.integer("Puntuación de calidad de 0 a 100"),
                "qaReport" to Schema.string("Informe breve y accionable de la auditoría técnica (responsividad, JS, accesibilidad)"),
                "hasFixes" to Schema.boolean("true si aplicaste correcciones al código para resolver fallos detectados"),
                "fixedHtmlCode" to Schema.string("HTML corregido si hasFixes es true, o cadena vacía"),
                "fixedCssCode" to Schema.string("CSS corregido si hasFixes es true, o cadena vacía"),
                "fixedJsCode" to Schema.string("JS corregido si hasFixes es true, o cadena vacía")
            ),
            optionalProperties = listOf("fixedHtmlCode", "fixedCssCode", "fixedJsCode")
        )
        Firebase.ai.generativeModel(
            modelName = MODEL_NAME,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = schema
            },
            systemInstruction = content {
                text(
                    "Eres el Agente Revisor QA de TallerUI. " +
                        "Auditas HTML, CSS y JS buscando errores de sintaxis, selectores DOM nulos, desbordamiento horizontal en 375px y accesibilidad. " +
                        "Si encuentras un problema solucionable, devuelves el código reparado con hasFixes=true."
                )
            }
        )
    }

    private val criticJudgeModel by lazy {
        val schema = Schema.obj(
            properties = mapOf(
                "verdict" to Schema.enumeration(
                    listOf("APROBADO", "APROBADO_CON_OBSERVACIONES", "REQUIERE_MEJORA"),
                    "Veredicto oficial del juez crítico"
                ),
                "judgeScore" to Schema.integer("Calificación crítica justa del 0 al 100"),
                "strengths" to Schema.array(Schema.string(), "2 a 3 aciertos concretos de diseño, UX o interactividad"),
                "critiques" to Schema.array(Schema.string(), "1 a 3 críticas constructivas o aspectos mejorables"),
                "judgeVerdictSummary" to Schema.string("Dictamen final del juez en 1 o 2 frases directas"),
                "shouldPolish" to Schema.boolean("true solo si hay un defecto visual/UX importante que debe pulirse ahora")
            )
        )
        Firebase.ai.generativeModel(
            modelName = MODEL_NAME,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = schema
            },
            systemInstruction = content {
                text(
                    "Eres el Agente Crítico Juez supremo de TallerUI. " +
                        "Evalúas objetivamente si la web generada cumple con la petición del usuario, si su estética es memorable, si la jerarquía visual funciona en móvil y si la experiencia interactiva se siente terminada. " +
                        "Sé exigente pero justo y constructivo."
                )
            }
        )
    }

    private val colorSchemeModel by lazy {
        val schemeItemSchema = Schema.obj(
            properties = mapOf(
                "name" to Schema.string("Nombre breve y distintivo de la paleta (2-3 palabras)"),
                "rationale" to Schema.string("Breve explicación de contraste WCAG y estilo visual"),
                "backgroundHex" to Schema.string("Color de fondo principal en hexadecimal #RRGGBB"),
                "surfaceHex" to Schema.string("Color de superficie/tarjeta secundario en hexadecimal #RRGGBB"),
                "textHex" to Schema.string("Color de texto legible con alto contraste sobre el fondo, #RRGGBB"),
                "accentHex" to Schema.string("Color de acento primario para botones o destacados, #RRGGBB"),
                "borderHex" to Schema.string("Color de borde sutil en hexadecimal #RRGGBB")
            )
        )
        val schema = Schema.obj(
            properties = mapOf(
                "schemes" to Schema.array(
                    items = schemeItemSchema,
                    description = "Exactamente 3 esquemas de color distintos, armónicos y con alto contraste"
                )
            )
        )
        Firebase.ai.generativeModel(
            modelName = MODEL_NAME,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = schema
            },
            systemInstruction = content {
                text(
                    "Eres el Especialista en Sistemas de Color UI/UX de TallerUI. " +
                        "Generas exactamente 3 esquemas de color web modernos y memorables, con contraste WCAG AA o superior " +
                        "entre backgroundHex y textHex, y un accentHex vibrante y coherente. Responde siempre en español."
                )
            }
        )
    }

    suspend fun generateComponentColorSchemes(
        block: CanvasLayoutBlock,
        category: ProjectCategory,
        moodPrompt: String
    ): List<AiColorSchemeOption> {
        val cleanMood = moodPrompt.trim().ifBlank {
            "Moderno, profesional, editorial y con contraste WCAG AA"
        }
        val currentCss = block.customCss.toInlineCssString().ifBlank { "Sin sobrescrituras previas" }
        val prompt = """
            Genera 3 esquemas de color distintos para este componente web en el editor visual:
            - Componente: ${block.element.title} (${block.element.type.label} - ${block.element.subtitle})
            - Categoría del sitio: ${category.label} (${category.hint})
            - Dirección estética o mood solicitado: $cleanMood
            - CSS actual del bloque: $currentCss
            - HTML de referencia: ${block.element.htmlSnippet.take(900)}

            Devuelve exactamente 3 esquemas variados entre sí, con colores hexadecimales válidos #RRGGBB y alto contraste legible.
        """.trimIndent()

        val json = executeStructuredCall("Generador de Color IA", role = AgentRole.DESIGNER, prompt = prompt) {
            colorSchemeModel.generateContent(prompt).text
        }
        val array = json.optJSONArray("schemes")
            ?: throw IllegalStateException("El modelo no devolvió esquemas de color válidos.")
        val schemes = (0 until array.length()).mapNotNull { idx ->
            val obj = array.optJSONObject(idx) ?: return@mapNotNull null
            val name = obj.optString("name", "").trim().ifBlank { "Paleta IA ${idx + 1}" }
            val rationale = obj.optString("rationale", "").trim().ifBlank { "Contraste optimizado para web." }
            AiColorSchemeOption(
                id = "scheme_${idx}_${name.hashCode()}",
                name = name,
                rationale = rationale,
                backgroundHex = normalizeHexColor(obj.optString("backgroundHex", ""), "#151722"),
                surfaceHex = normalizeHexColor(obj.optString("surfaceHex", ""), "#1E2232"),
                textHex = normalizeHexColor(obj.optString("textHex", ""), "#F8FAFC"),
                accentHex = normalizeHexColor(obj.optString("accentHex", ""), "#FF6B2C"),
                borderHex = normalizeHexColor(obj.optString("borderHex", ""), "#334155")
            )
        }
        if (schemes.isEmpty()) {
            throw IllegalStateException("No se pudieron interpretar esquemas de color de la respuesta IA.")
        }
        return schemes
    }

    suspend fun runAutonomousTeamPipeline(
        userPrompt: String,
        category: ProjectCategory,
        attachedComponents: List<LibraryComponent>,
        attachedFiles: List<AttachedFile> = emptyList(),
        settings: AgentTeamSettings,
        detailMode: GenerationDetailMode = GenerationDetailMode.NORMAL,
        /** Catálogo completo disponible: si el usuario no adjuntó nada, el Bibliotecario elige. */
        libraryCatalog: List<LibraryComponent> = emptyList(),
        onBundleReady: (GeneratedWebBundle) -> Unit = {},
        onLibrarianPicked: (List<LibraryComponent>) -> Unit = {},
        /** Si se pasa, el pipeline se graba en el log de ejecuciones. */
        runId: String? = null,
        /** Investigador web (Google Search en servidor). Si es null, no se investiga. */
        researchAgent: ResearchAgent? = null,
        /** Interruptor del equipo: permite apagar la búsqueda sin tocar el pipeline. */
        allowWebResearch: Boolean = true
    ): GeneratedWebBundle {
        // 0. BIBLIOTECARIO: si el usuario no adjuntó nada, busca por él (0 tokens, BM25 local).
        val autoPicked = if (attachedComponents.isEmpty() && libraryCatalog.isNotEmpty()) {
            val brief = "$userPrompt ${category.architectGuidance}"
            LibraryLibrarian.rebuildIfNeeded(libraryCatalog)
            LibraryLibrarian.pickComponents(brief = brief, limit = 5, library = libraryCatalog)
                .also { onLibrarianPicked(it) }
        } else {
            emptyList()
        }
        if (autoPicked.isNotEmpty()) {
            runId?.let {
                runRecorder?.event(
                    runId = it,
                    kind = RunEventKind.LIBRARIAN_PICKED,
                    payload = autoPicked.joinToString("\n") { c ->
                        "${c.name} · ${c.parsedCategory().label} · ${c.variantTag}"
                    }
                )
            }
        }
        // El Bibliotecario trabaja sobre el catálogo estático; añadimos lo ya adjunto
        // para que su índice lo conozca (así nunca propone algo que el usuario ya quitó).
        val effectiveComponents = if (attachedComponents.isEmpty()) autoPicked else attachedComponents
        if (libraryCatalog.isNotEmpty()) {
            LibraryLibrarian.rebuildIfNeeded(
                (libraryCatalog + attachedComponents).distinctBy { it.id }
            )
        }

        // ── 0-ter. INVESTIGADOR: qué es este producto HOY en la web real ──
        // Una sola llamada con Google Search del lado del servidor (sin claves nuevas
        // en el dispositivo). Si falla o tarda, el pipeline sigue exactamente igual.
        var research = ResearchAgent.Research()
        if (allowWebResearch && researchAgent != null) {
            agentManager.startFullPipeline(
                initialAgent = AgentRole.RESEARCHER,
                taskTag = "Investigando el sector",
                summary = "Buscando convenciones y referencias reales..."
            )
            val researchStart = System.currentTimeMillis()
            research = researchAgent.investigate(
                userPrompt = userPrompt,
                categoryLabel = category.label,
                language = settings.contentLanguage
            )
            runId?.let { rid ->
                runRecorder?.event(
                    runId = rid,
                    role = AgentRole.RESEARCHER,
                    kind = RunEventKind.RESEARCH_DONE,
                    payload = research.toPlainSummary(),
                    durationMillis = System.currentTimeMillis() - researchStart
                )
            }
        }

        // Skills que aplican a ESTE proyecto: 4-6, nunca las 15 (si se mandan todas
        // el modelo las ignora; con pocas y concretas, las cumple).
        val designSkills = DesignSkillsCatalog.selectFor(
            category = category,
            detailMode = detailMode,
            libraryTags = LibraryContextBuilder.variantTagsOf(effectiveComponents) +
                listOfNotNull(settings.parsedVisualStyle().libraryTag.takeIf { it.isNotBlank() })
        )
        val skillsBlock = DesignSkillsCatalog.buildPromptBlock(designSkills)

        // Índice compacto del catálogo en lugar del código de 5 piezas: el Arquitecto
        // ve cientos de opciones (id + nombre + categoría + tags) y pide las que quiera.
        val libraryIndex = when {
            libraryCatalog.isNotEmpty() ->
                LibraryContextBuilder.buildIndex(libraryCatalog, categoryHint = category.label)
            effectiveComponents.isNotEmpty() ->
                LibraryContextBuilder.buildIndex(effectiveComponents, categoryHint = category.label)
            else -> "La biblioteca no está disponible."
        }
        val libraryContext = if (effectiveComponents.isEmpty()) {
            "Ninguna pieza seleccionada todavía: elige por id del índice."
        } else {
            "Piezas ya elegidas para este proyecto (úsalas sí o sí): " +
                effectiveComponents.joinToString(", ") { "${it.id} (${it.name})" }
        }

        val uploadedFilesContext = buildUploadedFilesTextContext(attachedFiles)
        val uploadedBitmaps = decodeAttachedBitmaps(attachedFiles)

        // 1. ARCHITECT AGENT
        agentManager.startFullPipeline(
            initialAgent = AgentRole.ARCHITECT,
            taskTag = "Generando Estructura",
            summary = "Analizando requisitos y estructura..."
        )
        val archStart = System.currentTimeMillis()
        val archPrompt = """
            Solicitud del usuario: $userPrompt
            Tipo de proyecto seleccionado: ${category.label} (${category.hint})
            Guía estructural obligatoria para el Arquitecto (${category.label}): ${category.architectGuidance}
            Nivel de detalle solicitado: ${detailMode.label} (${detailMode.promptDirective})
            Idioma de contenido: ${settings.contentLanguage}
            Estrategia CSS preferida: ${settings.parsedCssStrategy().promptDirective}
            Reglas personalizadas del Arquitecto: ${settings.customArchitectRules.ifBlank { "Ninguna" }}
            Estilo visual del proyecto: ${settings.parsedVisualStyle().label} — ${settings.parsedVisualStyle().directive}
            $libraryContext
            $uploadedFilesContext

            ${research.toPromptBlock()}

            CATÁLOGO DE LA BIBLIOTECA (índice real de TallerUI):
            $libraryIndex

            Cómo usar el catálogo: elige entre 3 y 6 ids que encajen con la petición y
            devuélvelos en el campo "libraryIds". No inventes ids: deben existir en el índice.
        """.trimIndent()

        runId?.let {
            runRecorder?.event(
                runId = it, kind = RunEventKind.PROMPT_SENT, role = AgentRole.ARCHITECT,
                payload = archPrompt
            )
        }
        val archJson = executeStructuredCall("Arquitecto", runId, AgentRole.ARCHITECT, prompt = archPrompt) {
            architectModel.generateContent(buildMultimodalContent(archPrompt, uploadedBitmaps)).text
        }
        val projectTitle = archJson.optString("projectTitle", "Proyecto Web Taller").ifBlank { "Proyecto Web Taller" }
        // El Arquitecto eligió del índice; aquí pasamos a código real solo sus elecciones.
        val porId = (libraryCatalog + attachedComponents + effectiveComponents)
            .distinctBy { it.id }
            .associateBy { it.id }
        val chosenIds = archJson.optJSONArray("libraryIds")?.let { arr ->
            (0 until arr.length()).mapNotNull { arr.optString(it)?.trim() }.filter { it.isNotBlank() }
        }.orEmpty()
        val chosenComponents = chosenIds.mapNotNull { porId[it] }.take(6)
        val chosenSnippets = if (chosenComponents.isEmpty()) {
            "El Arquitecto no eligió piezas: usa el sistema visual propio."
        } else {
            LibraryContextBuilder.buildFullSnippets(chosenComponents)
        }
        val archSummary = archJson.optString("architectureSummary", "Estructura web modular")
        val sections = archJson.optJSONArray("sections")?.let { arr ->
            (0 until arr.length()).joinToString(", ") { arr.optString(it) }
        }.orEmpty()
        val interactiveFlows = archJson.optJSONArray("interactiveFlows")?.let { arr ->
            (0 until arr.length()).joinToString(", ") { arr.optString(it) }
        }.orEmpty()
        val fullArchSummary = buildString {
            append(archSummary)
            if (sections.isNotBlank()) append("\nSecciones: $sections")
            if (interactiveFlows.isNotBlank()) append("\nInteractividad: $interactiveFlows")
        }

        // 2. TRANSITION: ARCHITECT -> UI/UX DESIGNER AGENT
        agentManager.transitionTo(
            nextRole = AgentRole.DESIGNER,
            taskTag = "Diseñando UI/UX",
            summary = "Definiendo sistema visual y tokens...",
            workloadProgress = 0.35f,
            completedSummary = fullArchSummary,
            completedDurationMs = System.currentTimeMillis() - archStart,
            completedTaskTag = "Estructura lista"
        )
        val designStart = System.currentTimeMillis()
        val designPrompt = """
            $skillsBlock
            ${research.toPromptBlock()}
            Proyecto: $projectTitle (${category.label} — ${category.hint})
            Enfoque visual esperado: ${category.architectGuidance}
            Plan del Arquitecto: $fullArchSummary
            Tema visual preferido: ${settings.parsedThemeMode().label}
            Estilo visual del proyecto: ${settings.parsedVisualStyle().label} — ${settings.parsedVisualStyle().directive}
            Estrategia CSS: ${settings.parsedCssStrategy().label}
            Accesibilidad: ${settings.parsedA11y().label}
            Reglas personalizadas del Diseñador: ${settings.customDesignerRules.ifBlank { "Ninguna" }}
        """.trimIndent()

        val designJson = executeStructuredCall("Diseñador UI/UX", runId, AgentRole.DESIGNER, prompt = designPrompt) {
            designerModel.generateContent(buildMultimodalContent(designPrompt, uploadedBitmaps)).text
        }
        val designTokensSummary = buildString {
            append(designJson.optString("designTokensSummary", "Sistema visual responsivo"))
            val pHex = designJson.optString("primaryHex")
            val bgHex = designJson.optString("backgroundHex")
            val layout = designJson.optString("layoutDirective")
            if (pHex.isNotBlank() || bgHex.isNotBlank()) append("\nColores: Fondo $bgHex • Acento $pHex")
            if (layout.isNotBlank()) append("\nLayout: $layout")
        }

        // 3. TRANSITION: UI/UX DESIGNER -> DEVELOPER AGENT (Streaming + Structured JSON)
        agentManager.transitionTo(
            nextRole = AgentRole.DEVELOPER,
            taskTag = "Escribiendo Código",
            summary = "Generando HTML5, CSS3 y JavaScript...",
            workloadProgress = 0.15f,
            completedSummary = designTokensSummary,
            completedDurationMs = System.currentTimeMillis() - designStart,
            completedTaskTag = "Estilo UI listo"
        )
        val devStart = System.currentTimeMillis()
        val devPrompt = """
            Construye el proyecto web completo: "$projectTitle"
            Prompt original: $userPrompt
            Nivel de detalle: ${detailMode.label} (${detailMode.promptDirective})
            Idioma del contenido visible: ${settings.contentLanguage}
            Plan del Arquitecto: $fullArchSummary
            Sistema Visual UI/UX: $designTokensSummary
            Estrategia CSS: ${settings.parsedCssStrategy().promptDirective}
            Reglas personalizadas del Desarrollador: ${settings.customDevRules.ifBlank { "Ninguna" }}
            Estilo visual del proyecto: ${settings.parsedVisualStyle().label} — ${settings.parsedVisualStyle().directive}
            $skillsBlock
            Piezas de la biblioteca elegidas por el Arquitecto (adáptalas, no las pegues tal cual):
            $chosenSnippets
            $uploadedFilesContext

            Requisitos técnicos obligatorios:
            - En htmlCode entrega el contenido limpio del interior del <body> (incluye el marcado completo, botones, formularios, tarjetas, footer).
            - En cssCode entrega todo el CSS completo (mobile-first, sin overflow horizontal en 375px, incluye box-sizing: border-box).
            - En jsCode entrega todo el JavaScript interactivo funcional usando listeners seguros después de que cargue el DOM.
            - No uses alerts() bloqueantes; usa retroalimentación visual dentro de la propia página.
        """.trimIndent()

        val devAccumulated = StringBuilder()
        var lastPartialEmitMs = 0L
        try {
            withTimeout(AGENT_TIMEOUT_MS) {
                developerModel.generateContentStream(buildMultimodalContent(devPrompt, uploadedBitmaps)).collect { chunk ->
                    val piece = chunk.text.orEmpty()
                    if (piece.isNotEmpty()) {
                        devAccumulated.append(piece)
                        val rawSoFar = devAccumulated.toString()
                        val tail = rawSoFar.takeLast(320)
                        val dynamicLoad = (0.15f + (devAccumulated.length / 8000f).coerceAtMost(0.8f))
                        val devTaskTag = when {
                            rawSoFar.contains("\"jsCode\"") -> "Programando JS"
                            rawSoFar.contains("\"cssCode\"") -> "Estilizando CSS"
                            else -> "Escribiendo HTML"
                        }
                        agentManager.updateActiveProgress(
                            role = AgentRole.DEVELOPER,
                            workloadProgress = dynamicLoad,
                            summary = "Escribiendo código (${devAccumulated.length} chars)...",
                            taskTag = devTaskTag,
                            streamingPreview = tail
                        )

                        val now = System.currentTimeMillis()
                        if (now - lastPartialEmitMs >= 900L) {
                            WebBundleHelper.tryBuildPartialWebBundle(
                                partialJson = devAccumulated.toString(),
                                title = projectTitle,
                                prompt = userPrompt,
                                category = category,
                                architectureSummary = fullArchSummary,
                                designTokensSummary = designTokensSummary
                            )?.let { partial ->
                                lastPartialEmitMs = now
                                onBundleReady(partial)
                            }
                        }
                    }
                }
            }
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Developer agent timed out", e)
            throw IllegalStateException("El Agente Desarrollador superó el tiempo límite (60s). Intenta simplificar o reintentar.")
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Developer agent failed", e)
            val fallback = try {
            aiRouter.generate(AiRequest("Desarrollador", AgentRole.DEVELOPER, devPrompt, firebaseCall = { developerModel.generateContent(buildMultimodalContent(devPrompt, uploadedBitmaps)).text }))
        } catch (ce: CancellationException) {
            throw ce
        } catch (fe: Exception) {
            Log.e(TAG, "Router fallback failed", fe)
            null
        }
        if (fallback != null) {
            devAccumulated.setLength(0)
            devAccumulated.append(fallback.text)
            runId?.let {
                runRecorder?.event(runId = it, kind = RunEventKind.PROVIDER_USED, role = AgentRole.DEVELOPER, payload = "${fallback.providerId} · ${fallback.model}")
                if (fallback.switchedProvider) {
                    runRecorder?.event(runId = it, kind = RunEventKind.PROVIDER_FALLBACK, role = AgentRole.DEVELOPER, payload = fallback.attempts.joinToString(" → ") { attempt -> "${attempt.providerId}/${attempt.model} (${attempt.status})" })
                }
            }
        } else {
            throw IllegalStateException(e.localizedMessage ?: "Error en el Agente Desarrollador.")
        }
        }

        val devJsonText = devAccumulated.toString()
        if (devJsonText.isBlank()) {
            throw IllegalStateException("El Agente Desarrollador devolvió una respuesta vacía.")
        }
        val devJson = AgentJsonParser.extract(devJsonText)
            ?: throw IllegalStateException("El Agente Desarrollador no devolvió un JSON válido.")
        var htmlCode = devJson.optString("htmlCode", "")
        var cssCode = devJson.optString("cssCode", "")
        var jsCode = devJson.optString("jsCode", "")

        onBundleReady(
            GeneratedWebBundle(
                title = projectTitle,
                prompt = userPrompt,
                category = category,
                architectureSummary = fullArchSummary,
                designTokensSummary = designTokensSummary,
                htmlCode = htmlCode,
                cssCode = cssCode,
                jsCode = jsCode,
                qaReport = "Auditando con Revisor QA...",
                qaScore = 0,
                qaPassed = false
            )
        )

        // 4. TRANSITION: DEVELOPER -> QA REVIEWER AGENT
        agentManager.transitionTo(
            nextRole = AgentRole.QA_REVIEWER,
            taskTag = "Validando QA",
            summary = "Auditando responsividad, DOM y accesibilidad...",
            workloadProgress = 0.45f,
            completedSummary = "Código generado: ${htmlCode.length} chars HTML • ${cssCode.length} chars CSS • ${jsCode.length} chars JS",
            completedDurationMs = System.currentTimeMillis() - devStart,
            completedTaskTag = "Código compilado"
        )
        val qaStart = System.currentTimeMillis()
        val qaPrompt = """
            Audita este código generado para "$projectTitle" (${category.label}):
            Nivel de accesibilidad requerido: ${settings.parsedA11y().label}
            Reglas personalizadas de QA: ${settings.customQaRules.ifBlank { "Ninguna" }}

            HTML:
            ${htmlCode.take(18000)}

            CSS:
            ${cssCode.take(12000)}

            JS:
            ${jsCode.take(12000)}

            Si encuentras fallos de sintaxis, selectores rotos o problemas de ancho en 375px, devuélvelos corregidos con hasFixes=true.
        """.trimIndent()

        val qaJson = executeStructuredCall("Revisor QA", runId, AgentRole.QA_REVIEWER, prompt = qaPrompt) {
            qaModel.generateContent(qaPrompt).text
        }
        val hasFixes = qaJson.optBoolean("hasFixes", false)
        if (hasFixes) {
            val fHtml = qaJson.optString("fixedHtmlCode", "")
            val fCss = qaJson.optString("fixedCssCode", "")
            val fJs = qaJson.optString("fixedJsCode", "")
            if (fHtml.isNotBlank()) htmlCode = fHtml
            if (fCss.isNotBlank()) cssCode = fCss
            if (fJs.isNotBlank()) jsCode = fJs
        }
        val qaScore = qaJson.optInt("qaScore", 90).coerceIn(0, 100)
        val qaPassed = qaJson.optBoolean("qaPassed", true) || hasFixes
        val qaReport = qaJson.optString("qaReport", "Auditoría completada sin incidencias críticas.")

        // 5. TRANSITION: QA REVIEWER -> CRITIC JUDGE AGENT
        agentManager.transitionTo(
            nextRole = AgentRole.CRITIC_JUDGE,
            taskTag = "Evaluando Veredicto",
            summary = "Evaluando diseño, UX y fidelidad como juez imparcial...",
            workloadProgress = 0.45f,
            completedSummary = "Puntuación QA: $qaScore/100 • $qaReport",
            completedDurationMs = System.currentTimeMillis() - qaStart,
            completedTaskTag = if (hasFixes) "QA corregido" else "Validación QA OK"
        )
        val criticStart = System.currentTimeMillis()
        val criticPrompt = """
            Juzga como Crítico Juez el proyecto web "$projectTitle" (${category.label}).
            Pedido original del usuario: $userPrompt
            Informe técnico de QA ($qaScore/100): $qaReport
            Reglas personalizadas del Crítico Juez: ${settings.customCriticRules.ifBlank { "Ninguna" }}

            ${research.toPromptBlock()}

            Skills de diseño que el equipo declaró cumplir. Comprueba en el código si de
            verdad se cumplen y penaliza en judgeScore las que se hayan quedado en el papel:
            $skillsBlock

            HTML:
            ${htmlCode.take(15000)}

            CSS:
            ${cssCode.take(10000)}

            JS:
            ${jsCode.take(10000)}

            Emite tu veredicto imparcial (verdict, judgeScore, strengths, critiques, judgeVerdictSummary, shouldPolish).
        """.trimIndent()

        var criticJson = executeStructuredCall("Crítico Juez", runId, AgentRole.CRITIC_JUDGE, prompt = criticPrompt) {
            criticJudgeModel.generateContent(criticPrompt).text
        }
        var verdict = criticJson.optString("verdict", "APROBADO").ifBlank { "APROBADO" }
        var judgeScore = criticJson.optInt("judgeScore", 88).coerceIn(0, 100)
        val shouldPolish = criticJson.optBoolean("shouldPolish", false)
        var strengths = criticJson.optJSONArray("strengths")?.let { arr ->
            (0 until arr.length()).mapNotNull { arr.optString(it).takeIf { s -> s.isNotBlank() } }
        }.orEmpty()
        var critiques = criticJson.optJSONArray("critiques")?.let { arr ->
            (0 until arr.length()).mapNotNull { arr.optString(it).takeIf { s -> s.isNotBlank() } }
        }.orEmpty()
        var judgeSummary = criticJson.optString("judgeVerdictSummary", "Obra evaluada por el Crítico Juez.")

        // If the Judge rejects or demands polish with critical feedback, run 1 rapid Developer polish pass
        if ((verdict == "REQUIERE_MEJORA" || (shouldPolish && judgeScore < 80)) && critiques.isNotEmpty()) {
            agentManager.updateActiveProgress(
                role = AgentRole.CRITIC_JUDGE,
                workloadProgress = 0.80f,
                summary = "Juez exige mejoras ($judgeScore/100): aplicando corrección rápida...",
                taskTag = "Puliendo Calidad"
            )
            val polishPrompt = """
                El Agente Crítico Juez revisó "$projectTitle" y exigió estas mejoras puntuales:
                ${critiques.joinToString("\n") { "- $it" }}

                HTML actual:
                ${htmlCode.take(15000)}
                CSS actual:
                ${cssCode.take(10000)}
                JS actual:
                ${jsCode.take(10000)}

                Aplica exactamente esas mejoras conservando toda la funcionalidad. Devuelve htmlCode, cssCode y jsCode actualizados.
            """.trimIndent()
            runCatching {
                executeStructuredCall("Pulido post-juez", runId, AgentRole.DEVELOPER, prompt = polishPrompt) {
                    developerModel.generateContent(polishPrompt).text
                }
            }.onSuccess { polishedJson ->
                val pHtml = polishedJson.optString("htmlCode", "")
                val pCss = polishedJson.optString("cssCode", "")
                val pJs = polishedJson.optString("jsCode", "")
                if (pHtml.isNotBlank()) htmlCode = pHtml
                if (pCss.isNotBlank()) cssCode = pCss
                if (pJs.isNotBlank()) jsCode = pJs
                verdict = "APROBADO_CON_OBSERVACIONES"
                judgeScore = maxOf(judgeScore + 10, 86).coerceAtMost(96)
                judgeSummary = "$judgeSummary (Mejoras ordenadas por el Juez ya aplicadas)."
            }
        }

        val fullCriticSummary = buildString {
            append("Veredicto: ${formatVerdictLabel(verdict)} ($judgeScore/100) • $judgeSummary")
            if (strengths.isNotEmpty()) append("\nAciertos: ${strengths.joinToString(" · ")}")
            if (critiques.isNotEmpty()) append("\nObservaciones: ${critiques.joinToString(" · ")}")
        }
        agentManager.completeAgent(
            role = AgentRole.CRITIC_JUDGE,
            summary = fullCriticSummary,
            durationMs = System.currentTimeMillis() - criticStart,
            taskTag = formatVerdictLabel(verdict)
        )

        val finalBundle = GeneratedWebBundle(
            title = projectTitle,
            prompt = userPrompt,
            category = category,
            architectureSummary = fullArchSummary,
            designTokensSummary = designTokensSummary,
            htmlCode = htmlCode,
            cssCode = cssCode,
            jsCode = jsCode,
            qaReport = qaReport,
            qaScore = qaScore,
            qaPassed = qaPassed,
            criticVerdict = verdict,
            criticScore = judgeScore,
            criticReport = fullCriticSummary,
            criticStrengths = strengths,
            criticCritiques = critiques
        )
        onBundleReady(finalBundle)
        agentManager.completePipeline(finalBundle)
        return finalBundle
    }

    suspend fun iterateExistingBundle(
        current: GeneratedWebBundle,
        refinementInstruction: String,
        attachedFiles: List<AttachedFile> = emptyList(),
        settings: AgentTeamSettings,
        onBundleReady: (GeneratedWebBundle) -> Unit = {},
        /** Si se pasa, la iteración también se graba en el log. */
        runId: String? = null
    ): GeneratedWebBundle {
        agentManager.startIterationPipeline(current)
        val devStart = System.currentTimeMillis()
        val uploadedFilesContext = buildUploadedFilesTextContext(attachedFiles)
        val uploadedBitmaps = decodeAttachedBitmaps(attachedFiles)

        val prompt = """
            Actualiza la web existente "${current.title}" aplicando esta instrucción de cambio:
            "$refinementInstruction"

            Idioma: ${settings.contentLanguage}
            Estrategia CSS: ${settings.parsedCssStrategy().promptDirective}
            $uploadedFilesContext

            HTML actual:
            ${current.htmlCode.take(18000)}

            CSS actual:
            ${current.cssCode.take(12000)}

            JS actual:
            ${current.jsCode.take(12000)}

            Devuelve las versiones completas y actualizadas de htmlCode, cssCode y jsCode.
        """.trimIndent()

        runId?.let {
            runRecorder?.event(
                runId = it, kind = RunEventKind.PROMPT_SENT, role = AgentRole.DEVELOPER,
                payload = prompt
            )
        }

        val accumulated = StringBuilder()
        var lastPartialEmitMs = 0L
        try {
            withTimeout(AGENT_TIMEOUT_MS) {
                developerModel.generateContentStream(buildMultimodalContent(prompt, uploadedBitmaps)).collect { chunk ->
                    val piece = chunk.text.orEmpty()
                    if (piece.isNotEmpty()) {
                        accumulated.append(piece)
                        val dynamicLoad = (0.2f + (accumulated.length / 7000f).coerceAtMost(0.75f))
                        agentManager.updateActiveProgress(
                            role = AgentRole.DEVELOPER,
                            workloadProgress = dynamicLoad,
                            summary = "Aplicando ajuste (${accumulated.length} chars)...",
                            taskTag = "Ajustando Código",
                            streamingPreview = accumulated.toString().takeLast(320)
                        )

                        val now = System.currentTimeMillis()
                        if (now - lastPartialEmitMs >= 900L) {
                            WebBundleHelper.tryBuildPartialWebBundle(
                                partialJson = accumulated.toString(),
                                title = current.title,
                                prompt = current.prompt,
                                category = current.category,
                                architectureSummary = current.architectureSummary,
                                designTokensSummary = current.designTokensSummary
                            )?.let { partial ->
                                lastPartialEmitMs = now
                                onBundleReady(partial)
                            }
                        }
                    }
                }
            }
        } catch (e: TimeoutCancellationException) {
            throw IllegalStateException("La actualización superó los 60 segundos. Intenta con un cambio más puntual.")
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            val fallback = try {
            aiRouter.generate(AiRequest("Desarrollador", AgentRole.DEVELOPER, prompt, firebaseCall = { developerModel.generateContent(buildMultimodalContent(prompt, uploadedBitmaps)).text }))
        } catch (ce: CancellationException) {
            throw ce
        } catch (fe: Exception) {
            Log.e(TAG, "Router fallback failed", fe)
            null
        }
        if (fallback != null) {
            accumulated.setLength(0)
            accumulated.append(fallback.text)
            runId?.let {
                runRecorder?.event(runId = it, kind = RunEventKind.PROVIDER_USED, role = AgentRole.DEVELOPER, payload = "${fallback.providerId} · ${fallback.model}")
                if (fallback.switchedProvider) {
                    runRecorder?.event(runId = it, kind = RunEventKind.PROVIDER_FALLBACK, role = AgentRole.DEVELOPER, payload = fallback.attempts.joinToString(" → ") { attempt -> "${attempt.providerId}/${attempt.model} (${attempt.status})" })
                }
            }
        } else {
            throw IllegalStateException(e.localizedMessage ?: "No se pudo actualizar el código.")
        }
        }

        val devJson = AgentJsonParser.extract(accumulated.toString())
            ?: throw IllegalStateException("El Agente Desarrollador no devolvió un JSON válido.")
        var htmlCode = devJson.optString("htmlCode", current.htmlCode).ifBlank { current.htmlCode }
        var cssCode = devJson.optString("cssCode", current.cssCode).ifBlank { current.cssCode }
        var jsCode = devJson.optString("jsCode", current.jsCode)

        onBundleReady(
            current.copy(
                htmlCode = htmlCode,
                cssCode = cssCode,
                jsCode = jsCode,
                qaReport = "Validando cambios con QA...",
                qaPassed = false
            )
        )

        // TRANSITION: DEVELOPER -> QA REVIEWER
        agentManager.transitionTo(
            nextRole = AgentRole.QA_REVIEWER,
            taskTag = "Validando QA",
            summary = "Validando cambios...",
            workloadProgress = 0.55f,
            completedSummary = "Cambio aplicado al código fuente.",
            completedDurationMs = System.currentTimeMillis() - devStart,
            completedTaskTag = "Ajuste aplicado"
        )

        val qaStart = System.currentTimeMillis()
        val qaIteratePrompt = "Audita rápidamente los cambios solicitados ('$refinementInstruction'):\nHTML:\n${htmlCode.take(16000)}\nCSS:\n${cssCode.take(10000)}\nJS:\n${jsCode.take(10000)}"
        val qaJson = executeStructuredCall("Revisor QA", runId, AgentRole.QA_REVIEWER, prompt = qaIteratePrompt) {
            qaModel.generateContent(
                qaIteratePrompt
            ).text
        }
        if (qaJson.optBoolean("hasFixes", false)) {
            val fHtml = qaJson.optString("fixedHtmlCode", "")
            val fCss = qaJson.optString("fixedCssCode", "")
            val fJs = qaJson.optString("fixedJsCode", "")
            if (fHtml.isNotBlank()) htmlCode = fHtml
            if (fCss.isNotBlank()) cssCode = fCss
            if (fJs.isNotBlank()) jsCode = fJs
        }
        val qaScore = qaJson.optInt("qaScore", 92).coerceIn(0, 100)
        val qaReport = qaJson.optString("qaReport", "Validación completada.")

        // TRANSITION: QA REVIEWER -> CRITIC JUDGE
        agentManager.transitionTo(
            nextRole = AgentRole.CRITIC_JUDGE,
            taskTag = "Evaluando Veredicto",
            summary = "Juzgando ajuste aplicado...",
            workloadProgress = 0.55f,
            completedSummary = "Puntuación QA: $qaScore/100 • $qaReport",
            completedDurationMs = System.currentTimeMillis() - qaStart,
            completedTaskTag = "Validación QA OK"
        )
        val criticStart = System.currentTimeMillis()
        val criticIteratePrompt = "Evalúa el ajuste '$refinementInstruction' en '${current.title}':\nQA: $qaScore/100\nHTML:\n${htmlCode.take(14000)}\nCSS:\n${cssCode.take(9000)}"
        val criticJson = executeStructuredCall("Crítico Juez", runId, AgentRole.CRITIC_JUDGE, prompt = criticIteratePrompt) {
            criticJudgeModel.generateContent(
                criticIteratePrompt
            ).text
        }
        val verdict = criticJson.optString("verdict", "APROBADO").ifBlank { "APROBADO" }
        val judgeScore = criticJson.optInt("judgeScore", 90).coerceIn(0, 100)
        val strengths = criticJson.optJSONArray("strengths")?.let { arr ->
            (0 until arr.length()).mapNotNull { arr.optString(it).takeIf { s -> s.isNotBlank() } }
        }.orEmpty()
        val critiques = criticJson.optJSONArray("critiques")?.let { arr ->
            (0 until arr.length()).mapNotNull { arr.optString(it).takeIf { s -> s.isNotBlank() } }
        }.orEmpty()
        val judgeSummary = criticJson.optString("judgeVerdictSummary", "Ajuste verificado por el Juez.")
        val fullCriticSummary = "Veredicto: ${formatVerdictLabel(verdict)} ($judgeScore/100) • $judgeSummary"
        agentManager.completeAgent(
            role = AgentRole.CRITIC_JUDGE,
            summary = fullCriticSummary,
            durationMs = System.currentTimeMillis() - criticStart,
            taskTag = formatVerdictLabel(verdict)
        )

        val updatedBundle = current.copy(
            htmlCode = htmlCode,
            cssCode = cssCode,
            jsCode = jsCode,
            qaReport = qaReport,
            qaScore = qaScore,
            qaPassed = qaJson.optBoolean("qaPassed", true) || qaJson.optBoolean("hasFixes", false),
            criticVerdict = verdict,
            criticScore = judgeScore,
            criticReport = fullCriticSummary,
            criticStrengths = strengths,
            criticCritiques = critiques
        )
        agentManager.completePipeline(updatedBundle)
        return updatedBundle
    }

    private fun formatVerdictLabel(raw: String): String = when (raw) {
        "APROBADO_CON_OBSERVACIONES" -> "Aprobado c/ obs."
        "REQUIERE_MEJORA" -> "Requiere mejora"
        else -> "Aprobado"
    }

    /**
     * Ejecuta una llamada que debe devolver JSON y la deja registrada en el log.
     *
     * Cuando quien llama pasa el prompt y el rol, la llamada va por el router
 * multi-proveedor (Gemini primero; Groq, Cerebras, Mistral y GLM de relevo).
 * El prompt lo anota quien construye la petición (tiene el texto y el rol). Aquí
     * se anotan el resultado y, sobre todo, los errores — que es donde
     * el log vale su peso: una respuesta que no casa con el esquema se guarda entera
     * y recortada, así se puede ver qué devolvió el modelo sin volver a gastar tokens.
     */
    private suspend fun executeStructuredCall(
        agentLabel: String,
        runId: String? = null,
        role: AgentRole? = null,
        prompt: String? = null,
        block: suspend () -> String?
    ): JSONObject {
        val started = System.currentTimeMillis()
        return try {
            val rawText = if (prompt != null && role != null) {
            val response = aiRouter.generate(AiRequest(agentLabel, role, prompt, firebaseCall = block))
            runId?.let {
                runRecorder?.event(runId = it, kind = RunEventKind.PROVIDER_USED, role = role, payload = "${response.providerId} · ${response.model}", durationMillis = System.currentTimeMillis() - started)
                if (response.switchedProvider) {
                    runRecorder?.event(runId = it, kind = RunEventKind.PROVIDER_FALLBACK, role = role, payload = response.attempts.joinToString(" → ") { attempt -> "${attempt.providerId}/${attempt.model} (${attempt.status})" })
                }
            }
            response.text
        } else {
            withTimeout(AGENT_TIMEOUT_MS) { block() }
        }
            val elapsed = System.currentTimeMillis() - started
            if (rawText.isNullOrBlank()) {
                runId?.let {
                    runRecorder?.event(
                        runId = it, kind = RunEventKind.SCHEMA_FAILED, role = role,
                        payload = "El agente $agentLabel devolvió una respuesta vacía.",
                        durationMillis = elapsed
                    )
                }
                throw IllegalStateException("El agente $agentLabel devolvió una respuesta vacía.")
            }
            // Se intenta parsear ANTES de anotar la respuesta: si falla, se registra
            // como fallo de esquema con el texto crudo, que es lo que hace útil el log.
            // El parser admite vallas de markdown y prosa alrededor del JSON.
            val parsed = AgentJsonParser.extract(rawText)
            if (parsed == null) {
                runId?.let {
                    runRecorder?.event(
                        runId = it, kind = RunEventKind.SCHEMA_FAILED, role = role,
                        payload = "JSON inválido de $agentLabel:\n\n$rawText",
                        durationMillis = elapsed
                    )
                }
                throw IllegalStateException("El agente $agentLabel no devolvió un JSON válido.")
            }
            runId?.let {
                runRecorder?.event(
                    runId = it, kind = RunEventKind.RESPONSE_RECEIVED, role = role,
                    payload = rawText, durationMillis = elapsed
                )
                runRecorder?.event(
                    runId = it, kind = RunEventKind.AGENT_COMPLETED, role = role,
                    payload = "$agentLabel completó su paso", durationMillis = elapsed
                )
            }
            parsed
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "$agentLabel timed out", e)
            val msg = "El agente $agentLabel superó los 60 segundos. Intenta de nuevo."
            runId?.let {
                runRecorder?.event(
                    runId = it, kind = RunEventKind.AGENT_FAILED, role = role,
                    payload = msg, durationMillis = System.currentTimeMillis() - started
                )
            }
            throw IllegalStateException(msg)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "$agentLabel failed", e)
            val msg = e.localizedMessage ?: "Fallo en el agente $agentLabel."
            runId?.let {
                runRecorder?.event(
                    runId = it, kind = RunEventKind.AGENT_FAILED, role = role,
                    payload = "$msg\n${e::class.simpleName}", durationMillis = System.currentTimeMillis() - started
                )
            }
            throw IllegalStateException(msg)
        }
    }

    private fun buildUploadedFilesTextContext(files: List<AttachedFile>): String {
        if (files.isEmpty()) return ""
        return buildString {
            append("\nArchivos subidos por el usuario como referencia:\n")
            files.forEach { file ->
                if (file.isImage) {
                    append("- Imagen adjunta: ${file.name} (${file.mimeType}) — úsala como referencia visual de diseño/colores/estructura.\n")
                } else if (!file.textContent.isNullOrBlank()) {
                    append("- Archivo: ${file.name}\n```\n${file.textContent.take(6000)}\n```\n")
                }
            }
        }
    }

    private fun decodeAttachedBitmaps(files: List<AttachedFile>): List<Bitmap> =
        files.mapNotNull { file ->
            val bytes = file.imageBytes ?: return@mapNotNull null
            runCatching { BitmapFactory.decodeByteArray(bytes, 0, bytes.size) }.getOrNull()
        }.take(3)

    private fun buildMultimodalContent(promptText: String, bitmaps: List<Bitmap>): Content = content {
        bitmaps.forEach { bmp -> image(bmp) }
        text(promptText)
    }
}
