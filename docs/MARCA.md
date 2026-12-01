# TallerUI — Identidad y nombre

> **ForgeStudio → TallerUI.** El logo nuevo ya está aplicado en el repo
> (`res/drawable/ic_launcher_foreground.xml`, `brand_logo.xml`, PNG del launcher y `brand/`).
> El **nombre no se ha tocado todavía**: es una decisión tuya. Aquí está el análisis.

---

## 1. El logo nuevo: "Celda + Chispa"

| | |
|---|---|
| **Hexágono** | La celda de la biblioteca: cada diseño es una pieza que encaja. Hexágono = teselado, patrones que se repiten sin huecos. |
| **Chispa de 4 puntas** | El agente. Es lo que convierte un depósito de piezas en un estudio que construye. |
| **Naranja Forge** | Ya es el color de la app (`ForgeOrange`). El icono viejo era azul/morado y no coincidía con nada del producto. |
| **Obsidian #0C0D11** | Mismo fondo que la UI: no hay salto entre icono y app. |

**Por qué el anterior estaba mal**
1. Era un **JPG** (`forgestudio_icon_1796004100707.jpg`) usado como capa de un `layer-list`
   dentro de un adaptive icon: sin zona segura, el launcher recortaba el yunque.
2. Detalle de sobra: a 48 px el yunque se convertía en una mancha azul.
3. Paleta fuera de marca (azul/morado) frente al naranja del producto.

**Por qué este funciona**
- Se lee a **16 px** (probado, ver `launcher-sim.png`), que es el tamaño de una notificación.
- Vive en la **zona segura** del adaptive icon (64 dp de 108), así que sobrevive a la máscara
  circular, squircle, gota y a cualquier launcher.
- Vector puro: **1 KB por capa**, sin degradados (los `VectorDrawable` antiguos no los pintan).
- Incluye capa **monochrome** → se adapta al tema del sistema (Material You / Android 13+).

**Entregado**
```
app/src/main/res/drawable/ic_launcher_foreground.xml   glifo vectorial, zona segura
app/src/main/res/drawable/ic_launcher_monochrome.xml   themed icon (Material You)
app/src/main/res/drawable/ic_launcher_background.xml   Obsidian sólido
app/src/main/res/drawable/brand_logo.xml               logo para usar dentro de la app
app/src/main/res/mipmap-anydpi-v26/ic_launcher*.xml    adaptive (con <monochrome>)
app/src/main/res/mipmap-*/ic_launcher*.png             48 → 192 px, regenerados
app/src/main/java/.../ui/components/StudioNavigationDrawer.kt   logo en la cabecera del menú
brand/                                                  SVG maestros + lockups + feature graphic
```
Además: `brand/forge-lockup-horizontal.svg` (para README, web, GitHub),
`brand/forge-lockup-light.svg` (sobre fondo claro) y
`marca/out/play-feature-1024x500.png` (gráfico de cabecera de Play Store, 1024×500).

---

## 2. El nombre: 6 candidatos y un ganador

Criterios usados: se pronuncia igual en español y en inglés · no obliga a deletrear ·
corto para el icono del launcher · con dominio/GitHub libre · **que no envejezca**
(evitar "AI", "GPT", "Neural", "Forge" a secas) · que aguante crecer más allá del código.

| # | Nombre | Idea | Pros | Contras |
|---|---|---|---|---|
| **1** | **TallerUI** ⭐ | El taller donde se construyen interfaces | Español nativo y legible en inglés ("UI" se entiende en ambos) · dice exactamente qué es: es un taller, no un generador mágico · funciona con el logo de celda/pieza · `github.com/TallerUI` y `tallerui.app` estaban **libres** al consultar | "UI" limita un poco si algún día vendes más que interfaces |
| 2 | **Brasa** | El fuego vivo del taller | Suena a producto (corto, memorable), muy poco usado como nombre de app · evoca calor de marca y encaja con el naranja | No dice qué hace; necesitaría tagline siempre |
| 3 | **Forja** | Forjar: materia → objeto | Es el origen etimológico del nombre actual, así que no rompes la historia · `Forja` en GitHub ya está ocupado | Genérico: hay forjas de todo; el dominio está cogido |
| 4 | **Yunque** | El yunque (nombre original) | Conserva el icono mental del repo | `Yunque` (202) ya existe · palabra muy cargada, difícil de marcar |
| 5 | **CeldaUI** | Cada diseño es una celda | Coherente al 100 % con el logo hexagonal · `CeldaUI` libre | Suena frío/clínico; "célula" en inglés no conecta |
| 6 | **FraguaUI** | Fragua, más literario | Bonito en español, poco común | Largo y difícil en inglés; `Fragua` (200) ocupado |

### Recomendación

> **TallerUI** — *"Estudio de diseño con agentes"*

**Por qué**
- El producto **es** un taller: biblioteca de 240 piezas + agentes que las ensamblan. El nombre
  actual ("Forge" = forja) ya apuntaba ahí; esto lo dice en tu idioma y sin metáfora gastada.
- Se **dice igual en español y en inglés**, se escribe una sola vez al dictarlo y no lleva
  números ni guiones.
- La parte "UI" da el contexto inmediato que "Forge" no daba: nadie adivinaba qué era.
- Los canales estaban libres: `github.com/TallerUI` (404), `github.com/TallerUI/…`,
  `tallerui.app` y `tallerui.com` sin resolución DNS.

**Alternativa si quieres algo más de marca y menos de categoría:** **Brasa**, con el mismo logo
y tagline *"El fuego del taller"*. Es la opción con más potencial de marca a largo plazo;
TallerUI es la más clara para que te encuentren.

**Cómo usarlo**: el lockup ya está hecho → `TallerStudio` / `TallerUI` con "UI" en naranja
(`brand/forge-lockup-horizontal.svg`, ver `marca/out/nombres.png`).

---

## 3. Si aceptas el nombre, el renombrado son 6 líneas

No lo he hecho porque renombrar una app es decisión de producto, no de código. Cuando digas:

```bash
# 1. Nombre visible (launcher, ajustes, cajón de apps)
app/src/main/res/values/strings.xml        ->  <string name="app_name">TallerUI</string>

# 2. Nombre para la tienda / AI Studio
metadata.json                              ->  "name": "TallerUI"

# 3. Título del README
README.md                                  ->  # TallerUI
```

El resto del código **no** cambia: los nombres internos (`com.example.*`, `ForgeBot`,
`ForgeOrange`) son de código, no de marca, y renombrarlos ahora solo añadiría riesgo sin
beneficio visible. Si algún día quieres ir a por el paquete definitivo
(`app.tallerui.studio`), eso sí es una migración aparte con `applicationId` y Play Console.

---

## 4. Archivos de la carpeta `marca/`

| Archivo | Para qué |
|---|---|
| `out/forge-logo-app-icon.svg` | Icono completo (glifo + fondo) — master |
| `out/forge-logo-glyph.svg` | Solo el glifo con degradado, fondo transparente |
| `out/forge-logo-glyph-flat.svg` | Glifo plano, para sellos y monocromo |
| `out/forge-lockup-horizontal.svg` | Logo + nombre, fondo oscuro |
| `out/forge-lockup-light.svg` | Logo + nombre, fondo claro |
| `out/launcher-sim.png` | Prueba real: máscara circular, squircle, 64/48/32 px y sobre claro |
| `out/adaptive-check.png` | Composición de las capas del adaptive icon |
| `out/play-feature-1024x500.png` | Gráfico de cabecera de Play Store |
| `out/nombres.png` | Los 4 lockups de nombre comparados |
| `candidatos/hoja2.png` | Los 5 conceptos descartados (chispa sola, monograma F, yunque, bloques, celda partida) |
