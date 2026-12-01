package com.example.model.catalog

import com.example.model.ComponentTargetPlatform
import com.example.model.LibraryCategory
import com.example.model.LibraryComponent

internal object FormsAndLayoutsCatalog {
    val formDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "starter_contact_form",
            name = "Formulario Validado con Feedback",
            category = LibraryCategory.FORMS.name,
            description = "Formulario accesible con validación en cliente y mensaje de confirmación instantáneo.",
            variantTag = "Contacto JS",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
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
            """.trimIndent()
        ),
        LibraryComponent(
            id = "form_outlined_m3_inputs",
            name = "Campos de Texto Outlined Material 3",
            category = LibraryCategory.FORMS.name,
            description = "Inputs estilizados estilo Android Compose con etiqueta superior y texto de ayuda.",
            variantTag = "M3 Inputs",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-f-m3">
                  <label>Nombre de Proyecto<input type="text" placeholder="Mi App Android" /><small>Visible en la pantalla de inicio</small></label>
                  <label>Package ID<input type="text" value="com.miestudio.app" /><small>Identificador único</small></label>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-f-m3 { max-width: 400px; display: grid; gap: 14px; padding: 16px; background: #141724; border-radius: 16px; }
                .fs-f-m3 label { display: grid; gap: 5px; color: #c4b5fd; font-size: 0.8rem; font-weight: 700; }
                .fs-f-m3 input { background: transparent; border: 1.5px solid #475569; border-radius: 12px; padding: 12px; color: #f8fafc; font-size: 0.95rem; }
                .fs-f-m3 input:focus { outline: none; border-color: #a78bfa; }
                .fs-f-m3 small { color: #94a3b8; font-weight: 400; font-size: 0.75rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "form_search_filter_bar",
            name = "Buscador en Vivo + Selector de Categoría",
            category = LibraryCategory.FORMS.name,
            description = "Barra combinada de búsqueda por texto y filtro desplegable para catálogos.",
            variantTag = "Search + Filter",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-f-search">
                  <input type="search" placeholder="Buscar productos o artículos..." />
                  <select aria-label="Categoría"><option>Todas</option><option>Web</option><option>APK</option></select>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-f-search { display: flex; gap: 8px; flex-wrap: wrap; padding: 12px; background: #141724; border-radius: 14px; border: 1px solid #282d42; }
                .fs-f-search input { flex: 1; min-width: 180px; background: #0c0f18; border: 1px solid #2d3448; color: #f8fafc; padding: 10px 12px; border-radius: 10px; }
                .fs-f-search select { background: #1e293b; border: 1px solid #334155; color: #f8fafc; padding: 10px 12px; border-radius: 10px; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "form_settings_switches",
            name = "Lista de Ajustes con Switches APK",
            category = LibraryCategory.FORMS.name,
            description = "Panel de preferencias móviles con interruptores interactivos para notificaciones y modo oscuro.",
            variantTag = "Toggles APK",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-f-toggles">
                  <label class="tg-row"><span>Notificaciones Push</span><input type="checkbox" checked /></label>
                  <label class="tg-row"><span>Sincronización Nube</span><input type="checkbox" checked /></label>
                  <label class="tg-row"><span>Modo Ahorro Datos</span><input type="checkbox" /></label>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-f-toggles { max-width: 380px; background: #141724; border: 1px solid #282d42; border-radius: 18px; padding: 12px 16px; display: grid; gap: 10px; }
                .tg-row { display: flex; justify-content: space-between; align-items: center; padding: 8px 0; color: #f8fafc; font-size: 0.92rem; border-bottom: 1px solid #222738; cursor: pointer; }
                .tg-row:last-child { border-bottom: none; }
                .tg-row input { accent-color: #ff6b2c; width: 20px; height: 20px; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "form_checkout_payment",
            name = "Formulario de Pago con Tarjeta",
            category = LibraryCategory.FORMS.name,
            description = "Campos ordenados para número de tarjeta, fecha de expiración y código CVC.",
            variantTag = "Checkout",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <form class="fs-f-pay" onsubmit="event.preventDefault(); this.querySelector('button').textContent='Pago Confirmado ✓';">
                  <h4>Método de Pago</h4>
                  <input type="text" placeholder="Número de tarjeta (4242 ••••)" required />
                  <div class="pay-2"><input type="text" placeholder="MM/AA" required /><input type="text" placeholder="CVC" required /></div>
                  <button type="submit">Pagar $49.00</button>
                </form>
            """.trimIndent(),
            cssSnippet = """
                .fs-f-pay { max-width: 380px; background: #141724; border: 1px solid #282d42; border-radius: 18px; padding: 18px; display: grid; gap: 10px; }
                .fs-f-pay h4 { margin: 0; color: #f8fafc; }
                .fs-f-pay input { background: #0c0f18; border: 1px solid #2d3448; color: #f8fafc; padding: 10px 12px; border-radius: 10px; }
                .pay-2 { display: grid; grid-template-columns: 1fr 1fr; gap: 8px; }
                .fs-f-pay button { background: #34d399; color: #052e16; border: none; padding: 12px; border-radius: 12px; font-weight: 800; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "form_file_dropzone",
            name = "Zona de Carga de Archivos (Dropzone)",
            category = LibraryCategory.FORMS.name,
            description = "Contenedor punteado interactivo para adjuntar imágenes, JSON o recursos al proyecto.",
            variantTag = "Upload",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <label class="fs-dropzone">
                  <input type="file" hidden onchange="this.nextElementSibling.textContent = 'Archivo: ' + (this.files[0]?.name || 'listo');" />
                  <span>⬆ Sube o arrastra un archivo PNG / SVG / JSON</span>
                </label>
            """.trimIndent(),
            cssSnippet = """
                .fs-dropzone { display: grid; place-items: center; padding: 28px 18px; border: 2px dashed #38bdf8; border-radius: 16px; background: rgba(56,189,248,0.06); color: #cbd5e1; text-align: center; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "form_range_budget_slider",
            name = "Control Deslizante (Range Slider) en Vivo",
            category = LibraryCategory.FORMS.name,
            description = "Slider interactivo que muestra el valor seleccionado en tiempo real.",
            variantTag = "Slider JS",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-f-slider">
                  <div class="sl-head"><span>Presupuesto mensual</span><strong id="fsSlVal">$500</strong></div>
                  <input type="range" min="100" max="5000" step="50" value="500" oninput="document.getElementById('fsSlVal').textContent='$'+this.value;" />
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-f-slider { max-width: 380px; background: #141724; border: 1px solid #282d42; border-radius: 16px; padding: 16px; display: grid; gap: 10px; }
                .sl-head { display: flex; justify-content: space-between; color: #cbd5e1; font-size: 0.9rem; }
                .sl-head strong { color: #ff8c5a; }
                .fs-f-slider input { width: 100%; accent-color: #ff6b2c; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "form_newsletter_inline",
            name = "Suscripción Newsletter Compacta",
            category = LibraryCategory.FORMS.name,
            description = "Campo horizontal elegante para boletines semanales en blogs o footers.",
            variantTag = "Newsletter",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <form class="fs-f-news" onsubmit="event.preventDefault(); this.querySelector('button').textContent='Suscrito ✓';">
                  <input type="email" placeholder="tu@correo.com" required />
                  <button type="submit">Suscribirme</button>
                </form>
            """.trimIndent(),
            cssSnippet = """
                .fs-f-news { display: flex; gap: 8px; max-width: 440px; padding: 10px; background: #141724; border: 1px solid #282d42; border-radius: 999px; }
                .fs-f-news input { flex: 1; background: transparent; border: none; color: #f8fafc; padding: 8px 14px; outline: none; }
                .fs-f-news button { background: #ff6b2c; color: #fff; border: none; padding: 9px 18px; border-radius: 999px; font-weight: 700; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "form_feedback_rating",
            name = "Encuesta de Valoración 1–5 Estrellas",
            category = LibraryCategory.FORMS.name,
            description = "Widget de calificación táctil con comentario opcional para recopilar reseñas en APK/Web.",
            variantTag = "Feedback",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-f-rate">
                  <strong>¿Qué te pareció la experiencia?</strong>
                  <div class="rate-btns"><button onclick="this.parentElement.nextElementSibling.textContent='Gracias por valorar ★'">★ 1</button><button onclick="this.parentElement.nextElementSibling.textContent='Gracias ★ 3'">★ 3</button><button onclick="this.parentElement.nextElementSibling.textContent='¡Genial! ★ 5'">★ 5</button></div>
                  <small></small>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-f-rate { max-width: 360px; background: #141724; border: 1px solid #282d42; border-radius: 16px; padding: 16px; display: grid; gap: 10px; text-align: center; }
                .fs-f-rate strong { color: #f8fafc; }
                .rate-btns { display: flex; justify-content: center; gap: 8px; }
                .rate-btns button { background: #1e293b; color: #fbbf24; border: 1px solid #334155; padding: 8px 14px; border-radius: 10px; font-weight: 700; cursor: pointer; }
                .fs-f-rate small { color: #34d399; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "form_profile_bio_editor",
            name = "Editor de Perfil de Usuario",
            category = LibraryCategory.FORMS.name,
            description = "Formulario limpio para actualizar nombre visible, usuario @handle y biografía.",
            variantTag = "Perfil",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <form class="fs-f-prof" onsubmit="event.preventDefault(); this.querySelector('button').textContent='Perfil actualizado ✓';">
                  <input type="text" value="Elena Vega" placeholder="Nombre" />
                  <input type="text" value="@elenavega" placeholder="@usuario" />
                  <textarea rows="2" placeholder="Tu biografía breve..."></textarea>
                  <button type="submit">Guardar Perfil</button>
                </form>
            """.trimIndent(),
            cssSnippet = """
                .fs-f-prof { max-width: 400px; background: #141724; border: 1px solid #282d42; border-radius: 18px; padding: 18px; display: grid; gap: 10px; }
                .fs-f-prof input, .fs-f-prof textarea { background: #0c0f18; border: 1px solid #2d3448; color: #f8fafc; padding: 10px 12px; border-radius: 10px; font-family: inherit; }
                .fs-f-prof button { background: #38bdf8; color: #082f49; border: none; padding: 11px; border-radius: 10px; font-weight: 800; cursor: pointer; }
            """.trimIndent()
        )
    )

    val layoutDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "starter_pricing_grid",
            name = "Tabla de Precios con Toggle Mensual/Anual",
            category = LibraryCategory.LAYOUT.name,
            description = "Tarjetas comparativas de suscripción con selector dinámico de facturación.",
            variantTag = "Pricing Grid",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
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
            """.trimIndent()
        ),
        LibraryComponent(
            id = "layout_bento_4grid",
            name = "Bento Grid Asimétrico 4 Celdas",
            category = LibraryCategory.LAYOUT.name,
            description = "Distribución moderna tipo Apple/Linear con bloque destacado ancho y módulos secundarios.",
            variantTag = "Bento Grid",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-bento4">
                  <div class="b4-wide"><h3>Velocidad Nativa</h3><p>Motor optimizado para Web y Android APK.</p></div>
                  <div class="b4-box"><strong>120+</strong><span>Componentes</span></div>
                  <div class="b4-box"><strong>WCAG</strong><span>Accesible</span></div>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-bento4 { display: grid; grid-template-columns: repeat(auto-fit, minmax(160px, 1fr)); gap: 12px; padding: 16px; }
                .b4-wide { grid-column: span 2; background: linear-gradient(135deg, #1e1b4b, #141724); border: 1px solid #312e81; border-radius: 18px; padding: 20px; }
                .b4-wide h3 { margin: 0 0 6px; color: #f8fafc; }
                .b4-wide p { margin: 0; color: #cbd5e1; font-size: 0.88rem; }
                .b4-box { background: #141724; border: 1px solid #282d42; border-radius: 18px; padding: 18px; display: flex; flex-direction: column; justify-content: center; }
                .b4-box strong { color: #ff8c5a; font-size: 1.5rem; }
                .b4-box span { color: #94a3b8; font-size: 0.82rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "layout_apk_list_detail",
            name = "Scaffold Lista-Detalle Adaptativo (Tablet/APK)",
            category = LibraryCategory.LAYOUT.name,
            description = "Patrón canónico Material 3 de dos paneles: listado maestro a la izquierda y detalle a la derecha.",
            variantTag = "List-Detail",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-ld-wrap">
                  <div class="ld-list"><div class="ld-item on">Proyecto Alpha</div><div class="ld-item">Tienda Mobile</div><div class="ld-item">Panel CRM</div></div>
                  <div class="ld-detail"><h4>Proyecto Alpha</h4><p>Vista de detalle sincronizada para pantallas medianas y expandidas.</p></div>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-ld-wrap { display: grid; grid-template-columns: 1fr 1.6fr; gap: 12px; padding: 14px; }
                .ld-list { display: grid; gap: 6px; }
                .ld-item { padding: 10px 12px; background: #141724; border: 1px solid #262b3f; border-radius: 12px; color: #cbd5e1; font-size: 0.86rem; }
                .ld-item.on { border-color: #ff6b2c; color: #ff8c5a; font-weight: 700; }
                .ld-detail { background: #151824; border: 1px solid #282d42; border-radius: 16px; padding: 16px; }
                .ld-detail h4 { margin: 0 0 6px; color: #f8fafc; }
                .ld-detail p { margin: 0; color: #94a3b8; font-size: 0.86rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "layout_timeline_vertical",
            name = "Línea de Tiempo Vertical (Roadmap / Historial)",
            category = LibraryCategory.LAYOUT.name,
            description = "Secuencia cronológica con nodos luminosos para lanzamientos, pedidos o historial.",
            variantTag = "Timeline",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-timeline">
                  <div class="tl-step"><span></span><div><strong>Q1 · Arquitectura</strong><p>Definición de tokens y diseño base.</p></div></div>
                  <div class="tl-step"><span></span><div><strong>Q2 · Beta APK</strong><p>Pruebas en dispositivos Android.</p></div></div>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-timeline { padding: 16px 20px; display: grid; gap: 14px; border-left: 2px solid #2d3448; margin-left: 16px; }
                .tl-step { display: flex; gap: 12px; align-items: flex-start; margin-left: -23px; }
                .tl-step span { width: 12px; height: 12px; margin-top: 4px; border-radius: 50%; background: #ff6b2c; border: 3px solid #0c0d11; }
                .tl-step strong { color: #f8fafc; font-size: 0.94rem; }
                .tl-step p { margin: 2px 0 0; color: #94a3b8; font-size: 0.84rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "layout_comparison_table",
            name = "Tabla Comparativa de Funciones",
            category = LibraryCategory.LAYOUT.name,
            description = "Tabla responsiva limpia para comparar planes Free vs Pro o Web vs APK.",
            variantTag = "Comparativa",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-cmp-wrap"><table class="fs-cmp"><thead><tr><th>Función</th><th>Básico</th><th>Pro</th></tr></thead><tbody><tr><td>Exportación HTML</td><td>✓</td><td>✓</td></tr><tr><td>Paletas IA</td><td>—</td><td>✓</td></tr></tbody></table></div>
            """.trimIndent(),
            cssSnippet = """
                .fs-cmp-wrap { overflow-x: auto; padding: 12px; }
                .fs-cmp { width: 100%; border-collapse: collapse; background: #141724; border-radius: 14px; overflow: hidden; }
                .fs-cmp th, .fs-cmp td { padding: 11px 14px; text-align: left; border-bottom: 1px solid #252a3c; color: #cbd5e1; font-size: 0.88rem; }
                .fs-cmp th { color: #f8fafc; background: #191d2d; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "layout_empty_state_screen",
            name = "Pantalla Estado Vacío (Empty State)",
            category = LibraryCategory.LAYOUT.name,
            description = "Vista amigable con icono ilustrativo, guía clara y botón de acción inicial para Web/APK.",
            variantTag = "Empty State",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-empty-st">
                  <div class="em-ico">✦</div>
                  <h3>Aún no hay elementos guardados</h3>
                  <p>Crea tu primer bloque visual para verlo aparecer aquí.</p>
                  <button>Crear Primero</button>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-empty-st { text-align: center; padding: 34px 20px; border: 1px dashed #334155; border-radius: 20px; background: #111420; }
                .em-ico { width: 52px; height: 52px; margin: 0 auto 12px; border-radius: 50%; background: rgba(255,107,44,0.16); color: #ff8c5a; display: grid; place-items: center; font-size: 1.4rem; }
                .fs-empty-st h3 { margin: 0 0 6px; color: #f8fafc; }
                .fs-empty-st p { margin: 0 0 16px; color: #94a3b8; font-size: 0.88rem; }
                .fs-empty-st button { background: #ff6b2c; color: #fff; border: none; padding: 10px 20px; border-radius: 999px; font-weight: 700; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "layout_masonry_gallery",
            name = "Galería Responsiva de Tarjetas",
            category = LibraryCategory.LAYOUT.name,
            description = "Cuadrícula fluida auto-fit de tarjetas visuales para portafolios y catálogos.",
            variantTag = "Gallery",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-gal"><div class="g-it">UI Kit 01</div><div class="g-it">App Finanzas</div><div class="g-it">Portal SaaS</div></section>
            """.trimIndent(),
            cssSnippet = """
                .fs-gal { display: grid; grid-template-columns: repeat(auto-fit, minmax(150px, 1fr)); gap: 12px; padding: 14px; }
                .g-it { height: 110px; border-radius: 16px; background: linear-gradient(135deg, #1e293b, #172554); border: 1px solid #334155; display: grid; place-items: center; color: #f8fafc; font-weight: 700; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "layout_faq_section",
            name = "Sección de Preguntas Frecuentes (FAQ)",
            category = LibraryCategory.LAYOUT.name,
            description = "Bloque estructurado con acordeones HTML nativos (<details>) sin JavaScript extra.",
            variantTag = "FAQ Native",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-faq">
                  <details open><summary>¿Puedo exportar el código HTML y CSS?</summary><p>Sí, puedes copiar o compartir el código limpio en un toque.</p></details>
                  <details><summary>¿Funciona para prototipos de APK?</summary><p>Incluye barras inferiores, Material 3, login biométrico y tarjetas táctiles.</p></details>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-faq { display: grid; gap: 10px; padding: 14px; }
                .fs-faq details { background: #141724; border: 1px solid #282d42; border-radius: 14px; padding: 12px 16px; color: #cbd5e1; }
                .fs-faq summary { font-weight: 700; color: #f8fafc; cursor: pointer; }
                .fs-faq p { margin: 8px 0 0; color: #94a3b8; font-size: 0.88rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "layout_logo_cloud",
            name = "Franja de Logos / Partners",
            category = LibraryCategory.LAYOUT.name,
            description = "Cinta de prueba social con nombres de marcas y socios tecnológicos alineados.",
            variantTag = "Partners",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-logos"><span>KINETIX</span><span>NOVALAB</span><span>PULSEIO</span><span>AETHER</span></section>
            """.trimIndent(),
            cssSnippet = """
                .fs-logos { display: flex; justify-content: space-around; flex-wrap: wrap; gap: 16px; padding: 20px; background: #111420; border-radius: 14px; color: #64748b; font-weight: 900; letter-spacing: 0.14em; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "layout_mobile_scaffold_shell",
            name = "Shell Completo APK (TopBar + Body + BottomBar)",
            category = LibraryCategory.LAYOUT.name,
            description = "Estructura base de pantalla móvil Android lista para rellenar con vistas de app.",
            variantTag = "APK Shell",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-apk-shell">
                  <header class="sh-top">Mi App APK</header>
                  <main class="sh-body">Contenido principal desplazable</main>
                  <footer class="sh-bot"><span>Inicio</span><span>Explorar</span><span>Perfil</span></footer>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-apk-shell { max-width: 340px; margin: 0 auto; border: 1px solid #2d3448; border-radius: 24px; overflow: hidden; background: #0f131f; display: grid; grid-template-rows: auto 1fr auto; min-height: 240px; }
                .sh-top { padding: 12px 16px; background: #151928; color: #f8fafc; font-weight: 800; border-bottom: 1px solid #262c40; }
                .sh-body { padding: 18px; color: #94a3b8; display: grid; place-items: center; font-size: 0.88rem; }
                .sh-bot { display: flex; justify-content: space-around; padding: 10px; background: #151928; border-top: 1px solid #262c40; color: #cbd5e1; font-size: 0.8rem; font-weight: 700; }
            """.trimIndent()
        )
    )
}
