package com.example.model.catalog

import com.example.model.ComponentTargetPlatform
import com.example.model.LibraryCategory
import com.example.model.LibraryComponent

internal object LoginAndButtonsCatalog {
    val loginDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "login_card_classic",
            name = "Inicio de Sesión Clásico Email + Clave",
            category = LibraryCategory.LOGIN.name,
            description = "Tarjeta centrada con correo, contraseña, enlace de recuperación y validación básica.",
            variantTag = "Estándar",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <form class="fs-login-std" onsubmit="event.preventDefault(); document.getElementById('fsLogMsg1').textContent='Sesión iniciada ✓';">
                  <h2>Iniciar Sesión</h2>
                  <p>Accede a tu cuenta para continuar.</p>
                  <input type="email" placeholder="correo@ejemplo.com" required />
                  <input type="password" placeholder="Contraseña" required />
                  <button type="submit">Entrar</button>
                  <small id="fsLogMsg1"></small>
                </form>
            """.trimIndent(),
            cssSnippet = """
                .fs-login-std { max-width: 360px; margin: 16px auto; background: #151824; border: 1px solid #282d42; border-radius: 18px; padding: 22px; display: grid; gap: 10px; }
                .fs-login-std h2 { margin: 0; color: #f8fafc; font-size: 1.3rem; }
                .fs-login-std p { margin: 0 0 6px; color: #94a3b8; font-size: 0.86rem; }
                .fs-login-std input { background: #0c0f18; border: 1px solid #2d3448; color: #f8fafc; padding: 11px 12px; border-radius: 10px; }
                .fs-login-std button { background: #ff6b2c; color: #fff; border: none; padding: 12px; border-radius: 12px; font-weight: 700; cursor: pointer; }
                .fs-login-std small { color: #34d399; min-height: 16px; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "login_apk_biometric",
            name = "Acceso APK con Huella / PIN Rápido",
            category = LibraryCategory.LOGIN.name,
            description = "Pantalla de desbloqueo móvil Android con botón biométrico y teclado numérico.",
            variantTag = "APK Bio",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-login-bio">
                  <div class="bio-icon">🔒</div>
                  <h3>Desbloquear Billetera</h3>
                  <p>Usa tu huella digital o ingresa tu PIN.</p>
                  <button type="button" class="bio-btn" onclick="this.textContent='Huella verificada ✓'">Usar Huella Digital</button>
                  <button type="button" class="pin-link">Ingresar PIN de 4 dígitos</button>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-login-bio { max-width: 340px; margin: 12px auto; padding: 26px 20px; background: #121622; border-radius: 24px; border: 1px solid #2a314a; text-align: center; display: grid; gap: 10px; }
                .bio-icon { width: 56px; height: 56px; margin: 0 auto; border-radius: 50%; background: rgba(56, 189, 248, 0.16); display: grid; place-items: center; font-size: 1.5rem; }
                .fs-login-bio h3 { margin: 0; color: #f8fafc; }
                .fs-login-bio p { margin: 0 0 8px; color: #94a3b8; font-size: 0.86rem; }
                .bio-btn { background: #38bdf8; color: #082f49; border: none; padding: 12px; border-radius: 14px; font-weight: 800; cursor: pointer; }
                .pin-link { background: transparent; color: #cbd5e1; border: 1px solid #334155; padding: 10px; border-radius: 14px; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "login_social_oauth",
            name = "Login Social (Google, GitHub, Correo)",
            category = LibraryCategory.LOGIN.name,
            description = "Acceso moderno con proveedores OAuth arriba y divisor hacia formulario tradicional.",
            variantTag = "OAuth",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-login-oauth">
                  <h3>Bienvenido de nuevo</h3>
                  <button type="button" class="oauth-btn">Continuar con Google</button>
                  <button type="button" class="oauth-btn">Continuar con GitHub</button>
                  <div class="oauth-div"><span>o con correo</span></div>
                  <input type="email" placeholder="nombre@empresa.com" />
                  <button type="button" class="oauth-submit">Siguiente</button>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-login-oauth { max-width: 370px; margin: 14px auto; padding: 22px; background: #141724; border: 1px solid #282d42; border-radius: 18px; display: grid; gap: 10px; }
                .fs-login-oauth h3 { margin: 0 0 4px; color: #f8fafc; text-align: center; }
                .oauth-btn { background: #1e293b; color: #f8fafc; border: 1px solid #334155; padding: 11px; border-radius: 12px; font-weight: 600; cursor: pointer; }
                .oauth-div { text-align: center; color: #64748b; font-size: 0.78rem; margin: 4px 0; }
                .fs-login-oauth input { background: #0c0f18; border: 1px solid #2d3448; color: #f8fafc; padding: 11px; border-radius: 10px; }
                .oauth-submit { background: #ff6b2c; color: #fff; border: none; padding: 11px; border-radius: 12px; font-weight: 700; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "login_otp_verification",
            name = "Verificación OTP de 4/6 Dígitos",
            category = LibraryCategory.LOGIN.name,
            description = "Pantalla de código de verificación por SMS o correo ideal para autenticación en APKs.",
            variantTag = "OTP 2FA",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-login-otp">
                  <h3>Código de Verificación</h3>
                  <p>Introduce el código enviado a tu dispositivo.</p>
                  <div class="otp-boxes"><input maxlength="1" value="4"/><input maxlength="1" value="8"/><input maxlength="1" value="2"/><input maxlength="1" placeholder="•"/></div>
                  <button type="button" onclick="this.textContent='Verificado ✓'">Confirmar Código</button>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-login-otp { max-width: 340px; margin: 14px auto; padding: 22px; background: #141724; border-radius: 18px; border: 1px solid #282d42; text-align: center; display: grid; gap: 12px; }
                .fs-login-otp h3 { margin: 0; color: #f8fafc; }
                .fs-login-otp p { margin: 0; color: #94a3b8; font-size: 0.85rem; }
                .otp-boxes { display: flex; justify-content: center; gap: 10px; }
                .otp-boxes input { width: 46px; height: 52px; text-align: center; font-size: 1.3rem; font-weight: 800; background: #0b0e17; color: #f8fafc; border: 1.5px solid #38bdf8; border-radius: 12px; }
                .fs-login-otp button { background: #34d399; color: #052e16; border: none; padding: 12px; border-radius: 12px; font-weight: 800; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "login_split_saas",
            name = "Login Split Web (Marca + Formulario)",
            category = LibraryCategory.LOGIN.name,
            description = "Pantalla dividida para aplicaciones web SaaS con panel lateral de beneficios.",
            variantTag = "Split Web",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-login-split">
                  <div class="split-brand"><strong>TallerCloud</strong><p>Gestiona proyectos y despliegues en equipo.</p></div>
                  <form class="split-form" onsubmit="event.preventDefault();"><h3>Acceso al Panel</h3><input type="email" placeholder="Correo"/><input type="password" placeholder="Clave"/><button type="submit">Entrar</button></form>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-login-split { display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); border-radius: 18px; overflow: hidden; border: 1px solid #282d42; }
                .split-brand { background: linear-gradient(135deg, #7c3aed, #1e1b4b); padding: 24px; color: #fff; display: flex; flex-direction: column; justify-content: center; }
                .split-brand strong { font-size: 1.35rem; margin-bottom: 6px; }
                .split-form { background: #141724; padding: 22px; display: grid; gap: 10px; }
                .split-form h3 { margin: 0; color: #f8fafc; }
                .split-form input { background: #0c0f18; border: 1px solid #2d3448; color: #f8fafc; padding: 10px; border-radius: 10px; }
                .split-form button { background: #ff6b2c; color: #fff; border: none; padding: 10px; border-radius: 10px; font-weight: 700; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "login_magic_link",
            name = "Acceso Sin Contraseña (Magic Link)",
            category = LibraryCategory.LOGIN.name,
            description = "Login minimalista de un solo campo que envía un enlace mágico de acceso al correo.",
            variantTag = "Magic Link",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <form class="fs-login-magic" onsubmit="event.preventDefault(); this.querySelector('span').textContent='Enlace enviado a tu bandeja ✉️';">
                  <h3>Entra sin contraseña</h3>
                  <input type="email" placeholder="tu@correo.com" required />
                  <button type="submit">Enviar Enlace Mágico</button>
                  <span></span>
                </form>
            """.trimIndent(),
            cssSnippet = """
                .fs-login-magic { max-width: 360px; margin: 12px auto; padding: 20px; background: #151824; border-radius: 18px; border: 1px solid #282d42; display: grid; gap: 10px; }
                .fs-login-magic h3 { margin: 0; color: #f8fafc; }
                .fs-login-magic input { background: #0c0f18; border: 1px solid #2d3448; color: #f8fafc; padding: 11px; border-radius: 10px; }
                .fs-login-magic button { background: #a78bfa; color: #0f172a; border: none; padding: 11px; border-radius: 10px; font-weight: 800; cursor: pointer; }
                .fs-login-magic span { color: #34d399; font-size: 0.82rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "login_glassmorphism",
            name = "Login Glassmorphism Translúcido",
            category = LibraryCategory.LOGIN.name,
            description = "Tarjeta translúcida flotante con borde brillante y efecto de vidrio esmerilado.",
            variantTag = "Glass",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-login-glass-bg">
                  <form class="fs-login-glass" onsubmit="event.preventDefault();">
                    <h3>Portal Privado</h3>
                    <input type="text" placeholder="Usuario" />
                    <input type="password" placeholder="Contraseña" />
                    <button type="submit">Acceder</button>
                  </form>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-login-glass-bg { padding: 24px; border-radius: 18px; background: radial-gradient(circle at top left, rgba(255,107,44,0.35), transparent 55%), #0c0e18; }
                .fs-login-glass { max-width: 320px; margin: 0 auto; padding: 20px; border-radius: 18px; background: rgba(255,255,255,0.06); backdrop-filter: blur(14px); border: 1px solid rgba(255,255,255,0.16); display: grid; gap: 10px; }
                .fs-login-glass h3 { margin: 0; color: #fff; text-align: center; }
                .fs-login-glass input { background: rgba(15,23,42,0.7); border: 1px solid rgba(255,255,255,0.18); color: #fff; padding: 10px; border-radius: 10px; }
                .fs-login-glass button { background: #ff6b2c; color: #fff; border: none; padding: 11px; border-radius: 10px; font-weight: 700; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "login_tab_signin_signup",
            name = "Auth Dual: Iniciar Sesión / Registro",
            category = LibraryCategory.LOGIN.name,
            description = "Pestañas interactivas JS para alternar entre Iniciar Sesión y Crear Cuenta.",
            variantTag = "Tabs JS",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-auth-tabs">
                  <div class="auth-switch">
                    <button type="button" id="tabSignIn" class="active">Entrar</button>
                    <button type="button" id="tabSignUp">Crear Cuenta</button>
                  </div>
                  <input type="email" placeholder="Correo electrónico" />
                  <input type="password" placeholder="Contraseña" />
                  <button type="button" id="authActionBtn" class="auth-go">Iniciar Sesión</button>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-auth-tabs { max-width: 360px; margin: 12px auto; padding: 20px; background: #141724; border-radius: 18px; border: 1px solid #282d42; display: grid; gap: 10px; }
                .auth-switch { display: grid; grid-template-columns: 1fr 1fr; gap: 6px; background: #0c0f18; padding: 4px; border-radius: 12px; }
                .auth-switch button { background: transparent; border: none; color: #94a3b8; padding: 8px; border-radius: 9px; font-weight: 700; cursor: pointer; }
                .auth-switch button.active { background: #ff6b2c; color: #fff; }
                .fs-auth-tabs input { background: #0c0f18; border: 1px solid #2d3448; color: #f8fafc; padding: 10px; border-radius: 10px; }
                .auth-go { background: #38bdf8; color: #082f49; border: none; padding: 11px; border-radius: 10px; font-weight: 800; cursor: pointer; }
            """.trimIndent(),
            jsSnippet = """
                const tIn = document.getElementById('tabSignIn');
                const tUp = document.getElementById('tabSignUp');
                const btn = document.getElementById('authActionBtn');
                if (tIn && tUp && btn) {
                  tIn.onclick = () => { tIn.classList.add('active'); tUp.classList.remove('active'); btn.textContent = 'Iniciar Sesión'; };
                  tUp.onclick = () => { tUp.classList.add('active'); tIn.classList.remove('active'); btn.textContent = 'Registrarme'; };
                }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "login_forgot_password",
            name = "Recuperar Contraseña",
            category = LibraryCategory.LOGIN.name,
            description = "Flujo limpio para restablecer contraseña con confirmación inmediata.",
            variantTag = "Reset",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <form class="fs-login-reset" onsubmit="event.preventDefault(); this.querySelector('p').textContent='Instrucciones enviadas ✓';">
                  <h3>¿Olvidaste tu clave?</h3>
                  <p>Te enviaremos un enlace seguro de recuperación.</p>
                  <input type="email" placeholder="tu@correo.com" required />
                  <button type="submit">Restablecer</button>
                </form>
            """.trimIndent(),
            cssSnippet = """
                .fs-login-reset { max-width: 350px; margin: 12px auto; padding: 20px; background: #141724; border: 1px solid #282d42; border-radius: 16px; display: grid; gap: 10px; }
                .fs-login-reset h3 { margin: 0; color: #f8fafc; }
                .fs-login-reset p { margin: 0; color: #94a3b8; font-size: 0.85rem; }
                .fs-login-reset input { background: #0c0f18; border: 1px solid #2d3448; color: #f8fafc; padding: 10px; border-radius: 10px; }
                .fs-login-reset button { background: #ff6b2c; color: #fff; border: none; padding: 11px; border-radius: 10px; font-weight: 700; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "login_phone_sms_apk",
            name = "Login Móvil por Teléfono + Prefijo",
            category = LibraryCategory.LOGIN.name,
            description = "Registro o inicio rápido con código de país y número móvil para apps APK.",
            variantTag = "SMS APK",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-login-sms">
                  <h3>Ingresa tu teléfono</h3>
                  <div class="sms-row"><select aria-label="Prefijo"><option>+34</option><option>+52</option><option>+1</option></select><input type="tel" placeholder="600 123 456" /></div>
                  <button type="button">Enviar SMS</button>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-login-sms { max-width: 350px; margin: 12px auto; padding: 20px; background: #141724; border-radius: 20px; border: 1px solid #282d42; display: grid; gap: 12px; }
                .fs-login-sms h3 { margin: 0; color: #f8fafc; }
                .sms-row { display: flex; gap: 8px; }
                .sms-row select { background: #0c0f18; border: 1px solid #2d3448; color: #f8fafc; padding: 10px; border-radius: 10px; }
                .sms-row input { flex: 1; background: #0c0f18; border: 1px solid #2d3448; color: #f8fafc; padding: 10px; border-radius: 10px; }
                .fs-login-sms button { background: #34d399; color: #052e16; border: none; padding: 12px; border-radius: 12px; font-weight: 800; cursor: pointer; }
            """.trimIndent()
        )
    )

    val buttonDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "btn_gradient_cta",
            name = "Botón Primario Gradiente + Sombra",
            category = LibraryCategory.BUTTONS.name,
            description = "Botón de conversión principal con degradado cálido, elevación y feedback de clic.",
            variantTag = "CTA Glow",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-btn-wrap"><button class="fs-b-grad" onclick="this.textContent='¡Activado! ✓'">Comenzar Gratis</button></div>
            """.trimIndent(),
            cssSnippet = """
                .fs-btn-wrap { padding: 14px; }
                .fs-b-grad { background: linear-gradient(135deg, #ff6b2c, #f97316); color: #fff; border: none; padding: 13px 24px; border-radius: 14px; font-weight: 800; cursor: pointer; box-shadow: 0 10px 24px rgba(255,107,44,0.32); }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "btn_m3_filled_tonal",
            name = "Botones Material 3 (Filled, Tonal, Outlined)",
            category = LibraryCategory.BUTTONS.name,
            description = "Trío estándar de jerarquía Material Design 3 para pantallas APK y formularios web.",
            variantTag = "M3 Trio",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-b-m3">
                  <button class="m3-fill">Guardar</button>
                  <button class="m3-tonal">Editar</button>
                  <button class="m3-out">Cancelar</button>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-b-m3 { display: flex; flex-wrap: wrap; gap: 10px; padding: 14px; }
                .fs-b-m3 button { border-radius: 999px; padding: 11px 20px; font-weight: 700; cursor: pointer; min-height: 44px; }
                .m3-fill { background: #a78bfa; color: #1e1b4b; border: none; }
                .m3-tonal { background: rgba(167,139,250,0.18); color: #ddd6fe; border: none; }
                .m3-out { background: transparent; color: #cbd5e1; border: 1px solid #475569; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "btn_fab_extended_apk",
            name = "FAB Extendido Flotante APK",
            category = LibraryCategory.BUTTONS.name,
            description = "Botón de acción flotante Material 3 con icono + texto para creación rápida en móvil.",
            variantTag = "FAB APK",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-btn-wrap"><button class="fs-b-fab"><span>＋</span> Nuevo Proyecto</button></div>
            """.trimIndent(),
            cssSnippet = """
                .fs-b-fab { display: inline-flex; align-items: center; gap: 10px; background: #ff6b2c; color: #fff; border: none; padding: 14px 20px; border-radius: 16px; font-weight: 800; box-shadow: 0 12px 26px rgba(0,0,0,0.4); cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "btn_neon_cyber",
            name = "Botón Borde Neón Ciber",
            category = LibraryCategory.BUTTONS.name,
            description = "Botón oscuro con halo cian luminoso y efecto hover brillante.",
            variantTag = "Neón",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-btn-wrap"><button class="fs-b-neon">LANZAR SISTEMA</button></div>
            """.trimIndent(),
            cssSnippet = """
                .fs-b-neon { background: rgba(56,189,248,0.1); color: #38bdf8; border: 1.5px solid #38bdf8; padding: 12px 24px; border-radius: 10px; font-weight: 800; letter-spacing: 0.08em; box-shadow: 0 0 18px rgba(56,189,248,0.35); cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "btn_segmented_group",
            name = "Segmented Control Interactivo",
            category = LibraryCategory.BUTTONS.name,
            description = "Selector segmentado de 3 opciones con cambio de estado activo mediante JS.",
            variantTag = "Segmented",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-seg-group" id="fsSegGroup">
                  <button class="active" onclick="this.parentElement.querySelectorAll('button').forEach(b=>b.classList.remove('active')); this.classList.add('active');">Día</button>
                  <button onclick="this.parentElement.querySelectorAll('button').forEach(b=>b.classList.remove('active')); this.classList.add('active');">Semana</button>
                  <button onclick="this.parentElement.querySelectorAll('button').forEach(b=>b.classList.remove('active')); this.classList.add('active');">Mes</button>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-seg-group { display: inline-flex; background: #111420; border: 1px solid #2d3448; border-radius: 999px; padding: 4px; gap: 4px; }
                .fs-seg-group button { background: transparent; color: #94a3b8; border: none; padding: 8px 16px; border-radius: 999px; font-weight: 700; cursor: pointer; }
                .fs-seg-group button.active { background: #ff6b2c; color: #fff; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "btn_loading_spinner",
            name = "Botón con Estado Cargando",
            category = LibraryCategory.BUTTONS.name,
            description = "Botón interactivo que muestra indicador de carga al pulsarse y confirma al finalizar.",
            variantTag = "Loading JS",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-btn-wrap"><button class="fs-b-load" onclick="this.disabled=true; this.textContent='Guardando...'; setTimeout(()=>{this.disabled=false; this.textContent='Guardado ✓';}, 900);">Guardar Cambios</button></div>
            """.trimIndent(),
            cssSnippet = """
                .fs-b-load { background: #34d399; color: #052e16; border: none; padding: 12px 22px; border-radius: 12px; font-weight: 800; cursor: pointer; }
                .fs-b-load:disabled { opacity: 0.7; cursor: wait; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "btn_icon_circle_actions",
            name = "Botones Circulares de Acción Rápida",
            category = LibraryCategory.BUTTONS.name,
            description = "Grupo de iconos circulares táctiles (48dp) para reproducir, compartir y favoritos.",
            variantTag = "Icon Circle",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-b-circles">
                  <button aria-label="Favorito">♥</button>
                  <button class="main" aria-label="Reproducir">▶</button>
                  <button aria-label="Compartir">↗</button>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-b-circles { display: flex; gap: 12px; align-items: center; padding: 12px; }
                .fs-b-circles button { width: 48px; height: 48px; border-radius: 50%; border: 1px solid #334155; background: #151824; color: #f8fafc; font-size: 1.05rem; cursor: pointer; }
                .fs-b-circles button.main { background: #ff6b2c; border-color: #ff6b2c; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "btn_split_dropdown",
            name = "Botón Dividido (Split Action)",
            category = LibraryCategory.BUTTONS.name,
            description = "Botón principal combinado con disparador secundario desplegable para acciones de exportación.",
            variantTag = "Split",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-b-split"><button class="sp-main">Exportar APK</button><button class="sp-drop" aria-label="Más opciones">▾</button></div>
            """.trimIndent(),
            cssSnippet = """
                .fs-b-split { display: inline-flex; border-radius: 12px; overflow: hidden; border: 1px solid #ea580c; }
                .sp-main { background: #ff6b2c; color: #fff; border: none; padding: 11px 16px; font-weight: 700; cursor: pointer; }
                .sp-drop { background: #ea580c; color: #fff; border: none; border-left: 1px solid rgba(255,255,255,0.25); padding: 11px 12px; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "btn_glass_pill",
            name = "Botón Cápsula Glassmorphism",
            category = LibraryCategory.BUTTONS.name,
            description = "Píldora translúcida ideal sobre héroes con imagen o fondos oscuros con degradado.",
            variantTag = "Glass Pill",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-btn-wrap"><button class="fs-b-glass">Descubrir más →</button></div>
            """.trimIndent(),
            cssSnippet = """
                .fs-b-glass { background: rgba(255,255,255,0.09); backdrop-filter: blur(10px); color: #f8fafc; border: 1px solid rgba(255,255,255,0.22); padding: 12px 22px; border-radius: 999px; font-weight: 700; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "btn_destructive_confirm",
            name = "Botón Destructivo con Confirmación",
            category = LibraryCategory.BUTTONS.name,
            description = "Botón de eliminación segura que solicita un segundo toque para confirmar.",
            variantTag = "Seguro JS",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-btn-wrap"><button class="fs-b-danger" onclick="if(!this.dataset.arm){this.dataset.arm='1'; this.textContent='¿Confirmar borrado?';} else {this.textContent='Eliminado';}">Eliminar elemento</button></div>
            """.trimIndent(),
            cssSnippet = """
                .fs-b-danger { background: rgba(248,113,113,0.14); color: #f87171; border: 1px solid rgba(248,113,113,0.45); padding: 11px 18px; border-radius: 12px; font-weight: 700; cursor: pointer; }
            """.trimIndent()
        )
    )
}
