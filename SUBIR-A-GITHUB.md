# Subir TallerUI v1.8 a `main` (2 minutos)

El paquete es **`tallerui-v1.8-github.zip`** (raíz `tallerui-1.8/`, 170 archivos).

> **Cambio importante desde v1.7:** el paquete ya **no** incluye `forgestudio.keystore`
> ni `google-services.json`, y tampoco parches. La keystore vive aparte, en la carpeta
> privada de la entrega. Si alguna vez compilas un APK, cópiala de ahí al repo local.

---

## Opción A — Desde tu clon (lo más rápido, 3 comandos)

```bash
cd disean-
unzip -o ~/Descargas/tallerui-v1.8-github.zip -d /tmp/taller
cp -R /tmp/taller/tallerui-1.8/. .
git add -A
git commit -m "TallerUI v1.8: Investigador web, 15 skills, papelera, export ZIP y estilo de proyecto"
git push origin main
```

`git add -A` borra del repo lo que ya no debe estar (`app/google-services.json`,
`forgestudio.keystore`) y añade lo nuevo. Es justo lo que quieres.

> El commit ya está hecho y verificado en el repo del workspace: **`8f7c2bd`**, 75 archivos,
> 55 archivos Kotlin, typecheck con Compose en **0 errores**.

## Opción B — Con GitHub Desktop

1. Descomprime `tallerui-v1.8-github.zip`.
2. GitHub Desktop → tu repo `disean-` → **Repository ▸ Show in Finder/Explorer**.
3. Copia dentro **el contenido** de `tallerui-1.8/` (no la carpeta), sobrescribiendo.
   Conserva tu carpeta `.git`.
4. **Commit to main** → **Push origin**.

---

## Qué va a cambiar en GitHub

| Archivo | Acción |
|---|---|
| `app/src/main/java/com/example/ai/ResearchAgent.kt` | nuevo — agente Investigador |
| `app/src/main/java/com/example/ai/DesignSkillsCatalog.kt` | nuevo — 15 skills |
| `app/src/main/java/com/example/ai/LibraryContextBuilder.kt` | nuevo — índice de biblioteca |
| `app/src/main/java/com/example/ui/screens/TrashScreen.kt` | nuevo — papelera |
| `app/src/main/java/com/example/ai/AgentRunRecorder.kt`, `model/AgentRunModels.kt`, `ui/screens/RunsScreen.kt` | nuevos — log de ejecuciones (fase 14) |
| `app/google-services.json` | **se borra** (contenía la API key) |
| `forgestudio.keystore` | **se borra** (permite firmar APKs que Android acepte como actualización) |
| `app/build.gradle.kts` | `firebase-ai:18.2.0` explícito, `versionCode 9` / `1.8` |
| `app/src/main/java/com/example/data/TallerDatabase.kt` | Room v5 + `MIGRATION_4_5` |

## Antes de compilar en otro sitio

Hacen falta dos archivos que **a propósito** no están en el repo:

1. **`app/google-services.json`** — de la consola de Firebase. Sin él la app abre, la
   biblioteca y el editor funcionan, pero los agentes avisan de que falta configuración
   (mensaje claro, no un crash).
2. **`forgestudio.keystore`** — de la carpeta privada de la entrega. Sin ella cada build
   firmaría distinto y Android pediría desinstalar para actualizar.

## Publicar la actualización para la app

El workflow de GitHub Actions lee `versionCode`/`versionName` de `build.gradle.kts` y
genera `update.json` solo. Al hacer push de este commit, la app en los móviles debería
ofrecer la v1.8 en el siguiente arranque.
