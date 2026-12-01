package com.example.model.catalog

import com.example.model.ComponentTargetPlatform
import com.example.model.LibraryCategory
import com.example.model.LibraryComponent

internal object DashboardsAndWidgetsCatalog {
    val dashboardDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "starter_kpi_dashboard",
            name = "Panel KPIs + Filtro en Vivo",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tarjetas métricas responsivas con actualización simulada y cambio de período.",
            variantTag = "KPIs Live",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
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
            """.trimIndent()
        ),
        LibraryComponent(
            id = "dash_svg_bar_chart",
            name = "Gráfico de Barras SVG Semanal",
            category = LibraryCategory.DASHBOARD.name,
            description = "Gráfica de barras ligera con SVG puro y etiquetas por día.",
            variantTag = "SVG Chart",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-d-chart">
                  <h4>Actividad Semanal</h4>
                  <div class="bars">
                    <div style="height:45%"><span>L</span></div>
                    <div style="height:72%"><span>M</span></div>
                    <div style="height:58%"><span>X</span></div>
                    <div style="height:92%" class="hi"><span>J</span></div>
                    <div style="height:66%"><span>V</span></div>
                  </div>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-d-chart { background: #141724; border: 1px solid #282d42; border-radius: 16px; padding: 16px; }
                .fs-d-chart h4 { margin: 0 0 12px; color: #f8fafc; }
                .bars { height: 110px; display: flex; align-items: flex-end; gap: 10px; }
                .bars div { flex: 1; background: #1e293b; border-radius: 8px 8px 4px 4px; display: flex; align-items: flex-end; justify-content: center; padding-bottom: 4px; }
                .bars div.hi { background: linear-gradient(180deg, #ff6b2c, #f97316); }
                .bars span { font-size: 0.72rem; color: #f8fafc; font-weight: 700; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "dash_donut_progress_ring",
            name = "Anillo de Progreso Circular (Fitness/Meta)",
            category = LibraryCategory.DASHBOARD.name,
            description = "Indicador radial SVG ideal para apps APK de salud, hábitos o cuotas de almacenamiento.",
            variantTag = "Ring APK",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-d-ring">
                  <div class="ring-c"><span>82%</span></div>
                  <div><strong>Objetivo Diario</strong><p>8,200 / 10,000 pasos</p></div>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-d-ring { display: flex; align-items: center; gap: 14px; padding: 16px; background: #141724; border: 1px solid #282d42; border-radius: 18px; }
                .ring-c { width: 64px; height: 64px; border-radius: 50%; background: conic-gradient(#34d399 82%, #1e293b 0); display: grid; place-items: center; }
                .ring-c span { width: 48px; height: 48px; border-radius: 50%; background: #141724; display: grid; place-items: center; color: #34d399; font-weight: 800; font-size: 0.85rem; }
                .fs-d-ring strong { color: #f8fafc; }
                .fs-d-ring p { margin: 2px 0 0; color: #94a3b8; font-size: 0.82rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "dash_server_health_grid",
            name = "Monitor de Estado de Servicios",
            category = LibraryCategory.DASHBOARD.name,
            description = "Lista de microservicios con latencia e indicador de disponibilidad en tiempo real.",
            variantTag = "Status",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-d-health">
                  <div class="h-row"><span>API Gateway</span><small>28ms · Online</small></div>
                  <div class="h-row"><span>Base de Datos</span><small>12ms · Online</small></div>
                  <div class="h-row"><span>Workers IA</span><small>94ms · Online</small></div>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-d-health { background: #141724; border: 1px solid #282d42; border-radius: 16px; padding: 14px; display: grid; gap: 8px; }
                .h-row { display: flex; justify-content: space-between; padding: 8px 10px; background: #0f131e; border-radius: 10px; color: #f8fafc; font-size: 0.86rem; }
                .h-row small { color: #34d399; font-weight: 700; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "dash_data_table_searchable",
            name = "Tabla de Registros con Buscador JS",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tabla administrativa que filtra filas dinámicamente al escribir en el buscador.",
            variantTag = "Table JS",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-d-tbl">
                  <input type="search" placeholder="Filtrar orden..." oninput="const q=this.value.toLowerCase(); this.nextElementSibling.querySelectorAll('tbody tr').forEach(r=>r.style.display=r.textContent.toLowerCase().includes(q)?'':'none');" />
                  <table><thead><tr><th>Orden</th><th>Estado</th><th>Monto</th></tr></thead><tbody><tr><td>#1042</td><td>Pagado</td><td>$120</td></tr><tr><td>#1043</td><td>Enviado</td><td>$89</td></tr></tbody></table>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-d-tbl { background: #141724; border: 1px solid #282d42; border-radius: 16px; padding: 14px; display: grid; gap: 10px; }
                .fs-d-tbl input { background: #0b0e17; border: 1px solid #2d3448; color: #f8fafc; padding: 8px 12px; border-radius: 10px; }
                .fs-d-tbl table { width: 100%; border-collapse: collapse; color: #cbd5e1; font-size: 0.86rem; }
                .fs-d-tbl th, .fs-d-tbl td { padding: 8px; border-bottom: 1px solid #24293d; text-align: left; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "dash_quota_storage_meter",
            name = "Medidor de Cuota y Almacenamiento",
            category = LibraryCategory.DASHBOARD.name,
            description = "Barra segmentada de uso de disco/API con alerta de espacio restante.",
            variantTag = "Quota",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-d-quota">
                  <div class="q-top"><strong>Almacenamiento Cloud</strong><span>7.4 GB / 10 GB</span></div>
                  <div class="q-bar"><div style="width:74%"></div></div>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-d-quota { background: #141724; border: 1px solid #282d42; border-radius: 14px; padding: 14px; display: grid; gap: 8px; }
                .q-top { display: flex; justify-content: space-between; font-size: 0.85rem; color: #f8fafc; }
                .q-top span { color: #94a3b8; }
                .q-bar { height: 9px; border-radius: 99px; background: #1e293b; overflow: hidden; }
                .q-bar div { height: 100%; background: linear-gradient(90deg, #38bdf8, #a78bfa); }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "dash_kanban_mini",
            name = "Columnas Kanban de Tareas",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tablero rápido Pendiente / En Progreso / Listo para apps de productividad.",
            variantTag = "Kanban",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-d-kan">
                  <div class="k-col"><h5>Pendiente</h5><div class="k-card">Diseñar Icono APK</div></div>
                  <div class="k-col"><h5>En Curso</h5><div class="k-card">Conectar API</div></div>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-d-kan { display: grid; grid-template-columns: repeat(auto-fit, minmax(150px, 1fr)); gap: 10px; padding: 10px; }
                .k-col { background: #111420; border: 1px solid #262b3f; border-radius: 14px; padding: 12px; display: grid; gap: 8px; }
                .k-col h5 { margin: 0; color: #94a3b8; font-size: 0.78rem; text-transform: uppercase; }
                .k-card { background: #181c2c; border-left: 3px solid #ff6b2c; padding: 10px; border-radius: 8px; color: #f8fafc; font-size: 0.85rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "dash_wallet_portfolio",
            name = "Resumen Financiero Ingresos vs Gastos",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tarjeta comparativa móvil para finanzas personales en APK o SaaS contables.",
            variantTag = "Finanzas",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-d-fin">
                  <div class="fin-box in"><small>Ingresos</small><strong>+$6,420</strong></div>
                  <div class="fin-box out"><small>Gastos</small><strong>-$2,180</strong></div>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-d-fin { display: grid; grid-template-columns: 1fr 1fr; gap: 10px; }
                .fin-box { background: #141724; border: 1px solid #282d42; border-radius: 16px; padding: 14px; }
                .fin-box small { display: block; color: #94a3b8; font-size: 0.78rem; }
                .fin-box.in strong { color: #34d399; font-size: 1.25rem; }
                .fin-box.out strong { color: #f87171; font-size: 1.25rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "dash_activity_log",
            name = "Feed de Actividad Reciente",
            category = LibraryCategory.DASHBOARD.name,
            description = "Listado compacto de eventos con hora y badge de acción para auditoría.",
            variantTag = "Audit Log",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <ul class="fs-d-log">
                  <li><span>10:42</span><strong>Ana</strong> publicó versión v2.1</li>
                  <li><span>09:15</span><strong>Carlos</strong> actualizó paleta de color</li>
                </ul>
            """.trimIndent(),
            cssSnippet = """
                .fs-d-log { list-style: none; margin: 0; padding: 14px; background: #141724; border: 1px solid #282d42; border-radius: 14px; display: grid; gap: 8px; color: #cbd5e1; font-size: 0.85rem; }
                .fs-d-log span { color: #38bdf8; font-family: ui-monospace, monospace; margin-right: 8px; }
                .fs-d-log strong { color: #f8fafc; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "dash_habit_streak_apk",
            name = "Racha de Hábitos 7 Días APK",
            category = LibraryCategory.DASHBOARD.name,
            description = "Indicador visual de días cumplidos en la semana para apps móviles de hábitos.",
            variantTag = "Streak APK",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <section class="fs-d-streak">
                  <div class="st-top"><strong>🔥 Racha actual: 6 días</strong><small>Meta semanal</small></div>
                  <div class="st-days"><i class="ok">L</i><i class="ok">M</i><i class="ok">X</i><i class="ok">J</i><i class="ok">V</i><i class="ok">S</i><i>D</i></div>
                </section>
            """.trimIndent(),
            cssSnippet = """
                .fs-d-streak { background: #141724; border: 1px solid #282d42; border-radius: 16px; padding: 14px; display: grid; gap: 10px; }
                .st-top { display: flex; justify-content: space-between; align-items: center; color: #f8fafc; font-size: 0.88rem; }
                .st-top small { color: #94a3b8; }
                .st-days { display: grid; grid-template-columns: repeat(7, 1fr); gap: 6px; text-align: center; }
                .st-days i { font-style: normal; padding: 7px 0; border-radius: 10px; background: #1e293b; color: #64748b; font-size: 0.78rem; font-weight: 800; }
                .st-days i.ok { background: rgba(255,107,44,0.22); color: #ff8c5a; border: 1px solid rgba(255,107,44,0.45); }
            """.trimIndent()
        )
    )

    val widgetDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "starter_toast_widget",
            name = "Sistema de Notificaciones Toast JS",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Utilidad JavaScript reutilizable para mostrar alertas flotantes elegantes sin librerías.",
            variantTag = "Toast JS",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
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
            """.trimIndent()
        ),
        LibraryComponent(
            id = "widget_modal_bottom_sheet",
            name = "Modal / Bottom Sheet APK Interactivo",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Hoja inferior deslizable estilo Android y diálogo web con apertura y cierre JS.",
            variantTag = "BottomSheet",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-w-sheet-demo">
                  <button type="button" onclick="document.getElementById('fsSheetBox').style.display='block'">Abrir Bottom Sheet</button>
                  <div id="fsSheetBox" class="fs-sheet" style="display:none"><div class="sh-pill"></div><h4>Opciones Rápidas</h4><p>Comparte o exporta este proyecto.</p><button onclick="this.parentElement.style.display='none'">Cerrar</button></div>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-w-sheet-demo button { background: #ff6b2c; color: #fff; border: none; padding: 10px 16px; border-radius: 12px; font-weight: 700; cursor: pointer; }
                .fs-sheet { margin-top: 12px; background: #151824; border: 1px solid #334155; border-radius: 22px 22px 14px 14px; padding: 16px; text-align: center; }
                .sh-pill { width: 38px; height: 4px; border-radius: 99px; background: #475569; margin: 0 auto 10px; }
                .fs-sheet h4 { margin: 0 0 4px; color: #f8fafc; }
                .fs-sheet p { margin: 0 0 12px; color: #94a3b8; font-size: 0.85rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "widget_countdown_timer",
            name = "Contador Regresivo de Oferta JS",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Reloj en vivo con horas, minutos y segundos para lanzamientos o promos flash.",
            variantTag = "Timer JS",
            targetPlatform = ComponentTargetPlatform.WEB,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-w-timer"><span>La oferta termina en:</span><strong id="fsTimerTxt">04h : 29m : 59s</strong></div>
            """.trimIndent(),
            cssSnippet = """
                .fs-w-timer { display: inline-flex; align-items: center; gap: 10px; padding: 10px 16px; background: rgba(255,107,44,0.14); border: 1px solid rgba(255,107,44,0.4); border-radius: 12px; color: #f8fafc; }
                .fs-w-timer strong { color: #ff8c5a; font-family: ui-monospace, monospace; }
            """.trimIndent(),
            jsSnippet = """
                let sec = 16199;
                setInterval(() => {
                  if (sec > 0) sec--;
                  const h = String(Math.floor(sec / 3600)).padStart(2, '0');
                  const m = String(Math.floor((sec % 3600) / 60)).padStart(2, '0');
                  const s = String(sec % 60).padStart(2, '0');
                  const el = document.getElementById('fsTimerTxt');
                  if (el) el.textContent = h + 'h : ' + m + 'm : ' + s + 's';
                }, 1000);
            """.trimIndent()
        ),
        LibraryComponent(
            id = "widget_copy_snippet",
            name = "Bloque Copiable con Confirmación",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Caja de código o cupón promocional con botón de copiado instantáneo.",
            variantTag = "Copy JS",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-w-copy"><code>FORGE2026</code><button onclick="navigator.clipboard?.writeText('FORGE2026'); this.textContent='Copiado ✓'">Copiar Cupón</button></div>
            """.trimIndent(),
            cssSnippet = """
                .fs-w-copy { display: inline-flex; align-items: center; gap: 10px; padding: 8px 10px 8px 14px; background: #141724; border: 1px dashed #38bdf8; border-radius: 12px; }
                .fs-w-copy code { color: #38bdf8; font-weight: 800; font-family: ui-monospace, monospace; }
                .fs-w-copy button { background: #38bdf8; color: #082f49; border: none; padding: 7px 12px; border-radius: 8px; font-weight: 800; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "widget_carousel_slides",
            name = "Carrusel de Diapositivas Siguiente/Atrás",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Slider liviano controlado con JavaScript puro sin librerías externas.",
            variantTag = "Carousel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-w-car">
                  <button onclick="moveCar(-1)">‹</button>
                  <strong id="carLabel">Vista 1 · Editor</strong>
                  <button onclick="moveCar(1)">›</button>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-w-car { display: flex; justify-content: space-between; align-items: center; padding: 18px; background: #141724; border: 1px solid #282d42; border-radius: 16px; color: #f8fafc; }
                .fs-w-car button { width: 38px; height: 38px; border-radius: 50%; background: #1e293b; color: #fff; border: none; font-size: 1.1rem; cursor: pointer; }
            """.trimIndent(),
            jsSnippet = """
                const slides = ['Vista 1 · Editor', 'Vista 2 · Preview', 'Vista 3 · APK'];
                let carIdx = 0;
                function moveCar(d) {
                  carIdx = (carIdx + d + slides.length) % slides.length;
                  const lbl = document.getElementById('carLabel');
                  if (lbl) lbl.textContent = slides[carIdx];
                }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "widget_theme_switcher",
            name = "Interruptor Tema Claro / Oscuro",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Botón interactivo que alterna variables CSS de fondo y texto de la página.",
            variantTag = "Theme JS",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <button type="button" class="fs-w-theme" onclick="document.body.classList.toggle('fs-light'); this.textContent = document.body.classList.contains('fs-light') ? '☀ Tema Claro' : '☾ Tema Oscuro';">☾ Tema Oscuro</button>
            """.trimIndent(),
            cssSnippet = """
                .fs-w-theme { background: #151824; color: #f8fafc; border: 1px solid #334155; padding: 10px 16px; border-radius: 999px; font-weight: 700; cursor: pointer; }
                body.fs-light { background: #f8fafc !important; color: #0f172a !important; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "widget_alert_banner",
            name = "Banner de Alerta Contextual (Éxito / Aviso)",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Aviso destacado con icono de estado y botón Entendido descartable.",
            variantTag = "Alert",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-w-alert"><span>⚠ Tu proyecto tiene cambios sin guardar.</span><button onclick="this.parentElement.style.display='none'">Ocultar</button></div>
            """.trimIndent(),
            cssSnippet = """
                .fs-w-alert { display: flex; justify-content: space-between; align-items: center; gap: 10px; padding: 12px 14px; background: rgba(251,191,36,0.14); border: 1px solid rgba(251,191,36,0.45); border-radius: 12px; color: #fde68a; font-size: 0.86rem; }
                .fs-w-alert button { background: transparent; border: 1px solid #fbbf24; color: #fde68a; padding: 4px 10px; border-radius: 8px; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "widget_snackbar_apk",
            name = "Snackbar de Acción Deshacer (APK)",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Notificación inferior estilo Android Material 3 con botón Deshacer.",
            variantTag = "Snackbar APK",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-w-snack"><span>Elemento archivado</span><button onclick="this.previousElementSibling.textContent='Restaurado ✓'; this.remove();">DESHACER</button></div>
            """.trimIndent(),
            cssSnippet = """
                .fs-w-snack { display: flex; justify-content: space-between; align-items: center; padding: 12px 16px; background: #1e293b; color: #f8fafc; border-radius: 12px; box-shadow: 0 10px 24px rgba(0,0,0,0.4); }
                .fs-w-snack button { background: transparent; border: none; color: #ff8c5a; font-weight: 800; cursor: pointer; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "widget_qr_share_box",
            name = "Tarjeta Compartir APK / Enlace Web",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Widget compacto con código visual SVG y enlace directo para probar en móvil.",
            variantTag = "Share QR",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-w-qr">
                  <div class="qr-sq">▣</div>
                  <div><strong>Probar en Android</strong><small>Escanea o copia el enlace de descarga APK</small></div>
                </div>
            """.trimIndent(),
            cssSnippet = """
                .fs-w-qr { display: flex; align-items: center; gap: 12px; padding: 14px; background: #141724; border: 1px solid #282d42; border-radius: 16px; }
                .qr-sq { width: 48px; height: 48px; border-radius: 10px; background: #f8fafc; color: #0f172a; font-size: 1.6rem; display: grid; place-items: center; }
                .fs-w-qr strong { display: block; color: #f8fafc; }
                .fs-w-qr small { color: #94a3b8; font-size: 0.8rem; }
            """.trimIndent()
        ),
        LibraryComponent(
            id = "widget_skeleton_loader",
            name = "Skeleton Placeholder Animado",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Bloque de carga progresiva con animación shimmer CSS para mejorar la percepción de velocidad.",
            variantTag = "Skeleton CSS",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="fs-w-skel"><div class="sk-av"></div><div class="sk-lines"><i></i><i class="s"></i></div></div>
            """.trimIndent(),
            cssSnippet = """
                .fs-w-skel { display: flex; gap: 12px; align-items: center; padding: 14px; background: #141724; border-radius: 14px; }
                .sk-av { width: 42px; height: 42px; border-radius: 50%; background: #262c40; }
                .sk-lines { flex: 1; display: grid; gap: 8px; }
                .sk-lines i { display: block; height: 10px; border-radius: 99px; background: #262c40; }
                .sk-lines i.s { width: 60%; }
            """.trimIndent()
        )
    )
}
