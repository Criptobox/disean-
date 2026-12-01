# Cómo subir esto a GitHub (2 minutos)

El paquete actual es **`tallerui-v1.5-github.zip`** (raíz `tallerui-1.5/`).
Ese nombre no está escrito a mano en ningún sitio: sale de `app_name` + `versionName`
del proyecto, así que siempre coincide con lo que hay dentro.

## Opción A — Reemplazar el repo existente (lo más simple)

1. Descarga `tallerui-v1.5-github.zip` y descomprímelo.
2. Abre GitHub Desktop → tu repo `disean-` → **Repository ▸ Show in Finder/Explorer**.
3. Copia dentro **todo el contenido** de `tallerui-1.5/` (no la carpeta, su contenido),
   sobrescribiendo lo que haya. Conserva la carpeta `.git` que ya tenías — el ZIP no la incluye
   a propósito para no pisar tu historial.
4. En GitHub Desktop escribe el commit y pulsa **Commit to main** → **Push origin**.

```bash
# o por terminal, desde tu clon
cd disean-
unzip -o ~/Descargas/tallerui-v1.5-github.zip -d /tmp/taller
cp -R /tmp/taller/tallerui-1.5/. .
git add -A && git commit -m "TallerUI v1.5: nombre, logo nuevo y 695 diseños"
git push
```

> Al reemplazar, ojo con los archivos que **desaparecen** respecto a tu copia anterior:
> `brand/forge-logo-*.svg`, `brand/forge-lockup-*.svg`, `docs/marca/forge-*` y
> `docs/parche-arreglos.patch` ya no existen (los sustituyen `tallerui-*`).
> `git add -A` los borra del repo, que es justo lo que quieres.

## Opción B — Empezar un repo limpio

```bash
cd tallerui-1.5
git init
git add -A
git commit -m "TallerUI v1.5"
git branch -M main
git remote add origin https://github.com/<tu-usuario>/<repo>.git
git push -u origin main --force   # --force solo si el repo remoto está vacío o lo reemplazas
```

## Opción C — Solo el diff, sobre tu clon actual

```bash
cd disean-
git apply docs/tallerui-arreglos.patch
git add -A && git commit -m "TallerUI v1.5"
git push
```
> Comprobado con `git apply --check`: aplica limpio.

---

## Lo que **no** incluye el ZIP (a propósito)

- `.git/` → para no sobrescribir tu historial.
- `.env` → tus claves nunca salen del repo original. Sí va `.env.example`.
- `build/`, `.gradle/`, `.idea/`, `.kotlin/`, `local.properties`, `*.iml` → artefactos de build.

## Antes de subir: 3 cosas que deberías revisar

1. **API key**: revisa que el workflow inyecte `GEMINI_API_KEY` desde *Settings ▸ Secrets*.
2. **Firma**: `app/build.gradle.kts` usa el keystore del repo (`forgestudio.keystore`, alias
   `forgestudio`). **No lo cambies al subir**: si cambia la firma, Android obliga a desinstalar
   para poder actualizar y se pierden proyectos y biblioteca. Para Play Store sí necesitarás un
   keystore de release propio, y eso es una migración aparte.
3. **Versión**: ahora es `versionCode 6` / `versionName "1.5"`. Cada vez que subas algo, súbelos:
   es lo que hace que la app detecte la actualización desde dentro.

## Después de subir

- Abre el proyecto en Android Studio y **compila**. Aquí no se puede (AGP 9.1 + Kotlin 2.4 no
  compila en este sandbox), pero el typecheck con Compose está en **0 errores** sobre los 44
  archivos Kotlin, así que un fallo de sintaxis no es lo que te vas a encontrar.
- Si el build se queja de `Icons.Filled.FavoriteBorder`, es de `material-icons-core`, que ya está
  en las dependencias.
