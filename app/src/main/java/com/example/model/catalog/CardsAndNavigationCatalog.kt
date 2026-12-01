package com.example.model.catalog

import com.example.model.ComponentTargetPlatform
import com.example.model.LibraryCategory
import com.example.model.LibraryComponent

internal object CardsAndNavigationCatalog {
    val cardDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "card_m3_elevated_apk",
            name = "Tarjeta Material 3 APK con Acción",
            category = LibraryCategory.CARDS.name,
            description = "Tarjeta Android Material 3 con etiqueta superior, titular, descripción y botones.",
            variantTag = "M3 APK",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="fs-c-m3">
                  <span class="m3-tag">Recomendado</span>
                  <h3>Plan Entrenamiento Diario</h3>
                  <p>25 min de movilidad y fuerza adaptada a tu nivel actual.</p>
                  <div class="m3-acts"><button class="m3-sec">Detalles</button><button class="m3-pri">Iniciar</button></div>
                </article>
            """.trimIndent(),
            cssSnippet = """
                .fs-c-m3 { max-width: 360px; background: #191d2b; border: 1px solid #2b3147; border-radius: 20px; padding: 18px; box-shadow: 0 10px 24px rgba(0,0,0,0.3); }
                .m3-tag { display: inline-block; padding: 4px 10px; border-radius: 8px; background: rgba(167,139,250,0.18); color: #c4b5fd; font-size: 0.74rem; font-weight: 700; margin-bottom: 8px; }
                .fs-c-m3 h3 { margin: 0 0 6px; color: #f8fafc; font-size: 1.1rem; }
                .fs-c-m3 p { margin: 0 0 14px; color: #94a3b8; font-size: 0.88rem; line-height: 1.45; }
                .m3-acts { display: flex; justify-content: flex-end; gap: 8px; }
                .m3-sec { background: transparent; color: #cbd5e1; border: 1px solid #334155; padding: 8px 14px; border-radius: 999px; cursor: pointer; }
                .m3-pri { background: #a78bfa; color: #1e1b4b; border: none; padding: 8px 16px; border-radius: 999px; font-weight: 800; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "card_ecommerce_product",
            name = "Tarjeta de Producto E-Commerce",
            category = LibraryCategory.CARDS.name,
            description = "Producto con insignia de descuento, vista gráfica SVG, precio y botón Añadir al carrito.",
            variantTag = "Producto",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="fs-c-prod">
                  <div class="prod-img"><span>-20%</span>🎧</div>
                  <h4>Auriculares Studio Pro</h4>
                  <p>Cancelación activa híbrida · USB-C</p>
                  <div class="prod-foot"><strong>$149</strong><button onclick="this.textContent='Añadido ✓'">+ Carrito</button></div>
                </article>
            """.trimIndent(),
            cssSnippet = """
                .fs-c-prod { max-width: 280px; background: #141724; border: 1px solid #282d42; border-radius: 18px; padding: 14px; }
                .prod-img { position: relative; height: 120px; border-radius: 12px; background: linear-gradient(135deg, #1e293b, #312e81); display: grid; place-items: center; font-size: 2.2rem; margin-bottom: 10px; }
                .prod-img span { position: absolute; top: 8px; left: 8px; background: #ff6b2c; color: #fff; font-size: 0.72rem; font-weight: 800; padding: 3px 8px; border-radius: 999px; }
                .fs-c-prod h4 { margin: 0 0 4px; color: #f8fafc; }
                .fs-c-prod p { margin: 0 0 12px; color: #94a3b8; font-size: 0.82rem; }
                .prod-foot { display: flex; justify-content: space-between; align-items: center; }
                .prod-foot strong { color: #ff8c5a; font-size: 1.2rem; }
                .prod-foot button { background: #ff6b2c; color: #fff; border: none; padding: 8px 12px; border-radius: 10px; font-weight: 700; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "card_glass_feature",
            name = "Tarjeta Glassmorphism con Brillo",
            category = LibraryCategory.CARDS.name,
            description = "Tarjeta translúcida con icono destacado, borde luminoso y desenfoque de fondo.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="fs-c-glass">
                  <div class="cg-ico">⚡</div>
                  <h3>Despliegue Instantáneo</h3>
                  <p>Publica cambios en segundos con vista previa segura.</p>
                </article>
            """.trimIndent(),
            cssSnippet = """
                .fs-c-glass { max-width: 320px; padding: 20px; border-radius: 18px; background: rgba(56,189,248,0.08); backdrop-filter: blur(12px); border: 1px solid rgba(56,189,248,0.28); }
                .cg-ico { width: 40px; height: 40px; border-radius: 12px; background: rgba(56,189,248,0.2); display: grid; place-items: center; margin-bottom: 10px; font-size: 1.2rem; }
                .fs-c-glass h3 { margin: 0 0 6px; color: #f8fafc; }
                .fs-c-glass p { margin: 0; color: #cbd5e1; font-size: 0.88rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "card_pricing_featured",
            name = "Tarjeta de Plan / Suscripción Pro",
            category = LibraryCategory.CARDS.name,
            description = "Tarjeta comparativa destacada con insignia Popular, precio mensual y lista de beneficios.",
            variantTag = "Pricing",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="fs-c-price">
                  <span class="pr-badge">MÁS POPULAR</span>
                  <h3>Plan Pro Studio</h3>
                  <div class="pr-amt">$29<span>/mes</span></div>
                  <ul><li>✓ Proyectos ilimitados</li><li>✓ Exportación Web y APK</li><li>✓ Paletas IA incluidas</li></ul>
                  <button>Elegir Pro</button>
                </article>
            """.trimIndent(),
            cssSnippet = """
                .fs-c-price { max-width: 300px; background: #141724; border: 2px solid #ff6b2c; border-radius: 20px; padding: 20px; }
                .pr-badge { background: #ff6b2c; color: #fff; font-size: 0.7rem; font-weight: 800; padding: 3px 10px; border-radius: 999px; }
                .fs-c-price h3 { margin: 10px 0 4px; color: #f8fafc; }
                .pr-amt { font-size: 2rem; font-weight: 900; color: #f8fafc; margin-bottom: 12px; }
                .pr-amt span { font-size: 0.88rem; color: #94a3b8; font-weight: 500; }
                .fs-c-price ul { list-style: none; padding: 0; margin: 0 0 16px; display: grid; gap: 6px; color: #cbd5e1; font-size: 0.86rem; }
                .fs-c-price button { width: 100%; background: #ff6b2c; color: #fff; border: none; padding: 11px; border-radius: 12px; font-weight: 800; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "card_testimonial_review",
            name = "Tarjeta de Testimonio / Reseña",
            category = LibraryCategory.CARDS.name,
            description = "Tarjeta social con calificación en estrellas, comentario del cliente y firma.",
            variantTag = "Social Proof",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="fs-c-test">
                  <div class="t-stars">★★★★★</div>
                  <p>“Redujimos a la mitad el tiempo de prototipado web y móvil gracias a la biblioteca modular.”</p>
                  <small>— Marcos Silva · Product Lead</small>
                </article>
            """.trimIndent(),
            cssSnippet = """
                .fs-c-test { max-width: 340px; background: #151824; border: 1px solid #282d42; border-radius: 16px; padding: 18px; }
                .t-stars { color: #fbbf24; margin-bottom: 8px; }
                .fs-c-test p { margin: 0 0 10px; color: #e2e8f0; font-size: 0.92rem; line-height: 1.5; }
                .fs-c-test small { color: #94a3b8; font-weight: 600; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "card_blog_article",
            name = "Tarjeta de Artículo / Post Editorial",
            category = LibraryCategory.CARDS.name,
            description = "Tarjeta de lectura con categoría, tiempo estimado y enlace Leer artículo.",
            variantTag = "Editorial",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <article class="fs-c-blog">
                  <div class="bl-meta"><span>UX MOBILE</span><small>5 min lectura</small></div>
                  <h3>Guía práctica de ergonomía táctil para APKs</h3>
                  <p>Cómo diseñar áreas interactivas de 48dp y navegación cómoda a una mano.</p>
                  <a href="#read">Leer artículo →</a>
                </article>
            """.trimIndent(),
            cssSnippet = """
                .fs-c-blog { max-width: 360px; background: #141724; border: 1px solid #282d42; border-radius: 16px; padding: 18px; }
                .bl-meta { display: flex; justify-content: space-between; margin-bottom: 8px; font-size: 0.74rem; }
                .bl-meta span { color: #38bdf8; font-weight: 800; }
                .bl-meta small { color: #64748b; }
                .fs-c-blog h3 { margin: 0 0 6px; color: #f8fafc; font-size: 1.05rem; }
                .fs-c-blog p { margin: 0 0 12px; color: #94a3b8; font-size: 0.86rem; }
                .fs-c-blog a { color: #ff8c5a; text-decoration: none; font-weight: 700; font-size: 0.86rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "card_notification_feed",
            name = "Tarjeta de Notificación / Evento",
            category = LibraryCategory.CARDS.name,
            description = "Tarjeta compacta horizontal para alertas de sistema, pedidos o actividad reciente.",
            variantTag = "Alerta APK",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="fs-c-notif">
                  <div class="n-dot">✓</div>
                  <div class="n-txt"><strong>Compilación APK completada</strong><p>app-release.apk listo para descarga · Hace 2m</p></div>
                </article>
            """.trimIndent(),
            cssSnippet = """
                .fs-c-notif { display: flex; align-items: center; gap: 12px; padding: 14px; background: #141724; border: 1px solid rgba(52,211,153,0.35); border-radius: 14px; }
                .n-dot { width: 36px; height: 36px; border-radius: 10px; background: rgba(52,211,153,0.18); color: #34d399; font-weight: 900; display: grid; place-items: center; }
                .n-txt strong { display: block; color: #f8fafc; font-size: 0.92rem; }
                .n-txt p { margin: 2px 0 0; color: #94a3b8; font-size: 0.8rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "card_wallet_credit",
            name = "Tarjeta Virtual Fintech / Pago",
            category = LibraryCategory.CARDS.name,
            description = "Tarjeta estilo bancaria degradada con número enmascarado, titular y vigencia.",
            variantTag = "Fintech",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="fs-c-bank">
                  <div class="bk-top"><span>FORGE PAY</span><strong>VISA</strong></div>
                  <div class="bk-num">•••• •••• •••• 4829</div>
                  <div class="bk-bot"><small>JULIO RIVERO</small><small>09/29</small></div>
                </article>
            """.trimIndent(),
            cssSnippet = """
                .fs-c-bank { max-width: 320px; padding: 20px; border-radius: 20px; background: linear-gradient(135deg, #ff6b2c, #7c3aed); color: #fff; display: grid; gap: 18px; box-shadow: 0 14px 30px rgba(124,58,237,0.28); }
                .bk-top, .bk-bot { display: flex; justify-content: space-between; align-items: center; font-size: 0.8rem; font-weight: 700; }
                .bk-num { font-family: ui-monospace, monospace; font-size: 1.15rem; letter-spacing: 0.12em; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "card_expandable_details",
            name = "Tarjeta Expandible con Detalle JS",
            category = LibraryCategory.CARDS.name,
            description = "Tarjeta interactiva que despliega especificaciones adicionales al pulsar Ver más.",
            variantTag = "Expand JS",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="fs-c-exp">
                  <div class="exp-head"><h4>Especificaciones del Módulo</h4><button type="button" onclick="const d=this.parentElement.nextElementSibling; d.style.display = d.style.display==='none' ? 'block' : 'none';">Ver más</button></div>
                  <div class="exp-body" style="display:none"><p>Compatible con CSS Grid, Flexbox, Material 3 y exportación directa HTML5.</p></div>
                </article>
            """.trimIndent(),
            cssSnippet = """
                .fs-c-exp { background: #141724; border: 1px solid #282d42; border-radius: 16px; padding: 16px; }
                .exp-head { display: flex; justify-content: space-between; align-items: center; }
                .exp-head h4 { margin: 0; color: #f8fafc; }
                .exp-head button { background: #1e293b; color: #38bdf8; border: 1px solid #334155; padding: 6px 12px; border-radius: 8px; cursor: pointer; }
                .exp-body p { margin: 10px 0 0; color: #94a3b8; font-size: 0.86rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "card_course_progress",
            name = "Tarjeta de Progreso / Curso APK",
            category = LibraryCategory.CARDS.name,
            description = "Tarjeta educativa o de hábitos con barra de porcentaje completado y botón Continuar.",
            variantTag = "Progreso",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="fs-c-prog">
                  <small>MÓDULO 3 DE 5</small>
                  <h4>Jetpack Compose Avanzado</h4>
                  <div class="pr-track"><div class="pr-fill" style="width:68%"></div></div>
                  <div class="pr-meta"><span>68% completado</span><button>Continuar</button></div>
                </article>
            """.trimIndent(),
            cssSnippet = """
                .fs-c-prog { max-width: 340px; background: #141724; border: 1px solid #282d42; border-radius: 18px; padding: 18px; display: grid; gap: 8px; }
                .fs-c-prog small { color: #34d399; font-weight: 700; font-size: 0.72rem; }
                .fs-c-prog h4 { margin: 0; color: #f8fafc; }
                .pr-track { height: 8px; border-radius: 999px; background: #1e293b; overflow: hidden; }
                .pr-fill { height: 100%; background: linear-gradient(90deg, #34d399, #38bdf8); }
                .pr-meta { display: flex; justify-content: space-between; align-items: center; color: #94a3b8; font-size: 0.8rem; }
                .pr-meta button { background: #ff6b2c; color: #fff; border: none; padding: 7px 14px; border-radius: 999px; font-weight: 700; cursor: pointer; }
            """.trimIndent()
        )
    )

    val navigationDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "starter_nav_glass",
            name = "Navbar Glassmorphism Responsiva",
            category = LibraryCategory.NAVIGATION.name,
            description = "Barra de navegación fija con efecto cristal, menú hamburguesa móvil y botón CTA.",
            variantTag = "Glass Web",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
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
            """.trimIndent()
        ),
        LibraryComponent(
            id = "nav_apk_top_app_bar",
            name = "TopAppBar Android APK + Búsqueda",
            category = LibraryCategory.NAVIGATION.name,
            description = "Cabecera móvil con botón Atrás, título centrado y acción de búsqueda rápida.",
            variantTag = "TopAppBar",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <header class="fs-nav-apk">
                  <button aria-label="Volver">←</button>
                  <strong>Explorar Catálogo</strong>
                  <button aria-label="Buscar">⌕</button>
                </header>
            """.trimIndent(),
            cssSnippet = """
                .fs-nav-apk { display: flex; justify-content: space-between; align-items: center; padding: 12px 14px; background: #141724; border-bottom: 1px solid #282d42; border-radius: 14px; }
                .fs-nav-apk strong { color: #f8fafc; font-size: 1rem; }
                .fs-nav-apk button { width: 42px; height: 42px; border-radius: 50%; background: #1e293b; color: #f8fafc; border: none; font-size: 1.05rem; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "nav_sidebar_rail",
            name = "Sidebar Rail Lateral de Workspace",
            category = LibraryCategory.NAVIGATION.name,
            description = "Navegación vertical compacta para dashboards web y tablets Android.",
            variantTag = "Rail",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <aside class="fs-nav-rail">
                  <button class="active">▤ Resumen</button>
                  <button>◈ Proyectos</button>
                  <button>⚙ Ajustes</button>
                </aside>
            """.trimIndent(),
            cssSnippet = """
                .fs-nav-rail { width: 200px; background: #111420; border: 1px solid #262b3f; border-radius: 16px; padding: 10px; display: grid; gap: 6px; }
                .fs-nav-rail button { text-align: left; background: transparent; border: none; color: #94a3b8; padding: 10px 12px; border-radius: 10px; font-weight: 600; cursor: pointer; }
                .fs-nav-rail button.active { background: rgba(255,107,44,0.18); color: #ff8c5a; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "nav_breadcrumbs_trail",
            name = "Migas de Pan (Breadcrumbs) Web",
            category = LibraryCategory.NAVIGATION.name,
            description = "Ruta jerárquica interactiva para e-commerce, documentación y paneles administrativos.",
            variantTag = "Breadcrumbs",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <nav class="fs-crumbs" aria-label="Ruta"><a href="#">Inicio</a><span>/</span><a href="#">Biblioteca</a><span>/</span><strong>Tarjetas M3</strong></nav>
            """.trimIndent(),
            cssSnippet = """
                .fs-crumbs { display: flex; align-items: center; gap: 8px; padding: 10px 16px; font-size: 0.85rem; color: #94a3b8; }
                .fs-crumbs a { color: #38bdf8; text-decoration: none; }
                .fs-crumbs strong { color: #f8fafc; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "nav_scrollable_tabs",
            name = "Barra de Pestañas Deslizables (Tabs)",
            category = LibraryCategory.NAVIGATION.name,
            description = "Pestañas horizontales con indicador inferior activo para alternar vistas.",
            variantTag = "Tabs JS",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-tabs-nav">
                  <button class="on" onclick="this.parentElement.querySelectorAll('button').forEach(b=>b.classList.remove('on')); this.classList.add('on');">Todo</button>
                  <button onclick="this.parentElement.querySelectorAll('button').forEach(b=>b.classList.remove('on')); this.classList.add('on');">Web</button>
                  <button onclick="this.parentElement.querySelectorAll('button').forEach(b=>b.classList.remove('on')); this.classList.add('on');">APK</button>
                  <button onclick="this.parentElement.querySelectorAll('button').forEach(b=>b.classList.remove('on')); this.classList.add('on');">Plantillas</button>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-tabs-nav { display: flex; gap: 14px; border-bottom: 1px solid #262b3f; padding: 0 12px; overflow-x: auto; }
                .fs-tabs-nav button { background: transparent; border: none; border-bottom: 2.5px solid transparent; color: #94a3b8; padding: 12px 4px; font-weight: 700; cursor: pointer; }
                .fs-tabs-nav button.on { color: #ff6b2c; border-bottom-color: #ff6b2c; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "nav_stepper_progress",
            name = "Stepper de Pasos (Checkout / Alta)",
            category = LibraryCategory.NAVIGATION.name,
            description = "Indicador visual de 3 pasos completados, activos y pendientes para flujos guiados.",
            variantTag = "Stepper",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-stepper">
                  <div class="st done"><span>✓</span>Cuenta</div>
                  <div class="st now"><span>2</span>Diseño</div>
                  <div class="st"><span>3</span>Publicar</div>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-stepper { display: flex; justify-content: space-between; gap: 8px; padding: 14px; background: #141724; border-radius: 14px; }
                .st { display: flex; align-items: center; gap: 6px; color: #64748b; font-size: 0.84rem; font-weight: 700; }
                .st span { width: 24px; height: 24px; border-radius: 50%; background: #1e293b; display: grid; place-items: center; font-size: 0.75rem; }
                .st.done { color: #34d399; }
                .st.done span { background: rgba(52,211,153,0.2); }
                .st.now { color: #ff8c5a; }
                .st.now span { background: #ff6b2c; color: #fff; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "nav_command_search_bar",
            name = "Barra Superior con Búsqueda Global",
            category = LibraryCategory.NAVIGATION.name,
            description = "Cabecera moderna con marca, campo de búsqueda rápido ⌘K y avatar de usuario.",
            variantTag = "Search Bar",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <header class="fs-nav-cmd">
                  <strong>Atlas</strong>
                  <input type="search" placeholder="Buscar componentes, rutas o docs..." />
                  <span class="cmd-av">JD</span>
                </header>
            """.trimIndent(),
            cssSnippet = """
                .fs-nav-cmd { display: flex; align-items: center; gap: 12px; padding: 10px 16px; background: #121521; border-bottom: 1px solid #262b3f; }
                .fs-nav-cmd strong { color: #f8fafc; }
                .fs-nav-cmd input { flex: 1; background: #0b0d14; border: 1px solid #2d3448; color: #f8fafc; padding: 8px 12px; border-radius: 10px; }
                .cmd-av { width: 32px; height: 32px; border-radius: 50%; background: #7c3aed; color: #fff; font-size: 0.75rem; font-weight: 800; display: grid; place-items: center; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "nav_filter_chips_rail",
            name = "Carril Horizontal de Chips de Filtro",
            category = LibraryCategory.NAVIGATION.name,
            description = "Píldoras interactivas para filtrar feeds, tiendas o categorías en móvil y web.",
            variantTag = "Chips",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-chip-nav">
                  <button class="on">Todos</button><button>UI Kits</button><button>Iconos</button><button>APK</button>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-chip-nav { display: flex; gap: 8px; padding: 10px 14px; overflow-x: auto; }
                .fs-chip-nav button { background: #151824; border: 1px solid #2d3448; color: #cbd5e1; padding: 7px 14px; border-radius: 999px; font-weight: 600; cursor: pointer; }
                .fs-chip-nav button.on { background: rgba(255,107,44,0.18); border-color: #ff6b2c; color: #ff8c5a; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "nav_pagination_bar",
            name = "Paginación Numérica Accesible",
            category = LibraryCategory.NAVIGATION.name,
            description = "Control de páginas Anterior / 1 / 2 / 3 / Siguiente para tablas y blogs.",
            variantTag = "Paginación",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <nav class="fs-pages" aria-label="Paginación">
                  <button>‹</button><button class="on">1</button><button>2</button><button>3</button><button>›</button>
                </nav>
            """.trimIndent(),
            cssSnippet = """
                .fs-pages { display: inline-flex; gap: 6px; padding: 10px; }
                .fs-pages button { min-width: 36px; height: 36px; border-radius: 10px; background: #151824; border: 1px solid #282d42; color: #cbd5e1; font-weight: 700; cursor: pointer; }
                .fs-pages button.on { background: #ff6b2c; border-color: #ff6b2c; color: #fff; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "nav_announcement_ribbon",
            name = "Barra Superior de Anuncio / Promo",
            category = LibraryCategory.NAVIGATION.name,
            description = "Cinta superior descartable para anunciar lanzamientos o códigos promocionales.",
            variantTag = "Banner Top",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-ribbon"><span>🚀 Nueva versión ForgeStudio 4.0 con exportador APK</span><button onclick="this.parentElement.remove()">✕</button></div>
            """.trimIndent(),
            cssSnippet = """
                .fs-ribbon { display: flex; justify-content: space-between; align-items: center; gap: 10px; padding: 9px 16px; background: linear-gradient(90deg, #ff6b2c, #7c3aed); color: #fff; font-size: 0.84rem; font-weight: 700; }
                .fs-ribbon button { background: rgba(0,0,0,0.2); border: none; color: #fff; width: 26px; height: 26px; border-radius: 50%; cursor: pointer; }
            """.trimIndent()
        )
    )
}
