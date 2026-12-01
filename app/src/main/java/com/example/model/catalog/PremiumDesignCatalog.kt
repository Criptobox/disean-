package com.example.model.catalog

import com.example.model.ComponentTargetPlatform
import com.example.model.LibraryCategory
import com.example.model.LibraryComponent

/**
 * PremiumDesignCatalog — segunda generación del catálogo de TallerUI.
 *
 * 120 diseños originales (10 por categoría) escritos a mano en HTML + CSS3 (+JS cuando aporta
 * interactividad real). Todas las clases usan el prefijo `g2-` para no colisionar con las
 * piezas de la primera generación ni con el CSS del proyecto generado.
 *
 * Reglas de autoría:
 *  - Mobile-first, sin overflow horizontal por debajo de 375px.
 *  - Autocontenidos: no cargan fuentes, imágenes ni scripts externos.
 *  - Paleta Obsidian del estudio (#0C0D11 / #141724) con acentos Taller (#FF6B1A, #38BDF8).
 *  - Cada pieza declara plataforma destino (WEB, APK o WEB_AND_APK) y variante.
 */
internal object PremiumDesignCatalog {

    val typographyDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g2_typo_kinetic_headline",
            name = "Titular Cinético con Reveal Escalonado",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Titular partido en líneas que aparecen una tras otra al cargar, para heros editoriales.",
            variantTag = "Kinetic",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-typo-kinetic"><h1><span style="--d:0">Diseño</span><span style="--d:1">que se</span><span style="--d:2">mueve solo</span></h1><p>Tipografía expresiva con entrada escalonada en CSS puro.</p></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-typo-kinetic{padding:24px 20px;max-width:640px}
                .g2-typo-kinetic h1{margin:0 0 10px;font-size:clamp(1.9rem,5vw,3rem);line-height:1.05;color:#f8fafc;letter-spacing:-.03em}
                .g2-typo-kinetic h1 span{display:block;opacity:0;transform:translateY(14px);animation:g2k .6s cubic-bezier(.2,.8,.2,1) forwards;animation-delay:calc(var(--d)*.12s)}
                @keyframes g2k{to{opacity:1;transform:none}}
                .g2-typo-kinetic p{margin:0;color:#94a3b8;line-height:1.6;font-size:.95rem}
            """.trimIndent(),
            jsSnippet = """
                document.querySelectorAll('.g2-typo-kinetic h1 span').forEach((s,i)=>s.style.setProperty('--d',i));
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_typo_mono_terminal",
            name = "Bloque Terminal Monoespaciado",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Texto con estética de terminal: prompt, comandos y salida, para landings técnicas.",
            variantTag = "Terminal",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-term"><div class="g2-term-bar"><i></i><i></i><i></i><span>~/tallerui</span></div><div class="g2-term-body"><p><span class="pr">${'$'}</span> tallerui build --target=web</p><p class="ok">✓ 120 componentes compilados</p><p><span class="pr">${'$'}</span> tallerui deploy<span class="cur">▌</span></p></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-term{max-width:520px;margin:16px;border-radius:14px;border:1px solid #2a3147;background:#0a0b10;overflow:hidden;font-family:ui-monospace,Menlo,monospace}
                .g2-term-bar{display:flex;align-items:center;gap:6px;padding:9px 12px;background:#141724;border-bottom:1px solid #22283a}
                .g2-term-bar i{width:9px;height:9px;border-radius:50%;background:#f87171}
                .g2-term-bar i:nth-child(2){background:#fbbf24}
                .g2-term-bar i:nth-child(3){background:#34d399}
                .g2-term-bar span{margin-left:6px;font-size:.72rem;color:#64748b}
                .g2-term-body{padding:14px;font-size:.82rem;line-height:1.9;color:#cbd5e1}
                .g2-term-body p{margin:0}
                .g2-term-body .pr{color:#ff8c5a}
                .g2-term-body .ok{color:#34d399}
                .g2-term-body .cur{color:#38bdf8;animation:g2blink 1s steps(2) infinite}
                @keyframes g2blink{50%{opacity:0}}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_typo_vertical_label",
            name = "Título Vertical + Texto Corrido",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Titular rotado en vertical con párrafo al lado: composición de revista.",
            variantTag = "Vertical",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-typo-vert"><h2>COLECCIÓN OTOÑO</h2><div><p class="lead">Una composición editorial que rompe la retícula.</p><p>El eje vertical aporta jerarquía sin ocupar más altura en pantalla.</p></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-typo-vert{display:grid;grid-template-columns:auto 1fr;gap:18px;align-items:center;padding:26px 20px;max-width:620px}
                .g2-typo-vert h2{margin:0;writing-mode:vertical-rl;transform:rotate(180deg);font-size:clamp(1.3rem,3vw,1.8rem);letter-spacing:.18em;color:#f8fafc;border-left:3px solid #ff6b2c;padding-left:12px}
                .g2-typo-vert .lead{margin:0 0 8px;font-size:1.05rem;font-weight:700;color:#f8fafc}
                .g2-typo-vert p{margin:0;color:#94a3b8;line-height:1.65;font-size:.92rem}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_typo_hollow_outline",
            name = "Titular Hueco Contorneado",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Texto solo con contorno sobre fondo oscuro, que se rellena al pasar el cursor.",
            variantTag = "Outline",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <h2 class="g2-typo-hollow">HACEMOS<br>INTERFACES<br>QUE IMPACTAN</h2>
            """.trimIndent(),
            cssSnippet = """
                .g2-typo-hollow{margin:0;padding:26px 20px;font-size:clamp(1.8rem,6vw,3.2rem);line-height:1.02;font-weight:900;letter-spacing:-.02em;
                -webkit-text-stroke:1.6px #ff8c5a;color:transparent;transition:.3s;cursor:default}
                .g2-typo-hollow:hover{color:#ff6b2c;-webkit-text-stroke:1.6px transparent}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_typo_number_ledger",
            name = "Cifras Grandes con Etiqueta",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Bloque de estadísticas tipográficas: número enorme, unidad pequeña y descriptor.",
            variantTag = "Cifras",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-ledger"><div class="it"><strong>98<span>%</span></strong><small>Satisfacción de clientes</small></div><div class="it"><strong>12<span>k</span></strong><small>Proyectos publicados</small></div><div class="it"><strong>4.9<span>/5</span></strong><small>Media de valoración</small></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-ledger{display:grid;grid-template-columns:repeat(auto-fit,minmax(96px,1fr));gap:10px;padding:22px 16px;max-width:640px;width:100%}
                .g2-ledger .it{background:#141724;border:1px solid #242a3d;border-radius:14px;padding:14px}
                .g2-ledger strong{display:block;font-size:2.1rem;line-height:1;color:#f8fafc;letter-spacing:-.03em}
                .g2-ledger strong span{font-size:1rem;color:#ff8c5a;margin-left:2px}
                .g2-ledger small{display:block;margin-top:6px;color:#94a3b8;font-size:.78rem;line-height:1.4}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_typo_drop_cap",
            name = "Artículo con Letra Capital",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Párrafo editorial con capitular grande, interlineado cómodo y enlace de continuación.",
            variantTag = "Drop Cap",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="g2-drop"><p class="kicker">MANIFIESTO</p><p class="body">La tipografía no decora: ordena. Cada tamaño, cada peso y cada interlínea deciden si el lector sigue o se va. Una letra capital devuelve el pulso de la lectura impresa.</p><a href="#" onclick="return false" class="more">Seguir leyendo →</a></article>
            """.trimIndent(),
            cssSnippet = """
                .g2-drop{max-width:600px;padding:22px 20px}
                .g2-drop .kicker{margin:0 0 8px;font-size:.72rem;letter-spacing:.16em;font-weight:800;color:#ff8c5a}
                .g2-drop .body{margin:0;color:#cbd5e1;line-height:1.75;font-size:.95rem;text-align:justify}
                .g2-drop .body::first-letter{float:left;font-size:3.3rem;line-height:.82;padding:6px 10px 0 0;color:#f8fafc;font-weight:800}
                .g2-drop .more{display:inline-block;margin-top:10px;color:#38bdf8;font-size:.85rem;font-weight:700;text-decoration:none}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_typo_highlight_underline",
            name = "Texto con Subrayado Fluorescente",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Párrafo con palabras resaltadas por un trazo tipo marcador fluorescente.",
            variantTag = "Marker",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <p class="g2-mark">Diseñamos <mark>interfaces honestas</mark> para equipos que necesitan <mark>rapidez real</mark> y no promesas.</p>
            """.trimIndent(),
            cssSnippet = """
                .g2-mark{max-width:620px;margin:0;padding:24px 20px;font-size:clamp(1.1rem,2.6vw,1.5rem);line-height:1.7;font-weight:600;color:#e2e8f0}
                .g2-mark mark{background:linear-gradient(180deg,transparent 58%,rgba(255,107,26,.55) 58%);color:#fff;padding:0 2px}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_typo_m3_large_title",
            name = "Title Large + Subtítulo APK",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Encabezado móvil Material 3 con jerarquía clara para pantallas de app.",
            variantTag = "M3 Title",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <header class="g2-m3t"><div class="row"><span class="badge">NUEVO</span><small>Hace 2 h</small></div><h2>Panel de proyecto</h2><p>Todo lo que tu equipo necesita en una sola pantalla.</p></header>
            """.trimIndent(),
            cssSnippet = """
                .g2-m3t{padding:20px 18px;background:#141724;border-bottom:1px solid #232a3c}
                .g2-m3t .row{display:flex;align-items:center;justify-content:space-between;margin-bottom:8px}
                .g2-m3t .badge{font-size:.66rem;font-weight:800;letter-spacing:.08em;color:#042233;background:#38bdf8;padding:3px 8px;border-radius:6px}
                .g2-m3t small{font-size:.72rem;color:#7c8698}
                .g2-m3t h2{margin:0 0 6px;font-size:1.55rem;line-height:1.2;color:#f8fafc;font-weight:700}
                .g2-m3t p{margin:0;color:#94a3b8;font-size:.9rem;line-height:1.5}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_typo_pull_quote",
            name = "Cita con Comillas Gigantes",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Cita destacada con comillas decorativas enormes y autoría separada.",
            variantTag = "Pull Quote",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <blockquote class="g2-pull"><span class="q">&ldquo;</span><p>El mejor sistema de diseño es el que el equipo realmente usa todos los días.</p><footer>— Elena Vega, Directora de Producto</footer></blockquote>
            """.trimIndent(),
            cssSnippet = """
                .g2-pull{position:relative;max-width:600px;margin:0;padding:26px 22px 22px;border-radius:16px;background:#141724;border:1px solid #242a3d}
                .g2-pull .q{position:absolute;top:-8px;left:14px;font-size:5rem;line-height:1;color:#ff6b2c;opacity:.35;font-family:Georgia,serif}
                .g2-pull p{position:relative;margin:0 0 12px;font-size:clamp(1rem,2.4vw,1.22rem);line-height:1.6;color:#f1f5f9;font-weight:600}
                .g2-pull footer{font-size:.8rem;color:#94a3b8;font-weight:600}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_typo_bold_banner",
            name = "Banda de Texto Compacta",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Banda horizontal con titular y acción alineados, como separador de secciones.",
            variantTag = "Banda",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-band"><div><h3>Listo para publicar tu próxima idea</h3><p>Sin configuración, sin fricción.</p></div><button type="button" onclick="this.textContent='¡Vamos!'">Empezar</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-band{display:flex;flex-wrap:wrap;gap:12px;align-items:center;justify-content:space-between;padding:16px 18px;border-radius:14px;
                background:linear-gradient(120deg,rgba(255,107,26,.16),rgba(124,58,237,.14));border:1px solid rgba(255,107,26,.3);margin:16px}
                .g2-band h3{margin:0 0 3px;font-size:1.02rem;color:#f8fafc}
                .g2-band p{margin:0;font-size:.82rem;color:#cbd5e1}
                .g2-band button{border:0;border-radius:10px;padding:10px 16px;font-weight:800;font-size:.82rem;cursor:pointer;background:#ff6b1a;color:#fff}
                .g2-band button:hover{filter:brightness(1.08)}
            """.trimIndent()
        )

    )

    val loginDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g2_login_biometric_scan",
            name = "Acceso con Escáner Biométrico Animado",
            category = LibraryCategory.LOGIN.name,
            description = "Pantalla de huella dactilar con anillo pulsante y estado de verificación en vivo.",
            variantTag = "Bío Scan",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-bio"><div class="ring"><div class="inner">&#9757;</div></div><h3>Confirma tu identidad</h3><p>Coloca el dedo en el sensor para entrar.</p><button type="button" class="go" onclick="const s=this.previousElementSibling;s.textContent='Verificando...';setTimeout(()=>{s.textContent='Identidad confirmada'},900)">Escanear ahora</button></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-bio{max-width:340px;margin:18px auto;padding:26px 20px;border-radius:20px;background:#141724;border:1px solid #262c40;text-align:center;font-family:system-ui,sans-serif}
                .g2-bio .ring{width:96px;height:96px;margin:0 auto 16px;border-radius:50%;display:grid;place-items:center;background:conic-gradient(#38bdf8,#7c3aed,#38bdf8);animation:g2spin 3.2s linear infinite}
                @keyframes g2spin{to{transform:rotate(360deg)}}
                .g2-bio .inner{width:80px;height:80px;border-radius:50%;background:#0f121c;display:grid;place-items:center;font-size:2rem;animation:g2spin 3.2s linear infinite reverse}
                .g2-bio h3{margin:0 0 6px;font-size:1.05rem;color:#f8fafc}
                .g2-bio p{margin:0 0 16px;font-size:.82rem;color:#94a3b8;min-height:1.2em}
                .g2-bio .go{width:100%;padding:12px;border:0;border-radius:12px;background:#38bdf8;color:#042233;font-weight:800;cursor:pointer}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_login_pin_keypad",
            name = "Teclado Numérico PIN 4 Dígitos",
            category = LibraryCategory.LOGIN.name,
            description = "Entrada tipo app bancaria con puntos de progreso y teclado en pantalla.",
            variantTag = "PIN Pad",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-pin"><h3>Ingresa tu PIN</h3><div class="dots"><i class="f"></i><i class="f"></i><i></i><i></i></div><div class="pad"><button>1</button><button>2</button><button>3</button><button>4</button><button>5</button><button>6</button><button>7</button><button>8</button><button>9</button><button class="ghost">&#9003;</button><button>0</button><button class="ghost">&#10003;</button></div><small>¿Olvidaste tu PIN?</small></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-pin{max-width:320px;margin:18px auto;padding:22px;border-radius:20px;background:#0f121c;border:1px solid #262c40;text-align:center;font-family:system-ui,sans-serif}
                .g2-pin h3{margin:0 0 14px;font-size:1rem;color:#f8fafc}
                .g2-pin .dots{display:flex;justify-content:center;gap:12px;margin-bottom:18px}
                .g2-pin .dots i{width:12px;height:12px;border-radius:50%;border:1.5px solid #475569}
                .g2-pin .dots i.f{background:#ff6b1a;border-color:#ff6b1a;box-shadow:0 0 0 4px rgba(255,107,26,.2)}
                .g2-pin .pad{display:grid;grid-template-columns:repeat(3,1fr);gap:9px}
                .g2-pin .pad button{padding:13px 0;border-radius:12px;border:1px solid #2b3346;background:#161a26;color:#f8fafc;font-size:1rem;font-weight:700;cursor:pointer}
                .g2-pin .pad button:active{background:#232a3c}
                .g2-pin .pad .ghost{color:#7c8698;background:transparent}
                .g2-pin small{display:block;margin-top:14px;font-size:.75rem;color:#64748b}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_login_face_id_web",
            name = "Acceso con Reconocimiento Facial",
            category = LibraryCategory.LOGIN.name,
            description = "Marco de cámara con guía facial para login web de alta seguridad.",
            variantTag = "Face ID",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-face"><div class="cam"><div class="guide"></div><span>&#9679;</span></div><h3>Acceso facial</h3><p>Alinea tu rostro dentro del marco.</p><div class="row"><button class="alt">Usar contraseña</button><button class="pri">Activar cámara</button></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-face{max-width:360px;margin:18px auto;padding:20px;border-radius:20px;background:#11141f;border:1px solid #262c40;text-align:center;font-family:system-ui,sans-serif}
                .g2-face .cam{position:relative;width:100%;aspect-ratio:1/1;max-height:190px;border-radius:16px;background:radial-gradient(circle at 50% 40%,#1b2436,#0a0c12);display:grid;place-items:center;overflow:hidden;margin-bottom:14px}
                .g2-face .guide{width:104px;height:130px;border:2px dashed rgba(56,189,248,.65);border-radius:60px}
                .g2-face .cam span{position:absolute;top:10px;right:12px;color:#f87171;font-size:.7rem;animation:g2blink2 1.4s infinite}
                @keyframes g2blink2{50%{opacity:.25}}
                .g2-face h3{margin:0 0 4px;font-size:1rem;color:#f8fafc}
                .g2-face p{margin:0 0 14px;font-size:.8rem;color:#94a3b8}
                .g2-face .row{display:flex;gap:8px}
                .g2-face button{flex:1;padding:11px;border-radius:11px;font-size:.78rem;font-weight:700;cursor:pointer;border:1px solid #2b3346;background:#161a26;color:#cbd5e1}
                .g2-face .pri{background:#38bdf8;color:#042233;border-color:#38bdf8}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_login_company_sso",
            name = "Portal SSO Corporativo",
            category = LibraryCategory.LOGIN.name,
            description = "Página de acceso de empresa con dominio verificado y política de seguridad.",
            variantTag = "SSO",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-sso"><div class="logo">AS</div><h3>Acme Studio</h3><p class="dom">acme.tallerui.app</p><label>Correo corporativo<input type="email" placeholder="nombre@acme.com" /></label><button class="cta">Continuar con SSO</button><p class="pol">Al continuar aceptas la política de seguridad interna.</p></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-sso{max-width:360px;margin:18px auto;padding:24px 20px;border-radius:18px;background:#fff;border:1px solid #e2e8f0;font-family:system-ui,sans-serif;text-align:center;color:#0f172a}
                .g2-sso .logo{width:46px;height:46px;margin:0 auto 10px;border-radius:12px;background:#0f172a;color:#fff;display:grid;place-items:center;font-weight:800}
                .g2-sso h3{margin:0 0 2px;font-size:1.05rem}
                .g2-sso .dom{margin:0 0 16px;font-size:.75rem;color:#64748b;font-family:ui-monospace,monospace}
                .g2-sso label{display:block;text-align:left;font-size:.75rem;font-weight:700;color:#475569;margin-bottom:14px}
                .g2-sso input{width:100%;margin-top:5px;padding:11px;border-radius:10px;border:1.5px solid #cbd5e1;font-size:.88rem;color:#0f172a}
                .g2-sso input:focus{outline:none;border-color:#0f172a}
                .g2-sso .cta{width:100%;padding:12px;border:0;border-radius:10px;background:#0f172a;color:#fff;font-weight:700;cursor:pointer}
                .g2-sso .pol{margin:12px 0 0;font-size:.68rem;color:#94a3b8;line-height:1.5}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_login_multistep_progress",
            name = "Login en 2 Pasos con Barra",
            category = LibraryCategory.LOGIN.name,
            description = "Formulario por pasos con indicador de progreso y avance validado.",
            variantTag = "2 Pasos",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-mstep"><div class="bar"><i style="width:50%"></i></div><div class="steps"><span class="on">1 Correo</span><span>2 Contraseña</span></div><h3>¿Cuál es tu correo?</h3><input type="email" placeholder="tu@correo.com" /><button type="button" onclick="const b=this.parentElement.querySelector('.bar i');b.style.width=b.style.width==='50%'?'100%':'50%'">Siguiente</button></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-mstep{max-width:350px;margin:18px auto;padding:22px;border-radius:18px;background:#141724;border:1px solid #262c40;font-family:system-ui,sans-serif}
                .g2-mstep .bar{height:5px;border-radius:99px;background:#232a3c;overflow:hidden;margin-bottom:12px}
                .g2-mstep .bar i{display:block;height:100%;background:linear-gradient(90deg,#ff6b1a,#fbbf24);transition:.4s}
                .g2-mstep .steps{display:flex;gap:14px;font-size:.72rem;color:#64748b;margin-bottom:16px}
                .g2-mstep .steps .on{color:#ff8c5a;font-weight:800}
                .g2-mstep h3{margin:0 0 12px;font-size:1rem;color:#f8fafc}
                .g2-mstep input{width:100%;padding:12px;border-radius:11px;border:1.5px solid #2b3346;background:#0c0f18;color:#f8fafc;font-size:.88rem;margin-bottom:12px}
                .g2-mstep button{width:100%;padding:12px;border:0;border-radius:11px;background:#ff6b1a;color:#fff;font-weight:800;cursor:pointer}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_login_qr_link",
            name = "Acceso por Código QR",
            category = LibraryCategory.LOGIN.name,
            description = "Login sin contraseña escaneando un QR desde el móvil, con cuenta atrás.",
            variantTag = "QR Login",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-qr"><div class="qrbox"><svg viewBox="0 0 21 21" width="112" height="112" aria-label="Código QR"><rect width="21" height="21" fill="#fff"/><g fill="#0f172a"><rect x="1" y="1" width="6" height="6"/><rect x="14" y="1" width="6" height="6"/><rect x="1" y="14" width="6" height="6"/><rect x="9" y="9" width="3" height="3"/><rect x="14" y="10" width="2" height="2"/><rect x="17" y="13" width="3" height="3"/><rect x="10" y="14" width="2" height="2"/><rect x="12" y="17" width="2" height="2"/><rect x="16" y="17" width="2" height="2"/></g><g fill="#fff"><rect x="2.5" y="2.5" width="3" height="3"/><rect x="15.5" y="2.5" width="3" height="3"/><rect x="2.5" y="15.5" width="3" height="3"/></g></svg></div><h3>Escanea para entrar</h3><p>Abre la app y confirma el acceso · caduca en <strong>02:00</strong></p><button class="alt">Usar otro método</button></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-qr{max-width:330px;margin:18px auto;padding:24px;border-radius:18px;background:#fff;border:1px solid #e2e8f0;text-align:center;font-family:system-ui,sans-serif;color:#0f172a}
                .g2-qr .qrbox{display:inline-block;padding:10px;border-radius:14px;border:1px solid #e2e8f0;margin-bottom:12px}
                .g2-qr h3{margin:0 0 4px;font-size:1rem}
                .g2-qr p{margin:0 0 14px;font-size:.78rem;color:#64748b}
                .g2-qr strong{color:#0f172a;font-family:ui-monospace,monospace}
                .g2-qr .alt{padding:10px 16px;border-radius:10px;border:1px solid #cbd5e1;background:#f8fafc;font-weight:700;font-size:.78rem;cursor:pointer;color:#0f172a}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_login_recovery_codes",
            name = "Códigos de Recuperación 2FA",
            category = LibraryCategory.LOGIN.name,
            description = "Lista de códigos de un solo uso con copiar, tras activar la verificación en dos pasos.",
            variantTag = "2FA Codes",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-codes"><h3>Guarda tus códigos</h3><p class="sub">Cada código funciona una sola vez.</p><ul><li>4F9K-2LQP</li><li>8XZR-71MD</li><li>QW3N-55BA</li><li>LM77-J0CX</li></ul><div class="row"><button class="alt" onclick="this.textContent='Copiados'">Copiar todos</button><button class="pri">Descargar .txt</button></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-codes{max-width:350px;margin:18px auto;padding:20px;border-radius:18px;background:#141724;border:1px solid #262c40;font-family:system-ui,sans-serif}
                .g2-codes h3{margin:0 0 3px;font-size:1rem;color:#f8fafc}
                .g2-codes .sub{margin:0 0 12px;font-size:.76rem;color:#94a3b8}
                .g2-codes ul{list-style:none;margin:0 0 14px;padding:0;display:grid;grid-template-columns:1fr 1fr;gap:7px}
                .g2-codes li{font-family:ui-monospace,monospace;font-size:.82rem;color:#e2e8f0;background:#0c0f18;border:1px dashed #374151;border-radius:9px;padding:9px;text-align:center;letter-spacing:.06em}
                .g2-codes .row{display:flex;gap:8px}
                .g2-codes button{flex:1;padding:10px;border-radius:10px;font-size:.76rem;font-weight:700;cursor:pointer;border:1px solid #2b3346;background:#161a26;color:#cbd5e1}
                .g2-codes .pri{background:#34d399;color:#04231a;border-color:#34d399}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_login_guest_trial",
            name = "Invitado / Prueba sin Registro",
            category = LibraryCategory.LOGIN.name,
            description = "Login con opción de entrar como invitado y límite de prueba visible.",
            variantTag = "Guest",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-guest"><h3>Entra sin crear cuenta</h3><p>Explora la demo con datos de ejemplo. Puedes registrarte cuando quieras.</p><button class="pri">Continuar como invitado</button><button class="alt">Crear cuenta gratis</button><div class="note">Modo invitado · 3 proyectos máx.</div></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-guest{max-width:350px;margin:18px auto;padding:24px 20px;border-radius:18px;background:linear-gradient(160deg,#171b28,#10131c);border:1px solid #2a3147;font-family:system-ui,sans-serif;text-align:center}
                .g2-guest h3{margin:0 0 6px;font-size:1.02rem;color:#f8fafc}
                .g2-guest p{margin:0 0 18px;font-size:.82rem;color:#94a3b8;line-height:1.55}
                .g2-guest button{width:100%;padding:12px;border-radius:11px;font-size:.85rem;font-weight:800;cursor:pointer;margin-bottom:8px;border:1px solid transparent}
                .g2-guest .pri{background:#ff6b1a;color:#fff}
                .g2-guest .alt{background:transparent;border-color:#374151;color:#cbd5e1}
                .g2-guest .note{margin-top:10px;font-size:.7rem;color:#64748b;font-family:ui-monospace,monospace}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_login_password_strength",
            name = "Registro con Medidor de Contraseña",
            category = LibraryCategory.LOGIN.name,
            description = "Alta de usuario con reglas de contraseña y barra de seguridad en vivo.",
            variantTag = "Strength",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-pwd"><h3>Crear cuenta</h3><input type="email" placeholder="correo@empresa.com" /><input type="password" placeholder="Contraseña segura" oninput="const v=this.value;let s=Math.min(4,Math.floor(v.length/4)+(/[A-Z]/.test(v)?1:0)+(/[0-9]/.test(v)?1:0));const b=this.parentElement.querySelector('.meter i');b.style.width=(s*25)+'%';b.style.background=['#f87171','#fbbf24','#38bdf8','#34d399'][Math.max(0,s-1)]" /><div class="meter"><i style="width:0%"></i></div><ul><li>Mínimo 8 caracteres</li><li>Una mayúscula</li><li>Un número</li></ul><button class="cta">Crear cuenta</button></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-pwd{max-width:350px;margin:18px auto;padding:22px;border-radius:18px;background:#141724;border:1px solid #262c40;font-family:system-ui,sans-serif}
                .g2-pwd h3{margin:0 0 14px;font-size:1rem;color:#f8fafc}
                .g2-pwd input{width:100%;padding:12px;border-radius:11px;border:1.5px solid #2b3346;background:#0c0f18;color:#f8fafc;font-size:.86rem;margin-bottom:10px}
                .g2-pwd input:focus{outline:none;border-color:#ff6b1a}
                .g2-pwd .meter{height:6px;border-radius:99px;background:#232a3c;overflow:hidden;margin-bottom:10px}
                .g2-pwd .meter i{display:block;height:100%;width:0;background:#f87171;transition:.3s}
                .g2-pwd ul{list-style:none;margin:0 0 14px;padding:0;display:grid;gap:4px;font-size:.74rem;color:#94a3b8}
                .g2-pwd ul li::before{content:"¹3  ";color:#34d399}
                .g2-pwd .cta{width:100%;padding:12px;border:0;border-radius:11px;background:#ff6b1a;color:#fff;font-weight:800;cursor:pointer}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_login_split_brand",
            name = "Login Split con Panel de Marca",
            category = LibraryCategory.LOGIN.name,
            description = "Mitad con mensaje de marca y mitad con formulario, para productos SaaS.",
            variantTag = "Split SaaS",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-lsplit"><aside><strong>Taller</strong><p>Diseña, valida y publica sin salir del navegador.</p><span>+2.400 equipos</span></aside><form onsubmit="event.preventDefault()"><h3>Entrar</h3><label>Correo<input type="email" placeholder="tu@empresa.com" /></label><label>Contraseña<input type="password" placeholder="••••••••" /></label><button>Iniciar sesión</button><small>¿No tienes cuenta? <a href="#" onclick="return false">Regístrate</a></small></form></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-lsplit{display:grid;grid-template-columns:1fr 1fr;max-width:560px;margin:18px auto;border-radius:18px;overflow:hidden;border:1px solid #262c40;font-family:system-ui,sans-serif}
                @media (max-width:520px){.g2-lsplit{grid-template-columns:1fr}}
                .g2-lsplit aside{padding:22px 18px;background:linear-gradient(150deg,#3b1e6b,#5b21b6 55%,#1e3a8a);color:#fff;display:grid;align-content:center;gap:8px}
                .g2-lsplit aside strong{font-size:1.1rem;letter-spacing:-.02em}
                .g2-lsplit aside p{margin:0;font-size:.82rem;line-height:1.5;opacity:.9}
                .g2-lsplit aside span{font-size:.68rem;font-family:ui-monospace,monospace;opacity:.75;margin-top:6px}
                .g2-lsplit form{padding:22px 18px;background:#141724;display:grid;gap:11px;align-content:center}
                .g2-lsplit h3{margin:0 0 2px;font-size:1rem;color:#f8fafc}
                .g2-lsplit label{display:grid;gap:4px;font-size:.7rem;font-weight:700;color:#94a3b8}
                .g2-lsplit input{padding:10px 11px;border-radius:9px;border:1.5px solid #2b3346;background:#0c0f18;color:#f8fafc;font-size:.84rem}
                .g2-lsplit input:focus{outline:none;border-color:#ff6b1a}
                .g2-lsplit button{padding:11px;border:0;border-radius:10px;background:#ff6b1a;color:#fff;font-weight:800;font-size:.82rem;cursor:pointer}
                .g2-lsplit small{font-size:.7rem;color:#64748b;text-align:center}
                .g2-lsplit a{color:#38bdf8;text-decoration:none}
            """.trimIndent()
        )

    )

    val buttonDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g2_btn_shimmer",
            name = "Botón con Brillo Deslizante",
            category = LibraryCategory.BUTTONS.name,
            description = "CTA con destello diagonal que recorre el botón para captar la mirada.",
            variantTag = "Shimmer",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-shim-wrap"><button class="g2-shim">Reservar mi plaza<em></em></button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-shim-wrap{padding:18px 20px}
                .g2-shim{position:relative;overflow:hidden;border:0;cursor:pointer;padding:14px 26px;border-radius:12px;font-weight:800;font-size:.92rem;color:#1e0b00;
                background:linear-gradient(135deg,#ff9e3d,#ff6b1a);box-shadow:0 10px 24px -10px rgba(255,107,26,.9)}
                .g2-shim em{position:absolute;top:0;left:-60%;width:45%;height:100%;transform:skewX(-22deg);
                background:linear-gradient(90deg,transparent,rgba(255,255,255,.65),transparent);animation:g2shim 2.6s infinite}
                @keyframes g2shim{0%{left:-60%}55%,100%{left:120%}}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_btn_hold_confirm",
            name = "Botón Mantener para Confirmar",
            category = LibraryCategory.BUTTONS.name,
            description = "Acción crítica que requiere mantener pulsado con barra de progreso.",
            variantTag = "Hold",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <button class="g2-hold" onpointerdown="this.classList.add('go')" onpointerup="this.classList.remove('go')" onpointerleave="this.classList.remove('go')"><span>Mantén para enviar</span><i></i></button>
            """.trimIndent(),
            cssSnippet = """
                .g2-hold{position:relative;margin:18px 20px;overflow:hidden;border:1px solid #f87171;background:rgba(248,113,113,.08);color:#fca5a5;
                padding:13px 24px;border-radius:12px;font-weight:800;font-size:.86rem;cursor:pointer}
                .g2-hold i{position:absolute;inset:0;width:0;background:rgba(248,113,113,.35);transition:width .05s linear}
                .g2-hold.go i{width:100%;transition:width 1.2s linear}
                .g2-hold span{position:relative}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_btn_morph_success",
            name = "Botón que se Transforma en Check",
            category = LibraryCategory.BUTTONS.name,
            description = "Al pulsar, el botón se encoge y confirma el éxito de la acción.",
            variantTag = "Morph",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-morph-wrap"><button class="g2-morph" onclick="this.classList.toggle('done');this.querySelector('span').textContent=this.classList.contains('done')?'Listo':'Guardar cambios'"><span>Guardar cambios</span></button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-morph-wrap{padding:18px 20px}
                .g2-morph{border:0;cursor:pointer;background:#34d399;color:#04231a;font-weight:800;font-size:.88rem;padding:13px 24px;border-radius:12px;
                transition:all .35s cubic-bezier(.2,.8,.2,1)}
                .g2-morph.done{border-radius:50%;width:52px;height:52px;padding:0;font-size:.72rem;background:#0f7a5a;color:#d1fae5}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_btn_counter",
            name = "Botón Contador con Límite",
            category = LibraryCategory.BUTTONS.name,
            description = "Botón de reserva que incrementa un contador y muestra plazas restantes.",
            variantTag = "Counter",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-count"><button onclick="const c=this.querySelector('b');const n=Math.max(0,+c.textContent-1);c.textContent=n;if(!n){this.disabled=true;this.querySelector('span').textContent='Agotado'}"><span>Reservar plaza</span> <b>12</b></button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-count{padding:18px 20px}
                .g2-count button{display:inline-flex;align-items:center;gap:10px;border:1px solid #38bdf8;background:rgba(56,189,248,.12);color:#7dd3fc;
                padding:12px 18px;border-radius:999px;font-weight:800;font-size:.85rem;cursor:pointer}
                .g2-count b{background:#38bdf8;color:#042233;border-radius:999px;padding:1px 9px;font-size:.8rem}
                .g2-count button:disabled{opacity:.45;cursor:not-allowed;border-color:#475569;color:#94a3b8}
                .g2-count button:disabled b{background:#475569;color:#0f172a}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_btn_copy_code",
            name = "Botón Copiar Snippet",
            category = LibraryCategory.BUTTONS.name,
            description = "Acción de copiar un bloque de código con confirmación inmediata.",
            variantTag = "Copy",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-copy"><code>npm i tallerui-ui</code><button onclick="const self=this;const t=self.textContent;self.textContent='Copiado';self.classList.add('ok');setTimeout(()=>{self.textContent=t;self.classList.remove('ok')},1400)">Copiar</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-copy{display:flex;align-items:center;gap:10px;justify-content:space-between;margin:16px;padding:10px 12px;border-radius:12px;
                background:#0f1219;border:1px solid #2a3147;max-width:420px}
                .g2-copy code{font-family:ui-monospace,monospace;font-size:.8rem;color:#a7f3d0}
                .g2-copy button{border:1px solid #374151;background:#161a26;color:#cbd5e1;border-radius:9px;padding:8px 13px;font-size:.76rem;font-weight:800;cursor:pointer}
                .g2-copy button.ok{background:#34d399;border-color:#34d399;color:#04231a}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_btn_follow_toggle",
            name = "Botón Seguir con Estado",
            category = LibraryCategory.BUTTONS.name,
            description = "Toggle de seguir / siguiendo con cambio de estilo completo.",
            variantTag = "Follow",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-follow"><button onclick="const on=this.classList.toggle('on');this.textContent=on?'Siguiendo':'Seguir'">Seguir</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-follow{padding:18px 20px}
                .g2-follow button{border:1px solid #ff6b1a;background:#ff6b1a;color:#fff;font-weight:800;font-size:.84rem;padding:11px 22px;border-radius:999px;cursor:pointer;transition:.2s;min-width:110px}
                .g2-follow button.on{background:transparent;color:#ff9e3d}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_btn_stack_apk",
            name = "Grupo de Botones Apilados APK",
            category = LibraryCategory.BUTTONS.name,
            description = "Pila de acciones primaria, secundaria y destructiva, estilo hoja móvil.",
            variantTag = "Stack APK",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-stack"><button class="pri">Guardar cambios</button><button class="sec">Vista previa</button><button class="dan">Eliminar proyecto</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-stack{display:grid;gap:9px;padding:18px;max-width:340px;margin:0 auto;font-family:system-ui,sans-serif}
                .g2-stack button{padding:13px;border-radius:12px;font-size:.86rem;font-weight:800;cursor:pointer;border:1px solid transparent}
                .g2-stack .pri{background:#ff6b1a;color:#fff}
                .g2-stack .sec{background:#1b2030;border-color:#2f374a;color:#e2e8f0}
                .g2-stack .dan{background:transparent;border-color:rgba(248,113,113,.45);color:#fca5a5}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_btn_icon_rail",
            name = "Rail de Acciones con Iconos",
            category = LibraryCategory.BUTTONS.name,
            description = "Fila de botones rectangulares con icono y etiqueta para acciones secundarias.",
            variantTag = "Icon Rail",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-rail"><button title="Compartir"><span>&#8599;</span><small>Compartir</small></button><button title="Descargar"><span>&#8595;</span><small>Descargar</small></button><button title="Duplicar"><span>&#10697;</span><small>Duplicar</small></button><button title="Archivar"><span>&#9636;</span><small>Archivar</small></button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-rail{display:flex;gap:10px;padding:18px 20px;flex-wrap:wrap}
                .g2-rail button{display:grid;place-items:center;gap:3px;width:74px;padding:10px 4px;border-radius:14px;border:1px solid #2a3147;background:#141724;
                color:#e2e8f0;font-size:1.05rem;cursor:pointer;transition:.18s}
                .g2-rail button:hover{border-color:#38bdf8;background:rgba(56,189,248,.1);transform:translateY(-2px)}
                .g2-rail small{font-size:.66rem;color:#94a3b8;font-weight:700}
                .g2-rail button:hover small{color:#7dd3fc}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_btn_pricing_cta_pair",
            name = "Par de CTA Comparativo",
            category = LibraryCategory.BUTTONS.name,
            description = "Dos botones lado a lado: plan gratis vs plan de pago con etiqueta de descuento.",
            variantTag = "CTA Pair",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-pair"><button class="free">Empezar gratis</button><button class="pro">Ir a Pro <em>-20%</em></button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-pair{display:flex;gap:10px;padding:18px 20px;flex-wrap:wrap}
                .g2-pair button{flex:1;min-width:150px;padding:13px;border-radius:12px;font-weight:800;font-size:.86rem;cursor:pointer;border:1px solid transparent}
                .g2-pair .free{background:#1b2030;border-color:#2f374a;color:#e2e8f0}
                .g2-pair .pro{background:linear-gradient(135deg,#ff9e3d,#ff6b1a);color:#fff;position:relative}
                .g2-pair em{position:absolute;top:-9px;right:10px;font-style:normal;font-size:.62rem;background:#0f172a;border:1px solid #ff9e3d;
                color:#ff9e3d;border-radius:999px;padding:2px 7px;font-weight:800}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_btn_slide_danger",
            name = "Botón Destructivo con Deslizar",
            category = LibraryCategory.BUTTONS.name,
            description = "Eliminar deslizando el pulgar sobre una pista, típico de apps nativas.",
            variantTag = "Slide",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-slide"><button onclick="const k=this.querySelector('i');k.style.left=k.style.left==='calc(100% - 44px)'?'3px':'calc(100% - 44px)';this.querySelector('span').textContent=k.style.left==='3px'?'Desliza para eliminar':'Suelta para confirmar'"><span>Desliza para eliminar</span><i style="left:calc(100% - 44px)">&#128465;</i></button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-slide{padding:18px 20px}
                .g2-slide button{position:relative;width:100%;max-width:340px;height:50px;border-radius:14px;border:1px solid rgba(248,113,113,.4);
                background:rgba(248,113,113,.12);color:#fca5a5;font-weight:800;font-size:.8rem;cursor:pointer;overflow:hidden}
                .g2-slide i{position:absolute;top:3px;width:44px;height:44px;border-radius:11px;background:#f87171;color:#2a0707;display:grid;place-items:center;
                font-style:normal;transition:left .35s cubic-bezier(.2,.8,.2,1)}
                .g2-slide span{position:relative}
            """.trimIndent()
        )

    )

    val bottomBarDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g2_bbar_icon_labels",
            name = "Barra Inferior con Iconos y Etiqueta",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Navegación móvil de cinco destinos con icono y texto, activo resaltado.",
            variantTag = "5 Tabs",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <nav class="g2-bbar5"><button class="on"><span>&#8962;</span><small>Inicio</small></button><button><span>&#128269;</span><small>Buscar</small></button><button><span>&#43;</span><small>Crear</small></button><button><span>&#128276;</span><small>Alertas</small></button><button><span>&#128100;</span><small>Perfil</small></button></nav>
            """.trimIndent(),
            cssSnippet = """
                .g2-bbar5{display:grid;grid-template-columns:repeat(5,1fr);gap:2px;background:#0f121c;border-top:1px solid #232a3c;
                border-radius:16px;padding:8px 6px;font-family:system-ui,sans-serif}
                .g2-bbar5 button{display:grid;place-items:center;gap:2px;background:transparent;border:0;color:#7c8698;font-size:1.05rem;cursor:pointer;padding:5px 0;border-radius:10px}
                .g2-bbar5 button small{font-size:.62rem;font-weight:700}
                .g2-bbar5 button.on{color:#ff9e3d;background:rgba(255,158,61,.12)}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_bbar_minimal_dots",
            name = "Barra Mínima de Puntos",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Indicador de páginas con puntos y flechas para carruseles de onboarding.",
            variantTag = "Dots",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-dots"><button>&#8249;</button><div class="d"><i class="on"></i><i></i><i></i><i></i></div><button>&#8250;</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-dots{display:flex;align-items:center;justify-content:space-between;gap:12px;padding:12px 16px;border-radius:999px;background:#11141f;border:1px solid #242a3d;max-width:300px;margin:16px auto}
                .g2-dots button{width:32px;height:32px;border-radius:50%;border:1px solid #2f374a;background:#171b28;color:#cbd5e1;cursor:pointer;font-size:1rem}
                .g2-dots .d{display:flex;gap:7px}
                .g2-dots i{width:8px;height:8px;border-radius:50%;background:#374151;transition:.2s}
                .g2-dots i.on{background:#38bdf8;width:22px;border-radius:99px}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_bbar_sticky_cart",
            name = "Barra Fija de Carrito con Total",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Barra inferior de compra con total, cantidad de artículos y botón de pago.",
            variantTag = "Cart Bar",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-cartbar"><div><small>3 artículos</small><strong>${'$'}128.00</strong></div><button>Ir a pagar &#8594;</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-cartbar{display:flex;align-items:center;justify-content:space-between;gap:14px;padding:12px 16px;border-radius:16px;
                background:#141724;border:1px solid #2a3147;box-shadow:0 -8px 24px -16px #000;font-family:system-ui,sans-serif}
                .g2-cartbar small{display:block;font-size:.68rem;color:#94a3b8}
                .g2-cartbar strong{font-size:1.15rem;color:#f8fafc;letter-spacing:-.02em}
                .g2-cartbar button{border:0;border-radius:12px;padding:12px 20px;background:#34d399;color:#04231a;font-weight:900;font-size:.84rem;cursor:pointer}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_bbar_media_player",
            name = "Mini Reproductor Persistente",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Barra flotante de audio con carátula, progreso y controles.",
            variantTag = "Media",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-media"><div class="art">&#9835;</div><div class="info"><strong>Neon Drive</strong><small>Taller FM</small><div class="prog"><i style="width:38%"></i></div></div><div class="ctr"><button>&#9198;</button><button class="pl">&#9654;</button><button>&#9197;</button></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-media{display:flex;align-items:center;gap:11px;padding:10px 12px;border-radius:14px;background:rgba(20,23,36,.96);
                -webkit-backdrop-filter:blur(12px);backdrop-filter:blur(12px);border:1px solid #2a3147;font-family:system-ui,sans-serif;max-width:420px;margin:16px auto}
                .g2-media .art{width:40px;height:40px;border-radius:9px;background:linear-gradient(135deg,#7c3aed,#38bdf8);display:grid;place-items:center;color:#fff;font-size:1.1rem;flex:0 0 auto}
                .g2-media .info{flex:1;min-width:0}
                .g2-media strong{display:block;font-size:.8rem;color:#f8fafc;white-space:nowrap;overflow:hidden;text-overflow:ellipsis}
                .g2-media small{font-size:.66rem;color:#94a3b8}
                .g2-media .prog{height:3px;border-radius:99px;background:#2f374a;margin-top:5px}
                .g2-media .prog i{display:block;height:100%;border-radius:99px;background:#38bdf8}
                .g2-media .ctr{display:flex;gap:3px;align-items:center}
                .g2-media .ctr button{background:transparent;border:0;color:#cbd5e1;cursor:pointer;font-size:.7rem;padding:3px}
                .g2-media .pl{background:#ff6b1a;color:#fff;width:26px;height:26px;border-radius:50%;font-size:.6rem}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_bbar_swipe_hint",
            name = "Barra con Pista de Deslizar",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Pie de pantalla con indicador de gesto y texto de ayuda contextual.",
            variantTag = "Swipe",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-swipe"><span class="grab"></span><p>Desliza hacia arriba para ver detalles</p></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-swipe{padding:12px 0 16px;text-align:center;font-family:system-ui,sans-serif;border-top:1px solid #232a3c;background:#0f121c;border-radius:16px}
                .g2-swipe .grab{display:block;width:42px;height:4px;border-radius:99px;background:#3f4757;margin:0 auto 8px}
                .g2-swipe p{margin:0;font-size:.72rem;color:#7c8698}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_bbar_breadcrumb_mobile",
            name = "Migas de Pan Móviles",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Ruta de navegación compacta con botón atrás para pantallas internas APK.",
            variantTag = "Migas",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-crumb"><button>&#8592;</button><p><span>Proyectos</span> / <span>Landing</span> / <b>Editor</b></p><button>&#8942;</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-crumb{display:flex;align-items:center;gap:8px;padding:10px 12px;background:#11141f;border:1px solid #242a3d;border-radius:12px;font-family:system-ui,sans-serif}
                .g2-crumb button{width:30px;height:30px;border-radius:9px;border:1px solid #2f374a;background:#171b28;color:#cbd5e1;cursor:pointer;flex:0 0 auto}
                .g2-crumb p{flex:1;margin:0;font-size:.74rem;color:#94a3b8;white-space:nowrap;overflow:hidden;text-overflow:ellipsis}
                .g2-crumb b{color:#f8fafc}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_bbar_chat_input",
            name = "Barra de Entrada de Chat",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Campo de mensaje con adjuntar, emoji y enviar, para apps de mensajería.",
            variantTag = "Chat Input",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-chatbar"><button>&#65291;</button><input placeholder="Escribe un mensaje..." /><button>&#128522;</button><button class="send" onclick="this.classList.toggle('hit')">&#10148;</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-chatbar{display:flex;align-items:center;gap:6px;padding:8px 10px;border-radius:999px;background:#11141f;border:1px solid #242a3d;font-family:system-ui,sans-serif;max-width:420px;margin:16px auto}
                .g2-chatbar input{flex:1;border:0;background:transparent;color:#f8fafc;font-size:.85rem;padding:8px 4px;outline:none;min-width:0}
                .g2-chatbar input::placeholder{color:#64748b}
                .g2-chatbar button{width:32px;height:32px;border-radius:50%;border:0;background:transparent;color:#94a3b8;font-size:.95rem;cursor:pointer;flex:0 0 auto}
                .g2-chatbar .send{background:#38bdf8;color:#042233;transition:.2s}
                .g2-chatbar .send.hit{transform:scale(1.15);background:#34d399}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_bbar_safe_area",
            name = "Barra con Área Segura APK",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Navegación inferior que respeta el gesto del sistema mostrando la barra de inicio.",
            variantTag = "Safe Area",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-safe"><div class="nav"><button class="on"><span>&#9635;</span><small>Panel</small></button><button><span>&#9776;</span><small>Listas</small></button><button><span>&#9881;</span><small>Ajustes</small></button></div><div class="home"></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-safe{background:#0f121c;border-top:1px solid #232a3c;border-radius:16px;overflow:hidden;font-family:system-ui,sans-serif}
                .g2-safe .nav{display:grid;grid-template-columns:repeat(3,1fr);padding:8px 6px}
                .g2-safe button{display:grid;place-items:center;gap:2px;background:transparent;border:0;color:#7c8698;cursor:pointer;font-size:1rem;padding:4px}
                .g2-safe button small{font-size:.62rem;font-weight:700}
                .g2-safe button.on{color:#38bdf8}
                .g2-safe .home{height:18px;display:grid;place-items:center}
                .g2-safe .home::after{content:"";width:100px;height:4px;border-radius:99px;background:#3f4757}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_bbar_filter_footer",
            name = "Pie con Chips de Filtro",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Banda inferior con filtros rápidos aplicables a una lista de resultados.",
            variantTag = "Filter Bar",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-ffoot"><div class="chips"><button class="on">Todo</button><button>Cerca</button><button>Abierto</button><button>4.5&#9733;</button></div><button class="apply">Aplicar</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-ffoot{display:flex;align-items:center;gap:8px;padding:10px 12px;border-radius:14px;background:#141724;border:1px solid #2a3147;font-family:system-ui,sans-serif}
                .g2-ffoot .chips{display:flex;gap:6px;overflow:auto;flex:1;scrollbar-width:none}
                .g2-ffoot .chips::-webkit-scrollbar{display:none}
                .g2-ffoot .chips button{border:1px solid #2f374a;background:#171b28;color:#cbd5e1;border-radius:999px;padding:6px 11px;font-size:.72rem;font-weight:700;white-space:nowrap;cursor:pointer}
                .g2-ffoot .chips button.on{background:rgba(255,158,61,.16);border-color:rgba(255,158,61,.5);color:#ff9e3d}
                .g2-ffoot .apply{border:0;border-radius:10px;padding:9px 14px;background:#ff6b1a;color:#fff;font-weight:800;font-size:.74rem;cursor:pointer;flex:0 0 auto}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_bbar_progress_upload",
            name = "Barra de Subida en Curso",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Estado de subida de archivo con progreso, velocidad y botón de cancelar.",
            variantTag = "Upload",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-up"><div class="ico">&#8593;</div><div class="body"><strong>hero-backup.zip</strong><small>4.2 MB · 68% · 1.8 MB/s</small><div class="bar"><i style="width:68%"></i></div></div><button title="Cancelar">&#10005;</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-up{display:flex;align-items:center;gap:10px;padding:11px 12px;border-radius:14px;background:#11141f;border:1px solid #242a3d;font-family:system-ui,sans-serif;max-width:420px;margin:16px auto}
                .g2-up .ico{width:34px;height:34px;border-radius:10px;background:rgba(56,189,248,.14);color:#38bdf8;display:grid;place-items:center;flex:0 0 auto}
                .g2-up .body{flex:1;min-width:0}
                .g2-up strong{display:block;font-size:.78rem;color:#f8fafc;white-space:nowrap;overflow:hidden;text-overflow:ellipsis}
                .g2-up small{font-size:.66rem;color:#94a3b8}
                .g2-up .bar{height:4px;border-radius:99px;background:#2f374a;margin-top:6px;overflow:hidden}
                .g2-up .bar i{display:block;height:100%;background:linear-gradient(90deg,#38bdf8,#34d399)}
                .g2-up button{background:transparent;border:0;color:#94a3b8;cursor:pointer;font-size:.9rem;flex:0 0 auto}
            """.trimIndent()
        )

    )

    val avatarDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g2_avatar_group_count",
            name = "Grupo de Avatares con Contador",
            category = LibraryCategory.AVATARS.name,
            description = "Pila de avatares superpuestos con contador +N para equipos y listas.",
            variantTag = "Group",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-avgroup"><div class="pile"><span style="--c:#ff6b1a">EV</span><span style="--c:#38bdf8">DK</span><span style="--c:#7c3aed">MR</span><span class="more">+8</span></div><small>12 miembros activos</small></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-avgroup{display:flex;align-items:center;gap:12px;padding:16px 20px;flex-wrap:wrap}
                .g2-avgroup .pile{display:flex}
                .g2-avgroup .pile span{width:38px;height:38px;border-radius:50%;display:grid;place-items:center;font-size:.74rem;font-weight:800;color:#fff;
                background:var(--c);border:2px solid #0c0d11;margin-left:-10px}
                .g2-avgroup .pile span:first-child{margin-left:0}
                .g2-avgroup .more{background:#2a3040;color:#cbd5e1;font-size:.7rem}
                .g2-avgroup small{font-size:.78rem;color:#94a3b8}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_avatar_progress_ring",
            name = "Avatar con Anillo de Progreso",
            category = LibraryCategory.AVATARS.name,
            description = "Perfil rodeado por un anillo que indica el porcentaje de perfil completado.",
            variantTag = "Progress",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-avring"><div class="ring"><div class="ph">MR</div></div><div><strong>Marco Ruiz</strong><small>Perfil 72% completo</small></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-avring{display:flex;align-items:center;gap:13px;padding:16px 20px}
                .g2-avring .ring{width:58px;height:58px;border-radius:50%;display:grid;place-items:center;
                background:conic-gradient(#34d399 0 72%,#232a3c 72% 100%)}
                .g2-avring .ph{width:48px;height:48px;border-radius:50%;background:#1b2030;color:#e2e8f0;display:grid;place-items:center;font-weight:800;font-size:.86rem}
                .g2-avring strong{display:block;font-size:.9rem;color:#f8fafc}
                .g2-avring small{font-size:.74rem;color:#94a3b8}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_avatar_upload_placeholder",
            name = "Avatar Editable con Cámara",
            category = LibraryCategory.AVATARS.name,
            description = "Marcador circular para subir foto de perfil con icono de cámara.",
            variantTag = "Upload",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-avup"><label><input type="file" accept="image/*" hidden /><span class="cam">&#128247;</span><em>Subir foto</em></label><p>JPG o PNG · máx 2 MB</p></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-avup{text-align:center;padding:18px;font-family:system-ui,sans-serif}
                .g2-avup label{position:relative;display:grid;place-items:center;width:96px;height:96px;margin:0 auto 8px;border-radius:50%;
                border:2px dashed #3f4757;background:#11141f;cursor:pointer;overflow:hidden}
                .g2-avup label:hover{border-color:#38bdf8;background:rgba(56,189,248,.08)}
                .g2-avup .cam{font-size:1.3rem}
                .g2-avup em{font-size:.62rem;color:#94a3b8;font-style:normal;margin-top:2px}
                .g2-avup p{margin:0;font-size:.68rem;color:#64748b}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_avatar_name_badge",
            name = "Avatar con Rol y Estado",
            category = LibraryCategory.AVATARS.name,
            description = "Tarjeta compacta de usuario con rol, punto de disponibilidad y acción.",
            variantTag = "Rol",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-avrole"><div class="av">LV</div><div class="txt"><strong>Lucía Vargas<em class="dot"></em></strong><small>Diseñadora UI · disponible</small></div><button>Mensaje</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-avrole{display:flex;align-items:center;gap:11px;padding:12px;border-radius:14px;background:#141724;border:1px solid #242a3d;max-width:380px}
                .g2-avrole .av{width:42px;height:42px;border-radius:14px;background:linear-gradient(135deg,#f472b6,#7c3aed);color:#fff;display:grid;place-items:center;font-weight:800;font-size:.82rem;flex:0 0 auto}
                .g2-avrole .txt{flex:1;min-width:0}
                .g2-avrole strong{display:flex;align-items:center;gap:6px;font-size:.85rem;color:#f8fafc}
                .g2-avrole .dot{width:7px;height:7px;border-radius:50%;background:#34d399;box-shadow:0 0 0 3px rgba(52,211,153,.2)}
                .g2-avrole small{font-size:.72rem;color:#94a3b8}
                .g2-avrole button{border:1px solid #2f374a;background:#171b28;color:#cbd5e1;border-radius:9px;padding:7px 11px;font-size:.72rem;font-weight:700;cursor:pointer;flex:0 0 auto}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_avatar_initials_gradient",
            name = "Iniciales con Degradado",
            category = LibraryCategory.AVATARS.name,
            description = "Avatares sin foto generados desde las iniciales, en cuatro tamaños.",
            variantTag = "Initials",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-avinit"><div class="a1">AB</div><div class="a2">CD</div><div class="a3">EF</div><div class="a4">GH</div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-avinit{display:flex;gap:12px;padding:18px 20px;align-items:center;flex-wrap:wrap}
                .g2-avinit div{border-radius:50%;display:grid;place-items:center;color:#fff;font-weight:900;letter-spacing:.02em}
                .g2-avinit .a1{width:52px;height:52px;font-size:.95rem;background:linear-gradient(135deg,#ff9e3d,#ff6b1a)}
                .g2-avinit .a2{width:44px;height:44px;font-size:.85rem;background:linear-gradient(135deg,#38bdf8,#0ea5e9)}
                .g2-avinit .a3{width:38px;height:38px;font-size:.75rem;background:linear-gradient(135deg,#a78bfa,#7c3aed)}
                .g2-avinit .a4{width:32px;height:32px;font-size:.66rem;background:linear-gradient(135deg,#34d399,#059669)}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_avatar_square_tile",
            name = "Avatar Cuadrado Tipo App",
            category = LibraryCategory.AVATARS.name,
            description = "Icono cuadrado redondeado con insignia de notificación, estilo launcher.",
            variantTag = "Tile",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-avtile"><div class="tile">FG<span class="badge">3</span></div><small>Taller</small></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-avtile{display:inline-grid;place-items:center;gap:6px;padding:16px 20px;font-family:system-ui,sans-serif}
                .g2-avtile .tile{position:relative;width:58px;height:58px;border-radius:18px;display:grid;place-items:center;font-weight:900;color:#1e0b00;
                background:linear-gradient(135deg,#ff9e3d,#ff6b1a);box-shadow:0 10px 22px -12px rgba(255,107,26,.9)}
                .g2-avtile .badge{position:absolute;top:-5px;right:-5px;min-width:19px;height:19px;border-radius:999px;background:#f43f5e;color:#fff;
                font-size:.62rem;display:grid;place-items:center;border:2px solid #0c0d11;font-weight:800}
                .g2-avtile small{font-size:.72rem;color:#94a3b8}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_avatar_testimonial_pair",
            name = "Par Autor + Empresa",
            category = LibraryCategory.AVATARS.name,
            description = "Firma visual para testimonios: avatar, nombre, cargo y logo de la empresa.",
            variantTag = "Testimonio",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-avtest"><div class="av">JS</div><div><strong>Javier Soto</strong><small>CTO · Nimbus Labs</small></div><span class="logo">&#9672;</span></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-avtest{display:flex;align-items:center;gap:11px;padding:14px 18px;border-radius:999px;background:#141724;border:1px solid #242a3d;max-width:380px}
                .g2-avtest .av{width:40px;height:40px;border-radius:50%;background:#38bdf8;color:#042233;display:grid;place-items:center;font-weight:900;font-size:.8rem;flex:0 0 auto}
                .g2-avtest strong{display:block;font-size:.84rem;color:#f8fafc}
                .g2-avtest small{font-size:.72rem;color:#94a3b8}
                .g2-avtest .logo{margin-left:auto;font-size:1.2rem;color:#ff8c5a}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_avatar_live_badge",
            name = "Avatar con Insignia EN VIVO",
            category = LibraryCategory.AVATARS.name,
            description = "Miniatura de streamer con etiqueta LIVE pulsante y contador de espectadores.",
            variantTag = "Live",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-avlive"><div class="av">&#127909;<span class="live">LIVE</span></div><div><strong>Diseño en directo</strong><small>248 viendo ahora</small></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-avlive{display:flex;align-items:center;gap:11px;padding:14px 18px}
                .g2-avlive .av{position:relative;width:56px;height:56px;border-radius:16px;background:linear-gradient(135deg,#312e81,#7c3aed);
                display:grid;place-items:center;font-size:1.3rem;border:2px solid #f43f5e;flex:0 0 auto}
                .g2-avlive .live{position:absolute;bottom:-7px;left:50%;transform:translateX(-50%);background:#f43f5e;color:#fff;font-size:.55rem;
                font-weight:900;padding:2px 6px;border-radius:999px;letter-spacing:.06em;animation:g2pulse 1.6s infinite}
                @keyframes g2pulse{50%{opacity:.55}}
                .g2-avlive strong{display:block;font-size:.85rem;color:#f8fafc}
                .g2-avlive small{font-size:.72rem;color:#94a3b8}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_avatar_stack_nav",
            name = "Avatares en Barra de Navegación",
            category = LibraryCategory.AVATARS.name,
            description = "Selector de perfiles dentro de una barra superior, para cuentas múltiples.",
            variantTag = "Cuentas",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-navstack"><span class="active">EV</span><span>DK</span><span>+</span></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-navstack{display:inline-flex;gap:6px;padding:8px 10px;border-radius:999px;background:#11141f;border:1px solid #242a3d}
                .g2-navstack span{width:30px;height:30px;border-radius:50%;background:#1f2534;color:#cbd5e1;display:grid;place-items:center;font-size:.66rem;font-weight:800;cursor:pointer}
                .g2-navstack span.active{background:linear-gradient(135deg,#ff9e3d,#ff6b1a);color:#fff;box-shadow:0 0 0 2px rgba(255,107,26,.35)}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_avatar_org_department",
            name = "Avatar de Equipo con Departamento",
            category = LibraryCategory.AVATARS.name,
            description = "Tarjeta de miembro con departamento, ubicación y estado de conexión.",
            variantTag = "Org",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-org"><div class="av">&#127912;</div><div class="i"><strong>Equipo Producto</strong><small>Diseño · Miami · conectado</small></div><span class="st"></span></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-org{display:flex;align-items:center;gap:11px;padding:13px;border-radius:14px;background:#141724;border:1px solid #242a3d;max-width:390px}
                .g2-org .av{width:44px;height:44px;border-radius:12px;background:rgba(192,132,252,.16);display:grid;place-items:center;font-size:1.1rem;flex:0 0 auto}
                .g2-org .i{flex:1;min-width:0}
                .g2-org strong{display:block;font-size:.85rem;color:#f8fafc}
                .g2-org small{font-size:.72rem;color:#94a3b8}
                .g2-org .st{width:9px;height:9px;border-radius:50%;background:#34d399;box-shadow:0 0 0 4px rgba(52,211,153,.16);flex:0 0 auto}
            """.trimIndent()
        )

    )

    val cardDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g2_card_image_overlay",
            name = "Tarjeta con Imagen y Overlay",
            category = LibraryCategory.CARDS.name,
            description = "Tarjeta editorial con imagen de fondo, degradado y texto sobrepuesto.",
            variantTag = "Overlay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="g2-cover"><div class="ph"></div><div class="txt"><span class="tag">Diseño</span><h3>Cómo elevar un dashboard con jerarquía visual</h3><p>5 min de lectura · hoy</p></div></article>
            """.trimIndent(),
            cssSnippet = """
                .g2-cover{position:relative;max-width:380px;margin:16px;border-radius:18px;overflow:hidden;border:1px solid #2a3147}
                .g2-cover .ph{height:150px;background:linear-gradient(135deg,#312e81,#7c3aed 45%,#ff6b1a)}
                .g2-cover .txt{position:absolute;inset:auto 0 0 0;padding:16px;background:linear-gradient(0deg,rgba(8,9,13,.96),rgba(8,9,13,.55) 60%,transparent)}
                .g2-cover .tag{display:inline-block;font-size:.64rem;font-weight:800;letter-spacing:.08em;text-transform:uppercase;color:#1e0b00;background:#ff9e3d;padding:3px 8px;border-radius:6px;margin-bottom:7px}
                .g2-cover h3{margin:0 0 5px;font-size:1rem;line-height:1.3;color:#fff}
                .g2-cover p{margin:0;font-size:.72rem;color:#cbd5e1}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_card_stats_row",
            name = "Tarjeta Métrica con Sparkline",
            category = LibraryCategory.CARDS.name,
            description = "Mini KPI con tendencia en SVG y variación porcentual destacada.",
            variantTag = "Stats",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="g2-statc"><header><small>Ingresos</small><span class="up">+12.4%</span></header><strong>${'$'}18,240</strong><svg viewBox="0 0 100 28" preserveAspectRatio="none"><polyline points="0,22 15,18 30,20 45,12 60,14 75,7 100,3" fill="none" stroke="#34d399" stroke-width="2.2"/></svg><footer>vs. mes anterior</footer></article>
            """.trimIndent(),
            cssSnippet = """
                .g2-statc{max-width:250px;margin:16px;padding:15px;border-radius:16px;background:#141724;border:1px solid #242a3d;font-family:system-ui,sans-serif}
                .g2-statc header{display:flex;align-items:center;justify-content:space-between;margin-bottom:4px}
                .g2-statc small{font-size:.74rem;color:#94a3b8}
                .g2-statc .up{font-size:.68rem;font-weight:800;color:#34d399;background:rgba(52,211,153,.14);padding:2px 7px;border-radius:999px}
                .g2-statc strong{display:block;font-size:1.55rem;color:#f8fafc;letter-spacing:-.03em;margin-bottom:6px}
                .g2-statc svg{width:100%;height:28px;display:block;margin-bottom:6px}
                .g2-statc footer{font-size:.66rem;color:#64748b}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_card_selectable",
            name = "Tarjeta Seleccionable con Check",
            category = LibraryCategory.CARDS.name,
            description = "Opción de plan o plantilla con estado seleccionado y borde de acento.",
            variantTag = "Selectable",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-sel"><article class="on"><div class="hd"><h4>Plan Studio</h4><span class="chk">&#10003;</span></div><p>${'$'}29/mes · todo incluido</p><ul><li>Proyectos ilimitados</li><li>Soporte prioritario</li></ul></article><article><div class="hd"><h4>Plan Team</h4><span class="chk"></span></div><p>${'$'}79/mes · hasta 10 seats</p><ul><li>Colaboración</li><li>Roles y permisos</li></ul></article></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-sel{display:grid;gap:10px;padding:16px;max-width:400px}
                .g2-sel article{border:1.5px solid #2a3147;border-radius:14px;padding:14px;cursor:pointer;background:#141724;transition:.18s}
                .g2-sel article:hover{border-color:#3f4757}
                .g2-sel article.on{border-color:#ff6b1a;box-shadow:0 0 0 3px rgba(255,107,26,.14)}
                .g2-sel .hd{display:flex;align-items:center;justify-content:space-between;gap:8px}
                .g2-sel h4{margin:0;font-size:.92rem;color:#f8fafc}
                .g2-sel .chk{width:20px;height:20px;border-radius:50%;border:1.5px solid #3f4757;display:grid;place-items:center;font-size:.7rem;color:transparent}
                .g2-sel article.on .chk{background:#ff6b1a;border-color:#ff6b1a;color:#fff}
                .g2-sel p{margin:4px 0 8px;font-size:.76rem;color:#94a3b8}
                .g2-sel ul{list-style:none;margin:0;padding:0;display:grid;gap:4px;font-size:.74rem;color:#cbd5e1}
                .g2-sel ul li::before{content:"· ";color:#ff9e3d}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_card_horizontal_list",
            name = "Tarjeta Horizontal de Lista",
            category = LibraryCategory.CARDS.name,
            description = "Fila con miniatura a la izquierda y contenido a la derecha, para feeds.",
            variantTag = "Horizontal",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="g2-hcard"><div class="th">&#128230;</div><div class="c"><h4>Nuevo pedido #4821</h4><p>3 productos · pago confirmado</p><span class="badge">Enviado</span></div><span class="arrow">&#8250;</span></article>
            """.trimIndent(),
            cssSnippet = """
                .g2-hcard{display:flex;align-items:center;gap:11px;padding:12px;border-radius:14px;background:#141724;border:1px solid #242a3d;max-width:400px;margin:16px;cursor:pointer;transition:.18s}
                .g2-hcard:hover{border-color:#3f4757;transform:translateX(2px)}
                .g2-hcard .th{width:48px;height:48px;border-radius:12px;background:rgba(56,189,248,.13);display:grid;place-items:center;font-size:1.2rem;flex:0 0 auto}
                .g2-hcard .c{flex:1;min-width:0}
                .g2-hcard h4{margin:0 0 2px;font-size:.86rem;color:#f8fafc}
                .g2-hcard p{margin:0 0 5px;font-size:.72rem;color:#94a3b8}
                .g2-hcard .badge{font-size:.62rem;font-weight:800;color:#34d399;background:rgba(52,211,153,.13);border:1px solid rgba(52,211,153,.3);padding:2px 7px;border-radius:999px}
                .g2-hcard .arrow{color:#64748b;font-size:1.2rem}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_card_flip",
            name = "Tarjeta Giratoria (Flip)",
            category = LibraryCategory.CARDS.name,
            description = "Tarjeta que gira 180 grados al tocar para revelar el reverso con detalles.",
            variantTag = "Flip",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-flip"><div class="inner"><div class="face front"><span>&#10022;</span><h4>¿Qué incluye?</h4><small>Toca para ver</small></div><div class="face back"><h4>Todo incluido</h4><ul><li>120 componentes</li><li>Export web + APK</li><li>Soporte 12 meses</li></ul></div></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-flip{perspective:900px;width:260px;height:170px;margin:16px;cursor:pointer}
                .g2-flip .inner{position:relative;width:100%;height:100%;transition:transform .6s cubic-bezier(.2,.8,.2,1);transform-style:preserve-3d}
                .g2-flip .inner.flipped{transform:rotateY(180deg)}
                .g2-flip .face{position:absolute;inset:0;border-radius:16px;padding:16px;backface-visibility:hidden;display:flex;flex-direction:column;justify-content:center;
                border:1px solid #2a3147;background:#141724}
                .g2-flip .front{text-align:center;gap:4px}
                .g2-flip .front span{font-size:1.4rem;color:#ff9e3d}
                .g2-flip .front h4{margin:0;font-size:.92rem;color:#f8fafc}
                .g2-flip .front small{font-size:.7rem;color:#94a3b8}
                .g2-flip .back{transform:rotateY(180deg);background:linear-gradient(150deg,#1b2030,#141724)}
                .g2-flip .back h4{margin:0 0 7px;font-size:.86rem;color:#ff9e3d}
                .g2-flip .back ul{list-style:none;margin:0;padding:0;display:grid;gap:4px;font-size:.74rem;color:#cbd5e1}
            """.trimIndent(),
            jsSnippet = """
                document.querySelectorAll('.g2-flip .inner').forEach(function(el){el.addEventListener('click',function(){el.classList.toggle('flipped');});});
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_card_gallery_scroll",
            name = "Tarjeta con Carrusel de Fotos",
            category = LibraryCategory.CARDS.name,
            description = "Tarjeta de alojamiento o producto con carrusel horizontal y favorito.",
            variantTag = "Gallery",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="g2-gal"><div class="scroller"><i style="background:linear-gradient(135deg,#0ea5e9,#312e81)"></i><i style="background:linear-gradient(135deg,#f59e0b,#b45309)"></i><i style="background:linear-gradient(135deg,#34d399,#065f46)"></i></div><button class="fav">&#9829;</button><div class="c"><h4>Loft en Brickell</h4><p>&#9733; 4.92 · 128 reseñas</p><strong>${'$'}184 <small>/noche</small></strong></div></article>
            """.trimIndent(),
            cssSnippet = """
                .g2-gal{position:relative;max-width:330px;margin:16px;border-radius:16px;overflow:hidden;background:#141724;border:1px solid #242a3d;font-family:system-ui,sans-serif}
                .g2-gal .scroller{display:flex;overflow-x:auto;scroll-snap-type:x mandatory;scrollbar-width:none}
                .g2-gal .scroller::-webkit-scrollbar{display:none}
                .g2-gal .scroller i{flex:0 0 100%;height:140px;scroll-snap-align:start}
                .g2-gal .fav{position:absolute;top:9px;right:9px;width:30px;height:30px;border-radius:50%;border:0;background:rgba(8,9,13,.6);color:#f87171;cursor:pointer;font-size:.9rem}
                .g2-gal .c{padding:12px}
                .g2-gal h4{margin:0 0 3px;font-size:.88rem;color:#f8fafc}
                .g2-gal p{margin:0 0 6px;font-size:.72rem;color:#94a3b8}
                .g2-gal strong{font-size:.95rem;color:#f8fafc}
                .g2-gal strong small{font-size:.7rem;color:#94a3b8;font-weight:500}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_card_timeline_item",
            name = "Tarjeta de Actividad con Línea",
            category = LibraryCategory.CARDS.name,
            description = "Elemento de historial con punto de conexión vertical, hora y acción.",
            variantTag = "Timeline",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-tl"><div class="rail"><i></i><i></i><i class="now"></i></div><div class="items"><article><strong>Proyecto creado</strong><small>09:12 · por ti</small></article><article><strong>3 componentes añadidos</strong><small>09:20 · automático</small></article><article><strong>Publicado en web</strong><small>10:04 · en curso</small></article></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-tl{display:flex;gap:12px;padding:16px;max-width:380px}
                .g2-tl .rail{display:grid;align-content:start;padding-top:4px}
                .g2-tl .rail i{width:10px;height:10px;border-radius:50%;background:#3f4757;position:relative;margin-bottom:34px}
                .g2-tl .rail i::after{content:"";position:absolute;top:10px;left:4px;width:2px;height:34px;background:#2a3147}
                .g2-tl .rail i:last-child::after{display:none}
                .g2-tl .rail i.now{background:#ff6b1a;box-shadow:0 0 0 4px rgba(255,107,26,.18)}
                .g2-tl .items{display:grid;gap:16px}
                .g2-tl article strong{display:block;font-size:.82rem;color:#f8fafc}
                .g2-tl article small{font-size:.7rem;color:#94a3b8}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_card_empty_state",
            name = "Tarjeta de Estado Vacío",
            category = LibraryCategory.CARDS.name,
            description = "Placeholder con icono, mensaje y CTA para listas sin contenido.",
            variantTag = "Empty",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="g2-empty"><div class="ic">&#128449;</div><h4>Aún no tienes componentes</h4><p>Guarda los que uses a menudo para reutilizarlos en un toque.</p><button>Explorar catálogo</button></article>
            """.trimIndent(),
            cssSnippet = """
                .g2-empty{max-width:330px;margin:16px;padding:26px 20px;border-radius:16px;border:1.5px dashed #333a4d;background:rgba(20,23,36,.6);text-align:center;font-family:system-ui,sans-serif}
                .g2-empty .ic{font-size:1.8rem;margin-bottom:8px;opacity:.8}
                .g2-empty h4{margin:0 0 5px;font-size:.9rem;color:#f8fafc}
                .g2-empty p{margin:0 0 14px;font-size:.76rem;color:#94a3b8;line-height:1.5}
                .g2-empty button{border:0;border-radius:10px;padding:10px 16px;background:#ff6b1a;color:#fff;font-weight:800;font-size:.76rem;cursor:pointer}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_card_coupon",
            name = "Tarjeta de Cupón con Código",
            category = LibraryCategory.CARDS.name,
            description = "Voucher con muescas laterales, descuento grande y código copiable.",
            variantTag = "Coupon",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="g2-coupon"><div class="l"><strong>-25%</strong><small>en tu primer proyecto</small></div><div class="r"><span class="code">FORGE25</span><button onclick="this.textContent='Listo'">Copiar</button></div></article>
            """.trimIndent(),
            cssSnippet = """
                .g2-coupon{position:relative;display:flex;align-items:center;gap:14px;max-width:360px;margin:16px;padding:16px 18px;border-radius:14px;
                background:linear-gradient(135deg,rgba(255,107,26,.16),rgba(124,58,237,.14));border:1px dashed rgba(255,158,61,.55)}
                .g2-coupon .l{flex:1}
                .g2-coupon strong{display:block;font-size:1.6rem;letter-spacing:-.03em;color:#ff9e3d;line-height:1}
                .g2-coupon small{font-size:.7rem;color:#cbd5e1}
                .g2-coupon .r{display:grid;gap:6px;text-align:center}
                .g2-coupon .code{font-family:ui-monospace,monospace;font-size:.82rem;color:#f8fafc;background:rgba(8,9,13,.5);padding:5px 9px;border-radius:7px;letter-spacing:.12em}
                .g2-coupon button{border:0;border-radius:7px;padding:5px 9px;background:#ff6b1a;color:#fff;font-size:.66rem;font-weight:800;cursor:pointer}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_card_glass_metric",
            name = "Tarjeta Glass de Métrica",
            category = LibraryCategory.CARDS.name,
            description = "Panel translúcido con desenfoque para dashboards sobre imagen o color.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <article class="g2-glass"><div class="top"><span>Conversión</span><em>Sesión actual</em></div><strong>4.82<small>%</small></strong><div class="bars"><i style="height:40%"></i><i style="height:62%"></i><i style="height:48%"></i><i style="height:80%"></i><i style="height:66%"></i><i style="height:95%"></i></div></article>
            """.trimIndent(),
            cssSnippet = """
                .g2-glass{max-width:250px;margin:16px;padding:16px;border-radius:18px;background:rgba(30,34,52,.55);
                -webkit-backdrop-filter:blur(16px);backdrop-filter:blur(16px);
                border:1px solid rgba(255,255,255,.12);box-shadow:0 18px 40px -22px #000;font-family:system-ui,sans-serif}
                .g2-glass .top{display:flex;justify-content:space-between;align-items:center;margin-bottom:6px}
                .g2-glass span{font-size:.74rem;color:#cbd5e1}
                .g2-glass em{font-size:.62rem;color:#94a3b8;font-style:normal}
                .g2-glass strong{display:block;font-size:1.7rem;color:#fff;letter-spacing:-.03em;margin-bottom:10px}
                .g2-glass strong small{font-size:.85rem;color:#a5b4fc}
                .g2-glass .bars{display:flex;align-items:flex-end;gap:5px;height:44px}
                .g2-glass .bars i{flex:1;border-radius:4px 4px 2px 2px;background:linear-gradient(180deg,#a5b4fc,#6366f1)}
            """.trimIndent()
        )

    )

    val heroDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g2_hero_centered_badge",
            name = "Hero Centrado con Badge y Doble CTA",
            category = LibraryCategory.HERO.name,
            description = "Portada clásica de producto con badge de novedad, titular, subtítulo y dos botones.",
            variantTag = "Centered",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-hcenter"><span class="badge">&#10022; Nuevo · v2.0 ya disponible</span><h1>Publica tu web en minutos, no en semanas</h1><p>Un estudio multiagente que diseña, escribe y revisa tu proyecto contigo.</p><div class="ctas"><button class="pri">Empezar gratis</button><button class="sec">Ver demo</button></div><small class="micro">Sin tarjeta · cancela cuando quieras</small></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-hcenter{text-align:center;padding:38px 20px;max-width:680px;margin:0 auto;font-family:system-ui,sans-serif}
                .g2-hcenter .badge{display:inline-block;font-size:.7rem;font-weight:700;color:#ff9e3d;background:rgba(255,107,26,.12);
                border:1px solid rgba(255,107,26,.35);padding:5px 12px;border-radius:999px;margin-bottom:16px}
                .g2-hcenter h1{margin:0 0 12px;font-size:clamp(1.7rem,5vw,2.7rem);line-height:1.1;letter-spacing:-.03em;color:#f8fafc}
                .g2-hcenter p{margin:0 auto 22px;max-width:480px;font-size:.98rem;line-height:1.6;color:#94a3b8}
                .g2-hcenter .ctas{display:flex;gap:10px;justify-content:center;flex-wrap:wrap;margin-bottom:12px}
                .g2-hcenter button{border-radius:12px;padding:13px 24px;font-weight:800;font-size:.88rem;cursor:pointer;border:1px solid transparent}
                .g2-hcenter .pri{background:linear-gradient(135deg,#ff9e3d,#ff6b1a);color:#fff;box-shadow:0 14px 30px -14px rgba(255,107,26,.85)}
                .g2-hcenter .sec{background:transparent;border-color:#374151;color:#e2e8f0}
                .g2-hcenter .micro{font-size:.72rem;color:#64748b}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_hero_split_image",
            name = "Hero Partido Texto / Visual",
            category = LibraryCategory.HERO.name,
            description = "Dos columnas: mensaje a la izquierda y mockup abstracto a la derecha.",
            variantTag = "Split",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-hsplit"><div class="copy"><h1>Tu equipo de diseño, siempre despierto</h1><p>Cinco agentes trabajando en paralelo sobre tu idea.</p><button>Crear mi proyecto</button></div><div class="vis"><div class="mock"><i></i><i></i><i></i></div></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-hsplit{display:grid;grid-template-columns:1fr 1fr;gap:22px;align-items:center;padding:30px 22px;max-width:900px;margin:0 auto;font-family:system-ui,sans-serif}
                @media (max-width:640px){.g2-hsplit{grid-template-columns:1fr}}
                .g2-hsplit h1{margin:0 0 10px;font-size:clamp(1.5rem,3.4vw,2.2rem);line-height:1.12;letter-spacing:-.02em;color:#f8fafc}
                .g2-hsplit p{margin:0 0 18px;color:#94a3b8;font-size:.92rem;line-height:1.6}
                .g2-hsplit button{border:0;border-radius:11px;padding:12px 20px;background:#ff6b1a;color:#fff;font-weight:800;font-size:.84rem;cursor:pointer}
                .g2-hsplit .vis{border-radius:18px;padding:16px;background:linear-gradient(150deg,rgba(124,58,237,.22),rgba(56,189,248,.12));border:1px solid #2a3147}
                .g2-hsplit .mock{display:grid;gap:8px}
                .g2-hsplit .mock i{display:block;height:13px;border-radius:6px;background:#1f2536}
                .g2-hsplit .mock i:nth-child(1){width:70%;background:#2b3350}
                .g2-hsplit .mock i:nth-child(2){width:100%;height:64px}
                .g2-hsplit .mock i:nth-child(3){width:45%;background:#ff6b1a;opacity:.75}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_hero_gradient_mesh",
            name = "Hero con Malla de Degradados",
            category = LibraryCategory.HERO.name,
            description = "Fondo de manchas de color difuminadas con el titular por encima.",
            variantTag = "Mesh",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-hmesh"><div class="blob b1"></div><div class="blob b2"></div><h1>Ideas que se convierten en interfaz</h1><p>Del brief al código, sin salir del móvil.</p></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-hmesh{position:relative;overflow:hidden;padding:56px 22px;text-align:center;font-family:system-ui,sans-serif;border-radius:20px;margin:14px;background:#0b0d14}
                .g2-hmesh .blob{position:absolute;width:280px;height:280px;border-radius:50%;filter:blur(70px);opacity:.55}
                .g2-hmesh .b1{background:#ff6b1a;top:-90px;left:-70px}
                .g2-hmesh .b2{background:#7c3aed;bottom:-110px;right:-60px}
                .g2-hmesh h1{position:relative;margin:0 auto 10px;max-width:520px;font-size:clamp(1.6rem,4.6vw,2.5rem);line-height:1.12;letter-spacing:-.03em;color:#fff}
                .g2-hmesh p{position:relative;margin:0;color:#cbd5e1;font-size:.94rem}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_hero_terminal_code",
            name = "Hero con Ventana de Código",
            category = LibraryCategory.HERO.name,
            description = "Portada técnica: titular a la izquierda y bloque de código a la derecha.",
            variantTag = "Code",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-hcode"><div><h1>Configura en una línea</h1><p>Sin dependencias, sin build step.</p></div><pre><code>import { Taller } from "tallerui-ui"<br><br>Taller.init({<br>  theme: "obsidian",<br>  agents: 5<br>})</code></pre></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-hcode{display:grid;grid-template-columns:1fr 1fr;gap:20px;align-items:center;padding:28px 22px;max-width:880px;margin:0 auto;font-family:system-ui,sans-serif}
                @media (max-width:640px){.g2-hcode{grid-template-columns:1fr}}
                .g2-hcode h1{margin:0 0 8px;font-size:clamp(1.4rem,3.2vw,2rem);line-height:1.15;color:#f8fafc;letter-spacing:-.02em}
                .g2-hcode p{margin:0;color:#94a3b8;font-size:.9rem}
                .g2-hcode pre{margin:0;padding:16px;border-radius:14px;background:#0a0b10;border:1px solid #242a3d;overflow:auto;
                font-family:ui-monospace,monospace;font-size:.76rem;line-height:1.75;color:#a7f3d0}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_hero_video_placeholder",
            name = "Hero con Vídeo y Play",
            category = LibraryCategory.HERO.name,
            description = "Portada con reproductor simulado, botón de reproducción grande y duración.",
            variantTag = "Video",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-hvid"><div class="frame"><div class="grad"></div><button class="play" onclick="this.classList.toggle('on')">&#9654;</button><span class="dur">1:42</span></div><h1>Míralo funcionando</h1><p>Un recorrido de 90 segundos por el estudio.</p></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-hvid{padding:22px;max-width:700px;margin:0 auto;text-align:center;font-family:system-ui,sans-serif}
                .g2-hvid .frame{position:relative;border-radius:18px;overflow:hidden;border:1px solid #2a3147;margin-bottom:16px}
                .g2-hvid .grad{height:220px;background:linear-gradient(135deg,#1e1b4b,#4c1d95 45%,#0f172a)}
                .g2-hvid .play{position:absolute;top:50%;left:50%;transform:translate(-50%,-50%);width:58px;height:58px;border-radius:50%;border:0;
                background:rgba(255,255,255,.92);color:#111;font-size:1.1rem;cursor:pointer;transition:.2s;box-shadow:0 12px 30px -10px #000}
                .g2-hvid .play.on{transform:translate(-50%,-50%) scale(.9);opacity:.75}
                .g2-hvid .dur{position:absolute;bottom:10px;right:10px;font-size:.68rem;font-family:ui-monospace,monospace;color:#fff;background:rgba(0,0,0,.6);padding:2px 7px;border-radius:6px}
                .g2-hvid h1{margin:0 0 6px;font-size:clamp(1.4rem,3.6vw,2rem);color:#f8fafc;letter-spacing:-.02em}
                .g2-hvid p{margin:0;color:#94a3b8;font-size:.9rem}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_hero_mobile_app",
            name = "Hero de App Móvil con Descarga",
            category = LibraryCategory.HERO.name,
            description = "Portada APK con mockup de teléfono, valoración y botones de descarga.",
            variantTag = "App",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-happ"><div class="txt"><div class="stars">&#9733;&#9733;&#9733;&#9733;&#9733; <small>4.9 · 12k reseñas</small></div><h1>Tu estudio en el bolsillo</h1><p>Diseña, revisa y publica desde el móvil.</p><div class="stores"><button>&#9654; Google Play</button><button>Descargar APK</button></div></div><div class="phone"><div class="scr"><i></i><i></i><i></i></div></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-happ{display:grid;grid-template-columns:1.15fr .85fr;gap:18px;align-items:center;padding:26px 22px;max-width:760px;margin:0 auto;font-family:system-ui,sans-serif}
                @media (max-width:620px){.g2-happ{grid-template-columns:1fr}}
                .g2-happ .stars{color:#ff9e3d;font-size:.8rem;letter-spacing:2px;margin-bottom:8px}
                .g2-happ .stars small{color:#94a3b8;letter-spacing:0;font-size:.7rem;margin-left:4px}
                .g2-happ h1{margin:0 0 8px;font-size:clamp(1.4rem,3.4vw,2rem);line-height:1.13;color:#f8fafc;letter-spacing:-.02em}
                .g2-happ p{margin:0 0 16px;color:#94a3b8;font-size:.88rem}
                .g2-happ .stores{display:flex;gap:8px;flex-wrap:wrap}
                .g2-happ .stores button{border:1px solid #2f374a;background:#171b28;color:#e2e8f0;border-radius:10px;padding:10px 14px;font-size:.76rem;font-weight:800;cursor:pointer}
                .g2-happ .phone{border:6px solid #1b2030;border-radius:26px;padding:8px;background:#0a0c12;box-shadow:0 24px 50px -28px #000}
                .g2-happ .scr{display:grid;gap:6px;min-height:150px}
                .g2-happ .scr i{display:block;height:10px;border-radius:5px;background:#232a3c}
                .g2-happ .scr i:nth-child(1){height:46px;background:linear-gradient(135deg,#ff6b1a,#7c3aed)}
                .g2-happ .scr i:nth-child(3){width:60%}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_hero_search_first",
            name = "Hero con Buscador Protagonista",
            category = LibraryCategory.HERO.name,
            description = "Barra de búsqueda grande con chips de sugerencias, estilo marketplace.",
            variantTag = "Search",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-hsearch"><h1>¿Qué quieres construir hoy?</h1><form onsubmit="event.preventDefault();this.querySelector('.out').textContent='Buscando: '+this.q.value"><div class="box"><input name="q" placeholder="landing para app de finanzas..." /><button>Buscar</button></div><small class="out"></small></form><div class="chips"><button>Landing</button><button>Dashboard</button><button>Tienda</button><button>Portfolio</button></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-hsearch{text-align:center;padding:32px 20px;font-family:system-ui,sans-serif;max-width:640px;margin:0 auto}
                .g2-hsearch h1{margin:0 0 18px;font-size:clamp(1.4rem,3.8vw,2.1rem);color:#f8fafc;letter-spacing:-.02em}
                .g2-hsearch .box{display:flex;gap:8px;padding:7px;border-radius:14px;background:#141724;border:1px solid #2a3147;box-shadow:0 16px 36px -22px #000}
                .g2-hsearch input{flex:1;border:0;background:transparent;color:#f8fafc;font-size:.9rem;padding:9px 10px;outline:none;min-width:0}
                .g2-hsearch input::placeholder{color:#64748b}
                .g2-hsearch .box button{border:0;border-radius:10px;padding:10px 18px;background:#ff6b1a;color:#fff;font-weight:800;font-size:.82rem;cursor:pointer}
                .g2-hsearch .out{display:block;margin-top:8px;font-size:.72rem;color:#34d399;font-family:ui-monospace,monospace;min-height:1em}
                .g2-hsearch .chips{display:flex;gap:7px;justify-content:center;flex-wrap:wrap;margin-top:8px}
                .g2-hsearch .chips button{border:1px solid #2f374a;background:transparent;color:#cbd5e1;border-radius:999px;padding:6px 12px;font-size:.74rem;cursor:pointer}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_hero_pricing_teaser",
            name = "Hero con Precio y Alternativa",
            category = LibraryCategory.HERO.name,
            description = "Portada de conversión que muestra el precio desde, con dos rutas de acción.",
            variantTag = "Pricing",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-hprice"><div><span class="eyebrow">PLAN ÚNICO</span><h1>Todo el estudio por ${'$'}12 al mes</h1><p>Sin niveles ni letra pequeña. Cancela cuando quieras.</p></div><div class="card"><small>desde</small><strong>${'$'}12<em>/mes</em></strong><button>Suscribirme</button><a href="#" onclick="return false">Comparar con Pro</a></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-hprice{display:grid;grid-template-columns:1.2fr .8fr;gap:18px;align-items:center;padding:26px 22px;max-width:760px;margin:0 auto;font-family:system-ui,sans-serif}
                @media (max-width:620px){.g2-hprice{grid-template-columns:1fr}}
                .g2-hprice .eyebrow{font-size:.7rem;letter-spacing:.16em;font-weight:800;color:#ff8c5a}
                .g2-hprice h1{margin:6px 0 8px;font-size:clamp(1.35rem,3.2vw,1.9rem);line-height:1.15;color:#f8fafc;letter-spacing:-.02em}
                .g2-hprice p{margin:0;color:#94a3b8;font-size:.88rem}
                .g2-hprice .card{padding:18px;border-radius:16px;background:#141724;border:1px solid #ff6b1a;text-align:center}
                .g2-hprice small{display:block;font-size:.68rem;color:#94a3b8}
                .g2-hprice strong{display:block;font-size:2rem;color:#f8fafc;letter-spacing:-.03em;margin:2px 0 12px}
                .g2-hprice em{font-size:.8rem;color:#94a3b8;font-style:normal;font-weight:500}
                .g2-hprice button{width:100%;border:0;border-radius:10px;padding:11px;background:#ff6b1a;color:#fff;font-weight:800;font-size:.82rem;cursor:pointer;margin-bottom:8px}
                .g2-hprice a{font-size:.72rem;color:#38bdf8;text-decoration:none}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_hero_trust_logos",
            name = "Hero con Prueba Social",
            category = LibraryCategory.HERO.name,
            description = "Portada con avatares de clientes y logotipos en escala de grises.",
            variantTag = "Trust",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-htrust"><h1>Equipos que ya construyen más rápido</h1><div class="avs"><span style="background:#ff6b1a">EV</span><span style="background:#38bdf8">DK</span><span style="background:#7c3aed">MR</span><span style="background:#34d399">JS</span></div><p>+2.400 proyectos publicados este año</p><div class="logos"><em>NIMBUS</em><em>VERTEX</em><em>KAIROS</em><em>ORBITA</em></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-htrust{text-align:center;padding:30px 20px;font-family:system-ui,sans-serif;max-width:660px;margin:0 auto}
                .g2-htrust h1{margin:0 0 16px;font-size:clamp(1.35rem,3.4vw,1.95rem);color:#f8fafc;letter-spacing:-.02em}
                .g2-htrust .avs{display:flex;justify-content:center;margin-bottom:8px}
                .g2-htrust .avs span{width:34px;height:34px;border-radius:50%;display:grid;place-items:center;font-size:.66rem;font-weight:800;color:#fff;border:2px solid #0c0d11;margin-left:-8px}
                .g2-htrust .avs span:first-child{margin-left:0}
                .g2-htrust p{margin:0 0 18px;font-size:.8rem;color:#94a3b8}
                .g2-htrust .logos{display:flex;gap:18px;justify-content:center;flex-wrap:wrap;filter:grayscale(1);opacity:.65}
                .g2-htrust .logos em{font-style:normal;font-size:.72rem;font-weight:900;letter-spacing:.16em;color:#cbd5e1}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_hero_minimal_type",
            name = "Hero Ultra Minimalista",
            category = LibraryCategory.HERO.name,
            description = "Solo tipografía enorme y un enlace de acción: máxima elegancia.",
            variantTag = "Minimal",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-hmin"><h1>Menos ruido.<br><span>Más producto.</span></h1><a href="#" onclick="return false">Ver el estudio &#8599;</a></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-hmin{padding:44px 24px;max-width:640px;margin:0 auto;font-family:system-ui,sans-serif}
                .g2-hmin h1{margin:0 0 18px;font-size:clamp(2rem,7vw,3.4rem);line-height:.98;letter-spacing:-.04em;color:#f8fafc;font-weight:800}
                .g2-hmin h1 span{color:#64748b}
                .g2-hmin a{display:inline-block;font-size:.84rem;font-weight:700;color:#ff8c5a;text-decoration:none;border-bottom:1px solid rgba(255,140,90,.4);padding-bottom:2px}
            """.trimIndent()
        )

    )

    val navigationDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g2_nav_topbar_avatar",
            name = "Top Bar con Avatar y Acciones",
            category = LibraryCategory.NAVIGATION.name,
            description = "Barra superior equilibrada con título, buscador, alertas y avatar de cuenta.",
            variantTag = "Top Bar",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <header class="g2-topbar"><h3>Panel</h3><div class="act"><button>&#128269;</button><button>&#128276;<i></i></button><span class="av">EV</span></div></header>
            """.trimIndent(),
            cssSnippet = """
                .g2-topbar{display:flex;align-items:center;justify-content:space-between;gap:10px;padding:12px 16px;background:#0f121c;border-bottom:1px solid #232a3c;border-radius:14px 14px 0 0;font-family:system-ui,sans-serif}
                .g2-topbar h3{margin:0;font-size:.95rem;color:#f8fafc}
                .g2-topbar .act{display:flex;align-items:center;gap:6px}
                .g2-topbar button{position:relative;width:32px;height:32px;border-radius:9px;border:1px solid transparent;background:transparent;color:#94a3b8;cursor:pointer;font-size:.85rem}
                .g2-topbar button:hover{background:#171b28;border-color:#242a3d}
                .g2-topbar i{position:absolute;top:5px;right:6px;width:6px;height:6px;border-radius:50%;background:#f87171}
                .g2-topbar .av{width:30px;height:30px;border-radius:50%;background:linear-gradient(135deg,#ff9e3d,#ff6b1a);color:#fff;display:grid;place-items:center;font-size:.66rem;font-weight:800}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_nav_pill_tabs",
            name = "Pestañas Píldora Deslizables",
            category = LibraryCategory.NAVIGATION.name,
            description = "Navegación por pestañas con fondo deslizante para secciones largas.",
            variantTag = "Pill Tabs",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <nav class="g2-pills"><button class="on">Resumen</button><button>Analítica</button><button>Equipo</button><button>Facturas</button><button>Ajustes</button></nav>
            """.trimIndent(),
            cssSnippet = """
                .g2-pills{display:flex;gap:5px;padding:5px;border-radius:999px;background:#11141f;border:1px solid #242a3d;overflow:auto;scrollbar-width:none;font-family:system-ui,sans-serif}
                .g2-pills::-webkit-scrollbar{display:none}
                .g2-pills button{border:0;background:transparent;color:#94a3b8;font-size:.78rem;font-weight:700;padding:8px 14px;border-radius:999px;white-space:nowrap;cursor:pointer;transition:.18s}
                .g2-pills button:hover{color:#e2e8f0}
                .g2-pills button.on{background:#ff6b1a;color:#fff;box-shadow:0 8px 18px -10px rgba(255,107,26,.9)}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_nav_sidebar_compact",
            name = "Sidebar Compacto de Iconos",
            category = LibraryCategory.NAVIGATION.name,
            description = "Rail lateral reducido con iconos y etiqueta, para dashboards densos.",
            variantTag = "Rail",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <nav class="g2-rail2"><button class="on" title="Panel">&#9636;<span>Panel</span></button><button title="Proyectos">&#9635;<span>Proyectos</span></button><button title="Equipo">&#9786;<span>Equipo</span></button><button title="Ajustes">&#9881;<span>Ajustes</span></button></nav>
            """.trimIndent(),
            cssSnippet = """
                .g2-rail2{display:inline-flex;flex-direction:column;gap:6px;width:66px;padding:10px 8px;background:#0f121c;border:1px solid #242a3d;border-radius:14px}
                .g2-rail2 button{display:grid;place-items:center;gap:2px;border:1px solid transparent;background:transparent;color:#94a3b8;border-radius:11px;padding:9px 0;cursor:pointer;font-size:1rem}
                .g2-rail2 button span{font-size:.58rem;font-weight:700}
                .g2-rail2 button:hover{background:#171b28;border-color:#242a3d;color:#e2e8f0}
                .g2-rail2 button.on{background:rgba(255,158,61,.14);border-color:rgba(255,158,61,.35);color:#ff9e3d}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_nav_command_palette",
            name = "Paleta de Comandos",
            category = LibraryCategory.NAVIGATION.name,
            description = "Buscador de comandos con atajos de teclado y elemento seleccionado.",
            variantTag = "Command",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-cmd"><div class="inp"><span>&#9906;</span><input placeholder="Buscar comandos..." /><kbd>esc</kbd></div><ul><li><b>Nuevo proyecto</b><kbd>N</kbd></li><li class="sel"><b>Insertar componente</b><kbd>I</kbd></li><li><b>Publicar en web</b><kbd>P</kbd></li><li><b>Exportar APK</b><kbd>E</kbd></li></ul></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-cmd{max-width:420px;margin:16px;border-radius:14px;background:#11141f;border:1px solid #2a3147;overflow:hidden;font-family:system-ui,sans-serif;box-shadow:0 24px 50px -30px #000}
                .g2-cmd .inp{display:flex;align-items:center;gap:8px;padding:12px 14px;border-bottom:1px solid #242a3d;color:#64748b}
                .g2-cmd .inp input{flex:1;border:0;background:transparent;color:#f8fafc;font-size:.84rem;outline:none;min-width:0}
                .g2-cmd kbd{font-family:ui-monospace,monospace;font-size:.62rem;border:1px solid #333a4d;border-bottom-width:2px;border-radius:5px;padding:1px 5px;color:#94a3b8}
                .g2-cmd ul{list-style:none;margin:0;padding:6px}
                .g2-cmd li{display:flex;align-items:center;justify-content:space-between;padding:9px 10px;border-radius:9px;font-size:.78rem;color:#cbd5e1;cursor:pointer}
                .g2-cmd li b{font-weight:600}
                .g2-cmd li.sel{background:rgba(56,189,248,.14);color:#e0f2fe;box-shadow:inset 2px 0 0 #38bdf8}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_nav_stepper_horizontal",
            name = "Stepper Horizontal de Pasos",
            category = LibraryCategory.NAVIGATION.name,
            description = "Progreso de un flujo con pasos completados, actual y pendientes.",
            variantTag = "Stepper",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-step"><div class="s done"><i>&#10003;</i><small>Cuenta</small></div><div class="line done"></div><div class="s on"><i>2</i><small>Proyecto</small></div><div class="line"></div><div class="s"><i>3</i><small>Publicar</small></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-step{display:flex;align-items:center;gap:6px;padding:16px;font-family:system-ui,sans-serif;max-width:460px}
                .g2-step .s{display:grid;place-items:center;gap:5px;flex:0 0 auto}
                .g2-step .s i{width:30px;height:30px;border-radius:50%;display:grid;place-items:center;font-style:normal;font-size:.76rem;font-weight:800;
                border:1.5px solid #3f4757;color:#94a3b8}
                .g2-step .s.done i{background:#34d399;border-color:#34d399;color:#04231a}
                .g2-step .s.on i{background:#ff6b1a;border-color:#ff6b1a;color:#fff;box-shadow:0 0 0 4px rgba(255,107,26,.18)}
                .g2-step .s small{font-size:.66rem;color:#94a3b8;white-space:nowrap}
                .g2-step .s.on small{color:#ff9e3d;font-weight:800}
                .g2-step .line{flex:1;height:2px;background:#2a3147;border-radius:99px}
                .g2-step .line.done{background:#34d399}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_nav_segmented_control",
            name = "Control Segmentado de 3 Opciones",
            category = LibraryCategory.NAVIGATION.name,
            description = "Selector tipo iOS para alternar vistas o periodos de tiempo.",
            variantTag = "Segmented",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-seg"><button class="on">Día</button><button>Semana</button><button>Mes</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-seg{display:inline-flex;padding:3px;border-radius:11px;background:#11141f;border:1px solid #242a3d;font-family:system-ui,sans-serif}
                .g2-seg button{border:0;background:transparent;color:#94a3b8;font-size:.76rem;font-weight:700;padding:7px 16px;border-radius:8px;cursor:pointer;transition:.18s}
                .g2-seg button.on{background:#232a3c;color:#f8fafc;box-shadow:0 2px 8px -4px #000}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_nav_mega_menu",
            name = "Menú Desplegable con Columnas",
            category = LibraryCategory.NAVIGATION.name,
            description = "Mega menú de escritorio con categorías, subenlaces y bloque destacado.",
            variantTag = "Mega Menu",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <nav class="g2-mega"><div class="top"><strong>Plantillas</strong><span>Comunidad</span><span>Precios</span></div><div class="panel"><div class="col"><small>POR TIPO</small><a href="#" onclick="return false">Landing</a><a href="#" onclick="return false">Dashboard</a><a href="#" onclick="return false">Tienda</a></div><div class="col"><small>POR SECTOR</small><a href="#" onclick="return false">Fintech</a><a href="#" onclick="return false">Salud</a><a href="#" onclick="return false">Educación</a></div><div class="promo"><strong>Nuevo: 120 piezas</strong><p>Explora el catálogo ampliado.</p></div></div></nav>
            """.trimIndent(),
            cssSnippet = """
                .g2-mega{font-family:system-ui,sans-serif;max-width:620px;margin:16px}
                .g2-mega .top{display:flex;gap:18px;align-items:center;padding:11px 16px;background:#11141f;border:1px solid #242a3d;border-radius:12px 12px 0 0;font-size:.8rem;color:#cbd5e1}
                .g2-mega .top strong{color:#f8fafc}
                .g2-mega .panel{display:grid;grid-template-columns:1fr 1fr 1.2fr;gap:16px;padding:16px;background:#141724;border:1px solid #242a3d;border-top:0;border-radius:0 0 12px 12px}
                .g2-mega .col{display:grid;gap:6px;align-content:start}
                .g2-mega small{font-size:.62rem;letter-spacing:.1em;color:#64748b;font-weight:800;margin-bottom:2px}
                .g2-mega a{font-size:.78rem;color:#cbd5e1;text-decoration:none}
                .g2-mega a:hover{color:#ff9e3d}
                .g2-mega .promo{border-radius:10px;padding:11px;background:linear-gradient(140deg,rgba(255,107,26,.16),rgba(124,58,237,.14));border:1px solid rgba(255,158,61,.3)}
                .g2-mega .promo strong{display:block;font-size:.78rem;color:#f8fafc;margin-bottom:3px}
                .g2-mega .promo p{margin:0;font-size:.7rem;color:#cbd5e1}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_nav_sticky_back",
            name = "Barra Fija con Volver y Título",
            category = LibraryCategory.NAVIGATION.name,
            description = "Cabecera fija de pantalla interna con acción de retroceso y menú contextual.",
            variantTag = "Sticky",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <header class="g2-sticky"><button>&#8249;</button><h4>Detalle del proyecto</h4><button>&#8943;</button></header>
            """.trimIndent(),
            cssSnippet = """
                .g2-sticky{display:flex;align-items:center;gap:8px;padding:11px 12px;background:rgba(15,18,28,.96);
                -webkit-backdrop-filter:blur(10px);backdrop-filter:blur(10px);
                border:1px solid #232a3c;border-radius:12px;font-family:system-ui,sans-serif}
                .g2-sticky h4{flex:1;margin:0;font-size:.86rem;color:#f8fafc;text-align:center}
                .g2-sticky button{width:30px;height:30px;border-radius:9px;border:1px solid #2f374a;background:#171b28;color:#cbd5e1;cursor:pointer;font-size:.9rem;flex:0 0 auto}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_nav_filter_chips_rail",
            name = "Rail de Filtros Activos",
            category = LibraryCategory.NAVIGATION.name,
            description = "Fila de chips de filtros aplicados con opción de limpiar todo.",
            variantTag = "Active Filters",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-frail"><div class="chips"><span>Plataforma: APK <b>&#10005;</b></span><span>Gratis <b>&#10005;</b></span><span>Tema oscuro <b>&#10005;</b></span></div><button class="clear">Limpiar</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-frail{display:flex;align-items:center;gap:8px;padding:10px 12px;font-family:system-ui,sans-serif;max-width:100%;overflow:hidden}
                .g2-frail .chips{display:flex;gap:6px;overflow-x:auto;flex:1;min-width:0;scrollbar-width:none}
                .g2-frail .chips::-webkit-scrollbar{display:none}
                .g2-frail span{display:inline-flex;align-items:center;gap:6px;white-space:nowrap;font-size:.72rem;font-weight:700;color:#e2e8f0;
                background:#1b2030;border:1px solid #2f374a;border-radius:999px;padding:5px 10px}
                .g2-frail span b{color:#f87171;font-size:.68rem;cursor:pointer}
                .g2-frail .clear{border:0;background:transparent;color:#38bdf8;font-size:.72rem;font-weight:800;cursor:pointer;flex:0 0 auto}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_nav_badge_tabs",
            name = "Pestañas con Contador de Badge",
            category = LibraryCategory.NAVIGATION.name,
            description = "Pestañas con contadores numéricos para bandejas y notificaciones.",
            variantTag = "Badge Tabs",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <nav class="g2-btabs"><button class="on">Bandeja <b>12</b></button><button>Borradores</button><button>Archivo <b>3</b></button></nav>
            """.trimIndent(),
            cssSnippet = """
                .g2-btabs{display:flex;gap:2px;border-bottom:1px solid #242a3d;font-family:system-ui,sans-serif;overflow:auto}
                .g2-btabs button{position:relative;border:0;background:transparent;color:#94a3b8;font-size:.78rem;font-weight:700;padding:11px 14px;cursor:pointer;white-space:nowrap;display:flex;align-items:center;gap:6px}
                .g2-btabs button b{font-size:.62rem;background:#2a3147;color:#cbd5e1;border-radius:999px;padding:1px 6px}
                .g2-btabs button.on{color:#ff9e3d}
                .g2-btabs button.on::after{content:"";position:absolute;left:10px;right:10px;bottom:-1px;height:2px;border-radius:2px;background:#ff6b1a}
                .g2-btabs button.on b{background:rgba(255,107,26,.2);color:#ff9e3d}
            """.trimIndent()
        )

    )

    val formDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g2_form_floating_label",
            name = "Inputs con Etiqueta Flotante",
            category = LibraryCategory.FORMS.name,
            description = "Campos donde la etiqueta sube al enfocar o al escribir, estilo Material.",
            variantTag = "Floating",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <form class="g2-float" onsubmit="event.preventDefault()"><label><input placeholder=" " /><span>Correo electrónico</span></label><label><input placeholder=" " /><span>Contraseña</span></label><button>Entrar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g2-float{display:grid;gap:14px;max-width:340px;padding:18px;font-family:system-ui,sans-serif}
                .g2-float label{position:relative;display:block}
                .g2-float input{width:100%;padding:16px 12px 10px;border-radius:10px;border:1.5px solid #2f374a;background:#0c0f18;color:#f8fafc;font-size:.86rem}
                .g2-float input:focus{outline:none;border-color:#ff6b1a;box-shadow:0 0 0 3px rgba(255,107,26,.14)}
                .g2-float label span{position:absolute;left:13px;top:13px;font-size:.82rem;color:#7c8698;pointer-events:none;transition:.16s;
                background:#0c0f18;padding:0 4px}
                .g2-float input:focus+span,.g2-float input:not(:placeholder-shown)+span{top:-7px;font-size:.66rem;color:#ff9e3d;font-weight:700}
                .g2-float button{padding:12px;border:0;border-radius:10px;background:#ff6b1a;color:#fff;font-weight:800;font-size:.84rem;cursor:pointer}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_form_otp_boxes",
            name = "Código OTP en 6 Cajas",
            category = LibraryCategory.FORMS.name,
            description = "Verificación por código con cajas separadas y autoavance al escribir.",
            variantTag = "OTP",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <form class="g2-otp" onsubmit="event.preventDefault()"><p>Enviamos un código a ···4821</p><div class="boxes"><input maxlength="1" inputmode="numeric" /><input maxlength="1" inputmode="numeric" /><input maxlength="1" inputmode="numeric" /><input maxlength="1" inputmode="numeric" /><input maxlength="1" inputmode="numeric" /><input maxlength="1" inputmode="numeric" /></div><button>Verificar</button><small>Reenviar en 00:24</small></form>
            """.trimIndent(),
            cssSnippet = """
                .g2-otp{max-width:340px;padding:18px;font-family:system-ui,sans-serif;text-align:center}
                .g2-otp p{margin:0 0 14px;font-size:.78rem;color:#94a3b8}
                .g2-otp .boxes{display:flex;gap:7px;justify-content:center;margin-bottom:14px}
                .g2-otp input{width:42px;height:50px;text-align:center;font-size:1.1rem;font-weight:800;color:#f8fafc;border-radius:10px;
                border:1.5px solid #2f374a;background:#0c0f18}
                .g2-otp input:focus{outline:none;border-color:#38bdf8;box-shadow:0 0 0 3px rgba(56,189,248,.15)}
                .g2-otp button{width:100%;padding:12px;border:0;border-radius:10px;background:#38bdf8;color:#042233;font-weight:800;font-size:.84rem;cursor:pointer}
                .g2-otp small{display:block;margin-top:10px;font-size:.7rem;color:#64748b}
            """.trimIndent(),
            jsSnippet = """
                document.querySelectorAll('.g2-otp input').forEach(function(inp,i,arr){inp.addEventListener('input',function(){if(inp.value&&arr[i+1]){arr[i+1].focus();}});});
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_form_currency_input",
            name = "Entrada de Monto con Moneda",
            category = LibraryCategory.FORMS.name,
            description = "Campo numérico con prefijo de moneda y formato de miles automático.",
            variantTag = "Currency",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-money"><label>Monto a transferir</label><div class="inp"><span>${'$'}</span><input inputmode="decimal" value="1,250.00" oninput="var v=this.value.replace(/[^0-9.]/g,'');var p=v.split('.');this.value=p[0].replace(/\B(?=(\d{3})+(?!\d))/g,',')+(p.length>1?','+p[1].slice(0,2):'')" /></div><small>Saldo disponible: ${'$'}4,820.00</small><button>Continuar</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-money{max-width:340px;padding:18px;font-family:system-ui,sans-serif}
                .g2-money label{display:block;font-size:.74rem;font-weight:700;color:#94a3b8;margin-bottom:6px}
                .g2-money .inp{display:flex;align-items:center;gap:6px;padding:10px 13px;border-radius:12px;background:#0c0f18;border:1.5px solid #2f374a}
                .g2-money .inp:focus-within{border-color:#34d399;box-shadow:0 0 0 3px rgba(52,211,153,.14)}
                .g2-money .inp span{font-size:1.1rem;color:#34d399;font-weight:800}
                .g2-money input{flex:1;border:0;background:transparent;color:#f8fafc;font-size:1.25rem;font-weight:800;letter-spacing:-.02em;outline:none;min-width:0;font-variant-numeric:tabular-nums}
                .g2-money small{display:block;margin:7px 0 14px;font-size:.7rem;color:#64748b}
                .g2-money button{width:100%;padding:12px;border:0;border-radius:11px;background:#34d399;color:#04231a;font-weight:900;font-size:.84rem;cursor:pointer}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_form_chip_multiselect",
            name = "Multiselección con Chips",
            category = LibraryCategory.FORMS.name,
            description = "Selección de intereses con chips que muestran el total elegido.",
            variantTag = "Chips",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-mchips"><p>¿Qué te interesa? <small class="cnt">2 seleccionados</small></p><div class="wrap"><button class="on">Landing</button><button class="on">Dashboard</button><button>Tienda</button><button>Portfolio</button><button>Blog</button></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-mchips{max-width:360px;padding:18px;font-family:system-ui,sans-serif}
                .g2-mchips p{margin:0 0 10px;font-size:.82rem;color:#f8fafc;display:flex;justify-content:space-between;align-items:center;gap:8px}
                .g2-mchips small{font-size:.68rem;color:#94a3b8;font-weight:500}
                .g2-mchips .wrap{display:flex;flex-wrap:wrap;gap:7px}
                .g2-mchips button{border:1px solid #2f374a;background:#141724;color:#cbd5e1;border-radius:999px;padding:7px 13px;font-size:.76rem;font-weight:700;cursor:pointer;transition:.16s}
                .g2-mchips button.on{background:rgba(56,189,248,.16);border-color:#38bdf8;color:#7dd3fc}
            """.trimIndent(),
            jsSnippet = """
                document.querySelectorAll('.g2-mchips button').forEach(function(b){b.addEventListener('click',function(){b.classList.toggle('on');var box=b.closest('.g2-mchips');var n=box.querySelectorAll('button.on').length;var c=box.querySelector('.cnt');if(c){c.textContent=n+(n===1?' seleccionado':' seleccionados');}});});
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_form_star_rating",
            name = "Valoración con Estrellas",
            category = LibraryCategory.FORMS.name,
            description = "Componente de estrellas interactivo con etiqueta de valoración.",
            variantTag = "Stars",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-stars"><p>¿Cómo valoras el componente?</p><div class="row"><button>&#9733;</button><button>&#9733;</button><button>&#9733;</button><button>&#9733;</button><button>&#9733;</button></div><small class="lbl">Toca para valorar</small></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-stars{padding:18px;font-family:system-ui,sans-serif;max-width:320px}
                .g2-stars p{margin:0 0 10px;font-size:.82rem;color:#f8fafc}
                .g2-stars .row{display:flex;gap:4px;margin-bottom:8px}
                .g2-stars button{border:0;background:transparent;font-size:1.6rem;line-height:1;color:#374151;cursor:pointer;transition:.14s;padding:0}
                .g2-stars button.lit{color:#fbbf24;transform:scale(1.08)}
                .g2-stars small{font-size:.72rem;color:#94a3b8}
            """.trimIndent(),
            jsSnippet = """
                document.querySelectorAll('.g2-stars button').forEach(function(b,i,arr){b.addEventListener('click',function(){arr.forEach(function(x,j){x.classList.toggle('lit',j<=i);});var l=b.closest('.g2-stars').querySelector('.lbl');if(l){l.textContent=['Malo','Flojo','Aceptable','Bueno','Excelente'][i]+' · '+(i+1)+'/5';}});});
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_form_file_dropzone",
            name = "Zona para Arrastrar Archivos",
            category = LibraryCategory.FORMS.name,
            description = "Área de carga con resaltado al arrastrar y lista de archivos añadidos.",
            variantTag = "Dropzone",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-drop2" ondragover="event.preventDefault();this.classList.add('hot')" ondragleave="this.classList.remove('hot')" ondrop="event.preventDefault();this.classList.remove('hot')"><div class="ic">&#8686;</div><p><strong>Suelta tus archivos aquí</strong></p><small>o haz clic para seleccionar · PNG, JPG, SVG · máx 10 MB</small><ul><li>hero.png <b>1.2 MB</b></li><li>logo.svg <b>18 KB</b></li></ul></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-drop2{max-width:420px;margin:16px;padding:22px;border-radius:16px;border:2px dashed #333a4d;background:rgba(20,23,36,.55);
                text-align:center;font-family:system-ui,sans-serif;transition:.18s;cursor:pointer}
                .g2-drop2.hot{border-color:#38bdf8;background:rgba(56,189,248,.1)}
                .g2-drop2 .ic{font-size:1.5rem;color:#38bdf8;margin-bottom:6px}
                .g2-drop2 p{margin:0 0 3px;font-size:.84rem;color:#f8fafc}
                .g2-drop2 small{font-size:.72rem;color:#94a3b8}
                .g2-drop2 ul{list-style:none;margin:12px 0 0;padding:0;display:grid;gap:5px;text-align:left}
                .g2-drop2 li{display:flex;justify-content:space-between;font-size:.74rem;color:#cbd5e1;background:#141724;border:1px solid #242a3d;border-radius:8px;padding:7px 10px}
                .g2-drop2 li b{color:#64748b;font-weight:600}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_form_address_block",
            name = "Dirección con Campos Agrupados",
            category = LibraryCategory.FORMS.name,
            description = "Formulario de dirección estructurado en calle, ciudad y código postal.",
            variantTag = "Address",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <form class="g2-addr" onsubmit="event.preventDefault()"><label>Calle y número<input value="1200 Brickell Ave" /></label><div class="row"><label>Ciudad<input value="Miami" /></label><label>CP<input value="33131" /></label></div><label>Referencia (opcional)<input placeholder="Piso, torre, timbre..." /></label></form>
            """.trimIndent(),
            cssSnippet = """
                .g2-addr{display:grid;gap:12px;max-width:380px;width:100%;padding:18px;font-family:system-ui,sans-serif}
                .g2-addr label{display:grid;gap:5px;font-size:.72rem;font-weight:700;color:#94a3b8}
                .g2-addr input{width:100%;min-width:0;padding:11px 12px;border-radius:10px;border:1.5px solid #2f374a;background:#0c0f18;color:#f8fafc;font-size:.86rem}
                .g2-addr input:focus{outline:none;border-color:#ff6b1a}
                .g2-addr .row{display:grid;grid-template-columns:minmax(0,1.6fr) minmax(0,1fr);gap:10px}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_form_range_dual",
            name = "Rango Dual de Precio",
            category = LibraryCategory.FORMS.name,
            description = "Doble control deslizante para filtrar entre precio mínimo y máximo.",
            variantTag = "Range",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-dual"><p>Rango de precio <span>${'$'}<b class="mn">20</b> — ${'$'}<b class="mx">480</b></span></p><div class="track"><i class="fill" style="left:4%;right:4%"></i><input type="range" min="0" max="500" value="20" /><input type="range" min="0" max="500" value="480" /></div><div class="leg"><small>${'$'}0</small><small>${'$'}500</small></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-dual{max-width:360px;padding:18px;font-family:system-ui,sans-serif}
                .g2-dual p{margin:0 0 14px;font-size:.8rem;color:#f8fafc;display:flex;justify-content:space-between;gap:8px;flex-wrap:wrap}
                .g2-dual p span{color:#ff9e3d;font-family:ui-monospace,monospace;font-size:.76rem}
                .g2-dual .track{position:relative;height:22px}
                .g2-dual .track::before{content:"";position:absolute;top:9px;left:0;right:0;height:4px;border-radius:99px;background:#2f374a}
                .g2-dual .fill{position:absolute;top:9px;height:4px;border-radius:99px;background:#ff6b1a}
                .g2-dual input{-webkit-appearance:none;appearance:none;position:absolute;top:0;left:0;width:100%;height:22px;background:transparent;pointer-events:none;margin:0}
                .g2-dual input::-webkit-slider-thumb{-webkit-appearance:none;pointer-events:auto;width:16px;height:16px;border-radius:50%;background:#fff;
                border:3px solid #ff6b1a;cursor:pointer;margin-top:3px}
                .g2-dual .leg{display:flex;justify-content:space-between;margin-top:4px}
                .g2-dual small{font-size:.66rem;color:#64748b;font-family:ui-monospace,monospace}
            """.trimIndent(),
            jsSnippet = """
                document.querySelectorAll('.g2-dual input').forEach(function(inp){inp.addEventListener('input',function(){var box=inp.closest('.g2-dual');var ins=box.querySelectorAll('input');var a=+ins[0].value;var b=+ins[1].value;if(a>b-10){a=b-10;ins[0].value=a;}box.querySelector('.mn').textContent=a;box.querySelector('.mx').textContent=b;var f=box.querySelector('.fill');f.style.left=(a/500*100)+'%';f.style.right=((500-b)/500*100)+'%';});});
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_form_consent_checkbox",
            name = "Consentimiento con Checkbox Custom",
            category = LibraryCategory.FORMS.name,
            description = "Casillas de aceptación con enlaces legales y estado deshabilitado.",
            variantTag = "Consent",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-consent"><label class="c"><input type="checkbox" checked /><i></i><span>Acepto los <a href="#" onclick="return false">términos</a> y la <a href="#" onclick="return false">política de privacidad</a></span></label><label class="c"><input type="checkbox" /><i></i><span>Quiero recibir novedades por correo (opcional)</span></label><button>Crear cuenta</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-consent{max-width:380px;padding:18px;font-family:system-ui,sans-serif;display:grid;gap:12px}
                .g2-consent .c{display:flex;gap:9px;align-items:flex-start;cursor:pointer;font-size:.75rem;color:#cbd5e1;line-height:1.5}
                .g2-consent input{position:absolute;opacity:0;width:0;height:0}
                .g2-consent i{flex:0 0 auto;width:18px;height:18px;border-radius:5px;border:1.5px solid #3f4757;margin-top:1px;position:relative}
                .g2-consent input:checked+i{background:#ff6b1a;border-color:#ff6b1a}
                .g2-consent input:checked+i::after{content:"\2713";position:absolute;inset:0;display:grid;place-items:center;font-size:.7rem;color:#fff;font-weight:900}
                .g2-consent a{color:#38bdf8;text-decoration:underline}
                .g2-consent button{margin-top:4px;padding:12px;border:0;border-radius:10px;background:#ff6b1a;color:#fff;font-weight:800;font-size:.84rem;cursor:pointer}
                .g2-consent button:disabled{background:#2a3147;color:#64748b;cursor:not-allowed}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_form_inline_newsletter",
            name = "Newsletter en una Línea",
            category = LibraryCategory.FORMS.name,
            description = "Suscripción compacta con email y botón integrados, para footers y blogs.",
            variantTag = "Inline",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <form class="g2-news" onsubmit="event.preventDefault();this.querySelector('small').textContent='Listo, revisa tu correo.'"><div class="box"><input type="email" placeholder="tu@correo.com" required /><button>Suscribirme</button></div><small>Un correo al mes. Sin spam.</small></form>
            """.trimIndent(),
            cssSnippet = """
                .g2-news{max-width:400px;padding:16px;font-family:system-ui,sans-serif}
                .g2-news .box{display:flex;gap:6px;padding:5px;border-radius:12px;background:#141724;border:1px solid #2a3147}
                .g2-news input{flex:1;border:0;background:transparent;color:#f8fafc;font-size:.82rem;padding:9px 10px;outline:none;min-width:0}
                .g2-news input::placeholder{color:#64748b}
                .g2-news button{border:0;border-radius:9px;padding:9px 14px;background:#ff6b1a;color:#fff;font-weight:800;font-size:.78rem;cursor:pointer}
                .g2-news small{display:block;margin-top:7px;font-size:.68rem;color:#64748b}
            """.trimIndent()
        )

    )

    val layoutDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g2_layout_bento_asym",
            name = "Bento Grid Asimétrico",
            category = LibraryCategory.LAYOUT.name,
            description = "Cuadrícula tipo bento con celdas de distinto tamaño y acentos de color.",
            variantTag = "Bento",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-bento"><div class="cell big"><h4>Diseño visual</h4><p>Arrastra, suelta y ajusta.</p></div><div class="cell"><span>&#9889;</span><small>Rápido</small></div><div class="cell"><span>&#127912;</span><small>Paletas</small></div><div class="cell wide"><h4>Código limpio, listo para producción</h4></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-bento{display:grid;grid-template-columns:repeat(2,1fr);grid-auto-rows:92px;gap:9px;padding:16px;max-width:460px}
                .g2-bento .cell{border-radius:14px;background:#141724;border:1px solid #242a3d;padding:13px;display:flex;flex-direction:column;justify-content:flex-end;gap:3px}
                .g2-bento .big{grid-column:span 2;background:linear-gradient(140deg,rgba(255,107,26,.18),rgba(124,58,237,.14));border-color:rgba(255,158,61,.3)}
                .g2-bento .wide{grid-column:span 2}
                .g2-bento h4{margin:0;font-size:.86rem;color:#f8fafc}
                .g2-bento p{margin:0;font-size:.72rem;color:#cbd5e1}
                .g2-bento span{font-size:1.2rem}
                .g2-bento small{font-size:.7rem;color:#94a3b8}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_layout_sticky_header_section",
            name = "Sección con Cabecera Fija",
            category = LibraryCategory.LAYOUT.name,
            description = "Encabezado que se queda fijo mientras el contenido hace scroll interno.",
            variantTag = "Sticky H2",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-shsec"><header><h4>Detalles técnicos</h4><span>12 campos</span></header><div class="body"><p>El encabezado permanece visible durante el desplazamiento.</p><p>Útil en fichas de producto, ajustes o documentación larga.</p><p>Se implementa con position sticky y z-index.</p><p>Sin JavaScript.</p></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-shsec{max-width:420px;height:190px;margin:16px;border-radius:14px;border:1px solid #242a3d;overflow:auto;background:#141724}
                .g2-shsec header{position:sticky;top:0;display:flex;justify-content:space-between;align-items:center;padding:11px 14px;
                background:rgba(15,18,28,.97);-webkit-backdrop-filter:blur(8px);backdrop-filter:blur(8px);border-bottom:1px solid #242a3d;z-index:2}
                .g2-shsec h4{margin:0;font-size:.82rem;color:#f8fafc}
                .g2-shsec header span{font-size:.66rem;color:#94a3b8;font-family:ui-monospace,monospace}
                .g2-shsec .body{padding:12px 14px;display:grid;gap:10px}
                .g2-shsec p{margin:0;font-size:.76rem;color:#cbd5e1;line-height:1.6}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_layout_sidebar_content",
            name = "Layout Sidebar + Contenido",
            category = LibraryCategory.LAYOUT.name,
            description = "Estructura de dos áreas con menú lateral y zona principal de contenido.",
            variantTag = "Sidebar",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-side"><aside><strong>F</strong><nav><a href="#" onclick="return false" class="on">Panel</a><a href="#" onclick="return false">Diseños</a><a href="#" onclick="return false">Equipo</a></nav></aside><main><h4>Proyecto activo</h4><div class="ph"></div><div class="ph short"></div></main></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-side{display:grid;grid-template-columns:104px 1fr;max-width:470px;margin:16px;border-radius:14px;overflow:hidden;border:1px solid #242a3d}
                .g2-side aside{background:#0f121c;padding:12px 10px;display:grid;gap:14px;align-content:start}
                .g2-side aside strong{width:26px;height:26px;border-radius:8px;background:#ff6b1a;color:#fff;display:grid;place-items:center;font-size:.8rem;margin-left:4px}
                .g2-side nav{display:grid;gap:3px}
                .g2-side a{font-size:.72rem;color:#94a3b8;text-decoration:none;padding:6px 8px;border-radius:7px}
                .g2-side a.on{background:rgba(56,189,248,.14);color:#7dd3fc;font-weight:700}
                .g2-side main{background:#141724;padding:13px;display:grid;gap:8px;align-content:start}
                .g2-side h4{margin:0 0 4px;font-size:.84rem;color:#f8fafc}
                .g2-side .ph{height:64px;border-radius:10px;background:linear-gradient(135deg,#1f2740,#2b3350)}
                .g2-side .ph.short{height:34px}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_layout_two_column_form",
            name = "Formulario a Dos Columnas",
            category = LibraryCategory.LAYOUT.name,
            description = "Layout de campos agrupados en dos columnas con campo de ancho completo.",
            variantTag = "2 Cols",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-two"><h4>Nuevo proyecto</h4><div class="grid"><label>Nombre<input value="Landing SaaS" /></label><label>Tipo<select><option>Landing</option><option>Dashboard</option></select></label><label>Idioma<select><option>Español</option><option>Inglés</option></select></label><label>Plataforma<select><option>Web &amp; APK</option></select></label><label class="full">Descripción<textarea rows="2">Web de lanzamiento con precios y testimonios.</textarea></label></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-two{max-width:460px;padding:16px;border-radius:14px;background:#141724;border:1px solid #242a3d;font-family:system-ui,sans-serif}
                .g2-two h4{margin:0 0 12px;font-size:.88rem;color:#f8fafc}
                .g2-two .grid{display:grid;grid-template-columns:1fr 1fr;gap:11px}
                .g2-two label{display:grid;gap:4px;font-size:.68rem;font-weight:700;color:#94a3b8}
                .g2-two label.full{grid-column:span 2}
                .g2-two input,.g2-two select,.g2-two textarea{padding:9px 10px;border-radius:9px;border:1px solid #2f374a;background:#0c0f18;color:#f8fafc;font-size:.8rem;font-family:inherit;resize:vertical}
                .g2-two input:focus,.g2-two select:focus,.g2-two textarea:focus{outline:none;border-color:#ff6b1a}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_layout_split_50_editorial",
            name = "Split 50/50 Editorial",
            category = LibraryCategory.LAYOUT.name,
            description = "Mitad imagen a sangre y mitad texto, para páginas de campaña.",
            variantTag = "Split 50",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-media50"><div class="img"></div><div class="txt"><span class="eyebrow">COLECCIÓN</span><h4>Estructuras que sostienen el contenido</h4><p>Un layout de dos mitades que da el mismo peso a imagen y mensaje.</p><button>Ver más</button></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-media50{display:grid;grid-template-columns:1fr 1fr;max-width:520px;margin:16px;border-radius:14px;overflow:hidden;border:1px solid #242a3d}
                @media (max-width:520px){.g2-media50{grid-template-columns:1fr}}
                .g2-media50 .img{min-height:170px;background:linear-gradient(150deg,#0ea5e9,#312e81 60%,#7c3aed)}
                .g2-media50 .txt{padding:18px;background:#141724;display:grid;align-content:center;gap:7px}
                .g2-media50 .eyebrow{font-size:.62rem;letter-spacing:.14em;font-weight:800;color:#ff8c5a}
                .g2-media50 h4{margin:0;font-size:1rem;line-height:1.25;color:#f8fafc}
                .g2-media50 p{margin:0;font-size:.76rem;color:#94a3b8;line-height:1.55}
                .g2-media50 button{justify-self:start;margin-top:4px;border:0;border-radius:9px;padding:9px 14px;background:#ff6b1a;color:#fff;font-weight:800;font-size:.74rem;cursor:pointer}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_layout_three_col_features",
            name = "3 Columnas de Beneficios",
            category = LibraryCategory.LAYOUT.name,
            description = "Tres bloques iguales con icono, título y texto para listar ventajas.",
            variantTag = "3 Cols",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-three"><article><span>&#9881;</span><h4>Configúralo una vez</h4><p>Tokens y reglas compartidas por todo el equipo.</p></article><article><span>&#9889;</span><h4>Genera en segundos</h4><p>Cinco agentes en paralelo sobre tu brief.</p></article><article><span>&#128737;</span><h4>Revisa sin miedo</h4><p>QA automático de accesibilidad y responsividad.</p></article></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-three{display:grid;grid-template-columns:repeat(3,1fr);gap:12px;padding:18px;max-width:700px}
                @media (max-width:600px){.g2-three{grid-template-columns:1fr}}
                .g2-three article{background:#141724;border:1px solid #242a3d;border-radius:14px;padding:14px;display:grid;gap:6px;align-content:start}
                .g2-three span{font-size:1.15rem}
                .g2-three h4{margin:0;font-size:.84rem;color:#f8fafc;line-height:1.3}
                .g2-three p{margin:0;font-size:.74rem;color:#94a3b8;line-height:1.5}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_layout_divider_sections",
            name = "Secciones con Divisores Etiquetados",
            category = LibraryCategory.LAYOUT.name,
            description = "Bloques de contenido separados por líneas con etiqueta central.",
            variantTag = "Dividers",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-divs"><section><h5>Cuenta</h5><p>Correo, contraseña y verificación en dos pasos.</p></section><div class="div"><i>Avanzado</i></div><section><h5>Privacidad</h5><p>Control de datos, exportación y eliminación.</p></section><div class="div"><i>Peligro</i></div><section class="danger"><h5>Eliminar cuenta</h5><p>Esta acción no se puede deshacer.</p></section></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-divs{max-width:420px;padding:16px;display:grid;gap:4px;font-family:system-ui,sans-serif}
                .g2-divs section h5{margin:0 0 3px;font-size:.84rem;color:#f8fafc}
                .g2-divs section p{margin:0;font-size:.74rem;color:#94a3b8;line-height:1.5}
                .g2-divs .div{display:flex;align-items:center;gap:10px;margin:12px 0}
                .g2-divs .div::before,.g2-divs .div::after{content:"";flex:1;height:1px;background:#2a3147}
                .g2-divs .div i{font-style:normal;font-size:.62rem;letter-spacing:.1em;text-transform:uppercase;color:#64748b;font-weight:800}
                .g2-divs .danger h5{color:#f87171}
                .g2-divs .danger p{color:#fca5a5}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_layout_masonry_notes",
            name = "Masonry de Notas Cortas",
            category = LibraryCategory.LAYOUT.name,
            description = "Columnas tipo Pinterest con tarjetas de alturas variables.",
            variantTag = "Masonry",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-mas"><article style="background:linear-gradient(150deg,#ff6b1a,#b84400)"><strong>Prioridad alta</strong><p>Revisar contraste del hero.</p></article><article><strong>Idea</strong><p>Añadir comparador de planes.</p></article><article style="background:#1b2540"><strong>Nota</strong><p>El componente de precios necesita un toggle mensual/anual.</p></article><article><strong>Bug</strong><p>El dock flota sobre el footer en 375px.</p></article></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-mas{columns:2;column-gap:9px;padding:16px;max-width:420px;font-family:system-ui,sans-serif}
                .g2-mas article{break-inside:avoid;margin-bottom:9px;padding:12px;border-radius:12px;background:#141724;border:1px solid #242a3d}
                .g2-mas strong{display:block;font-size:.76rem;color:#f8fafc;margin-bottom:3px}
                .g2-mas p{margin:0;font-size:.72rem;color:#cbd5e1;line-height:1.5}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_layout_scroll_snap_cards",
            name = "Carrusel con Scroll Snap",
            category = LibraryCategory.LAYOUT.name,
            description = "Fila horizontal de tarjetas con ajuste magnético al deslizar.",
            variantTag = "Snap",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-snap"><div class="row"><article><span>01</span><h5>Explora</h5></article><article><span>02</span><h5>Personaliza</h5></article><article><span>03</span><h5>Publica</h5></article><article><span>04</span><h5>Mide</h5></article></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-snap{padding:16px;max-width:460px;width:100%;overflow:hidden}
                .g2-snap .row{display:flex;gap:10px;overflow-x:auto;scroll-snap-type:x mandatory;padding-bottom:4px;scrollbar-width:none}
                .g2-snap .row::-webkit-scrollbar{display:none}
                .g2-snap article{flex:0 0 62%;scroll-snap-align:start;min-height:110px;border-radius:14px;padding:13px;display:grid;align-content:space-between;
                background:linear-gradient(150deg,#1b2030,#141724);border:1px solid #242a3d}
                .g2-snap span{font-family:ui-monospace,monospace;font-size:.66rem;color:#ff8c5a}
                .g2-snap h5{margin:0;font-size:.86rem;color:#f8fafc}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_layout_empty_scaffold",
            name = "Scaffold con Estados de Carga",
            category = LibraryCategory.LAYOUT.name,
            description = "Estructura de pantalla con esqueleto de carga y mensaje de vacío.",
            variantTag = "Scaffold",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-scaf"><div class="sk"><i></i><i></i><i class="sq"></i><i></i></div><div class="empty"><strong>Sin resultados</strong><p>Ajusta los filtros para ver más diseños.</p><button>Limpiar filtros</button></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-scaf{max-width:380px;margin:16px;padding:16px;border-radius:14px;background:#141724;border:1px solid #242a3d;font-family:system-ui,sans-serif;display:grid;gap:14px}
                .g2-scaf .sk{display:grid;gap:7px}
                .g2-scaf .sk i{height:9px;border-radius:5px;background:linear-gradient(100deg,#1c2130 30%,#283044 50%,#1c2130 70%);background-size:220% 100%;
                animation:g2sh 1.4s infinite linear}
                .g2-scaf .sk i:first-child{width:55%}
                .g2-scaf .sk .sq{height:64px;border-radius:10px}
                @keyframes g2sh{0%{background-position:120% 0}100%{background-position:-120% 0}}
                .g2-scaf .empty{text-align:center;padding:8px 0 2px;border-top:1px solid #242a3d}
                .g2-scaf strong{display:block;font-size:.84rem;color:#f8fafc;margin-top:10px}
                .g2-scaf p{margin:3px 0 10px;font-size:.74rem;color:#94a3b8}
                .g2-scaf button{border:1px solid #2f374a;background:#171b28;color:#cbd5e1;border-radius:9px;padding:8px 13px;font-size:.74rem;font-weight:700;cursor:pointer}
            """.trimIndent()
        )

    )

    val dashboardDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g2_dash_funnel",
            name = "Embudo de Conversión",
            category = LibraryCategory.DASHBOARD.name,
            description = "Embudo con etapas decrecientes y porcentaje de caída por paso.",
            variantTag = "Funnel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-funnel"><h4>Embudo de conversión</h4><div class="st"><span>Visitas</span><i class="a" style="width:100%"></i><b>24.8k</b></div><div class="st"><span>Registro</span><i class="b" style="width:64%"></i><b>15.9k</b></div><div class="st"><span>Activos</span><i class="c" style="width:38%"></i><b>9.4k</b></div><div class="st"><span>Pago</span><i class="d" style="width:17%"></i><b>4.2k</b></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-funnel{max-width:380px;margin:16px;padding:16px;border-radius:16px;background:#141724;border:1px solid #242a3d;font-family:system-ui,sans-serif}
                .g2-funnel h4{margin:0 0 12px;font-size:.86rem;color:#f8fafc}
                .g2-funnel .st{display:grid;grid-template-columns:64px 1fr 46px;align-items:center;gap:8px;margin-bottom:8px}
                .g2-funnel span{font-size:.72rem;color:#94a3b8}
                .g2-funnel i{display:block;height:20px;border-radius:6px}
                .g2-funnel i.a{background:linear-gradient(90deg,#ff6b1a,#ff9e3d)}
                .g2-funnel i.b{background:linear-gradient(90deg,#38bdf8,#7dd3fc)}
                .g2-funnel i.c{background:linear-gradient(90deg,#a78bfa,#c4b5fd)}
                .g2-funnel i.d{background:linear-gradient(90deg,#34d399,#6ee7b7)}
                .g2-funnel b{font-size:.72rem;color:#f8fafc;text-align:right;font-variant-numeric:tabular-nums}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_dash_area_chart",
            name = "Gráfico de Área con Eje",
            category = LibraryCategory.DASHBOARD.name,
            description = "Serie temporal en SVG con relleno degradado y etiquetas de periodo.",
            variantTag = "Area",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-area"><header><div><small>Ingresos</small><strong>${'$'}62,480</strong></div><span class="up">+18.2%</span></header><svg viewBox="0 0 240 80" preserveAspectRatio="none"><defs><linearGradient id="g2ag" x1="0" y1="0" x2="0" y2="1"><stop offset="0%" stop-color="#38bdf8" stop-opacity=".55"/><stop offset="100%" stop-color="#38bdf8" stop-opacity="0"/></linearGradient></defs><path d="M0 62 L30 48 L60 54 L90 34 L120 40 L150 22 L180 28 L210 12 L240 16 L240 80 L0 80 Z" fill="url(#g2ag)"/><path d="M0 62 L30 48 L60 54 L90 34 L120 40 L150 22 L180 28 L210 12 L240 16" fill="none" stroke="#38bdf8" stroke-width="2"/></svg><footer><span>Jul</span><span>Ago</span><span>Sep</span><span>Oct</span></footer></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-area{max-width:400px;margin:16px;padding:16px;border-radius:16px;background:#141724;border:1px solid #242a3d;font-family:system-ui,sans-serif}
                .g2-area header{display:flex;align-items:flex-start;justify-content:space-between;margin-bottom:10px}
                .g2-area small{font-size:.72rem;color:#94a3b8}
                .g2-area strong{display:block;font-size:1.4rem;color:#f8fafc;letter-spacing:-.03em}
                .g2-area .up{font-size:.68rem;font-weight:800;color:#34d399;background:rgba(52,211,153,.14);padding:2px 7px;border-radius:999px}
                .g2-area svg{width:100%;height:80px;display:block;margin-bottom:6px}
                .g2-area footer{display:flex;justify-content:space-between;font-size:.64rem;color:#64748b;font-family:ui-monospace,monospace}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_dash_heatmap",
            name = "Mapa de Calor Semanal",
            category = LibraryCategory.DASHBOARD.name,
            description = "Rejilla de actividad por franja horaria con intensidad variable por celda.",
            variantTag = "Heatmap",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-heat"><h4>Actividad por hora</h4><div class="grid"><i style="--o:.15"></i><i style="--o:.3"></i><i style="--o:.55"></i><i style="--o:.8"></i><i style="--o:.4"></i><i style="--o:.95"></i><i style="--o:.25"></i><i style="--o:.7"></i><i style="--o:.45"></i><i style="--o:.9"></i><i style="--o:.2"></i><i style="--o:.6"></i><i style="--o:.35"></i><i style="--o:.85"></i><i style="--o:.5"></i><i style="--o:.1"></i><i style="--o:.75"></i><i style="--o:.65"></i><i style="--o:.3"></i><i style="--o:.55"></i><i style="--o:.9"></i><i style="--o:.4"></i><i style="--o:.2"></i><i style="--o:.8"></i></div><div class="leg"><small>menos</small><i style="--o:.15"></i><i style="--o:.4"></i><i style="--o:.7"></i><i style="--o:1"></i><small>más</small></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-heat{max-width:360px;margin:16px;padding:16px;border-radius:16px;background:#141724;border:1px solid #242a3d;font-family:system-ui,sans-serif}
                .g2-heat h4{margin:0 0 12px;font-size:.86rem;color:#f8fafc}
                .g2-heat .grid{display:grid;grid-template-columns:repeat(6,1fr);gap:5px;margin-bottom:10px}
                .g2-heat .grid i{aspect-ratio:1;border-radius:4px;background:rgba(255,107,26,var(--o))}
                .g2-heat .leg{display:flex;align-items:center;gap:5px;justify-content:flex-end}
                .g2-heat .leg small{font-size:.62rem;color:#64748b}
                .g2-heat .leg i{width:10px;height:10px;border-radius:3px;background:rgba(255,107,26,var(--o))}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_dash_progress_list",
            name = "Lista con Barras de Progreso",
            category = LibraryCategory.DASHBOARD.name,
            description = "Objetivos por área con porcentaje y barra de avance coloreada.",
            variantTag = "Goals",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-goals"><h4>Objetivos del trimestre</h4><div class="it"><span>MRR</span><b>82%</b><i><em class="a" style="width:82%"></em></i></div><div class="it"><span>Nuevos clientes</span><b>64%</b><i><em class="b" style="width:64%"></em></i></div><div class="it"><span>Retención</span><b>91%</b><i><em class="c" style="width:91%"></em></i></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-goals{max-width:370px;margin:16px;padding:16px;border-radius:16px;background:#141724;border:1px solid #242a3d;font-family:system-ui,sans-serif;display:grid;gap:11px}
                .g2-goals h4{margin:0 0 2px;font-size:.86rem;color:#f8fafc}
                .g2-goals .it{display:grid;grid-template-columns:1fr auto;gap:4px 8px}
                .g2-goals span{font-size:.74rem;color:#cbd5e1}
                .g2-goals b{font-size:.72rem;color:#f8fafc;font-variant-numeric:tabular-nums}
                .g2-goals i{grid-column:span 2;display:block;height:6px;border-radius:99px;background:#232a3c;overflow:hidden}
                .g2-goals em{display:block;height:100%;border-radius:99px}
                .g2-goals em.a{background:linear-gradient(90deg,#ff6b1a,#ff9e3d)}
                .g2-goals em.b{background:linear-gradient(90deg,#38bdf8,#7dd3fc)}
                .g2-goals em.c{background:linear-gradient(90deg,#34d399,#6ee7b7)}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_dash_live_feed",
            name = "Feed de Eventos en Vivo",
            category = LibraryCategory.DASHBOARD.name,
            description = "Lista de eventos con punto pulsante de actividad reciente.",
            variantTag = "Live Feed",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-feed"><header><h4>En vivo</h4><span class="dot"></span></header><ul><li><i style="background:#34d399"></i><div><strong>Nuevo usuario</strong><small>hace 12 s · miami</small></div></li><li><i style="background:#38bdf8"></i><div><strong>Proyecto publicado</strong><small>hace 48 s</small></div></li><li><i style="background:#fbbf24"></i><div><strong>Pago recibido · ${'$'}29</strong><small>hace 2 min</small></div></li><li><i style="background:#f87171"></i><div><strong>Error 500 en /api/build</strong><small>hace 4 min</small></div></li></ul></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-feed{max-width:370px;margin:16px;padding:14px;border-radius:16px;background:#141724;border:1px solid #242a3d;font-family:system-ui,sans-serif}
                .g2-feed header{display:flex;align-items:center;gap:7px;margin-bottom:10px}
                .g2-feed h4{margin:0;font-size:.86rem;color:#f8fafc}
                .g2-feed .dot{width:7px;height:7px;border-radius:50%;background:#34d399;box-shadow:0 0 0 4px rgba(52,211,153,.18);animation:g2pulse2 1.8s infinite}
                @keyframes g2pulse2{50%{opacity:.4}}
                .g2-feed ul{list-style:none;margin:0;padding:0;display:grid;gap:9px}
                .g2-feed li{display:flex;gap:9px;align-items:flex-start}
                .g2-feed li i{width:7px;height:7px;border-radius:50%;margin-top:5px;flex:0 0 auto}
                .g2-feed strong{display:block;font-size:.76rem;color:#e2e8f0;font-weight:600}
                .g2-feed small{font-size:.66rem;color:#64748b;font-family:ui-monospace,monospace}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_dash_compare_table",
            name = "Tabla Comparativa Compacta",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tabla de dos periodos con diferencia y flechas de tendencia.",
            variantTag = "Compare",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-cmp"><h4>Este mes vs. anterior</h4><table><thead><tr><th></th><th>Actual</th><th>Prev.</th><th>Dif.</th></tr></thead><tbody><tr><td>Visitas</td><td>48.2k</td><td>41.6k</td><td class="pos">+16%</td></tr><tr><td>Registros</td><td>3.1k</td><td>3.4k</td><td class="neg">-9%</td></tr><tr><td>MRR</td><td>${'$'}18.9k</td><td>${'$'}15.2k</td><td class="pos">+24%</td></tr></tbody></table></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-cmp{max-width:400px;margin:16px;padding:16px;border-radius:16px;background:#141724;border:1px solid #242a3d;font-family:system-ui,sans-serif}
                .g2-cmp h4{margin:0 0 10px;font-size:.86rem;color:#f8fafc}
                .g2-cmp table{width:100%;border-collapse:collapse;font-size:.74rem}
                .g2-cmp th{text-align:right;font-size:.62rem;color:#64748b;font-weight:700;padding:5px 4px;text-transform:uppercase;letter-spacing:.06em}
                .g2-cmp th:first-child{text-align:left}
                .g2-cmp td{padding:8px 4px;text-align:right;color:#cbd5e1;border-top:1px solid #232a3c;font-variant-numeric:tabular-nums}
                .g2-cmp td:first-child{text-align:left;color:#f8fafc;font-weight:600}
                .g2-cmp .pos{color:#34d399}
                .g2-cmp .neg{color:#f87171}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_dash_spark_grid",
            name = "Cuadrícula de Mini KPIs",
            category = LibraryCategory.DASHBOARD.name,
            description = "Cuatro indicadores compactos con sparkline y valor principal.",
            variantTag = "Spark Grid",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-spark"><article><small>CTR</small><strong>3.4%</strong><svg viewBox="0 0 40 14"><polyline points="0,11 8,8 16,9 24,5 32,6 40,2" fill="none" stroke="#34d399" stroke-width="1.8"/></svg></article><article><small>Sesión</small><strong>2:18</strong><svg viewBox="0 0 40 14"><polyline points="0,8 8,10 16,6 24,7 32,4 40,5" fill="none" stroke="#38bdf8" stroke-width="1.8"/></svg></article><article><small>Rebote</small><strong>28%</strong><svg viewBox="0 0 40 14"><polyline points="0,4 8,6 16,5 24,9 32,8 40,11" fill="none" stroke="#f87171" stroke-width="1.8"/></svg></article><article><small>MRR</small><strong>${'$'}18k</strong><svg viewBox="0 0 40 14"><polyline points="0,12 8,9 16,10 24,6 32,5 40,3" fill="none" stroke="#ff9e3d" stroke-width="1.8"/></svg></article></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-spark{display:grid;grid-template-columns:repeat(2,1fr);gap:9px;padding:16px;max-width:360px}
                .g2-spark article{background:#141724;border:1px solid #242a3d;border-radius:12px;padding:11px}
                .g2-spark small{display:block;font-size:.66rem;color:#94a3b8}
                .g2-spark strong{display:block;font-size:1.05rem;color:#f8fafc;letter-spacing:-.02em;margin:1px 0 4px}
                .g2-spark svg{width:100%;height:14px;display:block}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_dash_segment_donut",
            name = "Donut de Segmentos con Leyenda",
            category = LibraryCategory.DASHBOARD.name,
            description = "Gráfico circular con porcentaje central y leyenda lateral.",
            variantTag = "Donut",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-donut"><div class="ring"><b>64%</b></div><ul><li><i style="background:#38bdf8"></i>Web <b>64%</b></li><li><i style="background:#ff9e3d"></i>APK <b>26%</b></li><li><i style="background:#a78bfa"></i>Otros <b>10%</b></li></ul></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-donut{display:flex;align-items:center;gap:16px;padding:16px;max-width:360px;border-radius:16px;background:#141724;border:1px solid #242a3d;font-family:system-ui,sans-serif}
                .g2-donut .ring{width:104px;height:104px;border-radius:50%;display:grid;place-items:center;flex:0 0 auto;
                background:conic-gradient(#38bdf8 0 64%,#ff9e3d 64% 90%,#a78bfa 90% 100%);position:relative}
                .g2-donut .ring::after{content:"";position:absolute;inset:19px;border-radius:50%;background:#141724}
                .g2-donut .ring b{position:relative;z-index:1;font-size:1rem;color:#f8fafc}
                .g2-donut ul{list-style:none;margin:0;padding:0;display:grid;gap:7px;font-size:.74rem;color:#cbd5e1;flex:1}
                .g2-donut li{display:flex;align-items:center;gap:6px}
                .g2-donut li b{margin-left:auto;color:#f8fafc;font-variant-numeric:tabular-nums}
                .g2-donut li i{width:9px;height:9px;border-radius:3px}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_dash_alerts_panel",
            name = "Panel de Alertas Priorizadas",
            category = LibraryCategory.DASHBOARD.name,
            description = "Bandeja de incidencias con severidad por color y acción rápida.",
            variantTag = "Alerts",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-alerts"><h4>Incidencias</h4><article class="hi"><span>Error</span><p>Build falló en el agente Dev (timeout 60s).</p><button>Reintentar</button></article><article class="md"><span>Aviso</span><p>Contraste bajo detectado en 3 componentes.</p><button>Revisar</button></article><article class="lo"><span>Info</span><p>Catálogo actualizado · 120 piezas nuevas.</p></article></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-alerts{max-width:390px;margin:16px;padding:16px;border-radius:16px;background:#141724;border:1px solid #242a3d;font-family:system-ui,sans-serif;display:grid;gap:9px}
                .g2-alerts h4{margin:0 0 3px;font-size:.86rem;color:#f8fafc}
                .g2-alerts article{border-radius:11px;padding:10px;border:1px solid;display:grid;gap:5px}
                .g2-alerts .hi{background:rgba(248,113,113,.09);border-color:rgba(248,113,113,.3)}
                .g2-alerts .md{background:rgba(251,191,36,.08);border-color:rgba(251,191,36,.28)}
                .g2-alerts .lo{background:rgba(56,189,248,.08);border-color:rgba(56,189,248,.25)}
                .g2-alerts span{font-size:.6rem;font-weight:900;letter-spacing:.1em;text-transform:uppercase}
                .g2-alerts .hi span{color:#f87171}
                .g2-alerts .md span{color:#fbbf24}
                .g2-alerts .lo span{color:#38bdf8}
                .g2-alerts p{margin:0;font-size:.74rem;color:#e2e8f0;line-height:1.45}
                .g2-alerts button{justify-self:start;border:0;border-radius:7px;padding:5px 10px;font-size:.68rem;font-weight:800;cursor:pointer;
                background:#ff6b1a;color:#fff}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_dash_balance_card",
            name = "Tarjeta de Balance con Acciones",
            category = LibraryCategory.DASHBOARD.name,
            description = "Saldo principal, variación mensual y accesos rápidos de transferencia.",
            variantTag = "Balance",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="g2-bal"><div class="hd"><small>Balance total</small><span>USD</span></div><strong>${'$'}12,480.50</strong><p class="delta">+${'$'}420.30 este mes</p><div class="acts"><button>Enviar</button><button>Recibir</button><button>Historial</button></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g2-bal{max-width:360px;margin:16px;padding:18px;border-radius:18px;color:#fff;font-family:system-ui,sans-serif;
                background:linear-gradient(140deg,#3b1e6b,#5b21b6 45%,#1e3a8a);box-shadow:0 20px 44px -26px #000}
                .g2-bal .hd{display:flex;justify-content:space-between;align-items:center;margin-bottom:4px}
                .g2-bal small{font-size:.72rem;opacity:.8}
                .g2-bal .hd span{font-size:.62rem;font-family:ui-monospace,monospace;opacity:.75;border:1px solid rgba(255,255,255,.35);border-radius:6px;padding:1px 6px}
                .g2-bal>strong{display:block;font-size:1.9rem;letter-spacing:-.035em;font-variant-numeric:tabular-nums}
                .g2-bal .delta{margin:3px 0 16px;font-size:.72rem;color:#6ee7b7}
                .g2-bal .acts{display:grid;grid-template-columns:repeat(3,1fr);gap:7px}
                .g2-bal .acts button{border:1px solid rgba(255,255,255,.28);background:rgba(255,255,255,.12);color:#fff;border-radius:10px;
                padding:9px 0;font-size:.7rem;font-weight:800;cursor:pointer}
            """.trimIndent()
        )

    )

    val widgetDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g2_widget_confirm_modal",
            name = "Modal de Confirmación",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Diálogo centrado con icono, mensaje y dos acciones contrapuestas.",
            variantTag = "Confirm",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-modal"><div class="ic">&#9888;</div><h4>¿Eliminar componente?</h4><p>«Tarjeta de Precios» se quitará de tu biblioteca. Podrás deshacerlo durante 8 segundos.</p><div class="row"><button class="ghost">Cancelar</button><button class="danger">Eliminar</button></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-modal{max-width:330px;margin:16px;padding:20px;border-radius:18px;background:#1a1f2e;border:1px solid #333a4d;
                box-shadow:0 30px 60px -30px #000;font-family:system-ui,sans-serif;text-align:center}
                .g2-modal .ic{width:44px;height:44px;margin:0 auto 12px;border-radius:50%;display:grid;place-items:center;font-size:1.2rem;
                background:rgba(248,113,113,.14);border:1px solid rgba(248,113,113,.35)}
                .g2-modal h4{margin:0 0 6px;font-size:.92rem;color:#f8fafc}
                .g2-modal p{margin:0 0 16px;font-size:.76rem;color:#94a3b8;line-height:1.55}
                .g2-modal .row{display:flex;gap:8px}
                .g2-modal button{flex:1;padding:10px;border-radius:10px;font-size:.78rem;font-weight:800;cursor:pointer;border:1px solid #3f4757;background:#232a3c;color:#e2e8f0}
                .g2-modal .danger{background:#f87171;border-color:#f87171;color:#2a0707}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_widget_bottom_sheet",
            name = "Bottom Sheet de Acciones",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Hoja inferior con lista de acciones y botón de cancelar.",
            variantTag = "Sheet",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-sheet"><span class="grab"></span><h4>Acciones del componente</h4><ul><li>Copiar snippet</li><li>Editar datos</li><li>Duplicar</li><li class="del">Eliminar</li></ul><button class="cancel">Cancelar</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-sheet{max-width:360px;margin:16px;padding:12px 14px 16px;border-radius:22px 22px 16px 16px;background:#1a1f2e;border:1px solid #333a4d;
                font-family:system-ui,sans-serif;box-shadow:0 -20px 50px -30px #000}
                .g2-sheet .grab{display:block;width:38px;height:4px;border-radius:99px;background:#3f4757;margin:0 auto 12px}
                .g2-sheet h4{margin:0 0 10px;font-size:.86rem;color:#f8fafc;text-align:center}
                .g2-sheet ul{list-style:none;margin:0 0 12px;padding:0;display:grid;gap:2px}
                .g2-sheet li{padding:11px 10px;border-radius:9px;font-size:.8rem;color:#e2e8f0;cursor:pointer}
                .g2-sheet li:hover{background:#232a3c}
                .g2-sheet li.del{color:#fca5a5}
                .g2-sheet .cancel{width:100%;padding:11px;border-radius:11px;border:1px solid #3f4757;background:transparent;color:#cbd5e1;font-weight:800;font-size:.78rem;cursor:pointer}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_widget_toast_undo",
            name = "Aviso con Deshacer",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Snackbar de acción realizada con botón deshacer y cuenta atrás visual.",
            variantTag = "Undo",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-undo"><span class="ok">&#10003;</span><p>Componente eliminado</p><button onclick="this.textContent='Restaurado';this.disabled=true">Deshacer <i></i></button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-undo{display:flex;align-items:center;gap:10px;padding:11px 13px;border-radius:12px;background:#242a3a;border:1px solid #3f4757;
                max-width:390px;margin:16px;font-family:system-ui,sans-serif;box-shadow:0 18px 40px -24px #000}
                .g2-undo .ok{color:#34d399;font-size:.95rem}
                .g2-undo p{margin:0;flex:1;font-size:.78rem;color:#e2e8f0}
                .g2-undo button{position:relative;overflow:hidden;border:1px solid rgba(255,158,61,.45);background:transparent;color:#ff9e3d;
                border-radius:8px;padding:6px 11px;font-size:.72rem;font-weight:800;cursor:pointer}
                .g2-undo button i{position:absolute;left:0;bottom:0;height:2px;background:#ff9e3d;animation:g2count 8s linear forwards}
                @keyframes g2count{from{width:100%}to{width:0}}
                .g2-undo button:disabled{color:#34d399;border-color:rgba(52,211,153,.4)}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_widget_onboarding_steps",
            name = "Onboarding con Pasos y Omitir",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Ventana de bienvenida por pasos con indicador y avance guiado.",
            variantTag = "Onboarding",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-onb"><div class="dots"><i class="on"></i><i></i><i></i></div><div class="art">&#10022;</div><h4>Diseña con agentes</h4><p>Describe tu idea y cinco agentes la convierten en código listo para publicar.</p><div class="row"><button class="skip">Omitir</button><button class="next">Siguiente</button></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-onb{max-width:330px;margin:16px;padding:20px;border-radius:18px;background:#141724;border:1px solid #2a3147;font-family:system-ui,sans-serif;text-align:center}
                .g2-onb .dots{display:flex;gap:6px;justify-content:center;margin-bottom:14px}
                .g2-onb .dots i{width:7px;height:7px;border-radius:99px;background:#3f4757}
                .g2-onb .dots i.on{width:20px;background:#ff6b1a}
                .g2-onb .art{width:64px;height:64px;margin:0 auto 12px;border-radius:20px;display:grid;place-items:center;font-size:1.5rem;
                background:linear-gradient(135deg,#ff9e3d,#7c3aed);color:#fff}
                .g2-onb h4{margin:0 0 6px;font-size:.9rem;color:#f8fafc}
                .g2-onb p{margin:0 0 16px;font-size:.76rem;color:#94a3b8;line-height:1.55}
                .g2-onb .row{display:flex;gap:8px}
                .g2-onb button{flex:1;padding:10px;border-radius:10px;font-size:.76rem;font-weight:800;cursor:pointer;border:1px solid #2f374a;background:transparent;color:#cbd5e1}
                .g2-onb .next{background:#ff6b1a;border-color:#ff6b1a;color:#fff}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_widget_timer_countdown",
            name = "Cuenta Atrás de Oferta",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Temporizador regresivo con bloques de horas, minutos y segundos.",
            variantTag = "Countdown",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-cd"><p>La oferta termina en</p><div class="blocks"><div><b class="h">01</b><small>horas</small></div><div><b class="m">45</b><small>min</small></div><div><b class="s">30</b><small>seg</small></div></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-cd{max-width:300px;margin:16px;padding:16px;border-radius:16px;background:linear-gradient(140deg,rgba(255,107,26,.16),rgba(124,58,237,.14));
                border:1px solid rgba(255,158,61,.32);font-family:system-ui,sans-serif;text-align:center}
                .g2-cd p{margin:0 0 10px;font-size:.76rem;color:#cbd5e1}
                .g2-cd .blocks{display:flex;gap:7px;justify-content:center}
                .g2-cd .blocks div{background:rgba(8,9,13,.62);border:1px solid #333a4d;border-radius:10px;padding:8px 12px;min-width:62px}
                .g2-cd b{display:block;font-size:1.25rem;color:#fff;font-variant-numeric:tabular-nums;letter-spacing:-.02em}
                .g2-cd small{font-size:.6rem;color:#94a3b8;text-transform:uppercase;letter-spacing:.08em}
            """.trimIndent(),
            jsSnippet = """
                var g2t=3600+45*60+30;setInterval(function(){g2t=Math.max(0,g2t-1);var p=function(n){return (n<10?'0':'')+n;};var box=document.querySelector('.g2-cd');if(!box)return;box.querySelector('.h').textContent=p(Math.floor(g2t/3600));box.querySelector('.m').textContent=p(Math.floor(g2t%3600/60));box.querySelector('.s').textContent=p(g2t%60);},1000);
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_widget_tooltip_popover",
            name = "Popover de Ayuda",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Globo informativo con flecha, título y enlace a documentación.",
            variantTag = "Popover",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-pop"><i class="arrow"></i><strong>¿Qué es un token visual?</strong><p>Es un valor reutilizable de color o espaciado. Cambiarlo actualiza todo el componente.</p><a href="#" onclick="return false">Leer más &#8599;</a></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-pop{position:relative;max-width:270px;margin:26px 16px 16px;padding:13px;border-radius:12px;background:#232a3c;border:1px solid #3f4757;
                font-family:system-ui,sans-serif;box-shadow:0 20px 40px -26px #000}
                .g2-pop .arrow{position:absolute;top:-6px;left:22px;width:11px;height:11px;background:#232a3c;border-left:1px solid #3f4757;border-top:1px solid #3f4757;transform:rotate(45deg)}
                .g2-pop strong{display:block;font-size:.78rem;color:#f8fafc;margin-bottom:4px}
                .g2-pop p{margin:0 0 8px;font-size:.72rem;color:#cbd5e1;line-height:1.5}
                .g2-pop a{font-size:.7rem;color:#38bdf8;text-decoration:none;font-weight:700}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_widget_skeleton_card",
            name = "Esqueleto de Carga Animado",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Placeholder con brillo para tarjetas mientras se generan los datos.",
            variantTag = "Skeleton",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-skel"><div class="th"></div><div class="l w70"></div><div class="l w90"></div><div class="l w50"></div><div class="row"><span></span><span></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-skel{max-width:260px;margin:16px;padding:12px;border-radius:14px;background:#141724;border:1px solid #242a3d}
                .g2-skel .th{height:74px;border-radius:10px;margin-bottom:10px;background:linear-gradient(100deg,#1c2130 30%,#2b3346 50%,#1c2130 70%);
                background-size:220% 100%;animation:g2shl 1.4s infinite linear}
                .g2-skel .l{height:9px;border-radius:5px;margin-bottom:7px;background:linear-gradient(100deg,#1c2130 30%,#2b3346 50%,#1c2130 70%);
                background-size:220% 100%;animation:g2shl 1.4s infinite linear}
                .g2-skel .w70{width:70%}
                .g2-skel .w90{width:90%}
                .g2-skel .w50{width:50%}
                .g2-skel .row{display:flex;gap:6px;margin-top:10px}
                .g2-skel .row span{flex:1;height:22px;border-radius:7px;background:#1c2130}
                @keyframes g2shl{0%{background-position:120% 0}100%{background-position:-120% 0}}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_widget_qr_share",
            name = "Caja para Compartir por QR",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Panel para compartir un enlace con QR y botón de copiar URL.",
            variantTag = "QR Share",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-qrs"><h4>Comparte este proyecto</h4><div class="qr"><svg viewBox="0 0 21 21" width="96" height="96"><rect width="21" height="21" fill="#fff"/><g fill="#0b0d14"><rect x="1" y="1" width="6" height="6"/><rect x="14" y="1" width="6" height="6"/><rect x="1" y="14" width="6" height="6"/><rect x="9" y="9" width="3" height="3"/><rect x="15" y="10" width="2" height="2"/><rect x="10" y="15" width="3" height="3"/><rect x="16" y="16" width="3" height="3"/></g><g fill="#fff"><rect x="2.5" y="2.5" width="3" height="3"/><rect x="15.5" y="2.5" width="3" height="3"/><rect x="2.5" y="15.5" width="3" height="3"/></g></svg></div><div class="link"><code>forge.app/p/8f2a</code><button onclick="this.textContent='Copiado'">Copiar</button></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-qrs{max-width:290px;margin:16px;padding:16px;border-radius:16px;background:#141724;border:1px solid #242a3d;font-family:system-ui,sans-serif;text-align:center}
                .g2-qrs h4{margin:0 0 12px;font-size:.84rem;color:#f8fafc}
                .g2-qrs .qr{display:inline-block;padding:8px;border-radius:12px;background:#fff;margin-bottom:12px}
                .g2-qrs .link{display:flex;align-items:center;gap:6px;padding:7px 8px;border-radius:9px;background:#0c0f18;border:1px solid #2f374a}
                .g2-qrs code{flex:1;font-family:ui-monospace,monospace;font-size:.72rem;color:#a5b4fc;text-align:left;overflow:hidden;text-overflow:ellipsis}
                .g2-qrs button{border:0;border-radius:6px;padding:5px 9px;background:#38bdf8;color:#042233;font-size:.66rem;font-weight:800;cursor:pointer}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_widget_command_hint",
            name = "Sugerencia de Atajo Flotante",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Aviso flotante que enseña un atajo de teclado con opción de cerrar.",
            variantTag = "Hint",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-hint"><span>&#8984;</span><div><strong>Atajo rápido</strong><p>Pulsa <kbd>Ctrl K</kbd> para abrir la paleta de comandos.</p></div><button onclick="this.parentElement.style.display='none'">&#10005;</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-hint{display:flex;align-items:center;gap:10px;max-width:330px;margin:16px;padding:11px 12px;border-radius:12px;
                background:rgba(56,189,248,.1);border:1px solid rgba(56,189,248,.32);font-family:system-ui,sans-serif}
                .g2-hint>span{width:30px;height:30px;border-radius:9px;background:rgba(56,189,248,.18);color:#7dd3fc;display:grid;place-items:center;font-size:.9rem;flex:0 0 auto}
                .g2-hint strong{display:block;font-size:.76rem;color:#e0f2fe}
                .g2-hint p{margin:1px 0 0;font-size:.7rem;color:#bae6fd;line-height:1.45}
                .g2-hint kbd{font-family:ui-monospace,monospace;font-size:.64rem;background:rgba(8,9,13,.5);border-radius:4px;padding:1px 4px;color:#e0f2fe}
                .g2-hint button{margin-left:auto;border:0;background:transparent;color:#7dd3fc;cursor:pointer;font-size:.8rem}
            """.trimIndent()
        ),

        LibraryComponent(
            id = "g2_widget_progress_modal",
            name = "Modal de Proceso por Pasos",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Diálogo de progreso con pasos marcados y estado en curso animado.",
            variantTag = "Progress",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="g2-pmodal"><div class="spin"></div><h4>Generando tu proyecto</h4><ul><li class="done">Arquitectura definida</li><li class="done">Sistema visual creado</li><li class="run">Escribiendo código...</li><li>Revisión QA</li></ul><button>Cancelar</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g2-pmodal{max-width:320px;margin:16px;padding:20px;border-radius:18px;background:#1a1f2e;border:1px solid #333a4d;font-family:system-ui,sans-serif;
                text-align:center;box-shadow:0 30px 60px -32px #000}
                .g2-pmodal .spin{width:32px;height:32px;margin:0 auto 12px;border-radius:50%;border:3px solid #2f374a;border-top-color:#ff6b1a;animation:g2spin2 1s linear infinite}
                @keyframes g2spin2{to{transform:rotate(360deg)}}
                .g2-pmodal h4{margin:0 0 14px;font-size:.86rem;color:#f8fafc}
                .g2-pmodal ul{list-style:none;margin:0 0 14px;padding:0;display:grid;gap:7px;text-align:left}
                .g2-pmodal li{font-size:.74rem;color:#64748b;padding-left:20px;position:relative}
                .g2-pmodal li::before{content:"\25CB";position:absolute;left:0;color:#3f4757}
                .g2-pmodal li.done{color:#94a3b8}
                .g2-pmodal li.done::before{content:"\2713";color:#34d399}
                .g2-pmodal li.run{color:#ff9e3d;font-weight:700}
                .g2-pmodal li.run::before{content:"\25D0";color:#ff9e3d}
                .g2-pmodal button{width:100%;padding:10px;border-radius:10px;border:1px solid #3f4757;background:transparent;color:#cbd5e1;font-weight:800;font-size:.76rem;cursor:pointer}
            """.trimIndent()
        )

    )

    /** Todos los diseños de segunda generación, en orden de categoría. */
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

    /** Conteo por categoría para los filtros de la biblioteca. */
    val countByCategory: Map<LibraryCategory, Int> by lazy {
        all.groupingBy { it.parsedCategory() }.eachCount()
    }
}
