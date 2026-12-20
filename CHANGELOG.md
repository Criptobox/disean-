# Changelog

Las notas de cada release salen de aquí: el workflow toma la primera sección `##` como cuerpo de
la release, y su primera viñeta `-` alimenta el changelog del `update.json` que lee la app. Al
publicar una versión nueva, añade la sección al principio.

## 1.9.9 (versionCode 20) — 2026-12-20

- En Plantillas completas, al reemplazar la tarjeta, la fila o la barra inferior, cada alternativa se muestra como una tarjeta con miniatura viva de su diseño real (la misma vista previa ajustada de la biblioteca, sobre crema), en cuadrícula de dos columnas, con la categoría en español y la pieza que ya está en tu proyecto marcada. Ya no hay que adivinar por el nombre con un ícono genérico.

## 1.9.8 (versionCode 19) — 2026-12-20

- Plantillas completas con diseño propio por tipo de proyecto: Banco abre con saldo, acciones rápidas, movimientos y gráfico de gasto; Tienda con banner de oferta, categorías y rejilla de productos con precios y valoraciones; Salud con próxima cita, tira de calendario, acciones, constantes y médicos; Música con reproductor, lista, álbumes y minirreproductor; Comida con restaurante, categorías del menú, platos con botón de añadir y barra de pedido. Explorar, Detalle, Perfil, Ajustes y Login también cambian según la plantilla, y cada una arranca con su paleta (Banco salvia, Tienda coral, Salud cielo, Música uva, Comida rosa).

## 1.9.7 (versionCode 18) — 2026-12-20

- Plantillas completas: proyectos enteros (Banco, Tienda, Salud, Música y Comida) con 6 páginas, estilo completo, paleta, tipografía y esquinas aplicables a todo el proyecto, reemplazo de piezas desde la biblioteca, guardado local de proyectos y envío al chat como referencia.
- La biblioteca suma la pestaña Plantillas completas entre Bloques y Favoritos, sin cambiar bloques, favoritos ni búsqueda.

## 1.9.6 (versionCode 17) — 2026-12-20

- Biblioteca crema: las vistas previas se ajustan de forma determinista. Cada diseño se maqueta en una página de 360 px CSS y se escala dentro del propio WebView para ocupar exactamente el ancho de su área (tarjeta, detalle y «Tu combinación»), centrado en horizontal y en vertical sobre el fondo crema, sin verse enorme y recortado ni diminuto en una esquina.
- Puntos degradados en dos tonos diagonales y colores atenuados hacia la familia cálida de la app (Atardecer, Océano, Bosque, Uva, Oro y Medianoche); el tono sigue pintando el bloque, nunca el fondo de la vista previa.

## 1.9.5 (versionCode 16) — 2026-12-19

- Biblioteca crema: las vistas previas de cada diseño ahora llenan el ancho de la tarjeta y quedan centradas en vertical (también en el detalle y en «Tu combinación»), en vez de verse diminutas en una esquina.
- Tonos de bloque de la maqueta aprobada, cálidos y profundos (Crema, Coral, Salvia, Cielo, Rosa, Lavanda y Grafito, más los degradados), con los puntos en dos filas dentro de la tarjeta.
- Barra inferior con la píldora oscura central de la maqueta: Cancelar y «Usar en mi chat» con el conteo de elegidos.

## 1.9.4 (versionCode 15) — 2026-12-19

- Nueva biblioteca TallerUI en crema: 695 diseños y 13 categorías del catálogo enriquecido empaquetado en el APK (api/v1 como assets, sin depender de GitHub en tiempo de ejecución), con búsqueda por nombre y etiquetas, pestaña de favoritos persistentes y conteos reales por categoría.
- Color por bloque: tonos sólidos (Crema, Coral, Salvia, Cielo, Rosa, Lavanda, Grafito) y degradados (Atardecer, Océano, Bosque, Uva, Oro, Medianoche) que pintan el bloque y su código, nunca el fondo crema de la vista previa; estilos Pastilla, Isla y Recta.
- Detalle de cada diseño con vista previa en vivo, etiquetas, código CSS con el tono y radio elegidos, copiar código y usar el bloque en el chat del taller; sección Tu combinación y barra inferior flotante.
- Plantillas, Mis piezas y el bibliotecario BM25 siguen disponibles desde el botón de filtros de la biblioteca.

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
