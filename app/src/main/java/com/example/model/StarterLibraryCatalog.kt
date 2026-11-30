package com.example.model

object StarterLibraryCatalog {
    val starterComponents: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "starter_nav_glass",
            name = "Navbar Glassmorphism Responsiva",
            category = LibraryCategory.NAVIGATION.name,
            description = "Barra de navegación fija con efecto cristal, menú hamburguesa móvil y botón CTA.",
            htmlSnippet = """
                <header class="fs-navbar">
                  <div class="fs-nav-brand">Nexus<span>Lab</span></div>
                  <button class="fs-nav-toggle" id="fsNavToggle" aria-label="Abrir menú">☰</button>
                  <nav class="fs-nav-links" id="fsNavLinks">
                    <a href="#features">Funciones</a>
                    <a href="#pricing">Planes</a>
                    <a href="#contact" class="fs-nav-cta">Empezar</a>
                  </nav>
                </header>
            """.trimIndent(),
            cssSnippet = """
                .fs-navbar {
                  position: sticky; top: 0; z-index: 50;
                  display: flex; align-items: center; justify-content: space-between;
                  padding: 14px 20px; background: rgba(15, 23, 42, 0.78);
                  backdrop-filter: blur(14px); border-bottom: 1px solid rgba(148, 163, 184, 0.16);
                }
                .fs-nav-brand { font-weight: 700; font-size: 1.15rem; color: #f8fafc; }
                .fs-nav-brand span { color: #38bdf8; }
                .fs-nav-toggle { display: none; background: none; border: 1px solid #334155; color: #f8fafc; padding: 6px 10px; border-radius: 8px; }
                .fs-nav-links { display: flex; align-items: center; gap: 18px; }
                .fs-nav-links a { color: #cbd5e1; text-decoration: none; font-size: 0.95rem; }
                .fs-nav-cta { background: #38bdf8; color: #082f49 !important; padding: 8px 14px; border-radius: 8px; font-weight: 600; }
                @media (max-width: 640px) {
                  .fs-nav-toggle { display: block; }
                  .fs-nav-links { display: none; position: absolute; top: 100%; left: 0; right: 0; flex-direction: column; padding: 16px; background: #0f172a; }
                  .fs-nav-links.open { display: flex; }
                }
            """.trimIndent(),
            jsSnippet = """
                const toggle = document.getElementById('fsNavToggle');
                const links = document.getElementById('fsNavLinks');
                if (toggle && links) {
                  toggle.addEventListener('click', () => links.classList.toggle('open'));
                }
            """.trimIndent(),
            starterTemplate = true
        ),
        LibraryComponent(
            id = "starter_hero_saas",
            name = "Hero SaaS con Brillo Gradiente",
            category = LibraryCategory.HERO.name,
            description = "Sección principal de alto impacto con insignia superior, titular degradado y doble botón.",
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
            """.trimIndent(),
            jsSnippet = "",
            starterTemplate = true
        ),
        LibraryComponent(
            id = "starter_kpi_dashboard",
            name = "Panel KPIs + Filtro en Vivo",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tarjetas métricas responsivas con actualización simulada y cambio de período.",
            htmlSnippet = """
                <section class="fs-kpi-wrap">
                  <div class="fs-kpi-header">
                    <h2>Métricas en Tiempo Real</h2>
                    <select id="fsPeriodSelect" aria-label="Período">
                      <option value="7d">Últimos 7 días</option>
                      <option value="30d">Últimos 30 días</option>
                    </select>
                  </div>
                  <div class="fs-kpi-grid">
                    <article class="fs-kpi-card"><span>Usuarios Activos</span><strong id="kpiUsers">12,480</strong><small>+18.4%</small></article>
                    <article class="fs-kpi-card"><span>Ingresos MRR</span><strong id="kpiRevenue">$48,920</strong><small>+24.1%</small></article>
                    <article class="fs-kpi-card"><span>Conversión</span><strong id="kpiConv">4.8%</strong><small>+0.9%</small></article>
                  </div>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-kpi-wrap { padding: 24px 20px; color: #f8fafc; }
                .fs-kpi-header { display: flex; justify-content: space-between; align-items: center; gap: 12px; margin-bottom: 16px; flex-wrap: wrap; }
                .fs-kpi-header select { background: #1e293b; color: #f8fafc; border: 1px solid #334155; padding: 8px 12px; border-radius: 8px; }
                .fs-kpi-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(170px, 1fr)); gap: 14px; }
                .fs-kpi-card { background: #111827; border: 1px solid #1f2937; border-radius: 14px; padding: 16px; display: flex; flex-direction: column; gap: 6px; }
                .fs-kpi-card span { color: #94a3b8; font-size: 0.85rem; }
                .fs-kpi-card strong { font-size: 1.5rem; color: #f8fafc; }
                .fs-kpi-card small { color: #34d399; font-weight: 600; }
            """.trimIndent(),
            jsSnippet = """
                const periodSelect = document.getElementById('fsPeriodSelect');
                if (periodSelect) {
                  periodSelect.addEventListener('change', (e) => {
                    const is30 = e.target.value === '30d';
                    document.getElementById('kpiUsers').textContent = is30 ? '49,310' : '12,480';
                    document.getElementById('kpiRevenue').textContent = is30 ? '$192,400' : '$48,920';
                    document.getElementById('kpiConv').textContent = is30 ? '5.4%' : '4.8%';
                  });
                }
            """.trimIndent(),
            starterTemplate = true
        ),
        LibraryComponent(
            id = "starter_contact_form",
            name = "Formulario Validado con Feedback",
            category = LibraryCategory.FORMS.name,
            description = "Formulario accesible con validación en cliente y mensaje de confirmación instantáneo.",
            htmlSnippet = """
                <form class="fs-form" id="fsLeadForm">
                  <h3>Solicita una demostración</h3>
                  <label>Nombre completo<input type="text" id="fsName" required placeholder="Ej. Sofía Ramírez" /></label>
                  <label>Correo electrónico<input type="email" id="fsEmail" required placeholder="sofia@empresa.com" /></label>
                  <label>Mensaje<textarea id="fsMsg" rows="3" placeholder="Cuéntanos sobre tu proyecto"></textarea></label>
                  <button type="submit">Enviar Solicitud</button>
                  <p class="fs-form-status" id="fsFormStatus" aria-live="polite"></p>
                </form>
            """.trimIndent(),
            cssSnippet = """
                .fs-form { max-width: 480px; margin: 24px auto; background: #111827; border: 1px solid #1f2937; padding: 22px; border-radius: 14px; color: #f8fafc; display: flex; flex-direction: column; gap: 14px; }
                .fs-form label { display: flex; flex-direction: column; gap: 6px; font-size: 0.9rem; color: #cbd5e1; }
                .fs-form input, .fs-form textarea { background: #0b0f17; border: 1px solid #334155; color: #f8fafc; padding: 10px 12px; border-radius: 8px; font-family: inherit; }
                .fs-form button { background: #a78bfa; color: #0b0f17; border: none; padding: 12px; border-radius: 10px; font-weight: 700; cursor: pointer; }
                .fs-form-status { min-height: 20px; font-size: 0.85rem; color: #34d399; margin: 0; }
            """.trimIndent(),
            jsSnippet = """
                const form = document.getElementById('fsLeadForm');
                if (form) {
                  form.addEventListener('submit', (e) => {
                    e.preventDefault();
                    const name = document.getElementById('fsName').value.trim();
                    document.getElementById('fsFormStatus').textContent = '¡Gracias ' + name + '! Tu solicitud fue registrada.';
                    form.reset();
                  });
                }
            """.trimIndent(),
            starterTemplate = true
        ),
        LibraryComponent(
            id = "starter_pricing_grid",
            name = "Tabla de Precios con Toggle Mensual/Anual",
            category = LibraryCategory.LAYOUT.name,
            description = "Tarjetas comparativas de suscripción con selector dinámico de facturación.",
            htmlSnippet = """
                <section class="fs-pricing">
                  <div class="fs-pricing-toggle">
                    <span>Mensual</span>
                    <input type="checkbox" id="fsAnnualToggle" aria-label="Facturación anual" />
                    <span>Anual (-20%)</span>
                  </div>
                  <div class="fs-pricing-grid">
                    <div class="fs-plan"><h4>Starter</h4><p class="fs-price" data-month="$19" data-year="$15">$19</p><ul><li>3 Proyectos activos</li><li>Exportación HTML</li></ul></div>
                    <div class="fs-plan featured"><h4>Pro Studio</h4><p class="fs-price" data-month="$49" data-year="$39">$49</p><ul><li>Proyectos ilimitados</li><li>Equipo de 4 Agentes</li></ul></div>
                  </div>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-pricing { padding: 32px 20px; color: #f8fafc; }
                .fs-pricing-toggle { display: flex; justify-content: center; align-items: center; gap: 10px; margin-bottom: 22px; color: #cbd5e1; }
                .fs-pricing-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(220px, 1fr)); gap: 16px; max-width: 720px; margin: 0 auto; }
                .fs-plan { background: #111827; border: 1px solid #1f2937; border-radius: 16px; padding: 22px; }
                .fs-plan.featured { border-color: #38bdf8; box-shadow: 0 0 24px rgba(56,189,248,0.14); }
                .fs-price { font-size: 2rem; font-weight: 800; color: #38bdf8; margin: 8px 0 14px; }
                .fs-plan ul { list-style: none; padding: 0; margin: 0; display: grid; gap: 8px; color: #94a3b8; }
            """.trimIndent(),
            jsSnippet = """
                const annualToggle = document.getElementById('fsAnnualToggle');
                if (annualToggle) {
                  annualToggle.addEventListener('change', (e) => {
                    document.querySelectorAll('.fs-price').forEach((el) => {
                      el.textContent = e.target.checked ? el.dataset.year : el.dataset.month;
                    });
                  });
                }
            """.trimIndent(),
            starterTemplate = true
        ),
        LibraryComponent(
            id = "starter_toast_widget",
            name = "Sistema de Notificaciones Toast JS",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Utilidad JavaScript reutilizable para mostrar alertas flotantes elegantes sin librerías.",
            htmlSnippet = """
                <div class="fs-toast-demo">
                  <button id="fsTriggerToast" class="fs-btn-primary">Probar Notificación</button>
                  <div id="fsToastContainer" class="fs-toast-container" aria-live="polite"></div>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-toast-demo { padding: 20px; text-align: center; }
                .fs-toast-container { position: fixed; bottom: 20px; right: 20px; display: grid; gap: 8px; z-index: 99; }
                .fs-toast { background: #1e293b; color: #f8fafc; border-left: 4px solid #34d399; padding: 12px 16px; border-radius: 10px; box-shadow: 0 10px 25px rgba(0,0,0,0.4); font-size: 0.9rem; }
            """.trimIndent(),
            jsSnippet = """
                function showForgeToast(msg) {
                  const box = document.getElementById('fsToastContainer');
                  if (!box) return;
                  const el = document.createElement('div');
                  el.className = 'fs-toast';
                  el.textContent = msg;
                  box.appendChild(el);
                  setTimeout(() => el.remove(), 3200);
                }
                const btn = document.getElementById('fsTriggerToast');
                if (btn) btn.addEventListener('click', () => showForgeToast('Operación completada con éxito'));
            """.trimIndent(),
            starterTemplate = true
        )
    )
}
