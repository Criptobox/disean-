package com.example.model

data class PageTemplate(
    val id: String,
    val name: String,
    val category: ProjectCategory,
    val tag: String,
    val description: String,
    val blocks: List<PredefinedLayoutElement>
) {
    fun toCanvasBlocks(): List<CanvasLayoutBlock> =
        blocks.map { CanvasLayoutBlock(element = it) }

    fun toPreviewBundle(): GeneratedWebBundle =
        PredefinedLayoutCatalog.compileCanvasToBundle(
            blocks = toCanvasBlocks(),
            category = category
        ).copy(title = name)
}

object PageTemplatesCatalog {
    val templates: List<PageTemplate> = listOf(
        PageTemplate(
            id = "landing_page",
            name = "Landing Page",
            category = ProjectCategory.LANDING,
            tag = "Conversión",
            description = "Página de lanzamiento completa con barra superior, Hero de impacto, cuadrícula de beneficios, métricas clave, formulario y footer.",
            blocks = listOf(
                PredefinedLayoutElement(
                    id = "tpl_landing_nav",
                    type = LayoutBlockType.NAVBAR,
                    title = "Navbar",
                    subtitle = "Marca + CTA",
                    htmlSnippet = """
                        <header class="fs-tpl-nav">
                          <div class="fs-tpl-brand">Nova<span>Launch</span></div>
                          <nav class="fs-tpl-nav-links">
                            <a href="#features">Producto</a>
                            <a href="#metrics">Resultados</a>
                            <a href="#contact" class="fs-tpl-nav-cta">Probar Gratis</a>
                          </nav>
                        </header>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-tpl-nav { display: flex; justify-content: space-between; align-items: center; padding: 14px 20px; background: rgba(15, 23, 42, 0.92); border-bottom: 1px solid rgba(148, 163, 184, 0.16); position: sticky; top: 0; z-index: 20; }
                        .fs-tpl-brand { font-weight: 800; font-size: 1.05rem; color: #f8fafc; }
                        .fs-tpl-brand span { color: #ff6b2c; }
                        .fs-tpl-nav-links { display: flex; align-items: center; gap: 14px; }
                        .fs-tpl-nav-links a { color: #cbd5e1; text-decoration: none; font-size: 0.88rem; }
                        .fs-tpl-nav-cta { background: #ff6b2c; color: #ffffff !important; padding: 7px 14px; border-radius: 999px; font-weight: 700; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_landing_hero",
                    type = LayoutBlockType.HERO,
                    title = "Hero",
                    subtitle = "Titular + CTAs",
                    htmlSnippet = """
                        <section class="fs-tpl-hero">
                          <span class="fs-tpl-badge">Lanzamiento v2.4</span>
                          <h1>Lanza tu producto digital con velocidad profesional</h1>
                          <p>Diseña, valida y publica experiencias web modernas con una arquitectura clara orientada a resultados.</p>
                          <div class="fs-tpl-hero-actions">
                            <button class="fs-tpl-btn-primary">Empezar Ahora</button>
                            <button class="fs-tpl-btn-ghost">Ver Demo</button>
                          </div>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-tpl-hero { text-align: center; padding: 48px 20px; background: radial-gradient(circle at top, rgba(255, 107, 44, 0.22), transparent 62%); }
                        .fs-tpl-badge { display: inline-block; padding: 5px 12px; border-radius: 999px; background: rgba(255, 107, 44, 0.15); border: 1px solid rgba(255, 107, 44, 0.35); color: #ffb347; font-size: 0.78rem; font-weight: 700; margin-bottom: 14px; }
                        .fs-tpl-hero h1 { margin: 0 auto 12px; max-width: 660px; font-size: clamp(1.7rem, 4.5vw, 2.7rem); line-height: 1.15; color: #f8fafc; }
                        .fs-tpl-hero p { margin: 0 auto 22px; max-width: 520px; color: #94a3b8; line-height: 1.55; }
                        .fs-tpl-hero-actions { display: flex; justify-content: center; gap: 10px; flex-wrap: wrap; }
                        .fs-tpl-btn-primary { background: #ff6b2c; color: #ffffff; border: none; border-radius: 12px; padding: 12px 20px; font-weight: 700; cursor: pointer; }
                        .fs-tpl-btn-ghost { background: transparent; color: #e2e8f0; border: 1px solid #334155; border-radius: 12px; padding: 12px 20px; font-weight: 600; cursor: pointer; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_landing_features",
                    type = LayoutBlockType.FEATURE_GRID,
                    title = "Tarjetas",
                    subtitle = "3 Beneficios",
                    htmlSnippet = """
                        <section id="features" class="fs-tpl-section">
                          <h2>Todo lo que necesitas para convertir</h2>
                          <div class="fs-tpl-grid-3">
                            <article class="fs-tpl-card"><h3>Arquitectura Clara</h3><p>Secciones jerárquicas diseñadas para guiar al visitante hacia la acción.</p></article>
                            <article class="fs-tpl-card"><h3>Rendimiento Ligero</h3><p>HTML5 semántico y CSS moderno sin dependencias pesadas.</p></article>
                            <article class="fs-tpl-card"><h3>Diseño Adaptativo</h3><p>Legible y equilibrado en pantallas móviles, tablets y escritorio.</p></article>
                          </div>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-tpl-section { padding: 30px 20px; max-width: 980px; margin: 0 auto; }
                        .fs-tpl-section h2 { margin: 0 0 16px; color: #f8fafc; font-size: 1.3rem; }
                        .fs-tpl-grid-3 { display: grid; grid-template-columns: repeat(auto-fit, minmax(210px, 1fr)); gap: 14px; }
                        .fs-tpl-card { background: #151722; border: 1px solid #26293b; border-radius: 16px; padding: 18px; }
                        .fs-tpl-card h3 { margin: 0 0 6px; color: #f8fafc; font-size: 1rem; }
                        .fs-tpl-card p { margin: 0; color: #94a3b8; font-size: 0.88rem; line-height: 1.45; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_landing_kpis",
                    type = LayoutBlockType.KPI_ROW,
                    title = "Métricas",
                    subtitle = "Prueba social",
                    htmlSnippet = """
                        <section id="metrics" class="fs-tpl-kpis">
                          <div class="fs-tpl-kpi"><span>Equipos activos</span><strong>2,400+</strong><small>En 32 países</small></div>
                          <div class="fs-tpl-kpi"><span>Conversión media</span><strong>+38%</strong><small>Primer mes</small></div>
                          <div class="fs-tpl-kpi"><span>Tiempo de carga</span><strong>0.4s</strong><small>Core Web Vitals</small></div>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-tpl-kpis { display: grid; grid-template-columns: repeat(auto-fit, minmax(170px, 1fr)); gap: 12px; padding: 16px 20px; max-width: 980px; margin: 0 auto; }
                        .fs-tpl-kpi { background: #11131d; border: 1px solid #252a3a; border-radius: 14px; padding: 16px; display: flex; flex-direction: column; gap: 4px; }
                        .fs-tpl-kpi span { color: #94a3b8; font-size: 0.8rem; }
                        .fs-tpl-kpi strong { color: #f8fafc; font-size: 1.5rem; }
                        .fs-tpl-kpi small { color: #34d399; font-weight: 600; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_landing_form",
                    type = LayoutBlockType.FORM,
                    title = "Formulario",
                    subtitle = "Captación",
                    htmlSnippet = """
                        <section id="contact" class="fs-tpl-form-wrap">
                          <form class="fs-tpl-form" id="fsLandingForm">
                            <h3>Solicita acceso anticipado</h3>
                            <input type="text" placeholder="Nombre completo" required />
                            <input type="email" placeholder="nombre@empresa.com" required />
                            <button type="submit" class="fs-tpl-btn-primary">Enviar Solicitud</button>
                            <p id="fsLandingFormMsg" class="fs-tpl-form-ok"></p>
                          </form>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-tpl-form-wrap { padding: 26px 20px; }
                        .fs-tpl-form { max-width: 460px; margin: 0 auto; background: #151722; border: 1px solid #26293b; border-radius: 16px; padding: 20px; display: flex; flex-direction: column; gap: 10px; }
                        .fs-tpl-form h3 { margin: 0 0 4px; color: #f8fafc; }
                        .fs-tpl-form input { background: #0c0d11; border: 1px solid #2d3348; color: #f8fafc; padding: 10px 12px; border-radius: 10px; }
                        .fs-tpl-form-ok { margin: 0; color: #34d399; font-size: 0.85rem; }
                    """.trimIndent(),
                    jsSnippet = """
                        const lf = document.getElementById('fsLandingForm');
                        if (lf) {
                          lf.addEventListener('submit', (e) => {
                            e.preventDefault();
                            const m = document.getElementById('fsLandingFormMsg');
                            if (m) m.textContent = 'Solicitud registrada. Te contactaremos pronto.';
                            lf.reset();
                          });
                        }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_landing_footer",
                    type = LayoutBlockType.FOOTER,
                    title = "Footer",
                    subtitle = "Pie legal",
                    htmlSnippet = """
                        <footer class="fs-tpl-footer">
                          <span>© 2026 NovaLaunch · ForgeStudio</span>
                          <div class="fs-tpl-footer-links">
                            <a href="#features">Producto</a>
                            <a href="#metrics">Métricas</a>
                            <a href="#contact">Contacto</a>
                          </div>
                        </footer>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-tpl-footer { margin-top: 20px; padding: 20px; border-top: 1px solid #232636; display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; gap: 12px; color: #94a3b8; font-size: 0.84rem; }
                        .fs-tpl-footer-links { display: flex; gap: 14px; }
                        .fs-tpl-footer-links a { color: #cbd5e1; text-decoration: none; }
                    """.trimIndent()
                )
            )
        ),
        PageTemplate(
            id = "portfolio",
            name = "Portfolio",
            category = ProjectCategory.PORTFOLIO,
            tag = "Creativo",
            description = "Vitrina personal con presentación de perfil, proyecto visual destacado, cuadrícula de trabajos seleccionados, formulario de contacto y pie.",
            blocks = listOf(
                PredefinedLayoutElement(
                    id = "tpl_port_nav",
                    type = LayoutBlockType.NAVBAR,
                    title = "Navbar",
                    subtitle = "Autor + menú",
                    htmlSnippet = """
                        <header class="fs-port-nav">
                          <div class="fs-port-brand">Elena<span>Vega</span></div>
                          <nav class="fs-port-links">
                            <a href="#showcase">Destacado</a>
                            <a href="#works">Trabajos</a>
                            <a href="#hire" class="fs-port-cta">Hablemos</a>
                          </nav>
                        </header>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-port-nav { display: flex; justify-content: space-between; align-items: center; padding: 14px 20px; background: rgba(12, 13, 17, 0.92); border-bottom: 1px solid #232636; position: sticky; top: 0; z-index: 20; }
                        .fs-port-brand { font-weight: 800; font-size: 1.05rem; color: #f8fafc; }
                        .fs-port-brand span { color: #a78bfa; }
                        .fs-port-links { display: flex; align-items: center; gap: 14px; }
                        .fs-port-links a { color: #cbd5e1; text-decoration: none; font-size: 0.88rem; }
                        .fs-port-cta { background: #7c3aed; color: #ffffff !important; padding: 7px 14px; border-radius: 999px; font-weight: 700; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_port_hero",
                    type = LayoutBlockType.HERO,
                    title = "Hero",
                    subtitle = "Bio + Rol",
                    htmlSnippet = """
                        <section class="fs-port-hero">
                          <span class="fs-port-avail">Disponible para Q2 · Product Designer & Front-end</span>
                          <h1>Diseño interfaces claras y sistemas visuales memorables</h1>
                          <p>Especializada en aplicaciones web, sistemas de diseño y prototipos interactivos de alto impacto.</p>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-port-hero { padding: 44px 20px 26px; max-width: 820px; margin: 0 auto; }
                        .fs-port-avail { display: inline-block; padding: 5px 12px; border-radius: 999px; background: rgba(124, 58, 237, 0.18); border: 1px solid rgba(167, 139, 250, 0.35); color: #c4b5fd; font-size: 0.78rem; font-weight: 600; margin-bottom: 14px; }
                        .fs-port-hero h1 { margin: 0 0 12px; font-size: clamp(1.65rem, 4.2vw, 2.5rem); color: #f8fafc; line-height: 1.15; }
                        .fs-port-hero p { margin: 0; color: #94a3b8; max-width: 580px; line-height: 1.55; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_port_showcase",
                    type = LayoutBlockType.IMAGE,
                    title = "Showcase",
                    subtitle = "Caso principal",
                    htmlSnippet = """
                        <figure id="showcase" class="fs-port-showcase">
                          <div class="fs-port-frame" role="img" aria-label="Proyecto principal Kinetix">
                            <svg viewBox="0 0 640 240" width="100%" height="200" xmlns="http://www.w3.org/2000/svg">
                              <defs>
                                <linearGradient id="fsPortGrad" x1="0" y1="0" x2="1" y2="1">
                                  <stop offset="0%" stop-color="#1e1b4b"/>
                                  <stop offset="100%" stop-color="#0f172a"/>
                                </linearGradient>
                              </defs>
                              <rect width="640" height="240" rx="18" fill="url(#fsPortGrad)"/>
                              <circle cx="130" cy="95" r="42" fill="#ff6b2c" opacity="0.85"/>
                              <rect x="210" y="64" width="320" height="24" rx="12" fill="#e2e8f0" opacity="0.9"/>
                              <rect x="210" y="104" width="240" height="14" rx="7" fill="#94a3b8" opacity="0.65"/>
                              <rect x="210" y="140" width="128" height="32" rx="16" fill="#a78bfa"/>
                            </svg>
                          </div>
                          <figcaption>Caso Destacado: Rediseño completo de plataforma fintech Kinetix</figcaption>
                        </figure>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-port-showcase { max-width: 820px; margin: 0 auto; padding: 10px 20px 24px; }
                        .fs-port-frame { border-radius: 18px; overflow: hidden; border: 1px solid #2b2f44; background: #0f172a; }
                        .fs-port-showcase figcaption { margin-top: 8px; font-size: 0.84rem; color: #94a3b8; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_port_works",
                    type = LayoutBlockType.FEATURE_GRID,
                    title = "Proyectos",
                    subtitle = "Galería 3x",
                    htmlSnippet = """
                        <section id="works" class="fs-port-works">
                          <h2>Proyectos Seleccionados</h2>
                          <div class="fs-port-grid">
                            <article class="fs-port-card"><small>Design System</small><h3>Atlas UI Kit</h3><p>Biblioteca de 64 componentes accesibles en tokens.</p></article>
                            <article class="fs-port-card"><small>Web App</small><h3>Pulse Audio</h3><p>Editor multipista en navegador con baja latencia.</p></article>
                            <article class="fs-port-card"><small>Branding</small><h3>Solstice Lab</h3><p>Identidad digital y sitio editorial interactivo.</p></article>
                          </div>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-port-works { max-width: 820px; margin: 0 auto; padding: 12px 20px 28px; }
                        .fs-port-works h2 { margin: 0 0 14px; color: #f8fafc; font-size: 1.25rem; }
                        .fs-port-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(210px, 1fr)); gap: 12px; }
                        .fs-port-card { background: #141622; border: 1px solid #26293d; border-radius: 16px; padding: 16px; }
                        .fs-port-card small { color: #a78bfa; font-weight: 700; font-size: 0.75rem; }
                        .fs-port-card h3 { margin: 6px 0; color: #f8fafc; font-size: 1rem; }
                        .fs-port-card p { margin: 0; color: #94a3b8; font-size: 0.86rem; line-height: 1.45; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_port_contact",
                    type = LayoutBlockType.FORM,
                    title = "Contacto",
                    subtitle = "Propuestas",
                    htmlSnippet = """
                        <section id="hire" class="fs-port-contact">
                          <form class="fs-port-form" id="fsPortfolioForm">
                            <h3>¿Trabajamos juntos?</h3>
                            <input type="text" placeholder="Tu nombre o estudio" required />
                            <input type="email" placeholder="tu@correo.com" required />
                            <textarea rows="3" placeholder="Cuéntame sobre tu proyecto..."></textarea>
                            <button type="submit">Enviar Mensaje</button>
                            <p id="fsPortfolioMsg" class="fs-port-ok"></p>
                          </form>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-port-contact { padding: 12px 20px 28px; }
                        .fs-port-form { max-width: 520px; margin: 0 auto; background: #141622; border: 1px solid #26293d; border-radius: 16px; padding: 20px; display: flex; flex-direction: column; gap: 10px; }
                        .fs-port-form h3 { margin: 0 0 4px; color: #f8fafc; }
                        .fs-port-form input, .fs-port-form textarea { background: #0c0d11; border: 1px solid #2d3348; color: #f8fafc; padding: 10px 12px; border-radius: 10px; font-family: inherit; }
                        .fs-port-form button { background: #7c3aed; color: #ffffff; border: none; padding: 11px 18px; border-radius: 12px; font-weight: 700; cursor: pointer; }
                        .fs-port-ok { margin: 0; color: #34d399; font-size: 0.85rem; }
                    """.trimIndent(),
                    jsSnippet = """
                        const pf = document.getElementById('fsPortfolioForm');
                        if (pf) {
                          pf.addEventListener('submit', (e) => {
                            e.preventDefault();
                            const pm = document.getElementById('fsPortfolioMsg');
                            if (pm) pm.textContent = '¡Gracias! Responderé en menos de 24h.';
                            pf.reset();
                          });
                        }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_port_footer",
                    type = LayoutBlockType.FOOTER,
                    title = "Footer",
                    subtitle = "Redes",
                    htmlSnippet = """
                        <footer class="fs-port-footer">
                          <span>© 2026 Elena Vega Studio</span>
                          <div><a href="#showcase">Showcase</a> · <a href="#works">Proyectos</a></div>
                        </footer>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-port-footer { padding: 20px; border-top: 1px solid #232636; display: flex; justify-content: space-between; flex-wrap: wrap; gap: 10px; color: #94a3b8; font-size: 0.84rem; }
                        .fs-port-footer a { color: #cbd5e1; text-decoration: none; }
                    """.trimIndent()
                )
            )
        ),
        PageTemplate(
            id = "dashboard",
            name = "Dashboard",
            category = ProjectCategory.DASHBOARD,
            tag = "Analítica",
            description = "Panel de control operativo con barra de estado, fila de KPIs ejecutivos, campo de búsqueda rápida, tarjetas de módulos y pie.",
            blocks = listOf(
                PredefinedLayoutElement(
                    id = "tpl_dash_nav",
                    type = LayoutBlockType.NAVBAR,
                    title = "Topbar",
                    subtitle = "Workspace",
                    htmlSnippet = """
                        <header class="fs-dash-nav">
                          <div class="fs-dash-title">Metric<span>Ops</span> · Panel Ejecutivo</div>
                          <span class="fs-dash-live">● Sistema Online</span>
                        </header>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-dash-nav { display: flex; justify-content: space-between; align-items: center; padding: 14px 20px; background: #11131d; border-bottom: 1px solid #252a3a; }
                        .fs-dash-title { font-weight: 800; color: #f8fafc; font-size: 1rem; }
                        .fs-dash-title span { color: #38bdf8; }
                        .fs-dash-live { padding: 4px 10px; border-radius: 999px; background: rgba(52, 211, 153, 0.14); color: #34d399; font-size: 0.78rem; font-weight: 700; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_dash_kpis",
                    type = LayoutBlockType.KPI_ROW,
                    title = "KPIs",
                    subtitle = "4 Indicadores",
                    htmlSnippet = """
                        <section class="fs-dash-kpis">
                          <div class="fs-dash-kpi"><span>Ingresos MRR</span><strong>$48.2K</strong><small class="up">+14.2%</small></div>
                          <div class="fs-dash-kpi"><span>Usuarios Activos</span><strong>9,840</strong><small class="up">+8.6%</small></div>
                          <div class="fs-dash-kpi"><span>Retención 30d</span><strong>94.1%</strong><small class="up">+1.9%</small></div>
                          <div class="fs-dash-kpi"><span>Latencia API</span><strong>42ms</strong><small class="ok">Óptimo</small></div>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-dash-kpis { display: grid; grid-template-columns: repeat(auto-fit, minmax(150px, 1fr)); gap: 12px; padding: 20px; max-width: 1040px; margin: 0 auto; }
                        .fs-dash-kpi { background: #151824; border: 1px solid #272c3f; border-radius: 14px; padding: 16px; display: flex; flex-direction: column; gap: 4px; }
                        .fs-dash-kpi span { color: #94a3b8; font-size: 0.8rem; }
                        .fs-dash-kpi strong { color: #f8fafc; font-size: 1.45rem; }
                        .fs-dash-kpi small.up, .fs-dash-kpi small.ok { color: #34d399; font-weight: 700; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_dash_filter",
                    type = LayoutBlockType.TEXT_FIELD,
                    title = "Buscador",
                    subtitle = "Filtro rápido",
                    htmlSnippet = """
                        <section class="fs-dash-filter">
                          <label for="fsDashSearch">Filtrar módulos o eventos</label>
                          <input id="fsDashSearch" type="search" placeholder="Buscar por servicio, región o alerta..." />
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-dash-filter { max-width: 1040px; margin: 0 auto; padding: 0 20px 14px; display: flex; flex-direction: column; gap: 6px; }
                        .fs-dash-filter label { color: #cbd5e1; font-size: 0.82rem; font-weight: 600; }
                        .fs-dash-filter input { background: #111420; border: 1px solid #2d3448; border-radius: 12px; color: #f8fafc; padding: 11px 14px; font-size: 0.92rem; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_dash_modules",
                    type = LayoutBlockType.FEATURE_GRID,
                    title = "Módulos",
                    subtitle = "Resumen operativo",
                    htmlSnippet = """
                        <section class="fs-dash-modules">
                          <article class="fs-dash-panel"><h3>Tráfico por Canal</h3><p>Orgánico 54% · Directo 28% · Referidos 18%</p></article>
                          <article class="fs-dash-panel"><h3>Despliegues Recientes</h3><p>v4.8.2 completado sin incidencias hace 12 min.</p></article>
                          <article class="fs-dash-panel"><h3>Cola de Tareas</h3><p>128 jobs procesados · 0 errores críticos.</p></article>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-dash-modules { max-width: 1040px; margin: 0 auto; padding: 6px 20px 26px; display: grid; grid-template-columns: repeat(auto-fit, minmax(220px, 1fr)); gap: 12px; }
                        .fs-dash-panel { background: #151824; border: 1px solid #272c3f; border-radius: 16px; padding: 18px; }
                        .fs-dash-panel h3 { margin: 0 0 6px; color: #f8fafc; font-size: 0.98rem; }
                        .fs-dash-panel p { margin: 0; color: #94a3b8; font-size: 0.86rem; line-height: 1.45; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_dash_footer",
                    type = LayoutBlockType.FOOTER,
                    title = "Footer",
                    subtitle = "Estado",
                    htmlSnippet = """
                        <footer class="fs-dash-footer">
                          <span>MetricOps Workspace · Actualizado en tiempo real</span>
                          <span>Región: EU-West</span>
                        </footer>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-dash-footer { padding: 18px 20px; border-top: 1px solid #232636; display: flex; justify-content: space-between; flex-wrap: wrap; gap: 10px; color: #94a3b8; font-size: 0.82rem; }
                    """.trimIndent()
                )
            )
        ),
        PageTemplate(
            id = "saas_webapp",
            name = "SaaS Web App",
            category = ProjectCategory.WEB_APP,
            tag = "Producto",
            description = "Estructura para aplicación web SaaS con barra de navegación, Hero interactivo, flujo en 3 pasos, botón de acción destacado y footer.",
            blocks = listOf(
                PredefinedLayoutElement(
                    id = "tpl_saas_nav",
                    type = LayoutBlockType.NAVBAR,
                    title = "Navbar",
                    subtitle = "App Shell",
                    htmlSnippet = """
                        <header class="fs-saas-nav">
                          <div class="fs-saas-logo">Flow<span>Desk</span></div>
                          <nav class="fs-saas-links">
                            <a href="#workflow">Flujo</a>
                            <a href="#start" class="fs-saas-pill">Abrir App</a>
                          </nav>
                        </header>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-saas-nav { display: flex; justify-content: space-between; align-items: center; padding: 14px 20px; background: #10131e; border-bottom: 1px solid #24293d; }
                        .fs-saas-logo { font-weight: 800; color: #f8fafc; font-size: 1.05rem; }
                        .fs-saas-logo span { color: #38bdf8; }
                        .fs-saas-links { display: flex; align-items: center; gap: 14px; }
                        .fs-saas-links a { color: #cbd5e1; text-decoration: none; font-size: 0.88rem; }
                        .fs-saas-pill { background: #0284c7; color: #ffffff !important; padding: 7px 14px; border-radius: 10px; font-weight: 700; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_saas_hero",
                    type = LayoutBlockType.HERO,
                    title = "Hero",
                    subtitle = "Propuesta SaaS",
                    htmlSnippet = """
                        <section class="fs-saas-hero">
                          <h1>Automatiza tus flujos de equipo en un solo espacio</h1>
                          <p>Centraliza tareas, revisiones y despliegues con tableros colaborativos instantáneos.</p>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-saas-hero { text-align: center; padding: 44px 20px 26px; background: radial-gradient(circle at top, rgba(56, 189, 248, 0.16), transparent 60%); }
                        .fs-saas-hero h1 { margin: 0 auto 12px; max-width: 640px; color: #f8fafc; font-size: clamp(1.6rem, 4vw, 2.4rem); }
                        .fs-saas-hero p { margin: 0 auto; max-width: 520px; color: #94a3b8; line-height: 1.5; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_saas_steps",
                    type = LayoutBlockType.FEATURE_GRID,
                    title = "Flujo 3x",
                    subtitle = "Pasos clave",
                    htmlSnippet = """
                        <section id="workflow" class="fs-saas-grid">
                          <article class="fs-saas-card"><span>01</span><h3>Conecta tu repo</h3><p>Sincroniza ramas y pull requests en segundos.</p></article>
                          <article class="fs-saas-card"><span>02</span><h3>Orquesta tareas</h3><p>Asigna responsables y prioridades visuales.</p></article>
                          <article class="fs-saas-card"><span>03</span><h3>Publica seguro</h3><p>Valida calidad antes de cada lanzamiento.</p></article>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-saas-grid { max-width: 960px; margin: 0 auto; padding: 18px 20px; display: grid; grid-template-columns: repeat(auto-fit, minmax(210px, 1fr)); gap: 12px; }
                        .fs-saas-card { background: #141724; border: 1px solid #262b3f; border-radius: 16px; padding: 18px; }
                        .fs-saas-card span { color: #38bdf8; font-weight: 800; font-size: 0.82rem; }
                        .fs-saas-card h3 { margin: 6px 0; color: #f8fafc; font-size: 1rem; }
                        .fs-saas-card p { margin: 0; color: #94a3b8; font-size: 0.86rem; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_saas_cta",
                    type = LayoutBlockType.CTA_BANNER,
                    title = "Banner CTA",
                    subtitle = "Conversión",
                    htmlSnippet = """
                        <section id="start" class="fs-saas-cta">
                          <div>
                            <h3>Listo para acelerar tu equipo</h3>
                            <p>Comienza con 14 días gratuitos sin tarjeta.</p>
                          </div>
                          <button type="button" onclick="this.textContent='¡Espacio creado!'">Crear Espacio</button>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-saas-cta { max-width: 920px; margin: 14px auto; padding: 20px; border-radius: 18px; background: linear-gradient(135deg, #172554, #1e1b4b); border: 1px solid #312e81; display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; gap: 14px; }
                        .fs-saas-cta h3 { margin: 0 0 4px; color: #f8fafc; }
                        .fs-saas-cta p { margin: 0; color: #cbd5e1; font-size: 0.88rem; }
                        .fs-saas-cta button { background: #ff6b2c; color: #ffffff; border: none; border-radius: 12px; padding: 11px 18px; font-weight: 700; cursor: pointer; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_saas_footer",
                    type = LayoutBlockType.FOOTER,
                    title = "Footer",
                    subtitle = "Pie de app",
                    htmlSnippet = """
                        <footer class="fs-saas-footer">
                          <span>© 2026 FlowDesk SaaS</span>
                          <span>Documentación · Estado · Seguridad</span>
                        </footer>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-saas-footer { margin-top: 18px; padding: 18px 20px; border-top: 1px solid #232636; display: flex; justify-content: space-between; flex-wrap: wrap; gap: 10px; color: #94a3b8; font-size: 0.82rem; }
                    """.trimIndent()
                )
            )
        ),
        PageTemplate(
            id = "ecommerce_store",
            name = "Tienda Web",
            category = ProjectCategory.ECOMMERCE,
            tag = "Catálogo",
            description = "Escaparate e-commerce con cabecera de tienda, colección principal, cuadrícula de productos con precios, newsletter y footer.",
            blocks = listOf(
                PredefinedLayoutElement(
                    id = "tpl_shop_nav",
                    type = LayoutBlockType.NAVBAR,
                    title = "Navbar",
                    subtitle = "Tienda + carrito",
                    htmlSnippet = """
                        <header class="fs-shop-nav">
                          <div class="fs-shop-brand">Kuro<span>Supply</span></div>
                          <div class="fs-shop-cart">Carrito (2)</div>
                        </header>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-shop-nav { display: flex; justify-content: space-between; align-items: center; padding: 14px 20px; background: #10121a; border-bottom: 1px solid #252838; }
                        .fs-shop-brand { font-weight: 800; color: #f8fafc; font-size: 1.08rem; }
                        .fs-shop-brand span { color: #ff6b2c; }
                        .fs-shop-cart { background: rgba(255, 107, 44, 0.16); border: 1px solid rgba(255, 107, 44, 0.4); color: #ff8c5a; padding: 6px 12px; border-radius: 999px; font-size: 0.82rem; font-weight: 700; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_shop_hero",
                    type = LayoutBlockType.HERO,
                    title = "Colección",
                    subtitle = "Banner temporada",
                    htmlSnippet = """
                        <section class="fs-shop-hero">
                          <span>Nueva Colección</span>
                          <h1>Equipamiento minimalista para tu escritorio diario</h1>
                          <p>Materiales durables, envío en 24h y garantía extendida.</p>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-shop-hero { padding: 40px 20px 24px; text-align: center; background: radial-gradient(circle at top, rgba(255, 107, 44, 0.16), transparent 60%); }
                        .fs-shop-hero span { color: #ffb347; font-size: 0.8rem; font-weight: 700; text-transform: uppercase; letter-spacing: 0.08em; }
                        .fs-shop-hero h1 { margin: 8px auto 10px; max-width: 600px; color: #f8fafc; font-size: clamp(1.5rem, 4vw, 2.2rem); }
                        .fs-shop-hero p { margin: 0 auto; color: #94a3b8; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_shop_products",
                    type = LayoutBlockType.FEATURE_GRID,
                    title = "Productos",
                    subtitle = "Catálogo 3x",
                    htmlSnippet = """
                        <section class="fs-shop-grid">
                          <article class="fs-shop-item"><h3>Teclado Mecánico 75%</h3><p>Aluminio anodizado · Switches lineales</p><strong>$129</strong></article>
                          <article class="fs-shop-item"><h3>Lámpara Barra LED</h3><p>Regulación cálida/fría sin reflejos</p><strong>$59</strong></article>
                          <article class="fs-shop-item"><h3>Base Carga Mag</h3><p>Carga rápida doble 15W</p><strong>$49</strong></article>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-shop-grid { max-width: 980px; margin: 0 auto; padding: 16px 20px; display: grid; grid-template-columns: repeat(auto-fit, minmax(210px, 1fr)); gap: 14px; }
                        .fs-shop-item { background: #151722; border: 1px solid #26293b; border-radius: 16px; padding: 18px; display: flex; flex-direction: column; gap: 6px; }
                        .fs-shop-item h3 { margin: 0; color: #f8fafc; font-size: 1rem; }
                        .fs-shop-item p { margin: 0; color: #94a3b8; font-size: 0.86rem; }
                        .fs-shop-item strong { margin-top: 6px; color: #ff8c5a; font-size: 1.15rem; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_shop_newsletter",
                    type = LayoutBlockType.FORM,
                    title = "Newsletter",
                    subtitle = "Suscripción",
                    htmlSnippet = """
                        <section class="fs-shop-news">
                          <form class="fs-shop-form" onsubmit="event.preventDefault(); this.querySelector('button').textContent='Suscrito ✓';">
                            <h3>10% de descuento en tu primer pedido</h3>
                            <div class="fs-shop-row">
                              <input type="email" placeholder="tu@correo.com" required />
                              <button type="submit">Unirme</button>
                            </div>
                          </form>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-shop-news { padding: 18px 20px 26px; }
                        .fs-shop-form { max-width: 520px; margin: 0 auto; background: #151722; border: 1px solid #26293b; border-radius: 16px; padding: 18px; }
                        .fs-shop-form h3 { margin: 0 0 10px; color: #f8fafc; font-size: 1rem; }
                        .fs-shop-row { display: flex; gap: 8px; flex-wrap: wrap; }
                        .fs-shop-row input { flex: 1; min-width: 180px; background: #0c0d11; border: 1px solid #2d3348; color: #f8fafc; padding: 10px 12px; border-radius: 10px; }
                        .fs-shop-row button { background: #ff6b2c; color: #ffffff; border: none; border-radius: 10px; padding: 10px 16px; font-weight: 700; cursor: pointer; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_shop_footer",
                    type = LayoutBlockType.FOOTER,
                    title = "Footer",
                    subtitle = "Envíos",
                    htmlSnippet = """
                        <footer class="fs-shop-footer">
                          <span>© 2026 KuroSupply</span>
                          <span>Envíos · Devoluciones · Garantía</span>
                        </footer>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-shop-footer { padding: 18px 20px; border-top: 1px solid #232636; display: flex; justify-content: space-between; flex-wrap: wrap; gap: 10px; color: #94a3b8; font-size: 0.82rem; }
                    """.trimIndent()
                )
            )
        ),
        PageTemplate(
            id = "apk_mobile_app",
            name = "App Móvil APK",
            category = ProjectCategory.WEB_APP,
            tag = "APK / Móvil",
            description = "Pantalla principal estilo app Android/APK con cabecera de perfil con avatar, tipografía de bienvenida, tarjetas de acción rápida y barra inferior fija.",
            blocks = listOf(
                PredefinedLayoutElement(
                    id = "tpl_apk_header",
                    type = LayoutBlockType.AVATAR,
                    title = "Perfil & Saludo",
                    subtitle = "Top móvil",
                    htmlSnippet = """
                        <header class="fs-apk-top">
                          <div class="fs-apk-user">
                            <div class="fs-apk-avatar">MC<span class="fs-apk-dot"></span></div>
                            <div><small>Bienvenido de nuevo</small><strong>Mateo Cruz</strong></div>
                          </div>
                          <span class="fs-apk-pill">PRO</span>
                        </header>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-apk-top { display: flex; justify-content: space-between; align-items: center; padding: 16px; background: #11131d; border-bottom: 1px solid #252a3a; }
                        .fs-apk-user { display: flex; align-items: center; gap: 12px; }
                        .fs-apk-avatar { width: 42px; height: 42px; border-radius: 50%; background: linear-gradient(135deg, #ff6b2c, #8b5cf6); color: #ffffff; font-weight: 800; display: grid; place-items: center; position: relative; }
                        .fs-apk-dot { width: 10px; height: 10px; border-radius: 50%; background: #34d399; border: 2px solid #11131d; position: absolute; right: 0; bottom: 0; }
                        .fs-apk-user small { display: block; color: #94a3b8; font-size: 0.76rem; }
                        .fs-apk-user strong { color: #f8fafc; font-size: 0.98rem; }
                        .fs-apk-pill { padding: 5px 10px; border-radius: 999px; background: rgba(255, 107, 44, 0.16); color: #ff8c5a; font-size: 0.75rem; font-weight: 800; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_apk_typo",
                    type = LayoutBlockType.TYPOGRAPHY,
                    title = "Resumen",
                    subtitle = "Balance diario",
                    htmlSnippet = """
                        <section class="fs-apk-summary">
                          <span class="fs-apk-kicker">Resumen de actividad</span>
                          <h2>Tienes 4 tareas listas para hoy</h2>
                          <p>Sincronización en tiempo real activa con tu dispositivo móvil.</p>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-apk-summary { padding: 20px 16px 12px; }
                        .fs-apk-kicker { color: #38bdf8; font-size: 0.76rem; font-weight: 700; text-transform: uppercase; letter-spacing: 0.08em; }
                        .fs-apk-summary h2 { margin: 6px 0; color: #f8fafc; font-size: 1.45rem; line-height: 1.2; }
                        .fs-apk-summary p { margin: 0; color: #94a3b8; font-size: 0.88rem; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_apk_cards",
                    type = LayoutBlockType.FEATURE_GRID,
                    title = "Accesos APK",
                    subtitle = "Tarjetas táctiles",
                    htmlSnippet = """
                        <section class="fs-apk-cards">
                          <article class="fs-apk-card"><strong>Escanear QR</strong><span>Cámara instantánea</span></article>
                          <article class="fs-apk-card"><strong>Transferir</strong><span>Envío rápido P2P</span></article>
                          <article class="fs-apk-card"><strong>Notificaciones</strong><span>3 alertas nuevas</span></article>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-apk-cards { display: grid; grid-template-columns: repeat(auto-fit, minmax(140px, 1fr)); gap: 10px; padding: 10px 16px 22px; }
                        .fs-apk-card { background: #161925; border: 1px solid #282d42; border-radius: 18px; padding: 16px; display: flex; flex-direction: column; gap: 4px; }
                        .fs-apk-card strong { color: #f8fafc; font-size: 0.95rem; }
                        .fs-apk-card span { color: #94a3b8; font-size: 0.8rem; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_apk_bottom",
                    type = LayoutBlockType.BOTTOM_BAR,
                    title = "Bottom Bar",
                    subtitle = "Navegación M3",
                    htmlSnippet = """
                        <nav class="fs-apk-bottom" aria-label="Navegación móvil">
                          <button type="button" class="active">Inicio</button>
                          <button type="button">Explorar</button>
                          <button type="button">Actividad</button>
                          <button type="button">Perfil</button>
                        </nav>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-apk-bottom { display: grid; grid-template-columns: repeat(4, 1fr); gap: 6px; padding: 10px 12px; background: #141724; border-top: 1px solid #262b3f; border-radius: 18px 18px 0 0; }
                        .fs-apk-bottom button { background: transparent; border: none; color: #94a3b8; font-weight: 600; font-size: 0.8rem; padding: 10px 6px; border-radius: 12px; cursor: pointer; }
                        .fs-apk-bottom button.active { background: rgba(255, 107, 44, 0.18); color: #ff8c5a; font-weight: 800; }
                    """.trimIndent()
                )
            )
        ),
        PageTemplate(
            id = "auth_onboarding_apk",
            name = "Acceso & Login APK",
            category = ProjectCategory.WEB_APP,
            tag = "Auth Móvil",
            description = "Flujo completo de autenticación para web y app Android con cabecera tipográfica, tarjeta de inicio de sesión, botones de acceso rápido y pie legal.",
            blocks = listOf(
                PredefinedLayoutElement(
                    id = "tpl_auth_typo",
                    type = LayoutBlockType.TYPOGRAPHY,
                    title = "Cabecera Auth",
                    subtitle = "Marca + subtítulo",
                    htmlSnippet = """
                        <section class="fs-auth-head">
                          <span class="fs-auth-chip">Acceso Seguro</span>
                          <h1>Inicia sesión en tu espacio Forge</h1>
                          <p>Sincroniza tus proyectos web y móviles en cualquier dispositivo.</p>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-auth-head { text-align: center; padding: 34px 20px 14px; }
                        .fs-auth-chip { display: inline-block; padding: 5px 12px; border-radius: 999px; background: rgba(139, 92, 246, 0.16); color: #c4b5fd; font-size: 0.76rem; font-weight: 700; }
                        .fs-auth-head h1 { margin: 12px auto 8px; max-width: 480px; color: #f8fafc; font-size: 1.65rem; }
                        .fs-auth-head p { margin: 0 auto; max-width: 420px; color: #94a3b8; font-size: 0.9rem; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_auth_login",
                    type = LayoutBlockType.LOGIN,
                    title = "Formulario Login",
                    subtitle = "Email + clave",
                    htmlSnippet = """
                        <section class="fs-auth-wrap">
                          <form class="fs-auth-card" id="fsAuthTemplateForm">
                            <label>Correo electrónico</label>
                            <input type="email" placeholder="nombre@estudio.com" required />
                            <label>Contraseña</label>
                            <input type="password" placeholder="••••••••" required />
                            <button type="submit">Entrar Ahora</button>
                            <p id="fsAuthTemplateMsg" class="fs-auth-msg"></p>
                          </form>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-auth-wrap { padding: 10px 20px 18px; }
                        .fs-auth-card { max-width: 400px; margin: 0 auto; background: #151824; border: 1px solid #272c40; border-radius: 20px; padding: 20px; display: flex; flex-direction: column; gap: 10px; }
                        .fs-auth-card label { color: #cbd5e1; font-size: 0.82rem; font-weight: 600; }
                        .fs-auth-card input { background: #0c0d11; border: 1px solid #2d3448; color: #f8fafc; padding: 11px 12px; border-radius: 12px; }
                        .fs-auth-card button { margin-top: 6px; background: #ff6b2c; color: #ffffff; border: none; border-radius: 12px; padding: 12px; font-weight: 700; cursor: pointer; }
                        .fs-auth-msg { margin: 0; color: #34d399; font-size: 0.84rem; }
                    """.trimIndent(),
                    jsSnippet = """
                        const af = document.getElementById('fsAuthTemplateForm');
                        if (af) {
                          af.addEventListener('submit', (e) => {
                            e.preventDefault();
                            const msg = document.getElementById('fsAuthTemplateMsg');
                            if (msg) msg.textContent = 'Sesión iniciada correctamente ✓';
                          });
                        }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_auth_buttons",
                    type = LayoutBlockType.BUTTON,
                    title = "Botones OAuth",
                    subtitle = "Proveedores",
                    htmlSnippet = """
                        <section class="fs-auth-social">
                          <button type="button" class="fs-social-btn">Continuar con Google</button>
                          <button type="button" class="fs-social-btn">Continuar con GitHub</button>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-auth-social { max-width: 400px; margin: 0 auto; padding: 0 20px 26px; display: flex; flex-direction: column; gap: 8px; }
                        .fs-social-btn { width: 100%; background: #181b28; border: 1px solid #2c3146; color: #f8fafc; padding: 11px 14px; border-radius: 12px; font-weight: 600; cursor: pointer; }
                    """.trimIndent()
                )
            )
        ),
        PageTemplate(
            id = "social_community_app",
            name = "Comunidad & Feed",
            category = ProjectCategory.BLOG,
            tag = "Social / APK",
            description = "Feed social híbrido Web y APK con barra superior, fila de avatares activos, tarjetas de publicaciones y barra de navegación inferior.",
            blocks = listOf(
                PredefinedLayoutElement(
                    id = "tpl_soc_nav",
                    type = LayoutBlockType.NAVBAR,
                    title = "Navbar",
                    subtitle = "Feed Social",
                    htmlSnippet = """
                        <header class="fs-soc-nav">
                          <strong>Pulse<span>Feed</span></strong>
                          <span class="fs-soc-badge">En vivo</span>
                        </header>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-soc-nav { display: flex; justify-content: space-between; align-items: center; padding: 14px 18px; background: #11131d; border-bottom: 1px solid #252a3a; }
                        .fs-soc-nav strong { color: #f8fafc; font-size: 1.05rem; }
                        .fs-soc-nav strong span { color: #ff6b2c; }
                        .fs-soc-badge { padding: 4px 10px; border-radius: 999px; background: rgba(52, 211, 153, 0.16); color: #34d399; font-size: 0.76rem; font-weight: 700; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_soc_avatars",
                    type = LayoutBlockType.AVATAR,
                    title = "Avatares Activos",
                    subtitle = "Historias",
                    htmlSnippet = """
                        <section class="fs-soc-stories">
                          <div class="fs-story"><span class="ring">AL</span><small>Ana</small></div>
                          <div class="fs-story"><span class="ring">DR</span><small>Diego</small></div>
                          <div class="fs-story"><span class="ring">LM</span><small>Lucía</small></div>
                          <div class="fs-story"><span class="ring">KT</span><small>Ken</small></div>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-soc-stories { display: flex; gap: 14px; padding: 14px 18px; overflow-x: auto; }
                        .fs-story { display: flex; flex-direction: column; align-items: center; gap: 5px; }
                        .fs-story .ring { width: 48px; height: 48px; border-radius: 50%; background: #1a1e2e; border: 2px solid #ff6b2c; color: #f8fafc; font-weight: 800; display: grid; place-items: center; font-size: 0.82rem; }
                        .fs-story small { color: #cbd5e1; font-size: 0.75rem; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_soc_feed",
                    type = LayoutBlockType.CARD,
                    title = "Publicaciones",
                    subtitle = "Tarjetas Feed",
                    htmlSnippet = """
                        <section class="fs-soc-feed">
                          <article class="fs-soc-post">
                            <h3>Nuevo sistema de tokens para APK y Web</h3>
                            <p>Publicamos nuestra guía de tipografía fluida y barras de navegación accesibles.</p>
                          </article>
                          <article class="fs-soc-post">
                            <h3>Checklist de rendimiento 60fps</h3>
                            <p>Cómo mantener animaciones suaves en pantallas móviles y navegadores modernos.</p>
                          </article>
                        </section>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-soc-feed { display: flex; flex-direction: column; gap: 12px; padding: 6px 18px 20px; }
                        .fs-soc-post { background: #151824; border: 1px solid #262b3f; border-radius: 18px; padding: 16px; }
                        .fs-soc-post h3 { margin: 0 0 6px; color: #f8fafc; font-size: 1rem; }
                        .fs-soc-post p { margin: 0; color: #94a3b8; font-size: 0.86rem; line-height: 1.45; }
                    """.trimIndent()
                ),
                PredefinedLayoutElement(
                    id = "tpl_soc_bottom",
                    type = LayoutBlockType.BOTTOM_BAR,
                    title = "Barra Inferior",
                    subtitle = "Tabs Feed",
                    htmlSnippet = """
                        <nav class="fs-soc-bottom">
                          <button type="button" class="active">Feed</button>
                          <button type="button">Buscar</button>
                          <button type="button">Crear</button>
                          <button type="button">Perfil</button>
                        </nav>
                    """.trimIndent(),
                    cssSnippet = """
                        .fs-soc-bottom { display: grid; grid-template-columns: repeat(4, 1fr); gap: 6px; padding: 10px 12px; background: #141724; border-top: 1px solid #262b3f; }
                        .fs-soc-bottom button { background: transparent; border: none; color: #94a3b8; font-size: 0.8rem; font-weight: 600; padding: 9px 4px; border-radius: 10px; }
                        .fs-soc-bottom button.active { background: rgba(56, 189, 248, 0.16); color: #38bdf8; font-weight: 800; }
                    """.trimIndent()
                )
            )
        )
    )
}
