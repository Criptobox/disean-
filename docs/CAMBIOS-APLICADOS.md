# ForgeStudio — Arreglos aplicados + 120 diseños nuevos

Repo base: `github.com/Criptobox/disean-` · Todo está aplicado en `disean-/` y exportado como
**`parche-arreglos.patch`** (verificado: aplica limpio sobre el repo original).

```
14 archivos · +4.290 / −148 líneas
3 archivos nuevos: PremiumDesignCatalog (120 diseños) · LibraryLibrarian · LibraryThumbnail
```

---

## 1. Los 120 diseños nuevos (10 por categoría)

`app/src/main/java/com/example/model/catalog/PremiumDesignCatalog.kt` — 2.782 líneas, 120 piezas
originales escritas a mano en HTML + CSS3 (+JS cuando aporta interacción real).

| Categoría | 10 piezas nuevas |
|---|---|
| Tipografía | Titular cinético · Terminal mono · Título vertical · Titular hueco · Cifras ledger · Letra capital · Subrayado marker · M3 Title APK · Cita con comillas · Banda CTA |
| Inicio de sesión | Bío scan · PIN keypad · Face ID · SSO corporativo · Login 2 pasos · QR login · Códigos 2FA · Invitado · Medidor de contraseña · Split marca |
| Botones | Shimmer · Hold para confirmar · Morph a check · Contador de plazas · Copiar snippet · Seguir/on · Stack APK · Rail de iconos · Par de CTA · Deslizar destructivo |
| Barras de abajo | 5 tabs · Dots · Carrito fijo · Media player · Pista de swipe · Migas móviles · Chat input · Safe area · Chips de filtro · Subida en curso |
| Avatares | Grupo +N · Anillo de progreso · Upload cámara · Nombre + rol · Iniciales degradado · Tile con badge · Testimonio · Insignia LIVE · Cuentas múltiples · Org/departamento |
| Tarjetas | Imagen overlay · KPI sparkline · Seleccionable · Horizontal lista · Flip 3D · Galería carrusel · Timeline · Estado vacío · Cupón · Glass métrica |
| Hero | Centrado con badge · Split visual · Malla de degradados · Ventana de código · Vídeo · App móvil · Buscador · Precio teaser · Prueba social · Ultra minimal |
| Navegación | Top bar avatar · Pills · Sidebar rail · Command palette · Stepper · Segmentado · Mega menú · Sticky back · Chips activos · Badge tabs |
| Formularios | Etiqueta flotante · OTP 6 cajas · Moneda · Multiselección · Estrellas · Dropzone · Dirección · Rango dual · Consentimiento · Newsletter inline |
| Layouts | Bento asimétrico · Cabecera sticky · Sidebar + main · Form 2 columnas · Split 50/50 · 3 columnas · Divisores · Masonry · Scroll snap · Scaffold vacío |
| Dashboards | Embudo · Área SVG · Heatmap · Objetivos · Live feed · Tabla comparativa · Spark grid · Donut · Alertas · Balance |
| Widgets & Modales | Confirmación · Bottom sheet · Toast undo · Onboarding · Cuenta atrás · Popover · Skeleton · QR share · Hint de atajo · Modal de progreso |

**Calidad verificada automáticamente**
- ✅ 0 errores de JavaScript en el render de los 120.
- ✅ **0 desbordamientos horizontales a 390 px** (prueba headless midiendo `scrollWidth` real; 4 piezas se corrigieron).
- ✅ Sin `"""` ni `$` sin escapar (romperían los raw strings de Kotlin), ids únicos, 10 por categoría.
- ✅ Autocontenidos: sin fuentes, imágenes ni CDN externos.

**Ahora el catálogo tiene 240 diseños** (120 originales + 120 nuevos) = 20 por categoría.

---

## 2. Arreglos P0 aplicados

### 2.1 Metadata que se perdía al guardar (bug real)
`StudioRepository` forzaba `starterTemplate = false` al leer de Room y **no persistía**
`targetPlatform` ni `variantTag`. Resultado: al guardar un componente del catálogo se perdía su
plataforma y su variante para siempre.

- `LibraryComponentEntity` + migración **Room 2 → 3**: `targetPlatform`, `variantTag`, `source`,
  `isFavorite`, `usageCount`, `deletedAtMillis`.
- `LibraryComponent` gana `source: LibrarySource` (`CATALOG` / `USER` / `AI_GENERATED`),
  `isFavorite`, `usageCount` y dos helpers: `paletteColors()` y `codeLineCount()`.
- `toModel()` / `saveLibraryItem()` conservan y devuelven todo.

### 2.2 Borrado seguro (lo que pediste)
- **Diálogo de confirmación** antes de borrar (`ConfirmDeleteComponentDialog`), tanto en
  "Mi Biblioteca" como en el catálogo.
- **Soft delete**: `deletedAtMillis` → la pieza desaparece al instante pero se puede recuperar.
- **Snackbar con acción "Deshacer"** (tocar restaura y lo confirma).
- **Purga automática a los 30 días** y consulta de papelera disponible en el DAO.
- **Favoritos** con un toque (♥ en la miniatura) + contador de uso.

### 2.3 Miniatura viva en la biblioteca (lo que pediste)
- `ui/components/LibraryThumbnail.kt`: monta el **HTML/CSS real del snippet** en un WebView
  aislado y lo escala a la tarjeta (`graphicsLayer`, origen 0,0).
- Sin JS (`javaScriptEnabled = false`) y sin red (`blockNetworkLoads = true`).
- Se destruye con `onRelease` → dentro del `LazyColumn` solo existen WebViews de lo visible.
- **Sin assets**: un componente nuevo tiene miniatura al instante y siempre coincide con lo que
  recibe el agente.
- La tarjeta ahora muestra: miniatura, chips de categoría/plataforma, badge `JS`,
  **paleta de colores extraída del CSS**, nº de líneas, variante, favorito y las acciones.

### 2.4 Catálogo unificado y sembrado en Room
- `StarterLibraryCatalog` es la **única fuente**: `starterComponents` (120) + `premiumComponents` (120)
  = `starterComponentsAll` (240) con `totalCount`, `countByCategory` y `byCategory()`.
- `StudioRepository.seedCatalogIfNeeded()` siembra los 240 en Room la primera vez
  (idempotente, comprobando `source = CATALOG`), así el catálogo se puede marcar favorito,
  contar usos o borrar **sin código especial**.

### 2.5 Agente Bibliotecario (lo que pediste: que los agentes busquen diseños)
- `ai/LibraryLibrarian.kt`: índice **BM25 en memoria** sobre los 240 diseños (nombre ×2,
  categoría, variante, descripción), con sinónimos por categoría, stopwords en español,
  diversidad de categorías y relleno inteligente. **0 tokens, <5 ms.**
- Devuelve `LibraryMatch(component, score 48-98, reason legible, matchedTerms)`.
- Casos probados (sobre las 240 piezas):

  | Brief | Top resultados |
  |---|---|
  | "landing de finanzas con precios, testimonios y login social" | Testimonio 98 · Tarjeta Glass 93 · Login Social 83 · Login 2 Pasos 77 · Tabla de Precios 69 |
  | "dashboard de métricas con gráficos y tabla" | Tabla Comparativa 98 · Tabla con Buscador 97 · KPIs Live 90 · Embudo 85 · Donut 84 |
  | "tienda con carrito y filtros de producto" | Tarjeta Producto 98 · Rail de Filtros 89 · Barra de Carrito 85 |
  | "app android con barra inferior y ajustes" | Barra Glass 98 · Barra con Iconos 94 · Ajustes Switch 76 · TopAppBar 76 |

- **Integrado en el pipeline**: `runAutonomousTeamPipeline(..., libraryCatalog, onLibrarianPicked)`.
  Si el usuario no adjuntó nada, el Bibliotecario elige 5 piezas y las inyecta como
  `attachedComponents` para el Arquitecto y el Desarrollador. Si adjuntó algo, se respeta.
- **Feedback loop**: `registerComponentUsage()` sube `usageCount` de las piezas usadas, que
  puntúan más en la siguiente búsqueda.
- `searchLibraryForBrief()` + `attachLibrarianPicks()` quedan expuestos en el ViewModel para
  la pestaña "Agente IA" de la biblioteca.

---

## 3. Cómo aplicarlo

```bash
cd disean-
git apply /ruta/parche-arreglos.patch
```

Y si prefieres revisar: `git apply --stat parche-arreglos.patch`.

---

## 3-bis. Pestaña "Agente IA" y detalle (añadido en esta tanda)

- **4ª pestaña en la Biblioteca: `Agente IA`** (`LibrarianPanel`). El usuario escribe un brief,
  ve los 8 diseños propuestos con **score, motivo y barra de progreso**, puede tocar cualquiera
  para abrir el detalle, o **"Adjuntar 3"** para inyectarlos en el estudio. Incluye 4 briefs de
  ejemplo para probar sin escribir. Backend: `searchLibraryForBrief()` / `attachLibrarianPicks()`.
- **Detalle enriquecido** (`ComponentInspectorDialog`): ahora la cabecera muestra la **paleta real
  del CSS**, plataforma, categoría, nº de líneas y un botón que **copia HTML + CSS + JS** de una vez,
  además de las 4 pestañas de código que ya existían.
- **Borrado de proyectos con confirmación** (`ProjectsScreen`): antes se borraba al toque y es
  irreversible; ahora avisa de que se pierden archivos e historial.

## 4. Qué falta / siguiente paso

1. **Compilar y probar en Android Studio.** El sandbox donde trabajé tiene 2 GB de RAM y el
   toolchain Android (AGP 9.1 + Kotlin 2.4 + KSP) no compila ahí, así que **el código no está
   compilado**. Sí está verificado de forma estática (balance de bloques, imports, referencias
   cruzadas, `git apply --check`) y los 120 diseños se probaron renderizados en navegador real.
   Riesgo principal: nombres de iconos de Compose (`FavoriteBorder` viene de
   `material-icons-core`, que ya está en `build.gradle.kts`).
2. **Probar la migración 2 → 3** con una base existente (abrir la app con datos viejos).
3. **Reranking con Gemini** sobre los 12 candidatos del BM25 (opcional, mejora la semántica:
   "panel de control" ≈ "dashboard"). El punto de enganche es `LibraryLibrarian.search()`.
4. **Unificar `WebComponentDefinitionsCatalog`** (el catálogo de 10 del drawer) con el catálogo único.
5. **Ocultar piezas** en vez de borrarlas cuando son del sistema (`hidden_catalog_ids`).

---

## 5. Archivos del entregable

| Archivo | Qué es |
|---|---|
| **`forgestudio-v1.1-github.zip`** | **Repo completo listo para subir a GitHub** (sin `.git`, sin `.env`, sin builds) |
| `parche-arreglos.patch` | Solo el diff, si prefieres aplicarlo sobre tu clon |
| `disean-/` | El repo ya modificado |
| `prototipo/biblioteca-miniaturas.html` | Prototipo interactivo actualizado a **240 diseños** |
| `prototipo/catalogo-240-componentes.json` | Los 240 diseños en JSON (para el índice o una web) |
| `gen/revision120.html` | Hoja de contactos: los 120 nuevos renderizados (revisión visual) |
| `PROPUESTA-MEJORAS.md` | Auditoría y plan de mejoras completo |

---

## Fase 4 — Corrección del build + actualizaciones desde la app (v1.2)

### 1. Por qué fallaba el workflow

El run `46587545296` (sha `0759321`) murió en `assembleDebug`, no en la subida. Causa: un
`replace()` sobre `MainActivity.kt` usando `SnackbarHost` como texto de búsqueda borró también
el **import de `SnackbarHostState`** (es prefijo del nombre). El resto de símbolos `material3`
se importan de uno en uno, así que no había ningún otro sitio donde resolverlo → `unresolved
reference`. Restaurado, y añadido el `import androidx.compose.foundation.Image` que faltaba
en `StudioNavigationDrawer.kt`.

Verificación añadida al flujo de trabajo: comparar imports contra `git show HEAD:<file>` en cada
`.kt` tocado. Ahora da **0 imports eliminados**.

### 2. Actualizaciones dentro de la app

| Pieza | Archivo |
|---|---|
| Comprobación, descarga y permiso de instalación | `app/src/main/java/com/example/update/UpdateChecker.kt` |
| Diálogo con progreso y novedades | `app/src/main/java/com/example/ui/components/UpdateDialog.kt` |
| Pantalla **Ajustes** con "Buscar actualizaciones" | `app/src/main/java/com/example/ui/screens/SettingsScreen.kt` |
| Conexión en la pantalla principal | `MainActivity.kt` (estado + `LaunchedEffect` + polling del `DownloadManager`) |
| Rutas para el `FileProvider` | `res/xml/file_paths.xml` → `<files-path name="updates" path="updates/" />` |
| Contrato de versión | `update.json` en la raíz del repo |

- Comprueba al arrancar con límite de **una vez cada 6 h**; manual desde Ajustes cuando quieras.
- Descarga con `DownloadManager` a `filesDir/updates/` y abre el instalador con `FileProvider`.
- Si falta el permiso de "instalar apps desconocidas", lleva a la pantalla del sistema.
- "Más tarde" guarda la versión omitida; una versión obligatoria no se puede omitir.

### 3. Workflow

- `permissions: contents: write` y nuevo paso que **publica la release** `vX.Y` con el APK en cada
  push a `main`. `update.json` apunta a `releases/latest/download/ForgeStudio-debug.apk`, URL
  estable que no hay que mantener.
- La versión se lee de `build.gradle.kts`; ya está en **versionCode 3 / versionName 1.2**.

### 4. Cómo se ha verificado sin Gradle

Se descargó el compilador de Kotlin 2.1 y se compilaron de verdad los módulos de lógica contra
stubs mínimos de las APIs de Android: `UpdateChecker.kt` y `LibraryLibrarian.kt` **compilan
limpios**. `SettingsScreen.kt`/`UpdateDialog.kt` no son compilables así (necesitan Compose), y
ahí la garantía es el escáner estático + revisión de imports.

---

## Fase 5 — Segundo fallo de build (run `46589361739`) y verificación real

### La causa

En el bucle que vigila la descarga del `DownloadManager` declaraba `val status` y después
volvía a declarar `status` al desestructurar el `Triple`:

```kotlin
val status = runCatching { ... }        // Triple<Long, Long, Int>
val (downloaded, total, status) = status  // ← redeclara "status" en el mismo scope
```

Error: `conflicting declarations`. Corregido renombrando a `snapshot` / `statusCode`.
**Reproducido y verificado**: al reintroducir el fallo en una copia, el compilador marca
exactamente esas dos líneas (174 y 191) y nada más.

### Cómo se ha verificado esta vez (sin Gradle)

Se montó un typecheck real del proyecto completo:

- `android.jar` de la plataforma 34 (el de verdad, 26 MB).
- Compose UI/Foundation/Material3 + iconos, Activity, Lifecycle, Room, Firebase, coroutines
  descargados de Google Maven / Maven Central.
- **El plugin del compilador de Compose activado** (`-Xplugin=compose-compiler-plugin.jar`),
  que es lo que valida llamadas a `@Composable`. Sin él, la mitad de los errores típicos no salen.
- Stubs automáticos de `R` y `BuildConfig`, que los genera AGP.

Resultado: **0 errores** en los 39 archivos. El script queda en `gen/kt_full_typecheck.sh`
(fuera del ZIP, es herramienta de desarrollo) para repetirlo en un comando.

También se ejecutó `aapt2` de verdad: `compile` de todos los recursos y `link` del manifest,
ambos en verde, con `R.java` generado. Eso descarta recursos, iconos y nombres de archivo,
que es la otra causa frecuente de fallo en `assembleDebug`.

### Dos fallos de funcionalidad corregidos por el camino

1. **`REQUEST_INSTALL_PACKAGES` no estaba en el manifest** → la instalación del APK habría
   fallado en el dispositivo. Añadido.
2. **Authority del `FileProvider`**: el manifest la declara como `${applicationId}.fileprovider`
   y el `applicationId` es `com.aistudio.forgestudio.krmqvx`, **distinto** del `packageName`
   (`com.example`) y del `namespace`. `UpdateChecker` la construía con `context.packageName`,
   así que `getUriForFile` habría lanzado `IllegalArgumentException`. Ahora comprueba cuál
   está registrada de verdad con `resolveContentProvider`.

### Cambio en el workflow

El log del build ahora se guarda en `build.log` y un paso con `if: failure()` extrae las líneas
de error reales (`e:`, `AAPT: error`, `Caused by:`, `* What went wrong:`) y las publica como
anotaciones de GitHub. La próxima vez, el mensaje de error aparecerá en el panel de Annotations
en lugar de perderse entre 300 líneas de volcado.
