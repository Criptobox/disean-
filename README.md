# TallerUI

**TallerUI** es un estudio móvil multi-agente: describes lo que quieres, seis agentes
(Investigador, Arquitecto, Diseñador, Desarrollador, Revisor QA y Crítico) lo diseñan y lo
construyen, y todo sale de una biblioteca de **695 diseños** propios que también puedes explorar
a mano. Antes se llamaba ForgeStudio.

- Versión actual: **1.9.3** (versionCode 14) — los cambios de cada versión viven en
  [CHANGELOG.md](CHANGELOG.md), que es también de donde salen las notas de la release y el
  `update.json` que lee la app.
- El CI ejecuta los tests unitarios, compila el APK release con R8 y lo publica en cada push a
  `main` firmado con la misma clave estable de siempre.

## Compilar

Requisitos: [Android Studio](https://developer.android.com/studio) con JDK 21 (el CI usa
Temurin 21 y Gradle 9.3.1).

```bash
./gradlew :app:testDebugUnitTest  # tests unitarios
./gradlew :app:assembleDebug      # APK de desarrollo
./gradlew :app:assembleRelease    # APK release con R8 (lo que publica el CI)
```

La firma es **una sola clave estable** para debug y release (`forgestudio.keystore`, y si no
existe, `debug.keystore`): cada APK se instala encima del anterior sin desinstalar y sin perder
proyectos. No publiques con otro keystore a menos que asumas romper la actualización in-place.
Si existe el keystore de subida de AI Studio (`my-upload-key.jks` con `STORE_PASSWORD` y
`KEY_PASSWORD` en el entorno), el tipo release usa ese en su lugar.

## Credenciales (leer antes de compilar)

Este repo **no versiona `app/google-services.json`**: contiene la API key de Firebase y el
repositorio es público.

1. Firebase Console ▸ Configuración del proyecto ▸ tus apps ▸ descarga `google-services.json`.
2. Colócalo en `app/google-services.json` (git ya lo ignora). La app compila igual sin él; solo
   los agentes avisan de que Firebase no está configurado. Biblioteca, editor y exportación
   funcionan sin Firebase.
3. En GitHub Actions define los secretos:
   - `GOOGLE_SERVICES_JSON_BASE64`: el archivo en base64.
   - `DEBUG_KEYSTORE_BASE64`: el keystore estable en base64 (el que firma las versiones
     instaladas).

### API keys de Firebase en Android

Una API key de Firebase dentro de una app Android **no es un secreto clásico**: viaja en el APK
y no se puede esconder. La protección real son otras dos cosas:

- **Restricciones de la clave** en Google Cloud Console (APIs y servicios ▸ Credenciales):
  limitarla a las APIs del proyecto (Firebase AI Logic / Generative Language) y a las apps
  Android por huella SHA-256 del keystore de firma.
- **App Check** con reCAPTCHA Enterprise, con el enforcement activado solo cuando ya verifiques
  que los agentes funcionan con él puesto.

> Nota histórica: la API key estuvo versionada en commits anteriores y sigue en el historial de
> git. Rotarla en Google Cloud Console es recomendable, pero la mitigación efectiva es la
> restricción + App Check de arriba, no la rotación por sí sola.

### Checklist de App Check (se hace en la consola, no en el código)

El código ya tiene las dos ramas listas: builds `debug` usan `DebugAppCheckProviderFactory` (el
token llega por adb como extra del Intent de arranque) y builds `release` usan
`RecaptchaAppCheckProviderFactory` con `recaptcha_site_key`, que se inyecta al compilar con
`RECAPTCHA_SITE_KEY` (variable de entorno o `-PRECAPTCHA_SITE_KEY=...`). El workflow aún no
define ese secreto: si lo añades a Actions, la release publicada lo lleva.

1. Mira en Firebase Console si App Check tiene **enforcement** activado.
2. Si no lo tiene, App Check no protege nada todavía: registra la app, añade la site key y
   activa el enforcement cuando verifiques que todo sigue funcionando.
3. Si lo tiene, un APK sin site key o con el provider de debug fallará: compila siempre con
   `RECAPTCHA_SITE_KEY` definido.

## Publicación y actualizaciones

1. Sube `versionCode`/`versionName` en `app/build.gradle.kts` y añade la sección nueva
   **al principio** de `CHANGELOG.md` (`## <versión> (versionCode <n>)`) con viñetas `- `.
2. Push a `main`: el workflow ejecuta los tests, compila `assembleRelease` con R8 y publica la
   release `vX.Y.Z` con el APK y un `update.json` generado desde `CHANGELOG.md`.
3. Las apps instaladas detectan la versión nueva al abrir y ofrecen descargarla e instalarla sin
   salir de la app. La firma no cambia: no hay que desinstalar nada.

## Tests

El CI ejecuta `:app:testDebugUnitTest` **antes** de compilar el APK y falla si algún test falla.
Cubierto hoy:

- **Migraciones de Room 1→5**: cada migración se ejecuta sobre el esquema anterior y se
  comprueban las columnas nuevas (`TallerDatabaseMigrationTest`).
- **Parseo de la respuesta de los agentes** (`AgentJsonParser`): JSON limpio, con vallas de
  markdown (` ```json `) y con prosa alrededor.
- **Parseo de `update.json`** (`UpdateChecker.parse`), con changelog como array y como string.
- **Router multi-proveedor**: nota de traspaso (`AiHandoff`), parseo de la cadena
  (`ChainEntry.parse`) y contrato de `RouterKeyStore`.

Con `exportSchema = true`, el build exporta el esquema de Room a `app/schemas/`: compromete el
JSON de cada versión nueva y los cambios de esquema se revisarán en el diff del PR. Pendiente:
un set fijo de prompts con comprobaciones automáticas (QA determinista: contraste WCAG, toques
de 44 px, overflow) para poder medir si un cambio de prompts mejora o empeora los resultados.

## Seguridad

- Las claves de API de proveedores (Groq, Cerebras, Mistral, GLM, NIM, Kimi) se guardan cifradas
  con Android Keystore (`RouterKeyStore`). Si el Keystore no está disponible, las claves solo
  viven en memoria durante la sesión: **nunca** se escriben en texto claro.
- Las preferencias **no viajan en backups** (`backup_rules.xml` / `data_extraction_rules.xml`):
  tras restaurar en otro móvil la clave maestra del Keystore no existe, así que guardarlas sería
  inútil (cifradas) o un agujero (en claro). La base de datos de proyectos sí viaja.
- El workflow no imprime longitud ni hash de ningún secreto, y los PRs de forks compilan con un
  keystore efímero en vez de fallar (nada de esos builds se publica).

## Hoja de ruta

- Medir tamaño del APK y arranque en frío con R8 activado, y verificar la release en un móvil
  real antes de confiar en ella.
- Mover los catálogos de diseños (695 piezas en Kotlin) a assets o seed de Room y eliminar el
  duplicado `api/v1/designs.json` (1,1 MB que la app no lee): dos copias de lo mismo derivan.
- Partir `StudioScreen` (3.392 líneas), `StudioViewModel` (1.176) y `MultiAgentOrchestrator`
  (1.091) en piezas menores.
- Historial de versiones dentro de la app (idea 2.1).
- Actualizar dependencias viejas (Compose BOM 2024.09, okhttp 4.10) en una pasada separada,
  validada por el CI.
