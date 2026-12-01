package com.example.model.catalog

import com.example.model.ComponentTargetPlatform
import com.example.model.LibraryCategory
import com.example.model.LibraryComponent

/**
 * GlassAndRoundCatalog — 50 piezas redactadas una a una.
 *
 *  · 25 de vidrio (Glass): varias capas de `backdrop-filter`, borde especular,
 *    reflejo superior y saturación. No es un `opacity` bajo: hay profundidad real
 *    (halo, especular y sombra en dos niveles).
 *  · 25 de esquinas muy redondeadas (Redondeada): radios de 22 a 46 px, sombra
 *    suave en dos capas, algunas con relieve neumórfico o relieve interior.
 *
 * Prefijo `g5-`. Autocontenidas, mobile-first, sin recursos externos.
 */
internal object GlassAndRoundCatalog {

    val typographyDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g5_rounded_quote",
            name = "Cita Redondeada",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Cita en tarjeta blanda con autor y avatar.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <figure class="rd-quote"><blockquote>“Cambiar un radio cambia el tono de toda la pantalla.”</blockquote><figcaption><span>VL</span>Vera Lomas</figcaption></figure>
            """.trimIndent(),
            cssSnippet = """
                .rd-quote{margin:0;max-width:340px;padding:24px;border-radius:28px;background:#fff;box-shadow:0 18px 38px rgba(23,26,40,.1);font-family:system-ui,sans-serif}
                .rd-quote blockquote{margin:0 0 16px;font:500 1.02rem/1.55 system-ui,sans-serif;color:#191b26}
                .rd-quote figcaption{display:flex;align-items:center;gap:9px;font:600 .76rem/1 system-ui,sans-serif;color:#6b7280}
                .rd-quote figcaption span{display:grid;place-items:center;width:28px;height:28px;border-radius:10px;background:#ffe6d2;color:#a34c0f;font:700 .64rem/1 system-ui,sans-serif}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val buttonDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g5_frost_button",
            name = "Botón Helado con Brillo",
            category = LibraryCategory.BUTTONS.name,
            description = "Botón de cristal con barrido de luz al pasar el cursor.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <button class="gl-frost" type="button"><span>Continuar</span></button>
            """.trimIndent(),
            cssSnippet = """
                .gl-frost{position:relative;padding:13px 30px;border-radius:999px;border:1px solid rgba(255,255,255,.45);background:rgba(255,255,255,.14);backdrop-filter:blur(12px);-webkit-backdrop-filter:blur(12px);color:#fff;font:600 .92rem/1 system-ui,sans-serif;cursor:pointer;overflow:hidden;box-shadow:inset 0 1px 0 rgba(255,255,255,.6),0 10px 26px rgba(10,12,30,.35)}
                .gl-frost span{position:relative;z-index:1}
                .gl-frost::after{content:"";position:absolute;top:0;left:-60%;width:40%;height:100%;background:linear-gradient(100deg,transparent,rgba(255,255,255,.55),transparent);transform:skewX(-18deg);animation:glsweep 3.4s ease-in-out infinite}
                @keyframes glsweep{0%,70%{left:-60%}100%{left:130%}}
                .gl-frost:hover{background:rgba(255,255,255,.24)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_fab_glass",
            name = "Botón Flotante Glass",
            category = LibraryCategory.BUTTONS.name,
            description = "Acción principal suspendida con halo suave.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <button class="gl-fab" type="button"><svg viewBox="0 0 16 16" width="18" height="18" fill="none" stroke="currentColor" stroke-width="2"><path d="M8 2.5v11M2.5 8h11"/></svg></button>
            """.trimIndent(),
            cssSnippet = """
                .gl-fab{display:grid;place-items:center;width:58px;height:58px;border-radius:20px;border:1px solid rgba(255,255,255,.45);background:linear-gradient(150deg,rgba(255,154,92,.95),rgba(255,107,26,.85));color:#0c0d11;cursor:pointer;backdrop-filter:blur(12px);-webkit-backdrop-filter:blur(12px);box-shadow:0 16px 34px rgba(255,107,26,.45),inset 0 1px 0 rgba(255,255,255,.6)}
                .gl-fab:active{transform:scale(.95)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_pill_soft",
            name = "Botón Píldora Suave",
            category = LibraryCategory.BUTTONS.name,
            description = "Píldora con degradado cálido y elevación al pulsar.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <button class="rd-pill" type="button">Empezar gratis</button>
            """.trimIndent(),
            cssSnippet = """
                .rd-pill{padding:14px 30px;border:0;border-radius:999px;background:linear-gradient(145deg,#ffb27a,#ff6b1a);color:#2a1204;font:700 .92rem/1 system-ui,sans-serif;cursor:pointer;box-shadow:0 4px 10px rgba(255,107,26,.28),0 14px 28px rgba(255,107,26,.22)}
                .rd-pill:active{transform:translateY(2px);box-shadow:0 2px 6px rgba(255,107,26,.3)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_rounded_fab_pair",
            name = "Par de Botones Flotantes",
            category = LibraryCategory.BUTTONS.name,
            description = "Acción principal y secundaria apiladas.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="rd-fabs"><button class="main" type="button">+</button><button class="alt" type="button">⌘</button></div>
            """.trimIndent(),
            cssSnippet = """
                .rd-fabs{display:flex;flex-direction:column;gap:9px;align-items:flex-end}
                .rd-fabs button{display:grid;place-items:center;border:0;cursor:pointer;font:700 1.3rem/1 system-ui,sans-serif}
                .rd-fabs .main{width:60px;height:60px;border-radius:50%;background:#191b26;color:#fff;box-shadow:0 14px 30px rgba(25,27,38,.35)}
                .rd-fabs .alt{width:46px;height:46px;border-radius:50%;background:#fff;color:#191b26;box-shadow:0 10px 22px rgba(23,26,40,.16)}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val bottomBarDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g5_glass_bottom_bar",
            name = "Barra Inferior de Cristal",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Navegación inferior flotante con la sección activa iluminada.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <nav class="gl-bar"><a class="on" href="#">Inicio</a><a href="#">Diseños</a><a href="#">Cuenta</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .gl-bar{display:flex;gap:4px;padding:8px;max-width:340px;border-radius:24px;background:rgba(14,16,26,.62);border:1px solid rgba(255,255,255,.2);backdrop-filter:blur(22px) saturate(180%);-webkit-backdrop-filter:blur(22px);box-shadow:0 18px 40px rgba(0,0,0,.45),inset 0 1px 0 rgba(255,255,255,.26)}
                .gl-bar a{flex:1;text-align:center;padding:10px 4px;border-radius:18px;color:rgba(248,250,252,.66);font:600 .74rem/1 system-ui,sans-serif;text-decoration:none}
                .gl-bar a.on{background:rgba(255,154,92,.22);color:#ffc59b;box-shadow:inset 0 0 0 1px rgba(255,154,92,.45)}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val avatarDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g5_avatar_ring_glass",
            name = "Avatar con Anillo de Cristal",
            category = LibraryCategory.AVATARS.name,
            description = "Retrato circular con anillo translúcido y destello.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="gl-av"><span>NK</span></div>
            """.trimIndent(),
            cssSnippet = """
                .gl-av{position:relative;display:grid;place-items:center;width:64px;height:64px;border-radius:50%;background:linear-gradient(150deg,rgba(255,255,255,.34),rgba(255,255,255,.08));border:1px solid rgba(255,255,255,.5);backdrop-filter:blur(10px);-webkit-backdrop-filter:blur(10px);color:#fff;font:700 1.1rem/1 system-ui,sans-serif;box-shadow:0 12px 26px rgba(8,10,24,.4),inset 0 1px 0 rgba(255,255,255,.6)}
                .gl-av::after{content:"";position:absolute;top:6px;left:14px;width:16px;height:9px;border-radius:50%;background:rgba(255,255,255,.65);filter:blur(3px)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_rounded_avatar",
            name = "Avatar Redondeado Suave",
            category = LibraryCategory.AVATARS.name,
            description = "Retrato en squircle con anillo de color.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="rd-av"><span>SO</span></div>
            """.trimIndent(),
            cssSnippet = """
                .rd-av{display:grid;place-items:center;width:62px;height:62px;border-radius:22px;background:linear-gradient(150deg,#c7d2fe,#a5b4fc);color:#1e1b4b;font:800 1.05rem/1 system-ui,sans-serif;box-shadow:0 10px 22px rgba(165,180,252,.45),inset 0 -3px 0 rgba(30,27,75,.08)}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val cardDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g5_float_panel",
            name = "Panel Flotante de Cristal",
            category = LibraryCategory.CARDS.name,
            description = "Panel principal sobre fondo degradado con tres capas de desenfoque y borde de luz.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="gl-panel"><div class="gl-glow"></div><h3>Panel de control</h3><p>Cuatro métricas en una superficie de cristal.</p><div class="gl-row"><div><b>12,4k</b><small>Sesiones</small></div><div><b>3,2%</b><small>Conversión</small></div></div></article>
            """.trimIndent(),
            cssSnippet = """
                .gl-panel{position:relative;max-width:340px;padding:22px;border-radius:24px;background:linear-gradient(145deg,rgba(255,255,255,.20),rgba(255,255,255,.06));border:1px solid rgba(255,255,255,.34);backdrop-filter:blur(18px) saturate(160%);-webkit-backdrop-filter:blur(18px) saturate(160%);box-shadow:0 24px 50px rgba(8,10,25,.45),inset 0 1px 0 rgba(255,255,255,.55);color:#f8fafc;overflow:hidden}
                .gl-panel::before{content:"";position:absolute;inset:0 0 auto;height:42%;background:linear-gradient(180deg,rgba(255,255,255,.22),transparent);pointer-events:none}
                .gl-panel .gl-glow{position:absolute;top:-40px;right:-30px;width:120px;height:120px;border-radius:50%;background:radial-gradient(circle,rgba(255,107,26,.55),transparent 70%);filter:blur(18px)}
                .gl-panel h3{position:relative;margin:0 0 7px;font:600 1.15rem/1.25 system-ui,sans-serif}
                .gl-panel p{position:relative;margin:0 0 16px;font:400 .85rem/1.5 system-ui,sans-serif;color:rgba(248,250,252,.75)}
                .gl-panel .gl-row{position:relative;display:flex;gap:10px}
                .gl-panel .gl-row>div{flex:1;padding:10px;border-radius:14px;background:rgba(255,255,255,.12);border:1px solid rgba(255,255,255,.22)}
                .gl-panel b{display:block;font:700 1rem/1 system-ui,sans-serif}
                .gl-panel small{font:500 .62rem/1 ui-sans-serif,system-ui;letter-spacing:.12em;text-transform:uppercase;color:rgba(248,250,252,.6)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_spec_card",
            name = "Tarjeta de Producto Especular",
            category = LibraryCategory.CARDS.name,
            description = "Ficha de producto con borde de luz superior y precio destacado.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="gl-spec"><header><span class="gl-tag">Nuevo</span><b>29€</b></header><h3>Forja Pro</h3><p>Todo el catálogo, exportación a APK y agentes sin límite.</p><button type="button">Suscribirme</button></article>
            """.trimIndent(),
            cssSnippet = """
                .gl-spec{position:relative;max-width:300px;padding:20px;border-radius:26px;background:rgba(255,255,255,.10);border:1px solid rgba(255,255,255,.28);backdrop-filter:blur(16px) saturate(150%);-webkit-backdrop-filter:blur(16px) saturate(150%);box-shadow:0 26px 48px rgba(6,8,20,.5),inset 0 1px 0 rgba(255,255,255,.5);color:#f8fafc}
                .gl-spec header{display:flex;align-items:center;justify-content:space-between;margin-bottom:14px}
                .gl-tag{padding:4px 9px;border-radius:999px;background:rgba(255,107,26,.22);border:1px solid rgba(255,107,26,.5);color:#ffb98a;font:700 .6rem/1 ui-sans-serif,system-ui;letter-spacing:.14em;text-transform:uppercase}
                .gl-spec header b{font:800 1.5rem/1 system-ui,sans-serif}
                .gl-spec h3{margin:0 0 8px;font:600 1.1rem/1.25 system-ui,sans-serif}
                .gl-spec p{margin:0 0 16px;font:400 .84rem/1.55 system-ui,sans-serif;color:rgba(248,250,252,.72)}
                .gl-spec button{width:100%;padding:12px;border:1px solid rgba(255,255,255,.4);border-radius:14px;background:rgba(255,255,255,.18);color:#fff;font:700 .86rem/1 system-ui,sans-serif;cursor:pointer;backdrop-filter:blur(8px)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_model_card",
            name = "Tarjeta de Cristal con Retrato",
            category = LibraryCategory.CARDS.name,
            description = "Tarjeta de equipo con inicial, rol y enlace.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="gl-mod"><span class="gl-ini">MR</span><div><h3>Mara Ríos</h3><p>Arquitecta de producto</p></div><a href="#">Ver perfil</a></article>
            """.trimIndent(),
            cssSnippet = """
                .gl-mod{display:flex;align-items:center;gap:12px;max-width:340px;padding:15px 17px;border-radius:22px;background:rgba(255,255,255,.13);border:1px solid rgba(255,255,255,.3);backdrop-filter:blur(16px);-webkit-backdrop-filter:blur(16px);box-shadow:0 20px 40px rgba(8,10,24,.42),inset 0 1px 0 rgba(255,255,255,.45);color:#f8fafc}
                .gl-ini{display:grid;place-items:center;flex:0 0 42px;height:42px;border-radius:14px;background:rgba(255,255,255,.2);border:1px solid rgba(255,255,255,.3);font:700 .82rem/1 system-ui,sans-serif}
                .gl-mod h3{margin:0 0 3px;font:600 .92rem/1.3 system-ui,sans-serif}
                .gl-mod p{margin:0;font:400 .76rem/1.4 system-ui,sans-serif;color:rgba(248,250,252,.66)}
                .gl-mod a{margin-left:auto;color:#ffc59b;font:700 .72rem/1 system-ui,sans-serif;text-decoration:none;white-space:nowrap}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_pricing_glass",
            name = "Precio Glass Destacado",
            category = LibraryCategory.CARDS.name,
            description = "Plan único con lista de ventajas y sello.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="gl-price"><span class="gl-seal">★ Mejor valor</span><header><b>19€</b><small>/mes</small></header><ul><li>600 diseños</li><li>Exportar web y APK</li><li>Sin marca de agua</li></ul><button type="button">Empezar</button></article>
            """.trimIndent(),
            cssSnippet = """
                .gl-price{position:relative;max-width:300px;padding:22px 20px;border-radius:26px;background:linear-gradient(160deg,rgba(255,154,92,.22),rgba(255,255,255,.07));border:1px solid rgba(255,255,255,.34);backdrop-filter:blur(18px) saturate(170%);-webkit-backdrop-filter:blur(18px);box-shadow:0 26px 50px rgba(8,10,24,.48),inset 0 1px 0 rgba(255,255,255,.5);color:#f8fafc}
                .gl-seal{position:absolute;top:-10px;right:16px;padding:4px 10px;border-radius:999px;background:#ff9a5c;color:#0c0d11;font:700 .6rem/1 ui-sans-serif,system-ui;letter-spacing:.08em}
                .gl-price header{display:flex;align-items:baseline;gap:4px;margin-bottom:14px}
                .gl-price header b{font:800 2.1rem/1 system-ui,sans-serif}
                .gl-price header small{font:500 .8rem/1 system-ui,sans-serif;color:rgba(248,250,252,.7)}
                .gl-price ul{margin:0 0 16px;padding:0;list-style:none}
                .gl-price li{padding:7px 0;border-top:1px solid rgba(255,255,255,.16);font:400 .84rem/1.4 system-ui,sans-serif;color:rgba(248,250,252,.86)}
                .gl-price button{width:100%;padding:12px;border:0;border-radius:14px;background:#ff9a5c;color:#0c0d11;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_soft_card",
            name = "Tarjeta Suave de Producto",
            category = LibraryCategory.CARDS.name,
            description = "Radio de 32 px y sombra en dos capas, sin bordes duros.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="rd-card"><div class="rd-thumb"><span>⌘</span></div><h3>Atajo de teclado</h3><p>Compila y publica sin levantar las manos.</p><button type="button">Probar</button></article>
            """.trimIndent(),
            cssSnippet = """
                .rd-card{max-width:290px;padding:18px;border-radius:32px;background:#ffffff;box-shadow:0 2px 4px rgba(23,26,40,.05),0 22px 40px rgba(23,26,40,.1);font-family:system-ui,sans-serif;color:#191b26}
                .rd-thumb{display:grid;place-items:center;height:104px;border-radius:24px;background:linear-gradient(150deg,#ffe6d2,#ffd0a8);color:#a34c0f;font-size:1.8rem;margin-bottom:14px}
                .rd-card h3{margin:0 0 6px;font:700 1.05rem/1.3 system-ui,sans-serif;letter-spacing:-.01em}
                .rd-card p{margin:0 0 15px;font:400 .85rem/1.55 system-ui,sans-serif;color:#6b7280}
                .rd-card button{width:100%;padding:12px;border:0;border-radius:16px;background:#191b26;color:#fff;font:600 .86rem/1 system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_chat_bubble",
            name = "Burbuja de Chat Redondeada",
            category = LibraryCategory.CARDS.name,
            description = "Mensaje recibido y enviado con colas suaves.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="rd-chat"><p class="in">¿Has visto los diseños nuevos?</p><p class="out">Acabo de entrar. 600, nada menos.</p><p class="in">Y avatares que se mueven 👀</p></div>
            """.trimIndent(),
            cssSnippet = """
                .rd-chat{display:flex;flex-direction:column;gap:8px;max-width:300px;font-family:system-ui,sans-serif}
                .rd-chat p{margin:0;padding:11px 15px;border-radius:22px;font:400 .87rem/1.45 system-ui,sans-serif;max-width:88%}
                .rd-chat .in{align-self:flex-start;background:#f1f2f6;color:#191b26;border-bottom-left-radius:8px}
                .rd-chat .out{align-self:flex-end;background:#ff8b3d;color:#2a1204;border-bottom-right-radius:8px}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_neumorph_card",
            name = "Tarjeta Neumórfica",
            category = LibraryCategory.CARDS.name,
            description = "Relieve suave con luz y sombra opuestas.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="rd-neu"><b>Modo enfoque</b><p>Silencia todo salvo lo que importa.</p><div class="rd-sw"><i></i></div></article>
            """.trimIndent(),
            cssSnippet = """
                .rd-neu{max-width:280px;padding:20px;border-radius:30px;background:#eceef3;box-shadow:10px 10px 24px #d2d5de,-10px -10px 24px #ffffff;font-family:system-ui,sans-serif;color:#2b2f3a}
                .rd-neu b{font:700 .98rem/1.3 system-ui,sans-serif}
                .rd-neu p{margin:7px 0 16px;font:400 .83rem/1.5 system-ui,sans-serif;color:#6b7280}
                .rd-sw{width:52px;height:30px;padding:3px;border-radius:999px;background:#d9dce4;box-shadow:inset 2px 2px 5px #c6cad4,inset -2px -2px 5px #fff}
                .rd-sw i{display:block;width:24px;height:24px;border-radius:50%;background:linear-gradient(145deg,#fff,#e6e8ee);box-shadow:1px 1px 3px rgba(0,0,0,.18)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_rounded_pricing",
            name = "Precio Redondeado",
            category = LibraryCategory.CARDS.name,
            description = "Dos planes lado a lado con el destacado en negro.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="rd-plans"><article><small>Base</small><b>0€</b><p>Para probar</p></article><article class="hot"><small>Pro</small><b>19€</b><p>Para producir</p></article></section>
            """.trimIndent(),
            cssSnippet = """
                .rd-plans{display:flex;gap:10px;font-family:system-ui,sans-serif;max-width:400px}
                .rd-plans article{flex:1;padding:18px 16px;border-radius:26px;background:#fff;box-shadow:0 12px 28px rgba(23,26,40,.1);text-align:center}
                .rd-plans .hot{background:#191b26;box-shadow:0 16px 34px rgba(25,27,38,.32)}
                .rd-plans small{display:block;font:700 .58rem/1 ui-sans-serif,system-ui;letter-spacing:.14em;text-transform:uppercase;color:#9aa1b0}
                .rd-plans b{display:block;margin:8px 0 4px;font:800 1.5rem/1 system-ui,sans-serif;color:#191b26}
                .rd-plans .hot b{color:#fff}
                .rd-plans p{margin:0;font:400 .74rem/1.3 system-ui,sans-serif;color:#9aa1b0}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_rounded_note",
            name = "Nota Redondeada",
            category = LibraryCategory.CARDS.name,
            description = "Nota tipo papel con cinta y esquina marcada.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="rd-note"><span class="tape"></span><p>Recordar: los radios grandes piden menos contraste en los bordes.</p><small>Diseño · hoy</small></article>
            """.trimIndent(),
            cssSnippet = """
                .rd-note{position:relative;max-width:260px;padding:22px 18px 16px;border-radius:6px 26px 26px 26px;background:#fffbe8;box-shadow:0 14px 30px rgba(23,26,40,.12);font-family:system-ui,sans-serif}
                .rd-note .tape{position:absolute;top:-9px;left:22px;width:52px;height:18px;background:rgba(255,168,92,.65);transform:rotate(-4deg);border-radius:3px}
                .rd-note p{margin:0 0 12px;font:400 .86rem/1.6 system-ui,sans-serif;color:#4b4535}
                .rd-note small{font:600 .62rem/1 ui-sans-serif,system-ui;letter-spacing:.12em;text-transform:uppercase;color:#a89b6f}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_rounded_download",
            name = "Tarjeta de Descarga",
            category = LibraryCategory.CARDS.name,
            description = "Progreso de descarga con acción principal.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="rd-dl"><div class="row"><b>forge-v1.3.apk</b><small>22 MB</small></div><div class="bar"><i></i></div><div class="row"><small>Descargando…</small><button type="button">Cancelar</button></div></article>
            """.trimIndent(),
            cssSnippet = """
                .rd-dl{max-width:320px;padding:18px;border-radius:26px;background:#fff;box-shadow:0 16px 34px rgba(23,26,40,.1);font-family:system-ui,sans-serif}
                .rd-dl .row{display:flex;align-items:center;justify-content:space-between;gap:8px}
                .rd-dl b{font:600 .86rem/1.3 system-ui,sans-serif;color:#191b26}
                .rd-dl small{font:400 .7rem/1.4 system-ui,sans-serif;color:#9aa1b0}
                .rd-dl .bar{height:8px;margin:12px 0;border-radius:99px;background:#f1f2f6;overflow:hidden}
                .rd-dl .bar i{display:block;width:64%;height:100%;border-radius:99px;background:linear-gradient(90deg,#ff8b3d,#ffb27a)}
                .rd-dl button{padding:7px 12px;border:0;border-radius:999px;background:#f1f2f6;color:#6b7280;font:700 .72rem/1 system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val heroDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g5_hero_glass_split",
            name = "Hero de Cristal Partido",
            category = LibraryCategory.HERO.name,
            description = "Texto a la izquierda y tarjeta flotante a la derecha.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <header class="gl-hero"><div><h1>Diseño que se siente</h1><p>Superficies translúcidas con jerarquía real.</p></div><aside><b>600</b><small>diseños</small></aside></header>
            """.trimIndent(),
            cssSnippet = """
                .gl-hero{display:grid;grid-template-columns:1fr;gap:14px;padding:26px;border-radius:26px;background:linear-gradient(160deg,rgba(255,255,255,.14),rgba(255,255,255,.04));border:1px solid rgba(255,255,255,.26);backdrop-filter:blur(16px);-webkit-backdrop-filter:blur(16px);color:#f8fafc;max-width:640px}
                .gl-hero h1{margin:0 0 9px;font:800 clamp(1.5rem,5.4vw,2.2rem)/1.1 system-ui,sans-serif;letter-spacing:-.02em}
                .gl-hero p{margin:0;font:400 .9rem/1.55 system-ui,sans-serif;color:rgba(248,250,252,.72)}
                .gl-hero aside{display:grid;place-items:center;padding:18px;border-radius:18px;background:rgba(255,255,255,.14);border:1px solid rgba(255,255,255,.3);text-align:center}
                .gl-hero aside b{font:800 1.7rem/1 system-ui,sans-serif;color:#ffc59b}
                .gl-hero aside small{font:600 .62rem/1 ui-sans-serif,system-ui;letter-spacing:.16em;text-transform:uppercase;color:rgba(248,250,252,.6)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_glass_onboarding",
            name = "Bienvenida de Cristal",
            category = LibraryCategory.HERO.name,
            description = "Primera pantalla con icono, titular y avance por puntos.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="gl-onb"><span class="ic">✦</span><h1>Todo tu taller, en el bolsillo</h1><p>Genera, revisa y publica sin abrir el portátil.</p><div class="dots"><i class="on"></i><i></i><i></i></div><button type="button">Empezar</button></section>
            """.trimIndent(),
            cssSnippet = """
                .gl-onb{display:flex;flex-direction:column;align-items:center;gap:12px;max-width:360px;padding:30px 24px;border-radius:30px;background:linear-gradient(160deg,rgba(255,255,255,.16),rgba(255,255,255,.05));border:1px solid rgba(255,255,255,.3);backdrop-filter:blur(20px);-webkit-backdrop-filter:blur(20px);text-align:center;color:#f8fafc;box-shadow:inset 0 1px 0 rgba(255,255,255,.5),0 26px 52px rgba(8,10,24,.45)}
                .gl-onb .ic{display:grid;place-items:center;width:56px;height:56px;border-radius:20px;background:rgba(255,154,92,.28);border:1px solid rgba(255,154,92,.6);font-size:1.3rem}
                .gl-onb h1{margin:0;font:800 1.3rem/1.25 system-ui,sans-serif;letter-spacing:-.02em;max-width:24ch}
                .gl-onb p{margin:0;font:400 .86rem/1.55 system-ui,sans-serif;color:rgba(248,250,252,.72);max-width:28ch}
                .gl-onb .dots{display:flex;gap:6px;margin:6px 0}
                .gl-onb .dots i{width:7px;height:7px;border-radius:50%;background:rgba(255,255,255,.3)}
                .gl-onb .dots i.on{background:#ff9a5c;width:20px;border-radius:99px}
                .gl-onb button{width:100%;padding:13px;border:0;border-radius:16px;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#2a1204;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_rounded_hero",
            name = "Hero Redondeado",
            category = LibraryCategory.HERO.name,
            description = "Bloque de portada con esquinas amplias y dos acciones.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <header class="rd-hero"><span class="rd-eyebrow">Beta abierta</span><h1>Diseña como si fuera fácil</h1><p>Y publícalo como si fuera obvio.</p><div class="rd-actions"><button type="button">Empezar</button><button class="ghost" type="button">Ver más</button></div></header>
            """.trimIndent(),
            cssSnippet = """
                .rd-hero{max-width:560px;padding:30px 24px;border-radius:40px;background:linear-gradient(160deg,#fff5ec,#ffffff);box-shadow:0 24px 48px rgba(23,26,40,.1);font-family:system-ui,sans-serif;text-align:center;border:1px solid #fdf1e6}
                .rd-eyebrow{display:inline-block;margin-bottom:14px;padding:6px 13px;border-radius:999px;background:#ffe6d2;color:#a34c0f;font:700 .62rem/1 ui-sans-serif,system-ui;letter-spacing:.12em;text-transform:uppercase}
                .rd-hero h1{margin:0 0 10px;font:800 clamp(1.6rem,5.6vw,2.4rem)/1.08 system-ui,sans-serif;color:#191b26;letter-spacing:-.028em}
                .rd-hero p{margin:0 0 20px;font:400 .93rem/1.55 system-ui,sans-serif;color:#6b7280}
                .rd-actions{display:flex;gap:9px;justify-content:center;flex-wrap:wrap}
                .rd-actions button{padding:13px 24px;border:0;border-radius:999px;background:#191b26;color:#fff;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
                .rd-actions button.ghost{background:#fff;color:#191b26;box-shadow:inset 0 0 0 1.5px #e8eaf0}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_rounded_app_hero",
            name = "Portada de App Redondeada",
            category = LibraryCategory.HERO.name,
            description = "Portada móvil con saludo, cifra y acceso rápido.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <header class="rd-app"><div class="hi"><span>HS</span><div><small>Buenos días</small><b>Hola, Sara</b></div></div><div class="big"><small>Proyectos activos</small><strong>6</strong></div><div class="quick"><span>Nuevo</span><span>Importar</span></div></header>
            """.trimIndent(),
            cssSnippet = """
                .rd-app{max-width:360px;padding:20px;border-radius:34px;background:linear-gradient(165deg,#ffffff,#f7f8fb);box-shadow:0 22px 44px rgba(23,26,40,.12);font-family:system-ui,sans-serif}
                .rd-app .hi{display:flex;align-items:center;gap:10px;margin-bottom:18px}
                .rd-app .hi span{display:grid;place-items:center;width:42px;height:42px;border-radius:16px;background:#ffe6d2;color:#a34c0f;font:800 .8rem/1 system-ui,sans-serif}
                .rd-app .hi small{display:block;font:400 .68rem/1.3 system-ui,sans-serif;color:#9aa1b0}
                .rd-app .hi b{font:700 .95rem/1.3 system-ui,sans-serif;color:#191b26}
                .rd-app .big{padding:18px;border-radius:24px;background:#191b26;color:#fff;margin-bottom:12px}
                .rd-app .big small{font:600 .58rem/1 ui-sans-serif,system-ui;letter-spacing:.14em;text-transform:uppercase;color:rgba(255,255,255,.6)}
                .rd-app .big strong{display:block;margin-top:6px;font:800 2rem/1 system-ui,sans-serif}
                .rd-app .quick{display:flex;gap:8px}
                .rd-app .quick span{flex:1;padding:12px;border-radius:18px;background:#fff;color:#191b26;font:600 .8rem/1 system-ui,sans-serif;text-align:center;box-shadow:0 8px 18px rgba(23,26,40,.08)}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val navigationDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g5_nav_pill_glass",
            name = "Navegación Píldora de Cristal",
            category = LibraryCategory.NAVIGATION.name,
            description = "Barra superior flotante con pastilla activa luminosa.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <nav class="gl-nav"><b>F</b><a class="on" href="#">Inicio</a><a href="#">Diseños</a><a href="#">Docs</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .gl-nav{display:inline-flex;align-items:center;gap:3px;padding:7px;border-radius:999px;background:rgba(12,14,24,.55);border:1px solid rgba(255,255,255,.2);backdrop-filter:blur(20px) saturate(180%);-webkit-backdrop-filter:blur(20px);box-shadow:0 14px 34px rgba(0,0,0,.4),inset 0 1px 0 rgba(255,255,255,.28);overflow-x:auto;max-width:100%}
                .gl-nav b{flex:0 0 30px;height:30px;border-radius:50%;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#0c0d11;font:800 .85rem/30px system-ui,sans-serif;text-align:center;box-shadow:inset 0 1px 0 rgba(255,255,255,.6)}
                .gl-nav a{padding:8px 14px;border-radius:999px;color:rgba(248,250,252,.72);font:600 .78rem/1 system-ui,sans-serif;text-decoration:none;white-space:nowrap}
                .gl-nav a.on{background:rgba(255,255,255,.18);color:#fff;box-shadow:inset 0 1px 0 rgba(255,255,255,.5)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_tab_glass",
            name = "Pestañas de Cristal",
            category = LibraryCategory.NAVIGATION.name,
            description = "Pestañas con indicador deslizante translúcido.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <nav class="gl-tabs"><a class="on" href="#">Hoy</a><a href="#">Semana</a><a href="#">Mes</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .gl-tabs{display:inline-flex;padding:5px;border-radius:16px;background:rgba(255,255,255,.1);border:1px solid rgba(255,255,255,.24);backdrop-filter:blur(14px);-webkit-backdrop-filter:blur(14px);box-shadow:inset 0 1px 0 rgba(255,255,255,.35)}
                .gl-tabs a{padding:9px 18px;border-radius:12px;color:rgba(248,250,252,.7);font:600 .8rem/1 system-ui,sans-serif;text-decoration:none}
                .gl-tabs a.on{background:rgba(255,255,255,.24);color:#fff;box-shadow:0 4px 14px rgba(0,0,0,.25),inset 0 1px 0 rgba(255,255,255,.5)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_rounded_nav",
            name = "Barra Redondeada Flotante",
            category = LibraryCategory.NAVIGATION.name,
            description = "Barra despegada del borde con esquinas muy suaves.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <nav class="rd-nav"><a class="on" href="#">Inicio</a><a href="#">Buscar</a><a href="#">Perfil</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .rd-nav{display:flex;gap:4px;padding:7px;border-radius:26px;background:#fff;box-shadow:0 2px 6px rgba(23,26,40,.06),0 18px 34px rgba(23,26,40,.14);max-width:320px;font-family:system-ui,sans-serif}
                .rd-nav a{flex:1;text-align:center;padding:11px 4px;border-radius:20px;color:#8b90a0;font:600 .76rem/1 system-ui,sans-serif;text-decoration:none}
                .rd-nav a.on{background:#191b26;color:#fff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_rounded_tabs",
            name = "Pestañas Redondeadas",
            category = LibraryCategory.NAVIGATION.name,
            description = "Pestañas con fondo gris y activa blanca elevada.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <nav class="rd-tabs"><a class="on" href="#">Resumen</a><a href="#">Detalle</a><a href="#">Historial</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .rd-tabs{display:inline-flex;gap:4px;padding:5px;border-radius:20px;background:#f1f2f6;font-family:system-ui,sans-serif}
                .rd-tabs a{padding:9px 16px;border-radius:16px;color:#7b8194;font:600 .78rem/1 system-ui,sans-serif;text-decoration:none}
                .rd-tabs a.on{background:#fff;color:#191b26;box-shadow:0 4px 10px rgba(23,26,40,.12)}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val formDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g5_input_glass",
            name = "Campo de Cristal",
            category = LibraryCategory.FORMS.name,
            description = "Formulario de acceso sobre cristal con foco luminoso.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <form class="gl-form"><h2>Entrar</h2><input type="email" placeholder="correo@dominio.com"><input type="password" placeholder="Contraseña"><button type="button">Acceder</button></form>
            """.trimIndent(),
            cssSnippet = """
                .gl-form{display:flex;flex-direction:column;gap:11px;max-width:320px;padding:22px;border-radius:24px;background:rgba(255,255,255,.12);border:1px solid rgba(255,255,255,.3);backdrop-filter:blur(18px) saturate(160%);-webkit-backdrop-filter:blur(18px);box-shadow:0 24px 46px rgba(8,10,24,.45),inset 0 1px 0 rgba(255,255,255,.48);color:#f8fafc}
                .gl-form h2{margin:0 0 6px;font:600 1.15rem/1.2 system-ui,sans-serif}
                .gl-form input{padding:12px 14px;border-radius:14px;border:1px solid rgba(255,255,255,.28);background:rgba(8,10,20,.36);color:#f8fafc;font:400 .9rem/1.4 system-ui,sans-serif}
                .gl-form input::placeholder{color:rgba(248,250,252,.5)}
                .gl-form input:focus{outline:none;border-color:rgba(255,154,92,.9);box-shadow:0 0 0 3px rgba(255,107,26,.25)}
                .gl-form button{padding:12px;border:0;border-radius:14px;background:linear-gradient(145deg,#ff9a5c,#ff6b1a);color:#0c0d11;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer;box-shadow:inset 0 1px 0 rgba(255,255,255,.5)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_search_glass",
            name = "Buscador de Cristal",
            category = LibraryCategory.FORMS.name,
            description = "Campo de búsqueda con icono dentro y atajo de teclado.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="gl-search"><svg viewBox="0 0 16 16" width="15" height="15" fill="none" stroke="currentColor" stroke-width="1.9"><circle cx="7" cy="7" r="4.6"/><path d="M10.4 10.4L14 14"/></svg><span>Buscar diseños…</span><kbd>⌘K</kbd></div>
            """.trimIndent(),
            cssSnippet = """
                .gl-search{display:flex;align-items:center;gap:9px;max-width:340px;padding:11px 14px;border-radius:16px;background:rgba(255,255,255,.12);border:1px solid rgba(255,255,255,.28);backdrop-filter:blur(14px);-webkit-backdrop-filter:blur(14px);color:rgba(248,250,252,.72);box-shadow:inset 0 1px 0 rgba(255,255,255,.42)}
                .gl-search svg{flex:0 0 15px}
                .gl-search span{flex:1;font:400 .86rem/1 system-ui,sans-serif}
                .gl-search kbd{padding:3px 7px;border-radius:6px;background:rgba(255,255,255,.16);border:1px solid rgba(255,255,255,.24);font:600 .66rem/1.2 ui-monospace,monospace;color:rgba(248,250,252,.8)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_rounded_form",
            name = "Formulario Redondeado",
            category = LibraryCategory.FORMS.name,
            description = "Campos con radio 18 px y botón píldora.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <form class="rd-form"><h2>Crea tu cuenta</h2><input placeholder="Nombre"><input type="email" placeholder="Correo"><button type="button">Crear cuenta</button><small>Sin tarjeta.</small></form>
            """.trimIndent(),
            cssSnippet = """
                .rd-form{display:flex;flex-direction:column;gap:10px;max-width:320px;padding:22px;border-radius:34px;background:#fff;box-shadow:0 2px 6px rgba(23,26,40,.05),0 24px 44px rgba(23,26,40,.12);font-family:system-ui,sans-serif}
                .rd-form h2{margin:0 0 8px;font:700 1.2rem/1.2 system-ui,sans-serif;color:#191b26;letter-spacing:-.01em}
                .rd-form input{padding:13px 16px;border-radius:18px;border:1.5px solid #e8eaf0;background:#f8f9fc;color:#191b26;font:400 .9rem/1.4 system-ui,sans-serif}
                .rd-form input:focus{outline:none;border-color:#ff8b3d;background:#fff}
                .rd-form button{padding:13px;border:0;border-radius:999px;background:#191b26;color:#fff;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
                .rd-form small{text-align:center;font:400 .7rem/1 system-ui,sans-serif;color:#9aa1b0}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_rounded_stepper",
            name = "Pasos Redondeados",
            category = LibraryCategory.FORMS.name,
            description = "Indicador de progreso con círculos unidos por línea.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="rd-steps"><div class="done"><i>1</i><b>Datos</b></div><span></span><div class="on"><i>2</i><b>Pago</b></div><span></span><div><i>3</i><b>Listo</b></div></div>
            """.trimIndent(),
            cssSnippet = """
                .rd-steps{display:flex;align-items:center;gap:6px;width:100%;max-width:360px;font-family:system-ui,sans-serif}
                .rd-steps div{display:flex;flex-direction:column;align-items:center;gap:6px}
                .rd-steps i{display:grid;place-items:center;width:30px;height:30px;border-radius:50%;background:#eef0f5;color:#8b90a0;font:700 .76rem/1 system-ui,sans-serif;font-style:normal}
                .rd-steps .done i{background:#22c55e;color:#fff}
                .rd-steps .on i{background:#191b26;color:#fff}
                .rd-steps b{font:600 .66rem/1 system-ui,sans-serif;color:#8b90a0}
                .rd-steps .on b{color:#191b26}
                .rd-steps span{flex:1;height:2px;background:#eef0f5;border-radius:9px}
                .rd-steps .done+span{background:#22c55e}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val layoutDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g5_list_glass",
            name = "Lista Glass con Separadores",
            category = LibraryCategory.LAYOUT.name,
            description = "Filas de contenido sobre cristal con divisores tenues.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="gl-list"><header>Ajustes rápidos</header><div><b>Notificaciones</b><span>Activadas</span></div><div><b>Modo oscuro</b><span>Sistema</span></div><div><b>Idioma</b><span>Español</span></div></section>
            """.trimIndent(),
            cssSnippet = """
                .gl-list{max-width:340px;border-radius:22px;background:rgba(255,255,255,.1);border:1px solid rgba(255,255,255,.24);backdrop-filter:blur(16px);-webkit-backdrop-filter:blur(16px);overflow:hidden;box-shadow:0 18px 38px rgba(8,10,24,.4)}
                .gl-list header{padding:13px 16px;border-bottom:1px solid rgba(255,255,255,.16);font:700 .62rem/1 ui-sans-serif,system-ui;letter-spacing:.16em;text-transform:uppercase;color:rgba(248,250,252,.62)}
                .gl-list div{display:flex;justify-content:space-between;align-items:center;padding:13px 16px;border-bottom:1px solid rgba(255,255,255,.1)}
                .gl-list div:last-child{border-bottom:0}
                .gl-list b{font:500 .86rem/1.3 system-ui,sans-serif;color:#f8fafc}
                .gl-list span{font:400 .78rem/1.3 system-ui,sans-serif;color:rgba(248,250,252,.6)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_rounded_list",
            name = "Lista Redondeada",
            category = LibraryCategory.LAYOUT.name,
            description = "Filas independientes con separación, no una tabla pegada.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="rd-list"><div><b>Diseños guardados</b><span>18</span></div><div><b>Proyectos</b><span>6</span></div><div><b>Exportaciones</b><span>3</span></div></section>
            """.trimIndent(),
            cssSnippet = """
                .rd-list{display:flex;flex-direction:column;gap:8px;max-width:320px;font-family:system-ui,sans-serif}
                .rd-list div{display:flex;align-items:center;justify-content:space-between;padding:15px 18px;border-radius:22px;background:#fff;box-shadow:0 6px 16px rgba(23,26,40,.07)}
                .rd-list b{font:500 .88rem/1.3 system-ui,sans-serif;color:#191b26}
                .rd-list span{font:700 .82rem/1 ui-monospace,monospace;color:#8b90a0}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_rounded_compare",
            name = "Comparador Redondeado",
            category = LibraryCategory.LAYOUT.name,
            description = "Dos columnas enfrentadas con separador vertical.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="rd-cmp"><div><b>Antes</b><span>3 herramientas</span><span>8 pasos</span></div><div class="vs">→</div><div><b>Ahora</b><span>1 herramienta</span><span>3 pasos</span></div></section>
            """.trimIndent(),
            cssSnippet = """
                .rd-cmp{display:flex;align-items:center;gap:12px;max-width:400px;padding:18px;border-radius:28px;background:#fff;box-shadow:0 16px 34px rgba(23,26,40,.1);font-family:system-ui,sans-serif}
                .rd-cmp>div:not(.vs){flex:1;display:flex;flex-direction:column;gap:5px}
                .rd-cmp b{font:700 .82rem/1 system-ui,sans-serif;color:#191b26}
                .rd-cmp span{font:400 .72rem/1.4 system-ui,sans-serif;color:#9aa1b0}
                .rd-cmp .vs{flex:0 0 30px;display:grid;place-items:center;height:30px;border-radius:50%;background:#fff1e6;color:#c25a12;font-size:.9rem}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val dashboardDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g5_stat_tile",
            name = "Baldosa de Métrica Glass",
            category = LibraryCategory.DASHBOARD.name,
            description = "Cifra con degradado bajo cristal y variación en verde.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="gl-stat"><small>Ingresos</small><b>18.240€</b><em>+12,4% este mes</em></div>
            """.trimIndent(),
            cssSnippet = """
                .gl-stat{position:relative;padding:18px 20px;border-radius:20px;background:linear-gradient(140deg,rgba(120,220,255,.22),rgba(255,255,255,.06));border:1px solid rgba(255,255,255,.3);backdrop-filter:blur(16px);-webkit-backdrop-filter:blur(16px);box-shadow:0 16px 34px rgba(8,14,30,.42),inset 0 1px 0 rgba(255,255,255,.45);max-width:230px;color:#eef6ff}
                .gl-stat small{display:block;font:600 .6rem/1 ui-sans-serif,system-ui;letter-spacing:.16em;text-transform:uppercase;color:rgba(238,246,255,.66)}
                .gl-stat b{display:block;margin:9px 0 6px;font:800 1.55rem/1 system-ui,sans-serif;letter-spacing:-.02em}
                .gl-stat em{font:600 .68rem/1 ui-sans-serif,system-ui;font-style:normal;color:#6ee7b7}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_kpi_glass_row",
            name = "Fila de KPIs Glass",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tres tarjetas de cristal con datos y acción.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="gl-row2"><div><small>Activos</small><b>842</b></div><div><small>Nuevos</small><b>126</b></div><div><small>Bajas</small><b>9</b></div></section>
            """.trimIndent(),
            cssSnippet = """
                .gl-row2{display:grid;grid-template-columns:repeat(3,1fr);gap:9px;max-width:420px;padding:12px;border-radius:22px;background:rgba(255,255,255,.08);border:1px solid rgba(255,255,255,.22);backdrop-filter:blur(14px);-webkit-backdrop-filter:blur(14px)}
                .gl-row2 div{padding:12px 10px;border-radius:14px;background:rgba(255,255,255,.12);border:1px solid rgba(255,255,255,.24);text-align:center}
                .gl-row2 small{display:block;font:600 .56rem/1 ui-sans-serif,system-ui;letter-spacing:.12em;text-transform:uppercase;color:rgba(248,250,252,.62)}
                .gl-row2 b{display:block;margin-top:7px;font:800 1.05rem/1 system-ui,sans-serif;color:#f8fafc}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_progress_glass",
            name = "Progreso Glass",
            category = LibraryCategory.DASHBOARD.name,
            description = "Barra de progreso con relleno luminoso y porcentaje.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="gl-prog"><header><span>Almacenamiento</span><b>68%</b></header><div class="track"><i></i></div><small>6,8 de 10 GB</small></div>
            """.trimIndent(),
            cssSnippet = """
                .gl-prog{max-width:320px;padding:16px 18px;border-radius:20px;background:rgba(255,255,255,.1);border:1px solid rgba(255,255,255,.26);backdrop-filter:blur(14px);-webkit-backdrop-filter:blur(14px);color:#f8fafc;box-shadow:inset 0 1px 0 rgba(255,255,255,.4)}
                .gl-prog header{display:flex;justify-content:space-between;align-items:baseline;margin-bottom:11px}
                .gl-prog header span{font:600 .78rem/1 system-ui,sans-serif;color:rgba(248,250,252,.8)}
                .gl-prog header b{font:700 .82rem/1 system-ui,sans-serif;color:#ffc59b}
                .gl-prog .track{height:9px;border-radius:99px;background:rgba(255,255,255,.16);overflow:hidden;border:1px solid rgba(255,255,255,.14)}
                .gl-prog .track i{display:block;width:68%;height:100%;border-radius:99px;background:linear-gradient(90deg,#ff9a5c,#ffd0a8);box-shadow:0 0 14px rgba(255,154,92,.75)}
                .gl-prog small{display:block;margin-top:9px;font:400 .7rem/1 system-ui,sans-serif;color:rgba(248,250,252,.6)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_chart_glass",
            name = "Gráfico Glass",
            category = LibraryCategory.DASHBOARD.name,
            description = "Área suave bajo superficie de cristal con leyenda.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="gl-chart"><header><b>Tráfico</b><span>últimos 7 d</span></header><svg viewBox="0 0 220 60" preserveAspectRatio="none"><defs><linearGradient id="glg1" x1="0" y1="0" x2="0" y2="1"><stop offset="0%" stop-color="#7dd3fc" stop-opacity=".6"/><stop offset="100%" stop-color="#7dd3fc" stop-opacity="0"/></linearGradient></defs><path d="M0 48 L31 38 L62 43 L93 24 L124 30 L155 15 L186 21 L220 8 L220 60 L0 60 Z" fill="url(#glg1)"/><path d="M0 48 L31 38 L62 43 L93 24 L124 30 L155 15 L186 21 L220 8" fill="none" stroke="#bae6fd" stroke-width="2"/></svg></div>
            """.trimIndent(),
            cssSnippet = """
                .gl-chart{max-width:340px;padding:16px;border-radius:22px;background:rgba(255,255,255,.1);border:1px solid rgba(255,255,255,.26);backdrop-filter:blur(16px);-webkit-backdrop-filter:blur(16px);box-shadow:0 18px 38px rgba(8,10,24,.42),inset 0 1px 0 rgba(255,255,255,.4);color:#f8fafc}
                .gl-chart header{display:flex;align-items:baseline;justify-content:space-between;margin-bottom:10px}
                .gl-chart b{font:600 .9rem/1.2 system-ui,sans-serif}
                .gl-chart span{font:400 .7rem/1 system-ui,sans-serif;color:rgba(248,250,252,.6)}
                .gl-chart svg{display:block;width:100%;height:60px}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_glass_table",
            name = "Tabla de Cristal",
            category = LibraryCategory.DASHBOARD.name,
            description = "Filas de datos sobre superficie translúcida con cabecera tenue.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <table class="gl-tbl"><thead><tr><th>Plan</th><th>Uso</th></tr></thead><tbody><tr><td>Base</td><td>12%</td></tr><tr><td>Pro</td><td>68%</td></tr><tr><td>Team</td><td>20%</td></tr></tbody></table>
            """.trimIndent(),
            cssSnippet = """
                .gl-tbl{width:100%;max-width:340px;border-collapse:collapse;border-radius:20px;overflow:hidden;background:rgba(255,255,255,.1);border:1px solid rgba(255,255,255,.24);backdrop-filter:blur(14px);-webkit-backdrop-filter:blur(14px);color:#f8fafc;font-family:system-ui,sans-serif}
                .gl-tbl th{padding:11px 14px;background:rgba(255,255,255,.12);font:700 .58rem/1 ui-sans-serif,system-ui;letter-spacing:.14em;text-transform:uppercase;color:rgba(248,250,252,.66);text-align:left}
                .gl-tbl td{padding:11px 14px;border-top:1px solid rgba(255,255,255,.1);font:400 .82rem/1.4 system-ui,sans-serif}
                .gl-tbl td:last-child,.gl-tbl th:last-child{text-align:right}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_squircle_stat",
            name = "Métrica Squircle",
            category = LibraryCategory.DASHBOARD.name,
            description = "Cuadrado redondeado casi circular con cifra central.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="rd-sq"><small>Proyectos</small><b>27</b><em>+4 esta semana</em></div>
            """.trimIndent(),
            cssSnippet = """
                .rd-sq{display:grid;place-items:center;gap:3px;width:148px;height:148px;border-radius:46px;background:#fff;box-shadow:inset 0 -4px 0 rgba(23,26,40,.04),0 18px 36px rgba(23,26,40,.12);text-align:center;font-family:system-ui,sans-serif}
                .rd-sq small{font:600 .58rem/1 ui-sans-serif,system-ui;letter-spacing:.14em;text-transform:uppercase;color:#9aa1b0}
                .rd-sq b{font:800 2rem/1 system-ui,sans-serif;color:#191b26}
                .rd-sq em{font:600 .62rem/1 ui-sans-serif,system-ui;font-style:normal;color:#16a34a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_rounded_progress",
            name = "Progreso Redondeado",
            category = LibraryCategory.DASHBOARD.name,
            description = "Anillo de progreso con porcentaje dentro.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="rd-ring"><div><b>72%</b><small>completado</small></div></div>
            """.trimIndent(),
            cssSnippet = """
                .rd-ring{display:grid;place-items:center;width:140px;height:140px;border-radius:50%;background:conic-gradient(#ff8b3d 0 72%,#f1f2f6 72% 100%);box-shadow:0 16px 32px rgba(23,26,40,.1);font-family:system-ui,sans-serif}
                .rd-ring div{display:grid;place-items:center;width:108px;height:108px;border-radius:50%;background:#fff;text-align:center}
                .rd-ring b{font:800 1.5rem/1 system-ui,sans-serif;color:#191b26}
                .rd-ring small{font:500 .62rem/1 system-ui,sans-serif;color:#9aa1b0}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val widgetDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g5_sheet_glass",
            name = "Hoja Inferior de Cristal",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Bottom sheet con asa, acciones y desenfoque de fondo.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="gl-sheet"><i class="gl-handle"></i><h3>Compartir proyecto</h3><p>Elige cómo quieres enviarlo.</p><button type="button">Enlace público</button><button type="button" class="ghost">Exportar ZIP</button></div>
            """.trimIndent(),
            cssSnippet = """
                .gl-sheet{max-width:400px;padding:14px 20px 24px;border-radius:30px 30px 0 0;background:rgba(18,20,32,.75);border:1px solid rgba(255,255,255,.18);border-bottom:0;backdrop-filter:blur(26px) saturate(180%);-webkit-backdrop-filter:blur(26px);box-shadow:0 -20px 50px rgba(0,0,0,.5),inset 0 1px 0 rgba(255,255,255,.24);color:#f8fafc}
                .gl-handle{display:block;width:44px;height:5px;margin:0 auto 16px;border-radius:99px;background:rgba(255,255,255,.34)}
                .gl-sheet h3{margin:0 0 7px;font:600 1.05rem/1.3 system-ui,sans-serif}
                .gl-sheet p{margin:0 0 16px;font:400 .84rem/1.5 system-ui,sans-serif;color:rgba(248,250,252,.68)}
                .gl-sheet button{width:100%;padding:12px;margin-bottom:8px;border:1px solid rgba(255,255,255,.3);border-radius:16px;background:rgba(255,255,255,.16);color:#fff;font:700 .86rem/1 system-ui,sans-serif;cursor:pointer;backdrop-filter:blur(10px)}
                .gl-sheet button.ghost{background:transparent;margin-bottom:0}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_toast_glass",
            name = "Aviso de Cristal",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Notificación flotante translúcida con icono y acción.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="gl-toast"><i>✓</i><div><b>Sincronizado</b><small>todo al día</small></div><button type="button">Ver</button></div>
            """.trimIndent(),
            cssSnippet = """
                .gl-toast{display:flex;align-items:center;gap:11px;max-width:330px;padding:11px 14px;border-radius:18px;background:rgba(255,255,255,.16);border:1px solid rgba(255,255,255,.36);backdrop-filter:blur(18px) saturate(170%);-webkit-backdrop-filter:blur(18px);box-shadow:0 18px 38px rgba(8,10,24,.45),inset 0 1px 0 rgba(255,255,255,.5);color:#f8fafc}
                .gl-toast i{display:grid;place-items:center;flex:0 0 26px;height:26px;border-radius:50%;background:rgba(110,231,183,.9);color:#06281c;font:800 .78rem/1 system-ui,sans-serif;font-style:normal}
                .gl-toast b{display:block;font:600 .85rem/1.3 system-ui,sans-serif}
                .gl-toast small{font:400 .7rem/1 system-ui,sans-serif;color:rgba(248,250,252,.66)}
                .gl-toast button{margin-left:auto;padding:7px 12px;border-radius:999px;border:1px solid rgba(255,255,255,.34);background:rgba(255,255,255,.14);color:#ffc59b;font:700 .72rem/1 system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_chip_glass",
            name = "Chips Filtro Glass",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Fila de etiquetas seleccionables con brillo.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="gl-chips"><span class="on">Todo</span><span>Diseño</span><span>Código</span><span>Docs</span></div>
            """.trimIndent(),
            cssSnippet = """
                .gl-chips{display:flex;gap:7px;flex-wrap:wrap;padding:10px;border-radius:18px;background:rgba(255,255,255,.08);border:1px solid rgba(255,255,255,.2);backdrop-filter:blur(12px);-webkit-backdrop-filter:blur(12px)}
                .gl-chips span{padding:7px 13px;border-radius:999px;border:1px solid rgba(255,255,255,.24);background:rgba(255,255,255,.08);color:rgba(248,250,252,.78);font:600 .74rem/1 system-ui,sans-serif}
                .gl-chips span.on{background:rgba(255,154,92,.9);border-color:rgba(255,154,92,.9);color:#0c0d11;box-shadow:inset 0 1px 0 rgba(255,255,255,.5)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_glass_dialog",
            name = "Diálogo de Cristal",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Modal centrado con fondo difuminado y dos acciones.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="gl-dlg"><h3>¿Eliminar el proyecto?</h3><p>Se moverá a la papelera y podrás recuperarlo 30 días.</p><div class="row"><button class="ghost" type="button">Cancelar</button><button type="button">Eliminar</button></div></div>
            """.trimIndent(),
            cssSnippet = """
                .gl-dlg{max-width:340px;padding:22px;border-radius:24px;background:rgba(20,22,34,.72);border:1px solid rgba(255,255,255,.22);backdrop-filter:blur(24px) saturate(170%);-webkit-backdrop-filter:blur(24px);box-shadow:0 30px 60px rgba(0,0,0,.55),inset 0 1px 0 rgba(255,255,255,.3);color:#f8fafc}
                .gl-dlg h3{margin:0 0 8px;font:600 1.05rem/1.3 system-ui,sans-serif}
                .gl-dlg p{margin:0 0 18px;font:400 .85rem/1.55 system-ui,sans-serif;color:rgba(248,250,252,.7)}
                .gl-dlg .row{display:flex;gap:8px}
                .gl-dlg button{flex:1;padding:11px;border:0;border-radius:14px;background:rgba(248,113,113,.92);color:#2a0808;font:700 .84rem/1 system-ui,sans-serif;cursor:pointer}
                .gl-dlg button.ghost{background:rgba(255,255,255,.14);color:#f8fafc;border:1px solid rgba(255,255,255,.28)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_badge_glass",
            name = "Insignia Glass",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Etiqueta de estado con punto luminoso.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <span class="gl-badge"><i></i>En directo</span>
            """.trimIndent(),
            cssSnippet = """
                .gl-badge{display:inline-flex;align-items:center;gap:7px;padding:7px 13px;border-radius:999px;background:rgba(255,255,255,.14);border:1px solid rgba(255,255,255,.34);backdrop-filter:blur(12px);-webkit-backdrop-filter:blur(12px);color:#f8fafc;font:600 .74rem/1 system-ui,sans-serif;box-shadow:inset 0 1px 0 rgba(255,255,255,.45)}
                .gl-badge i{width:7px;height:7px;border-radius:50%;background:#4ade80;box-shadow:0 0 0 3px rgba(74,222,128,.28);animation:glpulse 2s ease-in-out infinite}
                @keyframes glpulse{50%{box-shadow:0 0 0 6px rgba(74,222,128,.12)}}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_rounded_toggle",
            name = "Interruptor Redondeado",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Interruptor grande con etiqueta y estado.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="rd-tog"><div><b>Sincronización</b><small>Al instante en todos tus equipos</small></div><span class="on"><i></i></span></div>
            """.trimIndent(),
            cssSnippet = """
                .rd-tog{display:flex;align-items:center;gap:14px;max-width:330px;padding:16px 18px;border-radius:26px;background:#fff;box-shadow:0 2px 6px rgba(23,26,40,.05),0 16px 32px rgba(23,26,40,.1);font-family:system-ui,sans-serif}
                .rd-tog div{flex:1}
                .rd-tog b{display:block;font:600 .9rem/1.3 system-ui,sans-serif;color:#191b26}
                .rd-tog small{font:400 .72rem/1.4 system-ui,sans-serif;color:#9aa1b0}
                .rd-tog span{flex:0 0 56px;height:32px;padding:4px;border-radius:999px;background:#e8eaf0;display:block;transition:background .2s}
                .rd-tog span.on{background:#22c55e}
                .rd-tog span i{display:block;width:24px;height:24px;border-radius:50%;background:#fff;box-shadow:0 2px 5px rgba(0,0,0,.2);transition:transform .22s}
                .rd-tog span.on i{transform:translateX(24px)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_rounded_chip",
            name = "Chips Redondeados",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Etiquetas suaves con contador incluido.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="rd-chips"><span>Todo <b>600</b></span><span class="on">Glass <b>25</b></span><span>Robots <b>25</b></span></div>
            """.trimIndent(),
            cssSnippet = """
                .rd-chips{display:flex;gap:7px;flex-wrap:wrap;font-family:system-ui,sans-serif}
                .rd-chips span{display:inline-flex;align-items:center;gap:6px;padding:9px 15px;border-radius:999px;background:#fff;color:#4b5162;font:600 .76rem/1 system-ui,sans-serif;box-shadow:0 6px 14px rgba(23,26,40,.09)}
                .rd-chips span.on{background:#191b26;color:#fff}
                .rd-chips b{padding:2px 6px;border-radius:999px;background:rgba(255,255,255,.2);font:700 .62rem/1 ui-monospace,monospace}
                .rd-chips span:not(.on) b{background:#eef0f5;color:#8b90a0}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_rounded_bottomsheet",
            name = "Hoja Redondeada",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Panel inferior con esquinas de 34 px y asa.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="rd-bs"><i class="handle"></i><h3>Elige un destino</h3><div class="opts"><span>Web</span><span class="on">APK</span><span>Ambos</span></div><button type="button">Continuar</button></div>
            """.trimIndent(),
            cssSnippet = """
                .rd-bs{max-width:400px;padding:14px 20px 22px;border-radius:34px 34px 0 0;background:#fff;box-shadow:0 -16px 40px rgba(23,26,40,.16);font-family:system-ui,sans-serif}
                .rd-bs .handle{display:block;width:44px;height:5px;margin:0 auto 16px;border-radius:99px;background:#e2e5ec}
                .rd-bs h3{margin:0 0 14px;font:700 1.02rem/1.3 system-ui,sans-serif;color:#191b26}
                .rd-bs .opts{display:flex;gap:7px;margin-bottom:16px}
                .rd-bs .opts span{flex:1;padding:12px 6px;border-radius:18px;background:#f4f5f9;color:#6b7280;font:600 .8rem/1 system-ui,sans-serif;text-align:center}
                .rd-bs .opts span.on{background:#191b26;color:#fff}
                .rd-bs button{width:100%;padding:13px;border:0;border-radius:999px;background:#ff8b3d;color:#2a1204;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_rounded_banner",
            name = "Banner Redondeado",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Franja de aviso con icono, texto y enlace.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="rd-ban"><span class="ic">✦</span><p><b>Nuevo:</b> 125 diseños de glass, robots y pantallas.</p><a href="#">Ver</a></div>
            """.trimIndent(),
            cssSnippet = """
                .rd-ban{display:flex;align-items:center;gap:11px;max-width:420px;padding:13px 16px;border-radius:22px;background:linear-gradient(120deg,#191b26,#2b3040);color:#fff;box-shadow:0 16px 34px rgba(25,27,38,.3);font-family:system-ui,sans-serif}
                .rd-ban .ic{display:grid;place-items:center;flex:0 0 30px;height:30px;border-radius:50%;background:rgba(255,139,61,.9);color:#2a1204;font-size:.85rem}
                .rd-ban p{margin:0;flex:1;font:400 .8rem/1.45 system-ui,sans-serif;color:rgba(255,255,255,.86)}
                .rd-ban b{color:#fff}
                .rd-ban a{color:#ffb27a;font:700 .74rem/1 system-ui,sans-serif;text-decoration:none;white-space:nowrap}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g5_rounded_timer",
            name = "Temporizador Redondeado",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Cuenta atrás en píldora con acción de pausa.",
            variantTag = "Redondeada",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="rd-timer"><div><b>24:18</b><small>tiempo restante</small></div><button type="button">Pausar</button></div>
            """.trimIndent(),
            cssSnippet = """
                .rd-timer{display:flex;align-items:center;gap:16px;max-width:300px;padding:16px 20px;border-radius:28px;background:#fff;box-shadow:0 16px 34px rgba(23,26,40,.1);font-family:system-ui,sans-serif}
                .rd-timer b{display:block;font:800 1.5rem/1 ui-monospace,monospace;color:#191b26;letter-spacing:-.02em}
                .rd-timer small{font:500 .66rem/1.4 system-ui,sans-serif;color:#9aa1b0}
                .rd-timer button{margin-left:auto;padding:10px 16px;border:0;border-radius:999px;background:#f1f2f6;color:#191b26;font:700 .78rem/1 system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val all: List<LibraryComponent> = buildList {
        addAll(typographyDesigns)
        addAll(buttonDesigns)
        addAll(bottomBarDesigns)
        addAll(avatarDesigns)
        addAll(cardDesigns)
        addAll(heroDesigns)
        addAll(navigationDesigns)
        addAll(formDesigns)
        addAll(layoutDesigns)
        addAll(dashboardDesigns)
        addAll(widgetDesigns)
    }

    /** Las 25 piezas con cristal real (`backdrop-filter`). */
    val glassDesigns: List<LibraryComponent> = all.filter { it.variantTag == "Glass" }

    /** Las 25 piezas de esquinas muy redondeadas. */
    val roundedDesigns: List<LibraryComponent> = all.filter { it.variantTag == "Redondeada" }
}
