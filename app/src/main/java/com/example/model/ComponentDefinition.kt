package com.example.model

enum class WebElementKind(
    val displayLabel: String
) {
    BUTTON("Buttons"),
    TEXT_FIELD("TextFields"),
    IMAGE("Images"),
    CARD("Cards"),
    BADGE("Badges"),
    TYPOGRAPHY("Tipografía"),
    LOGIN("Inicio Sesión"),
    BOTTOM_BAR("Barra Abajo"),
    AVATAR("Avatares"),
    NAVBAR("Navbar"),
    HERO("Hero")
}

data class ComponentDefinition(
    val id: String,
    val name: String,
    val description: String,
    val kind: WebElementKind,
    val tag: String,
    val layoutBlockType: LayoutBlockType,
    val htmlSnippet: String,
    val cssSnippet: String,
    val jsSnippet: String = ""
) {
    fun toLayoutElement(): PredefinedLayoutElement = PredefinedLayoutElement(
        id = id,
        type = layoutBlockType,
        title = name,
        subtitle = tag,
        htmlSnippet = htmlSnippet,
        cssSnippet = cssSnippet,
        jsSnippet = jsSnippet
    )
}

object WebComponentDefinitionsCatalog {
    val items: List<ComponentDefinition> = listOf(
        ComponentDefinition(
            id = "web_button",
            name = "Button",
            description = "Botón interactivo primario y secundario",
            kind = WebElementKind.BUTTON,
            tag = "<button>",
            layoutBlockType = LayoutBlockType.BUTTON,
            htmlSnippet = """
                <div class="fs-comp-btn-group">
                  <button type="button" class="fs-comp-btn-primary" onclick="this.dataset.clicks = (Number(this.dataset.clicks || 0) + 1); this.textContent = 'Pulsado (' + this.dataset.clicks + ')';">Acción Principal</button>
                  <button type="button" class="fs-comp-btn-secondary">Secundario</button>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-comp-btn-group { display: flex; flex-wrap: wrap; gap: 12px; padding: 18px 20px; align-items: center; }
                .fs-comp-btn-primary { background: linear-gradient(135deg, #ff6b2c, #f97316); color: #ffffff; border: none; border-radius: 12px; padding: 12px 22px; font-weight: 700; cursor: pointer; box-shadow: 0 8px 20px rgba(255, 107, 44, 0.25); }
                .fs-comp-btn-secondary { background: rgba(30, 41, 59, 0.7); color: #e2e8f0; border: 1px solid #334155; border-radius: 12px; padding: 12px 20px; font-weight: 600; cursor: pointer; }
            """.trimIndent()
        ),
        ComponentDefinition(
            id = "web_textfield",
            name = "TextField",
            description = "Campo de entrada de texto con etiqueta",
            kind = WebElementKind.TEXT_FIELD,
            tag = "<input>",
            layoutBlockType = LayoutBlockType.TEXT_FIELD,
            htmlSnippet = """
                <div class="fs-comp-field-wrap">
                  <label class="fs-comp-label" for="fsFieldInput">Correo o Nombre</label>
                  <input id="fsFieldInput" class="fs-comp-input" type="text" placeholder="Escribe aquí..." />
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-comp-field-wrap { max-width: 440px; padding: 16px 20px; display: flex; flex-direction: column; gap: 8px; }
                .fs-comp-label { font-size: 0.85rem; font-weight: 600; color: #cbd5e1; }
                .fs-comp-input { width: 100%; background: #111420; color: #f8fafc; border: 1.5px solid #2d3448; border-radius: 12px; padding: 12px 14px; font-size: 0.95rem; outline: none; }
                .fs-comp-input:focus { border-color: #ff6b2c; box-shadow: 0 0 0 3px rgba(255, 107, 44, 0.2); }
            """.trimIndent()
        ),
        ComponentDefinition(
            id = "web_image",
            name = "Image",
            description = "Contenedor multimedia responsivo",
            kind = WebElementKind.IMAGE,
            tag = "<img>",
            layoutBlockType = LayoutBlockType.IMAGE,
            htmlSnippet = """
                <figure class="fs-comp-figure">
                  <div class="fs-comp-img-frame" role="img" aria-label="Vista previa multimedia">
                    <svg viewBox="0 0 320 160" width="100%" height="160" xmlns="http://www.w3.org/2000/svg">
                      <defs>
                        <linearGradient id="fsImgGrad" x1="0" y1="0" x2="1" y2="1">
                          <stop offset="0%" stop-color="#1e293b"/>
                          <stop offset="100%" stop-color="#312e81"/>
                        </linearGradient>
                      </defs>
                      <rect width="320" height="160" rx="14" fill="url(#fsImgGrad)"/>
                      <circle cx="88" cy="58" r="18" fill="#ff6b2c" opacity="0.85"/>
                      <path d="M24 136 L112 76 L176 118 L224 88 L296 136 Z" fill="#38bdf8" opacity="0.45"/>
                    </svg>
                  </div>
                  <figcaption class="fs-comp-caption">Imagen destacada adaptable (16:9)</figcaption>
                </figure>
            """.trimIndent(),
            cssSnippet = """
                .fs-comp-figure { margin: 0; padding: 16px 20px; max-width: 560px; }
                .fs-comp-img-frame { border-radius: 16px; overflow: hidden; border: 1px solid #2a3147; background: #0f172a; }
                .fs-comp-caption { margin-top: 8px; font-size: 0.82rem; color: #94a3b8; }
            """.trimIndent()
        ),
        ComponentDefinition(
            id = "web_card",
            name = "Card",
            description = "Tarjeta modular con título y detalle",
            kind = WebElementKind.CARD,
            tag = "<article>",
            layoutBlockType = LayoutBlockType.CARD,
            htmlSnippet = """
                <article class="fs-comp-card">
                  <span class="fs-comp-card-tag">Destacado</span>
                  <h3>Tarjeta de Contenido</h3>
                  <p>Bloque limpio para mostrar servicios, productos o resúmenes clave.</p>
                </article>
            """.trimIndent(),
            cssSnippet = """
                .fs-comp-card { margin: 14px 20px; max-width: 420px; background: #151824; border: 1px solid #282d42; border-radius: 18px; padding: 20px; }
                .fs-comp-card-tag { display: inline-block; padding: 4px 10px; border-radius: 999px; font-size: 0.75rem; font-weight: 700; color: #ff6b2c; background: rgba(255, 107, 44, 0.14); margin-bottom: 10px; }
                .fs-comp-card h3 { margin: 0 0 6px; color: #f8fafc; font-size: 1.1rem; }
                .fs-comp-card p { margin: 0; color: #94a3b8; font-size: 0.9rem; line-height: 1.45; }
            """.trimIndent()
        ),
        ComponentDefinition(
            id = "web_badge",
            name = "Badge",
            description = "Etiqueta de estado o categoría",
            kind = WebElementKind.BADGE,
            tag = "<span>",
            layoutBlockType = LayoutBlockType.BADGE,
            htmlSnippet = """
                <div class="fs-comp-badges">
                  <span class="fs-badge fs-badge-accent">Nuevo</span>
                  <span class="fs-badge fs-badge-ok">Activo</span>
                  <span class="fs-badge fs-badge-info">Beta v2</span>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-comp-badges { display: flex; flex-wrap: wrap; gap: 8px; padding: 14px 20px; }
                .fs-badge { padding: 5px 12px; border-radius: 999px; font-size: 0.8rem; font-weight: 700; }
                .fs-badge-accent { background: rgba(255, 107, 44, 0.16); color: #ff8c5a; border: 1px solid rgba(255, 107, 44, 0.35); }
                .fs-badge-ok { background: rgba(52, 211, 153, 0.14); color: #34d399; border: 1px solid rgba(52, 211, 153, 0.3); }
                .fs-badge-info { background: rgba(56, 189, 248, 0.14); color: #38bdf8; border: 1px solid rgba(56, 189, 248, 0.3); }
            """.trimIndent()
        ),
        ComponentDefinition(
            id = "web_typography",
            name = "Tipografía",
            description = "Bloque editorial con titular y cuerpo",
            kind = WebElementKind.TYPOGRAPHY,
            tag = "<h1>/Aa",
            layoutBlockType = LayoutBlockType.TYPOGRAPHY,
            htmlSnippet = """
                <section class="fs-comp-typo">
                  <span class="fs-comp-eyebrow">SISTEMA DE DISEÑO</span>
                  <h2>Titular con jerarquía clara y lectura fluida</h2>
                  <p>Combina encabezados expresivos con cuerpo legible tanto en web como en pantalla móvil APK.</p>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-comp-typo { padding: 20px; max-width: 680px; }
                .fs-comp-eyebrow { font-size: 0.74rem; letter-spacing: 0.12em; font-weight: 700; color: #ff8c5a; }
                .fs-comp-typo h2 { margin: 6px 0 8px; font-size: clamp(1.4rem, 3.5vw, 2.1rem); color: #f8fafc; line-height: 1.2; }
                .fs-comp-typo p { margin: 0; color: #94a3b8; line-height: 1.6; font-size: 0.96rem; }
            """.trimIndent()
        ),
        ComponentDefinition(
            id = "web_login",
            name = "Inicio Sesión",
            description = "Formulario de acceso Web y APK",
            kind = WebElementKind.LOGIN,
            tag = "<form>",
            layoutBlockType = LayoutBlockType.LOGIN,
            htmlSnippet = """
                <section class="fs-comp-login">
                  <h3>Iniciar Sesión</h3>
                  <input type="email" placeholder="correo@app.com" />
                  <input type="password" placeholder="Contraseña" />
                  <button type="button" class="fs-comp-btn-primary">Entrar</button>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-comp-login { max-width: 380px; margin: 16px auto; padding: 20px; border-radius: 18px; background: #151824; border: 1px solid #282d42; display: flex; flex-direction: column; gap: 10px; }
                .fs-comp-login h3 { margin: 0 0 4px; color: #f8fafc; }
                .fs-comp-login input { background: #0c0f18; border: 1px solid #2d3448; color: #f8fafc; padding: 11px 12px; border-radius: 10px; }
            """.trimIndent()
        ),
        ComponentDefinition(
            id = "web_bottom_bar",
            name = "Barra Abajo",
            description = "Navegación inferior estilo APK/Móvil",
            kind = WebElementKind.BOTTOM_BAR,
            tag = "<nav>",
            layoutBlockType = LayoutBlockType.BOTTOM_BAR,
            htmlSnippet = """
                <nav class="fs-comp-bbar" aria-label="Navegación inferior">
                  <button class="active">Inicio</button>
                  <button>Explorar</button>
                  <button>Guardados</button>
                  <button>Perfil</button>
                </nav>
            """.trimIndent(),
            cssSnippet = """
                .fs-comp-bbar { display: grid; grid-template-columns: repeat(4, 1fr); gap: 6px; padding: 10px 14px; background: #131622; border-top: 1px solid #282d42; border-radius: 16px; }
                .fs-comp-bbar button { background: transparent; border: none; color: #94a3b8; padding: 9px 6px; border-radius: 999px; font-weight: 600; cursor: pointer; }
                .fs-comp-bbar button.active { background: rgba(255, 107, 44, 0.18); color: #ff8c5a; }
            """.trimIndent()
        ),
        ComponentDefinition(
            id = "web_avatar",
            name = "Avatar",
            description = "Perfil circular con indicador online",
            kind = WebElementKind.AVATAR,
            tag = "<figure>",
            layoutBlockType = LayoutBlockType.AVATAR,
            htmlSnippet = """
                <div class="fs-comp-avatar-row">
                  <div class="fs-comp-avatar">EV<span class="fs-comp-dot"></span></div>
                  <div><strong>Elena Vega</strong><small>Diseñadora Producto</small></div>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-comp-avatar-row { display: flex; align-items: center; gap: 12px; padding: 14px 20px; }
                .fs-comp-avatar { position: relative; width: 46px; height: 46px; border-radius: 50%; background: linear-gradient(135deg, #ff6b2c, #7c3aed); color: #fff; font-weight: 800; display: grid; place-items: center; }
                .fs-comp-dot { position: absolute; right: 0; bottom: 0; width: 12px; height: 12px; border-radius: 50%; background: #34d399; border: 2px solid #0c0d11; }
                .fs-comp-avatar-row strong { display: block; color: #f8fafc; }
                .fs-comp-avatar-row small { color: #94a3b8; }
            """.trimIndent()
        )
    )
}
