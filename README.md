<!-- Generado por actualizar-zip.sh: TallerUI v1.8 (versionCode 9) -->
<div align="center">
<img width="1200" height="475" alt="GHBanner" src="https://ai.google.dev/static/site-assets/images/share-ais-513315318.png" />
</div>

# TallerUI

> **TallerUI** es un estudio móvil multi-agente: describes lo que quieres, seis agentes lo
> diseñan y lo construyen, y todo sale de una biblioteca de **695 diseños** propios que también
> puedes explorar a mano. Antes se llamaba ForgeStudio.

## Novedades v1.7 — el equipo investiga y sabe más oficio

El equipo ya no trabaja solo con lo que el modelo recuerda: **sale a mirar**.

- **Investigador** (rol nuevo, primero de la cadena). Antes de planificar, busca en la web
  cómo es ese producto **hoy**: secciones que espera el usuario, elementos de confianza,
  referencias reales. Su informe entra en el prompt del Arquitecto, del Diseñador y del
  Crítico. Funciona con Google Search **del lado del servidor**: la app sigue sin guardar
  ninguna clave nueva, y si la búsqueda falla o tarda, el proyecto sale igual.
- **15 skills de diseño** (`DesignSkillsCatalog`) que se activan solas según la categoría y
  el nivel de detalle: jerarquía tipográfica, contraste AA, móvil primero, estados
  completos, ritmo de espaciado, microinteracciones, copy real, presupuesto de rendimiento…
  Al proyecto se le pasan **entre 3 y 6**, no las 15: con pocas y concretas el modelo las
  cumple; con todas, las ignora. El Crítico las recibe como lista de verificación y penaliza
  las que se quedaron en el papel. Se ven en **Equipo de Agentes**, con su interruptor.
- **La biblioteca se usa de verdad**: el Arquitecto recibe un **índice** del catálogo
  (id, nombre, categoría, etiquetas) en lugar del código de 5 piezas, elige de 3 a 6 ids y el
  Desarrollador recibe **el código solo de esas**. Más opciones visibles y menos tokens.
- **El Investigador tiene su propio personaje**: retícula en el visor, lupa en el pecho, azul
  frío y su tarjeta de radar en el escenario del taller.

Detalle técnico en `docs/CAMBIOS-APLICADOS.md` (Fase 15).

## Novedades v1.6 — log de ejecuciones (reproducir sin gastar tokens)

Cada vez que el equipo de agentes trabaja, queda grabado **paso a paso** en una pantalla nueva,
**Ejecuciones** (menú lateral):

- El **prompt exacto** que recibió cada agente y su **respuesta cruda**, antes de validar el JSON.
- Los **fallos de esquema** con el texto completo que devolvió el modelo: ya no hace falta
  relanzar una generación para saber qué pasó.
- **Duración por agente**, estado global, y los diseños que eligió el Bibliotecario.
- Botón para **copiar la traza entera** como texto plano (para pegar en un issue o comparar).
- Se guarda en el dispositivo, se puede borrar, y se poda sola a los 30 días.

La idea viene del log append-only de DeepSeek Harness, pero implementada en Kotlin y sin
infraestructura: nada de servidores ni claves nuevas. Detalle en `docs/CAMBIOS-APLICADOS.md`
(Fase 14).

## Credenciales (leer antes de compilar)

Este repo **no versiona `app/google-services.json`**: contiene la API key de Firebase y el
repositorio es público. Para que los agentes funcionen necesitas tu propia copia:

1. Firebase Console ▸ Configuración del proyecto ▸ tus apps ▸ descarga `google-services.json`.
2. Colócalo en `app/google-services.json` (git ya lo ignora).
3. Compila. Si el archivo falta, la app **compila igual** y solo los agentes avisan de que
   Firebase no está configurado; biblioteca, editor y exportación funcionan sin él.

En GitHub Actions, define el secreto `GOOGLE_SERVICES_JSON` con el contenido del archivo y
`RECAPTCHA_SITE_KEY` con la site key de App Check: el workflow los inyecta al compilar.

> **Nota de seguridad:** la API key de Firebase de este proyecto estuvo versionada en commits
> anteriores. Aunque se ha eliminado del árbol, **sigue en el historial de git**: hay que
> rotarla en Google Cloud Console (APIs y servicios ▸ Credenciales) y restringir la nueva a
> las apps Android del proyecto. Un `git filter-repo` limpia el historial, pero la rotación
> es lo que de verdad cierra el agujero.

## Novedades v1.4 — el nombre

- **La app se llama TallerUI.** Launcher, ajustes, textos, tema, base de datos, preferencias y
  URL base del WebView llevan el nombre nuevo; el `applicationId` no cambia, así que se
  **actualiza encima** sin desinstalar y sin perder proyectos.
- **Migración automática de datos**: `forgestudio_db` → `tallerui_db` (y `forge_updates` →
  `tallerui_updates`) al abrir la primera vez. Nada que hacer a mano.
- **95 piezas nuevas en la biblioteca** (total **695**): 25 de cristal real, 25 de esquinas muy
  redondeadas, 25 avatares robot animados con personalidad y 20 pantallas completas de app móvil
  en la nueva categoría «Pantallas de App».
- Los nombres de la paleta (`ForgeOrange`…) y la firma del APK se quedan como están: son
  internos y cambiarlos solo añadiría riesgo.

## Novedades v1.2 — actualizaciones dentro de la app

- **Aviso de nueva versión al arrancar**: la app lee `update.json`, compara `versionCode` y muestra
  un diálogo con las novedades.
- **Descarga e instalación sin salir de la app** (`UpdateChecker` + `DownloadManager` + FileProvider),
  con barra de progreso, reintento y permiso de "instalar apps desconocidas" gestionado.
- **Pantalla Ajustes** con "Buscar actualizaciones" manual y la versión instalada.
- El workflow publica el APK en una **release de GitHub** en cada push a `main`, que es lo que
  consume `update.json`.

### Cómo funciona el ciclo de actualización

1. Cambias `versionCode`/`versionName` en `app/build.gradle.kts` y subes a `main`.
2. El workflow compila y publica la release `vX.Y` con el APK dentro.
3. Editas `update.json` con el nuevo `versionCode` y, si quieres, el changelog.
4. Las apps instaladas lo detectan al abrir (o al pulsar en Ajustes) y ofrecen descargar.

> El APK está firmado con el `debug.keystore`, así que Android solo lo actualiza si la versión
> instalada se firmó con esa misma clave. Para publicar en Play Store hay que usar un keystore
> de release y subir el AAB por la consola.

## Novedades v1.1 — Biblioteca con miniaturas + agente Bibliotecario

- **695 diseños** en 12 categorías clásicas (50 cada una) más «Pantallas de App» (20), distribuidos en
  `PremiumDesignCatalog` (120), `DesignStyleCatalog` (60), `ExpandedDesignCatalog` (300),
  `GlassAndRoundCatalog` (50: cristal real y esquinas muy redondeadas), `MascotAvatarsCatalog`
  (25 avatares robot animados con personalidad) y `AppScreensCatalog` (20 pantallas completas de app móvil).
- **Miniaturas vivas** en la biblioteca: cada tarjeta renderiza el HTML/CSS real del componente (`ui/components/LibraryThumbnail.kt`).
- **Detalle** con código por pestañas, paleta extraída del CSS, nº de líneas y copiado de HTML+CSS+JS.
- **Borrado seguro**: confirmación + soft delete + *Deshacer* en el snackbar + purga a 30 días.
- **Agente Bibliotecario** (`ai/LibraryLibrarian.kt`): busca entre los 695 diseños con BM25 local (0 tokens) y los auto-adjunta al pipeline si no adjuntaste nada. Nueva pestaña **Agente IA** en la Biblioteca.
- **Migración Room 2 → 3** que arregla la pérdida de `targetPlatform` / `variantTag` al guardar.
- **Pestaña "Agente IA"** en la biblioteca + detalle con paleta, tokens y copiado de código.
- **Borrado de proyectos con confirmación** (antes era irreversible al primer toque).

Documentación de esta versión: [`docs/CAMBIOS-APLICADOS.md`](docs/CAMBIOS-APLICADOS.md) ·
[`docs/PROPUESTA-MEJORAS.md`](docs/PROPUESTA-MEJORAS.md) ·
prototipo navegable en [`docs/prototipo/biblioteca-miniaturas.html`](docs/prototipo/biblioteca-miniaturas.html).

## Run and deploy your AI Studio app

This contains everything you need to run your app locally.

View your app in AI Studio: https://ai.studio/apps/d446990d-fb33-4c7f-8690-623939900643

## Run Locally

**Prerequisites:**  [Android Studio](https://developer.android.com/studio)


1. Open Android Studio
2. Select **Open** and choose the directory containing this project
3. Allow Android Studio to fix any incompatibilities as it imports the project.
4. Create a file named `.env` in the project directory and set `GEMINI_API_KEY` in that file to your Gemini API key (see `.env.example` for an example)
5. Remove this line from the app's `build.gradle.kts` file: `signingConfig = signingConfigs.getByName("debugConfig")`
6. Run the app on an emulator or physical device
7. If you have already published your app in AI Studio, please [request upload key reset](https://support.google.com/googleplay/android-developer/answer/9842756#zippy=%2Crequest-an-upload-key-reset) in Google Play Console.
