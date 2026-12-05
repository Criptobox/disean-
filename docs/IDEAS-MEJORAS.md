# Ideas de implementación — ForgeStudio

Evaluado sobre el código actual (v1.3 en curso), no sobre una idea genérica de la app.
Cada propuesta dice **qué existe ya**, **qué falta exactamente** y **cuánto cuesta**.

Ordenadas por relación entre lo que aportan y lo que cuestan.

---

## Nivel 1 — Alto impacto, coste bajo. Empezaría por aquí.

> Estado: 1.2, 1.3 y 1.4 están hechas (v1.8). Queda la 1.1, que es solo UI de la biblioteca.

### 1.1 · Buscar por estilo en la biblioteca (ya casi está)

`variantTag` ya entra en `matchesQuery`, así que escribir *"glass"* o *"neón"* filtra. Lo que
falta es **hacerlo visible**: una fila de chips con los estilos (Glass, Neón, Brutalista, Pastel,
Editorial, Orgánico, Retro, Terminal) junto a los filtros de categoría.

- Coste: bajo. Solo UI en `LibraryScreen`.
- Ganancia: los 8 estilos nuevos pasan de ser texto escondido a ser navegables.

### 1.2 · Papelera de la biblioteca — ✅ hecho en v1.8

La mitad está hecha y sin usar: `observeDeletedLibraryItems()`, `restoreLibraryItemById()` y
`purgeDeletedBefore()` existen en `StudioRepository` y **nadie los llama**. Hoy "Deshacer" solo
funciona en el snackbar del momento; pasada la app, lo borrado queda invisible pero ocupando sitio.

- Falta: una pantalla o pestaña "Papelera" con restaurar, y una purga automática de +30 días.
- Coste: bajo. Tres pantallas ya tienen el patrón (`ProjectsScreen` es el modelo).
- Ganancia: el borrado deja de dar miedo. Requisito que pediste desde el principio.

### 1.3 · Aplicar un estilo a todo un proyecto — ✅ hecho en v1.8

Los diseños ya declaran `variantTag`. Falta un selector "estilo del proyecto" que, al generar,
inyecte el estilo en el prompt del equipo de agentes (`MultiAgentOrchestrator`) y en los
tokens de color. Con eso, "hazme una landing" pasa a "hazme una landing en Neón".

- Coste: bajo-medio. Un enum + un parámetro más en el prompt del arquitecto.
- Ganancia: los estilos dejan de ser piezas sueltas y pasan a definir el resultado completo.

### 1.4 · Exportar proyecto a ZIP / compartir — ✅ hecho en v1.8

No hay ninguna acción de exportación en el `StudioViewModel` (busqué `export`/`share`: cero).
`WebBundleHelper.shareHtmlBundle()` está escrito pero solo cubre compartir HTML.

- Falta: un botón "Exportar" que empaquete `index.html` + `styles.css` + `script.js` en un ZIP.
- Coste: bajo. `java.util.zip` sin dependencias.
- Ganancia: lo generado se puede llevar a cualquier sitio. Es la función que más se echa en falta.

---

## Nivel 2 — Impacto alto, coste medio.

### 2.1 · Historial de versiones por proyecto

Hoy `saveCurrentProject` sobrescribe. Si el agente "itera" y empeora, no hay vuelta atrás
salvo deshacer en memoria.

- Propuesta: tabla `project_versions` con snapshot del HTML/CSS/JS cada vez que se guarda o se
  itera, y una vista de diferencias simple (lado a lado).
- Coste: medio. Room 3→4, migración y una pantalla.
- Ganancia: se puede experimentar sin miedo.

### 2.2 · Comparar dos diseños de la biblioteca

La vista de detalle ya muestra código y colores. Falta seleccionar dos piezas y verlas en
paralelo, con las diferencias de paleta destacadas.

- Coste: medio. Reutiliza `LibraryThumbnail` y el visor de código que ya existen.
- Ganancia: elegir entre 300 piezas sin abrir una por una.

### 2.3 · Favoritos como colecciones

`isFavorite` existe y `toggleLibraryFavorite` funciona, pero solo hay un booleano. Con 300
diseños, un solo "me gusta" no organiza nada.

- Propuesta: colecciones con nombre ("Mi marca", "Onboarding móvil") y filtro por colección.
- Coste: medio. Una tabla puente y un selector.
- Ganancia: la biblioteca pasa de catálogo a herramienta de trabajo.

### 2.4 · Vista previa de la biblioteca a tamaño real

`LibraryThumbnail` renderiza en WebView. Falta un modo "abrir a pantalla completa" con
selector de ancho (375 / 768 / 1280) para comprobar cómo se comporta de verdad.

- Coste: medio-bajo. `WebView` ya está integrado.
- Ganancia: detectar piezas que se rompen en móvil antes de usarlas.

---

## Nivel 3 — Apuestas grandes. Solo con tiempo por delante.

### 3.1 · Sincronización entre dispositivos

Todo vive en Room local. Sincronizar exige backend, autenticación y resolución de conflictos.
Firebase ya está en el proyecto, así que el camino corto es Firestore + Auth anónima.

- Coste: alto. Y cambia el modelo de privacidad de la app, que hoy no envía nada.
- Mi recomendación: exportación manual primero (1.4), sincronización solo si lo pides.

### 3.2 · Generar APK desde el móvil

El proyecto ya sabe generar web y el workflow compila APK. Unir ambos exigiría un servicio que
compile en servidor con el keystore: infraestructura, coste y responsabilidad de seguridad.

- Coste: muy alto. No lo haría hasta tener usuarios.

### 3.3 · Agente que evalúe diseños con visión

El `CriticAgent` evalúa por texto. Un modelo con visión podría mirar la captura renderizada y
puntuar jerarquía, contraste y espaciado reales.

- Coste: alto (renderizar + subir imagen + coste por llamada).
- Alternativa barata ya disponible: reglas deterministas sobre el CSS (contraste WCAG, tamaño
  mínimo de toque 44 px, overflow horizontal). Detecta la mayoría de los problemas sin IA.

---

## Lo que NO volvería a tocar

- **Renombrar a TallerUI.** Sigue pendiente de tu decisión, pero el coste crece con cada
  versión instalada: cambiar el `applicationId` rompe las actualizaciones y obliga a desinstalar.
  Si se hace, que sea antes de tener usuarios.
- **El nombre del archivo del APK.** Ya lleva la versión y el actualizador funciona. No lo
  cambiaría más.
- **La clave de firma.** Es la base de que no haya que desinstalar. Se queda donde está.

---

## Resumen en una tabla

| # | Mejora | Coste | Ganancia |
|---|---|---|---|
| 1.1 | Chips de estilo en biblioteca | Bajo | Alta |
| 1.2 | Papelera | Bajo | Alta |
| 1.3 | Estilo de proyecto | Bajo-medio | Alta |
| 1.4 | Exportar a ZIP | Bajo | Alta |
| 2.1 | Historial de versiones | Medio | Alta |
| 2.2 | Comparar diseños | Medio | Media |
| 2.3 | Colecciones de favoritos | Medio | Media |
| 2.4 | Vista previa a tamaño real | Medio-bajo | Media |
| 3.1 | Sincronización | Alto | Media |
| 3.2 | APK desde el móvil | Muy alto | Media |
| 3.3 | Crítica con visión | Alto | Media |

**Si tuviera que elegir tres: 1.4 (exportar), 1.2 (papelera) y 1.3 (estilo de proyecto).**
Las tres son de coste bajo y las tres convierten algo que ya está a medias en una función
completa.
