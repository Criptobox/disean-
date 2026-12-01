# ForgeStudio — Auditoría y propuesta de mejoras

Repo: `github.com/Criptobox/disean-` · App Android (Kotlin + Jetpack Compose + Room + Firebase AI / Gemini)
~20.500 líneas Kotlin · **120 componentes** en biblioteca · 8 templates · 5 agentes en pipeline

Prototipo navegable de la propuesta: **`prototipo/biblioteca-miniaturas.html`** (ya con 240 diseños)

> ⚠️ **Estado**: los puntos P0 y el agente Bibliotecario **ya están implementados** en `disean-/`.
> Ver **`CAMBIOS-APLICADOS.md`** y el parche `tallerui-arreglos.patch`. Este documento queda como
> auditoría de origen y plan a futuro.

---

## 1. Qué hay hoy (auditoría real del código)

| Pieza | Estado |
|---|---|
| `StarterLibraryCatalog` | 120 componentes **hardcodeados** en 6 archivos (`model/catalog/*.kt`): 12 categorías × 10, con `htmlSnippet` / `cssSnippet` / `jsSnippet` |
| Distribución | 68 `WEB_AND_APK` · 29 `WEB` · 23 `APK` · solo **9** llevan JS |
| `LibraryScreen.kt` (1.376 líneas) | 3 pestañas: Catálogo / Templates / Mi Biblioteca. Tarjetas **solo de texto** |
| `LibraryItemCard` | 3 chips + nombre + descripción + 3 botones. El agente elige "a ciegas" |
| `ComponentInspectorDialog` | Ya tiene preview real (WebView) + tabs HTML/CSS/JS — **solo al abrir el detalle** |
| `StarterLibraryCatalog` vs `WebComponentDefinitionsCatalog` | **Dos catálogos paralelos**: 120 piezas vs 10 piezas distintas (las del drawer de arrastrar). Deuda de diseño clara |
| `MultiAgentOrchestrator` | 5 agentes (Arquitecto → Diseñador → Dev → QA → Crítico). Recibe `attachedComponents` **solo si el usuario adjunta a mano** (máx. lo que toque) |
| Modelos Gemini | `gemini-3.8-flash` con `responseSchema` JSON (bien hecho), timeout 60 s por agente, streaming parcial en el Dev |

### Bugs / fugas de datos que encontré (con línea)

1. **`StudioRepository.kt:48` — `starterTemplate = false` hardcodeado** al leer de Room.
   La UI (`LibraryScreen.kt:743`) usa `!item.starterTemplate` para decidir si muestra "Guardado" y `:431` para `onDelete = null`. Resultado: **todo lo que viene de la BD se trata como no-starter**, y el catálogo del sistema se comporta igual que el tuyo.
2. **`LibraryComponentEntity` (ForgeDatabase.kt:38-48) no guarda `targetPlatform`, `variantTag`, `starterTemplate` ni miniatura.**
   Los 120 componentes tienen plataforma y variante, pero al *guardar* uno en "Mi Biblioteca" **se pierde esa metadata** (no vuelve nunca). Es la razón de fondo de que la biblioteca personal no pueda filtrar por Web/APK correctamente.
3. **`onDelete = { onDeleteComponent(item.id) }` (LibraryScreen.kt:556) sin confirmación ni deshacer.**
   `StudioViewModel.deleteLibraryComponent` borra directo en Room. Un toque mal dado en una fila de botones pequeños = snippet perdido para siempre.
4. **`LibraryScreen.kt:431` — `onDelete = null` en el catálogo**: no puedes quitar del catálogo lo que no quieres ver, y en "Mi Biblioteca" sí se borra sin preguntar. Incoherente.
5. **El Orquestador nunca busca en la biblioteca.** Solo usa lo adjuntado. Con 120 piezas, adjuntar a mano es trabajo manual que el agente podría hacer mejor.
6. **Riesgo de rendimiento**: 120 miniaturas vivas en un `LazyColumn` mal hecho = 120 WebViews. Hay que renderizar solo lo visible (ver §3.3).
7. **`AGENT_TIMEOUT_MS = 60_000` por agente** con 5 agentes en cadena: un pipeline completo puede tardar 3-5 min. El usuario ve el diorama, pero no hay cancelar/reanudar por etapa (hay `CancellationException` propagada, falta UI de "reintentar desde QA").

---

## 2. La idea central: de "lista de snippets" a **biblioteca visual viva**

Hoy la biblioteca es una **base de datos de texto**. Debería ser un **catálogo visual** donde la miniatura *es* el componente renderizado — no una captura estática, sino el HTML/CSS real dentro de un WebView aislado.

Ventajas de hacerlo con render real en vez de PNG:

- **0 assets**: no hay que versionar 120 capturas ni regenerarlas cuando cambie un snippet.
- Lo que ves es **exactamente** lo que el agente recibe en el prompt (no hay desincronización).
- Un componente nuevo del usuario tiene miniatura **al instante**, sin pipeline de imágenes.
- Coste: CPU/WebViews → se resuelve con virtualización + caché en disco (ver §3.3).

---

## 3. Cambios concretos, por orden de impacto

### 3.1 Modelo de datos (migración 2 → 3)

```kotlin
@Entity(tableName = "library_items")
data class LibraryComponentEntity(
    @PrimaryKey val id: String,
    val name: String,
    val category: String,
    val description: String,
    val htmlSnippet: String,
    val cssSnippet: String,
    val jsSnippet: String,
    // NUEVO
    val targetPlatform: String = "WEB_AND_APK",
    val variantTag: String = "",
    val source: String = "USER",        // CATALOG | USER | AI_GENERATED
    val tags: String = "",              // "landing,precios,dark"  -> búsqueda
    val paletteHex: String = "",        // "#ff6b1a,#141724,..."  extraído del CSS
    val isFavorite: Boolean = false,
    val usageCount: Int = 0,            // alimenta el ranking del Bibliotecario
    val deletedAtMillis: Long = 0L,     // soft delete -> deshacer
    val createdAtMillis: Long,
    val updatedAtMillis: Long
)
```

```kotlin
private val MIGRATION_2_3 = object : Migration(2, 3) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("ALTER TABLE library_items ADD COLUMN targetPlatform TEXT NOT NULL DEFAULT 'WEB_AND_APK'")
        db.execSQL("ALTER TABLE library_items ADD COLUMN variantTag TEXT NOT NULL DEFAULT ''")
        db.execSQL("ALTER TABLE library_items ADD COLUMN source TEXT NOT NULL DEFAULT 'USER'")
        db.execSQL("ALTER TABLE library_items ADD COLUMN tags TEXT NOT NULL DEFAULT ''")
        db.execSQL("ALTER TABLE library_items ADD COLUMN paletteHex TEXT NOT NULL DEFAULT ''")
        db.execSQL("ALTER TABLE library_items ADD COLUMN isFavorite INTEGER NOT NULL DEFAULT 0")
        db.execSQL("ALTER TABLE library_items ADD COLUMN usageCount INTEGER NOT NULL DEFAULT 0")
        db.execSQL("ALTER TABLE library_items ADD COLUMN deletedAtMillis INTEGER NOT NULL DEFAULT 0")
    }
}
```

Y el DAO pasa a filtrar borrados:

```kotlin
@Query("SELECT * FROM library_items WHERE deletedAtMillis = 0 ORDER BY updatedAtMillis DESC")
fun observeLibraryItems(): Flow<List<LibraryComponentEntity>>

@Query("UPDATE library_items SET deletedAtMillis = :ts WHERE id = :id")
suspend fun softDelete(id: String, ts: Long)

@Query("UPDATE library_items SET deletedAtMillis = 0 WHERE id = :id")
suspend fun restore(id: String)           // deshacer

@Query("DELETE FROM library_items WHERE deletedAtMillis > 0 AND deletedAtMillis < :cutoff")
suspend fun purgeOlderThan(cutoff: Long)  // limpieza a los 30 días
```

Además: **unificar los dos catálogos**. `WebComponentDefinitionsCatalog` (10) debe desaparecer y el drawer debe construir sus `ComponentDefinition` desde `StarterLibraryCatalog`, para que exista **una sola fuente de verdad**.

### 3.2 Tarjeta con miniatura (Compose)

```kotlin
@Composable
fun LibraryThumbnail(component: LibraryComponent, modifier: Modifier = Modifier) {
    val ctx = LocalContext.current
    // 360dp lógicos renderizados y escalados al ancho real de la tarjeta
    BoxWithConstraints(modifier.clip(RoundedCornerShape(14.dp)).background(Color(0xFF0C0D11))) {
        val scale = maxWidth / 360.dp
        AndroidView(
            factory = { c ->
                WebView(c).apply {
                    setBackgroundColor(android.graphics.Color.parseColor("#0C0D11"))
                    settings.javaScriptEnabled = false          // miniatura = solo CSS, sin JS
                    settings.blockNetworkLoads = true           // sin red, sin fugas
                    isVerticalScrollBarEnabled = false
                    loadDataWithBaseURL(null, thumbDoc(component), "text/html", "utf-8", null)
                }
            },
            modifier = Modifier
                .width(360.dp)
                .height(maxHeight / scale)
                .graphicsLayer { scaleX = scale.value; scaleY = scale.value; transformOrigin = TransformOrigin(0f, 0f) }
        )
    }
}
```

Detalles que importan:

- `javaScriptEnabled = false` en miniaturas (más rápido, sin sorpresas). En el detalle sí se activa.
- Centrar contenido corto: `body { display:flex; align-items:center; justify-content:center; min-height:100vh }`.
- Extraer la paleta del CSS en Kotlin (`Regex("#[0-9a-fA-F]{3,8}")`) para pintar los 4-5 swatches en la tarjeta — la información de color que pediste sin abrir nada.

### 3.3 Virtualización (crítico con 120 piezas)

```kotlin
val listState = rememberLazyListState()
// solo las 6-10 tarjetas visibles (+2 de margen) instancian WebView
val visibleRange by remember { derivedStateOf {
    val info = listState.layoutInfo
    (info.visibleItemsInfo.firstOrNull()?.index ?: 0) - 2 ..
    (info.visibleItemsInfo.lastOrNull()?.index ?: 0) + 2
} }
```

- LazyColumn con `key = { it.id }` (ya está) + `contentType` por categoría.
- Destruir el WebView al salir de pantalla: usar `DisposableEffect` + `webView.destroy()`.
- Caché opcional en disco (`cacheDir/thumbs/{id}_{hash}.webp`) si quieres miniaturas instantáneas al scrollear rápido: WebView → `drawToBitmap` una sola vez.

### 3.4 Vista de detalle (lo que pediste: código, colores y demás)

Ruta nueva: `StudioDestination.ComponentDetail(componentId)`. Estructura (ya implementada en el prototipo):

1. **Preview real** grande (aspecto ajustable: móvil 375 / tablet / desktop), con botón "recargar".
2. **Fila de tokens**: los hex extraídos del CSS, tap = copiar. Debajo: tipografía detectada (`font-family`), `border-radius`, `gap`, sombra.
3. **Spec del componente**: categoría, plataforma, variante, ¿tiene JS?, id del snippet, nº de líneas.
4. **Descripción "para el agente"**: el texto que se inyectará en el prompt (editable → mejora el ranking).
5. **Código** con 3 pestañas + botón copiar + resaltado. (Ya tienes `JetBrainsMonoFontFamily` en el theme.)
6. **Barra de acciones sticky**: `Al lienzo` · `Adjuntar al estudio` · `Guardar copia` · `Eliminar`.
7. **"Usado en N proyectos"**: si borras algo en uso, se avisa (§3.5).

### 3.5 Borrado seguro (lo que pediste: opción de borrar lo que no se desee)

Regla de tres niveles, porque no todo se borra igual:

| Tipo | Acción | Cómo |
|---|---|---|
| Componente de **Mi Biblioteca** | Borrado real, recuperable | Diálogo de confirmación → soft delete → Snackbar **"Deshacer" 8 s** → purga a los 30 días |
| Componente del **catálogo del sistema** | No se borra: se **oculta** | `hidden_catalog_ids` en DataStore; botón 👁 "Ocultar del catálogo" + "Restaurar catálogo" en ajustes |
| Componente **en uso** por un proyecto | Permitido, con aviso | `SELECT COUNT(*) FROM projects WHERE htmlCode LIKE '%' || :id || '%'` → "Se usa en 2 proyectos guardados" |
| Proyecto | Confirmación + deshacer | Mismo patrón, hoy borra directo (`ProjectsScreen.kt:220`) |

```kotlin
fun deleteLibraryComponent(id: String) = viewModelScope.launch {
    val usedIn = repository.countProjectsUsing(id)
    val snapshot = repository.getComponent(id)          // para deshacer
    repository.softDelete(id, System.currentTimeMillis())
    _events.emit(LibraryEvent.Deleted(snapshot, usedIn))
}
// en la UI:
snackbarHostState.showSnackbar(
    message = "«${snapshot.name}» eliminado",
    actionLabel = "Deshacer",
    duration = SnackbarDuration.Long
).also { if (it == SnackbarResult.ActionPerformed) viewModel.restoreComponent(snapshot.id) }
```

Añade también **borrado múltiple** (long-press → selección → "Eliminar 5"), y "Archivar" como alternativa a borrar para las piezas que quieres conservar sin ver.

---

## 4. ¿Se puede tener un agente que busque diseños? **Sí.** Así lo haría

Respuesta corta: sí, y es probablemente la mejora con mejor relación impacto/esfuerzo del proyecto, porque **toda la biblioteca ya está estructurada** (categoría + descripción + tags + plataforma). Falta el índice y el rol.

### 4.1 Arquitectura de 3 niveles (de gratis a potente)

```
                      brief del usuario / del Arquitecto
                                    │
                    ┌───────────────▼────────────────┐
  NIVEL 1 (local,   │  Índice BM25 en memoria        │  0 tokens, <5 ms
   sin tokens)      │  120 docs → top 12 candidatos  │
                    └───────────────┬────────────────┘
                                    │
                    ┌───────────────▼────────────────┐
  NIVEL 2 (Gemini)  │  Agente "Bibliotecario"        │  ~1 llamada, 12 items
                    │  rerank → JSON {id,reason,score}│
                    └───────────────┬────────────────┘
                                    │
                    ┌───────────────▼────────────────┐
  NIVEL 3           │  Auto-adjuntar al pipeline     │  → attachedComponents
                    │  (Arquitecto / Desarrollador)  │
                    └────────────────────────────────┘
```

### 4.2 Nivel 1 — índice local (sin coste, funciona offline)

```kotlin
object LibraryIndex {
    private var docs: List<IndexedComponent> = emptyList()

    fun rebuild(items: List<LibraryComponent>) {
        docs = items.map { c ->
            IndexedComponent(
                component = c,
                tokens = tokenize("${c.name} ${c.name} ${c.description} ${c.variantTag} ${c.tags}"),
                vector = bagOfWords(tokenize("${c.description} ${c.tags}"))   // embeddings baratos
            )
        }
    }

    fun search(brief: String, limit: Int = 12): List<ScoredComponent> {
        val q = tokenize(brief)
        val scored = docs.map { d -> d to bm25(q, d.tokens, avgLen = 24.0) }
            .filter { it.second > 0.0 }
            .sortedByDescending { it.second }
        // diversidad: máx. 2 por categoría para que el brief quede cubierto
        val perCat = mutableMapOf<String, Int>()
        return scored.filter { (d, _) ->
            val n = perCat.merge(d.component.category, 1, Int::plus)!!
            n <= 2
        }.take(limit)
            .map { (d, s) -> ScoredComponent(d.component, s, explain(q, d)) }
    }
}
```

`explain()` devuelve el **motivo legible** ("coincide en nombre", "categoría Tarjetas por 'precio'", "sirve en APK") — eso es lo que hace que el usuario confíe en la sugerencia, y es lo que se muestra en el prototipo con `score 98`.

Si quieres ir más allá sin llamar a la nube: `MediaPipe Text Embedder` o `mlkit` con un modelo de 20-30 MB on-device da embeddings reales y afina mucho la semántica ("panel de control" ≈ "dashboard"). Guarda los vectores en Room (blob FloatArray).

### 4.3 Nivel 2 — el agente Bibliotecario (rerank)

Nuevo rol en el enum, encaja en tu arquitectura existente:

```kotlin
enum class AgentRole(...) {
    ARCHITECT(...), DESIGNER(...), DEVELOPER(...), QA_REVIEWER(...), CRITIC_JUDGE(...),
    LIBRARIAN(
        title = "Bibliotecario de Diseño",
        subtitle = "Búsqueda & Curaduría",
        responsibility = "Traduce el brief en los componentes de la biblioteca que mejor lo resuelven."
    )
}
```

```kotlin
private val librarianModel by lazy {
    val schema = Schema.obj(
        properties = mapOf(
            "picks" to Schema.array(
                Schema.obj(properties = mapOf(
                    "id" to Schema.string("id exacto del candidato"),
                    "reason" to Schema.string("por qué encaja, en una frase"),
                    "score" to Schema.integer("0-100 de relevancia"),
                    "role" to Schema.string("hero|cta|prueba_social|formulario|nav|footer|dato")
                )),
                "Componentes elegidos, ordenados por relevancia"
            )
        )
    )
    Firebase.ai.generativeModel(
        modelName = "gemini-3.8-flash",
        generationConfig = generationConfig { responseMimeType = "application/json"; responseSchema = schema },
        systemInstruction = content { text(
            "Eres el Bibliotecario de ForgeStudio. Recibes un brief y una lista corta de componentes REALES " +
            "de la biblioteca. Elige solo los que aporten al brief, nunca inventes ids ni componentes. " +
            "Prefiere 4-8 piezas que cubran secciones distintas antes que 8 variantes del mismo tipo."
        ) }
    )
}
```

Prompt (barato: solo los 12 candidatos, no los 120):

```
Brief del usuario: <prompt>
Tipo de proyecto: <ProjectCategory.label>
Candidatos (id | nombre | categoría | plataforma | descripción):
  card_pricing_featured | Tarjeta de Precios Destacada | CARDS | WEB_AND_APK | ...
  ... (12 líneas)
Devuelve JSON con los que realmente sirvan.
```

### 4.4 Nivel 3 — integración con el pipeline actual

Es un cambio pequeño en `MultiAgentOrchestrator.runAutonomousTeamPipeline`:

```kotlin
suspend fun runAutonomousTeamPipeline(..., autoPickLibrary: Boolean = true) {
    val attached = if (autoPickLibrary && attachedComponents.isEmpty()) {
        val brief = userPrompt + " " + category.architectGuidance
        val candidates = LibraryIndex.search(brief, limit = 12)
        librarianModel.rerank(brief, candidates)      // nivel 2, opcional
            .also { agentManager.updateLibrarianProgress(it) }   // se ve en el diorama
            .map { pick -> library.find { it.id == pick.id }!! }
    } else attachedComponents

    // ... el resto del pipeline sigue igual, ya usa `attached`
}
```

Puntos finos:

- **No rompe lo que existe**: si el usuario adjuntó algo, se respeta. El auto-pick es un *fallback*, no un reemplazo.
- Reutiliza `AgentManager` para animar al Bibliotecario en el diorama (ya tienes `AgentWorkshopDiorama` y `ForgeBotAvatar`, solo añades un estado).
- Tras generar el proyecto, **feedback loop**: los componentes usados incrementan `usageCount` → suben en el ranking la próxima vez (es el "aprende de lo que funciona" barato).
- Guarda `usedComponentIds` en `WebProjectEntity` → estadística real de "qué diseños funcionan".

### 4.5 Páginas nuevas que esto habilita

| Pantalla | Para qué | Ruta propuesta |
|---|---|---|
| **Buscador de diseños** (pestaña "Agente IA" dentro de Biblioteca, ya en el prototipo) | El agente encargado: escribes el brief, devuelve top-K con motivo + score, adjuntas con un tap | `LibraryScreen` tab 3 |
| **Colecciones / Boards** | Agrupar a mano ("Landing SaaS", "Dark dashboard") para que el agente busque *dentro* de una colección | `StudioDestination.Collections` |
| **Explorar por proyecto** | Desde "Mis Proyectos": "componentes usados en este proyecto" + "componentes similares" | detalle de proyecto |
| **Panel de estadísticas de biblioteca** | Top 10 más usados, categorías huérfanas, piezas nunca usadas (candidatas a borrar) | ajustes |
| **Importar/Exportar JSON** | Compartir un componente o una colección entre dispositivos/usuarios | ajustes |

---

## 5. Backlog priorizado

| # | Mejora | Impacto | Esfuerzo | Prioridad |
|---|---|---|---|---|
| 1 | Miniatura viva en tarjeta (grid 2 col) + virtualización | 🔥🔥🔥 | M | **P0** |
| 2 | Vista de detalle con tokens de color + código + copiar | 🔥🔥🔥 | M | **P0** |
| 3 | Borrado con confirmación + deshacer + ocultar catálogo | 🔥🔥🔥 | S | **P0** |
| 4 | Migración BD: plataforma, variante, tags, palette, source | 🔥🔥 | S | **P0** (arregla bug 2) |
| 5 | Agente Bibliotecario (BM25 + rerank) + auto-adjuntar | 🔥🔥🔥 | M | **P1** |
| 6 | Unificar los dos catálogos en una fuente | 🔥🔥 | S | **P1** (deuda) |
| 7 | Favoritos, colecciones, ordenar por uso/recientes | 🔥🔥 | S | **P1** |
| 8 | Búsqueda difusa + sinónimos + filtro por color/tiene-JS | 🔥🔥 | S | **P1** |
| 9 | Feedback loop `usageCount` + "usado en N proyectos" | 🔥 | S | **P2** |
| 10 | Import/Export JSON de componentes y colecciones | 🔥 | M | **P2** |
| 11 | Caché de miniaturas en disco (primer scroll instantáneo) | 🔥 | M | **P2** |
| 12 | Reintentar pipeline desde una etapa fallida (QA) | 🔥 | S | **P2** |

**S** ≤ 1 día · **M** ≈ 2-4 días.

---

## 6. Riesgos a vigilar

- **WebViews**: 120 instanciados = OOM en gama baja. Obligatorio el §3.3, y `blockNetworkLoads = true` en miniaturas.
- **Costo de tokens**: el Bibliotecario con 12 candidatos son ~1.500 tokens de entrada; con 120 serían ~15.000 por generación. Nunca metas el catálogo completo al prompt (además empeora la elección: los modelos se pierden con listas largas).
- **`gemini-3.8-flash` / Firebase AI + App Check**: si el Bibliotecario es una llamada extra, cuenta el tiempo total. Sugerencia: BM25 local *primero* para el preview inmediato, y el rerank opcional en paralelo al Arquitecto (no en serie).
- **Migración Room**: los 120 componentes no están en la BD (son constantes). Decide si quieres **sembrarlos** en la tabla al primer arranque (`source = CATALOG`). Eso te da una sola ruta de código para catálogo y personal, y te permite favoritos/ocultos sobre el catálogo sin DataStore aparte. **Recomendado.**
- **Accesibilidad**: 120 tarjetas con botones de 24 dp no cumplen el mínimo táctil de 48 dp que ya usas en el resto (`minimumInteractiveComponentSize`). En la versión de producción, la tarjeta abre el detalle y las acciones secundarias van en el sheet, no 3 botones en la fila.

---

## 7. Orden de implementación sugerido

**Semana 1 — la biblioteca se ve**
Migración 2→3 · seed del catálogo en Room · `LibraryThumbnail` + virtualización · grid/lista · filtros con contador.

**Semana 2 — el detalle y el borrado**
Pantalla de detalle (preview grande, tokens, código, copiar) · confirmación + undo + ocultar catálogo · favoritos.

**Semana 3 — el agente que busca**
`LibraryIndex` BM25 + `explain()` · rol `LIBRARIAN` con schema JSON · auto-pick en el orquestador · pestaña "Agente IA" · feedback `usageCount`.

**Semana 4 — pulido**
Colecciones · import/export · caché de miniaturas · arreglar el catálogo duplicado · tests de migración y de ranking.

---

### Cómo ver el prototipo

Abre `prototipo/biblioteca-miniaturas.html` (funciona offline, sin dependencias).
Prueba: **Catálogo** → toca una miniatura (detalle con tokens y código) → 🗑 (borrado con confirmación) →
pestaña **Agente IA** → botón "Buscar diseños para mi proyecto" → verás el ranking con motivo y score, y las 3 primeras se auto-adjuntan al prompt.
