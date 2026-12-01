<div align="center">
<img width="1200" height="475" alt="GHBanner" src="https://ai.google.dev/static/site-assets/images/share-ais-513315318.png" />
</div>

# ForgeStudio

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

- **240 diseños** (120 originales + 120 nuevos, 10 por categoría) en `model/catalog/PremiumDesignCatalog.kt`.
- **Miniaturas vivas** en la biblioteca: cada tarjeta renderiza el HTML/CSS real del componente (`ui/components/LibraryThumbnail.kt`).
- **Detalle** con código por pestañas, paleta extraída del CSS, nº de líneas y copiado de HTML+CSS+JS.
- **Borrado seguro**: confirmación + soft delete + *Deshacer* en el snackbar + purga a 30 días.
- **Agente Bibliotecario** (`ai/LibraryLibrarian.kt`): busca entre los 240 diseños con BM25 local (0 tokens) y los auto-adjunta al pipeline si no adjuntaste nada. Nueva pestaña **Agente IA** en la Biblioteca.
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
