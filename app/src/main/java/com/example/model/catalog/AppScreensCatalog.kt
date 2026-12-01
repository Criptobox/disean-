package com.example.model.catalog

import com.example.model.ComponentTargetPlatform
import com.example.model.LibraryCategory
import com.example.model.LibraryComponent

/**
 * AppScreensCatalog — 20 pantallas COMPLETAS de app móvil (categoría propia:
 * `Pantallas de App`).
 *
 * Cada pieza es una pantalla entera dentro de su marco de teléfono (320 px de ancho,
 * radio 38, barra de estado, cabecera, contenido y navegación inferior). No son
 * componentes sueltos: sirven como referencia de composición y como base real de
 * una app — se puede partir de una y sustituir los textos.
 *
 * Pantallas: feed social, perfil, panel, chats, ajustes, bienvenida, producto,
 * búsqueda, cartera, reproductor, calendario, carrito, avisos, mapa, actividad,
 * lector, vídeo, tablero, suscripción.
 *
 * Prefijo `sc-`. Autocontenidas, sin recursos externos, mobile-first.
 */
internal object AppScreensCatalog {

    val screenDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g7_home_feed",
            name = "Inicio · Feed Social",
            category = LibraryCategory.APP_SCREENS.name,
            description = "Feed con historias arriba, publicaciones y barra inferior.",
            variantTag = "Pantalla",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="sc-home"><div class="status"><span>9:41</span><span>●●●</span></div>
                <header class="top"><h1>Forja</h1><span class="av">AL</span></header>
                <div class="stories"><span class="add">+</span><span class="st on">Tú</span><span class="st">Ana</span><span class="st">Iker</span><span class="st">Nora</span></div>
                <main class="feed"><article class="post"><header><span class="mini">AL</span><div><b>Ana Lozano</b><small>hace 4 min</small></div></header><p>Acabo de terminar la pantalla de inicio con los 600 diseños nuevos.</p><footer><span>♡ 42</span><span>💬 8</span><span>↗</span></footer></article><article class="post"><header><span class="mini v">IK</span><div><b>Iker Kuri</b><small>hace 22 min</small></div></header><p>El modo glass en tarjetas es otro nivel.</p><footer><span>♡ 31</span><span>💬 3</span><span>↗</span></footer></article></main>
                <nav class="bar"><a class="on" href="#">Inicio</a><a href="#">Buscar</a><a href="#">Avisos</a><a href="#">Yo</a></nav></div>
            """.trimIndent(),
            cssSnippet = """
                /* Marco de teléfono reutilizable */
                .g7_home_feed{position:relative;width:320px;max-width:100%;margin:0 auto;min-height:560px;border-radius:38px;background:#0d0f18;border:1px solid #232838;box-shadow:0 30px 60px rgba(0,0,0,.55),inset 0 0 0 6px #05060b;overflow:hidden;font-family:system-ui,sans-serif;color:#eef1f8;display:flex;flex-direction:column}
                .g7_home_feed .status{display:flex;justify-content:space-between;align-items:center;padding:12px 18px 6px;font:600 .62rem/1 ui-monospace,monospace;color:#9aa3b8;letter-spacing:.04em}
                .g7_home_feed h1{margin:0;font:700 1.15rem/1.25 system-ui,sans-serif;letter-spacing:-.01em}
                .g7_home_feed h3{margin:14px 16px 8px;font:600 .68rem/1 ui-monospace,monospace;letter-spacing:.14em;text-transform:uppercase;color:#7c869c}
                .g7_home_feed .top{display:flex;align-items:center;justify-content:space-between;padding:4px 16px 12px}
                .g7_home_feed .pill{padding:4px 10px;border-radius:999px;background:#1b2030;color:#9aa3b8;font:600 .62rem/1 ui-monospace,monospace}
                .g7_home_feed .av{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#ff8b3d;color:#211005;font:800 .68rem/1 system-ui,sans-serif}
                .g7_home_feed .av.v{background:#818cf8;color:#141634}
                .g7_home_feed .av.g{background:#4ade80;color:#06281c}
                .g7_home_feed .av.y{background:#fbbf24;color:#2c1d02}
                .g7_home_feed .bar{margin-top:auto;display:flex;gap:2px;padding:8px 8px 14px;border-top:1px solid #1c2233;background:rgba(13,15,24,.9)}
                .g7_home_feed .bar a{flex:1;text-align:center;padding:9px 2px;border-radius:12px;color:#6f7a90;font:600 .66rem/1 system-ui,sans-serif;text-decoration:none}
                .g7_home_feed .bar a.on{background:#1b2030;color:#ffb37a}
                .g7_home_feed .grid{display:grid;grid-template-columns:repeat(3,1fr);gap:5px;padding:0 16px 16px}
                .g7_home_feed .grid i{display:block;border-radius:10px;aspect-ratio:1;background:linear-gradient(150deg,#1d2436,#2a3450)}
                .g7_home_feed .cta{display:block;width:calc(100% - 32px);margin:0 16px 10px;padding:14px;border:0;border-radius:16px;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#211005;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_home_feed .buy{display:flex;gap:8px;padding:12px 16px 18px;border-top:1px solid #1c2233;background:#0d0f18}
                .g7_home_feed .buy button{flex:1;padding:13px;border:0;border-radius:14px;background:#ff8b3d;color:#211005;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_home_feed .buy button.ghost{background:transparent;color:#eef1f8;border:1px solid #2a3146}
                .g7_home_feed .search{margin:0 16px 10px;padding:11px 14px;border-radius:14px;background:#161b28;border:1px solid #232838;color:#6f7a90;font:400 .82rem/1 system-ui,sans-serif}

                .sc-home .stories{display:flex;gap:9px;padding:0 16px 12px;overflow-x:auto}
                .sc-home .stories span{flex:0 0 52px;height:52px;border-radius:50%;display:grid;place-items:center;background:#1b2030;border:2px solid #2a3146;color:#9aa3b8;font:600 .6rem/1 system-ui,sans-serif}
                .sc-home .stories .on{border-color:#ff8b3d}
                .sc-home .stories .add{background:#232a3c;color:#ffb37a;font-size:1.1rem}
                .sc-home .feed{flex:1;padding:0 16px;display:flex;flex-direction:column;gap:10px;overflow:hidden}
                .sc-home .post{padding:13px;border-radius:18px;background:#141927;border:1px solid #212838}
                .sc-home .post header{display:flex;align-items:center;gap:8px;margin-bottom:9px}
                .sc-home .mini{display:grid;place-items:center;width:26px;height:26px;border-radius:50%;background:#ff8b3d;color:#211005;font:800 .58rem/1 system-ui,sans-serif}
                .sc-home .mini.v{background:#818cf8;color:#141634}
                .sc-home .post b{display:block;font:600 .76rem/1.2 system-ui,sans-serif}
                .sc-home .post small{font:400 .64rem/1.3 system-ui,sans-serif;color:#6f7a90}
                .sc-home .post p{margin:0 0 10px;font:400 .8rem/1.5 system-ui,sans-serif;color:#c8cfdd}
                .sc-home .post footer{display:flex;gap:14px;font:600 .68rem/1 system-ui,sans-serif;color:#7c869c}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g7_profile_user",
            name = "Perfil de Usuario",
            category = LibraryCategory.APP_SCREENS.name,
            description = "Cabecera con retrato, estadísticas y cuadrícula de trabajos.",
            variantTag = "Pantalla",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="sc-profile"><div class="status"><span>9:41</span><span>●●●</span></div>
                <header class="head"><span class="av">MR</span><h2>Mara Ríos</h2><p>Diseñadora de producto · Madrid</p><div class="stats"><div><b>124</b><small>diseños</small></div><div><b>3.2k</b><small>seguidores</small></div><div><b>182</b><small>siguiendo</small></div></div><div class="acts"><button type="button">Seguir</button><button class="ghost" type="button">Mensaje</button></div></header>
                <nav class="tabs"><a class="on" href="#">Trabajos</a><a href="#">Favoritos</a></nav>
                <div class="grid"><i></i><i></i><i></i><i></i><i></i><i></i></div></div>
            """.trimIndent(),
            cssSnippet = """
                /* Marco de teléfono reutilizable */
                .g7_profile_user{position:relative;width:320px;max-width:100%;margin:0 auto;min-height:560px;border-radius:38px;background:#0d0f18;border:1px solid #232838;box-shadow:0 30px 60px rgba(0,0,0,.55),inset 0 0 0 6px #05060b;overflow:hidden;font-family:system-ui,sans-serif;color:#eef1f8;display:flex;flex-direction:column}
                .g7_profile_user .status{display:flex;justify-content:space-between;align-items:center;padding:12px 18px 6px;font:600 .62rem/1 ui-monospace,monospace;color:#9aa3b8;letter-spacing:.04em}
                .g7_profile_user h1{margin:0;font:700 1.15rem/1.25 system-ui,sans-serif;letter-spacing:-.01em}
                .g7_profile_user h3{margin:14px 16px 8px;font:600 .68rem/1 ui-monospace,monospace;letter-spacing:.14em;text-transform:uppercase;color:#7c869c}
                .g7_profile_user .top{display:flex;align-items:center;justify-content:space-between;padding:4px 16px 12px}
                .g7_profile_user .pill{padding:4px 10px;border-radius:999px;background:#1b2030;color:#9aa3b8;font:600 .62rem/1 ui-monospace,monospace}
                .g7_profile_user .av{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#ff8b3d;color:#211005;font:800 .68rem/1 system-ui,sans-serif}
                .g7_profile_user .av.v{background:#818cf8;color:#141634}
                .g7_profile_user .av.g{background:#4ade80;color:#06281c}
                .g7_profile_user .av.y{background:#fbbf24;color:#2c1d02}
                .g7_profile_user .bar{margin-top:auto;display:flex;gap:2px;padding:8px 8px 14px;border-top:1px solid #1c2233;background:rgba(13,15,24,.9)}
                .g7_profile_user .bar a{flex:1;text-align:center;padding:9px 2px;border-radius:12px;color:#6f7a90;font:600 .66rem/1 system-ui,sans-serif;text-decoration:none}
                .g7_profile_user .bar a.on{background:#1b2030;color:#ffb37a}
                .g7_profile_user .grid{display:grid;grid-template-columns:repeat(3,1fr);gap:5px;padding:0 16px 16px}
                .g7_profile_user .grid i{display:block;border-radius:10px;aspect-ratio:1;background:linear-gradient(150deg,#1d2436,#2a3450)}
                .g7_profile_user .cta{display:block;width:calc(100% - 32px);margin:0 16px 10px;padding:14px;border:0;border-radius:16px;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#211005;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_profile_user .buy{display:flex;gap:8px;padding:12px 16px 18px;border-top:1px solid #1c2233;background:#0d0f18}
                .g7_profile_user .buy button{flex:1;padding:13px;border:0;border-radius:14px;background:#ff8b3d;color:#211005;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_profile_user .buy button.ghost{background:transparent;color:#eef1f8;border:1px solid #2a3146}
                .g7_profile_user .search{margin:0 16px 10px;padding:11px 14px;border-radius:14px;background:#161b28;border:1px solid #232838;color:#6f7a90;font:400 .82rem/1 system-ui,sans-serif}

                .sc-profile .head{display:flex;flex-direction:column;align-items:center;gap:6px;padding:8px 16px 14px;text-align:center}
                .sc-profile .head .av{width:64px;height:64px;border-radius:50%;font-size:1.15rem}
                .sc-profile h2{margin:4px 0 0;font:700 1.1rem/1.2 system-ui,sans-serif}
                .sc-profile .head p{margin:0;font:400 .76rem/1.4 system-ui,sans-serif;color:#7c869c}
                .sc-profile .stats{display:flex;gap:22px;margin:12px 0 4px}
                .sc-profile .stats b{display:block;font:800 .95rem/1 system-ui,sans-serif}
                .sc-profile .stats small{font:400 .62rem/1 system-ui,sans-serif;color:#7c869c}
                .sc-profile .acts{display:flex;gap:8px;width:100%%;margin-top:8px}
                .sc-profile .acts button{flex:1;padding:10px;border:0;border-radius:12px;background:#ff8b3d;color:#211005;font:700 .8rem/1 system-ui,sans-serif;cursor:pointer}
                .sc-profile .acts button.ghost{background:transparent;color:#eef1f8;border:1px solid #2a3146}
                .sc-profile .tabs{display:flex;gap:18px;padding:0 16px;border-bottom:1px solid #1c2233}
                .sc-profile .tabs a{padding:10px 0;color:#6f7a90;font:600 .76rem/1 system-ui,sans-serif;text-decoration:none;border-bottom:2px solid transparent}
                .sc-profile .tabs a.on{color:#eef1f8;border-bottom-color:#ff8b3d}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g7_dashboard_app",
            name = "Panel de Control",
            category = LibraryCategory.APP_SCREENS.name,
            description = "Saludo, cifra principal, gráfico y accesos rápidos.",
            variantTag = "Pantalla",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="sc-dash"><div class="status"><span>9:41</span><span>●●●</span></div>
                <header class="hi"><div><small>Buenos días</small><h1>Sara</h1></div><span class="av">SM</span></header>
                <section class="hero"><small>Ingresos del mes</small><b>18.240€</b><em>+12,4%</em><svg viewBox="0 0 200 48" preserveAspectRatio="none"><path d="M0 40 L25 30 L50 34 L75 18 L100 24 L125 12 L150 18 L175 6 L200 10 L200 48 L0 48 Z" fill="rgba(255,139,61,.22)"/><path d="M0 40 L25 30 L50 34 L75 18 L100 24 L125 12 L150 18 L175 6 L200 10" fill="none" stroke="#ff8b3d" stroke-width="2"/></svg></section>
                <div class="quick"><div><b>6</b><small>proyectos</small></div><div><b>18</b><small>guardados</small></div></div>
                <nav class="bar"><a class="on" href="#">Panel</a><a href="#">Diseños</a><a href="#">Cuenta</a></nav></div>
            """.trimIndent(),
            cssSnippet = """
                /* Marco de teléfono reutilizable */
                .g7_dashboard_app{position:relative;width:320px;max-width:100%;margin:0 auto;min-height:560px;border-radius:38px;background:#0d0f18;border:1px solid #232838;box-shadow:0 30px 60px rgba(0,0,0,.55),inset 0 0 0 6px #05060b;overflow:hidden;font-family:system-ui,sans-serif;color:#eef1f8;display:flex;flex-direction:column}
                .g7_dashboard_app .status{display:flex;justify-content:space-between;align-items:center;padding:12px 18px 6px;font:600 .62rem/1 ui-monospace,monospace;color:#9aa3b8;letter-spacing:.04em}
                .g7_dashboard_app h1{margin:0;font:700 1.15rem/1.25 system-ui,sans-serif;letter-spacing:-.01em}
                .g7_dashboard_app h3{margin:14px 16px 8px;font:600 .68rem/1 ui-monospace,monospace;letter-spacing:.14em;text-transform:uppercase;color:#7c869c}
                .g7_dashboard_app .top{display:flex;align-items:center;justify-content:space-between;padding:4px 16px 12px}
                .g7_dashboard_app .pill{padding:4px 10px;border-radius:999px;background:#1b2030;color:#9aa3b8;font:600 .62rem/1 ui-monospace,monospace}
                .g7_dashboard_app .av{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#ff8b3d;color:#211005;font:800 .68rem/1 system-ui,sans-serif}
                .g7_dashboard_app .av.v{background:#818cf8;color:#141634}
                .g7_dashboard_app .av.g{background:#4ade80;color:#06281c}
                .g7_dashboard_app .av.y{background:#fbbf24;color:#2c1d02}
                .g7_dashboard_app .bar{margin-top:auto;display:flex;gap:2px;padding:8px 8px 14px;border-top:1px solid #1c2233;background:rgba(13,15,24,.9)}
                .g7_dashboard_app .bar a{flex:1;text-align:center;padding:9px 2px;border-radius:12px;color:#6f7a90;font:600 .66rem/1 system-ui,sans-serif;text-decoration:none}
                .g7_dashboard_app .bar a.on{background:#1b2030;color:#ffb37a}
                .g7_dashboard_app .grid{display:grid;grid-template-columns:repeat(3,1fr);gap:5px;padding:0 16px 16px}
                .g7_dashboard_app .grid i{display:block;border-radius:10px;aspect-ratio:1;background:linear-gradient(150deg,#1d2436,#2a3450)}
                .g7_dashboard_app .cta{display:block;width:calc(100% - 32px);margin:0 16px 10px;padding:14px;border:0;border-radius:16px;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#211005;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_dashboard_app .buy{display:flex;gap:8px;padding:12px 16px 18px;border-top:1px solid #1c2233;background:#0d0f18}
                .g7_dashboard_app .buy button{flex:1;padding:13px;border:0;border-radius:14px;background:#ff8b3d;color:#211005;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_dashboard_app .buy button.ghost{background:transparent;color:#eef1f8;border:1px solid #2a3146}
                .g7_dashboard_app .search{margin:0 16px 10px;padding:11px 14px;border-radius:14px;background:#161b28;border:1px solid #232838;color:#6f7a90;font:400 .82rem/1 system-ui,sans-serif}

                .sc-dash .hi{display:flex;align-items:center;justify-content:space-between;padding:4px 16px 12px}
                .sc-dash .hi small{display:block;font:400 .66rem/1.3 system-ui,sans-serif;color:#7c869c}
                .sc-dash .hero{margin:0 16px;padding:16px 18px;border-radius:20px;background:linear-gradient(160deg,#1c2133,#12161f);border:1px solid #242c40;position:relative}
                .sc-dash .hero small{display:block;font:600 .58rem/1 ui-monospace,monospace;letter-spacing:.14em;text-transform:uppercase;color:#7c869c}
                .sc-dash .hero b{display:block;margin:8px 0 2px;font:800 1.7rem/1 system-ui,sans-serif}
                .sc-dash .hero em{font:700 .68rem/1 system-ui,sans-serif;font-style:normal;color:#4ade80}
                .sc-dash .hero svg{display:block;width:100%%;height:48px;margin-top:8px}
                .sc-dash .quick{display:flex;gap:9px;margin:12px 16px}
                .sc-dash .quick div{flex:1;padding:13px;border-radius:16px;background:#161b28;border:1px solid #232838}
                .sc-dash .quick b{display:block;font:800 1.2rem/1 system-ui,sans-serif}
                .sc-dash .quick small{font:400 .64rem/1 system-ui,sans-serif;color:#7c869c}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g7_chat_list",
            name = "Lista de Chats",
            category = LibraryCategory.APP_SCREENS.name,
            description = "Conversaciones con último mensaje y no leídos.",
            variantTag = "Pantalla",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="sc-chats"><div class="status"><span>9:41</span><span>●●●</span></div>
                <header class="top"><h1>Mensajes</h1><span class="pill">12 nuevos</span></header>
                <div class="search"><span>Buscar conversaciones…</span></div>
                <ul class="list"><li><span class="av">AL</span><div><b>Ana Lozano</b><small>Perfecto, lo reviso ahora</small></div><em>2</em></li><li><span class="av v">IK</span><div><b>Iker Kuri</b><small>Te paso el enlace</small></div></li><li><span class="av g">NT</span><div><b>Nora Toledo</b><small>Gracias por la ayuda 🙌</small></div></li><li><span class="av y">DC</span><div><b>Diego Cano</b><small>Nos vemos el jueves</small></div><em>5</em></li></ul>
                <nav class="bar"><a class="on" href="#">Chats</a><a href="#">Equipos</a><a href="#">Ajustes</a></nav></div>
            """.trimIndent(),
            cssSnippet = """
                /* Marco de teléfono reutilizable */
                .g7_chat_list{position:relative;width:320px;max-width:100%;margin:0 auto;min-height:560px;border-radius:38px;background:#0d0f18;border:1px solid #232838;box-shadow:0 30px 60px rgba(0,0,0,.55),inset 0 0 0 6px #05060b;overflow:hidden;font-family:system-ui,sans-serif;color:#eef1f8;display:flex;flex-direction:column}
                .g7_chat_list .status{display:flex;justify-content:space-between;align-items:center;padding:12px 18px 6px;font:600 .62rem/1 ui-monospace,monospace;color:#9aa3b8;letter-spacing:.04em}
                .g7_chat_list h1{margin:0;font:700 1.15rem/1.25 system-ui,sans-serif;letter-spacing:-.01em}
                .g7_chat_list h3{margin:14px 16px 8px;font:600 .68rem/1 ui-monospace,monospace;letter-spacing:.14em;text-transform:uppercase;color:#7c869c}
                .g7_chat_list .top{display:flex;align-items:center;justify-content:space-between;padding:4px 16px 12px}
                .g7_chat_list .pill{padding:4px 10px;border-radius:999px;background:#1b2030;color:#9aa3b8;font:600 .62rem/1 ui-monospace,monospace}
                .g7_chat_list .av{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#ff8b3d;color:#211005;font:800 .68rem/1 system-ui,sans-serif}
                .g7_chat_list .av.v{background:#818cf8;color:#141634}
                .g7_chat_list .av.g{background:#4ade80;color:#06281c}
                .g7_chat_list .av.y{background:#fbbf24;color:#2c1d02}
                .g7_chat_list .bar{margin-top:auto;display:flex;gap:2px;padding:8px 8px 14px;border-top:1px solid #1c2233;background:rgba(13,15,24,.9)}
                .g7_chat_list .bar a{flex:1;text-align:center;padding:9px 2px;border-radius:12px;color:#6f7a90;font:600 .66rem/1 system-ui,sans-serif;text-decoration:none}
                .g7_chat_list .bar a.on{background:#1b2030;color:#ffb37a}
                .g7_chat_list .grid{display:grid;grid-template-columns:repeat(3,1fr);gap:5px;padding:0 16px 16px}
                .g7_chat_list .grid i{display:block;border-radius:10px;aspect-ratio:1;background:linear-gradient(150deg,#1d2436,#2a3450)}
                .g7_chat_list .cta{display:block;width:calc(100% - 32px);margin:0 16px 10px;padding:14px;border:0;border-radius:16px;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#211005;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_chat_list .buy{display:flex;gap:8px;padding:12px 16px 18px;border-top:1px solid #1c2233;background:#0d0f18}
                .g7_chat_list .buy button{flex:1;padding:13px;border:0;border-radius:14px;background:#ff8b3d;color:#211005;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_chat_list .buy button.ghost{background:transparent;color:#eef1f8;border:1px solid #2a3146}
                .g7_chat_list .search{margin:0 16px 10px;padding:11px 14px;border-radius:14px;background:#161b28;border:1px solid #232838;color:#6f7a90;font:400 .82rem/1 system-ui,sans-serif}

                .sc-chats .list{flex:1;margin:0;padding:0 10px;list-style:none}
                .sc-chats .list li{display:flex;align-items:center;gap:11px;padding:11px 6px;border-bottom:1px solid #1a2031}
                .sc-chats .list div{flex:1}
                .sc-chats .list b{display:block;font:600 .82rem/1.3 system-ui,sans-serif}
                .sc-chats .list small{font:400 .72rem/1.3 system-ui,sans-serif;color:#6f7a90}
                .sc-chats .list em{display:grid;place-items:center;min-width:20px;height:20px;padding:0 5px;border-radius:999px;background:#ff8b3d;color:#211005;font:800 .6rem/1 system-ui,sans-serif;font-style:normal}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g7_settings_app",
            name = "Ajustes",
            category = LibraryCategory.APP_SCREENS.name,
            description = "Secciones agrupadas con interruptores y versión de la app.",
            variantTag = "Pantalla",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="sc-set"><div class="status"><span>9:41</span><span>●●●</span></div>
                <header class="top"><h1>Ajustes</h1></header>
                <section class="group"><h3>Cuenta</h3><div class="row"><span>Perfil</span><b>Mara Ríos ›</b></div><div class="row"><span>Correo</span><b>mara@correo.com ›</b></div></section>
                <section class="group"><h3>Preferencias</h3><div class="row"><span>Modo oscuro</span><i class="sw on"></i></div><div class="row"><span>Notificaciones</span><i class="sw"></i></div><div class="row"><span>Idioma</span><b>Español ›</b></div></section>
                <section class="group"><div class="row"><span>Versión</span><b>1.3 (4)</b></div></section>
                <nav class="bar"><a href="#">Panel</a><a class="on" href="#">Cuenta</a></nav></div>
            """.trimIndent(),
            cssSnippet = """
                /* Marco de teléfono reutilizable */
                .g7_settings_app{position:relative;width:320px;max-width:100%;margin:0 auto;min-height:560px;border-radius:38px;background:#0d0f18;border:1px solid #232838;box-shadow:0 30px 60px rgba(0,0,0,.55),inset 0 0 0 6px #05060b;overflow:hidden;font-family:system-ui,sans-serif;color:#eef1f8;display:flex;flex-direction:column}
                .g7_settings_app .status{display:flex;justify-content:space-between;align-items:center;padding:12px 18px 6px;font:600 .62rem/1 ui-monospace,monospace;color:#9aa3b8;letter-spacing:.04em}
                .g7_settings_app h1{margin:0;font:700 1.15rem/1.25 system-ui,sans-serif;letter-spacing:-.01em}
                .g7_settings_app h3{margin:14px 16px 8px;font:600 .68rem/1 ui-monospace,monospace;letter-spacing:.14em;text-transform:uppercase;color:#7c869c}
                .g7_settings_app .top{display:flex;align-items:center;justify-content:space-between;padding:4px 16px 12px}
                .g7_settings_app .pill{padding:4px 10px;border-radius:999px;background:#1b2030;color:#9aa3b8;font:600 .62rem/1 ui-monospace,monospace}
                .g7_settings_app .av{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#ff8b3d;color:#211005;font:800 .68rem/1 system-ui,sans-serif}
                .g7_settings_app .av.v{background:#818cf8;color:#141634}
                .g7_settings_app .av.g{background:#4ade80;color:#06281c}
                .g7_settings_app .av.y{background:#fbbf24;color:#2c1d02}
                .g7_settings_app .bar{margin-top:auto;display:flex;gap:2px;padding:8px 8px 14px;border-top:1px solid #1c2233;background:rgba(13,15,24,.9)}
                .g7_settings_app .bar a{flex:1;text-align:center;padding:9px 2px;border-radius:12px;color:#6f7a90;font:600 .66rem/1 system-ui,sans-serif;text-decoration:none}
                .g7_settings_app .bar a.on{background:#1b2030;color:#ffb37a}
                .g7_settings_app .grid{display:grid;grid-template-columns:repeat(3,1fr);gap:5px;padding:0 16px 16px}
                .g7_settings_app .grid i{display:block;border-radius:10px;aspect-ratio:1;background:linear-gradient(150deg,#1d2436,#2a3450)}
                .g7_settings_app .cta{display:block;width:calc(100% - 32px);margin:0 16px 10px;padding:14px;border:0;border-radius:16px;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#211005;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_settings_app .buy{display:flex;gap:8px;padding:12px 16px 18px;border-top:1px solid #1c2233;background:#0d0f18}
                .g7_settings_app .buy button{flex:1;padding:13px;border:0;border-radius:14px;background:#ff8b3d;color:#211005;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_settings_app .buy button.ghost{background:transparent;color:#eef1f8;border:1px solid #2a3146}
                .g7_settings_app .search{margin:0 16px 10px;padding:11px 14px;border-radius:14px;background:#161b28;border:1px solid #232838;color:#6f7a90;font:400 .82rem/1 system-ui,sans-serif}

                .sc-set .group{margin:0 16px 14px;border-radius:18px;background:#141927;border:1px solid #212838;overflow:hidden}
                .sc-set .group h3{margin:0;padding:11px 14px;border-bottom:1px solid #1c2233;background:#10141f}
                .sc-set .row{display:flex;align-items:center;justify-content:space-between;padding:13px 14px;border-bottom:1px solid #1c2233}
                .sc-set .row:last-child{border-bottom:0}
                .sc-set .row span{font:400 .84rem/1.3 system-ui,sans-serif;color:#c8cfdd}
                .sc-set .row b{font:500 .76rem/1.3 system-ui,sans-serif;color:#7c869c}
                .sc-set .sw{width:42px;height:24px;border-radius:999px;background:#2a3146;position:relative}
                .sc-set .sw::after{content:"";position:absolute;top:3px;left:3px;width:18px;height:18px;border-radius:50%%;background:#8892a6}
                .sc-set .sw.on{background:#ff8b3d}
                .sc-set .sw.on::after{left:21px;background:#fff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g7_onboarding",
            name = "Bienvenida",
            category = LibraryCategory.APP_SCREENS.name,
            description = "Tres pasos con ilustración, título y botón de avance.",
            variantTag = "Pantalla",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="sc-onb"><div class="status"><span>9:41</span><span>●●●</span></div>
                <div class="art"><span>✦</span></div>
                <div class="copy"><h1>Todo tu taller<br>en el bolsillo</h1><p>Genera, revisa y publica sin abrir el portátil.</p></div>
                <div class="dots"><i class="on"></i><i></i><i></i></div>
                <button class="cta" type="button">Empezar</button><a class="skip" href="#">Saltar</a></div>
            """.trimIndent(),
            cssSnippet = """
                /* Marco de teléfono reutilizable */
                .g7_onboarding{position:relative;width:320px;max-width:100%;margin:0 auto;min-height:560px;border-radius:38px;background:#0d0f18;border:1px solid #232838;box-shadow:0 30px 60px rgba(0,0,0,.55),inset 0 0 0 6px #05060b;overflow:hidden;font-family:system-ui,sans-serif;color:#eef1f8;display:flex;flex-direction:column}
                .g7_onboarding .status{display:flex;justify-content:space-between;align-items:center;padding:12px 18px 6px;font:600 .62rem/1 ui-monospace,monospace;color:#9aa3b8;letter-spacing:.04em}
                .g7_onboarding h1{margin:0;font:700 1.15rem/1.25 system-ui,sans-serif;letter-spacing:-.01em}
                .g7_onboarding h3{margin:14px 16px 8px;font:600 .68rem/1 ui-monospace,monospace;letter-spacing:.14em;text-transform:uppercase;color:#7c869c}
                .g7_onboarding .top{display:flex;align-items:center;justify-content:space-between;padding:4px 16px 12px}
                .g7_onboarding .pill{padding:4px 10px;border-radius:999px;background:#1b2030;color:#9aa3b8;font:600 .62rem/1 ui-monospace,monospace}
                .g7_onboarding .av{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#ff8b3d;color:#211005;font:800 .68rem/1 system-ui,sans-serif}
                .g7_onboarding .av.v{background:#818cf8;color:#141634}
                .g7_onboarding .av.g{background:#4ade80;color:#06281c}
                .g7_onboarding .av.y{background:#fbbf24;color:#2c1d02}
                .g7_onboarding .bar{margin-top:auto;display:flex;gap:2px;padding:8px 8px 14px;border-top:1px solid #1c2233;background:rgba(13,15,24,.9)}
                .g7_onboarding .bar a{flex:1;text-align:center;padding:9px 2px;border-radius:12px;color:#6f7a90;font:600 .66rem/1 system-ui,sans-serif;text-decoration:none}
                .g7_onboarding .bar a.on{background:#1b2030;color:#ffb37a}
                .g7_onboarding .grid{display:grid;grid-template-columns:repeat(3,1fr);gap:5px;padding:0 16px 16px}
                .g7_onboarding .grid i{display:block;border-radius:10px;aspect-ratio:1;background:linear-gradient(150deg,#1d2436,#2a3450)}
                .g7_onboarding .cta{display:block;width:calc(100% - 32px);margin:0 16px 10px;padding:14px;border:0;border-radius:16px;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#211005;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_onboarding .buy{display:flex;gap:8px;padding:12px 16px 18px;border-top:1px solid #1c2233;background:#0d0f18}
                .g7_onboarding .buy button{flex:1;padding:13px;border:0;border-radius:14px;background:#ff8b3d;color:#211005;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_onboarding .buy button.ghost{background:transparent;color:#eef1f8;border:1px solid #2a3146}
                .g7_onboarding .search{margin:0 16px 10px;padding:11px 14px;border-radius:14px;background:#161b28;border:1px solid #232838;color:#6f7a90;font:400 .82rem/1 system-ui,sans-serif}

                .sc-onb{display:flex;flex-direction:column;align-items:center;justify-content:center;gap:0;padding-bottom:22px}
                .sc-onb .art{display:grid;place-items:center;width:150px;height:150px;margin:20px 0 26px;border-radius:50%%;background:radial-gradient(circle at 35%% 30%%,rgba(255,154,92,.35),rgba(255,107,26,.08) 60%%,transparent 72%%);border:1px solid rgba(255,154,92,.35);font-size:3rem;color:#ffb37a}
                .sc-onb .copy{padding:0 26px;text-align:center}
                .sc-onb .copy h1{margin:0 0 12px;font:800 1.45rem/1.2 system-ui,sans-serif;letter-spacing:-.02em}
                .sc-onb .copy p{margin:0;font:400 .85rem/1.55 system-ui,sans-serif;color:#8b95a9}
                .sc-onb .dots{display:flex;gap:6px;margin:22px 0 26px}
                .sc-onb .dots i{width:7px;height:7px;border-radius:99px;background:#2a3146}
                .sc-onb .dots i.on{width:20px;background:#ff8b3d}
                .sc-onb .skip{display:block;margin-top:12px;color:#7c869c;font:600 .76rem/1 system-ui,sans-serif;text-decoration:none}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g7_pdp_product",
            name = "Detalle de Producto",
            category = LibraryCategory.APP_SCREENS.name,
            description = "Imagen, precio, variantes y acción fija abajo.",
            variantTag = "Pantalla",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="sc-pdp"><div class="status"><span>9:41</span><span>●●●</span></div>
                <div class="shot"><span>⌘</span><i class="fav">♡</i></div>
                <main><small class="cat">Accesorios</small><h1>Teclado Forja 65%</h1><div class="price"><b>89€</b><s>109€</s><em>-18%</em></div><p>Interruptores lineales, perfil bajo y carcasa de aluminio.</p><div class="opts"><span class="on">Negro</span><span>Crema</span></div></main>
                <footer class="buy"><button class="ghost" type="button">Guardar</button><button type="button">Añadir · 89€</button></footer></div>
            """.trimIndent(),
            cssSnippet = """
                /* Marco de teléfono reutilizable */
                .g7_pdp_product{position:relative;width:320px;max-width:100%;margin:0 auto;min-height:560px;border-radius:38px;background:#0d0f18;border:1px solid #232838;box-shadow:0 30px 60px rgba(0,0,0,.55),inset 0 0 0 6px #05060b;overflow:hidden;font-family:system-ui,sans-serif;color:#eef1f8;display:flex;flex-direction:column}
                .g7_pdp_product .status{display:flex;justify-content:space-between;align-items:center;padding:12px 18px 6px;font:600 .62rem/1 ui-monospace,monospace;color:#9aa3b8;letter-spacing:.04em}
                .g7_pdp_product h1{margin:0;font:700 1.15rem/1.25 system-ui,sans-serif;letter-spacing:-.01em}
                .g7_pdp_product h3{margin:14px 16px 8px;font:600 .68rem/1 ui-monospace,monospace;letter-spacing:.14em;text-transform:uppercase;color:#7c869c}
                .g7_pdp_product .top{display:flex;align-items:center;justify-content:space-between;padding:4px 16px 12px}
                .g7_pdp_product .pill{padding:4px 10px;border-radius:999px;background:#1b2030;color:#9aa3b8;font:600 .62rem/1 ui-monospace,monospace}
                .g7_pdp_product .av{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#ff8b3d;color:#211005;font:800 .68rem/1 system-ui,sans-serif}
                .g7_pdp_product .av.v{background:#818cf8;color:#141634}
                .g7_pdp_product .av.g{background:#4ade80;color:#06281c}
                .g7_pdp_product .av.y{background:#fbbf24;color:#2c1d02}
                .g7_pdp_product .bar{margin-top:auto;display:flex;gap:2px;padding:8px 8px 14px;border-top:1px solid #1c2233;background:rgba(13,15,24,.9)}
                .g7_pdp_product .bar a{flex:1;text-align:center;padding:9px 2px;border-radius:12px;color:#6f7a90;font:600 .66rem/1 system-ui,sans-serif;text-decoration:none}
                .g7_pdp_product .bar a.on{background:#1b2030;color:#ffb37a}
                .g7_pdp_product .grid{display:grid;grid-template-columns:repeat(3,1fr);gap:5px;padding:0 16px 16px}
                .g7_pdp_product .grid i{display:block;border-radius:10px;aspect-ratio:1;background:linear-gradient(150deg,#1d2436,#2a3450)}
                .g7_pdp_product .cta{display:block;width:calc(100% - 32px);margin:0 16px 10px;padding:14px;border:0;border-radius:16px;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#211005;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_pdp_product .buy{display:flex;gap:8px;padding:12px 16px 18px;border-top:1px solid #1c2233;background:#0d0f18}
                .g7_pdp_product .buy button{flex:1;padding:13px;border:0;border-radius:14px;background:#ff8b3d;color:#211005;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_pdp_product .buy button.ghost{background:transparent;color:#eef1f8;border:1px solid #2a3146}
                .g7_pdp_product .search{margin:0 16px 10px;padding:11px 14px;border-radius:14px;background:#161b28;border:1px solid #232838;color:#6f7a90;font:400 .82rem/1 system-ui,sans-serif}

                .sc-pdp .shot{position:relative;display:grid;place-items:center;height:190px;margin:0 16px 14px;border-radius:24px;background:linear-gradient(150deg,#232b3f,#141927);border:1px solid #242c40;font-size:2.4rem;color:#ffb37a}
                .sc-pdp .fav{position:absolute;top:12px;right:12px;display:grid;place-items:center;width:32px;height:32px;border-radius:50%%;background:rgba(13,15,24,.7);color:#eef1f8;font-style:normal;font-size:.9rem}
                .sc-pdp main{padding:0 16px;flex:1}
                .sc-pdp .cat{display:block;margin-bottom:6px;font:600 .58rem/1 ui-monospace,monospace;letter-spacing:.16em;text-transform:uppercase;color:#ffb37a}
                .sc-pdp .price{display:flex;align-items:baseline;gap:7px;margin:10px 0 8px}
                .sc-pdp .price b{font:800 1.4rem/1 system-ui,sans-serif}
                .sc-pdp .price s{font:400 .8rem/1 system-ui,sans-serif;color:#6f7a90}
                .sc-pdp .price em{padding:2px 7px;border-radius:999px;background:rgba(74,222,128,.16);color:#4ade80;font:700 .62rem/1 system-ui,sans-serif;font-style:normal}
                .sc-pdp main>p{margin:0 0 14px;font:400 .82rem/1.55 system-ui,sans-serif;color:#8b95a9}
                .sc-pdp .opts{display:flex;gap:8px}
                .sc-pdp .opts span{padding:9px 14px;border-radius:12px;background:#161b28;border:1px solid #232838;color:#8b95a9;font:600 .76rem/1 system-ui,sans-serif}
                .sc-pdp .opts span.on{border-color:#ff8b3d;color:#ffb37a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g7_search_discover",
            name = "Buscar y Descubrir",
            category = LibraryCategory.APP_SCREENS.name,
            description = "Buscador, filtros por chips y resultados en cuadrícula.",
            variantTag = "Pantalla",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="sc-search"><div class="status"><span>9:41</span><span>●●●</span></div>
                <div class="search"><span>Buscar diseños…</span></div>
                <div class="chips"><span class="on">Todo</span><span>Glass</span><span>Robots</span><span>Oscuro</span></div>
                <h3>Recomendado para ti</h3>
                <div class="grid"><i></i><i></i><i></i><i></i><i></i><i></i></div>
                <nav class="bar"><a href="#">Inicio</a><a class="on" href="#">Buscar</a><a href="#">Yo</a></nav></div>
            """.trimIndent(),
            cssSnippet = """
                /* Marco de teléfono reutilizable */
                .g7_search_discover{position:relative;width:320px;max-width:100%;margin:0 auto;min-height:560px;border-radius:38px;background:#0d0f18;border:1px solid #232838;box-shadow:0 30px 60px rgba(0,0,0,.55),inset 0 0 0 6px #05060b;overflow:hidden;font-family:system-ui,sans-serif;color:#eef1f8;display:flex;flex-direction:column}
                .g7_search_discover .status{display:flex;justify-content:space-between;align-items:center;padding:12px 18px 6px;font:600 .62rem/1 ui-monospace,monospace;color:#9aa3b8;letter-spacing:.04em}
                .g7_search_discover h1{margin:0;font:700 1.15rem/1.25 system-ui,sans-serif;letter-spacing:-.01em}
                .g7_search_discover h3{margin:14px 16px 8px;font:600 .68rem/1 ui-monospace,monospace;letter-spacing:.14em;text-transform:uppercase;color:#7c869c}
                .g7_search_discover .top{display:flex;align-items:center;justify-content:space-between;padding:4px 16px 12px}
                .g7_search_discover .pill{padding:4px 10px;border-radius:999px;background:#1b2030;color:#9aa3b8;font:600 .62rem/1 ui-monospace,monospace}
                .g7_search_discover .av{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#ff8b3d;color:#211005;font:800 .68rem/1 system-ui,sans-serif}
                .g7_search_discover .av.v{background:#818cf8;color:#141634}
                .g7_search_discover .av.g{background:#4ade80;color:#06281c}
                .g7_search_discover .av.y{background:#fbbf24;color:#2c1d02}
                .g7_search_discover .bar{margin-top:auto;display:flex;gap:2px;padding:8px 8px 14px;border-top:1px solid #1c2233;background:rgba(13,15,24,.9)}
                .g7_search_discover .bar a{flex:1;text-align:center;padding:9px 2px;border-radius:12px;color:#6f7a90;font:600 .66rem/1 system-ui,sans-serif;text-decoration:none}
                .g7_search_discover .bar a.on{background:#1b2030;color:#ffb37a}
                .g7_search_discover .grid{display:grid;grid-template-columns:repeat(3,1fr);gap:5px;padding:0 16px 16px}
                .g7_search_discover .grid i{display:block;border-radius:10px;aspect-ratio:1;background:linear-gradient(150deg,#1d2436,#2a3450)}
                .g7_search_discover .cta{display:block;width:calc(100% - 32px);margin:0 16px 10px;padding:14px;border:0;border-radius:16px;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#211005;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_search_discover .buy{display:flex;gap:8px;padding:12px 16px 18px;border-top:1px solid #1c2233;background:#0d0f18}
                .g7_search_discover .buy button{flex:1;padding:13px;border:0;border-radius:14px;background:#ff8b3d;color:#211005;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_search_discover .buy button.ghost{background:transparent;color:#eef1f8;border:1px solid #2a3146}
                .g7_search_discover .search{margin:0 16px 10px;padding:11px 14px;border-radius:14px;background:#161b28;border:1px solid #232838;color:#6f7a90;font:400 .82rem/1 system-ui,sans-serif}

                .sc-search .chips{display:flex;gap:7px;padding:0 16px 4px;overflow-x:auto}
                .sc-search .chips span{flex:0 0 auto;padding:7px 13px;border-radius:999px;background:#161b28;border:1px solid #232838;color:#8b95a9;font:600 .72rem/1 system-ui,sans-serif}
                .sc-search .chips span.on{background:#ff8b3d;border-color:#ff8b3d;color:#211005}
                .sc-search .grid{flex:1}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g7_wallet",
            name = "Cartera y Movimientos",
            category = LibraryCategory.APP_SCREENS.name,
            description = "Saldo, tarjeta y últimos movimientos con signo.",
            variantTag = "Pantalla",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="sc-wallet"><div class="status"><span>9:41</span><span>●●●</span></div>
                <header class="top"><h1>Cartera</h1><span class="pill">€ EUR</span></header>
                <section class="card"><small>Saldo disponible</small><b>1.284,50€</b><div class="num">···· 4821</div></section>
                <h3>Últimos movimientos</h3>
                <ul class="moves"><li><span class="ic">↓</span><div><b>Suscripción Forja</b><small>Hoy · 10:42</small></div><em class="out">-19,00€</em></li><li><span class="ic in">↑</span><div><b>Cliente Kernel</b><small>Ayer · 18:03</small></div><em class="in">+840,00€</em></li><li><span class="ic">↓</span><div><b>Dominio forja.app</b><small>Lun · 09:12</small></div><em class="out">-12,00€</em></li></ul>
                <nav class="bar"><a class="on" href="#">Cartera</a><a href="#">Enviar</a><a href="#">Yo</a></nav></div>
            """.trimIndent(),
            cssSnippet = """
                /* Marco de teléfono reutilizable */
                .g7_wallet{position:relative;width:320px;max-width:100%;margin:0 auto;min-height:560px;border-radius:38px;background:#0d0f18;border:1px solid #232838;box-shadow:0 30px 60px rgba(0,0,0,.55),inset 0 0 0 6px #05060b;overflow:hidden;font-family:system-ui,sans-serif;color:#eef1f8;display:flex;flex-direction:column}
                .g7_wallet .status{display:flex;justify-content:space-between;align-items:center;padding:12px 18px 6px;font:600 .62rem/1 ui-monospace,monospace;color:#9aa3b8;letter-spacing:.04em}
                .g7_wallet h1{margin:0;font:700 1.15rem/1.25 system-ui,sans-serif;letter-spacing:-.01em}
                .g7_wallet h3{margin:14px 16px 8px;font:600 .68rem/1 ui-monospace,monospace;letter-spacing:.14em;text-transform:uppercase;color:#7c869c}
                .g7_wallet .top{display:flex;align-items:center;justify-content:space-between;padding:4px 16px 12px}
                .g7_wallet .pill{padding:4px 10px;border-radius:999px;background:#1b2030;color:#9aa3b8;font:600 .62rem/1 ui-monospace,monospace}
                .g7_wallet .av{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#ff8b3d;color:#211005;font:800 .68rem/1 system-ui,sans-serif}
                .g7_wallet .av.v{background:#818cf8;color:#141634}
                .g7_wallet .av.g{background:#4ade80;color:#06281c}
                .g7_wallet .av.y{background:#fbbf24;color:#2c1d02}
                .g7_wallet .bar{margin-top:auto;display:flex;gap:2px;padding:8px 8px 14px;border-top:1px solid #1c2233;background:rgba(13,15,24,.9)}
                .g7_wallet .bar a{flex:1;text-align:center;padding:9px 2px;border-radius:12px;color:#6f7a90;font:600 .66rem/1 system-ui,sans-serif;text-decoration:none}
                .g7_wallet .bar a.on{background:#1b2030;color:#ffb37a}
                .g7_wallet .grid{display:grid;grid-template-columns:repeat(3,1fr);gap:5px;padding:0 16px 16px}
                .g7_wallet .grid i{display:block;border-radius:10px;aspect-ratio:1;background:linear-gradient(150deg,#1d2436,#2a3450)}
                .g7_wallet .cta{display:block;width:calc(100% - 32px);margin:0 16px 10px;padding:14px;border:0;border-radius:16px;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#211005;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_wallet .buy{display:flex;gap:8px;padding:12px 16px 18px;border-top:1px solid #1c2233;background:#0d0f18}
                .g7_wallet .buy button{flex:1;padding:13px;border:0;border-radius:14px;background:#ff8b3d;color:#211005;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_wallet .buy button.ghost{background:transparent;color:#eef1f8;border:1px solid #2a3146}
                .g7_wallet .search{margin:0 16px 10px;padding:11px 14px;border-radius:14px;background:#161b28;border:1px solid #232838;color:#6f7a90;font:400 .82rem/1 system-ui,sans-serif}

                .sc-wallet .card{margin:0 16px 6px;padding:18px;border-radius:22px;background:linear-gradient(150deg,#ff9a5c,#e2560f);color:#211005;box-shadow:0 16px 32px rgba(226,86,15,.32)}
                .sc-wallet .card small{font:600 .58rem/1 ui-monospace,monospace;letter-spacing:.14em;text-transform:uppercase;opacity:.75}
                .sc-wallet .card b{display:block;margin:10px 0 14px;font:800 1.7rem/1 system-ui,sans-serif}
                .sc-wallet .num{font:600 .76rem/1 ui-monospace,monospace;letter-spacing:.16em;opacity:.8}
                .sc-wallet .moves{flex:1;margin:0;padding:0 16px;list-style:none}
                .sc-wallet .moves li{display:flex;align-items:center;gap:11px;padding:11px 0;border-bottom:1px solid #1a2031}
                .sc-wallet .ic{display:grid;place-items:center;width:34px;height:34px;border-radius:12px;background:#1b2030;color:#ff8b3d;font-style:normal}
                .sc-wallet .ic.in{color:#4ade80}
                .sc-wallet .moves div{flex:1}
                .sc-wallet .moves b{display:block;font:600 .8rem/1.3 system-ui,sans-serif}
                .sc-wallet .moves small{font:400 .66rem/1.3 system-ui,sans-serif;color:#6f7a90}
                .sc-wallet .moves em{font:700 .78rem/1 system-ui,sans-serif;font-style:normal;color:#eef1f8}
                .sc-wallet .moves em.out{color:#f87171}
                .sc-wallet .moves em.in{color:#4ade80}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g7_music_player",
            name = "Reproductor de Música",
            category = LibraryCategory.APP_SCREENS.name,
            description = "Portada, progreso, controles y cola de reproducción.",
            variantTag = "Pantalla",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="sc-music"><div class="status"><span>9:41</span><span>●●●</span></div>
                <div class="art"><span>♪</span></div>
                <div class="meta"><h1>Compilar de noche</h1><p>Los Agentes</p></div>
                <div class="prog"><i></i><div class="times"><span>1:24</span><span>3:48</span></div></div>
                <div class="ctrl"><span>⏮</span><span class="play">▶</span><span>⏭</span></div>
                <div class="queue"><small>Siguiente · Despliegue</small></div></div>
            """.trimIndent(),
            cssSnippet = """
                /* Marco de teléfono reutilizable */
                .g7_music_player{position:relative;width:320px;max-width:100%;margin:0 auto;min-height:560px;border-radius:38px;background:#0d0f18;border:1px solid #232838;box-shadow:0 30px 60px rgba(0,0,0,.55),inset 0 0 0 6px #05060b;overflow:hidden;font-family:system-ui,sans-serif;color:#eef1f8;display:flex;flex-direction:column}
                .g7_music_player .status{display:flex;justify-content:space-between;align-items:center;padding:12px 18px 6px;font:600 .62rem/1 ui-monospace,monospace;color:#9aa3b8;letter-spacing:.04em}
                .g7_music_player h1{margin:0;font:700 1.15rem/1.25 system-ui,sans-serif;letter-spacing:-.01em}
                .g7_music_player h3{margin:14px 16px 8px;font:600 .68rem/1 ui-monospace,monospace;letter-spacing:.14em;text-transform:uppercase;color:#7c869c}
                .g7_music_player .top{display:flex;align-items:center;justify-content:space-between;padding:4px 16px 12px}
                .g7_music_player .pill{padding:4px 10px;border-radius:999px;background:#1b2030;color:#9aa3b8;font:600 .62rem/1 ui-monospace,monospace}
                .g7_music_player .av{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#ff8b3d;color:#211005;font:800 .68rem/1 system-ui,sans-serif}
                .g7_music_player .av.v{background:#818cf8;color:#141634}
                .g7_music_player .av.g{background:#4ade80;color:#06281c}
                .g7_music_player .av.y{background:#fbbf24;color:#2c1d02}
                .g7_music_player .bar{margin-top:auto;display:flex;gap:2px;padding:8px 8px 14px;border-top:1px solid #1c2233;background:rgba(13,15,24,.9)}
                .g7_music_player .bar a{flex:1;text-align:center;padding:9px 2px;border-radius:12px;color:#6f7a90;font:600 .66rem/1 system-ui,sans-serif;text-decoration:none}
                .g7_music_player .bar a.on{background:#1b2030;color:#ffb37a}
                .g7_music_player .grid{display:grid;grid-template-columns:repeat(3,1fr);gap:5px;padding:0 16px 16px}
                .g7_music_player .grid i{display:block;border-radius:10px;aspect-ratio:1;background:linear-gradient(150deg,#1d2436,#2a3450)}
                .g7_music_player .cta{display:block;width:calc(100% - 32px);margin:0 16px 10px;padding:14px;border:0;border-radius:16px;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#211005;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_music_player .buy{display:flex;gap:8px;padding:12px 16px 18px;border-top:1px solid #1c2233;background:#0d0f18}
                .g7_music_player .buy button{flex:1;padding:13px;border:0;border-radius:14px;background:#ff8b3d;color:#211005;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_music_player .buy button.ghost{background:transparent;color:#eef1f8;border:1px solid #2a3146}
                .g7_music_player .search{margin:0 16px 10px;padding:11px 14px;border-radius:14px;background:#161b28;border:1px solid #232838;color:#6f7a90;font:400 .82rem/1 system-ui,sans-serif}

                .sc-music{display:flex;flex-direction:column;align-items:center;padding-bottom:22px}
                .sc-music .art{display:grid;place-items:center;width:200px;height:200px;margin:12px 0 22px;border-radius:28px;background:linear-gradient(150deg,#4c1d95,#1e1b4b);box-shadow:0 24px 44px rgba(76,29,149,.45);font-size:3rem;color:#c4b5fd}
                .sc-music .meta{text-align:center}
                .sc-music .meta h1{margin:0 0 6px;font:700 1.1rem/1.25 system-ui,sans-serif}
                .sc-music .meta p{margin:0;font:400 .78rem/1.3 system-ui,sans-serif;color:#8b95a9}
                .sc-music .prog{width:calc(100%% - 48px);margin:22px 0 6px}
                .sc-music .prog i{display:block;width:38%%;height:4px;border-radius:99px;background:#ff8b3d}
                .sc-music .times{display:flex;justify-content:space-between;margin-top:7px;font:500 .6rem/1 ui-monospace,monospace;color:#6f7a90}
                .sc-music .ctrl{display:flex;align-items:center;gap:26px;margin-top:6px;font-size:1.2rem;color:#eef1f8}
                .sc-music .ctrl .play{display:grid;place-items:center;width:56px;height:56px;border-radius:50%%;background:#ff8b3d;color:#211005;font-size:1.1rem}
                .sc-music .queue{margin-top:20px;font:600 .7rem/1 system-ui,sans-serif;color:#6f7a90}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g7_calendar",
            name = "Calendario",
            category = LibraryCategory.APP_SCREENS.name,
            description = "Semana en columnas, eventos y día activo.",
            variantTag = "Pantalla",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="sc-cal"><div class="status"><span>9:41</span><span>●●●</span></div>
                <header class="top"><h1>Noviembre</h1><span class="pill">Semana 48</span></header>
                <div class="week"><span>L<br>24</span><span>T<br>25</span><span class="on">X<br>26</span><span>J<br>27</span><span>V<br>28</span></div>
                <div class="events"><article><small>09:00</small><b>Sprint review</b><em>30 min</em></article><article><small>12:30</small><b>Comida con Nora</b><em>1 h</em></article><article class="hot"><small>16:00</small><b>Publicar v1.3</b><em>2 h</em></article></div>
                <nav class="bar"><a class="on" href="#">Agenda</a><a href="#">Tareas</a></nav></div>
            """.trimIndent(),
            cssSnippet = """
                /* Marco de teléfono reutilizable */
                .g7_calendar{position:relative;width:320px;max-width:100%;margin:0 auto;min-height:560px;border-radius:38px;background:#0d0f18;border:1px solid #232838;box-shadow:0 30px 60px rgba(0,0,0,.55),inset 0 0 0 6px #05060b;overflow:hidden;font-family:system-ui,sans-serif;color:#eef1f8;display:flex;flex-direction:column}
                .g7_calendar .status{display:flex;justify-content:space-between;align-items:center;padding:12px 18px 6px;font:600 .62rem/1 ui-monospace,monospace;color:#9aa3b8;letter-spacing:.04em}
                .g7_calendar h1{margin:0;font:700 1.15rem/1.25 system-ui,sans-serif;letter-spacing:-.01em}
                .g7_calendar h3{margin:14px 16px 8px;font:600 .68rem/1 ui-monospace,monospace;letter-spacing:.14em;text-transform:uppercase;color:#7c869c}
                .g7_calendar .top{display:flex;align-items:center;justify-content:space-between;padding:4px 16px 12px}
                .g7_calendar .pill{padding:4px 10px;border-radius:999px;background:#1b2030;color:#9aa3b8;font:600 .62rem/1 ui-monospace,monospace}
                .g7_calendar .av{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#ff8b3d;color:#211005;font:800 .68rem/1 system-ui,sans-serif}
                .g7_calendar .av.v{background:#818cf8;color:#141634}
                .g7_calendar .av.g{background:#4ade80;color:#06281c}
                .g7_calendar .av.y{background:#fbbf24;color:#2c1d02}
                .g7_calendar .bar{margin-top:auto;display:flex;gap:2px;padding:8px 8px 14px;border-top:1px solid #1c2233;background:rgba(13,15,24,.9)}
                .g7_calendar .bar a{flex:1;text-align:center;padding:9px 2px;border-radius:12px;color:#6f7a90;font:600 .66rem/1 system-ui,sans-serif;text-decoration:none}
                .g7_calendar .bar a.on{background:#1b2030;color:#ffb37a}
                .g7_calendar .grid{display:grid;grid-template-columns:repeat(3,1fr);gap:5px;padding:0 16px 16px}
                .g7_calendar .grid i{display:block;border-radius:10px;aspect-ratio:1;background:linear-gradient(150deg,#1d2436,#2a3450)}
                .g7_calendar .cta{display:block;width:calc(100% - 32px);margin:0 16px 10px;padding:14px;border:0;border-radius:16px;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#211005;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_calendar .buy{display:flex;gap:8px;padding:12px 16px 18px;border-top:1px solid #1c2233;background:#0d0f18}
                .g7_calendar .buy button{flex:1;padding:13px;border:0;border-radius:14px;background:#ff8b3d;color:#211005;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_calendar .buy button.ghost{background:transparent;color:#eef1f8;border:1px solid #2a3146}
                .g7_calendar .search{margin:0 16px 10px;padding:11px 14px;border-radius:14px;background:#161b28;border:1px solid #232838;color:#6f7a90;font:400 .82rem/1 system-ui,sans-serif}

                .sc-cal .week{display:flex;gap:5px;padding:0 16px 12px}
                .sc-cal .week span{flex:1;padding:9px 0;border-radius:14px;background:#141927;border:1px solid #212838;text-align:center;font:600 .62rem/1.5 ui-monospace,monospace;color:#7c869c}
                .sc-cal .week span.on{background:#ff8b3d;border-color:#ff8b3d;color:#211005}
                .sc-cal .events{flex:1;padding:0 16px;display:flex;flex-direction:column;gap:9px}
                .sc-cal .events article{padding:13px;border-radius:16px;background:#141927;border:1px solid #212838;border-left:3px solid #818cf8}
                .sc-cal .events article.hot{border-left-color:#ff8b3d}
                .sc-cal .events small{display:block;font:600 .58rem/1 ui-monospace,monospace;color:#7c869c;margin-bottom:5px}
                .sc-cal .events b{display:block;font:600 .82rem/1.3 system-ui,sans-serif}
                .sc-cal .events em{font:400 .66rem/1.3 system-ui,sans-serif;color:#6f7a90;font-style:normal}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g7_cart_checkout",
            name = "Carrito y Pago",
            category = LibraryCategory.APP_SCREENS.name,
            description = "Artículos, resumen con envío y botón de pago fijo.",
            variantTag = "Pantalla",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="sc-cart"><div class="status"><span>9:41</span><span>●●●</span></div>
                <header class="top"><h1>Carrito · 3</h1></header>
                <ul class="items"><li><i></i><div><b>Teclado Forja 65%</b><small>Negro</small></div><em>89€</em></li><li><i></i><div><b>Alfomblilla XL</b><small>Gris</small></div><em>24€</em></li><li><i></i><div><b>Cable trenzado</b><small>1 m</small></div><em>12€</em></li></ul>
                <div class="sum"><div><span>Subtotal</span><b>125€</b></div><div><span>Envío</span><b>Gratis</b></div><div class="tot"><span>Total</span><b>125€</b></div></div>
                <footer class="buy"><button type="button">Pagar 125€</button></footer></div>
            """.trimIndent(),
            cssSnippet = """
                /* Marco de teléfono reutilizable */
                .g7_cart_checkout{position:relative;width:320px;max-width:100%;margin:0 auto;min-height:560px;border-radius:38px;background:#0d0f18;border:1px solid #232838;box-shadow:0 30px 60px rgba(0,0,0,.55),inset 0 0 0 6px #05060b;overflow:hidden;font-family:system-ui,sans-serif;color:#eef1f8;display:flex;flex-direction:column}
                .g7_cart_checkout .status{display:flex;justify-content:space-between;align-items:center;padding:12px 18px 6px;font:600 .62rem/1 ui-monospace,monospace;color:#9aa3b8;letter-spacing:.04em}
                .g7_cart_checkout h1{margin:0;font:700 1.15rem/1.25 system-ui,sans-serif;letter-spacing:-.01em}
                .g7_cart_checkout h3{margin:14px 16px 8px;font:600 .68rem/1 ui-monospace,monospace;letter-spacing:.14em;text-transform:uppercase;color:#7c869c}
                .g7_cart_checkout .top{display:flex;align-items:center;justify-content:space-between;padding:4px 16px 12px}
                .g7_cart_checkout .pill{padding:4px 10px;border-radius:999px;background:#1b2030;color:#9aa3b8;font:600 .62rem/1 ui-monospace,monospace}
                .g7_cart_checkout .av{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#ff8b3d;color:#211005;font:800 .68rem/1 system-ui,sans-serif}
                .g7_cart_checkout .av.v{background:#818cf8;color:#141634}
                .g7_cart_checkout .av.g{background:#4ade80;color:#06281c}
                .g7_cart_checkout .av.y{background:#fbbf24;color:#2c1d02}
                .g7_cart_checkout .bar{margin-top:auto;display:flex;gap:2px;padding:8px 8px 14px;border-top:1px solid #1c2233;background:rgba(13,15,24,.9)}
                .g7_cart_checkout .bar a{flex:1;text-align:center;padding:9px 2px;border-radius:12px;color:#6f7a90;font:600 .66rem/1 system-ui,sans-serif;text-decoration:none}
                .g7_cart_checkout .bar a.on{background:#1b2030;color:#ffb37a}
                .g7_cart_checkout .grid{display:grid;grid-template-columns:repeat(3,1fr);gap:5px;padding:0 16px 16px}
                .g7_cart_checkout .grid i{display:block;border-radius:10px;aspect-ratio:1;background:linear-gradient(150deg,#1d2436,#2a3450)}
                .g7_cart_checkout .cta{display:block;width:calc(100% - 32px);margin:0 16px 10px;padding:14px;border:0;border-radius:16px;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#211005;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_cart_checkout .buy{display:flex;gap:8px;padding:12px 16px 18px;border-top:1px solid #1c2233;background:#0d0f18}
                .g7_cart_checkout .buy button{flex:1;padding:13px;border:0;border-radius:14px;background:#ff8b3d;color:#211005;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_cart_checkout .buy button.ghost{background:transparent;color:#eef1f8;border:1px solid #2a3146}
                .g7_cart_checkout .search{margin:0 16px 10px;padding:11px 14px;border-radius:14px;background:#161b28;border:1px solid #232838;color:#6f7a90;font:400 .82rem/1 system-ui,sans-serif}

                .sc-cart .items{flex:1;margin:0;padding:0 16px;list-style:none}
                .sc-cart .items li{display:flex;align-items:center;gap:11px;padding:12px 0;border-bottom:1px solid #1a2031}
                .sc-cart .items i{width:46px;height:46px;border-radius:14px;background:linear-gradient(150deg,#232b3f,#141927);border:1px solid #242c40}
                .sc-cart .items div{flex:1}
                .sc-cart .items b{display:block;font:600 .8rem/1.3 system-ui,sans-serif}
                .sc-cart .items small{font:400 .66rem/1.3 system-ui,sans-serif;color:#6f7a90}
                .sc-cart .items em{font:700 .8rem/1 system-ui,sans-serif;font-style:normal}
                .sc-cart .sum{margin:12px 16px;padding:14px 16px;border-radius:18px;background:#141927;border:1px solid #212838}
                .sc-cart .sum div{display:flex;justify-content:space-between;padding:5px 0;font:400 .78rem/1.4 system-ui,sans-serif;color:#8b95a9}
                .sc-cart .sum b{color:#eef1f8;font-weight:600}
                .sc-cart .sum .tot{padding-top:9px;margin-top:5px;border-top:1px solid #212838}
                .sc-cart .sum .tot span{color:#eef1f8;font-weight:600}
                .sc-cart .sum .tot b{font:800 1rem/1.3 system-ui,sans-serif;color:#ffb37a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g7_notifications",
            name = "Notificaciones",
            category = LibraryCategory.APP_SCREENS.name,
            description = "Agrupadas por Hoy y Ayer con estados leído.",
            variantTag = "Pantalla",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="sc-notif"><div class="status"><span>9:41</span><span>●●●</span></div>
                <header class="top"><h1>Avisos</h1><span class="pill">3 sin leer</span></header>
                <h3>Hoy</h3>
                <ul><li class="un"><span class="ic">✦</span><div><b>125 diseños nuevos</b><small>Hace 5 min · Biblioteca</small></div></li><li class="un"><span class="ic">⬆</span><div><b>v1.3 disponible</b><small>Hace 1 h · Sistema</small></div></li></ul>
                <h3>Ayer</h3>
                <ul><li><span class="ic">💬</span><div><b>Ana respondió</b><small>21:04 · Chats</small></div></li><li><span class="ic">♡</span><div><b>31 me gusta</b><small>18:40 · Perfil</small></div></li></ul>
                <nav class="bar"><a href="#">Inicio</a><a class="on" href="#">Avisos</a><a href="#">Yo</a></nav></div>
            """.trimIndent(),
            cssSnippet = """
                /* Marco de teléfono reutilizable */
                .g7_notifications{position:relative;width:320px;max-width:100%;margin:0 auto;min-height:560px;border-radius:38px;background:#0d0f18;border:1px solid #232838;box-shadow:0 30px 60px rgba(0,0,0,.55),inset 0 0 0 6px #05060b;overflow:hidden;font-family:system-ui,sans-serif;color:#eef1f8;display:flex;flex-direction:column}
                .g7_notifications .status{display:flex;justify-content:space-between;align-items:center;padding:12px 18px 6px;font:600 .62rem/1 ui-monospace,monospace;color:#9aa3b8;letter-spacing:.04em}
                .g7_notifications h1{margin:0;font:700 1.15rem/1.25 system-ui,sans-serif;letter-spacing:-.01em}
                .g7_notifications h3{margin:14px 16px 8px;font:600 .68rem/1 ui-monospace,monospace;letter-spacing:.14em;text-transform:uppercase;color:#7c869c}
                .g7_notifications .top{display:flex;align-items:center;justify-content:space-between;padding:4px 16px 12px}
                .g7_notifications .pill{padding:4px 10px;border-radius:999px;background:#1b2030;color:#9aa3b8;font:600 .62rem/1 ui-monospace,monospace}
                .g7_notifications .av{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#ff8b3d;color:#211005;font:800 .68rem/1 system-ui,sans-serif}
                .g7_notifications .av.v{background:#818cf8;color:#141634}
                .g7_notifications .av.g{background:#4ade80;color:#06281c}
                .g7_notifications .av.y{background:#fbbf24;color:#2c1d02}
                .g7_notifications .bar{margin-top:auto;display:flex;gap:2px;padding:8px 8px 14px;border-top:1px solid #1c2233;background:rgba(13,15,24,.9)}
                .g7_notifications .bar a{flex:1;text-align:center;padding:9px 2px;border-radius:12px;color:#6f7a90;font:600 .66rem/1 system-ui,sans-serif;text-decoration:none}
                .g7_notifications .bar a.on{background:#1b2030;color:#ffb37a}
                .g7_notifications .grid{display:grid;grid-template-columns:repeat(3,1fr);gap:5px;padding:0 16px 16px}
                .g7_notifications .grid i{display:block;border-radius:10px;aspect-ratio:1;background:linear-gradient(150deg,#1d2436,#2a3450)}
                .g7_notifications .cta{display:block;width:calc(100% - 32px);margin:0 16px 10px;padding:14px;border:0;border-radius:16px;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#211005;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_notifications .buy{display:flex;gap:8px;padding:12px 16px 18px;border-top:1px solid #1c2233;background:#0d0f18}
                .g7_notifications .buy button{flex:1;padding:13px;border:0;border-radius:14px;background:#ff8b3d;color:#211005;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_notifications .buy button.ghost{background:transparent;color:#eef1f8;border:1px solid #2a3146}
                .g7_notifications .search{margin:0 16px 10px;padding:11px 14px;border-radius:14px;background:#161b28;border:1px solid #232838;color:#6f7a90;font:400 .82rem/1 system-ui,sans-serif}

                .sc-notif ul{flex:0 0 auto;margin:0;padding:0 16px;list-style:none}
                .sc-notif li{display:flex;align-items:center;gap:11px;padding:12px 0;border-bottom:1px solid #1a2031}
                .sc-notif li .ic{display:grid;place-items:center;width:34px;height:34px;border-radius:12px;background:#1b2030;color:#ff8b3d;font-size:.85rem}
                .sc-notif li.un{position:relative}
                .sc-notif li.un::after{content:"";position:absolute;left:-8px;top:50%%;width:5px;height:5px;margin-top:-2px;border-radius:50%%;background:#ff8b3d}
                .sc-notif li div{flex:1}
                .sc-notif b{display:block;font:600 .8rem/1.3 system-ui,sans-serif}
                .sc-notif small{font:400 .66rem/1.3 system-ui,sans-serif;color:#6f7a90}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g7_map_nearby",
            name = "Mapa y Cerca de Ti",
            category = LibraryCategory.APP_SCREENS.name,
            description = "Mapa esquemático, lista de lugares y radio.",
            variantTag = "Pantalla",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="sc-map"><div class="status"><span>9:41</span><span>●●●</span></div>
                <div class="canvas"><i class="pin a"></i><i class="pin b"></i><i class="pin c"></i><span class="me"></span><div class="radius"></div></div>
                <div class="sheet"><h1>3 sitios cerca</h1><ul><li><b>Taller Forja</b><small>320 m · abierto</small></li><li><b>Papelería Norte</b><small>640 m · cierra 20:00</small></li><li><b>Café Kernel</b><small>1,1 km · abierto</small></li></ul></div></div>
            """.trimIndent(),
            cssSnippet = """
                /* Marco de teléfono reutilizable */
                .g7_map_nearby{position:relative;width:320px;max-width:100%;margin:0 auto;min-height:560px;border-radius:38px;background:#0d0f18;border:1px solid #232838;box-shadow:0 30px 60px rgba(0,0,0,.55),inset 0 0 0 6px #05060b;overflow:hidden;font-family:system-ui,sans-serif;color:#eef1f8;display:flex;flex-direction:column}
                .g7_map_nearby .status{display:flex;justify-content:space-between;align-items:center;padding:12px 18px 6px;font:600 .62rem/1 ui-monospace,monospace;color:#9aa3b8;letter-spacing:.04em}
                .g7_map_nearby h1{margin:0;font:700 1.15rem/1.25 system-ui,sans-serif;letter-spacing:-.01em}
                .g7_map_nearby h3{margin:14px 16px 8px;font:600 .68rem/1 ui-monospace,monospace;letter-spacing:.14em;text-transform:uppercase;color:#7c869c}
                .g7_map_nearby .top{display:flex;align-items:center;justify-content:space-between;padding:4px 16px 12px}
                .g7_map_nearby .pill{padding:4px 10px;border-radius:999px;background:#1b2030;color:#9aa3b8;font:600 .62rem/1 ui-monospace,monospace}
                .g7_map_nearby .av{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#ff8b3d;color:#211005;font:800 .68rem/1 system-ui,sans-serif}
                .g7_map_nearby .av.v{background:#818cf8;color:#141634}
                .g7_map_nearby .av.g{background:#4ade80;color:#06281c}
                .g7_map_nearby .av.y{background:#fbbf24;color:#2c1d02}
                .g7_map_nearby .bar{margin-top:auto;display:flex;gap:2px;padding:8px 8px 14px;border-top:1px solid #1c2233;background:rgba(13,15,24,.9)}
                .g7_map_nearby .bar a{flex:1;text-align:center;padding:9px 2px;border-radius:12px;color:#6f7a90;font:600 .66rem/1 system-ui,sans-serif;text-decoration:none}
                .g7_map_nearby .bar a.on{background:#1b2030;color:#ffb37a}
                .g7_map_nearby .grid{display:grid;grid-template-columns:repeat(3,1fr);gap:5px;padding:0 16px 16px}
                .g7_map_nearby .grid i{display:block;border-radius:10px;aspect-ratio:1;background:linear-gradient(150deg,#1d2436,#2a3450)}
                .g7_map_nearby .cta{display:block;width:calc(100% - 32px);margin:0 16px 10px;padding:14px;border:0;border-radius:16px;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#211005;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_map_nearby .buy{display:flex;gap:8px;padding:12px 16px 18px;border-top:1px solid #1c2233;background:#0d0f18}
                .g7_map_nearby .buy button{flex:1;padding:13px;border:0;border-radius:14px;background:#ff8b3d;color:#211005;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_map_nearby .buy button.ghost{background:transparent;color:#eef1f8;border:1px solid #2a3146}
                .g7_map_nearby .search{margin:0 16px 10px;padding:11px 14px;border-radius:14px;background:#161b28;border:1px solid #232838;color:#6f7a90;font:400 .82rem/1 system-ui,sans-serif}

                .sc-map .canvas{position:relative;height:250px;margin:0 16px;border-radius:22px;background:repeating-linear-gradient(90deg,#161b28 0 22px,#1a2031 22px 23px),repeating-linear-gradient(0deg,#161b28 0 22px,#1a2031 22px 23px);border:1px solid #232838;overflow:hidden}
                .sc-map .radius{position:absolute;left:50%%;top:50%%;width:150px;height:150px;margin:-75px 0 0 -75px;border-radius:50%%;background:rgba(255,139,61,.1);border:1px dashed rgba(255,139,61,.45)}
                .sc-map .me{position:absolute;left:50%%;top:50%%;width:14px;height:14px;margin:-7px 0 0 -7px;border-radius:50%%;background:#ff8b3d;box-shadow:0 0 0 5px rgba(255,139,61,.25)}
                .sc-map .pin{position:absolute;width:12px;height:12px;border-radius:50%% 50%% 50%% 2px;background:#818cf8;transform:rotate(45deg)}
                .sc-map .pin.a{left:24%%;top:30%%}
                .sc-map .pin.b{right:22%%;top:44%%}
                .sc-map .pin.c{left:40%%;bottom:22%%;background:#4ade80}
                .sc-map .sheet{flex:1;padding:14px 16px 0}
                .sc-map .sheet ul{margin:0;padding:0;list-style:none}
                .sc-map .sheet li{padding:10px 0;border-bottom:1px solid #1a2031}
                .sc-map .sheet b{display:block;font:600 .82rem/1.3 system-ui,sans-serif}
                .sc-map .sheet small{font:400 .66rem/1.3 system-ui,sans-serif;color:#6f7a90}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g7_fitness_rings",
            name = "Actividad y Anillos",
            category = LibraryCategory.APP_SCREENS.name,
            description = "Tres anillos de progreso y resumen semanal.",
            variantTag = "Pantalla",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="sc-fit"><div class="status"><span>9:41</span><span>●●●</span></div>
                <header class="top"><h1>Actividad</h1><span class="pill">Hoy</span></header>
                <div class="rings"><span class="r1"><i></i></span><span class="r2"><i></i></span><span class="r3"><i></i></span></div>
                <div class="legend"><div><b>620</b><small>kcal</small></div><div><b>42</b><small>min</small></div><div><b>8.4k</b><small>pasos</small></div></div>
                <section class="week"><h3>Esta semana</h3><div class="bars"><i style="height:40%"></i><i style="height:70%"></i><i style="height:52%"></i><i style="height:88%"></i><i style="height:64%"></i><i style="height:30%"></i><i style="height:12%"></i></div></section></div>
            """.trimIndent(),
            cssSnippet = """
                /* Marco de teléfono reutilizable */
                .g7_fitness_rings{position:relative;width:320px;max-width:100%;margin:0 auto;min-height:560px;border-radius:38px;background:#0d0f18;border:1px solid #232838;box-shadow:0 30px 60px rgba(0,0,0,.55),inset 0 0 0 6px #05060b;overflow:hidden;font-family:system-ui,sans-serif;color:#eef1f8;display:flex;flex-direction:column}
                .g7_fitness_rings .status{display:flex;justify-content:space-between;align-items:center;padding:12px 18px 6px;font:600 .62rem/1 ui-monospace,monospace;color:#9aa3b8;letter-spacing:.04em}
                .g7_fitness_rings h1{margin:0;font:700 1.15rem/1.25 system-ui,sans-serif;letter-spacing:-.01em}
                .g7_fitness_rings h3{margin:14px 16px 8px;font:600 .68rem/1 ui-monospace,monospace;letter-spacing:.14em;text-transform:uppercase;color:#7c869c}
                .g7_fitness_rings .top{display:flex;align-items:center;justify-content:space-between;padding:4px 16px 12px}
                .g7_fitness_rings .pill{padding:4px 10px;border-radius:999px;background:#1b2030;color:#9aa3b8;font:600 .62rem/1 ui-monospace,monospace}
                .g7_fitness_rings .av{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#ff8b3d;color:#211005;font:800 .68rem/1 system-ui,sans-serif}
                .g7_fitness_rings .av.v{background:#818cf8;color:#141634}
                .g7_fitness_rings .av.g{background:#4ade80;color:#06281c}
                .g7_fitness_rings .av.y{background:#fbbf24;color:#2c1d02}
                .g7_fitness_rings .bar{margin-top:auto;display:flex;gap:2px;padding:8px 8px 14px;border-top:1px solid #1c2233;background:rgba(13,15,24,.9)}
                .g7_fitness_rings .bar a{flex:1;text-align:center;padding:9px 2px;border-radius:12px;color:#6f7a90;font:600 .66rem/1 system-ui,sans-serif;text-decoration:none}
                .g7_fitness_rings .bar a.on{background:#1b2030;color:#ffb37a}
                .g7_fitness_rings .grid{display:grid;grid-template-columns:repeat(3,1fr);gap:5px;padding:0 16px 16px}
                .g7_fitness_rings .grid i{display:block;border-radius:10px;aspect-ratio:1;background:linear-gradient(150deg,#1d2436,#2a3450)}
                .g7_fitness_rings .cta{display:block;width:calc(100% - 32px);margin:0 16px 10px;padding:14px;border:0;border-radius:16px;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#211005;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_fitness_rings .buy{display:flex;gap:8px;padding:12px 16px 18px;border-top:1px solid #1c2233;background:#0d0f18}
                .g7_fitness_rings .buy button{flex:1;padding:13px;border:0;border-radius:14px;background:#ff8b3d;color:#211005;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_fitness_rings .buy button.ghost{background:transparent;color:#eef1f8;border:1px solid #2a3146}
                .g7_fitness_rings .search{margin:0 16px 10px;padding:11px 14px;border-radius:14px;background:#161b28;border:1px solid #232838;color:#6f7a90;font:400 .82rem/1 system-ui,sans-serif}

                .sc-fit .rings{position:relative;display:grid;place-items:center;height:170px;margin-bottom:6px}
                .sc-fit .rings span{position:absolute;border-radius:50%%;display:grid;place-items:center}
                .sc-fit .r1{width:160px;height:160px;background:conic-gradient(#f87171 0 78%%,#2a1a1e 78%% 100%%)}
                .sc-fit .r1 i{position:absolute;inset:14px;border-radius:50%%;background:#0d0f18}
                .sc-fit .r2{width:118px;height:118px;background:conic-gradient(#4ade80 0 64%%,#16241c 64%% 100%%)}
                .sc-fit .r2 i{position:absolute;inset:13px;border-radius:50%%;background:#0d0f18}
                .sc-fit .r3{width:76px;height:76px;background:conic-gradient(#38bdf8 0 88%%,#132430 88%% 100%%)}
                .sc-fit .r3 i{position:absolute;inset:12px;border-radius:50%%;background:#0d0f18}
                .sc-fit .legend{display:flex;gap:8px;padding:0 16px}
                .sc-fit .legend div{flex:1;padding:12px 8px;border-radius:16px;background:#141927;border:1px solid #212838;text-align:center}
                .sc-fit .legend b{display:block;font:800 .95rem/1 system-ui,sans-serif}
                .sc-fit .legend small{font:400 .6rem/1 system-ui,sans-serif;color:#7c869c}
                .sc-fit .week{flex:1;padding:0 16px}
                .sc-fit .bars{display:flex;align-items:flex-end;gap:6px;height:96px}
                .sc-fit .bars i{flex:1;border-radius:6px 6px 3px 3px;background:linear-gradient(180deg,#ff9a5c,#e2560f)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g7_reader_article",
            name = "Lector de Artículo",
            category = LibraryCategory.APP_SCREENS.name,
            description = "Titular serif, entradilla y progreso de lectura.",
            variantTag = "Pantalla",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="sc-reader"><div class="status dark"><span>9:41</span><span>●●●</span></div>
                <div class="prog"><i></i></div>
                <header><small class="cat">Proceso · 6 min</small><h1>Diseñar es decidir qué se queda fuera</h1><p class="dek">Tres criterios para recortar sin perder el sentido.</p><div class="by"><span>AR</span>Ana Ruiz · 26 nov</div></header>
                <article><p>El blanco no es lo que sobra: es lo que hace legible lo que queda. Aprender a dejar aire es aprender a editar.</p><p>Cada margen decide cuánto peso soporta el texto y dónde descansa la vista.</p></article></div>
            """.trimIndent(),
            cssSnippet = """
                .g7_reader_article{position:relative;width:320px;max-width:100%;margin:0 auto;min-height:560px;border-radius:38px;background:#fdfbf7;border:1px solid #e6e0d4;box-shadow:0 30px 60px rgba(40,30,10,.28),inset 0 0 0 6px #f3eee4;overflow:hidden;font-family:Georgia,'Times New Roman',serif;color:#2b2a26;display:flex;flex-direction:column}
                .g7_reader_article .status{display:flex;justify-content:space-between;padding:12px 18px 6px;font:600 .62rem/1 ui-monospace,monospace;color:#a89f8c}
                .g7_reader_article .prog{height:3px;background:#ece5d8}
                .g7_reader_article .prog i{display:block;width:38%;height:100%;background:#a8452a}
                .g7_reader_article header{padding:16px 20px 10px}
                .g7_reader_article .cat{display:block;margin-bottom:10px;font:700 .6rem/1 ui-sans-serif,system-ui;letter-spacing:.18em;text-transform:uppercase;color:#a8452a}
                .g7_reader_article h1{margin:0 0 10px;font:400 1.5rem/1.18 Georgia,serif;letter-spacing:-.02em}
                .g7_reader_article .dek{margin:0 0 14px;font:400 .9rem/1.6 Georgia,serif;color:#6b6459}
                .g7_reader_article .by{display:flex;align-items:center;gap:8px;padding-bottom:12px;border-bottom:1px solid #e6e0d4;font:500 .72rem/1 ui-sans-serif,system-ui;color:#8b8272}
                .g7_reader_article .by span{display:grid;place-items:center;width:26px;height:26px;border-radius:50%;background:#f0e6d6;color:#8a5a2b;font:700 .6rem/1 ui-sans-serif,system-ui}
                .g7_reader_article article{padding:0 20px 20px}
                .g7_reader_article article p{margin:0 0 12px;font:400 .9rem/1.75 Georgia,serif;color:#3f3b33;text-align:justify}

                .sc-reader{display:flex;flex-direction:column}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g7_video_feed",
            name = "Feed de Vídeo Vertical",
            category = LibraryCategory.APP_SCREENS.name,
            description = "Vídeo a pantalla completa con acciones laterales.",
            variantTag = "Pantalla",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="sc-video"><div class="status"><span>9:41</span><span>●●●</span></div>
                <div class="video"><span class="play">▶</span><div class="cap"><b>@forjastudio</b><p>600 diseños en 3 generaciones #diseño</p></div><div class="acts"><span>♡<small>1.2k</small></span><span>💬<small>84</small></span><span>↗<small>203</small></span></div></div>
                <nav class="bar"><a class="on" href="#">Para ti</a><a href="#">Siguiendo</a><a href="#">Yo</a></nav></div>
            """.trimIndent(),
            cssSnippet = """
                /* Marco de teléfono reutilizable */
                .g7_video_feed{position:relative;width:320px;max-width:100%;margin:0 auto;min-height:560px;border-radius:38px;background:#0d0f18;border:1px solid #232838;box-shadow:0 30px 60px rgba(0,0,0,.55),inset 0 0 0 6px #05060b;overflow:hidden;font-family:system-ui,sans-serif;color:#eef1f8;display:flex;flex-direction:column}
                .g7_video_feed .status{display:flex;justify-content:space-between;align-items:center;padding:12px 18px 6px;font:600 .62rem/1 ui-monospace,monospace;color:#9aa3b8;letter-spacing:.04em}
                .g7_video_feed h1{margin:0;font:700 1.15rem/1.25 system-ui,sans-serif;letter-spacing:-.01em}
                .g7_video_feed h3{margin:14px 16px 8px;font:600 .68rem/1 ui-monospace,monospace;letter-spacing:.14em;text-transform:uppercase;color:#7c869c}
                .g7_video_feed .top{display:flex;align-items:center;justify-content:space-between;padding:4px 16px 12px}
                .g7_video_feed .pill{padding:4px 10px;border-radius:999px;background:#1b2030;color:#9aa3b8;font:600 .62rem/1 ui-monospace,monospace}
                .g7_video_feed .av{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#ff8b3d;color:#211005;font:800 .68rem/1 system-ui,sans-serif}
                .g7_video_feed .av.v{background:#818cf8;color:#141634}
                .g7_video_feed .av.g{background:#4ade80;color:#06281c}
                .g7_video_feed .av.y{background:#fbbf24;color:#2c1d02}
                .g7_video_feed .bar{margin-top:auto;display:flex;gap:2px;padding:8px 8px 14px;border-top:1px solid #1c2233;background:rgba(13,15,24,.9)}
                .g7_video_feed .bar a{flex:1;text-align:center;padding:9px 2px;border-radius:12px;color:#6f7a90;font:600 .66rem/1 system-ui,sans-serif;text-decoration:none}
                .g7_video_feed .bar a.on{background:#1b2030;color:#ffb37a}
                .g7_video_feed .grid{display:grid;grid-template-columns:repeat(3,1fr);gap:5px;padding:0 16px 16px}
                .g7_video_feed .grid i{display:block;border-radius:10px;aspect-ratio:1;background:linear-gradient(150deg,#1d2436,#2a3450)}
                .g7_video_feed .cta{display:block;width:calc(100% - 32px);margin:0 16px 10px;padding:14px;border:0;border-radius:16px;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#211005;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_video_feed .buy{display:flex;gap:8px;padding:12px 16px 18px;border-top:1px solid #1c2233;background:#0d0f18}
                .g7_video_feed .buy button{flex:1;padding:13px;border:0;border-radius:14px;background:#ff8b3d;color:#211005;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_video_feed .buy button.ghost{background:transparent;color:#eef1f8;border:1px solid #2a3146}
                .g7_video_feed .search{margin:0 16px 10px;padding:11px 14px;border-radius:14px;background:#161b28;border:1px solid #232838;color:#6f7a90;font:400 .82rem/1 system-ui,sans-serif}

                .sc-video .video{position:relative;flex:1;margin:0 16px;border-radius:24px;background:linear-gradient(160deg,#1e1b4b,#0b0c18);border:1px solid #242c40;overflow:hidden;display:grid;place-items:center}
                .sc-video .play{display:grid;place-items:center;width:54px;height:54px;border-radius:50%%;background:rgba(255,255,255,.16);color:#fff;font-size:1.1rem;backdrop-filter:blur(6px)}
                .sc-video .cap{position:absolute;left:14px;bottom:14px;right:70px}
                .sc-video .cap b{display:block;font:700 .8rem/1.3 system-ui,sans-serif}
                .sc-video .cap p{margin:3px 0 0;font:400 .72rem/1.4 system-ui,sans-serif;color:#c8cfdd}
                .sc-video .acts{position:absolute;right:12px;bottom:14px;display:flex;flex-direction:column;gap:14px;text-align:center;font-size:1.1rem}
                .sc-video .acts small{display:block;margin-top:2px;font:600 .58rem/1 ui-monospace,monospace;color:#c8cfdd}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g7_kanban_board",
            name = "Tablero de Tareas",
            category = LibraryCategory.APP_SCREENS.name,
            description = "Columnas con tarjetas y contadores por estado.",
            variantTag = "Pantalla",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="sc-board"><div class="status"><span>9:41</span><span>●●●</span></div>
                <header class="top"><h1>Sprint 12</h1><span class="pill">6 tarjetas</span></header>
                <div class="cols"><section><h3>Por hacer · 3</h3><article>Catálogo glass</article><article>Robots</article><article>Pantallas</article></section><section><h3>En curso · 2</h3><article class="doing">Avatares nuevos</article><article class="doing">Firma estable</article></section><section><h3>Hecho · 1</h3><article class="done">Actualizador</article></section></div>
                <nav class="bar"><a class="on" href="#">Tablero</a><a href="#">Lista</a></nav></div>
            """.trimIndent(),
            cssSnippet = """
                /* Marco de teléfono reutilizable */
                .g7_kanban_board{position:relative;width:320px;max-width:100%;margin:0 auto;min-height:560px;border-radius:38px;background:#0d0f18;border:1px solid #232838;box-shadow:0 30px 60px rgba(0,0,0,.55),inset 0 0 0 6px #05060b;overflow:hidden;font-family:system-ui,sans-serif;color:#eef1f8;display:flex;flex-direction:column}
                .g7_kanban_board .status{display:flex;justify-content:space-between;align-items:center;padding:12px 18px 6px;font:600 .62rem/1 ui-monospace,monospace;color:#9aa3b8;letter-spacing:.04em}
                .g7_kanban_board h1{margin:0;font:700 1.15rem/1.25 system-ui,sans-serif;letter-spacing:-.01em}
                .g7_kanban_board h3{margin:14px 16px 8px;font:600 .68rem/1 ui-monospace,monospace;letter-spacing:.14em;text-transform:uppercase;color:#7c869c}
                .g7_kanban_board .top{display:flex;align-items:center;justify-content:space-between;padding:4px 16px 12px}
                .g7_kanban_board .pill{padding:4px 10px;border-radius:999px;background:#1b2030;color:#9aa3b8;font:600 .62rem/1 ui-monospace,monospace}
                .g7_kanban_board .av{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#ff8b3d;color:#211005;font:800 .68rem/1 system-ui,sans-serif}
                .g7_kanban_board .av.v{background:#818cf8;color:#141634}
                .g7_kanban_board .av.g{background:#4ade80;color:#06281c}
                .g7_kanban_board .av.y{background:#fbbf24;color:#2c1d02}
                .g7_kanban_board .bar{margin-top:auto;display:flex;gap:2px;padding:8px 8px 14px;border-top:1px solid #1c2233;background:rgba(13,15,24,.9)}
                .g7_kanban_board .bar a{flex:1;text-align:center;padding:9px 2px;border-radius:12px;color:#6f7a90;font:600 .66rem/1 system-ui,sans-serif;text-decoration:none}
                .g7_kanban_board .bar a.on{background:#1b2030;color:#ffb37a}
                .g7_kanban_board .grid{display:grid;grid-template-columns:repeat(3,1fr);gap:5px;padding:0 16px 16px}
                .g7_kanban_board .grid i{display:block;border-radius:10px;aspect-ratio:1;background:linear-gradient(150deg,#1d2436,#2a3450)}
                .g7_kanban_board .cta{display:block;width:calc(100% - 32px);margin:0 16px 10px;padding:14px;border:0;border-radius:16px;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#211005;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_kanban_board .buy{display:flex;gap:8px;padding:12px 16px 18px;border-top:1px solid #1c2233;background:#0d0f18}
                .g7_kanban_board .buy button{flex:1;padding:13px;border:0;border-radius:14px;background:#ff8b3d;color:#211005;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_kanban_board .buy button.ghost{background:transparent;color:#eef1f8;border:1px solid #2a3146}
                .g7_kanban_board .search{margin:0 16px 10px;padding:11px 14px;border-radius:14px;background:#161b28;border:1px solid #232838;color:#6f7a90;font:400 .82rem/1 system-ui,sans-serif}

                .sc-board .cols{flex:1;display:flex;gap:8px;padding:0 16px;overflow-x:auto}
                .sc-board section{flex:1 0 46%%;display:flex;flex-direction:column;gap:7px}
                .sc-board section h3{margin:0 0 3px;font:600 .58rem/1 ui-monospace,monospace;letter-spacing:.12em;text-transform:uppercase;color:#7c869c}
                .sc-board article{padding:11px;border-radius:14px;background:#141927;border:1px solid #212838;font:500 .72rem/1.35 system-ui,sans-serif;color:#c8cfdd}
                .sc-board article.doing{border-left:3px solid #ff8b3d}
                .sc-board article.done{border-left:3px solid #4ade80;color:#7c869c}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g7_habits_tracker",
            name = "Hábitos y Rachas",
            category = LibraryCategory.APP_SCREENS.name,
            description = "Lista de hábitos con racha de días y casillas marcadas.",
            variantTag = "Pantalla",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="sc-habits"><div class="status"><span>9:41</span><span>●●●</span></div>
                <header class="top"><h1>Hábitos</h1><span class="pill">Racha 12 días</span></header>
                <div class="streak"><span>L</span><span>M</span><span>X</span><span class="on">J</span><span>V</span><span>S</span><span>D</span></div>
                <ul class="habits"><li><span class="dot a"></span><div><b>Leer 20 min</b><small>12 días seguidos</small></div><i class="chk on">✓</i></li><li><span class="dot b"></span><div><b>Estirar</b><small>4 días seguidos</small></div><i class="chk on">✓</i></li><li><span class="dot c"></span><div><b>Sin pantallas 1 h</b><small>0 días</small></div><i class="chk"></i></li></ul>
                <footer class="buy"><button type="button">Añadir hábito</button></footer></div>
            """.trimIndent(),
            cssSnippet = """
                /* Marco de teléfono reutilizable */
                .g7_habits_tracker{position:relative;width:320px;max-width:100%;margin:0 auto;min-height:560px;border-radius:38px;background:#0d0f18;border:1px solid #232838;box-shadow:0 30px 60px rgba(0,0,0,.55),inset 0 0 0 6px #05060b;overflow:hidden;font-family:system-ui,sans-serif;color:#eef1f8;display:flex;flex-direction:column}
                .g7_habits_tracker .status{display:flex;justify-content:space-between;align-items:center;padding:12px 18px 6px;font:600 .62rem/1 ui-monospace,monospace;color:#9aa3b8;letter-spacing:.04em}
                .g7_habits_tracker h1{margin:0;font:700 1.15rem/1.25 system-ui,sans-serif;letter-spacing:-.01em}
                .g7_habits_tracker h3{margin:14px 16px 8px;font:600 .68rem/1 ui-monospace,monospace;letter-spacing:.14em;text-transform:uppercase;color:#7c869c}
                .g7_habits_tracker .top{display:flex;align-items:center;justify-content:space-between;padding:4px 16px 12px}
                .g7_habits_tracker .pill{padding:4px 10px;border-radius:999px;background:#1b2030;color:#9aa3b8;font:600 .62rem/1 ui-monospace,monospace}
                .g7_habits_tracker .av{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#ff8b3d;color:#211005;font:800 .68rem/1 system-ui,sans-serif}
                .g7_habits_tracker .av.v{background:#818cf8;color:#141634}
                .g7_habits_tracker .av.g{background:#4ade80;color:#06281c}
                .g7_habits_tracker .av.y{background:#fbbf24;color:#2c1d02}
                .g7_habits_tracker .bar{margin-top:auto;display:flex;gap:2px;padding:8px 8px 14px;border-top:1px solid #1c2233;background:rgba(13,15,24,.9)}
                .g7_habits_tracker .bar a{flex:1;text-align:center;padding:9px 2px;border-radius:12px;color:#6f7a90;font:600 .66rem/1 system-ui,sans-serif;text-decoration:none}
                .g7_habits_tracker .bar a.on{background:#1b2030;color:#ffb37a}
                .g7_habits_tracker .grid{display:grid;grid-template-columns:repeat(3,1fr);gap:5px;padding:0 16px 16px}
                .g7_habits_tracker .grid i{display:block;border-radius:10px;aspect-ratio:1;background:linear-gradient(150deg,#1d2436,#2a3450)}
                .g7_habits_tracker .cta{display:block;width:calc(100% - 32px);margin:0 16px 10px;padding:14px;border:0;border-radius:16px;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#211005;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_habits_tracker .buy{display:flex;gap:8px;padding:12px 16px 18px;border-top:1px solid #1c2233;background:#0d0f18}
                .g7_habits_tracker .buy button{flex:1;padding:13px;border:0;border-radius:14px;background:#ff8b3d;color:#211005;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_habits_tracker .buy button.ghost{background:transparent;color:#eef1f8;border:1px solid #2a3146}
                .g7_habits_tracker .search{margin:0 16px 10px;padding:11px 14px;border-radius:14px;background:#161b28;border:1px solid #232838;color:#6f7a90;font:400 .82rem/1 system-ui,sans-serif}

                .sc-habits .streak{display:flex;gap:6px;padding:0 16px 14px}
                .sc-habits .streak span{flex:1;padding:9px 0;border-radius:12px;background:#141927;border:1px solid #212838;text-align:center;font:600 .66rem/1 ui-monospace,monospace;color:#6f7a90}
                .sc-habits .streak span.on{background:rgba(255,139,61,.16);border-color:#ff8b3d;color:#ffb37a}
                .sc-habits .habits{flex:1;margin:0;padding:0 16px;list-style:none}
                .sc-habits .habits li{display:flex;align-items:center;gap:11px;padding:12px 0;border-bottom:1px solid #1a2031}
                .sc-habits .dot{width:10px;height:10px;border-radius:50%;flex:0 0 auto}
                .sc-habits .dot.a{background:#ff8b3d}.sc-habits .dot.b{background:#818cf8}.sc-habits .dot.c{background:#4ade80}
                .sc-habits .habits div{flex:1}
                .sc-habits .habits b{display:block;font:600 .82rem/1.3 system-ui,sans-serif}
                .sc-habits .habits small{font:400 .66rem/1.3 system-ui,sans-serif;color:#6f7a90}
                .sc-habits .chk{display:grid;place-items:center;width:26px;height:26px;border-radius:9px;border:1.5px solid #2a3146;color:transparent;font:800 .72rem/1 system-ui,sans-serif;font-style:normal}
                .sc-habits .chk.on{background:#4ade80;border-color:#4ade80;color:#06281c}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g7_paywall",
            name = "Pantalla de Suscripción",
            category = LibraryCategory.APP_SCREENS.name,
            description = "Comparativa de planes y prueba gratuita.",
            variantTag = "Pantalla",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="sc-pay"><div class="status"><span>9:41</span><span>●●●</span></div>
                <div class="crown">✦</div>
                <h1>Desbloquea todo Forja</h1><p>Cancela cuando quieras. Sin letra pequeña.</p>
                <div class="plans"><article><small>Mensual</small><b>4,99€</b><span>/mes</span></article><article class="hot"><em>Mejor valor</em><small>Anual</small><b>39€</b><span>/año · ahorra 40%</span></article></div>
                <ul><li>600 diseños y todos los nuevos</li><li>Exportar web y APK</li><li>Agentes sin límite</li></ul>
                <button class="cta" type="button">Probar 7 días gratis</button><a class="fine" href="#">Restaurar compra</a></div>
            """.trimIndent(),
            cssSnippet = """
                /* Marco de teléfono reutilizable */
                .g7_paywall{position:relative;width:320px;max-width:100%;margin:0 auto;min-height:560px;border-radius:38px;background:#0d0f18;border:1px solid #232838;box-shadow:0 30px 60px rgba(0,0,0,.55),inset 0 0 0 6px #05060b;overflow:hidden;font-family:system-ui,sans-serif;color:#eef1f8;display:flex;flex-direction:column}
                .g7_paywall .status{display:flex;justify-content:space-between;align-items:center;padding:12px 18px 6px;font:600 .62rem/1 ui-monospace,monospace;color:#9aa3b8;letter-spacing:.04em}
                .g7_paywall h1{margin:0;font:700 1.15rem/1.25 system-ui,sans-serif;letter-spacing:-.01em}
                .g7_paywall h3{margin:14px 16px 8px;font:600 .68rem/1 ui-monospace,monospace;letter-spacing:.14em;text-transform:uppercase;color:#7c869c}
                .g7_paywall .top{display:flex;align-items:center;justify-content:space-between;padding:4px 16px 12px}
                .g7_paywall .pill{padding:4px 10px;border-radius:999px;background:#1b2030;color:#9aa3b8;font:600 .62rem/1 ui-monospace,monospace}
                .g7_paywall .av{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#ff8b3d;color:#211005;font:800 .68rem/1 system-ui,sans-serif}
                .g7_paywall .av.v{background:#818cf8;color:#141634}
                .g7_paywall .av.g{background:#4ade80;color:#06281c}
                .g7_paywall .av.y{background:#fbbf24;color:#2c1d02}
                .g7_paywall .bar{margin-top:auto;display:flex;gap:2px;padding:8px 8px 14px;border-top:1px solid #1c2233;background:rgba(13,15,24,.9)}
                .g7_paywall .bar a{flex:1;text-align:center;padding:9px 2px;border-radius:12px;color:#6f7a90;font:600 .66rem/1 system-ui,sans-serif;text-decoration:none}
                .g7_paywall .bar a.on{background:#1b2030;color:#ffb37a}
                .g7_paywall .grid{display:grid;grid-template-columns:repeat(3,1fr);gap:5px;padding:0 16px 16px}
                .g7_paywall .grid i{display:block;border-radius:10px;aspect-ratio:1;background:linear-gradient(150deg,#1d2436,#2a3450)}
                .g7_paywall .cta{display:block;width:calc(100% - 32px);margin:0 16px 10px;padding:14px;border:0;border-radius:16px;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#211005;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_paywall .buy{display:flex;gap:8px;padding:12px 16px 18px;border-top:1px solid #1c2233;background:#0d0f18}
                .g7_paywall .buy button{flex:1;padding:13px;border:0;border-radius:14px;background:#ff8b3d;color:#211005;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
                .g7_paywall .buy button.ghost{background:transparent;color:#eef1f8;border:1px solid #2a3146}
                .g7_paywall .search{margin:0 16px 10px;padding:11px 14px;border-radius:14px;background:#161b28;border:1px solid #232838;color:#6f7a90;font:400 .82rem/1 system-ui,sans-serif}

                .sc-pay{display:flex;flex-direction:column;align-items:center;padding:0 16px 22px;text-align:center}
                .sc-pay .crown{display:grid;place-items:center;width:56px;height:56px;margin:10px 0 16px;border-radius:20px;background:radial-gradient(circle at 35%% 30%%,rgba(255,154,92,.45),rgba(255,107,26,.12));border:1px solid rgba(255,154,92,.45);font-size:1.3rem;color:#ffb37a}
                .sc-pay h1{margin:0 0 8px;font:800 1.25rem/1.25 system-ui,sans-serif;letter-spacing:-.02em}
                .sc-pay>p{margin:0 0 18px;font:400 .8rem/1.5 system-ui,sans-serif;color:#8b95a9}
                .sc-pay .plans{display:flex;gap:9px;width:100%%;margin-bottom:16px}
                .sc-pay .plans article{position:relative;flex:1;padding:15px 10px;border-radius:18px;background:#141927;border:1px solid #212838}
                .sc-pay .plans .hot{border-color:#ff8b3d;background:#1b1420}
                .sc-pay .plans em{position:absolute;top:-9px;left:50%%;transform:translateX(-50%%);padding:3px 8px;border-radius:999px;background:#ff8b3d;color:#211005;font:700 .54rem/1 ui-sans-serif,system-ui;font-style:normal;white-space:nowrap}
                .sc-pay .plans small{display:block;font:600 .58rem/1 ui-monospace,monospace;letter-spacing:.12em;text-transform:uppercase;color:#7c869c;margin-bottom:7px}
                .sc-pay .plans b{display:block;font:800 1.2rem/1 system-ui,sans-serif;margin-bottom:3px}
                .sc-pay .plans span{font:400 .6rem/1.3 system-ui,sans-serif;color:#6f7a90}
                .sc-pay ul{width:100%%;margin:0 0 18px;padding:0;list-style:none;text-align:left}
                .sc-pay li{padding:8px 0;border-bottom:1px solid #1a2031;font:400 .78rem/1.4 system-ui,sans-serif;color:#c8cfdd}
                .sc-pay li::before{content:"✓  ";color:#4ade80;font-weight:800}
                .sc-pay .cta{width:100%%;margin:0 0 10px}
                .sc-pay .fine{color:#6f7a90;font:500 .7rem/1 system-ui,sans-serif;text-decoration:none}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val all: List<LibraryComponent> = screenDesigns
}
