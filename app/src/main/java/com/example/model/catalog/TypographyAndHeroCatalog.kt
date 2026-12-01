package com.example.model.catalog

import com.example.model.ComponentTargetPlatform
import com.example.model.LibraryCategory
import com.example.model.LibraryComponent

internal object TypographyAndHeroCatalog {
    val typographyDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "typo_editorial_serif",
            name = "Titular Editorial + Eyebrow",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Jerarquía editorial con etiqueta superior, titular fluido clamp() y entradilla legible.",
            variantTag = "Editorial",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-typo-ed">
                  <span class="fs-typo-eye">EDICIÓN ESPECIAL · 2026</span>
                  <h1>Diseñando interfaces que respiran claridad</h1>
                  <p class="fs-typo-lead">Una escala tipográfica equilibrada guía la lectura natural tanto en escritorio amplio como en pantallas móviles APK.</p>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-typo-ed { max-width: 680px; padding: 26px 20px; }
                .fs-typo-eye { font-size: 0.74rem; letter-spacing: 0.14em; font-weight: 800; color: #ff8c5a; text-transform: uppercase; }
                .fs-typo-ed h1 { margin: 8px 0 12px; font-size: clamp(1.75rem, 4.4vw, 2.8rem); line-height: 1.12; font-family: Georgia, serif; color: #f8fafc; }
                .fs-typo-lead { margin: 0; font-size: 1.02rem; line-height: 1.65; color: #cbd5e1; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "typo_gradient_display",
            name = "Display Degradado Neón",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Título de alto impacto con texto en degradado y subtítulo técnico en contraste.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-typo-grad">
                  <h2>Velocidad extrema para equipos modernos</h2>
                  <p>Construye, mide y despliega con precisión milimétrica.</p>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-typo-grad { padding: 24px 20px; text-align: center; }
                .fs-typo-grad h2 { margin: 0 0 8px; font-size: clamp(1.8rem, 5vw, 3rem); font-weight: 900; background: linear-gradient(120deg, #ff6b2c, #a78bfa, #38bdf8); -webkit-background-clip: text; -webkit-text-fill-color: transparent; }
                .fs-typo-grad p { margin: 0; color: #94a3b8; font-size: 0.98rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "typo_m3_scale",
            name = "Escala Tipográfica Material 3 APK",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Muestra completa Display, Headline, Title, Body y Label lista para apps Android/APK.",
            variantTag = "M3 APK",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-typo-m3">
                  <div class="m3-row"><small>Display Large</small><strong>32sp · Bold</strong></div>
                  <div class="m3-row"><small>Headline Medium</small><h3>24sp · SemiBold</h3></div>
                  <div class="m3-row"><small>Body Large</small><p>16sp · Lectura principal cómoda en pantalla táctil.</p></div>
                  <div class="m3-row"><small>Label Small</small><span>11sp · ETIQUETA / CHIP</span></div>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-typo-m3 { background: #141724; border: 1px solid #262b3f; border-radius: 18px; padding: 18px; display: grid; gap: 12px; }
                .m3-row small { display: block; font-size: 0.72rem; color: #38bdf8; font-weight: 700; margin-bottom: 2px; }
                .m3-row strong { font-size: 1.7rem; color: #f8fafc; }
                .m3-row h3 { margin: 0; font-size: 1.3rem; color: #f8fafc; }
                .m3-row p { margin: 0; font-size: 0.95rem; color: #cbd5e1; }
                .m3-row span { font-size: 0.72rem; letter-spacing: 0.08em; color: #ff8c5a; font-weight: 700; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "typo_blockquote_accent",
            name = "Cita Destacada con Borde Lateral",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Bloque testimonial o cita editorial con acento vertical y atribución de autor.",
            variantTag = "Quote",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <blockquote class="fs-typo-quote">
                  <p>“La simplicidad consiste en sustraer lo obvio y añadir lo significativo.”</p>
                  <footer>— John Maeda · Principios de Diseño</footer>
                </blockquote>
            """.trimIndent(),
            cssSnippet = """
                .fs-typo-quote { margin: 16px 20px; padding: 16px 20px; border-left: 4px solid #ff6b2c; background: rgba(255, 107, 44, 0.08); border-radius: 0 14px 14px 0; }
                .fs-typo-quote p { margin: 0 0 8px; font-size: 1.12rem; font-style: italic; color: #f8fafc; line-height: 1.5; }
                .fs-typo-quote footer { font-size: 0.82rem; color: #94a3b8; font-weight: 600; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "typo_mono_terminal",
            name = "Tipografía Técnica Monoespaciada",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Bloque de texto para documentación técnica, CLI, versiones y notas de lanzamiento.",
            variantTag = "Dev Mono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-typo-mono">
                  <span class="mono-tag">$ npx forgestudio init</span>
                  <h3>SDK v4.2 · Compilación Nativa</h3>
                  <code>targetSdk = 36 · composeBom = 2024.09.00</code>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-typo-mono { background: #0d1117; border: 1px solid #30363d; border-radius: 14px; padding: 18px; font-family: ui-monospace, monospace; }
                .mono-tag { color: #34d399; font-size: 0.82rem; display: block; margin-bottom: 8px; }
                .fs-typo-mono h3 { margin: 0 0 6px; color: #f0f6fc; font-size: 1.05rem; }
                .fs-typo-mono code { color: #79c0ff; font-size: 0.84rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "typo_dropcap_article",
            name = "Artículo con Letra Capital",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Párrafo estilo revista con letra inicial destacada y ancho óptimo de lectura (65ch).",
            variantTag = "Revista",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <article class="fs-typo-article">
                  <h2>Crónica de Producto</h2>
                  <p class="fs-dropcap">Desde los primeros bocetos hasta el despliegue móvil, cada decisión tipográfica transforma la percepción de confianza del usuario.</p>
                </article>
            """.trimIndent(),
            cssSnippet = """
                .fs-typo-article { max-width: 65ch; padding: 20px; }
                .fs-typo-article h2 { margin: 0 0 12px; color: #f8fafc; font-size: 1.45rem; }
                .fs-dropcap { margin: 0; color: #cbd5e1; line-height: 1.7; font-size: 1rem; }
                .fs-dropcap::first-letter { float: left; font-size: 3rem; line-height: 0.85; padding: 4px 10px 0 0; color: #ff6b2c; font-weight: 800; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "typo_kbd_shortcuts",
            name = "Guía de Atajos & Teclas KBD",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Texto descriptivo con insignias de teclado integradas para apps web de productividad.",
            variantTag = "KBD UI",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-typo-kbd">
                  <p>Pulsa <kbd>⌘</kbd> + <kbd>K</kbd> para abrir comandos o <kbd>⇧</kbd> + <kbd>P</kbd> para vista previa.</p>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-typo-kbd { padding: 16px 20px; background: #141724; border-radius: 14px; border: 1px solid #262b3f; color: #cbd5e1; }
                .fs-typo-kbd kbd { background: #1e293b; border: 1px solid #475569; border-bottom-width: 3px; border-radius: 6px; padding: 2px 7px; font-size: 0.82rem; color: #f8fafc; font-family: ui-monospace, monospace; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "typo_numeric_stat",
            name = "Tipografía Tabular Numérica",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Números alineados con tabular-nums para precios, relojes y balances APK Fintech.",
            variantTag = "Tabular",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-typo-num">
                  <span>Saldo disponible</span>
                  <strong>$18,450.90</strong>
                  <small>+12.40% respecto al mes anterior</small>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-typo-num { padding: 20px; background: #111522; border-radius: 16px; border: 1px solid #262d42; font-variant-numeric: tabular-nums; }
                .fs-typo-num span { display: block; color: #94a3b8; font-size: 0.82rem; }
                .fs-typo-num strong { display: block; font-size: 2.2rem; color: #f8fafc; letter-spacing: -0.02em; margin: 4px 0; }
                .fs-typo-num small { color: #34d399; font-weight: 700; font-size: 0.82rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "typo_split_section_header",
            name = "Cabecera de Sección Numerada",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Encabezado de capítulo con índice numérico 01, título y subtítulo alineado.",
            variantTag = "Capítulo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <header class="fs-typo-chap">
                  <span class="chap-num">01</span>
                  <div>
                    <h2>Arquitectura Escalable</h2>
                    <p>Componentes listos para crecer sin deuda técnica.</p>
                  </div>
                </header>
            """.trimIndent(),
            cssSnippet = """
                .fs-typo-chap { display: flex; align-items: flex-start; gap: 14px; padding: 18px 20px; border-bottom: 1px solid #262b3d; }
                .chap-num { font-size: 1.8rem; font-weight: 900; color: #ff6b2c; line-height: 1; }
                .fs-typo-chap h2 { margin: 0 0 4px; color: #f8fafc; font-size: 1.25rem; }
                .fs-typo-chap p { margin: 0; color: #94a3b8; font-size: 0.9rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "typo_highlighted_underline",
            name = "Titular con Subrayado Marcador",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Palabras clave resaltadas con marcador fluorescente sutil y tipografía bold.",
            variantTag = "Highlight",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-typo-mark">
                  <h2>Convierte ideas en <mark>productos reales</mark> hoy mismo</h2>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-typo-mark { padding: 22px 20px; }
                .fs-typo-mark h2 { margin: 0; font-size: clamp(1.5rem, 4vw, 2.3rem); color: #f8fafc; line-height: 1.25; }
                .fs-typo-mark mark { background: linear-gradient(180deg, transparent 58%, rgba(255, 107, 44, 0.45) 58%); color: #ffffff; padding: 0 4px; border-radius: 4px; }
            """.trimIndent()
        )
    )

    val heroDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "starter_hero_saas",
            name = "Hero SaaS con Brillo Gradiente",
            category = LibraryCategory.HERO.name,
            description = "Sección principal de alto impacto con insignia superior, titular degradado y doble botón.",
            variantTag = "SaaS Glow",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-hero">
                  <span class="fs-badge">Nuevo Lanzamiento 2026</span>
                  <h1>Construye productos digitales en tiempo récord</h1>
                  <p>Automatiza flujos de trabajo, conecta métricas en vivo y lanza experiencias web modernas desde cualquier lugar.</p>
                  <div class="fs-hero-actions">
                    <button class="fs-btn-primary">Probar Gratis</button>
                    <button class="fs-btn-ghost">Ver Demo</button>
                  </div>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-hero { text-align: center; padding: 64px 20px; background: radial-gradient(circle at top, rgba(56,189,248,0.18), transparent 60%); color: #f8fafc; }
                .fs-badge { display: inline-block; padding: 6px 12px; border-radius: 999px; background: rgba(56,189,248,0.12); border: 1px solid rgba(56,189,248,0.35); color: #38bdf8; font-size: 0.8rem; margin-bottom: 18px; }
                .fs-hero h1 { font-size: clamp(1.9rem, 5vw, 3.2rem); line-height: 1.15; max-width: 720px; margin: 0 auto 16px; background: linear-gradient(135deg, #f8fafc, #38bdf8); -webkit-background-clip: text; -webkit-text-fill-color: transparent; }
                .fs-hero p { color: #94a3b8; max-width: 560px; margin: 0 auto 28px; line-height: 1.6; }
                .fs-hero-actions { display: flex; justify-content: center; gap: 12px; flex-wrap: wrap; }
                .fs-btn-primary { background: #38bdf8; color: #082f49; border: none; padding: 12px 22px; border-radius: 10px; font-weight: 700; cursor: pointer; }
                .fs-btn-ghost { background: transparent; color: #e2e8f0; border: 1px solid #334155; padding: 12px 22px; border-radius: 10px; font-weight: 600; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "hero_apk_showcase",
            name = "Hero App Móvil APK + Descarga",
            category = LibraryCategory.HERO.name,
            description = "Portada optimizada para presentar una app Android/APK con mockup de teléfono y botones de descarga.",
            variantTag = "APK Store",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-hero-apk">
                  <div class="apk-copy">
                    <span class="apk-pill">v3.0 Android APK Disponible</span>
                    <h1>Tu espacio financiero directo en tu bolsillo</h1>
                    <p>Controla gastos, metas y alertas en tiempo real sin comisiones ocultas.</p>
                    <div class="apk-btns">
                      <button class="apk-dl">Descargar APK</button>
                      <button class="apk-qr">Ver Capturas</button>
                    </div>
                  </div>
                  <div class="apk-phone"><div class="apk-notch"></div><div class="apk-screen"><strong>$4,290</strong><span>Meta al 84%</span></div></div>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-hero-apk { display: flex; flex-wrap: wrap; align-items: center; justify-content: space-between; gap: 24px; padding: 36px 20px; background: linear-gradient(135deg, #111526, #1b1535); border-radius: 20px; }
                .apk-copy { flex: 1; min-width: 240px; }
                .apk-pill { display: inline-block; padding: 4px 12px; border-radius: 999px; background: rgba(52, 211, 153, 0.16); color: #34d399; font-size: 0.78rem; font-weight: 700; margin-bottom: 10px; }
                .apk-copy h1 { margin: 0 0 10px; color: #f8fafc; font-size: 1.8rem; }
                .apk-copy p { margin: 0 0 18px; color: #94a3b8; line-height: 1.5; }
                .apk-btns { display: flex; gap: 10px; flex-wrap: wrap; }
                .apk-dl { background: #ff6b2c; color: #fff; border: none; padding: 11px 18px; border-radius: 12px; font-weight: 700; cursor: pointer; }
                .apk-qr { background: transparent; color: #e2e8f0; border: 1px solid #334155; padding: 11px 18px; border-radius: 12px; cursor: pointer; }
                .apk-phone { width: 150px; height: 220px; border-radius: 24px; border: 3px solid #334155; background: #0b0e17; padding: 10px; display: flex; flex-direction: column; align-items: center; }
                .apk-notch { width: 44px; height: 6px; border-radius: 99px; background: #334155; margin-bottom: 24px; }
                .apk-screen { width: 100%; background: rgba(255,107,44,0.16); border: 1px solid rgba(255,107,44,0.4); border-radius: 14px; padding: 14px; text-align: center; color: #f8fafc; }
                .apk-screen strong { display: block; font-size: 1.25rem; }
                .apk-screen span { font-size: 0.75rem; color: #ffb347; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "hero_split_editorial",
            name = "Hero Split 50/50 Visual + Texto",
            category = LibraryCategory.HERO.name,
            description = "Distribución en dos columnas con propuesta de valor a la izquierda y gráfico SVG a la derecha.",
            variantTag = "Split 50/50",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-hero-split">
                  <div>
                    <h1>Diseño modular para marcas ambiciosas</h1>
                    <p>Escala tus páginas de aterrizaje y apps con sistemas consistentes.</p>
                    <button class="fs-split-btn">Solicitar Demo</button>
                  </div>
                  <div class="fs-split-art"><svg viewBox="0 0 220 140" width="100%" height="140"><rect width="220" height="140" rx="16" fill="#1e293b"/><circle cx="70" cy="70" r="36" fill="#ff6b2c" opacity="0.85"/><rect x="118" y="42" width="76" height="18" rx="9" fill="#38bdf8"/><rect x="118" y="72" width="54" height="12" rx="6" fill="#94a3b8"/></svg></div>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-hero-split { display: grid; grid-template-columns: repeat(auto-fit, minmax(230px, 1fr)); gap: 20px; align-items: center; padding: 32px 20px; }
                .fs-hero-split h1 { margin: 0 0 10px; color: #f8fafc; font-size: 1.7rem; }
                .fs-hero-split p { margin: 0 0 16px; color: #94a3b8; }
                .fs-split-btn { background: #ff6b2c; color: #fff; border: none; padding: 11px 20px; border-radius: 10px; font-weight: 700; cursor: pointer; }
                .fs-split-art { border-radius: 16px; overflow: hidden; border: 1px solid #334155; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "hero_glass_floating",
            name = "Hero Glassmorphism Flotante",
            category = LibraryCategory.HERO.name,
            description = "Tarjeta translúcida sobre fondo aurora con desenfoque y acción centrada.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-hero-glass">
                  <div class="glass-box">
                    <span>STUDIO CLOUD</span>
                    <h1>Crea interfaces luminosas sin fricción</h1>
                    <p>Desenfoque sutil, bordes suaves y contraste accesible.</p>
                    <button>Explorar Estudio</button>
                  </div>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-hero-glass { padding: 36px 20px; background: radial-gradient(circle at 20% 20%, rgba(124,58,237,0.35), transparent 50%), radial-gradient(circle at 80% 80%, rgba(255,107,44,0.28), transparent 50%), #0c0d14; }
                .glass-box { max-width: 580px; margin: 0 auto; padding: 28px; border-radius: 22px; background: rgba(21, 24, 36, 0.65); backdrop-filter: blur(16px); border: 1px solid rgba(255,255,255,0.14); text-align: center; }
                .glass-box span { color: #c4b5fd; font-size: 0.75rem; font-weight: 800; letter-spacing: 0.14em; }
                .glass-box h1 { margin: 8px 0 10px; color: #f8fafc; font-size: 1.75rem; }
                .glass-box p { margin: 0 0 18px; color: #cbd5e1; }
                .glass-box button { background: #a78bfa; color: #0f172a; border: none; padding: 11px 22px; border-radius: 999px; font-weight: 800; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "hero_waitlist_email",
            name = "Hero Lista de Espera + Email",
            category = LibraryCategory.HERO.name,
            description = "Portada con formulario de captura en una línea para lanzamientos y betas privadas.",
            variantTag = "Waitlist",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-hero-wait">
                  <h1>Únete al acceso anticipado de Pulse 2.0</h1>
                  <p>Más de 4,800 creadores ya están en la lista.</p>
                  <form class="wait-row" onsubmit="event.preventDefault(); this.querySelector('button').textContent='Registrado ✓';">
                    <input type="email" placeholder="tu@correo.com" required />
                    <button type="submit">Reservar Lugar</button>
                  </form>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-hero-wait { text-align: center; padding: 44px 20px; background: #10131e; }
                .fs-hero-wait h1 { margin: 0 0 8px; color: #f8fafc; font-size: 1.85rem; }
                .fs-hero-wait p { margin: 0 0 20px; color: #94a3b8; }
                .wait-row { display: flex; gap: 8px; max-width: 440px; margin: 0 auto; flex-wrap: wrap; }
                .wait-row input { flex: 1; min-width: 190px; background: #0a0d14; border: 1px solid #334155; color: #f8fafc; padding: 11px 14px; border-radius: 12px; }
                .wait-row button { background: #ff6b2c; color: #fff; border: none; padding: 11px 18px; border-radius: 12px; font-weight: 700; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "hero_cyber_terminal",
            name = "Hero Técnico Dev + Consola",
            category = LibraryCategory.HERO.name,
            description = "Portada para herramientas de desarrollo con bloque de comando interactivo copiable.",
            variantTag = "Dev CLI",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-hero-dev">
                  <h1>API ultrarrápida para tus apps móviles</h1>
                  <p>SDK nativo para Web, Kotlin y Android en una sola línea.</p>
                  <div class="dev-cmd"><code>curl -sSL https://api.forgestudio.dev/install | sh</code><button type="button" onclick="this.textContent='Copiado'">Copiar</button></div>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-hero-dev { padding: 42px 20px; text-align: center; background: #090b10; border: 1px solid #1e293b; border-radius: 18px; }
                .fs-hero-dev h1 { margin: 0 0 10px; color: #f8fafc; font-size: 1.75rem; }
                .fs-hero-dev p { margin: 0 0 18px; color: #94a3b8; }
                .dev-cmd { display: inline-flex; align-items: center; gap: 10px; background: #111827; border: 1px solid #334155; padding: 8px 12px; border-radius: 12px; flex-wrap: wrap; justify-content: center; }
                .dev-cmd code { color: #34d399; font-family: ui-monospace, monospace; font-size: 0.84rem; }
                .dev-cmd button { background: #1f2937; color: #f8fafc; border: 1px solid #475569; padding: 6px 12px; border-radius: 8px; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "hero_ecommerce_drop",
            name = "Hero E-Commerce Colección",
            category = LibraryCategory.HERO.name,
            description = "Escaparate promocional para tienda online con etiqueta de descuento y CTA directo.",
            variantTag = "Tienda",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-hero-shop">
                  <span class="shop-tag">TEMPORADA OTOÑO · -25% HOY</span>
                  <h1>Audio portátil diseñado para durar</h1>
                  <p>Drivers de titanio, 40h de batería y envío exprés garantizado.</p>
                  <button class="shop-cta">Comprar Colección →</button>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-hero-shop { padding: 44px 22px; background: linear-gradient(125deg, #1f1410, #13151f); border-radius: 20px; border: 1px solid rgba(255,107,44,0.3); }
                .shop-tag { color: #ffb347; font-size: 0.76rem; font-weight: 800; letter-spacing: 0.08em; }
                .fs-hero-shop h1 { margin: 8px 0 10px; color: #fff; font-size: 1.9rem; }
                .fs-hero-shop p { margin: 0 0 18px; color: #cbd5e1; max-width: 460px; }
                .shop-cta { background: #ff6b2c; color: #fff; border: none; padding: 12px 22px; border-radius: 999px; font-weight: 800; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "hero_brutalist_bold",
            name = "Hero Minimalista Alto Contraste",
            category = LibraryCategory.HERO.name,
            description = "Diseño limpio con tipografía gigante, bordes nítidos y barra de métricas de respaldo.",
            variantTag = "Minimal",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-hero-min">
                  <h1>MENOS RUIDO.<br/>MÁS RESULTADOS.</h1>
                  <div class="min-meta"><span>★ 4.9 Valoración</span><span>120+ Plantillas</span><span>Web & APK</span></div>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-hero-min { padding: 42px 20px; background: #0c0d11; border: 2px solid #f8fafc; border-radius: 14px; }
                .fs-hero-min h1 { margin: 0 0 18px; font-size: clamp(1.9rem, 5vw, 3rem); font-weight: 900; color: #f8fafc; line-height: 1.05; }
                .min-meta { display: flex; gap: 14px; flex-wrap: wrap; color: #ff8c5a; font-weight: 700; font-size: 0.85rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "hero_onboarding_apk",
            name = "Hero Bienvenida APK Fullscreen",
            category = LibraryCategory.HERO.name,
            description = "Pantalla inicial de app móvil con ilustración vectorial, indicadores de paso y botón Continuar.",
            variantTag = "Onboarding",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-hero-onb">
                  <div class="onb-orb">✦</div>
                  <h2>Bienvenido a NovaFit</h2>
                  <p>Entrenamientos personalizados y seguimiento diario en tu teléfono.</p>
                  <div class="onb-dots"><i class="on"></i><i></i><i></i></div>
                  <button class="onb-btn">Empezar ahora</button>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-hero-onb { max-width: 360px; margin: 0 auto; padding: 34px 20px; background: #141724; border-radius: 26px; border: 1px solid #282e45; text-align: center; }
                .onb-orb { width: 64px; height: 64px; margin: 0 auto 16px; border-radius: 20px; background: linear-gradient(135deg, #ff6b2c, #7c3aed); color: #fff; font-size: 1.8rem; display: grid; place-items: center; }
                .fs-hero-onb h2 { margin: 0 0 8px; color: #f8fafc; }
                .fs-hero-onb p { margin: 0 0 18px; color: #94a3b8; font-size: 0.9rem; }
                .onb-dots { display: flex; justify-content: center; gap: 6px; margin-bottom: 18px; }
                .onb-dots i { width: 8px; height: 8px; border-radius: 99px; background: #334155; display: block; }
                .onb-dots i.on { width: 22px; background: #ff6b2c; }
                .onb-btn { width: 100%; background: #ff6b2c; color: #fff; border: none; padding: 13px; border-radius: 14px; font-weight: 700; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "hero_bento_spotlight",
            name = "Hero Bento con Tarjetas Laterales",
            category = LibraryCategory.HERO.name,
            description = "Portada moderna estilo Bento con mensaje principal y dos tarjetas métricas integradas.",
            variantTag = "Bento",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-hero-bento">
                  <div class="bento-main">
                    <h1>Orquesta tu negocio en un tablero vivo</h1>
                    <button>Abrir Workspace</button>
                  </div>
                  <div class="bento-side">
                    <div class="b-tile"><strong>99.98%</strong><span>Uptime Global</span></div>
                    <div class="b-tile accent"><strong>+42%</strong><span>Productividad</span></div>
                  </div>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-hero-bento { display: grid; grid-template-columns: repeat(auto-fit, minmax(220px, 1fr)); gap: 12px; padding: 16px; }
                .bento-main { background: #151824; border: 1px solid #282d42; border-radius: 18px; padding: 24px; display: flex; flex-direction: column; justify-content: space-between; gap: 16px; }
                .bento-main h1 { margin: 0; color: #f8fafc; font-size: 1.45rem; }
                .bento-main button { align-self: flex-start; background: #38bdf8; color: #082f49; border: none; padding: 10px 16px; border-radius: 10px; font-weight: 800; cursor: pointer; }
                .bento-side { display: grid; gap: 12px; }
                .b-tile { background: #141724; border: 1px solid #282d42; border-radius: 16px; padding: 18px; }
                .b-tile.accent { background: rgba(255, 107, 44, 0.14); border-color: rgba(255, 107, 44, 0.4); }
                .b-tile strong { display: block; font-size: 1.5rem; color: #f8fafc; }
                .b-tile span { color: #94a3b8; font-size: 0.84rem; }
            """.trimIndent()
        )
    )
}
