package com.example.model.catalog

import com.example.model.ComponentTargetPlatform
import com.example.model.LibraryCategory
import com.example.model.LibraryComponent

/**
 * DesignStyleCatalog — tercera generación del catálogo: 60 diseños (5 por categoría).
 *
 * Aporta ocho estilos visuales que las dos generaciones anteriores no cubrían, para que
 * una misma categoría se pueda pedir en lenguajes muy distintos:
 *
 *  · Glass      — superficies translúcidas, blur, bordes de luz
 *  · Neón       — alto contraste, glow, cian/magenta sobre negro
 *  · Brutalista — bordes gruesos, sombras duras, tipografía bold sin adornos
 *  · Pastel     — tonos suaves, radios grandes, sombras difusas
 *  · Editorial  — serif, reglas finas, aire, jerarquía de revista
 *  · Orgánico   — formas curvas, radios asimétricos, verde salvia
 *  · Retro      — 8 bits, paleta limitada, pixelado y sombras desplazadas
 *  · Terminal   — monoespaciado, prompt, densidad de consola
 *
 * Reglas de autoría (las mismas que las generaciones anteriores):
 *  - Mobile-first, sin overflow horizontal por debajo de 375 px.
 *  - Autocontenidos: ni fuentes, ni imágenes, ni scripts externos.
 *  - Prefijo `g3-` en todas las clases para no colisionar.
 *  - Cada pieza declara plataforma destino y variante (que es el estilo).
 */
internal object DesignStyleCatalog {

    val typographyDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g3_typo_editorial_serif",
            name = "Titular Editorial Serif",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Titular serif con filete superior y entradilla en dos columnas, ritmo de revista impresa.",
            variantTag = "Editorial",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="g3-ed"><p class="kicker">Número 04 · Diseño</p><h1>La tipografía<br>como estructura</h1><div class="rule"></div><p class="lead">Cuando el texto deja de ser relleno y pasa a sostener la página entera.</p></article>
            """.trimIndent(),
            cssSnippet = """
                .g3-ed{max-width:640px;padding:28px 22px;background:#faf7f2;color:#1c1917}
                .g3-ed .kicker{margin:0 0 14px;font:600 .68rem/1 ui-sans-serif,system-ui;letter-spacing:.18em;text-transform:uppercase;color:#9a3412}
                .g3-ed h1{margin:0 0 18px;font:400 clamp(2rem,6vw,3.2rem)/1.06 Georgia,'Times New Roman',serif;letter-spacing:-.02em}
                .g3-ed .rule{height:1px;background:#1c1917;opacity:.22;margin-bottom:16px}
                .g3-ed .lead{margin:0;font:400 1rem/1.65 Georgia,serif;color:#44403c;max-width:46ch}
                .g3-ed .lead::first-letter{float:left;font-size:3.1rem;line-height:.86;padding:2px 8px 0 0;color:#9a3412}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_typo_neon_glitch",
            name = "Titular Neón con Glitch",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Titular en mayúsculas con doble sombra cian/magenta y parpadeo sutil, para lanzamientos tech.",
            variantTag = "Neón",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g3-glitch"><h1 data-text="FORGE">FORGE</h1><p>Compila ideas. No esperes al lunes.</p></section>
            """.trimIndent(),
            cssSnippet = """
                .g3-glitch{padding:32px 20px;background:#05060a;text-align:center;overflow:hidden}
                .g3-glitch h1{position:relative;margin:0 0 10px;font:800 clamp(2.4rem,10vw,4.6rem)/1 ui-sans-serif,system-ui;letter-spacing:.06em;color:#e8fbff;text-shadow:0 0 18px rgba(56,189,248,.55)}
                .g3-glitch h1::before,.g3-glitch h1::after{content:attr(data-text);position:absolute;inset:0;opacity:.8}
                .g3-glitch h1::before{color:#f0f;transform:translate(-2px,-2px);clip-path:inset(0 0 58% 0)}
                .g3-glitch h1::after{color:#0ff;transform:translate(2px,2px);clip-path:inset(56% 0 0 0);animation:g3gl 3.4s steps(2,end) infinite}
                @keyframes g3gl{0%,92%,100%{opacity:.75}94%{opacity:.2}96%{opacity:.9}}
                .g3-glitch p{margin:0;color:#7dd3fc;font:500 .82rem/1.5 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_typo_brutalist_stack",
            name = "Bloque Brutalista Apilado",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Palabras en cajas con borde duro y sombra sólida desplazada; sin radios ni degradados.",
            variantTag = "Brutalista",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g3-br"><span>HECHO</span><span>NO</span><span>PERFECTO</span><small>entrega, luego pule</small></section>
            """.trimIndent(),
            cssSnippet = """
                .g3-br{display:flex;flex-wrap:wrap;gap:8px;padding:24px 18px;background:#f5f5f4;align-items:flex-start}
                .g3-br span{display:inline-block;padding:6px 12px;background:#111;color:#fafaf9;font:800 clamp(1.4rem,5vw,2.1rem)/1.05 ui-sans-serif,system-ui;letter-spacing:-.01em;box-shadow:6px 6px 0 #f97316;border:3px solid #111}
                .g3-br span:nth-child(2){background:#f97316;color:#111;box-shadow:6px 6px 0 #111}
                .g3-br small{flex-basis:100%;margin-top:6px;font:600 .72rem/1 ui-monospace,monospace;letter-spacing:.2em;text-transform:uppercase;color:#57534e}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_typo_organic_curve",
            name = "Titular Orgánico con Curva",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Titular en tonos salvia sobre forma curva asimétrica; transmite calma y naturalidad.",
            variantTag = "Orgánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g3-org"><h2>Respira.<br>Luego escribe.</h2><p>Un ritmo de lectura que no cansa la vista.</p></section>
            """.trimIndent(),
            cssSnippet = """
                .g3-org{padding:34px 24px 30px;background:#ecf4ec;color:#1f3b2c;border-radius:42% 58% 46% 54%/16% 18% 14% 20%;max-width:560px}
                .g3-org h2{margin:0 0 12px;font:400 clamp(1.8rem,6vw,2.8rem)/1.1 ui-rounded,'Segoe UI',system-ui;letter-spacing:-.015em}
                .g3-org p{margin:0;font:400 .95rem/1.7 system-ui,sans-serif;color:#40614c;max-width:34ch}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_typo_terminal_prompt",
            name = "Prompt de Terminal Tipográfico",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Titular escrito como si fuera una consola: prompt, cursor que parpadea y salida en verde.",
            variantTag = "Terminal",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g3-tp"><p><b>dev@forge</b>:<b class="path">~</b>${'$'} <span class="cmd">init --stack tu-idea</span><i class="cur"></i></p><p class="out">✓ proyecto creado en 0.8s</p></div>
            """.trimIndent(),
            cssSnippet = """
                .g3-tp{padding:20px;background:#0b0f0d;border-radius:10px;border:1px solid #1f2d25;font-family:ui-monospace,Menlo,monospace;max-width:600px}
                .g3-tp p{margin:0 0 6px;font-size:.9rem;line-height:1.6;color:#a7f3d0;word-break:break-word}
                .g3-tp b{color:#34d399;font-weight:600}
                .g3-tp .path{color:#60a5fa}
                .g3-tp .cmd{color:#f8fafc}
                .g3-tp .out{color:#6ee7b7;opacity:.8}
                .g3-tp .cur{display:inline-block;width:8px;height:1.05em;background:#34d399;vertical-align:-2px;animation:g3bl 1s steps(2) infinite}
                @keyframes g3bl{50%{opacity:0}}
            """.trimIndent(),
            jsSnippet = ""
        )
    )

    val loginDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g3_login_glass_card",
            name = "Login Glass con Tarjeta Translúcida",
            category = LibraryCategory.LOGIN.name,
            description = "Formulario sobre superficie de cristal con desenfoque y borde de luz; funciona sobre cualquier fondo.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <form class="g3-lgl"><h2>Bienvenido</h2><label>Correo<input type="email" placeholder="tu@correo.com"></label><label>Contraseña<input type="password" placeholder="••••••••"></label><button type="button">Entrar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g3-lgl{margin:20px auto;max-width:340px;padding:26px 22px;border-radius:22px;background:rgba(255,255,255,.08);border:1px solid rgba(255,255,255,.22);backdrop-filter:blur(14px);-webkit-backdrop-filter:blur(14px);box-shadow:0 18px 50px rgba(0,0,0,.35);color:#f8fafc}
                .g3-lgl h2{margin:0 0 18px;font:600 1.25rem/1.2 system-ui,sans-serif}
                .g3-lgl label{display:block;margin-bottom:12px;font:600 .7rem/1 ui-sans-serif,system-ui;letter-spacing:.1em;text-transform:uppercase;color:#cbd5e1}
                .g3-lgl input{display:block;width:100%;margin-top:6px;padding:11px 12px;border-radius:11px;border:1px solid rgba(255,255,255,.24);background:rgba(12,13,17,.45);color:#f8fafc;font-size:.92rem}
                .g3-lgl button{width:100%;margin-top:8px;padding:12px;border:0;border-radius:11px;background:#ff6b1a;color:#0c0d11;font:700 .95rem/1 system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_login_neon_panel",
            name = "Login Neón con Panel Reactivo",
            category = LibraryCategory.LOGIN.name,
            description = "Panel oscuro con borde luminoso que reacciona al foco; estética cyberpunk contenida.",
            variantTag = "Neón",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g3-lne"><h2>ACCESO</h2><input type="text" placeholder="usuario" aria-label="usuario"><input type="password" placeholder="clave" aria-label="clave"><button type="button">ENTRAR</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g3-lne{margin:20px auto;max-width:330px;padding:24px 20px;background:#07080d;border:1px solid #1b2b3a;border-radius:6px;box-shadow:inset 0 0 30px rgba(34,211,238,.08),0 0 0 1px rgba(34,211,238,.15)}
                .g3-lne h2{margin:0 0 16px;font:700 .95rem/1 ui-monospace,monospace;letter-spacing:.34em;color:#22d3ee;text-align:center}
                .g3-lne input{width:100%;box-sizing:border-box;margin-bottom:10px;padding:11px 12px;background:#0b0f16;border:1px solid #1e3a4c;border-radius:4px;color:#e0f2fe;font:400 .9rem/1 ui-monospace,monospace}
                .g3-lne input:focus{outline:none;border-color:#22d3ee;box-shadow:0 0 0 2px rgba(34,211,238,.25)}
                .g3-lne button{width:100%;padding:12px;background:transparent;border:1px solid #22d3ee;border-radius:4px;color:#22d3ee;font:700 .85rem/1 ui-monospace,monospace;letter-spacing:.22em;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_login_brutalist_form",
            name = "Login Brutalista con Filetes",
            category = LibraryCategory.LOGIN.name,
            description = "Campos subrayados, etiquetas en mayúsculas y botón macizo; parece un formulario impreso.",
            variantTag = "Brutalista",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g3-lbr"><h2>ENTRAR</h2><input type="email" placeholder="CORREO"><input type="password" placeholder="CLAVE"><button type="button">CONTINUAR →</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g3-lbr{max-width:340px;margin:20px auto;padding:22px;background:#fffef9;border:4px solid #111}
                .g3-lbr h2{margin:0 0 18px;font:800 1.3rem/1 ui-sans-serif,system-ui;letter-spacing:.08em;border-bottom:4px solid #111;padding-bottom:10px}
                .g3-lbr input{display:block;width:100%;box-sizing:border-box;margin-bottom:14px;padding:8px 0;border:0;border-bottom:2px solid #111;background:transparent;font:700 .95rem/1 ui-monospace,monospace;color:#111}
                .g3-lbr input::placeholder{color:#a8a29e}
                .g3-lbr button{width:100%;padding:13px;border:4px solid #111;background:#facc15;color:#111;font:800 .95rem/1 ui-sans-serif,system-ui;letter-spacing:.06em;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_login_pastel_split",
            name = "Login Pastel Partido",
            category = LibraryCategory.LOGIN.name,
            description = "Mitad ilustrativa en tonos pastel y mitad formulario limpio; amable y sin ruido.",
            variantTag = "Pastel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g3-lpa"><aside><span>✦</span><p>Todo tu equipo, en un solo sitio.</p></aside><form><h2>Hola otra vez</h2><input type="email" placeholder="correo"><input type="password" placeholder="contraseña"><button type="button">Entrar</button></form></div>
            """.trimIndent(),
            cssSnippet = """
                .g3-lpa{display:grid;grid-template-columns:1fr;max-width:700px;margin:20px auto;border-radius:26px;overflow:hidden;background:#fff;box-shadow:0 20px 50px rgba(148,163,184,.28)}
                .g3-lpa aside{display:flex;flex-direction:column;justify-content:center;align-items:center;gap:10px;padding:28px 20px;background:linear-gradient(150deg,#fde2f3,#e0e7ff);text-align:center}
                .g3-lpa aside span{font-size:2rem;color:#a78bfa}
                .g3-lpa aside p{margin:0;font:500 .95rem/1.5 system-ui,sans-serif;color:#4c1d95;max-width:22ch}
                .g3-lpa form{padding:26px 22px;display:flex;flex-direction:column;gap:11px}
                .g3-lpa h2{margin:0 0 6px;font:700 1.2rem/1.2 system-ui,sans-serif;color:#1e1b4b}
                .g3-lpa input{padding:12px 14px;border-radius:14px;border:1px solid #e9e5f7;background:#faf9ff;font-size:.92rem;color:#3730a3}
                .g3-lpa button{padding:12px;border:0;border-radius:14px;background:#8b5cf6;color:#fff;font:600 .95rem/1 system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_login_retro_pixel",
            name = "Login Retro 8 Bits",
            category = LibraryCategory.LOGIN.name,
            description = "Caja con doble borde tipo consola de 8 bits, tipografía pixelada y botón con relieve.",
            variantTag = "Retro",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g3-lre"><h2>◆ INICIAR SESIÓN ◆</h2><input type="text" placeholder="JUGADOR"><input type="password" placeholder="CLAVE"><button type="button">JUGAR</button><small>1 crédito restante</small></form>
            """.trimIndent(),
            cssSnippet = """
                .g3-lre{max-width:320px;margin:20px auto;padding:22px 18px;background:#1a1a2e;border:4px solid #4ade80;box-shadow:0 0 0 4px #11111f,inset 0 0 0 3px #11111f;font-family:ui-monospace,'Courier New',monospace;text-align:center}
                .g3-lre h2{margin:0 0 16px;font-size:.8rem;letter-spacing:.12em;color:#4ade80}
                .g3-lre input{display:block;width:100%;box-sizing:border-box;margin-bottom:12px;padding:9px;background:#0f0f1a;border:3px solid #4ade80;color:#4ade80;font:700 .82rem/1 ui-monospace,monospace;letter-spacing:.14em;text-align:center}
                .g3-lre button{width:100%;padding:11px;background:#4ade80;border:0;border-bottom:5px solid #16a34a;color:#0f0f1a;font:800 .85rem/1 ui-monospace,monospace;letter-spacing:.16em;cursor:pointer}
                .g3-lre small{display:block;margin-top:12px;font-size:.62rem;letter-spacing:.1em;color:#a78bfa}
            """.trimIndent(),
            jsSnippet = ""
        )
    )

    val buttonDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g3_btn_glass_frost",
            name = "Botón Glass Frost",
            category = LibraryCategory.BUTTONS.name,
            description = "Botón translúcido con borde luminoso, pensado para colocar sobre superficies con blur.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <button class="g3-bgl" type="button">Continuar</button>
            """.trimIndent(),
            cssSnippet = """
                .g3-bgl{padding:11px 22px;border-radius:999px;border:1px solid rgba(255,255,255,.4);background:rgba(255,255,255,.14);backdrop-filter:blur(8px);-webkit-backdrop-filter:blur(8px);color:#fff;font:600 .9rem/1 system-ui,sans-serif;box-shadow:inset 0 1px 0 rgba(255,255,255,.5),0 6px 20px rgba(0,0,0,.3);cursor:pointer}
                .g3-bgl:hover{background:rgba(255,255,255,.24)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_btn_neon_pulse",
            name = "Botón Neón Pulsante",
            category = LibraryCategory.BUTTONS.name,
            description = "Contorno cian con halo que late lentamente; ideal como acción principal sobre fondo negro.",
            variantTag = "Neón",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <button class="g3-bne" type="button">DESPLEGAR</button>
            """.trimIndent(),
            cssSnippet = """
                .g3-bne{padding:12px 26px;background:#06070c;border:1px solid #22d3ee;border-radius:4px;color:#22d3ee;font:700 .82rem/1 ui-monospace,monospace;letter-spacing:.2em;cursor:pointer;animation:g3pulse 2.8s ease-in-out infinite}
                @keyframes g3pulse{0%,100%{box-shadow:0 0 0 0 rgba(34,211,238,.5)}50%{box-shadow:0 0 22px 2px rgba(34,211,238,.42)}}
                .g3-bne:hover{background:#22d3ee;color:#06070c}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_btn_brutalist_slab",
            name = "Botón Brutalista Slab",
            category = LibraryCategory.BUTTONS.name,
            description = "Bloque macizo con sombra dura que se hunde al pulsar; sin adornos.",
            variantTag = "Brutalista",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <button class="g3-bsl" type="button">DESCARGAR</button>
            """.trimIndent(),
            cssSnippet = """
                .g3-bsl{padding:12px 24px;background:#111;color:#fafaf9;border:3px solid #111;box-shadow:5px 5px 0 #f97316;font:800 .9rem/1 ui-sans-serif,system-ui;letter-spacing:.06em;cursor:pointer;transition:transform .08s,box-shadow .08s}
                .g3-bsl:active{transform:translate(5px,5px);box-shadow:0 0 0 #f97316}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_btn_pastel_soft",
            name = "Botón Pastel Suave",
            category = LibraryCategory.BUTTONS.name,
            description = "Píldora lavanda con sombra difusa y micro-elevación al pasar el cursor.",
            variantTag = "Pastel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <button class="g3-bpa" type="button">Empezar ahora</button>
            """.trimIndent(),
            cssSnippet = """
                .g3-bpa{padding:13px 26px;border:0;border-radius:999px;background:linear-gradient(135deg,#c4b5fd,#a5b4fc);color:#312e81;font:600 .92rem/1 system-ui,sans-serif;cursor:pointer;box-shadow:0 10px 24px rgba(165,180,252,.5);transition:transform .18s,box-shadow .18s}
                .g3-bpa:hover{transform:translateY(-2px);box-shadow:0 14px 30px rgba(165,180,252,.62)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_btn_retro_pixel_press",
            name = "Botón Retro con Relieve",
            category = LibraryCategory.BUTTONS.name,
            description = "Botón de consola con canto inferior grueso que simula pulsación física real.",
            variantTag = "Retro",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <button class="g3-bre" type="button">PULSA A</button>
            """.trimIndent(),
            cssSnippet = """
                .g3-bre{padding:10px 20px;background:#fbbf24;border:3px solid #1a1a2e;border-bottom-width:6px;color:#1a1a2e;font:800 .8rem/1 ui-monospace,'Courier New',monospace;letter-spacing:.14em;cursor:pointer}
                .g3-bre:active{border-bottom-width:3px;transform:translateY(3px)}
            """.trimIndent(),
            jsSnippet = ""
        )
    )

    val bottomBarDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g3_bar_glass_float",
            name = "Barra Glass Flotante",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Barra despegada del borde con desenfoque y pastilla activa resplandeciente.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <nav class="g3-bgf"><a class="on" href="#">Inicio</a><a href="#">Buscar</a><a href="#">Guardados</a><a href="#">Perfil</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g3-bgf{position:sticky;bottom:12px;display:flex;justify-content:space-around;gap:4px;margin:0 12px;padding:8px;border-radius:22px;background:rgba(20,23,36,.72);border:1px solid rgba(255,255,255,.14);backdrop-filter:blur(16px);-webkit-backdrop-filter:blur(16px)}
                .g3-bgf a{flex:1;text-align:center;padding:9px 4px;border-radius:16px;color:#94a3b8;font:600 .68rem/1 system-ui,sans-serif;text-decoration:none}
                .g3-bgf a.on{background:rgba(255,107,26,.18);color:#ff8a4c;box-shadow:inset 0 0 0 1px rgba(255,107,26,.4)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_bar_brutalist_tabs",
            name = "Barra Brutalista de Pestañas",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Pestañas separadas por bordes gruesos; la activa invierte colores por completo.",
            variantTag = "Brutalista",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g3-bbt"><a class="on" href="#">FEED</a><a href="#">MAPA</a><a href="#">YO</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g3-bbt{display:flex;border-top:4px solid #111;background:#fffef9}
                .g3-bbt a{flex:1;padding:14px 4px;text-align:center;color:#111;font:800 .7rem/1 ui-sans-serif,system-ui;letter-spacing:.1em;text-decoration:none;border-right:2px solid #111}
                .g3-bbt a:last-child{border-right:0}
                .g3-bbt a.on{background:#111;color:#fafaf9}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_bar_neon_indicator",
            name = "Barra Neón con Indicador",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Barra oscura con línea cian que marca la sección activa como un cursor de consola.",
            variantTag = "Neón",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g3-bni"><a class="on" href="#">Inicio</a><a href="#">Stats</a><a href="#">Ajustes</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g3-bni{display:flex;background:#07080d;border-top:1px solid #16202b;padding:6px}
                .g3-bni a{position:relative;flex:1;padding:11px 2px;text-align:center;color:#64748b;font:600 .66rem/1 ui-monospace,monospace;letter-spacing:.12em;text-transform:uppercase;text-decoration:none}
                .g3-bni a.on{color:#22d3ee}
                .g3-bni a.on::after{content:"";position:absolute;left:18%;right:18%;bottom:2px;height:2px;background:#22d3ee;box-shadow:0 0 10px #22d3ee}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_bar_organic_curve",
            name = "Barra Orgánica Curva",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Barra con esquinas superiores muy redondeadas y botón central elevado en tono salvia.",
            variantTag = "Orgánico",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <nav class="g3-bor"><a href="#">Casa</a><a href="#">Diario</a><a class="fab" href="#">+</a><a href="#">Paz</a><a href="#">Yo</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g3-bor{display:flex;align-items:center;justify-content:space-between;gap:2px;padding:10px 14px 14px;background:#ecf4ec;border-radius:30px 30px 0 0;border:1px solid #cfe0d3;border-bottom:0}
                .g3-bor a{flex:1;text-align:center;color:#4b6b57;font:500 .68rem/1 system-ui,sans-serif;text-decoration:none;padding:6px 0}
                .g3-bor .fab{flex:0 0 42px;height:42px;line-height:42px;border-radius:50%;background:#5c8f6d;color:#fff;font-size:1.3rem;box-shadow:0 8px 18px rgba(92,143,109,.4);margin-top:-24px}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_bar_editorial_minimal",
            name = "Barra Editorial Mínima",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Barra de papel con filete superior fino y serif pequeña; discreta y legible.",
            variantTag = "Editorial",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g3-bem"><a class="on" href="#">Portada</a><a href="#">Secciones</a><a href="#">Buscar</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g3-bem{display:flex;justify-content:space-around;background:#faf7f2;border-top:1px solid #d6d3d1;padding:10px 8px 14px}
                .g3-bem a{padding:4px 0;color:#57534e;font:400 .82rem/1 Georgia,serif;text-decoration:none;letter-spacing:.01em}
                .g3-bem a.on{color:#9a3412;border-bottom:1px solid #9a3412}
            """.trimIndent(),
            jsSnippet = ""
        )
    )

    val avatarDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g3_avatar_glass_ring",
            name = "Avatar con Anillo Glass",
            category = LibraryCategory.AVATARS.name,
            description = "Avatar con anillo luminoso translúcido y punto de estado dentro del borde.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g3-agr"><span class="ring"><b>AL</b><i></i></span></div>
            """.trimIndent(),
            cssSnippet = """
                .g3-agr{display:inline-flex;padding:6px}
                .g3-agr .ring{position:relative;display:grid;place-items:center;width:56px;height:56px;border-radius:50%;background:linear-gradient(140deg,rgba(255,255,255,.35),rgba(255,255,255,.06));border:1px solid rgba(255,255,255,.55);backdrop-filter:blur(6px);color:#fff;font:700 1rem/1 system-ui,sans-serif;box-shadow:0 6px 18px rgba(0,0,0,.35)}
                .g3-agr i{position:absolute;right:0;bottom:2px;width:12px;height:12px;border-radius:50%;background:#34d399;border:2px solid #0c0d11}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_avatar_neon_initials",
            name = "Avatar Neón con Iniciales",
            category = LibraryCategory.AVATARS.name,
            description = "Iniciales en cian con halo y marco cuadrado redondeado, estilo panel de control.",
            variantTag = "Neón",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g3-ane">MX</div>
            """.trimIndent(),
            cssSnippet = """
                .g3-ane{display:grid;place-items:center;width:54px;height:54px;border-radius:12px;background:#07080d;border:1px solid #22d3ee;color:#22d3ee;font:700 1.05rem/1 ui-monospace,monospace;box-shadow:0 0 16px rgba(34,211,238,.35),inset 0 0 14px rgba(34,211,238,.15)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_avatar_brutalist_stamp",
            name = "Avatar Sello Brutalista",
            category = LibraryCategory.AVATARS.name,
            description = "Cuadrado con borde grueso y sombra dura, como un sello estampado.",
            variantTag = "Brutalista",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g3-abr">JR</div>
            """.trimIndent(),
            cssSnippet = """
                .g3-abr{display:grid;place-items:center;width:52px;height:52px;background:#facc15;border:3px solid #111;box-shadow:4px 4px 0 #111;color:#111;font:800 1.05rem/1 ui-sans-serif,system-ui}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_avatar_pastel_blob",
            name = "Avatar Pastel Blob",
            category = LibraryCategory.AVATARS.name,
            description = "Forma de gota irregular con degradado pastel; sin bordes rectos.",
            variantTag = "Pastel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g3-apb">SO</div>
            """.trimIndent(),
            cssSnippet = """
                .g3-apb{display:grid;place-items:center;width:58px;height:58px;background:linear-gradient(145deg,#fbcfe8,#c7d2fe);border-radius:62% 38% 44% 56%/52% 56% 44% 48%;color:#4c1d95;font:700 1rem/1 system-ui,sans-serif;box-shadow:0 10px 22px rgba(199,210,254,.55)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_avatar_retro_sprite",
            name = "Avatar Sprite Retro",
            category = LibraryCategory.AVATARS.name,
            description = "Retrato pixelado hecho con degradado escalonado y marco de consola.",
            variantTag = "Retro",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g3-ars"><b>P1</b></div>
            """.trimIndent(),
            cssSnippet = """
                .g3-ars{display:grid;place-items:center;width:56px;height:56px;border:3px solid #4ade80;background:repeating-linear-gradient(45deg,#1a1a2e 0 4px,#232342 4px 8px);color:#4ade80;font:800 .85rem/1 ui-monospace,'Courier New',monospace;letter-spacing:.1em;box-shadow:0 0 0 3px #11111f}
            """.trimIndent(),
            jsSnippet = ""
        )
    )

    val cardDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g3_card_glass_price",
            name = "Tarjeta Glass de Precio",
            category = LibraryCategory.CARDS.name,
            description = "Plan destacado sobre cristal con blur, precio grande y lista con marcas finas.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="g3-cgp"><header><small>PRO</small><strong>${'$'}19</strong><span>/mes</span></header><ul><li>Proyectos ilimitados</li><li>Exportación a APK</li><li>Soporte prioritario</li></ul><button type="button">Elegir plan</button></article>
            """.trimIndent(),
            cssSnippet = """
                .g3-cgp{max-width:320px;padding:22px;border-radius:22px;background:rgba(255,255,255,.09);border:1px solid rgba(255,255,255,.26);backdrop-filter:blur(14px);-webkit-backdrop-filter:blur(14px);color:#f8fafc;box-shadow:0 20px 44px rgba(0,0,0,.38)}
                .g3-cgp header{display:flex;align-items:baseline;gap:6px;margin-bottom:14px}
                .g3-cgp small{font:600 .68rem/1 ui-sans-serif,system-ui;letter-spacing:.2em;color:#ffb37a}
                .g3-cgp strong{font:800 2.1rem/1 system-ui,sans-serif}
                .g3-cgp span{color:#cbd5e1;font-size:.85rem}
                .g3-cgp ul{margin:0 0 18px;padding:0;list-style:none}
                .g3-cgp li{padding:7px 0;border-top:1px solid rgba(255,255,255,.14);font:400 .88rem/1.4 system-ui,sans-serif;color:#e2e8f0}
                .g3-cgp button{width:100%;padding:12px;border:0;border-radius:12px;background:#ff6b1a;color:#0c0d11;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_card_neon_metric",
            name = "Tarjeta Neón de Métrica",
            category = LibraryCategory.CARDS.name,
            description = "Cifra grande en cian con etiqueta monoespaciada y barra de progreso luminosa.",
            variantTag = "Neón",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g3-cnm"><small>Peticiones / min</small><strong>12.4k</strong><div class="bar"><i style="width:72%"></i></div><footer>+8.2% vs. ayer</footer></article>
            """.trimIndent(),
            cssSnippet = """
                .g3-cnm{max-width:280px;padding:20px;background:#07080d;border:1px solid #17222e;border-radius:8px;color:#e2e8f0;font-family:ui-monospace,Menlo,monospace}
                .g3-cnm small{font-size:.64rem;letter-spacing:.2em;text-transform:uppercase;color:#64748b}
                .g3-cnm strong{display:block;margin:8px 0 14px;font-size:1.9rem;color:#22d3ee;text-shadow:0 0 16px rgba(34,211,238,.4)}
                .g3-cnm .bar{height:6px;border-radius:3px;background:#0f1720;overflow:hidden}
                .g3-cnm .bar i{display:block;height:100%;background:linear-gradient(90deg,#0891b2,#22d3ee);box-shadow:0 0 12px #22d3ee}
                .g3-cnm footer{margin-top:10px;font-size:.68rem;color:#34d399}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_card_pastel_stat",
            name = "Tarjeta Pastel de Estadística",
            category = LibraryCategory.CARDS.name,
            description = "Tarjeta amable con cifra suave, chip de tendencia y esquinas muy redondeadas.",
            variantTag = "Pastel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="g3-cps"><header><span class="chip">+12%</span><small>Este mes</small></header><strong>1.284</strong><p>Nuevos usuarios</p></article>
            """.trimIndent(),
            cssSnippet = """
                .g3-cps{max-width:280px;padding:20px;border-radius:24px;background:#fff;box-shadow:0 18px 40px rgba(196,181,253,.28);border:1px solid #f1eaff;font-family:system-ui,sans-serif}
                .g3-cps header{display:flex;align-items:center;justify-content:space-between;margin-bottom:14px}
                .g3-cps .chip{padding:4px 9px;border-radius:999px;background:#ede9fe;color:#6d28d9;font:600 .68rem/1 system-ui}
                .g3-cps small{font:500 .7rem/1 system-ui;color:#a1a1aa}
                .g3-cps strong{display:block;font:800 2rem/1 system-ui;color:#4c1d95}
                .g3-cps p{margin:6px 0 0;font:400 .82rem/1.4 system-ui;color:#71717a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_card_editorial_article",
            name = "Tarjeta Editorial de Artículo",
            category = LibraryCategory.CARDS.name,
            description = "Portada de artículo con antetítulo, titular serif, entradilla y firma.",
            variantTag = "Editorial",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g3-cea"><p class="eyebrow">Proceso</p><h3>Diseñar es decidir qué se queda fuera</h3><p class="excerpt">Tres reglas para recortar sin perder el sentido de la página.</p><footer>Por Ana Ruiz · 6 min</footer></article>
            """.trimIndent(),
            cssSnippet = """
                .g3-cea{max-width:420px;padding:22px;background:#faf7f2;border:1px solid #e7e5e4;border-radius:4px;color:#1c1917}
                .g3-cea .eyebrow{margin:0 0 10px;font:600 .66rem/1 ui-sans-serif,system-ui;letter-spacing:.18em;text-transform:uppercase;color:#9a3412}
                .g3-cea h3{margin:0 0 10px;font:400 1.5rem/1.2 Georgia,serif;letter-spacing:-.01em}
                .g3-cea .excerpt{margin:0 0 14px;font:400 .92rem/1.6 Georgia,serif;color:#57534e}
                .g3-cea footer{padding-top:12px;border-top:1px solid #e7e5e4;font:400 .74rem/1 ui-sans-serif,system-ui;color:#78716c}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_card_retro_quest",
            name = "Tarjeta Retro de Misión",
            category = LibraryCategory.CARDS.name,
            description = "Tarjeta de videojuego con nivel, barra de experiencia y borde doble de consola.",
            variantTag = "Retro",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g3-crq"><header>MISIÓN 03<small>NIVEL 7</small></header><h3>Rescata el deploy perdido</h3><div class="xp"><i style="width:64%"></i></div><footer>64 / 100 XP</footer></article>
            """.trimIndent(),
            cssSnippet = """
                .g3-crq{max-width:300px;padding:16px;background:#1a1a2e;border:4px solid #4ade80;box-shadow:inset 0 0 0 3px #11111f;font-family:ui-monospace,'Courier New',monospace;color:#e2e8f0}
                .g3-crq header{display:flex;justify-content:space-between;font-size:.6rem;letter-spacing:.16em;color:#a78bfa;margin-bottom:8px}
                .g3-crq h3{margin:0 0 12px;font-size:.9rem;line-height:1.35;color:#f8fafc}
                .g3-crq .xp{height:10px;background:#0f0f1a;border:2px solid #4ade80}
                .g3-crq .xp i{display:block;height:100%;background:#4ade80}
                .g3-crq footer{margin-top:8px;font-size:.62rem;letter-spacing:.1em;color:#4ade80}
            """.trimIndent(),
            jsSnippet = ""
        )
    )

    val heroDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g3_hero_glass_aurora",
            name = "Hero Glass con Aurora",
            category = LibraryCategory.HERO.name,
            description = "Fondo aurora difuminado con panel de cristal encima; titular y dos acciones.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <header class="g3-hga"><div class="aurora"></div><div class="panel"><p class="tag">Nuevo · v1.3</p><h1>Diseña y publica sin fricción</h1><p class="sub">Del boceto al APK en la misma sesión.</p><div class="row"><button type="button">Empezar</button><button type="button" class="ghost">Ver demo</button></div></div></header>
            """.trimIndent(),
            cssSnippet = """
                .g3-hga{position:relative;overflow:hidden;padding:34px 18px;background:#080a12;border-radius:20px}
                .g3-hga .aurora{position:absolute;inset:-30%;background:radial-gradient(40% 50% at 20% 30%,rgba(255,107,26,.55),transparent 70%),radial-gradient(45% 55% at 80% 60%,rgba(56,189,248,.5),transparent 70%),radial-gradient(40% 40% at 55% 20%,rgba(168,85,247,.45),transparent 70%);filter:blur(28px)}
                .g3-hga .panel{position:relative;max-width:560px;margin:0 auto;padding:24px 20px;border-radius:20px;background:rgba(12,13,17,.42);border:1px solid rgba(255,255,255,.2);backdrop-filter:blur(16px);color:#f8fafc;text-align:center}
                .g3-hga .tag{display:inline-block;margin:0 0 12px;padding:5px 10px;border-radius:999px;background:rgba(255,255,255,.14);font:600 .66rem/1 system-ui,sans-serif;letter-spacing:.1em}
                .g3-hga h1{margin:0 0 10px;font:800 clamp(1.7rem,6vw,2.6rem)/1.12 system-ui,sans-serif;letter-spacing:-.02em}
                .g3-hga .sub{margin:0 0 18px;color:#cbd5e1;font:400 .92rem/1.6 system-ui,sans-serif}
                .g3-hga .row{display:flex;gap:9px;justify-content:center;flex-wrap:wrap}
                .g3-hga button{padding:11px 20px;border-radius:12px;border:0;background:#ff6b1a;color:#0c0d11;font:700 .88rem/1 system-ui,sans-serif;cursor:pointer}
                .g3-hga button.ghost{background:rgba(255,255,255,.14);color:#f8fafc;border:1px solid rgba(255,255,255,.3)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_hero_brutalist_manifesto",
            name = "Hero Manifiesto Brutalista",
            category = LibraryCategory.HERO.name,
            description = "Declaración a lo grande en papel, con reglas gruesas y sin una sola imagen.",
            variantTag = "Brutalista",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <header class="g3-hbm"><h1>MENOS<br>RUIDO.<br>MÁS<br>PRODUCTO.</h1><p>Herramientas que no piden permiso para hacer su trabajo.</p><a href="#">Empezar →</a></header>
            """.trimIndent(),
            cssSnippet = """
                .g3-hbm{padding:30px 20px;background:#fffef9;border-top:8px solid #111;border-bottom:8px solid #111}
                .g3-hbm h1{margin:0 0 18px;font:800 clamp(2.1rem,11vw,3.6rem)/.96 ui-sans-serif,system-ui;letter-spacing:-.03em;color:#111}
                .g3-hbm p{margin:0 0 16px;max-width:34ch;font:500 .95rem/1.55 ui-sans-serif,system-ui;color:#44403c}
                .g3-hbm a{display:inline-block;padding:10px 16px;background:#111;color:#fafaf9;font:800 .8rem/1 ui-sans-serif,system-ui;letter-spacing:.08em;text-decoration:none}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_hero_organic_wave",
            name = "Hero Orgánico con Onda",
            category = LibraryCategory.HERO.name,
            description = "Bloque superior curvo en salvia y contenido aireado; sensación de calma.",
            variantTag = "Orgánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g3-how"><div class="top"><p>Bienestar digital</p><h1>Un ritmo que sí puedes sostener</h1></div><div class="body"><p>Recordatorios suaves, sin gamificación agresiva.</p><button type="button">Probar gratis</button></div></header>
            """.trimIndent(),
            cssSnippet = """
                .g3-how{background:#f3f8f3;border-radius:0 0 46% 54%/0 0 14% 12%;overflow:hidden}
                .g3-how .top{padding:32px 22px 40px;background:#dcebdf;color:#1f3b2c}
                .g3-how .top p{margin:0 0 10px;font:600 .68rem/1 ui-sans-serif,system-ui;letter-spacing:.16em;text-transform:uppercase;color:#4b6b57}
                .g3-how h1{margin:0;font:400 clamp(1.7rem,6vw,2.6rem)/1.14 ui-rounded,'Segoe UI',system-ui;letter-spacing:-.015em}
                .g3-how .body{padding:18px 22px 30px}
                .g3-how .body p{margin:0 0 14px;font:400 .92rem/1.6 system-ui,sans-serif;color:#4b6b57;max-width:38ch}
                .g3-how button{padding:12px 22px;border:0;border-radius:999px;background:#5c8f6d;color:#fff;font:600 .9rem/1 system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_hero_editorial_cover",
            name = "Hero Portada Editorial",
            category = LibraryCategory.HERO.name,
            description = "Portada tipo revista: número, titular serif gigante, sumario y firma.",
            variantTag = "Editorial",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <header class="g3-hec"><div class="top"><span>FORJA</span><span>Nº 12</span></div><h1>El oficio<br>de simplificar</h1><p class="dek">Cómo un equipo pequeño entrega como uno grande.</p><ul><li>01 · Proceso</li><li>02 · Herramientas</li></ul></header>
            """.trimIndent(),
            cssSnippet = """
                .g3-hec{padding:26px 22px 30px;background:#faf7f2;color:#1c1917;border:1px solid #e7e5e4}
                .g3-hec .top{display:flex;justify-content:space-between;padding-bottom:12px;border-bottom:2px solid #1c1917;font:600 .68rem/1 ui-sans-serif,system-ui;letter-spacing:.2em;text-transform:uppercase}
                .g3-hec h1{margin:22px 0 14px;font:400 clamp(2rem,8vw,3.4rem)/1.02 Georgia,'Times New Roman',serif;letter-spacing:-.025em}
                .g3-hec .dek{margin:0 0 20px;max-width:40ch;font:400 1rem/1.6 Georgia,serif;color:#44403c}
                .g3-hec ul{margin:0;padding:14px 0 0;list-style:none;border-top:1px solid #d6d3d1}
                .g3-hec li{padding:6px 0;font:500 .78rem/1 ui-sans-serif,system-ui;letter-spacing:.06em;color:#78716c}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_hero_terminal_boot",
            name = "Hero Consola de Arranque",
            category = LibraryCategory.HERO.name,
            description = "Hero con secuencia de arranque escrita: líneas que aparecen una a una.",
            variantTag = "Terminal",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g3-htb"><div class="scr"><p class="l1"><b>${'$'}</b> forge new mi-app</p><p class="l2">→ Analizando intención…</p><p class="l3">→ Generando 3 pantallas…</p><p class="l4 ok">✓ Listo. Abre http://localhost:3000</p></div><h1>Tu idea, compilada</h1></header>
            """.trimIndent(),
            cssSnippet = """
                .g3-htb{padding:26px 18px;background:#080b10;font-family:ui-monospace,Menlo,monospace;color:#e2e8f0}
                .g3-htb .scr{padding:16px;border-radius:10px;background:#0c1118;border:1px solid #1c2733;margin-bottom:18px}
                .g3-htb .scr p{margin:0 0 7px;font-size:.82rem;line-height:1.5;color:#94a3b8;opacity:0;animation:g3in .45s ease forwards}
                .g3-htb .l1{animation-delay:.1s}.g3-htb .l2{animation-delay:.5s}.g3-htb .l3{animation-delay:.9s}.g3-htb .l4{animation-delay:1.3s}
                @keyframes g3in{to{opacity:1}}
                .g3-htb b{color:#ff6b1a}
                .g3-htb .ok{color:#34d399}
                .g3-htb h1{margin:0;font-size:clamp(1.4rem,5vw,2rem);color:#f8fafc;letter-spacing:-.01em}
            """.trimIndent(),
            jsSnippet = ""
        )
    )

    val navigationDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g3_nav_glass_pill",
            name = "Navegación Glass en Píldora",
            category = LibraryCategory.NAVIGATION.name,
            description = "Barra superior flotante en forma de píldora translúcida con enlace activo resaltado.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <nav class="g3-ngp"><b>F</b><a class="on" href="#">Inicio</a><a href="#">Docs</a><a href="#">Precios</a><a href="#">Entrar</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g3-ngp{display:flex;align-items:center;gap:4px;padding:7px;border-radius:999px;background:rgba(12,13,17,.6);border:1px solid rgba(255,255,255,.16);backdrop-filter:blur(14px);overflow-x:auto}
                .g3-ngp b{flex:0 0 30px;height:30px;line-height:30px;text-align:center;border-radius:50%;background:#ff6b1a;color:#0c0d11;font:800 .9rem/30px system-ui,sans-serif}
                .g3-ngp a{padding:8px 13px;border-radius:999px;color:#cbd5e1;font:600 .78rem/1 system-ui,sans-serif;text-decoration:none;white-space:nowrap}
                .g3-ngp a.on{background:rgba(255,255,255,.16);color:#fff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_nav_brutalist_topbar",
            name = "Barra Superior Brutalista",
            category = LibraryCategory.NAVIGATION.name,
            description = "Cabecera con borde inferior grueso, marca en caja negra y enlaces monoespaciados.",
            variantTag = "Brutalista",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g3-nbt"><b>FORGE</b><div><a href="#">WORK</a><a href="#">ABOUT</a><a href="#">CONTACT</a></div></nav>
            """.trimIndent(),
            cssSnippet = """
                .g3-nbt{display:flex;align-items:center;justify-content:space-between;gap:10px;padding:0 14px 0 0;border-bottom:4px solid #111;background:#fffef9;flex-wrap:wrap}
                .g3-nbt b{padding:14px;background:#111;color:#fafaf9;font:800 .82rem/1 ui-sans-serif,system-ui;letter-spacing:.1em}
                .g3-nbt div{display:flex;gap:14px}
                .g3-nbt a{color:#111;font:700 .7rem/1 ui-monospace,monospace;letter-spacing:.12em;text-decoration:none}
                .g3-nbt a:hover{text-decoration:underline;text-decoration-thickness:3px;text-underline-offset:3px}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_nav_neon_sidebar",
            name = "Sidebar Neón Vertical",
            category = LibraryCategory.NAVIGATION.name,
            description = "Menú lateral oscuro con marcador luminoso a la izquierda del elemento activo.",
            variantTag = "Neón",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g3-nns"><a class="on" href="#">Panel</a><a href="#">Proyectos</a><a href="#">Equipo</a><a href="#">Ajustes</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g3-nns{display:flex;flex-direction:column;gap:2px;max-width:210px;padding:10px;background:#07080d;border-radius:8px;border:1px solid #16202b}
                .g3-nns a{position:relative;padding:11px 14px 11px 20px;color:#64748b;font:600 .8rem/1 ui-monospace,monospace;text-decoration:none;border-radius:5px}
                .g3-nns a.on{background:rgba(34,211,238,.09);color:#22d3ee}
                .g3-nns a.on::before{content:"";position:absolute;left:7px;top:50%;width:3px;height:16px;margin-top:-8px;background:#22d3ee;box-shadow:0 0 8px #22d3ee}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_nav_editorial_tabs",
            name = "Pestañas Editoriales",
            category = LibraryCategory.NAVIGATION.name,
            description = "Pestañas con serif y subrayado fino; el activo se marca sin relleno de color.",
            variantTag = "Editorial",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g3-net"><a class="on" href="#">Ensayos</a><a href="#">Entrevistas</a><a href="#">Archivo</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g3-net{display:flex;gap:20px;padding:0 0 10px;border-bottom:1px solid #d6d3d1;overflow-x:auto;background:#faf7f2}
                .g3-net a{padding-bottom:9px;color:#78716c;font:400 .9rem/1 Georgia,serif;text-decoration:none;white-space:nowrap;border-bottom:2px solid transparent}
                .g3-net a.on{color:#1c1917;border-bottom-color:#9a3412}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_nav_retro_menu",
            name = "Menú Retro de Cartucho",
            category = LibraryCategory.NAVIGATION.name,
            description = "Menú de videojuego con elemento activo señalado por una flecha y sonido visual.",
            variantTag = "Retro",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g3-nrm"><a class="on" href="#">NUEVA PARTIDA</a><a href="#">CONTINUAR</a><a href="#">OPCIONES</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g3-nrm{display:flex;flex-direction:column;gap:8px;max-width:250px;padding:18px;background:#0f0f1a;border:4px solid #a78bfa;font-family:ui-monospace,'Courier New',monospace}
                .g3-nrm a{color:#a78bfa;font:700 .78rem/1 ui-monospace,monospace;letter-spacing:.14em;text-decoration:none}
                .g3-nrm a.on{color:#4ade80}
                .g3-nrm a.on::before{content:"► ";color:#4ade80}
            """.trimIndent(),
            jsSnippet = ""
        )
    )

    val formDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g3_form_glass_contact",
            name = "Contacto Glass",
            category = LibraryCategory.FORMS.name,
            description = "Formulario de contacto sobre cristal con campos semitransparentes y botón naranja.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <form class="g3-fgc"><h2>Cuéntanos</h2><input placeholder="Nombre"><input type="email" placeholder="Correo"><textarea rows="3" placeholder="Mensaje"></textarea><button type="button">Enviar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g3-fgc{max-width:380px;padding:24px;border-radius:20px;background:rgba(255,255,255,.08);border:1px solid rgba(255,255,255,.22);backdrop-filter:blur(14px);display:flex;flex-direction:column;gap:11px;color:#f8fafc}
                .g3-fgc h2{margin:0 0 4px;font:700 1.15rem/1.2 system-ui,sans-serif}
                .g3-fgc input,.g3-fgc textarea{padding:11px 13px;border-radius:11px;border:1px solid rgba(255,255,255,.24);background:rgba(12,13,17,.4);color:#f8fafc;font:400 .9rem/1.5 system-ui,sans-serif;resize:vertical}
                .g3-fgc button{padding:12px;border:0;border-radius:11px;background:#ff6b1a;color:#0c0d11;font:700 .9rem/1 system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_form_stepper_organic",
            name = "Formulario por Pasos Orgánico",
            category = LibraryCategory.FORMS.name,
            description = "Asistente de tres pasos con indicador circular y transición suave entre secciones.",
            variantTag = "Orgánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g3-fso"><ol><li class="done">1</li><li class="now">2</li><li>3</li></ol><p class="q">¿Cómo te llamas?</p><input placeholder="Tu nombre"><div class="row"><button class="ghost" type="button">Atrás</button><button type="button">Seguir</button></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g3-fso{max-width:360px;padding:22px;border-radius:26px;background:#f3f8f3;border:1px solid #dcebdf;font-family:system-ui,sans-serif;color:#1f3b2c}
                .g3-fso ol{display:flex;gap:8px;margin:0 0 18px;padding:0;list-style:none}
                .g3-fso li{display:grid;place-items:center;width:26px;height:26px;border-radius:50%;border:1px solid #cfe0d3;color:#8aa896;font:600 .72rem/1 system-ui}
                .g3-fso li.done{background:#5c8f6d;border-color:#5c8f6d;color:#fff}
                .g3-fso li.now{border-color:#5c8f6d;color:#1f3b2c;box-shadow:0 0 0 3px rgba(92,143,109,.2)}
                .g3-fso .q{margin:0 0 10px;font:500 1rem/1.4 system-ui}
                .g3-fso input{width:100%;box-sizing:border-box;padding:11px 13px;border-radius:14px;border:1px solid #cfe0d3;background:#fff;font:400 .92rem/1 system-ui;color:#1f3b2c;margin-bottom:16px}
                .g3-fso .row{display:flex;gap:9px}
                .g3-fso button{flex:1;padding:11px;border:0;border-radius:999px;background:#5c8f6d;color:#fff;font:600 .86rem/1 system-ui;cursor:pointer}
                .g3-fso button.ghost{background:#fff;color:#4b6b57;border:1px solid #cfe0d3}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_form_brutalist_survey",
            name = "Encuesta Brutalista",
            category = LibraryCategory.FORMS.name,
            description = "Preguntas numeradas con opciones en cajas de borde grueso que se marcan en negro.",
            variantTag = "Brutalista",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g3-fbs"><h2>01 / ¿Qué te frena?</h2><label><input type="radio" name="r" checked><span>Falta de tiempo</span></label><label><input type="radio" name="r"><span>Herramientas</span></label><label><input type="radio" name="r"><span>Claridad</span></label></form>
            """.trimIndent(),
            cssSnippet = """
                .g3-fbs{max-width:380px;padding:20px;background:#fffef9;border:4px solid #111}
                .g3-fbs h2{margin:0 0 16px;font:800 .95rem/1.3 ui-sans-serif,system-ui;letter-spacing:.04em}
                .g3-fbs label{display:block;margin-bottom:9px;cursor:pointer}
                .g3-fbs input{position:absolute;opacity:0}
                .g3-fbs span{display:block;padding:11px 13px;border:3px solid #111;font:700 .85rem/1 ui-sans-serif,system-ui}
                .g3-fbs input:checked+span{background:#111;color:#fafaf9}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_form_editorial_newsletter",
            name = "Newsletter Editorial",
            category = LibraryCategory.FORMS.name,
            description = "Suscripción de una sola línea con filete inferior y aviso legal en cuerpo pequeño.",
            variantTag = "Editorial",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <form class="g3-fen"><h2>Una carta cada viernes</h2><div class="line"><input type="email" placeholder="tu@correo.com"><button type="button">Suscribirme</button></div><small>Sin ruido. Baja cuando quieras.</small></form>
            """.trimIndent(),
            cssSnippet = """
                .g3-fen{padding:24px 20px;background:#faf7f2;border-top:2px solid #1c1917;border-bottom:1px solid #d6d3d1;max-width:520px;font-family:Georgia,serif;color:#1c1917}
                .g3-fen h2{margin:0 0 16px;font:400 1.35rem/1.3 Georgia,serif}
                .g3-fen .line{display:flex;align-items:center;gap:10px;border-bottom:1px solid #1c1917;padding-bottom:8px;flex-wrap:wrap}
                .g3-fen input{flex:1;min-width:150px;border:0;background:transparent;font:400 .95rem/1.5 Georgia,serif;color:#1c1917;outline:none}
                .g3-fen button{padding:8px 14px;border:0;background:#1c1917;color:#faf7f2;font:600 .74rem/1 ui-sans-serif,system-ui;letter-spacing:.1em;text-transform:uppercase;cursor:pointer}
                .g3-fen small{display:block;margin-top:12px;font:400 .72rem/1 ui-sans-serif,system-ui;color:#a8a29e}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_form_terminal_wizard",
            name = "Asistente Terminal",
            category = LibraryCategory.FORMS.name,
            description = "Configurador con preguntas de consola, opciones numeradas y respuesta escrita debajo.",
            variantTag = "Terminal",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g3-ftw"><p class="ask">? Elige el destino <span>[1] Web [2] APK [3] Ambos</span></p><p class="ans">› 3</p><p class="ask">? Nombre del proyecto</p><input value="mi-forja"><p class="hint">↵ para confirmar</p></div>
            """.trimIndent(),
            cssSnippet = """
                .g3-ftw{padding:20px;background:#080b10;border-radius:10px;border:1px solid #1c2733;font-family:ui-monospace,Menlo,monospace;max-width:480px}
                .g3-ftw p{margin:0 0 8px;font-size:.82rem;line-height:1.6;color:#94a3b8}
                .g3-ftw .ask{color:#f8fafc}
                .g3-ftw .ask span{color:#64748b}
                .g3-ftw .ans{color:#34d399}
                .g3-ftw input{width:100%;box-sizing:border-box;margin:0 0 8px;padding:8px 10px;background:#0c1118;border:1px solid #24333f;border-radius:5px;color:#e2e8f0;font:400 .82rem/1.4 ui-monospace,monospace}
                .g3-ftw .hint{font-size:.68rem;color:#475569}
            """.trimIndent(),
            jsSnippet = ""
        )
    )

    val layoutDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g3_layout_bento_glass",
            name = "Bento Glass",
            category = LibraryCategory.LAYOUT.name,
            description = "Cuadrícula tipo bento con celdas de cristal de distinto peso visual.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g3-lbg"><div class="c big">Diseño<small>sistema completo</small></div><div class="c">Código</div><div class="c">Deploy</div><div class="c wide">240 diseños listos</div></section>
            """.trimIndent(),
            cssSnippet = """
                .g3-lbg{display:grid;grid-template-columns:repeat(2,1fr);gap:10px;padding:16px;background:linear-gradient(140deg,#0b1020,#131a2e);border-radius:18px}
                .g3-lbg .c{padding:16px;border-radius:14px;background:rgba(255,255,255,.08);border:1px solid rgba(255,255,255,.16);backdrop-filter:blur(10px);color:#f8fafc;font:700 .95rem/1.3 system-ui,sans-serif}
                .g3-lbg .c small{display:block;margin-top:4px;font:400 .72rem/1 ui-sans-serif,system-ui;color:#94a3b8}
                .g3-lbg .big{grid-row:span 2;display:flex;flex-direction:column;justify-content:flex-end;font-size:1.3rem;background:linear-gradient(160deg,rgba(255,107,26,.3),rgba(255,255,255,.06))}
                .g3-lbg .wide{grid-column:span 2;background:rgba(56,189,248,.16);border-color:rgba(56,189,248,.4)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_layout_brutalist_grid",
            name = "Rejilla Brutalista",
            category = LibraryCategory.LAYOUT.name,
            description = "Celdas separadas por líneas negras gruesas, como una tabla impresa.",
            variantTag = "Brutalista",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g3-lbr2"><div><b>01</b>Idea</div><div><b>02</b>Diseño</div><div><b>03</b>Código</div><div><b>04</b>En vivo</div></section>
            """.trimIndent(),
            cssSnippet = """
                .g3-lbr2{display:grid;grid-template-columns:1fr 1fr;gap:3px;background:#111;border:3px solid #111;max-width:520px}
                .g3-lbr2 div{padding:18px 14px;background:#fffef9;font:800 .92rem/1.2 ui-sans-serif,system-ui;color:#111}
                .g3-lbr2 b{display:block;margin-bottom:6px;font:700 .68rem/1 ui-monospace,monospace;color:#f97316;letter-spacing:.1em}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_layout_masonry_pastel",
            name = "Mosaico Pastel",
            category = LibraryCategory.LAYOUT.name,
            description = "Columnas tipo masonry con tarjetas pastel de altura variable y radios amplios.",
            variantTag = "Pastel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g3-lmp"><div style="height:90px">Notas</div><div style="height:130px">Ideas</div><div style="height:70px">Tareas</div><div style="height:110px">Enlaces</div></section>
            """.trimIndent(),
            cssSnippet = """
                .g3-lmp{columns:2;column-gap:10px;padding:14px;background:#faf9ff;border-radius:20px}
                .g3-lmp div{break-inside:avoid;margin-bottom:10px;padding:14px;border-radius:18px;background:linear-gradient(150deg,#fde2f3,#e0e7ff);color:#4c1d95;font:600 .85rem/1.2 system-ui,sans-serif;box-shadow:0 10px 22px rgba(196,181,253,.25)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_layout_editorial_spread",
            name = "Doble Página Editorial",
            category = LibraryCategory.LAYOUT.name,
            description = "Dos columnas con capitular y pie de foto; ritmo de revista abierta.",
            variantTag = "Editorial",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="g3-les"><h2>La página como espacio</h2><p class="a">El blanco no es lo que sobra: es lo que hace legible lo que queda. Aprender a dejar aire es aprender a editar.</p><p class="b">Cada margen decide cuánto peso soporta el texto y dónde descansa la vista del lector.</p><footer>FIG. 1 — Composición a dos columnas</footer></article>
            """.trimIndent(),
            cssSnippet = """
                .g3-les{max-width:640px;padding:24px;background:#faf7f2;border:1px solid #e7e5e4;color:#1c1917;font-family:Georgia,serif}
                .g3-les h2{margin:0 0 16px;font:400 1.6rem/1.2 Georgia,serif;letter-spacing:-.01em}
                .g3-les p{margin:0 0 12px;font:400 .92rem/1.7 Georgia,serif;color:#44403c;text-align:justify;column-gap:22px}
                .g3-les .a::first-letter{float:left;font-size:3rem;line-height:.84;padding:3px 8px 0 0;color:#9a3412}
                .g3-les .b{column-count:2}
                .g3-les footer{padding-top:10px;border-top:1px solid #d6d3d1;font:500 .7rem/1 ui-sans-serif,system-ui;letter-spacing:.1em;text-transform:uppercase;color:#78716c}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_layout_retro_panels",
            name = "Paneles Retro de HUD",
            category = LibraryCategory.LAYOUT.name,
            description = "Distribución de HUD de videojuego con paneles de borde doble y esquinas marcadas.",
            variantTag = "Retro",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g3-lrp"><div class="hp">VIDA ███████░░░</div><div class="map">MAPA</div><div class="inv">INVENTARIO</div><div class="log">› Turno 12</div></section>
            """.trimIndent(),
            cssSnippet = """
                .g3-lrp{display:grid;grid-template-columns:1fr 1fr;grid-template-areas:"hp hp" "map inv" "log log";gap:8px;padding:12px;background:#0f0f1a;border:4px solid #a78bfa;font-family:ui-monospace,'Courier New',monospace}
                .g3-lrp div{padding:12px;background:#1a1a2e;border:2px solid #4ade80;color:#4ade80;font-size:.68rem;letter-spacing:.1em}
                .g3-lrp .hp{grid-area:hp}
                .g3-lrp .map{grid-area:map;min-height:70px}
                .g3-lrp .inv{grid-area:inv;border-color:#a78bfa;color:#a78bfa}
                .g3-lrp .log{grid-area:log;border-color:#fbbf24;color:#fbbf24}
            """.trimIndent(),
            jsSnippet = ""
        )
    )

    val dashboardDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g3_dash_glass_overview",
            name = "Panel Glass de Resumen",
            category = LibraryCategory.DASHBOARD.name,
            description = "Cuatro métricas en cristal sobre fondo oscuro con acentos de color por tipo.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g3-dgo"><div class="k"><small>Ingresos</small><strong>${'$'}48.2k</strong><i class="up">+12%</i></div><div class="k"><small>Usuarios</small><strong>8.410</strong><i class="up">+4%</i></div><div class="k"><small>Churn</small><strong>1.9%</strong><i class="down">-0.3%</i></div><div class="k"><small>NPS</small><strong>62</strong><i class="up">+6</i></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g3-dgo{display:grid;grid-template-columns:repeat(2,1fr);gap:10px;padding:14px;background:linear-gradient(150deg,#080b14,#101827);border-radius:18px}
                .g3-dgo .k{padding:14px;border-radius:14px;background:rgba(255,255,255,.07);border:1px solid rgba(255,255,255,.14);backdrop-filter:blur(10px);color:#f8fafc}
                .g3-dgo small{display:block;font:600 .62rem/1 ui-sans-serif,system-ui;letter-spacing:.16em;text-transform:uppercase;color:#94a3b8}
                .g3-dgo strong{display:block;margin:8px 0 6px;font:800 1.25rem/1 system-ui,sans-serif}
                .g3-dgo i{font:600 .68rem/1 ui-monospace,monospace;font-style:normal}
                .g3-dgo .up{color:#34d399}
                .g3-dgo .down{color:#f87171}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_dash_neon_chart",
            name = "Gráfico Neón de Área",
            category = LibraryCategory.DASHBOARD.name,
            description = "Serie temporal dibujada en SVG con degradado luminoso y ejes monoespaciados.",
            variantTag = "Neón",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g3-dnc"><header><small>Tráfico</small><strong>1.284</strong></header><svg viewBox="0 0 220 70" preserveAspectRatio="none"><defs><linearGradient id="g3dn" x1="0" y1="0" x2="0" y2="1"><stop offset="0%" stop-color="#22d3ee" stop-opacity=".5"/><stop offset="100%" stop-color="#22d3ee" stop-opacity="0"/></linearGradient></defs><path d="M0 56 L28 42 L56 48 L84 26 L112 32 L140 18 L168 24 L196 10 L220 14 L220 70 L0 70 Z" fill="url(#g3dn)"/><path d="M0 56 L28 42 L56 48 L84 26 L112 32 L140 18 L168 24 L196 10 L220 14" fill="none" stroke="#22d3ee" stroke-width="2"/></svg><footer><span>L</span><span>M</span><span>X</span><span>J</span><span>V</span></footer></section>
            """.trimIndent(),
            cssSnippet = """
                .g3-dnc{padding:16px;background:#07080d;border:1px solid #16202b;border-radius:8px;font-family:ui-monospace,Menlo,monospace;max-width:340px}
                .g3-dnc header{display:flex;align-items:baseline;justify-content:space-between;margin-bottom:10px}
                .g3-dnc small{font-size:.62rem;letter-spacing:.2em;text-transform:uppercase;color:#64748b}
                .g3-dnc strong{font-size:1.25rem;color:#22d3ee}
                .g3-dnc svg{display:block;width:100%;height:70px}
                .g3-dnc footer{display:flex;justify-content:space-between;margin-top:8px;font-size:.6rem;color:#475569;letter-spacing:.1em}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_dash_pastel_rings",
            name = "Anillos Pastel de Progreso",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tres anillos concéntricos con porcentaje central, sin imágenes ni JS.",
            variantTag = "Pastel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g3-dpr"><div class="ring r1"><b>76%</b></div><div class="ring r2"><b>54%</b></div><div class="ring r3"><b>91%</b></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g3-dpr{display:flex;gap:14px;justify-content:center;padding:20px;background:#faf9ff;border-radius:20px}
                .g3-dpr .ring{display:grid;place-items:center;width:74px;height:74px;border-radius:50%;font:700 .9rem/1 system-ui,sans-serif;color:#4c1d95}
                .g3-dpr .r1{background:conic-gradient(#c4b5fd 0 76%,#efeafd 76% 100%)}
                .g3-dpr .r2{background:conic-gradient(#a5b4fc 0 54%,#eef0fd 54% 100%)}
                .g3-dpr .r3{background:conic-gradient(#fbcfe8 0 91%,#fdeef6 91% 100%)}
                .g3-dpr b{display:grid;place-items:center;width:58px;height:58px;border-radius:50%;background:#fff;font:700 .82rem/1 system-ui}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_dash_editorial_table",
            name = "Tabla Editorial de Datos",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tabla sobria con filetes finos, cifras alineadas a la derecha y serif en cabeceras.",
            variantTag = "Editorial",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <table class="g3-det"><caption>Publicaciones del mes</caption><thead><tr><th>Título</th><th>Visitas</th><th>Tiempo</th></tr></thead><tbody><tr><td>Simplificar</td><td>4.120</td><td>6m 12s</td></tr><tr><td>Herramientas</td><td>2.884</td><td>4m 48s</td></tr><tr><td>Oficio</td><td>1.702</td><td>5m 02s</td></tr></tbody></table>
            """.trimIndent(),
            cssSnippet = """
                .g3-det{width:100%;border-collapse:collapse;background:#faf7f2;font-family:Georgia,serif;color:#1c1917}
                .g3-det caption{padding:12px 14px;text-align:left;font:600 .68rem/1 ui-sans-serif,system-ui;letter-spacing:.16em;text-transform:uppercase;color:#9a3412;border-bottom:2px solid #1c1917}
                .g3-det th,.g3-det td{padding:11px 14px;border-bottom:1px solid #e7e5e4;text-align:left;font-size:.86rem}
                .g3-det th{font:600 .66rem/1 ui-sans-serif,system-ui;letter-spacing:.12em;text-transform:uppercase;color:#78716c}
                .g3-det td:not(:first-child),.g3-det th:not(:first-child){text-align:right}
                .g3-det tbody tr:last-child td{border-bottom:0}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_dash_retro_stats",
            name = "Estadísticas Retro",
            category = LibraryCategory.DASHBOARD.name,
            description = "Panel de puntuación con barras de bloques y marcadores tipo arcade.",
            variantTag = "Retro",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g3-drs"><div><small>PUNTOS</small><b>013540</b></div><div><small>NIVEL</small><b>07</b></div><div class="w"><small>RACHA</small><b>█████░░░</b></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g3-drs{display:grid;grid-template-columns:1fr 1fr;gap:8px;padding:14px;background:#0f0f1a;border:4px solid #fbbf24;font-family:ui-monospace,'Courier New',monospace;max-width:320px}
                .g3-drs div{padding:10px;background:#1a1a2e;border:2px solid #4ade80}
                .g3-drs .w{grid-column:span 2;border-color:#a78bfa}
                .g3-drs small{display:block;font-size:.58rem;letter-spacing:.16em;color:#a78bfa;margin-bottom:5px}
                .g3-drs b{font-size:.92rem;color:#4ade80;letter-spacing:.14em}
            """.trimIndent(),
            jsSnippet = ""
        )
    )

    val widgetDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g3_widget_glass_toast",
            name = "Toast Glass",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Notificación flotante translúcida con icono, título y acción de deshacer.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g3-wgt"><i>✓</i><div><b>Proyecto guardado</b><small>Hace un momento</small></div><button type="button">Deshacer</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g3-wgt{display:flex;align-items:center;gap:11px;padding:12px 14px;border-radius:16px;background:rgba(12,13,17,.72);border:1px solid rgba(255,255,255,.18);backdrop-filter:blur(14px);color:#f8fafc;max-width:360px;box-shadow:0 16px 34px rgba(0,0,0,.4);font-family:system-ui,sans-serif}
                .g3-wgt i{display:grid;place-items:center;width:26px;height:26px;border-radius:50%;background:#34d399;color:#06281c;font-style:normal;font-weight:800;font-size:.8rem;flex:0 0 26px}
                .g3-wgt b{display:block;font:600 .86rem/1.3 system-ui}
                .g3-wgt small{font:400 .72rem/1 system-ui;color:#94a3b8}
                .g3-wgt button{margin-left:auto;padding:7px 11px;border-radius:999px;border:1px solid rgba(255,255,255,.28);background:transparent;color:#ffb37a;font:600 .74rem/1 system-ui;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_widget_modal_organic",
            name = "Modal Orgánico con Pasos",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Hoja inferior de esquinas muy redondeadas con asa, pasos y acciones apiladas.",
            variantTag = "Orgánico",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g3-wmo"><span class="handle"></span><h3>Antes de salir</h3><ol><li>Se guarda tu borrador</li><li>Recibirás un aviso</li></ol><button type="button">Guardar y salir</button><button class="ghost" type="button">Seguir aquí</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g3-wmo{padding:14px 18px 22px;border-radius:28px 28px 0 0;background:#f3f8f3;border:1px solid #dcebdf;border-bottom:0;font-family:system-ui,sans-serif;color:#1f3b2c;max-width:420px}
                .g3-wmo .handle{display:block;width:42px;height:4px;margin:0 auto 14px;border-radius:99px;background:#c3d6c9}
                .g3-wmo h3{margin:0 0 12px;font:600 1.05rem/1.3 system-ui}
                .g3-wmo ol{margin:0 0 16px;padding-left:18px;color:#4b6b57;font:400 .86rem/1.7 system-ui}
                .g3-wmo button{width:100%;padding:12px;border:0;border-radius:999px;background:#5c8f6d;color:#fff;font:600 .88rem/1 system-ui;cursor:pointer;margin-bottom:8px}
                .g3-wmo button.ghost{background:transparent;color:#4b6b57;border:1px solid #cfe0d3;margin-bottom:0}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_widget_brutalist_alert",
            name = "Alerta Brutalista",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Aviso de error con borde grueso, franja lateral y dos acciones contundentes.",
            variantTag = "Brutalista",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g3-wba"><strong>NO SE PUDO GUARDAR</strong><p>La conexión se cortó a mitad de envío.</p><div class="row"><button type="button">REINTENTAR</button><button class="ghost" type="button">DESCARTAR</button></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g3-wba{max-width:380px;padding:18px;background:#fffef9;border:4px solid #111;border-left-width:12px;border-left-color:#ef4444;font-family:system-ui,sans-serif;color:#111}
                .g3-wba strong{display:block;font:800 .82rem/1.3 ui-sans-serif,system-ui;letter-spacing:.08em;margin-bottom:8px}
                .g3-wba p{margin:0 0 14px;font:400 .88rem/1.5 system-ui;color:#44403c}
                .g3-wba .row{display:flex;gap:8px;flex-wrap:wrap}
                .g3-wba button{padding:9px 14px;border:3px solid #111;background:#111;color:#fafaf9;font:800 .72rem/1 ui-sans-serif,system-ui;letter-spacing:.06em;cursor:pointer}
                .g3-wba button.ghost{background:transparent;color:#111}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_widget_pastel_tooltip",
            name = "Tooltip Pastel Guiado",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Globo de ayuda con flecha, texto breve y botón de siguiente paso.",
            variantTag = "Pastel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g3-wpt"><p>Arrastra un componente al lienzo para empezar.</p><footer><span>1 de 3</span><button type="button">Entendido</button></footer></div>
            """.trimIndent(),
            cssSnippet = """
                .g3-wpt{position:relative;max-width:280px;padding:15px 16px;border-radius:18px;background:#fff;box-shadow:0 16px 34px rgba(196,181,253,.4);font-family:system-ui,sans-serif;color:#3730a3}
                .g3-wpt::after{content:"";position:absolute;left:28px;bottom:-8px;width:16px;height:16px;background:#fff;transform:rotate(45deg);border-radius:3px}
                .g3-wpt p{margin:0 0 12px;font:400 .86rem/1.55 system-ui}
                .g3-wpt footer{display:flex;align-items:center;justify-content:space-between}
                .g3-wpt span{font:600 .68rem/1 system-ui;color:#a78bfa}
                .g3-wpt button{padding:7px 13px;border:0;border-radius:999px;background:#8b5cf6;color:#fff;font:600 .76rem/1 system-ui;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g3_widget_terminal_log",
            name = "Registro de Terminal en Vivo",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Visor de log con marcas de tiempo, niveles por color y línea de estado inferior.",
            variantTag = "Terminal",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g3-wtl"><div class="head">build.log</div><pre><span class="t">10:41:02</span> <span class="i">INFO</span> compilando 39 archivos
<span class="t">10:41:06</span> <span class="w">WARN</span> icono sin descripción
<span class="t">10:41:09</span> <span class="e">ERROR</span> falta permiso</pre><footer>3 líneas · salida 1</footer></div>
            """.trimIndent(),
            cssSnippet = """
                .g3-wtl{max-width:440px;background:#080b10;border-radius:8px;border:1px solid #1c2733;overflow:hidden;font-family:ui-monospace,Menlo,monospace}
                .g3-wtl .head{padding:8px 12px;background:#0c1118;border-bottom:1px solid #1c2733;color:#64748b;font-size:.68rem;letter-spacing:.1em}
                .g3-wtl pre{margin:0;padding:12px;font-size:.74rem;line-height:1.7;color:#cbd5e1;overflow-x:auto;white-space:pre}
                .g3-wtl .t{color:#475569}
                .g3-wtl .i{color:#38bdf8}
                .g3-wtl .w{color:#fbbf24}
                .g3-wtl .e{color:#f87171}
                .g3-wtl footer{padding:7px 12px;background:#0c1118;border-top:1px solid #1c2733;color:#475569;font-size:.62rem;letter-spacing:.08em}
            """.trimIndent(),
            jsSnippet = ""
        )
    )

    val all: List<LibraryComponent> = buildList {
        addAll(typographyDesigns)
        addAll(loginDesigns)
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

    /** Estilos visuales que aporta esta generación, para filtros y prompts de los agentes. */
    val styles: List<String> by lazy {
        all.map { it.variantTag }.distinct().sorted()
    }

    val countByCategory: Map<LibraryCategory, Int> by lazy {
        all.groupingBy { it.parsedCategory() }.eachCount()
    }
}
