# Changelog

Las notas de cada release salen de aquí: el workflow toma la primera sección `##` como cuerpo de
la release, y su primera viñeta `-` alimenta el changelog del `update.json` que lee la app. Al
publicar una versión nueva, añade la sección al principio.

## 1.9.3 (versionCode 14) — 2026-12-10

- El CI compila y publica `assembleRelease` con R8/minify firmado con el mismo keystore estable: el APK deja de ser debuggable y se instala encima del anterior sin desinstalar.
- Tests unitarios en CI antes de compilar: migraciones de Room 1→5, parseo JSON de los agentes, router multi-proveedor y parseo de `update.json`.
- Backup arreglado: las preferencias dejan de copiarse en backups y restauraciones (la clave del Keystore no viaja y las claves cifradas se perderían); la base de datos de proyectos sí viaja.
- RouterKeyStore ya no cae en silencio a texto plano cuando el Keystore falla: claves cifradas o solo en memoria, y el archivo antiguo sin cifrar se limpia al arrancar migrando sus claves si es posible.
- Parser JSON de los agentes tolerante a vallas de markdown (```json) y prosa alrededor del JSON, con tests.
- El changelog de la release sale de este archivo en vez de estar clavado en el workflow; `update.json` muerto del repo (versionCode 3) eliminado.
- Workflow: sin fuga de longitud/hash del secreto, variables entrecomilladas y PRs de forks compilan con keystore efímero en lugar de fallar siempre.
- README reescrito con el estado real del proyecto y `SUBIR-A-GITHUB.md` deduplicado (queda en `docs/`).

## 1.9.2 (versionCode 13)

- Estado previo a esta limpieza: catálogos de 695 diseños, Investigador con Google Search en servidor, log de ejecuciones persistente, skills de diseño activables.

## 1.9 (versionCode 12)

- Router multi-proveedor con fallback (Gemini, Groq, Cerebras, Mistral, GLM, NVIDIA NIM, Kimi) y claves cifradas en el teléfono.

## 1.8 (versionCode 9)

- TallerUI renombrado desde ForgeStudio con migración automática de datos; biblioteca de 695 diseños con miniaturas vivas y agente Bibliotecario (BM25 local).
