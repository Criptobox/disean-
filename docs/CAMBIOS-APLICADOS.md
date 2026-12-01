# ForgeStudio — Arreglos aplicados + 120 diseños nuevos

Repo base: `github.com/Criptobox/disean-` · Todo está aplicado en `disean-/` y exportado como
**`tallerui-arreglos.patch`** (verificado: aplica limpio sobre el repo original).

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
git apply /ruta/tallerui-arreglos.patch
```

Y si prefieres revisar: `git apply --stat tallerui-arreglos.patch`.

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
| **`tallerui-v1.5-github.zip`** | **Repo completo listo para subir a GitHub** (sin `.git`, sin `.env`, sin builds) |
| `tallerui-arreglos.patch` | Solo el diff, si prefieres aplicarlo sobre tu clon |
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

---

## Fase 6 — Un solo APK y actualizaciones sin desinstalar

### Por qué había que desinstalar antes de instalar

Cada ejecución del workflow generaba **una clave de firma nueva**. Android solo permite
instalar un APK encima de otro si comparten `applicationId` **y firma**; al cambiar la firma,
obliga a desinstalar primero. Es el motivo de que hubiera que borrar la app en cada versión.

Solución: clave única y estable en el repo.

- `forgestudio.keystore` (PKCS12, alias `forgestudio`, valid 10.000 días) en la raíz del repo.
- `app/build.gradle.kts` → `signingConfigs.debugConfig` la usa si existe.
- SHA-256 de la clave: `27:8B:6A:45:68:18:75:AD:73:19:FC:DB:D6:8D:CC:44:F8:D9:C0:C4:1E:67:76:8F:8A:F8:BE:6C:D7:E4:2E:EC`
- Se quitó `debug.keystore` del `.gitignore`.

> Esta clave es de desarrollo: sirve para publicar el APK por GitHub y actualizar sin
> desinstalar. **No** vale para Play Store, que exige su propio keystore de subida guardado
> en los secrets del repo.

### Por qué salían dos APK

El workflow copiaba el binario a dos nombres porque `update.json` apuntaba a
`releases/latest/download/ForgeStudio-debug.apk`, un nombre fijo que no podía cambiar.
Ahora **el `update.json` se genera en cada build** y se publica junto al APK en la release,
así que:

- La release tiene **un único APK**: `ForgeStudio-v1.2.apk`.
- El chequeo de actualizaciones lee `releases/latest/download/update.json`, que siempre
  coincide con el binario publicado. **Ya no hay que editar `update.json` a mano**, ni en el
  repo ni en la app. Ese archivo de la raíz queda solo como referencia.

### Tiempo de compilación

Se compila únicamente `assembleDebug` (el release no se toca, requiere keystore de subida).
Para bajar más el tiempo, lo eficaz es activar la caché de Gradle en el workflow
(`gradle/actions/setup-gradle` con `cache-read-only: false`), que reutiliza las dependencias
entre ejecuciones. Si el primer build tarda ~2 min, los siguientes suelen bajar bastante.

---

## Fase 7 — Tercera generación: 60 diseños y 8 estilos visuales

### Lo que se añadió

`model/catalog/DesignStyleCatalog.kt` — 60 diseños nuevos (5 por categoría) que aportan ocho
lenguajes visuales que las generaciones anteriores no cubrían:

| Estilo | Rasgos |
|---|---|
| Glass | Superficies translúcidas, `backdrop-filter`, bordes de luz |
| Neón | Alto contraste, halo cian/magenta sobre negro |
| Brutalista | Bordes gruesos, sombra sólida, tipografía bold |
| Pastel | Tonos suaves, radios amplios, sombra difusa |
| Editorial | Serif, filetes finos, capitular, ritmo de revista |
| Orgánico | Radios asimétricos, salvia, formas curvas |
| Retro | Paleta limitada, doble borde, sombreado de consola |
| Terminal | Monoespaciado, prompt, densidad de log |

Catálogo total: **300 diseños, 25 por categoría**. Prefijo `g3-` en las clases para no colisionar.
Verificado: 0 ids duplicados, 0 piezas sin variante, HTML balanceado y CSS con llaves correctas
en las 60 (comprobado con script, no a ojo).

Los estilos son **buscables**: `variantTag` ya entraba en `matchesQuery` de la biblioteca, así
que escribir "glass" filtra los cinco diseños de ese estilo.

### Dos fallos de la biblioteca corregidos por el camino

1. **El sembrado solo insertaba la primera generación.** `seedCatalogIfNeeded` usaba
   `starterComponents` (120) en lugar de `starterComponentsAll`, así que las 120 piezas Premium
   de la segunda generación nunca llegaban a la base de datos.
2. **Nunca se añadían piezas nuevas a quien ya tenía la biblioteca.** La condición era
   "si ya hay alguna fila del catálogo, no insertes nada". Ahora compara ids
   (`catalogIds()`) e inserta solo lo que falta, sin duplicar ni resucitar lo que el usuario
   borró (los ids borrados también cuentan como existentes).

### Vista previa de los 60

`prototipo/estilos-g3.html` — hoja autocontenida con las 60 piezas renderizadas, generada
desde el código Kotlin. Sirve para revisar los estilos sin compilar la app.

### Propuesta de mejoras

`IDEAS-MEJORAS.md` — 11 propuestas priorizadas por coste/impacto, con lo que ya existe y lo
que falta exactamente en cada una.

---

## Fase 8 — Cuarta generación: 600 diseños, 50 por categoría

### Cómo se generaron

Escribir 300 piezas a mano garantiza relleno repetido. En su lugar se combinaron **dos ejes
independientes**:

- **Estructura** — 5 patrones de maquetación distintos por categoría: qué elementos hay y cómo
  se ordenan (p. ej. en Tarjetas: precio, métrica, artículo, perfil y testimonio).
- **Piel** — 12 paletas visuales completas: Monocromo, Duotono, Alto contraste, Gradiente,
  Suizo, Clay, Cyber, Papel, Nórdico, Pixel, Botánico y Lujo. Cada piel define color, tipografía,
  radios, bordes, sombras y densidad.

Cada pieza cruza un patrón con una piel, así que dos diseños de la misma categoría nunca repiten
estructura **y** aspecto a la vez.

`model/catalog/ExpandedDesignCatalog.kt` — 300 piezas nuevas, prefijo `g4-`.
Generador reproducible: `gen/gen_g4.py` (fuera del ZIP, es herramienta de desarrollo).

### Verificación (no a ojo)

| Comprobación | Resultado |
|---|---|
| Total del catálogo | **600** |
| Por categoría | **50** en las 12 |
| Ids duplicados | Ninguno |
| Nombres únicos | 300 / 300 |
| HTML idéntico entre dos piezas | Ninguno |
| CSS únicos | 300 / 300 |
| Tokens sin sustituir | Ninguno |
| HTML desbalanceado | Ninguno (300) |
| CSS con llaves descuadradas | Ninguno (300) |
| Typecheck del proyecto con Compose | 0 errores |

### Al sembrar

`seedCatalogIfNeeded` ya inserta solo lo que falta por id, así que una instalación con 300
piezas recibe las 300 nuevas sin duplicar ni perder favoritos ni contadores de uso. El primer
arranque tras actualizar inserta las nuevas de una vez; es un proceso de un solo uso.

### Vista previa

`prototipo/catalogo-600.html` — las 300 piezas nuevas renderizadas, agrupadas por categoría.

---

## Fase 9 — Cristal real, esquinas redondeadas, avatares robot y pantallas de app (v1.3)

Añadido **sin tocar** ninguna de las 600 piezas anteriores. El catálogo pasa de **600 a 695**.

| Generación | Piezas | Qué es | Prefijo |
|---|---|---|---|
| g5 · cristal | 25 | Tarjetas, botones, paneles, barras y modales con `backdrop-filter` **real** (2-3 capas de desenfoque + saturación, borde especular `inset 0 1px 0`, reflejo en `::before`, halo radial) | `g5_` |
| g5 · redondeadas | 25 | Radios 22–46 px, sombra en dos capas (`0 2px 4px` + `0 22px 40px`), variantes neumórficas | `g5_` |
| g6 · avatares robot | 25 | Robots animados en CSS puro, **cada uno con personalidad**: Bit entusiasta, Byte tímido, Volt gruñón, Nova soñadora, Momo dormilón, Glitch impredecible, Atlas firme, Tank protector, Kappa misterioso… | `g6_` |
| g7 · pantallas de app | 20 | **Pantallas completas** con marco de teléfono (320 px, radio 38, barra de estado, cabecera, contenido y barra inferior) | `g7_` |

### Por qué el cristal es cristal de verdad

La primera tentación es `background: rgba(255,255,255,.08)`, que es solo transparencia: se ve el
fondo pero no se difumina. Aquí cada pieza lleva como mínimo `backdrop-filter: blur(14px)
saturate(160%)`, una segunda capa interna con otro desenfoque para el degradado especular, un
`box-shadow: inset 0 1px 0 rgba(255,255,255,.5)` que dibuja el filo del vidrio, un `::before`
con el reflejo diagonal y un halo radial difuminado detrás para que el desenfoque tenga algo que
difuminar. Las miniaturas de la app ponen un fondo degradado detrás precisamente por eso.

### Los robots: caras hechas con CSS, no círculos con iniciales

Cada robot se dibuja con formas CSS (visor, dos ojos, boca, antena, cuerpo, accesorios) y su
personalidad sale de tres palancas: **cejas** (inclinación), **boca** (curva) y **accesorio**
(casco, auriculares, gafas, antena doble). Cada uno tiene su animación con nombre propio —
`mvbit`, `mvshy`, `mvtilt`, `mvscan`, `mvdrip`, `mvtalk`, `mvspin`, `mvtap`… — así que dos
robots nunca se mueven igual. Se escalan de 40 px a 200 px sin romperse porque todo va en
`em`/porcentajes, no en píxeles fijos.

Como las miniaturas usan `javaScriptEnabled = false`, **todo se mueve con CSS puro**: sin JS no
habría animación.

### Pantallas de app: categoría propia

Se añadió `LibraryCategory.APP_SCREENS` («Pantallas de App»), la primera categoría nueva desde
el inicio. Eso obligó a actualizar cuatro puntos exhaustivos del código:

- `LibraryCategory` (enum) y su `toLayoutBlockType()`
- `layoutElementIcon()` y `layoutElementAccent()` en `VisualLayoutCanvas.kt`
- el `when (type)` de render del mismo archivo

Sin esos cuatro cambios el typecheck falla, porque Kotlin exige cubrir todas las ramas.

Las 20 pantallas son: feed social, perfil, panel de control, chats, ajustes, bienvenida, detalle
de producto, búsqueda, cartera, reproductor, calendario, carrito, notificaciones, mapa,
actividad con anillos, lector de artículo, vídeo vertical, tablero de tareas, hábitos y muro de
suscripción. Se pueden usar tal cual (sustituyendo textos) o como referencia de composición.
`targetPlatform = APK` en las 20.

### Verificación

| Comprobación | Resultado |
|---|---|
| Total del catálogo | **695** (600 + 95) |
| Categorías clásicas | 50 cada una, intactas |
| Pantallas de App | 20 |
| Ids duplicados | Ninguno |
| Piezas sin `variantTag` | 0 |
| Variantes distintas | 234 |
| Pares (HTML, CSS) repetidos entre las nuevas | 0 |
| Tokens sin sustituir / piezas vacías | 0 / 0 |
| HTML desbalanceado (95) | 0 |
| CSS con llaves descuadradas (95) | 0 |
| Typecheck del proyecto con Compose (44 archivos) | **0 errores** |

### Un bug real que salió al compilar

`GlassAndRoundCatalog` definía `glassDesigns`/`roundedDesigns` **antes** de `all`, que es lo que
filtran: `variable 'all' must be initialized`. Se corrigió el generador y se regeneró. Es
exactamente el motivo por el que los catálogos se compilan con `kotlinc` antes de darlos por
buenos: escribir 95 piezas a mano y mirarlas no detecta esto.

### Vista previa

`prototipo/fase9-nuevos.html` — las 95 piezas nuevas renderizadas, agrupadas por tipo, con el
fondo degradado que necesita el cristal. 214 KB, autocontenida.

### Versión

`versionCode 4` · `versionName 1.3`. Al publicar, `update.json` se genera solo en el workflow y
la app lo detecta y se actualiza desde dentro, sin desinstalar (la firma no cambia).

---

## Fase 10 — El nombre: TallerUI (v1.4)

Confirmado el nombre y aplicado **completo**, no solo en lo visible.

### Qué se renombró

| Antes | Ahora |
|---|---|
| `ForgeStudio` (launcher, ajustes, README, `metadata.json`, `rootProject.name`) | `TallerUI` |
| `ForgeStudioTheme` | `TallerUITheme` |
| `ForgeBot` · `ForgeBotAvatar` · `ForgeBotMood` · `ForgeBotHeroStage` · `ForgeBotSpeechBubble` | `TallerBot` · `TallerBotAvatar` · `TallerBotMood` · `TallerBotHeroStage` · `TallerBotSpeechBubble` |
| `ForgeDatabase.kt` (`forgestudio_db`) | `TallerDatabase.kt` (`tallerui_db`) |
| `ForgeBotAvatar.kt` | `TallerBotAvatar.kt` |
| `forge_updates` (prefs) | `tallerui_updates` |
| `https://forgestudio.local/` (URL base del WebView) | `https://tallerui.local/` |
| `forgestudio_web.html`, `forgestudio_layout.html` | `tallerui_web.html`, `tallerui_layout.html` |
| «Forge», «ForgeCloud», «Forge FM», `npm i forge-ui`, `forge build`, `npx forgestudio init`, `~/forgestudio`, `acme.forgestudio.app`, «espacio Forge», «Proyecto Web Forge» | «Taller», «TallerCloud», «Taller FM», `npm i tallerui-ui`, `tallerui build`, `npx tallerui init`, `~/tallerui`, `acme.tallerui.app`, «espacio Taller», «Proyecto Web Taller» |

Los generadores (`gen/gen_g4.py`, `gen/p*.py`, `gen/build_kotlin.py`) se actualizaron también:
regenerar el catálogo ya no reintroduce el nombre viejo.

### Qué NO se tocó, y por qué

- **`applicationId` = `com.aistudio.forgestudio.krmqvx`.** Es la identidad de la app instalada.
  Cambiarlo haría que Android la tratara como una app distinta: no se actualizaría encima,
  habría que desinstalar, y se perderían proyectos y biblioteca. Además `google-services.json`
  (Firebase) está atado a ese id. Va documentado como deuda consciente.
- **La firma** (`forgestudio.keystore`, alias y pass `forgestudio`). Si cambia el keystore hay
  que desinstalar para poder actualizar. El archivo conserva su nombre.
- **La paleta** `ForgeOrange`, `ForgeAmber`, `ForgeTypography`, `ForgeShapes`. Es el color de
  marca y jamás se ve el símbolo `Forge*` en pantalla.

### Migración: que actualizar no cueste los datos

Renombrar la base de datos y las preferencias **habría borrado todo** en la práctica: Android
crea archivos nuevos y vacíos con el nombre nuevo. Dos arreglos:

1. `TallerDatabase.adoptarBaseAnterior(context)` copia `forgestudio_db` → `tallerui_db` antes de
   abrir Room, incluidos `-wal` y `-shm` (sin ellos se perderían las últimas escrituras). El
   esquema no cambia, así que copiar el archivo basta: no hace falta una migración de Room ni
   subir la versión de la base.
2. `UpdateChecker.prefs(context)` hereda `forge_updates` → `tallerui_updates` la primera vez, para
   no repetir la comprobación ya hecha ni volver a ofrecer una versión que decidiste saltarte.

### Un error que salió al compilar

`actuales.edit().putAll(antiguas.all)` no compila sobre `SharedPreferences.Editor` (se confunde
con `MutableMap.putAll`). Se sustituyó por un bucle `when (valor)` que escribe cada tipo con su
método (`putLong`/`putInt`/`putBoolean`/`putString`). Detectado por el typecheck, no por lectura.

### Verificación

| Comprobación | Resultado |
|---|---|
| Restos de `ForgeStudio` / `forgestudio` en código | Solo `applicationId`, keystore y `google-services.json` (a propósito) |
| Restos de `ForgeBot` / `ForgeDatabase` | 0 |
| URL base del WebView coherente (carga y validación) | `tallerui.local` en los 4 sitios |
| Typecheck del proyecto con Compose (44 archivos) | **0 errores** |
| Test de nombre (`ExampleRobolectricTest`) | Espera `"TallerUI"`, coincide con `strings.xml` |

### Versión

`versionCode 5` · `versionName 1.4`.

---

## Fase 11 — Logo nuevo: «La pieza encendida» (v1.5)

El icono anterior (hexágono naranja con una estrella de cuatro puntas de **lados rectos**)
fallaba en lo único que se le pide a un icono: que se lea cuando es pequeño. Se rehízo el glifo.

### Qué cambió

| Antes | Ahora |
|---|---|
| Chispa de lados **rectos** entre puntas | Chispa de lados **cóncavos** (curvas cuadráticas `Q`, waist 21,5 %): la silueta de destello real |
| Fondo **obsidiana** plano | Fondo **naranja de marca** con degradado diagonal `#FF9A52 → #FF6B1A → #E6500A` |
| Glifo a 66 dp | Glifo a **68 dp** centrados, el máximo de la zona segura |
| Chispa dibujada **encima** del hexágono | Chispa **calada dentro** (`fill-rule: evenOdd`): el naranja del fondo se ve a través del hueco |
| `brand_logo.xml` igual que el icono | Versión propia para el menú: hexágono marfil + chispa naranja, sin cuadro, para fondo oscuro |

### Por qué la chispa de líneas rectas estaba mal

Una estrella de cuatro puntas con lados rectos es una **brújula**: los trazos se cruzan en el
centro y a 48 px se engordan hasta tapar el hueco; a 24 px es una mancha. El destello que
reconoce todo el mundo tiene **lados cóncavos**, porque es así como se dibuja un brillo. Es un
cambio de una fórmula matemática (el punto de control pasa del centro hacia fuera) y el icono
pasa de regular a bueno.

### Cómo se comprobó

No a ojo: rasterizado con `cairosvg` a 512, 96, 48 y 24 px, y superpuesto a las máscaras reales
del launcher (círculo y squircle). El resultado está en
`prototipo/identidad-tallerui.html`, autocontenido con todo incrustado en base64. A 24 px se
siguen distinguiendo el hexágono y el hueco de la chispa.

### Archivos

- `res/drawable/ic_launcher_foreground.xml` — glifo marfil, `evenOdd`, zona segura
- `res/drawable/ic_launcher_background.xml` — naranja de marca (lo que se ve por el hueco)
- `res/drawable/ic_launcher_monochrome.xml` — themed icon, mismo glifo en una tinta
- `res/drawable/brand_logo.xml` — logo del menú lateral (40 dp)
- `res/mipmap-{m,h,xh,xxh,xxxh}dpi/ic_launcher{,_round}.png` — 10 PNG regenerados
- `brand/tallerui-icon.svg`, `-glyph.svg`, `-glyph-flat.svg`, `-lockup-dark.svg`, `-lockup-light.svg`
- Se borraron los maestros viejos `brand/forge-logo-app-icon.svg`, `forge-logo-glyph*.svg`,
  `forge-lockup-*.svg` para que no se mezclen dos identidades en el repo.

Los `VectorDrawable` llevan color plano a propósito: Android no pinta degradados en vector. El
degradado está en el SVG maestro y en los PNG del mipmap, que es lo que se ve en el launcher.

### Versión

`versionCode 6` · `versionName 1.5`. Typecheck: 0 errores.

---

## Fase 12 — El paquete deja de llamarse «forgestudio-v1.1» (v1.5)

Tenías razón: se cambió el nombre de la app y el ZIP seguía llamándose
`forgestudio-v1.1-github.zip` con la carpeta raíz `forge-studio-1.1/`. Un paquete de TallerUI
v1.5 con nombre de ForgeStudio v1.1 es una trampa para quien lo descargue.

### El arreglo no es renombrar el archivo, es dejar de escribirlo a mano

`actualizar-zip.sh` ahora **lee la identidad del propio proyecto** y construye el nombre:

| Dato | Se lee de | Valor actual |
|---|---|---|
| Nombre de la app | `res/values/strings.xml` → `app_name` | `TallerUI` |
| Versión | `app/build.gradle.kts` → `versionName` | `1.5` |
| `versionCode` | `app/build.gradle.kts` → `versionCode` | `6` |

Y de ahí salen todos los nombres:

```
tallerui-v1.5-github.zip        el paquete
tallerui-1.5/                   la carpeta raíz dentro del ZIP
tallerui-arreglos.patch         el diff
tallerui-github.zip             alias estable (siempre apunta al último)
```

Sube `versionName` a 1.6 y la próxima vez el paquete se llama `tallerui-v1.6-github.zip` solo,
sin tocar el script. Eso es lo que evita que vuelva a pasar.

### Tres fallos encontrados mientras se arreglaba (y cómo los cazó el propio script)

1. Se leía `versionName` donde debía leerse `app_name` → el ZIP salió como `1.5-v6-github.zip`.
   Ahora se comprueban las dos cosas por separado.
2. Sobre una variable ya renombrada quedó un `$APP` suelto → `unbound variable` con `set -u`.
   Corregido antes de generar nada.
3. **Los maestros viejos de marca se colaban en el paquete**: `docs/marca/forge-logo-*.svg` y
   `forge-lockup-*.svg` seguían en el repo y viajaban en cada ZIP, mezclando dos identidades.

El punto 3 lo detectó una comprobación nueva que **falla el build del ZIP** si sobrevive algún
archivo con el nombre viejo. No se quedó en «lo he borrado»: si vuelve a aparecer, el script
revienta y avisa.

### Verificación del paquete

| Comprobación | Resultado |
|---|---|
| Raíz del ZIP | `tallerui-1.5/` (antes `forge-studio-1.1/`) |
| Archivos con nombre `forge-*` dentro | **Ninguno** (el script aborta si los hay) |
| `app_name` dentro del ZIP | `TallerUI` |
| `versionName` / `versionCode` | `1.5` / `6`, coherentes con el nombre del archivo |
| Primera línea del README empaquetado | `<!-- Generado por actualizar-zip.sh: TallerUI v1.5 (versionCode 6) -->` |
| `.git` / `.env` / `build/` | Ninguno |
| Keystore de firma | Presente |
| `testzip` | Sin errores |

También se limpiaron los ZIP huérfanos de las corridas intermedias (`1.5-github.zip`,
`1.5-v6-github.zip`, `forgestudio-v1.1-github.zip`) y los documentos que citaban el nombre
antiguo (`SUBIR-A-GITHUB.md` reescrito; `CAMBIOS-APLICADOS.md` y `PROPUESTA-MEJORAS.md`
actualizados). `SUBIR-A-GITHUB.md` incluye ahora el aviso de que, al reemplazar sobre el repo
antiguo, `git add -A` borra los `forge-*` sobrantes — que es lo deseado.
