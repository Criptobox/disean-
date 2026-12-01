package com.example.model.catalog

import com.example.model.ComponentTargetPlatform
import com.example.model.LibraryCategory
import com.example.model.LibraryComponent

internal object BottomBarsAndAvatarsCatalog {
    val bottomBarDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "bbar_m3_navigation",
            name = "Bottom Bar Material 3 con Indicador Píldora",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Barra inferior estilo Android APK Material 3 con indicador activo tipo cápsula e interacción JS.",
            variantTag = "M3 APK",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <nav class="fs-bbar-m3" aria-label="Navegación principal APK">
                  <button class="active" onclick="setActiveBbar(this)"><span>⌂</span><small>Inicio</small></button>
                  <button onclick="setActiveBbar(this)"><span>⌕</span><small>Explorar</small></button>
                  <button onclick="setActiveBbar(this)"><span>★</span><small>Guardados</small></button>
                  <button onclick="setActiveBbar(this)"><span>☺</span><small>Perfil</small></button>
                </nav>
            """.trimIndent(),
            cssSnippet = """
                .fs-bbar-m3 { display: grid; grid-template-columns: repeat(4, 1fr); background: #141724; border-top: 1px solid #282d42; padding: 8px 6px; border-radius: 18px; }
                .fs-bbar-m3 button { background: transparent; border: none; color: #94a3b8; display: flex; flex-direction: column; align-items: center; gap: 3px; padding: 6px 4px; cursor: pointer; }
                .fs-bbar-m3 button span { padding: 3px 16px; border-radius: 999px; font-size: 1rem; }
                .fs-bbar-m3 button.active { color: #ff8c5a; font-weight: 700; }
                .fs-bbar-m3 button.active span { background: rgba(255,107,44,0.2); }
            """.trimIndent(),
            jsSnippet = """
                function setActiveBbar(el){ el.parentElement.querySelectorAll('button').forEach(b=>b.classList.remove('active')); el.classList.add('active'); }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "bbar_floating_dock",
            name = "Dock Flotante Cápsula",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Barra flotante redondeada separada de los bordes, perfecta para apps modernas y portfolios web.",
            variantTag = "Floating",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-dock-wrap">
                  <nav class="fs-dock">
                    <button class="on">Inicio</button>
                    <button>Proyectos</button>
                    <button>Chat</button>
                    <button>Ajustes</button>
                  </nav>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-dock-wrap { padding: 14px; display: flex; justify-content: center; }
                .fs-dock { display: inline-flex; gap: 6px; padding: 6px; border-radius: 999px; background: rgba(21,24,36,0.92); backdrop-filter: blur(14px); border: 1px solid #334155; box-shadow: 0 14px 32px rgba(0,0,0,0.45); }
                .fs-dock button { background: transparent; border: none; color: #cbd5e1; padding: 9px 14px; border-radius: 999px; font-weight: 600; cursor: pointer; }
                .fs-dock button.on { background: #ff6b2c; color: #fff; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "bbar_center_fab_notch",
            name = "Barra Inferior APK con Botón Central +",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Navegación móvil de 4 pestañas con botón central elevado para publicar o crear contenido.",
            variantTag = "Center FAB",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <nav class="fs-bbar-fab">
                  <button>Feed</button>
                  <button>Buscar</button>
                  <button class="fab-mid" aria-label="Crear">＋</button>
                  <button>Alertas</button>
                  <button>Cuenta</button>
                </nav>
            """.trimIndent(),
            cssSnippet = """
                .fs-bbar-fab { display: grid; grid-template-columns: 1fr 1fr auto 1fr 1fr; align-items: center; gap: 4px; background: #141724; border-top: 1px solid #282d42; padding: 8px; border-radius: 18px; }
                .fs-bbar-fab button { background: transparent; border: none; color: #94a3b8; font-size: 0.78rem; padding: 8px 4px; cursor: pointer; }
                .fs-bbar-fab .fab-mid { width: 46px; height: 46px; border-radius: 16px; background: linear-gradient(135deg, #ff6b2c, #f97316); color: #fff; font-size: 1.3rem; font-weight: 800; box-shadow: 0 8px 18px rgba(255,107,44,0.35); }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "bbar_checkout_sticky",
            name = "Barra Inferior de Pago / Carrito",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Barra fija inferior para tiendas Web y APK que muestra el total y botón Pagar Ahora.",
            variantTag = "Checkout",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-bbar-pay">
                  <div><small>Total (3 artículos)</small><strong>$149.00</strong></div>
                  <button type="button" onclick="this.textContent='Procesando ✓'">Finalizar Compra</button>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-bbar-pay { display: flex; justify-content: space-between; align-items: center; gap: 12px; padding: 12px 18px; background: #151824; border: 1px solid #2b3148; border-radius: 16px; }
                .fs-bbar-pay small { display: block; color: #94a3b8; font-size: 0.76rem; }
                .fs-bbar-pay strong { color: #f8fafc; font-size: 1.25rem; }
                .fs-bbar-pay button { background: #34d399; color: #052e16; border: none; padding: 12px 20px; border-radius: 12px; font-weight: 800; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "bbar_media_miniplayer",
            name = "Mini Reproductor Inferior Audio/Podcast",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Barra inferior persistente con portada, título de pista, progreso y botón Play/Pause.",
            variantTag = "Media APK",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-bbar-player">
                  <div class="pl-art">♪</div>
                  <div class="pl-meta"><strong>Episodio 42 · Diseño Móvil</strong><small>24:10 / 38:00</small></div>
                  <button type="button" onclick="this.textContent = this.textContent === '▶' ? '❚❚' : '▶'">▶</button>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-bbar-player { display: flex; align-items: center; gap: 12px; padding: 10px 14px; background: linear-gradient(90deg, #1e1b4b, #141724); border: 1px solid #312e81; border-radius: 16px; }
                .pl-art { width: 40px; height: 40px; border-radius: 10px; background: #7c3aed; color: #fff; display: grid; place-items: center; font-weight: 800; }
                .pl-meta { flex: 1; }
                .pl-meta strong { display: block; color: #f8fafc; font-size: 0.88rem; }
                .pl-meta small { color: #a5b4fc; font-size: 0.75rem; }
                .fs-bbar-player button { width: 40px; height: 40px; border-radius: 50%; background: #ff6b2c; color: #fff; border: none; font-weight: 800; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "bbar_badge_notifications",
            name = "Barra Inferior con Contadores Badge",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Pestañas móviles con globos rojos/naranjas de mensajes sin leer o pedidos pendientes.",
            variantTag = "Badges",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <nav class="fs-bbar-badges">
                  <button>Inicio</button>
                  <button>Mensajes <span class="cnt">5</span></button>
                  <button>Pedidos <span class="cnt">2</span></button>
                  <button>Menú</button>
                </nav>
            """.trimIndent(),
            cssSnippet = """
                .fs-bbar-badges { display: grid; grid-template-columns: repeat(4, 1fr); gap: 6px; padding: 10px; background: #141724; border-radius: 16px; border: 1px solid #282d42; }
                .fs-bbar-badges button { position: relative; background: transparent; border: none; color: #cbd5e1; padding: 10px 4px; font-size: 0.8rem; cursor: pointer; }
                .fs-bbar-badges .cnt { background: #ff6b2c; color: #fff; font-size: 0.68rem; font-weight: 800; padding: 1px 6px; border-radius: 999px; margin-left: 3px; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "bbar_cookie_consent",
            name = "Barra Inferior de Privacidad / Cookies",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Banner inferior compacto adaptable para cumplimiento RGPD con aceptar o configurar.",
            variantTag = "Web Legal",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <aside class="fs-bbar-cookie" id="fsCookieBar">
                  <span>Usamos cookies esenciales para mejorar tu experiencia.</span>
                  <div class="ck-actions"><button class="ck-cfg">Ajustes</button><button class="ck-ok" onclick="document.getElementById('fsCookieBar').style.display='none'">Aceptar</button></div>
                </aside>
            """.trimIndent(),
            cssSnippet = """
                .fs-bbar-cookie { display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; gap: 12px; padding: 12px 18px; background: #151824; border: 1px solid #334155; border-radius: 14px; color: #cbd5e1; font-size: 0.86rem; }
                .ck-actions { display: flex; gap: 8px; }
                .ck-cfg { background: transparent; color: #cbd5e1; border: 1px solid #475569; padding: 7px 12px; border-radius: 8px; cursor: pointer; }
                .ck-ok { background: #38bdf8; color: #082f49; border: none; padding: 7px 14px; border-radius: 8px; font-weight: 700; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "bbar_web_mega_footer",
            name = "Footer Web Multi-Columna Completo",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Pie de página web profesional con marca, columnas de enlaces y derechos de autor.",
            variantTag = "Mega Footer",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <footer class="fs-footer-cols">
                  <div><h4>ForgeStudio</h4><p>Constructor visual y código web/APK.</p></div>
                  <div><h5>Producto</h5><a href="#features">Plantillas</a><a href="#pricing">Precios</a></div>
                  <div><h5>Recursos</h5><a href="#docs">Documentación</a><a href="#api">API</a></div>
                </footer>
            """.trimIndent(),
            cssSnippet = """
                .fs-footer-cols { display: grid; grid-template-columns: repeat(auto-fit, minmax(150px, 1fr)); gap: 18px; padding: 26px 20px; background: #10131d; border-top: 1px solid #262b3f; }
                .fs-footer-cols h4, .fs-footer-cols h5 { margin: 0 0 8px; color: #f8fafc; }
                .fs-footer-cols p { margin: 0; color: #94a3b8; font-size: 0.85rem; }
                .fs-footer-cols a { display: block; color: #94a3b8; text-decoration: none; font-size: 0.85rem; margin-bottom: 5px; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "bbar_action_toolbar_apk",
            name = "Barra Inferior de Herramientas de Editor",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Bottom App Bar con acciones contextuales: deshacer, estilo, alinear y exportar.",
            variantTag = "Toolbar",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-bbar-tools">
                  <button>↶ Deshacer</button>
                  <button>⊞ Cuadrícula</button>
                  <button>🎨 Color</button>
                  <button class="go">Publicar</button>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-bbar-tools { display: flex; justify-content: space-between; align-items: center; gap: 6px; padding: 10px 14px; background: #141724; border: 1px solid #282d42; border-radius: 16px; flex-wrap: wrap; }
                .fs-bbar-tools button { background: #1e293b; color: #e2e8f0; border: none; padding: 8px 12px; border-radius: 10px; font-size: 0.82rem; font-weight: 600; cursor: pointer; }
                .fs-bbar-tools button.go { background: #ff6b2c; color: #fff; font-weight: 800; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "bbar_glass_mobile_tab",
            name = "Barra Inferior Glassmorphism Móvil",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Barra inferior translúcida con iconos iluminados ideal para apps multimedia oscuras.",
            variantTag = "Glass APK",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <nav class="fs-bbar-glass">
                  <button class="on">● Inicio</button>
                  <button>◎ Reels</button>
                  <button>◈ Tienda</button>
                  <button>◉ Yo</button>
                </nav>
            """.trimIndent(),
            cssSnippet = """
                .fs-bbar-glass { display: grid; grid-template-columns: repeat(4, 1fr); padding: 10px; border-radius: 20px; background: rgba(167,139,250,0.12); backdrop-filter: blur(14px); border: 1px solid rgba(167,139,250,0.3); }
                .fs-bbar-glass button { background: transparent; border: none; color: #cbd5e1; padding: 8px 4px; font-weight: 600; font-size: 0.82rem; cursor: pointer; }
                .fs-bbar-glass button.on { color: #c4b5fd; font-weight: 800; }
            """.trimIndent()
        )
    )

    val avatarDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "avatar_online_status",
            name = "Avatar Circular con Punto Online",
            category = LibraryCategory.AVATARS.name,
            description = "Avatar de perfil con iniciales, degradado vibrante e indicador verde de disponibilidad.",
            variantTag = "Online",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-av-row">
                  <div class="fs-av-circle">SR<span class="av-dot"></span></div>
                  <div><strong>Sofía Ramírez</strong><small>En línea ahora</small></div>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-av-row { display: flex; align-items: center; gap: 12px; padding: 12px; }
                .fs-av-circle { position: relative; width: 48px; height: 48px; border-radius: 50%; background: linear-gradient(135deg, #ff6b2c, #f97316); color: #fff; font-weight: 800; display: grid; place-items: center; }
                .av-dot { position: absolute; right: 0; bottom: 0; width: 13px; height: 13px; border-radius: 50%; background: #34d399; border: 2.5px solid #0c0d11; }
                .fs-av-row strong { display: block; color: #f8fafc; }
                .fs-av-row small { color: #34d399; font-size: 0.78rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "avatar_team_stack",
            name = "Pila de Avatares Superpuestos (+5)",
            category = LibraryCategory.AVATARS.name,
            description = "Grupo de avatares solapados para mostrar miembros de proyecto o compradores recientes.",
            variantTag = "Stack",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-av-stack">
                  <span style="background:#ff6b2c">AL</span>
                  <span style="background:#38bdf8;color:#082f49">MV</span>
                  <span style="background:#7c3aed">JP</span>
                  <span class="more">+5</span>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-av-stack { display: flex; align-items: center; padding: 14px; }
                .fs-av-stack span { width: 38px; height: 38px; border-radius: 50%; border: 2.5px solid #0c0d11; display: grid; place-items: center; color: #fff; font-weight: 800; font-size: 0.78rem; margin-left: -10px; }
                .fs-av-stack span:first-child { margin-left: 0; }
                .fs-av-stack span.more { background: #1e293b; color: #cbd5e1; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "avatar_story_ring",
            name = "Avatar Anillo Historia APK (Stories)",
            category = LibraryCategory.AVATARS.name,
            description = "Anillo multicolor estilo red social para historias o estados activos en apps móviles.",
            variantTag = "Story Ring",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-av-story">
                  <div class="story-ring"><div class="story-in">DK</div></div>
                  <small>Diego K.</small>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-av-story { display: inline-flex; flex-direction: column; align-items: center; gap: 6px; padding: 10px; }
                .story-ring { padding: 3px; border-radius: 50%; background: linear-gradient(135deg, #ff6b2c, #ec4899, #7c3aed); }
                .story-in { width: 52px; height: 52px; border-radius: 50%; background: #151824; border: 3px solid #0c0d11; color: #f8fafc; font-weight: 800; display: grid; place-items: center; }
                .fs-av-story small { color: #cbd5e1; font-size: 0.76rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "avatar_verified_creator",
            name = "Avatar Creador Verificado + Rol",
            category = LibraryCategory.AVATARS.name,
            description = "Cabecera de usuario con insignia de verificación, rol profesional y botón Seguir.",
            variantTag = "Verificado",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-av-ver">
                  <div class="ver-pic">EV</div>
                  <div class="ver-info"><strong>Elena Vega <span class="ver-chk">✓</span></strong><small>@elenavega · UI Architect</small></div>
                  <button type="button" onclick="this.textContent='Siguiendo'">Seguir</button>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-av-ver { display: flex; align-items: center; gap: 12px; padding: 14px; background: #141724; border: 1px solid #282d42; border-radius: 16px; }
                .ver-pic { width: 46px; height: 46px; border-radius: 14px; background: #7c3aed; color: #fff; font-weight: 800; display: grid; place-items: center; }
                .ver-info { flex: 1; }
                .ver-info strong { display: block; color: #f8fafc; font-size: 0.95rem; }
                .ver-chk { display: inline-grid; place-items: center; width: 16px; height: 16px; border-radius: 50%; background: #38bdf8; color: #082f49; font-size: 0.65rem; }
                .ver-info small { color: #94a3b8; font-size: 0.78rem; }
                .fs-av-ver button { background: #ff6b2c; color: #fff; border: none; padding: 8px 14px; border-radius: 999px; font-weight: 700; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "avatar_chat_list_item",
            name = "Fila de Chat / Mensajería APK",
            category = LibraryCategory.AVATARS.name,
            description = "Elemento de bandeja móvil con avatar, último mensaje, hora y contador sin leer.",
            variantTag = "Chat Item",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-av-chat">
                  <div class="chat-av">LP</div>
                  <div class="chat-body"><strong>Laura Pérez</strong><p>¿Revisamos el prototipo APK hoy?</p></div>
                  <div class="chat-meta"><small>14:22</small><span>2</span></div>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-av-chat { display: flex; align-items: center; gap: 12px; padding: 12px 14px; background: #141724; border-radius: 14px; border: 1px solid #252b40; }
                .chat-av { width: 44px; height: 44px; border-radius: 50%; background: #0284c7; color: #fff; font-weight: 800; display: grid; place-items: center; }
                .chat-body { flex: 1; min-width: 0; }
                .chat-body strong { color: #f8fafc; font-size: 0.92rem; }
                .chat-body p { margin: 2px 0 0; color: #94a3b8; font-size: 0.8rem; white-space: nowrap; overflow: hidden; text-overflow: ellipsis; }
                .chat-meta { display: flex; flex-direction: column; align-items: flex-end; gap: 4px; }
                .chat-meta small { color: #64748b; font-size: 0.72rem; }
                .chat-meta span { background: #ff6b2c; color: #fff; font-size: 0.7rem; font-weight: 800; padding: 2px 7px; border-radius: 999px; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "avatar_editable_uploader",
            name = "Avatar Editable de Configuración",
            category = LibraryCategory.AVATARS.name,
            description = "Avatar grande con botón flotante de cámara para pantallas de editar perfil.",
            variantTag = "Upload",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-av-edit">
                  <div class="edit-circle">CR<button type="button" aria-label="Cambiar foto">✎</button></div>
                  <strong>Cambiar foto de perfil</strong>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-av-edit { display: flex; flex-direction: column; align-items: center; gap: 8px; padding: 16px; }
                .edit-circle { position: relative; width: 76px; height: 76px; border-radius: 50%; background: #1e293b; border: 2px solid #38bdf8; color: #f8fafc; font-size: 1.4rem; font-weight: 800; display: grid; place-items: center; }
                .edit-circle button { position: absolute; right: -2px; bottom: -2px; width: 28px; height: 28px; border-radius: 50%; background: #ff6b2c; color: #fff; border: 2px solid #0c0d11; cursor: pointer; }
                .fs-av-edit strong { color: #cbd5e1; font-size: 0.85rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "avatar_squircle_badge",
            name = "Avatar Squircle con Nivel / XP",
            category = LibraryCategory.AVATARS.name,
            description = "Avatar cuadrado redondeado ideal para plataformas de gamificación, educación o juegos.",
            variantTag = "Squircle",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-av-sq">
                  <div class="sq-box">AX<span>Nv.18</span></div>
                  <div><strong>Alex Nova</strong><small>2,480 XP acumulados</small></div>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-av-sq { display: flex; align-items: center; gap: 12px; padding: 12px; }
                .sq-box { position: relative; width: 52px; height: 52px; border-radius: 16px; background: linear-gradient(135deg, #34d399, #0284c7); color: #fff; font-weight: 900; display: grid; place-items: center; }
                .sq-box span { position: absolute; bottom: -6px; background: #0f172a; border: 1px solid #34d399; color: #34d399; font-size: 0.65rem; padding: 1px 6px; border-radius: 999px; }
                .fs-av-sq strong { display: block; color: #f8fafc; }
                .fs-av-sq small { color: #94a3b8; font-size: 0.8rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "avatar_navbar_pill",
            name = "Chip de Cuenta para Navbar",
            category = LibraryCategory.AVATARS.name,
            description = "Píldora compacta con mini-avatar y selector de cuenta para cabeceras web.",
            variantTag = "Menu Pill",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <button type="button" class="fs-av-pill"><span class="p-dot">JR</span><span>Julio R.</span><span>▾</span></button>
            """.trimIndent(),
            cssSnippet = """
                .fs-av-pill { display: inline-flex; align-items: center; gap: 8px; padding: 5px 12px 5px 6px; border-radius: 999px; background: #151824; border: 1px solid #2d3448; color: #f8fafc; font-weight: 600; cursor: pointer; }
                .p-dot { width: 28px; height: 28px; border-radius: 50%; background: #ff6b2c; color: #fff; font-size: 0.72rem; font-weight: 800; display: grid; place-items: center; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "avatar_testimonial_author",
            name = "Firma de Autor en Reseña / Post",
            category = LibraryCategory.AVATARS.name,
            description = "Bloque compacto con avatar SVG, nombre, empresa y valoración de 5 estrellas.",
            variantTag = "Author",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-av-author">
                  <div class="auth-img">CM</div>
                  <div><strong>Carlos Méndez · CTO en Kinetix</strong><div class="stars">★★★★★</div></div>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-av-author { display: flex; align-items: center; gap: 10px; padding: 12px; }
                .auth-img { width: 42px; height: 42px; border-radius: 50%; background: #1e293b; border: 1px solid #475569; color: #f8fafc; font-weight: 700; display: grid; place-items: center; }
                .fs-av-author strong { display: block; color: #f8fafc; font-size: 0.88rem; }
                .stars { color: #fbbf24; font-size: 0.82rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "avatar_team_directory_card",
            name = "Tarjeta de Miembro de Equipo",
            category = LibraryCategory.AVATARS.name,
            description = "Ficha vertical centrada con avatar destacado, puesto y enlace directo.",
            variantTag = "Team Card",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="fs-av-card">
                  <div class="avc-top">NG</div>
                  <h4>Nadia Gómez</h4>
                  <span>Lead Android Engineer</span>
                  <small>Disponible</small>
                </article>
            """.trimIndent(),
            cssSnippet = """
                .fs-av-card { max-width: 220px; background: #141724; border: 1px solid #282d42; border-radius: 18px; padding: 18px; text-align: center; display: grid; gap: 6px; justify-items: center; }
                .avc-top { width: 56px; height: 56px; border-radius: 50%; background: linear-gradient(135deg, #38bdf8, #7c3aed); color: #fff; font-weight: 800; display: grid; place-items: center; }
                .fs-av-card h4 { margin: 4px 0 0; color: #f8fafc; }
                .fs-av-card span { color: #94a3b8; font-size: 0.8rem; }
                .fs-av-card small { background: rgba(52,211,153,0.14); color: #34d399; padding: 3px 10px; border-radius: 999px; font-size: 0.72rem; font-weight: 700; }
            """.trimIndent()
        )
    )
}
