package com.example.model.catalog

import com.example.model.ComponentTargetPlatform
import com.example.model.LibraryCategory
import com.example.model.LibraryComponent

/**
 * ExpandedDesignCatalog — cuarta generación del catálogo: 300 diseños (25 por categoría).
 *
 * Construida por combinación sistemática de dos ejes independientes:
 *  · ESTRUCTURA — 5 patrones de maquetación distintos por categoría (qué elementos hay
 *    y cómo se ordenan).
 *  · PIEL — 12 paletas visuales (Monocromo, Duotono, Alto contraste, Gradiente, Suizo,
 *    Clay, Cyber, Papel, Nórdico, Pixel, Botánico, Lujo), cada una con tipografía,
 *    radios, bordes, sombras y densidad propios.
 *
 * Cada pieza toma un patrón y una piel, así que dos diseños de la misma categoría
 * nunca repiten a la vez estructura y aspecto. Prefijo `g4-` para no colisionar.
 *
 * Reglas: mobile-first, sin overflow por debajo de 375 px, autocontenido y sin
 * recursos externos.
 */
internal object ExpandedDesignCatalog {

    val typographyDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g4_typo_statement_0",
            name = "Declaración Tipográfica · Monocromo",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Titular grande con entradilla y filete final. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-statement-typo-0"><h1>Diseñar es<br>decidir.</h1><p>Cada decisión deja fuera tres alternativas.</p></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-statement-typo-0{padding:30px 22px;background:#ffffff;color:#111113;border-radius:10px;max-width:620px}
                .g4-statement-typo-0 h1{margin:0 0 14px;font:700 clamp(1.9rem,7vw,3rem)/1.04 ui-sans-serif,system-ui,-apple-system,sans-serif;letter-spacing:0}
                .g4-statement-typo-0 h1 br{display:block}
                .g4-statement-typo-0 p{margin:0;font:400 .95rem/1.65 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#6b7280;max-width:44ch;padding-top:14px;border-top:1px solid #d4d4d8}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_statement_1",
            name = "Declaración Tipográfica · Duotono",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Titular grande con entradilla y filete final. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-statement-typo-1"><h1>Diseñar es<br>decidir.</h1><p>Cada decisión deja fuera tres alternativas.</p></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-statement-typo-1{padding:30px 22px;background:#0e1424;color:#eef2ff;border-radius:14px;max-width:620px}
                .g4-statement-typo-1 h1{margin:0 0 14px;font:700 clamp(1.9rem,7vw,3rem)/1.04 ui-sans-serif,system-ui,sans-serif;letter-spacing:0}
                .g4-statement-typo-1 h1 br{display:block}
                .g4-statement-typo-1 p{margin:0;font:400 .95rem/1.65 ui-sans-serif,system-ui,sans-serif;color:#8fa3c8;max-width:44ch;padding-top:14px;border-top:1px solid #26365c}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_statement_2",
            name = "Declaración Tipográfica · Alto contraste",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Titular grande con entradilla y filete final. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-statement-typo-2"><h1>Diseñar es<br>decidir.</h1><p>Cada decisión deja fuera tres alternativas.</p></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-statement-typo-2{padding:30px 22px;background:#000000;color:#ffffff;border-radius:4px;max-width:620px}
                .g4-statement-typo-2 h1{margin:0 0 14px;font:700 clamp(1.9rem,7vw,3rem)/1.04 ui-sans-serif,system-ui,sans-serif;letter-spacing:0}
                .g4-statement-typo-2 h1 br{display:block}
                .g4-statement-typo-2 p{margin:0;font:400 .95rem/1.65 ui-sans-serif,system-ui,sans-serif;color:#d4d4d4;max-width:44ch;padding-top:14px;border-top:2px solid #ffffff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_statement_3",
            name = "Declaración Tipográfica · Gradiente",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Titular grande con entradilla y filete final. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-statement-typo-3"><h1>Diseñar es<br>decidir.</h1><p>Cada decisión deja fuera tres alternativas.</p></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-statement-typo-3{padding:30px 22px;background:linear-gradient(150deg,#2b1055,#7597de);color:#ffffff;border-radius:20px;max-width:620px}
                .g4-statement-typo-3 h1{margin:0 0 14px;font:700 clamp(1.9rem,7vw,3rem)/1.04 ui-sans-serif,system-ui,sans-serif;letter-spacing:0}
                .g4-statement-typo-3 h1 br{display:block}
                .g4-statement-typo-3 p{margin:0;font:400 .95rem/1.65 ui-sans-serif,system-ui,sans-serif;color:#e0e7ff;max-width:44ch;padding-top:14px;border-top:1px solid rgba(255,255,255,.34)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_statement_4",
            name = "Declaración Tipográfica · Suizo",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Titular grande con entradilla y filete final. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-statement-typo-4"><h1>Diseñar es<br>decidir.</h1><p>Cada decisión deja fuera tres alternativas.</p></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-statement-typo-4{padding:30px 22px;background:#f7f7f5;color:#0a0a0a;border-radius:0px;max-width:620px}
                .g4-statement-typo-4 h1{margin:0 0 14px;font:700 clamp(1.9rem,7vw,3rem)/1.04 'Helvetica Neue',Helvetica,Arial,sans-serif;letter-spacing:-.01em}
                .g4-statement-typo-4 h1 br{display:block}
                .g4-statement-typo-4 p{margin:0;font:400 .95rem/1.65 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#767676;max-width:44ch;padding-top:14px;border-top:1px solid #dcdcd8}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_kicker_0",
            name = "Antetítulo + Titular · Clay",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Antetítulo en versalitas, titular y resumen en columna estrecha. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-kicker-typo-0"><p class="k">Cuaderno · 07</p><h2>El oficio de quitar</h2><p class="d">Menos elementos, mejor jerarquía.</p></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-kicker-typo-0{padding:26px;background:#f6f1ec;border-left:4px solid #e07a5f;max-width:560px}
                .g4-kicker-typo-0 .k{margin:0 0 12px;font:700 .66rem/1 ui-monospace,Menlo,monospace;letter-spacing:.18em;text-transform:uppercase;color:#e07a5f}
                .g4-kicker-typo-0 h2{margin:0 0 10px;font:700 1.7rem/1.18 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#3d2c22;letter-spacing:0}
                .g4-kicker-typo-0 .d{margin:0;font:400 .92rem/1.6 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#8a7365;max-width:36ch}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_kicker_1",
            name = "Antetítulo + Titular · Cyber",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Antetítulo en versalitas, titular y resumen en columna estrecha. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-kicker-typo-1"><p class="k">Cuaderno · 07</p><h2>El oficio de quitar</h2><p class="d">Menos elementos, mejor jerarquía.</p></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-kicker-typo-1{padding:26px;background:#05070f;border-left:4px solid #00e5ff;max-width:560px}
                .g4-kicker-typo-1 .k{margin:0 0 12px;font:700 .66rem/1 ui-monospace,Menlo,monospace;letter-spacing:.18em;text-transform:uppercase;color:#00e5ff}
                .g4-kicker-typo-1 h2{margin:0 0 10px;font:700 1.7rem/1.18 ui-monospace,SFMono-Regular,Menlo,monospace;color:#e6f1ff;letter-spacing:.06em}
                .g4-kicker-typo-1 .d{margin:0;font:400 .92rem/1.6 ui-monospace,SFMono-Regular,Menlo,monospace;color:#7c8db5;max-width:36ch}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_kicker_2",
            name = "Antetítulo + Titular · Papel",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Antetítulo en versalitas, titular y resumen en columna estrecha. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-kicker-typo-2"><p class="k">Cuaderno · 07</p><h2>El oficio de quitar</h2><p class="d">Menos elementos, mejor jerarquía.</p></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-kicker-typo-2{padding:26px;background:#fdfbf4;border-left:4px solid #a8452a;max-width:560px}
                .g4-kicker-typo-2 .k{margin:0 0 12px;font:700 .66rem/1 ui-monospace,Menlo,monospace;letter-spacing:.18em;text-transform:uppercase;color:#a8452a}
                .g4-kicker-typo-2 h2{margin:0 0 10px;font:700 1.7rem/1.18 Georgia,'Times New Roman',serif;color:#2b2a26;letter-spacing:0}
                .g4-kicker-typo-2 .d{margin:0;font:400 .92rem/1.6 Georgia,'Times New Roman',serif;color:#86837a;max-width:36ch}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_kicker_3",
            name = "Antetítulo + Titular · Nórdico",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Antetítulo en versalitas, titular y resumen en columna estrecha. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-kicker-typo-3"><p class="k">Cuaderno · 07</p><h2>El oficio de quitar</h2><p class="d">Menos elementos, mejor jerarquía.</p></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-kicker-typo-3{padding:26px;background:#eef2f5;border-left:4px solid #2563eb;max-width:560px}
                .g4-kicker-typo-3 .k{margin:0 0 12px;font:700 .66rem/1 ui-monospace,Menlo,monospace;letter-spacing:.18em;text-transform:uppercase;color:#2563eb}
                .g4-kicker-typo-3 h2{margin:0 0 10px;font:700 1.7rem/1.18 system-ui,'Segoe UI',sans-serif;color:#1d2a33;letter-spacing:0}
                .g4-kicker-typo-3 .d{margin:0;font:400 .92rem/1.6 system-ui,'Segoe UI',sans-serif;color:#6b7f8c;max-width:36ch}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_kicker_4",
            name = "Antetítulo + Titular · Pixel",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Antetítulo en versalitas, titular y resumen en columna estrecha. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-kicker-typo-4"><p class="k">Cuaderno · 07</p><h2>El oficio de quitar</h2><p class="d">Menos elementos, mejor jerarquía.</p></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-kicker-typo-4{padding:26px;background:#171a2b;border-left:4px solid #7cf47c;max-width:560px}
                .g4-kicker-typo-4 .k{margin:0 0 12px;font:700 .66rem/1 ui-monospace,'Courier New',monospace;letter-spacing:.18em;text-transform:uppercase;color:#7cf47c}
                .g4-kicker-typo-4 h2{margin:0 0 10px;font:700 1.7rem/1.18 ui-monospace,'Courier New',monospace;color:#f2f2f7;letter-spacing:.1em}
                .g4-kicker-typo-4 .d{margin:0;font:400 .92rem/1.6 ui-monospace,'Courier New',monospace;color:#9aa0bd;max-width:36ch}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_pullquote_0",
            name = "Cita Destacada · Botánico",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Cita grande entre comillas tipográficas con atribución separada. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <figure class="g4-pullquote-typo-0"><blockquote>“La claridad no se añade al final. Se decide al principio.”</blockquote><figcaption>Ana Ruiz · Directora de diseño</figcaption></figure>
            """.trimIndent(),
            cssSnippet = """
                .g4-pullquote-typo-0{margin:0;padding:28px 24px;background:#ffffff;border:1px solid #d5e2cc;border-radius:18px;max-width:600px}
                .g4-pullquote-typo-0 blockquote{margin:0 0 14px;font:400 clamp(1.25rem,4.4vw,1.75rem)/1.4 Georgia,serif;color:#22331f;text-indent:-.4em}
                .g4-pullquote-typo-0 figcaption{font:600 .72rem/1 ui-monospace,Menlo,monospace;letter-spacing:.1em;text-transform:uppercase;color:#4f7a3a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_pullquote_1",
            name = "Cita Destacada · Lujo",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Cita grande entre comillas tipográficas con atribución separada. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <figure class="g4-pullquote-typo-1"><blockquote>“La claridad no se añade al final. Se decide al principio.”</blockquote><figcaption>Ana Ruiz · Directora de diseño</figcaption></figure>
            """.trimIndent(),
            cssSnippet = """
                .g4-pullquote-typo-1{margin:0;padding:28px 24px;background:#1c1917;border:1px solid #3a332b;border-radius:2px;max-width:600px}
                .g4-pullquote-typo-1 blockquote{margin:0 0 14px;font:400 clamp(1.25rem,4.4vw,1.75rem)/1.4 Georgia,serif;color:#f5efe6;text-indent:-.4em}
                .g4-pullquote-typo-1 figcaption{font:600 .72rem/1 ui-monospace,Menlo,monospace;letter-spacing:.1em;text-transform:uppercase;color:#c9a227}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_pullquote_2",
            name = "Cita Destacada · Monocromo",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Cita grande entre comillas tipográficas con atribución separada. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <figure class="g4-pullquote-typo-2"><blockquote>“La claridad no se añade al final. Se decide al principio.”</blockquote><figcaption>Ana Ruiz · Directora de diseño</figcaption></figure>
            """.trimIndent(),
            cssSnippet = """
                .g4-pullquote-typo-2{margin:0;padding:28px 24px;background:#f4f4f5;border:1px solid #d4d4d8;border-radius:10px;max-width:600px}
                .g4-pullquote-typo-2 blockquote{margin:0 0 14px;font:400 clamp(1.25rem,4.4vw,1.75rem)/1.4 Georgia,serif;color:#111113;text-indent:-.4em}
                .g4-pullquote-typo-2 figcaption{font:600 .72rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;letter-spacing:.1em;text-transform:uppercase;color:#111113}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_pullquote_3",
            name = "Cita Destacada · Duotono",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Cita grande entre comillas tipográficas con atribución separada. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <figure class="g4-pullquote-typo-3"><blockquote>“La claridad no se añade al final. Se decide al principio.”</blockquote><figcaption>Ana Ruiz · Directora de diseño</figcaption></figure>
            """.trimIndent(),
            cssSnippet = """
                .g4-pullquote-typo-3{margin:0;padding:28px 24px;background:#16203a;border:1px solid #26365c;border-radius:14px;max-width:600px}
                .g4-pullquote-typo-3 blockquote{margin:0 0 14px;font:400 clamp(1.25rem,4.4vw,1.75rem)/1.4 Georgia,serif;color:#eef2ff;text-indent:-.4em}
                .g4-pullquote-typo-3 figcaption{font:600 .72rem/1 ui-monospace,Menlo,monospace;letter-spacing:.1em;text-transform:uppercase;color:#ff6b1a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_pullquote_4",
            name = "Cita Destacada · Alto contraste",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Cita grande entre comillas tipográficas con atribución separada. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <figure class="g4-pullquote-typo-4"><blockquote>“La claridad no se añade al final. Se decide al principio.”</blockquote><figcaption>Ana Ruiz · Directora de diseño</figcaption></figure>
            """.trimIndent(),
            cssSnippet = """
                .g4-pullquote-typo-4{margin:0;padding:28px 24px;background:#000000;border:2px solid #ffffff;border-radius:4px;max-width:600px}
                .g4-pullquote-typo-4 blockquote{margin:0 0 14px;font:400 clamp(1.25rem,4.4vw,1.75rem)/1.4 Georgia,serif;color:#ffffff;text-indent:-.4em}
                .g4-pullquote-typo-4 figcaption{font:600 .72rem/1 ui-monospace,Menlo,monospace;letter-spacing:.1em;text-transform:uppercase;color:#ffd400}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_stack_0",
            name = "Palabras Apiladas · Gradiente",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Tres palabras en filas con contraste alterno y nota al pie. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-stack-typo-0"><span class="a">FORMA</span><span class="b">FUNCIÓN</span><span class="a">RITMO</span><small>tres reglas, ninguna excepción</small></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-stack-typo-0{display:flex;flex-direction:column;gap:6px;padding:24px;background:linear-gradient(150deg,#2b1055,#7597de);max-width:420px}
                .g4-stack-typo-0 span{display:block;padding:8px 12px;font:800 clamp(1.35rem,5vw,1.9rem)/1 ui-sans-serif,system-ui,sans-serif;letter-spacing:.02em;border-radius:12px}
                .g4-stack-typo-0 .a{background:rgba(255,255,255,.14);color:#ffffff}
                .g4-stack-typo-0 .b{background:#ffffff;color:#2b1055}
                .g4-stack-typo-0 small{margin-top:10px;font:600 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#e0e7ff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_stack_1",
            name = "Palabras Apiladas · Suizo",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Tres palabras en filas con contraste alterno y nota al pie. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-stack-typo-1"><span class="a">FORMA</span><span class="b">FUNCIÓN</span><span class="a">RITMO</span><small>tres reglas, ninguna excepción</small></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-stack-typo-1{display:flex;flex-direction:column;gap:6px;padding:24px;background:#f7f7f5;max-width:420px}
                .g4-stack-typo-1 span{display:block;padding:8px 12px;font:800 clamp(1.35rem,5vw,1.9rem)/1 'Helvetica Neue',Helvetica,Arial,sans-serif;letter-spacing:.02em;border-radius:0px}
                .g4-stack-typo-1 .a{background:#ffffff;color:#0a0a0a}
                .g4-stack-typo-1 .b{background:#e11d48;color:#ffffff}
                .g4-stack-typo-1 small{margin-top:10px;font:600 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#767676}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_stack_2",
            name = "Palabras Apiladas · Clay",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Tres palabras en filas con contraste alterno y nota al pie. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-stack-typo-2"><span class="a">FORMA</span><span class="b">FUNCIÓN</span><span class="a">RITMO</span><small>tres reglas, ninguna excepción</small></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-stack-typo-2{display:flex;flex-direction:column;gap:6px;padding:24px;background:#f6f1ec;max-width:420px}
                .g4-stack-typo-2 span{display:block;padding:8px 12px;font:800 clamp(1.35rem,5vw,1.9rem)/1 ui-rounded,'Segoe UI',system-ui,sans-serif;letter-spacing:.02em;border-radius:16px}
                .g4-stack-typo-2 .a{background:#ffffff;color:#3d2c22}
                .g4-stack-typo-2 .b{background:#e07a5f;color:#ffffff}
                .g4-stack-typo-2 small{margin-top:10px;font:600 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#8a7365}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_stack_3",
            name = "Palabras Apiladas · Cyber",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Tres palabras en filas con contraste alterno y nota al pie. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-stack-typo-3"><span class="a">FORMA</span><span class="b">FUNCIÓN</span><span class="a">RITMO</span><small>tres reglas, ninguna excepción</small></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-stack-typo-3{display:flex;flex-direction:column;gap:6px;padding:24px;background:#05070f;max-width:420px}
                .g4-stack-typo-3 span{display:block;padding:8px 12px;font:800 clamp(1.35rem,5vw,1.9rem)/1 ui-monospace,SFMono-Regular,Menlo,monospace;letter-spacing:.02em;border-radius:3px}
                .g4-stack-typo-3 .a{background:#0b1020;color:#e6f1ff}
                .g4-stack-typo-3 .b{background:#00e5ff;color:#05070f}
                .g4-stack-typo-3 small{margin-top:10px;font:600 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#7c8db5}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_stack_4",
            name = "Palabras Apiladas · Papel",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Tres palabras en filas con contraste alterno y nota al pie. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-stack-typo-4"><span class="a">FORMA</span><span class="b">FUNCIÓN</span><span class="a">RITMO</span><small>tres reglas, ninguna excepción</small></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-stack-typo-4{display:flex;flex-direction:column;gap:6px;padding:24px;background:#fdfbf4;max-width:420px}
                .g4-stack-typo-4 span{display:block;padding:8px 12px;font:800 clamp(1.35rem,5vw,1.9rem)/1 Georgia,'Times New Roman',serif;letter-spacing:.02em;border-radius:2px}
                .g4-stack-typo-4 .a{background:#fffdf7;color:#2b2a26}
                .g4-stack-typo-4 .b{background:#a8452a;color:#fdfbf4}
                .g4-stack-typo-4 small{margin-top:10px;font:600 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#86837a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_specimen_0",
            name = "Muestra de Fuente · Nórdico",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Tamaño, caja y peso de una fuente en una sola pieza demostrativa. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-specimen-typo-0"><div class="big">Aa</div><div class="meta"><b>Grotesk 700</b><span>64 / 48 / 32 / 22 / 16</span></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-specimen-typo-0{display:flex;align-items:flex-end;gap:18px;padding:22px;background:#e2e9ef;border-radius:12px;border:1px solid #d3dee6;max-width:460px}
                .g4-specimen-typo-0 .big{font:700 4.2rem/.85 system-ui,'Segoe UI',sans-serif;color:#2563eb;line-height:1}
                .g4-specimen-typo-0 .meta b{display:block;margin-bottom:6px;font:700 .8rem/1.3 ui-monospace,Menlo,monospace;letter-spacing:.08em;text-transform:uppercase;color:#1d2a33}
                .g4-specimen-typo-0 .meta span{font:400 .74rem/1.6 ui-monospace,Menlo,monospace;color:#6b7f8c;letter-spacing:.04em}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_specimen_1",
            name = "Muestra de Fuente · Pixel",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Tamaño, caja y peso de una fuente en una sola pieza demostrativa. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-specimen-typo-1"><div class="big">Aa</div><div class="meta"><b>Grotesk 700</b><span>64 / 48 / 32 / 22 / 16</span></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-specimen-typo-1{display:flex;align-items:flex-end;gap:18px;padding:22px;background:#282d47;border-radius:0px;border:3px solid #7cf47c;max-width:460px}
                .g4-specimen-typo-1 .big{font:700 4.2rem/.85 ui-monospace,'Courier New',monospace;color:#7cf47c;line-height:1}
                .g4-specimen-typo-1 .meta b{display:block;margin-bottom:6px;font:700 .8rem/1.3 ui-monospace,'Courier New',monospace;letter-spacing:.08em;text-transform:uppercase;color:#f2f2f7}
                .g4-specimen-typo-1 .meta span{font:400 .74rem/1.6 ui-monospace,'Courier New',monospace;color:#9aa0bd;letter-spacing:.04em}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_specimen_2",
            name = "Muestra de Fuente · Botánico",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Tamaño, caja y peso de una fuente en una sola pieza demostrativa. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-specimen-typo-2"><div class="big">Aa</div><div class="meta"><b>Grotesk 700</b><span>64 / 48 / 32 / 22 / 16</span></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-specimen-typo-2{display:flex;align-items:flex-end;gap:18px;padding:22px;background:#e3ecdd;border-radius:18px;border:1px solid #d5e2cc;max-width:460px}
                .g4-specimen-typo-2 .big{font:700 4.2rem/.85 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#4f7a3a;line-height:1}
                .g4-specimen-typo-2 .meta b{display:block;margin-bottom:6px;font:700 .8rem/1.3 ui-monospace,Menlo,monospace;letter-spacing:.08em;text-transform:uppercase;color:#22331f}
                .g4-specimen-typo-2 .meta span{font:400 .74rem/1.6 ui-monospace,Menlo,monospace;color:#697d64;letter-spacing:.04em}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_specimen_3",
            name = "Muestra de Fuente · Lujo",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Tamaño, caja y peso de una fuente en una sola pieza demostrativa. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-specimen-typo-3"><div class="big">Aa</div><div class="meta"><b>Grotesk 700</b><span>64 / 48 / 32 / 22 / 16</span></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-specimen-typo-3{display:flex;align-items:flex-end;gap:18px;padding:22px;background:#26221e;border-radius:2px;border:1px solid #3a332b;max-width:460px}
                .g4-specimen-typo-3 .big{font:700 4.2rem/.85 Georgia,'Times New Roman',serif;color:#c9a227;line-height:1}
                .g4-specimen-typo-3 .meta b{display:block;margin-bottom:6px;font:700 .8rem/1.3 ui-monospace,Menlo,monospace;letter-spacing:.08em;text-transform:uppercase;color:#f5efe6}
                .g4-specimen-typo-3 .meta span{font:400 .74rem/1.6 ui-monospace,Menlo,monospace;color:#a99e8f;letter-spacing:.04em}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_typo_specimen_4",
            name = "Muestra de Fuente · Monocromo",
            category = LibraryCategory.TYPOGRAPHY.name,
            description = "Tamaño, caja y peso de una fuente en una sola pieza demostrativa. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-specimen-typo-4"><div class="big">Aa</div><div class="meta"><b>Grotesk 700</b><span>64 / 48 / 32 / 22 / 16</span></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-specimen-typo-4{display:flex;align-items:flex-end;gap:18px;padding:22px;background:#e4e4e7;border-radius:10px;border:1px solid #d4d4d8;max-width:460px}
                .g4-specimen-typo-4 .big{font:700 4.2rem/.85 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113;line-height:1}
                .g4-specimen-typo-4 .meta b{display:block;margin-bottom:6px;font:700 .8rem/1.3 ui-monospace,SFMono-Regular,Menlo,monospace;letter-spacing:.08em;text-transform:uppercase;color:#111113}
                .g4-specimen-typo-4 .meta span{font:400 .74rem/1.6 ui-monospace,SFMono-Regular,Menlo,monospace;color:#6b7280;letter-spacing:.04em}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val loginDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g4_login_card_0",
            name = "Formulario en Tarjeta · Monocromo",
            category = LibraryCategory.LOGIN.name,
            description = "Campos apilados centrados con botón a ancho completo. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-card-login-0"><h2>Entrar</h2><input type="email" placeholder="correo@dominio.com"><input type="password" placeholder="Contraseña"><button type="button">Continuar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-card-login-0{display:flex;flex-direction:column;gap:11px;max-width:330px;padding:24px;background:#f4f4f5;border:1px solid #d4d4d8;border-radius:10px;box-shadow:0 1px 2px rgba(17,17,19,.08)}
                .g4-card-login-0 h2{margin:0 0 6px;font:700 1.2rem/1.2 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113;letter-spacing:0}
                .g4-card-login-0 input{padding:11px 13px;border-radius:6px;border:1px solid #d4d4d8;background:#ffffff;color:#111113;font:400 .9rem/1.4 ui-sans-serif,system-ui,-apple-system,sans-serif}
                .g4-card-login-0 input:focus{outline:2px solid #111113;outline-offset:1px}
                .g4-card-login-0 button{padding:12px;border:0;border-radius:6px;background:#111113;color:#ffffff;font:700 .9rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;text-transform:none;letter-spacing:0;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_card_1",
            name = "Formulario en Tarjeta · Duotono",
            category = LibraryCategory.LOGIN.name,
            description = "Campos apilados centrados con botón a ancho completo. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-card-login-1"><h2>Entrar</h2><input type="email" placeholder="correo@dominio.com"><input type="password" placeholder="Contraseña"><button type="button">Continuar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-card-login-1{display:flex;flex-direction:column;gap:11px;max-width:330px;padding:24px;background:#16203a;border:1px solid #26365c;border-radius:14px;box-shadow:0 10px 26px rgba(4,8,18,.5)}
                .g4-card-login-1 h2{margin:0 0 6px;font:700 1.2rem/1.2 ui-sans-serif,system-ui,sans-serif;color:#eef2ff;letter-spacing:0}
                .g4-card-login-1 input{padding:11px 13px;border-radius:8px;border:1px solid #26365c;background:#0e1424;color:#eef2ff;font:400 .9rem/1.4 ui-sans-serif,system-ui,sans-serif}
                .g4-card-login-1 input:focus{outline:2px solid #ff6b1a;outline-offset:1px}
                .g4-card-login-1 button{padding:12px;border:0;border-radius:8px;background:#ff6b1a;color:#0e1424;font:700 .9rem/1 ui-sans-serif,system-ui,sans-serif;text-transform:none;letter-spacing:0;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_card_2",
            name = "Formulario en Tarjeta · Alto contraste",
            category = LibraryCategory.LOGIN.name,
            description = "Campos apilados centrados con botón a ancho completo. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-card-login-2"><h2>Entrar</h2><input type="email" placeholder="correo@dominio.com"><input type="password" placeholder="Contraseña"><button type="button">Continuar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-card-login-2{display:flex;flex-direction:column;gap:11px;max-width:330px;padding:24px;background:#000000;border:2px solid #ffffff;border-radius:4px;box-shadow:none}
                .g4-card-login-2 h2{margin:0 0 6px;font:700 1.2rem/1.2 ui-sans-serif,system-ui,sans-serif;color:#ffffff;letter-spacing:0}
                .g4-card-login-2 input{padding:11px 13px;border-radius:2px;border:2px solid #ffffff;background:#000000;color:#ffffff;font:400 .9rem/1.4 ui-sans-serif,system-ui,sans-serif}
                .g4-card-login-2 input:focus{outline:2px solid #ffd400;outline-offset:1px}
                .g4-card-login-2 button{padding:12px;border:0;border-radius:2px;background:#ffd400;color:#000000;font:700 .9rem/1 ui-sans-serif,system-ui,sans-serif;text-transform:none;letter-spacing:0;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_card_3",
            name = "Formulario en Tarjeta · Gradiente",
            category = LibraryCategory.LOGIN.name,
            description = "Campos apilados centrados con botón a ancho completo. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-card-login-3"><h2>Entrar</h2><input type="email" placeholder="correo@dominio.com"><input type="password" placeholder="Contraseña"><button type="button">Continuar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-card-login-3{display:flex;flex-direction:column;gap:11px;max-width:330px;padding:24px;background:rgba(255,255,255,.14);border:1px solid rgba(255,255,255,.34);border-radius:20px;box-shadow:0 16px 40px rgba(20,8,48,.45)}
                .g4-card-login-3 h2{margin:0 0 6px;font:700 1.2rem/1.2 ui-sans-serif,system-ui,sans-serif;color:#ffffff;letter-spacing:0}
                .g4-card-login-3 input{padding:11px 13px;border-radius:12px;border:1px solid rgba(255,255,255,.34);background:linear-gradient(150deg,#2b1055,#7597de);color:#ffffff;font:400 .9rem/1.4 ui-sans-serif,system-ui,sans-serif}
                .g4-card-login-3 input:focus{outline:2px solid #ffffff;outline-offset:1px}
                .g4-card-login-3 button{padding:12px;border:0;border-radius:12px;background:#ffffff;color:#2b1055;font:700 .9rem/1 ui-sans-serif,system-ui,sans-serif;text-transform:none;letter-spacing:0;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_card_4",
            name = "Formulario en Tarjeta · Suizo",
            category = LibraryCategory.LOGIN.name,
            description = "Campos apilados centrados con botón a ancho completo. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-card-login-4"><h2>Entrar</h2><input type="email" placeholder="correo@dominio.com"><input type="password" placeholder="Contraseña"><button type="button">Continuar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-card-login-4{display:flex;flex-direction:column;gap:11px;max-width:330px;padding:24px;background:#ffffff;border:1px solid #dcdcd8;border-radius:0px;box-shadow:none}
                .g4-card-login-4 h2{margin:0 0 6px;font:700 1.2rem/1.2 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#0a0a0a;letter-spacing:-.01em}
                .g4-card-login-4 input{padding:11px 13px;border-radius:0px;border:1px solid #dcdcd8;background:#f7f7f5;color:#0a0a0a;font:400 .9rem/1.4 'Helvetica Neue',Helvetica,Arial,sans-serif}
                .g4-card-login-4 input:focus{outline:2px solid #e11d48;outline-offset:1px}
                .g4-card-login-4 button{padding:12px;border:0;border-radius:0px;background:#e11d48;color:#ffffff;font:700 .9rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;text-transform:none;letter-spacing:-.01em;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_split_0",
            name = "Acceso Partido · Clay",
            category = LibraryCategory.LOGIN.name,
            description = "Panel lateral de marca y formulario a la derecha. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-split-login-0"><aside><b>Taller</b><p>Tu taller de interfaces.</p></aside><form><input type="email" placeholder="correo"><input type="password" placeholder="clave"><button type="button">Entrar</button></form></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-split-login-0{display:grid;grid-template-columns:1fr;max-width:640px;background:#ffffff;border-radius:26px;overflow:hidden;box-shadow:0 14px 30px rgba(189,160,140,.35);border:1px solid #e6d9cf}
                .g4-split-login-0 aside{padding:24px 20px;background:#e07a5f;color:#ffffff;display:flex;flex-direction:column;justify-content:center;gap:8px}
                .g4-split-login-0 aside b{font:800 1.2rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;letter-spacing:0;text-transform:none}
                .g4-split-login-0 aside p{margin:0;font:400 .86rem/1.5 ui-rounded,'Segoe UI',system-ui,sans-serif;opacity:.85}
                .g4-split-login-0 form{padding:22px;display:flex;flex-direction:column;gap:10px}
                .g4-split-login-0 input{padding:11px 12px;border-radius:16px;border:1px solid #e6d9cf;background:#f6f1ec;color:#3d2c22;font:400 .9rem/1.4 ui-rounded,'Segoe UI',system-ui,sans-serif}
                .g4-split-login-0 button{padding:11px;border:0;border-radius:16px;background:#e07a5f;color:#ffffff;font:700 .88rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_split_1",
            name = "Acceso Partido · Cyber",
            category = LibraryCategory.LOGIN.name,
            description = "Panel lateral de marca y formulario a la derecha. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-split-login-1"><aside><b>Taller</b><p>Tu taller de interfaces.</p></aside><form><input type="email" placeholder="correo"><input type="password" placeholder="clave"><button type="button">Entrar</button></form></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-split-login-1{display:grid;grid-template-columns:1fr;max-width:640px;background:#0b1020;border-radius:6px;overflow:hidden;box-shadow:0 0 0 1px rgba(0,229,255,.18),0 0 24px rgba(0,229,255,.14);border:1px solid #1b2b4a}
                .g4-split-login-1 aside{padding:24px 20px;background:#00e5ff;color:#05070f;display:flex;flex-direction:column;justify-content:center;gap:8px}
                .g4-split-login-1 aside b{font:800 1.2rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;letter-spacing:.06em;text-transform:uppercase}
                .g4-split-login-1 aside p{margin:0;font:400 .86rem/1.5 ui-monospace,SFMono-Regular,Menlo,monospace;opacity:.85}
                .g4-split-login-1 form{padding:22px;display:flex;flex-direction:column;gap:10px}
                .g4-split-login-1 input{padding:11px 12px;border-radius:3px;border:1px solid #1b2b4a;background:#05070f;color:#e6f1ff;font:400 .9rem/1.4 ui-monospace,SFMono-Regular,Menlo,monospace}
                .g4-split-login-1 button{padding:11px;border:0;border-radius:3px;background:#00e5ff;color:#05070f;font:700 .88rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_split_2",
            name = "Acceso Partido · Papel",
            category = LibraryCategory.LOGIN.name,
            description = "Panel lateral de marca y formulario a la derecha. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-split-login-2"><aside><b>Taller</b><p>Tu taller de interfaces.</p></aside><form><input type="email" placeholder="correo"><input type="password" placeholder="clave"><button type="button">Entrar</button></form></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-split-login-2{display:grid;grid-template-columns:1fr;max-width:640px;background:#fffdf7;border-radius:3px;overflow:hidden;box-shadow:0 2px 0 rgba(43,42,38,.12);border:1px solid #ded7c5}
                .g4-split-login-2 aside{padding:24px 20px;background:#a8452a;color:#fdfbf4;display:flex;flex-direction:column;justify-content:center;gap:8px}
                .g4-split-login-2 aside b{font:800 1.2rem/1 Georgia,'Times New Roman',serif;letter-spacing:0;text-transform:none}
                .g4-split-login-2 aside p{margin:0;font:400 .86rem/1.5 Georgia,'Times New Roman',serif;opacity:.85}
                .g4-split-login-2 form{padding:22px;display:flex;flex-direction:column;gap:10px}
                .g4-split-login-2 input{padding:11px 12px;border-radius:2px;border:1px solid #ded7c5;background:#fdfbf4;color:#2b2a26;font:400 .9rem/1.4 Georgia,'Times New Roman',serif}
                .g4-split-login-2 button{padding:11px;border:0;border-radius:2px;background:#a8452a;color:#fdfbf4;font:700 .88rem/1 Georgia,'Times New Roman',serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_split_3",
            name = "Acceso Partido · Nórdico",
            category = LibraryCategory.LOGIN.name,
            description = "Panel lateral de marca y formulario a la derecha. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-split-login-3"><aside><b>Taller</b><p>Tu taller de interfaces.</p></aside><form><input type="email" placeholder="correo"><input type="password" placeholder="clave"><button type="button">Entrar</button></form></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-split-login-3{display:grid;grid-template-columns:1fr;max-width:640px;background:#ffffff;border-radius:12px;overflow:hidden;box-shadow:0 8px 22px rgba(29,42,51,.10);border:1px solid #d3dee6}
                .g4-split-login-3 aside{padding:24px 20px;background:#2563eb;color:#ffffff;display:flex;flex-direction:column;justify-content:center;gap:8px}
                .g4-split-login-3 aside b{font:800 1.2rem/1 system-ui,'Segoe UI',sans-serif;letter-spacing:0;text-transform:none}
                .g4-split-login-3 aside p{margin:0;font:400 .86rem/1.5 system-ui,'Segoe UI',sans-serif;opacity:.85}
                .g4-split-login-3 form{padding:22px;display:flex;flex-direction:column;gap:10px}
                .g4-split-login-3 input{padding:11px 12px;border-radius:8px;border:1px solid #d3dee6;background:#eef2f5;color:#1d2a33;font:400 .9rem/1.4 system-ui,'Segoe UI',sans-serif}
                .g4-split-login-3 button{padding:11px;border:0;border-radius:8px;background:#2563eb;color:#ffffff;font:700 .88rem/1 system-ui,'Segoe UI',sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_split_4",
            name = "Acceso Partido · Pixel",
            category = LibraryCategory.LOGIN.name,
            description = "Panel lateral de marca y formulario a la derecha. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-split-login-4"><aside><b>Taller</b><p>Tu taller de interfaces.</p></aside><form><input type="email" placeholder="correo"><input type="password" placeholder="clave"><button type="button">Entrar</button></form></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-split-login-4{display:grid;grid-template-columns:1fr;max-width:640px;background:#20243a;border-radius:0px;overflow:hidden;box-shadow:4px 4px 0 #0d0f1a;border:3px solid #7cf47c}
                .g4-split-login-4 aside{padding:24px 20px;background:#7cf47c;color:#171a2b;display:flex;flex-direction:column;justify-content:center;gap:8px}
                .g4-split-login-4 aside b{font:800 1.2rem/1 ui-monospace,'Courier New',monospace;letter-spacing:.1em;text-transform:uppercase}
                .g4-split-login-4 aside p{margin:0;font:400 .86rem/1.5 ui-monospace,'Courier New',monospace;opacity:.85}
                .g4-split-login-4 form{padding:22px;display:flex;flex-direction:column;gap:10px}
                .g4-split-login-4 input{padding:11px 12px;border-radius:0px;border:3px solid #7cf47c;background:#171a2b;color:#f2f2f7;font:400 .9rem/1.4 ui-monospace,'Courier New',monospace}
                .g4-split-login-4 button{padding:11px;border:0;border-radius:0px;background:#7cf47c;color:#171a2b;font:700 .88rem/1 ui-monospace,'Courier New',monospace;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_underline_0",
            name = "Campos Subrayados · Botánico",
            category = LibraryCategory.LOGIN.name,
            description = "Sin cajas: solo una línea bajo cada campo, estilo impreso. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-underline-login-0"><h2>Acceso</h2><label>Correo<input type="email" placeholder="nombre@dominio.com"></label><label>Clave<input type="password" placeholder="••••••••"></label><button type="button">Entrar →</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-underline-login-0{max-width:340px;padding:22px;background:#f2f6ef;font-family:ui-rounded,'Segoe UI',system-ui,sans-serif}
                .g4-underline-login-0 h2{margin:0 0 18px;font:400 1.35rem/1.2 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#22331f}
                .g4-underline-login-0 label{display:block;margin-bottom:16px;font:600 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#697d64}
                .g4-underline-login-0 input{display:block;width:100%;box-sizing:border-box;padding:8px 0;border:0;border-bottom:1px solid #22331f;background:transparent;color:#22331f;font:400 .95rem/1.5 ui-rounded,'Segoe UI',system-ui,sans-serif}
                .g4-underline-login-0 input:focus{outline:none;border-bottom-color:#4f7a3a}
                .g4-underline-login-0 button{align-self:flex-start;margin-top:4px;padding:10px 18px;border:0;background:#4f7a3a;color:#ffffff;font:700 .8rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;letter-spacing:.08em;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_underline_1",
            name = "Campos Subrayados · Lujo",
            category = LibraryCategory.LOGIN.name,
            description = "Sin cajas: solo una línea bajo cada campo, estilo impreso. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-underline-login-1"><h2>Acceso</h2><label>Correo<input type="email" placeholder="nombre@dominio.com"></label><label>Clave<input type="password" placeholder="••••••••"></label><button type="button">Entrar →</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-underline-login-1{max-width:340px;padding:22px;background:#12100e;font-family:Georgia,'Times New Roman',serif}
                .g4-underline-login-1 h2{margin:0 0 18px;font:400 1.35rem/1.2 Georgia,'Times New Roman',serif;color:#f5efe6}
                .g4-underline-login-1 label{display:block;margin-bottom:16px;font:600 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#a99e8f}
                .g4-underline-login-1 input{display:block;width:100%;box-sizing:border-box;padding:8px 0;border:0;border-bottom:1px solid #f5efe6;background:transparent;color:#f5efe6;font:400 .95rem/1.5 Georgia,'Times New Roman',serif}
                .g4-underline-login-1 input:focus{outline:none;border-bottom-color:#c9a227}
                .g4-underline-login-1 button{align-self:flex-start;margin-top:4px;padding:10px 18px;border:0;background:#c9a227;color:#12100e;font:700 .8rem/1 Georgia,'Times New Roman',serif;letter-spacing:.08em;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_underline_2",
            name = "Campos Subrayados · Monocromo",
            category = LibraryCategory.LOGIN.name,
            description = "Sin cajas: solo una línea bajo cada campo, estilo impreso. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-underline-login-2"><h2>Acceso</h2><label>Correo<input type="email" placeholder="nombre@dominio.com"></label><label>Clave<input type="password" placeholder="••••••••"></label><button type="button">Entrar →</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-underline-login-2{max-width:340px;padding:22px;background:#ffffff;font-family:ui-sans-serif,system-ui,-apple-system,sans-serif}
                .g4-underline-login-2 h2{margin:0 0 18px;font:400 1.35rem/1.2 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113}
                .g4-underline-login-2 label{display:block;margin-bottom:16px;font:600 .64rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#6b7280}
                .g4-underline-login-2 input{display:block;width:100%;box-sizing:border-box;padding:8px 0;border:0;border-bottom:1px solid #111113;background:transparent;color:#111113;font:400 .95rem/1.5 ui-sans-serif,system-ui,-apple-system,sans-serif}
                .g4-underline-login-2 input:focus{outline:none;border-bottom-color:#111113}
                .g4-underline-login-2 button{align-self:flex-start;margin-top:4px;padding:10px 18px;border:0;background:#111113;color:#ffffff;font:700 .8rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;letter-spacing:.08em;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_underline_3",
            name = "Campos Subrayados · Duotono",
            category = LibraryCategory.LOGIN.name,
            description = "Sin cajas: solo una línea bajo cada campo, estilo impreso. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-underline-login-3"><h2>Acceso</h2><label>Correo<input type="email" placeholder="nombre@dominio.com"></label><label>Clave<input type="password" placeholder="••••••••"></label><button type="button">Entrar →</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-underline-login-3{max-width:340px;padding:22px;background:#0e1424;font-family:ui-sans-serif,system-ui,sans-serif}
                .g4-underline-login-3 h2{margin:0 0 18px;font:400 1.35rem/1.2 ui-sans-serif,system-ui,sans-serif;color:#eef2ff}
                .g4-underline-login-3 label{display:block;margin-bottom:16px;font:600 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#8fa3c8}
                .g4-underline-login-3 input{display:block;width:100%;box-sizing:border-box;padding:8px 0;border:0;border-bottom:1px solid #eef2ff;background:transparent;color:#eef2ff;font:400 .95rem/1.5 ui-sans-serif,system-ui,sans-serif}
                .g4-underline-login-3 input:focus{outline:none;border-bottom-color:#ff6b1a}
                .g4-underline-login-3 button{align-self:flex-start;margin-top:4px;padding:10px 18px;border:0;background:#ff6b1a;color:#0e1424;font:700 .8rem/1 ui-sans-serif,system-ui,sans-serif;letter-spacing:.08em;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_underline_4",
            name = "Campos Subrayados · Alto contraste",
            category = LibraryCategory.LOGIN.name,
            description = "Sin cajas: solo una línea bajo cada campo, estilo impreso. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-underline-login-4"><h2>Acceso</h2><label>Correo<input type="email" placeholder="nombre@dominio.com"></label><label>Clave<input type="password" placeholder="••••••••"></label><button type="button">Entrar →</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-underline-login-4{max-width:340px;padding:22px;background:#000000;font-family:ui-sans-serif,system-ui,sans-serif}
                .g4-underline-login-4 h2{margin:0 0 18px;font:400 1.35rem/1.2 ui-sans-serif,system-ui,sans-serif;color:#ffffff}
                .g4-underline-login-4 label{display:block;margin-bottom:16px;font:600 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#d4d4d4}
                .g4-underline-login-4 input{display:block;width:100%;box-sizing:border-box;padding:8px 0;border:0;border-bottom:2px solid #ffffff;background:transparent;color:#ffffff;font:400 .95rem/1.5 ui-sans-serif,system-ui,sans-serif}
                .g4-underline-login-4 input:focus{outline:none;border-bottom-color:#ffd400}
                .g4-underline-login-4 button{align-self:flex-start;margin-top:4px;padding:10px 18px;border:0;background:#ffd400;color:#000000;font:700 .8rem/1 ui-sans-serif,system-ui,sans-serif;letter-spacing:.08em;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_code_0",
            name = "Acceso por Código · Gradiente",
            category = LibraryCategory.LOGIN.name,
            description = "Cuatro casillas de código con aviso y reenvío. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-code-login-0"><p class="t">Introduce el código</p><div class="pin"><input maxlength="1" value="4"><input maxlength="1" value="8"><input maxlength="1"><input maxlength="1"></div><small>Lo enviamos a ···4821</small><button type="button">Verificar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-code-login-0{max-width:320px;padding:22px;background:rgba(255,255,255,.14);border:1px solid rgba(255,255,255,.34);border-radius:20px;display:flex;flex-direction:column;gap:14px}
                .g4-code-login-0 .t{margin:0;text-align:center;font:600 .9rem/1.4 ui-sans-serif,system-ui,sans-serif;color:#ffffff}
                .g4-code-login-0 .pin{display:flex;gap:8px;justify-content:center}
                .g4-code-login-0 .pin input{width:46px;height:52px;text-align:center;font:700 1.2rem/1 ui-monospace,Menlo,monospace;color:#ffffff;background:linear-gradient(150deg,#2b1055,#7597de);border:1px solid rgba(255,255,255,.34);border-radius:12px}
                .g4-code-login-0 .pin input:focus{outline:2px solid #ffffff;outline-offset:1px}
                .g4-code-login-0 small{text-align:center;font:400 .72rem/1 ui-monospace,Menlo,monospace;color:#e0e7ff;letter-spacing:.04em}
                .g4-code-login-0 button{padding:12px;border:0;border-radius:12px;background:#ffffff;color:#2b1055;font:700 .88rem/1 ui-sans-serif,system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_code_1",
            name = "Acceso por Código · Suizo",
            category = LibraryCategory.LOGIN.name,
            description = "Cuatro casillas de código con aviso y reenvío. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-code-login-1"><p class="t">Introduce el código</p><div class="pin"><input maxlength="1" value="4"><input maxlength="1" value="8"><input maxlength="1"><input maxlength="1"></div><small>Lo enviamos a ···4821</small><button type="button">Verificar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-code-login-1{max-width:320px;padding:22px;background:#ffffff;border:1px solid #dcdcd8;border-radius:0px;display:flex;flex-direction:column;gap:14px}
                .g4-code-login-1 .t{margin:0;text-align:center;font:600 .9rem/1.4 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#0a0a0a}
                .g4-code-login-1 .pin{display:flex;gap:8px;justify-content:center}
                .g4-code-login-1 .pin input{width:46px;height:52px;text-align:center;font:700 1.2rem/1 ui-monospace,Menlo,monospace;color:#0a0a0a;background:#f7f7f5;border:1px solid #dcdcd8;border-radius:0px}
                .g4-code-login-1 .pin input:focus{outline:2px solid #e11d48;outline-offset:1px}
                .g4-code-login-1 small{text-align:center;font:400 .72rem/1 ui-monospace,Menlo,monospace;color:#767676;letter-spacing:.04em}
                .g4-code-login-1 button{padding:12px;border:0;border-radius:0px;background:#e11d48;color:#ffffff;font:700 .88rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_code_2",
            name = "Acceso por Código · Clay",
            category = LibraryCategory.LOGIN.name,
            description = "Cuatro casillas de código con aviso y reenvío. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-code-login-2"><p class="t">Introduce el código</p><div class="pin"><input maxlength="1" value="4"><input maxlength="1" value="8"><input maxlength="1"><input maxlength="1"></div><small>Lo enviamos a ···4821</small><button type="button">Verificar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-code-login-2{max-width:320px;padding:22px;background:#ffffff;border:1px solid #e6d9cf;border-radius:26px;display:flex;flex-direction:column;gap:14px}
                .g4-code-login-2 .t{margin:0;text-align:center;font:600 .9rem/1.4 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#3d2c22}
                .g4-code-login-2 .pin{display:flex;gap:8px;justify-content:center}
                .g4-code-login-2 .pin input{width:46px;height:52px;text-align:center;font:700 1.2rem/1 ui-monospace,Menlo,monospace;color:#3d2c22;background:#f6f1ec;border:1px solid #e6d9cf;border-radius:16px}
                .g4-code-login-2 .pin input:focus{outline:2px solid #e07a5f;outline-offset:1px}
                .g4-code-login-2 small{text-align:center;font:400 .72rem/1 ui-monospace,Menlo,monospace;color:#8a7365;letter-spacing:.04em}
                .g4-code-login-2 button{padding:12px;border:0;border-radius:16px;background:#e07a5f;color:#ffffff;font:700 .88rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_code_3",
            name = "Acceso por Código · Cyber",
            category = LibraryCategory.LOGIN.name,
            description = "Cuatro casillas de código con aviso y reenvío. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-code-login-3"><p class="t">Introduce el código</p><div class="pin"><input maxlength="1" value="4"><input maxlength="1" value="8"><input maxlength="1"><input maxlength="1"></div><small>Lo enviamos a ···4821</small><button type="button">Verificar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-code-login-3{max-width:320px;padding:22px;background:#0b1020;border:1px solid #1b2b4a;border-radius:6px;display:flex;flex-direction:column;gap:14px}
                .g4-code-login-3 .t{margin:0;text-align:center;font:600 .9rem/1.4 ui-monospace,SFMono-Regular,Menlo,monospace;color:#e6f1ff}
                .g4-code-login-3 .pin{display:flex;gap:8px;justify-content:center}
                .g4-code-login-3 .pin input{width:46px;height:52px;text-align:center;font:700 1.2rem/1 ui-monospace,Menlo,monospace;color:#e6f1ff;background:#05070f;border:1px solid #1b2b4a;border-radius:3px}
                .g4-code-login-3 .pin input:focus{outline:2px solid #00e5ff;outline-offset:1px}
                .g4-code-login-3 small{text-align:center;font:400 .72rem/1 ui-monospace,Menlo,monospace;color:#7c8db5;letter-spacing:.04em}
                .g4-code-login-3 button{padding:12px;border:0;border-radius:3px;background:#00e5ff;color:#05070f;font:700 .88rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_code_4",
            name = "Acceso por Código · Papel",
            category = LibraryCategory.LOGIN.name,
            description = "Cuatro casillas de código con aviso y reenvío. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-code-login-4"><p class="t">Introduce el código</p><div class="pin"><input maxlength="1" value="4"><input maxlength="1" value="8"><input maxlength="1"><input maxlength="1"></div><small>Lo enviamos a ···4821</small><button type="button">Verificar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-code-login-4{max-width:320px;padding:22px;background:#fffdf7;border:1px solid #ded7c5;border-radius:3px;display:flex;flex-direction:column;gap:14px}
                .g4-code-login-4 .t{margin:0;text-align:center;font:600 .9rem/1.4 Georgia,'Times New Roman',serif;color:#2b2a26}
                .g4-code-login-4 .pin{display:flex;gap:8px;justify-content:center}
                .g4-code-login-4 .pin input{width:46px;height:52px;text-align:center;font:700 1.2rem/1 ui-monospace,Menlo,monospace;color:#2b2a26;background:#fdfbf4;border:1px solid #ded7c5;border-radius:2px}
                .g4-code-login-4 .pin input:focus{outline:2px solid #a8452a;outline-offset:1px}
                .g4-code-login-4 small{text-align:center;font:400 .72rem/1 ui-monospace,Menlo,monospace;color:#86837a;letter-spacing:.04em}
                .g4-code-login-4 button{padding:12px;border:0;border-radius:2px;background:#a8452a;color:#fdfbf4;font:700 .88rem/1 Georgia,'Times New Roman',serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_social_0",
            name = "Acceso con Redes · Nórdico",
            category = LibraryCategory.LOGIN.name,
            description = "Botones sociales primero, divisor y formulario debajo. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-social-login-0"><button class="s" type="button">Continuar con Google</button><button class="s" type="button">Continuar con Apple</button><div class="or"><span>o con tu correo</span></div><input type="email" placeholder="correo@dominio.com"><button type="button">Entrar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-social-login-0{display:flex;flex-direction:column;gap:10px;max-width:330px;padding:22px;background:#ffffff;border-radius:12px;border:1px solid #d3dee6}
                .g4-social-login-0 .s{padding:11px;background:#eef2f5;color:#1d2a33;border:1px solid #d3dee6;border-radius:8px;font:600 .86rem/1 system-ui,'Segoe UI',sans-serif;cursor:pointer}
                .g4-social-login-0 .or{display:flex;align-items:center;gap:10px;margin:2px 0;color:#6b7f8c;font:500 .68rem/1 ui-monospace,Menlo,monospace;letter-spacing:.1em;text-transform:uppercase}
                .g4-social-login-0 .or::before,.g4-social-login-0 .or::after{content:"";flex:1;height:1px;background:#d3dee6}
                .g4-social-login-0 input{padding:11px 12px;border-radius:8px;border:1px solid #d3dee6;background:#eef2f5;color:#1d2a33;font:400 .9rem/1.4 system-ui,'Segoe UI',sans-serif}
                .g4-social-login-0 button:last-child{padding:12px;border:0;border-radius:8px;background:#2563eb;color:#ffffff;font:700 .9rem/1 system-ui,'Segoe UI',sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_social_1",
            name = "Acceso con Redes · Pixel",
            category = LibraryCategory.LOGIN.name,
            description = "Botones sociales primero, divisor y formulario debajo. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-social-login-1"><button class="s" type="button">Continuar con Google</button><button class="s" type="button">Continuar con Apple</button><div class="or"><span>o con tu correo</span></div><input type="email" placeholder="correo@dominio.com"><button type="button">Entrar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-social-login-1{display:flex;flex-direction:column;gap:10px;max-width:330px;padding:22px;background:#20243a;border-radius:0px;border:3px solid #7cf47c}
                .g4-social-login-1 .s{padding:11px;background:#171a2b;color:#f2f2f7;border:3px solid #7cf47c;border-radius:0px;font:600 .86rem/1 ui-monospace,'Courier New',monospace;cursor:pointer}
                .g4-social-login-1 .or{display:flex;align-items:center;gap:10px;margin:2px 0;color:#9aa0bd;font:500 .68rem/1 ui-monospace,'Courier New',monospace;letter-spacing:.1em;text-transform:uppercase}
                .g4-social-login-1 .or::before,.g4-social-login-1 .or::after{content:"";flex:1;height:1px;background:#7cf47c}
                .g4-social-login-1 input{padding:11px 12px;border-radius:0px;border:3px solid #7cf47c;background:#171a2b;color:#f2f2f7;font:400 .9rem/1.4 ui-monospace,'Courier New',monospace}
                .g4-social-login-1 button:last-child{padding:12px;border:0;border-radius:0px;background:#7cf47c;color:#171a2b;font:700 .9rem/1 ui-monospace,'Courier New',monospace;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_social_2",
            name = "Acceso con Redes · Botánico",
            category = LibraryCategory.LOGIN.name,
            description = "Botones sociales primero, divisor y formulario debajo. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-social-login-2"><button class="s" type="button">Continuar con Google</button><button class="s" type="button">Continuar con Apple</button><div class="or"><span>o con tu correo</span></div><input type="email" placeholder="correo@dominio.com"><button type="button">Entrar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-social-login-2{display:flex;flex-direction:column;gap:10px;max-width:330px;padding:22px;background:#ffffff;border-radius:18px;border:1px solid #d5e2cc}
                .g4-social-login-2 .s{padding:11px;background:#f2f6ef;color:#22331f;border:1px solid #d5e2cc;border-radius:12px;font:600 .86rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;cursor:pointer}
                .g4-social-login-2 .or{display:flex;align-items:center;gap:10px;margin:2px 0;color:#697d64;font:500 .68rem/1 ui-monospace,Menlo,monospace;letter-spacing:.1em;text-transform:uppercase}
                .g4-social-login-2 .or::before,.g4-social-login-2 .or::after{content:"";flex:1;height:1px;background:#d5e2cc}
                .g4-social-login-2 input{padding:11px 12px;border-radius:12px;border:1px solid #d5e2cc;background:#f2f6ef;color:#22331f;font:400 .9rem/1.4 ui-rounded,'Segoe UI',system-ui,sans-serif}
                .g4-social-login-2 button:last-child{padding:12px;border:0;border-radius:12px;background:#4f7a3a;color:#ffffff;font:700 .9rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_social_3",
            name = "Acceso con Redes · Lujo",
            category = LibraryCategory.LOGIN.name,
            description = "Botones sociales primero, divisor y formulario debajo. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-social-login-3"><button class="s" type="button">Continuar con Google</button><button class="s" type="button">Continuar con Apple</button><div class="or"><span>o con tu correo</span></div><input type="email" placeholder="correo@dominio.com"><button type="button">Entrar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-social-login-3{display:flex;flex-direction:column;gap:10px;max-width:330px;padding:22px;background:#1c1917;border-radius:2px;border:1px solid #3a332b}
                .g4-social-login-3 .s{padding:11px;background:#12100e;color:#f5efe6;border:1px solid #3a332b;border-radius:2px;font:600 .86rem/1 Georgia,'Times New Roman',serif;cursor:pointer}
                .g4-social-login-3 .or{display:flex;align-items:center;gap:10px;margin:2px 0;color:#a99e8f;font:500 .68rem/1 ui-monospace,Menlo,monospace;letter-spacing:.1em;text-transform:uppercase}
                .g4-social-login-3 .or::before,.g4-social-login-3 .or::after{content:"";flex:1;height:1px;background:#3a332b}
                .g4-social-login-3 input{padding:11px 12px;border-radius:2px;border:1px solid #3a332b;background:#12100e;color:#f5efe6;font:400 .9rem/1.4 Georgia,'Times New Roman',serif}
                .g4-social-login-3 button:last-child{padding:12px;border:0;border-radius:2px;background:#c9a227;color:#12100e;font:700 .9rem/1 Georgia,'Times New Roman',serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_login_social_4",
            name = "Acceso con Redes · Monocromo",
            category = LibraryCategory.LOGIN.name,
            description = "Botones sociales primero, divisor y formulario debajo. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-social-login-4"><button class="s" type="button">Continuar con Google</button><button class="s" type="button">Continuar con Apple</button><div class="or"><span>o con tu correo</span></div><input type="email" placeholder="correo@dominio.com"><button type="button">Entrar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-social-login-4{display:flex;flex-direction:column;gap:10px;max-width:330px;padding:22px;background:#f4f4f5;border-radius:10px;border:1px solid #d4d4d8}
                .g4-social-login-4 .s{padding:11px;background:#ffffff;color:#111113;border:1px solid #d4d4d8;border-radius:6px;font:600 .86rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;cursor:pointer}
                .g4-social-login-4 .or{display:flex;align-items:center;gap:10px;margin:2px 0;color:#6b7280;font:500 .68rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;letter-spacing:.1em;text-transform:uppercase}
                .g4-social-login-4 .or::before,.g4-social-login-4 .or::after{content:"";flex:1;height:1px;background:#d4d4d8}
                .g4-social-login-4 input{padding:11px 12px;border-radius:6px;border:1px solid #d4d4d8;background:#ffffff;color:#111113;font:400 .9rem/1.4 ui-sans-serif,system-ui,-apple-system,sans-serif}
                .g4-social-login-4 button:last-child{padding:12px;border:0;border-radius:6px;background:#111113;color:#ffffff;font:700 .9rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val buttonDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g4_btn_solid_0",
            name = "Botón Macizo · Monocromo",
            category = LibraryCategory.BUTTONS.name,
            description = "Relleno de color, texto centrado y estado pulsado visible. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <button class="g4-solid-btn-0" type="button">Guardar cambios</button>
            """.trimIndent(),
            cssSnippet = """
                .g4-solid-btn-0{padding:12px 24px;border:0;border-radius:6px;background:#111113;color:#ffffff;font:700 .9rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;letter-spacing:0;text-transform:none;cursor:pointer;box-shadow:0 1px 2px rgba(17,17,19,.08)}
                .g4-solid-btn-0:active{transform:translateY(1px)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_solid_1",
            name = "Botón Macizo · Duotono",
            category = LibraryCategory.BUTTONS.name,
            description = "Relleno de color, texto centrado y estado pulsado visible. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <button class="g4-solid-btn-1" type="button">Guardar cambios</button>
            """.trimIndent(),
            cssSnippet = """
                .g4-solid-btn-1{padding:12px 24px;border:0;border-radius:8px;background:#ff6b1a;color:#0e1424;font:700 .9rem/1 ui-sans-serif,system-ui,sans-serif;letter-spacing:0;text-transform:none;cursor:pointer;box-shadow:0 10px 26px rgba(4,8,18,.5)}
                .g4-solid-btn-1:active{transform:translateY(1px)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_solid_2",
            name = "Botón Macizo · Alto contraste",
            category = LibraryCategory.BUTTONS.name,
            description = "Relleno de color, texto centrado y estado pulsado visible. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <button class="g4-solid-btn-2" type="button">Guardar cambios</button>
            """.trimIndent(),
            cssSnippet = """
                .g4-solid-btn-2{padding:12px 24px;border:0;border-radius:2px;background:#ffd400;color:#000000;font:700 .9rem/1 ui-sans-serif,system-ui,sans-serif;letter-spacing:0;text-transform:none;cursor:pointer;box-shadow:none}
                .g4-solid-btn-2:active{transform:translateY(1px)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_solid_3",
            name = "Botón Macizo · Gradiente",
            category = LibraryCategory.BUTTONS.name,
            description = "Relleno de color, texto centrado y estado pulsado visible. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <button class="g4-solid-btn-3" type="button">Guardar cambios</button>
            """.trimIndent(),
            cssSnippet = """
                .g4-solid-btn-3{padding:12px 24px;border:0;border-radius:12px;background:#ffffff;color:#2b1055;font:700 .9rem/1 ui-sans-serif,system-ui,sans-serif;letter-spacing:0;text-transform:none;cursor:pointer;box-shadow:0 16px 40px rgba(20,8,48,.45)}
                .g4-solid-btn-3:active{transform:translateY(1px)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_solid_4",
            name = "Botón Macizo · Suizo",
            category = LibraryCategory.BUTTONS.name,
            description = "Relleno de color, texto centrado y estado pulsado visible. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <button class="g4-solid-btn-4" type="button">Guardar cambios</button>
            """.trimIndent(),
            cssSnippet = """
                .g4-solid-btn-4{padding:12px 24px;border:0;border-radius:0px;background:#e11d48;color:#ffffff;font:700 .9rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;letter-spacing:-.01em;text-transform:none;cursor:pointer;box-shadow:none}
                .g4-solid-btn-4:active{transform:translateY(1px)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_outline_0",
            name = "Botón de Contorno · Clay",
            category = LibraryCategory.BUTTONS.name,
            description = "Borde marcado sobre fondo transparente, sin relleno. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <button class="g4-outline-btn-0" type="button">Ver detalles</button>
            """.trimIndent(),
            cssSnippet = """
                .g4-outline-btn-0{padding:11px 22px;background:transparent;border:1px solid #e07a5f;border-radius:16px;color:#e07a5f;font:700 .88rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;letter-spacing:0;text-transform:none;cursor:pointer}
                .g4-outline-btn-0:hover{background:#e07a5f;color:#ffffff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_outline_1",
            name = "Botón de Contorno · Cyber",
            category = LibraryCategory.BUTTONS.name,
            description = "Borde marcado sobre fondo transparente, sin relleno. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <button class="g4-outline-btn-1" type="button">Ver detalles</button>
            """.trimIndent(),
            cssSnippet = """
                .g4-outline-btn-1{padding:11px 22px;background:transparent;border:1px solid #00e5ff;border-radius:3px;color:#00e5ff;font:700 .88rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;letter-spacing:.06em;text-transform:uppercase;cursor:pointer}
                .g4-outline-btn-1:hover{background:#00e5ff;color:#05070f}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_outline_2",
            name = "Botón de Contorno · Papel",
            category = LibraryCategory.BUTTONS.name,
            description = "Borde marcado sobre fondo transparente, sin relleno. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <button class="g4-outline-btn-2" type="button">Ver detalles</button>
            """.trimIndent(),
            cssSnippet = """
                .g4-outline-btn-2{padding:11px 22px;background:transparent;border:1px solid #a8452a;border-radius:2px;color:#a8452a;font:700 .88rem/1 Georgia,'Times New Roman',serif;letter-spacing:0;text-transform:none;cursor:pointer}
                .g4-outline-btn-2:hover{background:#a8452a;color:#fdfbf4}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_outline_3",
            name = "Botón de Contorno · Nórdico",
            category = LibraryCategory.BUTTONS.name,
            description = "Borde marcado sobre fondo transparente, sin relleno. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <button class="g4-outline-btn-3" type="button">Ver detalles</button>
            """.trimIndent(),
            cssSnippet = """
                .g4-outline-btn-3{padding:11px 22px;background:transparent;border:1px solid #2563eb;border-radius:8px;color:#2563eb;font:700 .88rem/1 system-ui,'Segoe UI',sans-serif;letter-spacing:0;text-transform:none;cursor:pointer}
                .g4-outline-btn-3:hover{background:#2563eb;color:#ffffff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_outline_4",
            name = "Botón de Contorno · Pixel",
            category = LibraryCategory.BUTTONS.name,
            description = "Borde marcado sobre fondo transparente, sin relleno. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <button class="g4-outline-btn-4" type="button">Ver detalles</button>
            """.trimIndent(),
            cssSnippet = """
                .g4-outline-btn-4{padding:11px 22px;background:transparent;border:3px solid #7cf47c;border-radius:0px;color:#7cf47c;font:700 .88rem/1 ui-monospace,'Courier New',monospace;letter-spacing:.1em;text-transform:uppercase;cursor:pointer}
                .g4-outline-btn-4:hover{background:#7cf47c;color:#171a2b}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_icon_0",
            name = "Botón con Icono · Botánico",
            category = LibraryCategory.BUTTONS.name,
            description = "Icono SVG en línea con la etiqueta, alineados al centro. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <button class="g4-icon-btn-0" type="button"><svg viewBox="0 0 16 16" width="14" height="14" fill="none" stroke="currentColor" stroke-width="1.8"><path d="M2 8h10M9 4l4 4-4 4"/></svg><span>Abrir editor</span></button>
            """.trimIndent(),
            cssSnippet = """
                .g4-icon-btn-0{display:inline-flex;align-items:center;gap:9px;padding:11px 20px;border:1px solid #d5e2cc;border-radius:999px;background:#ffffff;color:#22331f;font:600 .86rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;letter-spacing:0;cursor:pointer}
                .g4-icon-btn-0 svg{flex:0 0 14px;color:#4f7a3a}
                .g4-icon-btn-0:hover{border-color:#4f7a3a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_icon_1",
            name = "Botón con Icono · Lujo",
            category = LibraryCategory.BUTTONS.name,
            description = "Icono SVG en línea con la etiqueta, alineados al centro. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <button class="g4-icon-btn-1" type="button"><svg viewBox="0 0 16 16" width="14" height="14" fill="none" stroke="currentColor" stroke-width="1.8"><path d="M2 8h10M9 4l4 4-4 4"/></svg><span>Abrir editor</span></button>
            """.trimIndent(),
            cssSnippet = """
                .g4-icon-btn-1{display:inline-flex;align-items:center;gap:9px;padding:11px 20px;border:1px solid #3a332b;border-radius:999px;background:#1c1917;color:#f5efe6;font:600 .86rem/1 Georgia,'Times New Roman',serif;letter-spacing:.04em;cursor:pointer}
                .g4-icon-btn-1 svg{flex:0 0 14px;color:#c9a227}
                .g4-icon-btn-1:hover{border-color:#c9a227}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_icon_2",
            name = "Botón con Icono · Monocromo",
            category = LibraryCategory.BUTTONS.name,
            description = "Icono SVG en línea con la etiqueta, alineados al centro. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <button class="g4-icon-btn-2" type="button"><svg viewBox="0 0 16 16" width="14" height="14" fill="none" stroke="currentColor" stroke-width="1.8"><path d="M2 8h10M9 4l4 4-4 4"/></svg><span>Abrir editor</span></button>
            """.trimIndent(),
            cssSnippet = """
                .g4-icon-btn-2{display:inline-flex;align-items:center;gap:9px;padding:11px 20px;border:1px solid #d4d4d8;border-radius:999px;background:#f4f4f5;color:#111113;font:600 .86rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;letter-spacing:0;cursor:pointer}
                .g4-icon-btn-2 svg{flex:0 0 14px;color:#111113}
                .g4-icon-btn-2:hover{border-color:#111113}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_icon_3",
            name = "Botón con Icono · Duotono",
            category = LibraryCategory.BUTTONS.name,
            description = "Icono SVG en línea con la etiqueta, alineados al centro. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <button class="g4-icon-btn-3" type="button"><svg viewBox="0 0 16 16" width="14" height="14" fill="none" stroke="currentColor" stroke-width="1.8"><path d="M2 8h10M9 4l4 4-4 4"/></svg><span>Abrir editor</span></button>
            """.trimIndent(),
            cssSnippet = """
                .g4-icon-btn-3{display:inline-flex;align-items:center;gap:9px;padding:11px 20px;border:1px solid #26365c;border-radius:999px;background:#16203a;color:#eef2ff;font:600 .86rem/1 ui-sans-serif,system-ui,sans-serif;letter-spacing:0;cursor:pointer}
                .g4-icon-btn-3 svg{flex:0 0 14px;color:#ff6b1a}
                .g4-icon-btn-3:hover{border-color:#ff6b1a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_icon_4",
            name = "Botón con Icono · Alto contraste",
            category = LibraryCategory.BUTTONS.name,
            description = "Icono SVG en línea con la etiqueta, alineados al centro. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <button class="g4-icon-btn-4" type="button"><svg viewBox="0 0 16 16" width="14" height="14" fill="none" stroke="currentColor" stroke-width="1.8"><path d="M2 8h10M9 4l4 4-4 4"/></svg><span>Abrir editor</span></button>
            """.trimIndent(),
            cssSnippet = """
                .g4-icon-btn-4{display:inline-flex;align-items:center;gap:9px;padding:11px 20px;border:2px solid #ffffff;border-radius:999px;background:#000000;color:#ffffff;font:600 .86rem/1 ui-sans-serif,system-ui,sans-serif;letter-spacing:0;cursor:pointer}
                .g4-icon-btn-4 svg{flex:0 0 14px;color:#ffd400}
                .g4-icon-btn-4:hover{border-color:#ffd400}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_group_0",
            name = "Grupo Segmentado · Gradiente",
            category = LibraryCategory.BUTTONS.name,
            description = "Tres opciones mutuamente excluyentes en una sola pieza. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-group-btn-0"><button class="on" type="button">Mes</button><button type="button">Trimestre</button><button type="button">Año</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-group-btn-0{display:inline-flex;padding:3px;gap:2px;background:rgba(255,255,255,.22);border:1px solid rgba(255,255,255,.34);border-radius:12px}
                .g4-group-btn-0 button{padding:8px 15px;border:0;border-radius:calc(12px - 2px);background:transparent;color:#e0e7ff;font:600 .8rem/1 ui-sans-serif,system-ui,sans-serif;cursor:pointer}
                .g4-group-btn-0 button.on{background:#ffffff;color:#2b1055}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_group_1",
            name = "Grupo Segmentado · Suizo",
            category = LibraryCategory.BUTTONS.name,
            description = "Tres opciones mutuamente excluyentes en una sola pieza. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-group-btn-1"><button class="on" type="button">Mes</button><button type="button">Trimestre</button><button type="button">Año</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-group-btn-1{display:inline-flex;padding:3px;gap:2px;background:#efefec;border:1px solid #dcdcd8;border-radius:0px}
                .g4-group-btn-1 button{padding:8px 15px;border:0;border-radius:calc(0px - 2px);background:transparent;color:#767676;font:600 .8rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;cursor:pointer}
                .g4-group-btn-1 button.on{background:#e11d48;color:#ffffff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_group_2",
            name = "Grupo Segmentado · Clay",
            category = LibraryCategory.BUTTONS.name,
            description = "Tres opciones mutuamente excluyentes en una sola pieza. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-group-btn-2"><button class="on" type="button">Mes</button><button type="button">Trimestre</button><button type="button">Año</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-group-btn-2{display:inline-flex;padding:3px;gap:2px;background:#efe6de;border:1px solid #e6d9cf;border-radius:16px}
                .g4-group-btn-2 button{padding:8px 15px;border:0;border-radius:calc(16px - 2px);background:transparent;color:#8a7365;font:600 .8rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;cursor:pointer}
                .g4-group-btn-2 button.on{background:#e07a5f;color:#ffffff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_group_3",
            name = "Grupo Segmentado · Cyber",
            category = LibraryCategory.BUTTONS.name,
            description = "Tres opciones mutuamente excluyentes en una sola pieza. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-group-btn-3"><button class="on" type="button">Mes</button><button type="button">Trimestre</button><button type="button">Año</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-group-btn-3{display:inline-flex;padding:3px;gap:2px;background:#111a30;border:1px solid #1b2b4a;border-radius:3px}
                .g4-group-btn-3 button{padding:8px 15px;border:0;border-radius:calc(3px - 2px);background:transparent;color:#7c8db5;font:600 .8rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;cursor:pointer}
                .g4-group-btn-3 button.on{background:#00e5ff;color:#05070f}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_group_4",
            name = "Grupo Segmentado · Papel",
            category = LibraryCategory.BUTTONS.name,
            description = "Tres opciones mutuamente excluyentes en una sola pieza. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-group-btn-4"><button class="on" type="button">Mes</button><button type="button">Trimestre</button><button type="button">Año</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-group-btn-4{display:inline-flex;padding:3px;gap:2px;background:#f4efe2;border:1px solid #ded7c5;border-radius:2px}
                .g4-group-btn-4 button{padding:8px 15px;border:0;border-radius:calc(2px - 2px);background:transparent;color:#86837a;font:600 .8rem/1 Georgia,'Times New Roman',serif;cursor:pointer}
                .g4-group-btn-4 button.on{background:#a8452a;color:#fdfbf4}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_link_0",
            name = "Enlace con Flecha · Nórdico",
            category = LibraryCategory.BUTTONS.name,
            description = "Texto subrayado con flecha que se desplaza al pasar el cursor. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <a class="g4-link-btn-0" href="#">Leer el caso completo<span aria-hidden="true">→</span></a>
            """.trimIndent(),
            cssSnippet = """
                .g4-link-btn-0{display:inline-flex;align-items:center;gap:7px;padding:6px 0;color:#2563eb;font:700 .88rem/1.2 system-ui,'Segoe UI',sans-serif;letter-spacing:0;text-decoration:none;border-bottom:1px solid #2563eb}
                .g4-link-btn-0 span{transition:transform .18s}
                .g4-link-btn-0:hover span{transform:translateX(4px)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_link_1",
            name = "Enlace con Flecha · Pixel",
            category = LibraryCategory.BUTTONS.name,
            description = "Texto subrayado con flecha que se desplaza al pasar el cursor. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <a class="g4-link-btn-1" href="#">Leer el caso completo<span aria-hidden="true">→</span></a>
            """.trimIndent(),
            cssSnippet = """
                .g4-link-btn-1{display:inline-flex;align-items:center;gap:7px;padding:6px 0;color:#7cf47c;font:700 .88rem/1.2 ui-monospace,'Courier New',monospace;letter-spacing:.1em;text-decoration:none;border-bottom:3px solid #7cf47c}
                .g4-link-btn-1 span{transition:transform .18s}
                .g4-link-btn-1:hover span{transform:translateX(4px)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_link_2",
            name = "Enlace con Flecha · Botánico",
            category = LibraryCategory.BUTTONS.name,
            description = "Texto subrayado con flecha que se desplaza al pasar el cursor. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <a class="g4-link-btn-2" href="#">Leer el caso completo<span aria-hidden="true">→</span></a>
            """.trimIndent(),
            cssSnippet = """
                .g4-link-btn-2{display:inline-flex;align-items:center;gap:7px;padding:6px 0;color:#4f7a3a;font:700 .88rem/1.2 ui-rounded,'Segoe UI',system-ui,sans-serif;letter-spacing:0;text-decoration:none;border-bottom:1px solid #4f7a3a}
                .g4-link-btn-2 span{transition:transform .18s}
                .g4-link-btn-2:hover span{transform:translateX(4px)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_link_3",
            name = "Enlace con Flecha · Lujo",
            category = LibraryCategory.BUTTONS.name,
            description = "Texto subrayado con flecha que se desplaza al pasar el cursor. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <a class="g4-link-btn-3" href="#">Leer el caso completo<span aria-hidden="true">→</span></a>
            """.trimIndent(),
            cssSnippet = """
                .g4-link-btn-3{display:inline-flex;align-items:center;gap:7px;padding:6px 0;color:#c9a227;font:700 .88rem/1.2 Georgia,'Times New Roman',serif;letter-spacing:.04em;text-decoration:none;border-bottom:1px solid #c9a227}
                .g4-link-btn-3 span{transition:transform .18s}
                .g4-link-btn-3:hover span{transform:translateX(4px)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_btn_link_4",
            name = "Enlace con Flecha · Monocromo",
            category = LibraryCategory.BUTTONS.name,
            description = "Texto subrayado con flecha que se desplaza al pasar el cursor. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <a class="g4-link-btn-4" href="#">Leer el caso completo<span aria-hidden="true">→</span></a>
            """.trimIndent(),
            cssSnippet = """
                .g4-link-btn-4{display:inline-flex;align-items:center;gap:7px;padding:6px 0;color:#111113;font:700 .88rem/1.2 ui-sans-serif,system-ui,-apple-system,sans-serif;letter-spacing:0;text-decoration:none;border-bottom:1px solid #111113}
                .g4-link-btn-4 span{transition:transform .18s}
                .g4-link-btn-4:hover span{transform:translateX(4px)}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val bottomBarDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g4_bar_labels_0",
            name = "Barra con Etiquetas · Monocromo",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Cuatro destinos con texto; el activo se distingue por color. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-labels-bar-0"><a class="on" href="#">Inicio</a><a href="#">Explorar</a><a href="#">Guardados</a><a href="#">Perfil</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-labels-bar-0{display:flex;justify-content:space-around;padding:10px 6px;background:#f4f4f5;border-top:1px solid #d4d4d8;border-radius:10px 10px 0 0}
                .g4-labels-bar-0 a{flex:1;text-align:center;padding:6px 2px;color:#6b7280;font:600 .68rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;letter-spacing:0;text-transform:none;text-decoration:none}
                .g4-labels-bar-0 a.on{color:#111113}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_labels_1",
            name = "Barra con Etiquetas · Duotono",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Cuatro destinos con texto; el activo se distingue por color. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-labels-bar-1"><a class="on" href="#">Inicio</a><a href="#">Explorar</a><a href="#">Guardados</a><a href="#">Perfil</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-labels-bar-1{display:flex;justify-content:space-around;padding:10px 6px;background:#16203a;border-top:1px solid #26365c;border-radius:14px 14px 0 0}
                .g4-labels-bar-1 a{flex:1;text-align:center;padding:6px 2px;color:#8fa3c8;font:600 .68rem/1 ui-sans-serif,system-ui,sans-serif;letter-spacing:0;text-transform:none;text-decoration:none}
                .g4-labels-bar-1 a.on{color:#ff6b1a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_labels_2",
            name = "Barra con Etiquetas · Alto contraste",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Cuatro destinos con texto; el activo se distingue por color. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-labels-bar-2"><a class="on" href="#">Inicio</a><a href="#">Explorar</a><a href="#">Guardados</a><a href="#">Perfil</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-labels-bar-2{display:flex;justify-content:space-around;padding:10px 6px;background:#000000;border-top:2px solid #ffffff;border-radius:4px 4px 0 0}
                .g4-labels-bar-2 a{flex:1;text-align:center;padding:6px 2px;color:#d4d4d4;font:600 .68rem/1 ui-sans-serif,system-ui,sans-serif;letter-spacing:0;text-transform:none;text-decoration:none}
                .g4-labels-bar-2 a.on{color:#ffd400}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_labels_3",
            name = "Barra con Etiquetas · Gradiente",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Cuatro destinos con texto; el activo se distingue por color. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-labels-bar-3"><a class="on" href="#">Inicio</a><a href="#">Explorar</a><a href="#">Guardados</a><a href="#">Perfil</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-labels-bar-3{display:flex;justify-content:space-around;padding:10px 6px;background:rgba(255,255,255,.14);border-top:1px solid rgba(255,255,255,.34);border-radius:20px 20px 0 0}
                .g4-labels-bar-3 a{flex:1;text-align:center;padding:6px 2px;color:#e0e7ff;font:600 .68rem/1 ui-sans-serif,system-ui,sans-serif;letter-spacing:0;text-transform:none;text-decoration:none}
                .g4-labels-bar-3 a.on{color:#ffffff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_labels_4",
            name = "Barra con Etiquetas · Suizo",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Cuatro destinos con texto; el activo se distingue por color. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-labels-bar-4"><a class="on" href="#">Inicio</a><a href="#">Explorar</a><a href="#">Guardados</a><a href="#">Perfil</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-labels-bar-4{display:flex;justify-content:space-around;padding:10px 6px;background:#ffffff;border-top:1px solid #dcdcd8;border-radius:0px 0px 0 0}
                .g4-labels-bar-4 a{flex:1;text-align:center;padding:6px 2px;color:#767676;font:600 .68rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;letter-spacing:-.01em;text-transform:none;text-decoration:none}
                .g4-labels-bar-4 a.on{color:#e11d48}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_fab_0",
            name = "Barra con Botón Central · Clay",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Acción principal elevada en el centro y dos destinos a cada lado. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-fab-bar-0"><a href="#">Inicio</a><a href="#">Listas</a><a class="fab" href="#">+</a><a href="#">Avisos</a><a href="#">Yo</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-fab-bar-0{display:flex;align-items:center;justify-content:space-between;padding:10px 12px 14px;background:#ffffff;border-top:1px solid #e6d9cf;border-radius:26px 26px 0 0}
                .g4-fab-bar-0 a{flex:1;text-align:center;color:#8a7365;font:600 .68rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;text-decoration:none;padding:5px 0}
                .g4-fab-bar-0 .fab{flex:0 0 44px;height:44px;line-height:44px;border-radius:50%;background:#e07a5f;color:#ffffff;font:700 1.4rem/44px ui-rounded,'Segoe UI',system-ui,sans-serif;margin-top:-26px;box-shadow:0 14px 30px rgba(189,160,140,.35)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_fab_1",
            name = "Barra con Botón Central · Cyber",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Acción principal elevada en el centro y dos destinos a cada lado. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-fab-bar-1"><a href="#">Inicio</a><a href="#">Listas</a><a class="fab" href="#">+</a><a href="#">Avisos</a><a href="#">Yo</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-fab-bar-1{display:flex;align-items:center;justify-content:space-between;padding:10px 12px 14px;background:#0b1020;border-top:1px solid #1b2b4a;border-radius:6px 6px 0 0}
                .g4-fab-bar-1 a{flex:1;text-align:center;color:#7c8db5;font:600 .68rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;text-decoration:none;padding:5px 0}
                .g4-fab-bar-1 .fab{flex:0 0 44px;height:44px;line-height:44px;border-radius:50%;background:#00e5ff;color:#05070f;font:700 1.4rem/44px ui-monospace,SFMono-Regular,Menlo,monospace;margin-top:-26px;box-shadow:0 0 0 1px rgba(0,229,255,.18),0 0 24px rgba(0,229,255,.14)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_fab_2",
            name = "Barra con Botón Central · Papel",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Acción principal elevada en el centro y dos destinos a cada lado. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-fab-bar-2"><a href="#">Inicio</a><a href="#">Listas</a><a class="fab" href="#">+</a><a href="#">Avisos</a><a href="#">Yo</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-fab-bar-2{display:flex;align-items:center;justify-content:space-between;padding:10px 12px 14px;background:#fffdf7;border-top:1px solid #ded7c5;border-radius:3px 3px 0 0}
                .g4-fab-bar-2 a{flex:1;text-align:center;color:#86837a;font:600 .68rem/1 Georgia,'Times New Roman',serif;text-decoration:none;padding:5px 0}
                .g4-fab-bar-2 .fab{flex:0 0 44px;height:44px;line-height:44px;border-radius:50%;background:#a8452a;color:#fdfbf4;font:700 1.4rem/44px Georgia,'Times New Roman',serif;margin-top:-26px;box-shadow:0 2px 0 rgba(43,42,38,.12)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_fab_3",
            name = "Barra con Botón Central · Nórdico",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Acción principal elevada en el centro y dos destinos a cada lado. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-fab-bar-3"><a href="#">Inicio</a><a href="#">Listas</a><a class="fab" href="#">+</a><a href="#">Avisos</a><a href="#">Yo</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-fab-bar-3{display:flex;align-items:center;justify-content:space-between;padding:10px 12px 14px;background:#ffffff;border-top:1px solid #d3dee6;border-radius:12px 12px 0 0}
                .g4-fab-bar-3 a{flex:1;text-align:center;color:#6b7f8c;font:600 .68rem/1 system-ui,'Segoe UI',sans-serif;text-decoration:none;padding:5px 0}
                .g4-fab-bar-3 .fab{flex:0 0 44px;height:44px;line-height:44px;border-radius:50%;background:#2563eb;color:#ffffff;font:700 1.4rem/44px system-ui,'Segoe UI',sans-serif;margin-top:-26px;box-shadow:0 8px 22px rgba(29,42,51,.10)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_fab_4",
            name = "Barra con Botón Central · Pixel",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Acción principal elevada en el centro y dos destinos a cada lado. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-fab-bar-4"><a href="#">Inicio</a><a href="#">Listas</a><a class="fab" href="#">+</a><a href="#">Avisos</a><a href="#">Yo</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-fab-bar-4{display:flex;align-items:center;justify-content:space-between;padding:10px 12px 14px;background:#20243a;border-top:3px solid #7cf47c;border-radius:0px 0px 0 0}
                .g4-fab-bar-4 a{flex:1;text-align:center;color:#9aa0bd;font:600 .68rem/1 ui-monospace,'Courier New',monospace;text-decoration:none;padding:5px 0}
                .g4-fab-bar-4 .fab{flex:0 0 44px;height:44px;line-height:44px;border-radius:50%;background:#7cf47c;color:#171a2b;font:700 1.4rem/44px ui-monospace,'Courier New',monospace;margin-top:-26px;box-shadow:4px 4px 0 #0d0f1a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_tabs_0",
            name = "Pestañas Inferiores · Botánico",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Pestañas de ancho completo separadas por líneas; la activa se invierte. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-tabs-bar-0"><a class="on" href="#">Feed</a><a href="#">Mapa</a><a href="#">Chat</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-tabs-bar-0{display:flex;background:#ffffff;border-top:1px solid #d5e2cc}
                .g4-tabs-bar-0 a{flex:1;padding:14px 4px;text-align:center;color:#697d64;font:700 .68rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase;text-decoration:none;border-right:1px solid #d5e2cc}
                .g4-tabs-bar-0 a:last-child{border-right:0}
                .g4-tabs-bar-0 a.on{background:#4f7a3a;color:#ffffff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_tabs_1",
            name = "Pestañas Inferiores · Lujo",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Pestañas de ancho completo separadas por líneas; la activa se invierte. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-tabs-bar-1"><a class="on" href="#">Feed</a><a href="#">Mapa</a><a href="#">Chat</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-tabs-bar-1{display:flex;background:#1c1917;border-top:1px solid #3a332b}
                .g4-tabs-bar-1 a{flex:1;padding:14px 4px;text-align:center;color:#a99e8f;font:700 .68rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase;text-decoration:none;border-right:1px solid #3a332b}
                .g4-tabs-bar-1 a:last-child{border-right:0}
                .g4-tabs-bar-1 a.on{background:#c9a227;color:#12100e}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_tabs_2",
            name = "Pestañas Inferiores · Monocromo",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Pestañas de ancho completo separadas por líneas; la activa se invierte. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-tabs-bar-2"><a class="on" href="#">Feed</a><a href="#">Mapa</a><a href="#">Chat</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-tabs-bar-2{display:flex;background:#f4f4f5;border-top:1px solid #d4d4d8}
                .g4-tabs-bar-2 a{flex:1;padding:14px 4px;text-align:center;color:#6b7280;font:700 .68rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase;text-decoration:none;border-right:1px solid #d4d4d8}
                .g4-tabs-bar-2 a:last-child{border-right:0}
                .g4-tabs-bar-2 a.on{background:#111113;color:#ffffff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_tabs_3",
            name = "Pestañas Inferiores · Duotono",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Pestañas de ancho completo separadas por líneas; la activa se invierte. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-tabs-bar-3"><a class="on" href="#">Feed</a><a href="#">Mapa</a><a href="#">Chat</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-tabs-bar-3{display:flex;background:#16203a;border-top:1px solid #26365c}
                .g4-tabs-bar-3 a{flex:1;padding:14px 4px;text-align:center;color:#8fa3c8;font:700 .68rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase;text-decoration:none;border-right:1px solid #26365c}
                .g4-tabs-bar-3 a:last-child{border-right:0}
                .g4-tabs-bar-3 a.on{background:#ff6b1a;color:#0e1424}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_tabs_4",
            name = "Pestañas Inferiores · Alto contraste",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Pestañas de ancho completo separadas por líneas; la activa se invierte. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-tabs-bar-4"><a class="on" href="#">Feed</a><a href="#">Mapa</a><a href="#">Chat</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-tabs-bar-4{display:flex;background:#000000;border-top:2px solid #ffffff}
                .g4-tabs-bar-4 a{flex:1;padding:14px 4px;text-align:center;color:#d4d4d4;font:700 .68rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase;text-decoration:none;border-right:2px solid #ffffff}
                .g4-tabs-bar-4 a:last-child{border-right:0}
                .g4-tabs-bar-4 a.on{background:#ffd400;color:#000000}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_minimal_0",
            name = "Barra Mínima · Gradiente",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Solo texto, sin iconos, con el activo subrayado. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-minimal-bar-0"><a class="on" href="#">Portada</a><a href="#">Secciones</a><a href="#">Buscar</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-minimal-bar-0{display:flex;justify-content:center;gap:22px;padding:12px 8px;background:linear-gradient(150deg,#2b1055,#7597de);border-top:1px solid rgba(255,255,255,.34)}
                .g4-minimal-bar-0 a{padding-bottom:4px;color:#e0e7ff;font:400 .84rem/1 ui-sans-serif,system-ui,sans-serif;text-decoration:none;border-bottom:2px solid transparent}
                .g4-minimal-bar-0 a.on{color:#ffffff;border-bottom-color:#ffffff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_minimal_1",
            name = "Barra Mínima · Suizo",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Solo texto, sin iconos, con el activo subrayado. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-minimal-bar-1"><a class="on" href="#">Portada</a><a href="#">Secciones</a><a href="#">Buscar</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-minimal-bar-1{display:flex;justify-content:center;gap:22px;padding:12px 8px;background:#f7f7f5;border-top:1px solid #dcdcd8}
                .g4-minimal-bar-1 a{padding-bottom:4px;color:#767676;font:400 .84rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;text-decoration:none;border-bottom:2px solid transparent}
                .g4-minimal-bar-1 a.on{color:#0a0a0a;border-bottom-color:#e11d48}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_minimal_2",
            name = "Barra Mínima · Clay",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Solo texto, sin iconos, con el activo subrayado. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-minimal-bar-2"><a class="on" href="#">Portada</a><a href="#">Secciones</a><a href="#">Buscar</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-minimal-bar-2{display:flex;justify-content:center;gap:22px;padding:12px 8px;background:#f6f1ec;border-top:1px solid #e6d9cf}
                .g4-minimal-bar-2 a{padding-bottom:4px;color:#8a7365;font:400 .84rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;text-decoration:none;border-bottom:2px solid transparent}
                .g4-minimal-bar-2 a.on{color:#3d2c22;border-bottom-color:#e07a5f}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_minimal_3",
            name = "Barra Mínima · Cyber",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Solo texto, sin iconos, con el activo subrayado. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-minimal-bar-3"><a class="on" href="#">Portada</a><a href="#">Secciones</a><a href="#">Buscar</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-minimal-bar-3{display:flex;justify-content:center;gap:22px;padding:12px 8px;background:#05070f;border-top:1px solid #1b2b4a}
                .g4-minimal-bar-3 a{padding-bottom:4px;color:#7c8db5;font:400 .84rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;text-decoration:none;border-bottom:2px solid transparent}
                .g4-minimal-bar-3 a.on{color:#e6f1ff;border-bottom-color:#00e5ff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_minimal_4",
            name = "Barra Mínima · Papel",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Solo texto, sin iconos, con el activo subrayado. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-minimal-bar-4"><a class="on" href="#">Portada</a><a href="#">Secciones</a><a href="#">Buscar</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-minimal-bar-4{display:flex;justify-content:center;gap:22px;padding:12px 8px;background:#fdfbf4;border-top:1px solid #ded7c5}
                .g4-minimal-bar-4 a{padding-bottom:4px;color:#86837a;font:400 .84rem/1 Georgia,'Times New Roman',serif;text-decoration:none;border-bottom:2px solid transparent}
                .g4-minimal-bar-4 a.on{color:#2b2a26;border-bottom-color:#a8452a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_badge_0",
            name = "Barra con Indicadores · Nórdico",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Cada destino puede mostrar un punto o una cifra de aviso. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-badge-bar-0"><a class="on" href="#">Hoy<span class="dot"></span></a><a href="#">Tareas<span class="n">3</span></a><a href="#">Equipo</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-badge-bar-0{display:flex;background:#ffffff;border-top:1px solid #d3dee6;border-radius:12px 12px 0 0;padding:6px}
                .g4-badge-bar-0 a{position:relative;flex:1;text-align:center;padding:10px 2px;color:#6b7f8c;font:600 .7rem/1 system-ui,'Segoe UI',sans-serif;text-decoration:none}
                .g4-badge-bar-0 a.on{color:#2563eb;background:#e2e9ef;border-radius:8px}
                .g4-badge-bar-0 .dot{position:absolute;top:6px;right:calc(50% - 22px);width:7px;height:7px;border-radius:50%;background:#2563eb}
                .g4-badge-bar-0 .n{position:absolute;top:4px;right:calc(50% - 26px);min-width:16px;padding:1px 4px;border-radius:99px;background:#2563eb;color:#ffffff;font:700 .58rem/1.4 ui-monospace,Menlo,monospace;text-align:center}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_badge_1",
            name = "Barra con Indicadores · Pixel",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Cada destino puede mostrar un punto o una cifra de aviso. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-badge-bar-1"><a class="on" href="#">Hoy<span class="dot"></span></a><a href="#">Tareas<span class="n">3</span></a><a href="#">Equipo</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-badge-bar-1{display:flex;background:#20243a;border-top:3px solid #7cf47c;border-radius:0px 0px 0 0;padding:6px}
                .g4-badge-bar-1 a{position:relative;flex:1;text-align:center;padding:10px 2px;color:#9aa0bd;font:600 .7rem/1 ui-monospace,'Courier New',monospace;text-decoration:none}
                .g4-badge-bar-1 a.on{color:#7cf47c;background:#282d47;border-radius:0px}
                .g4-badge-bar-1 .dot{position:absolute;top:6px;right:calc(50% - 22px);width:7px;height:7px;border-radius:50%;background:#7cf47c}
                .g4-badge-bar-1 .n{position:absolute;top:4px;right:calc(50% - 26px);min-width:16px;padding:1px 4px;border-radius:99px;background:#7cf47c;color:#171a2b;font:700 .58rem/1.4 ui-monospace,'Courier New',monospace;text-align:center}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_badge_2",
            name = "Barra con Indicadores · Botánico",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Cada destino puede mostrar un punto o una cifra de aviso. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-badge-bar-2"><a class="on" href="#">Hoy<span class="dot"></span></a><a href="#">Tareas<span class="n">3</span></a><a href="#">Equipo</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-badge-bar-2{display:flex;background:#ffffff;border-top:1px solid #d5e2cc;border-radius:18px 18px 0 0;padding:6px}
                .g4-badge-bar-2 a{position:relative;flex:1;text-align:center;padding:10px 2px;color:#697d64;font:600 .7rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;text-decoration:none}
                .g4-badge-bar-2 a.on{color:#4f7a3a;background:#e3ecdd;border-radius:12px}
                .g4-badge-bar-2 .dot{position:absolute;top:6px;right:calc(50% - 22px);width:7px;height:7px;border-radius:50%;background:#4f7a3a}
                .g4-badge-bar-2 .n{position:absolute;top:4px;right:calc(50% - 26px);min-width:16px;padding:1px 4px;border-radius:99px;background:#4f7a3a;color:#ffffff;font:700 .58rem/1.4 ui-monospace,Menlo,monospace;text-align:center}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_badge_3",
            name = "Barra con Indicadores · Lujo",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Cada destino puede mostrar un punto o una cifra de aviso. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-badge-bar-3"><a class="on" href="#">Hoy<span class="dot"></span></a><a href="#">Tareas<span class="n">3</span></a><a href="#">Equipo</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-badge-bar-3{display:flex;background:#1c1917;border-top:1px solid #3a332b;border-radius:2px 2px 0 0;padding:6px}
                .g4-badge-bar-3 a{position:relative;flex:1;text-align:center;padding:10px 2px;color:#a99e8f;font:600 .7rem/1 Georgia,'Times New Roman',serif;text-decoration:none}
                .g4-badge-bar-3 a.on{color:#c9a227;background:#26221e;border-radius:2px}
                .g4-badge-bar-3 .dot{position:absolute;top:6px;right:calc(50% - 22px);width:7px;height:7px;border-radius:50%;background:#c9a227}
                .g4-badge-bar-3 .n{position:absolute;top:4px;right:calc(50% - 26px);min-width:16px;padding:1px 4px;border-radius:99px;background:#c9a227;color:#12100e;font:700 .58rem/1.4 ui-monospace,Menlo,monospace;text-align:center}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_bar_badge_4",
            name = "Barra con Indicadores · Monocromo",
            category = LibraryCategory.BOTTOM_BARS.name,
            description = "Cada destino puede mostrar un punto o una cifra de aviso. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-badge-bar-4"><a class="on" href="#">Hoy<span class="dot"></span></a><a href="#">Tareas<span class="n">3</span></a><a href="#">Equipo</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-badge-bar-4{display:flex;background:#f4f4f5;border-top:1px solid #d4d4d8;border-radius:10px 10px 0 0;padding:6px}
                .g4-badge-bar-4 a{position:relative;flex:1;text-align:center;padding:10px 2px;color:#6b7280;font:600 .7rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;text-decoration:none}
                .g4-badge-bar-4 a.on{color:#111113;background:#e4e4e7;border-radius:6px}
                .g4-badge-bar-4 .dot{position:absolute;top:6px;right:calc(50% - 22px);width:7px;height:7px;border-radius:50%;background:#111113}
                .g4-badge-bar-4 .n{position:absolute;top:4px;right:calc(50% - 26px);min-width:16px;padding:1px 4px;border-radius:99px;background:#111113;color:#ffffff;font:700 .58rem/1.4 ui-monospace,SFMono-Regular,Menlo,monospace;text-align:center}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val avatarDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g4_avatar_initials_0",
            name = "Avatar con Iniciales · Monocromo",
            category = LibraryCategory.AVATARS.name,
            description = "Círculo con iniciales y borde de contraste. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-initials-avatar-0">LM</div>
            """.trimIndent(),
            cssSnippet = """
                .g4-initials-avatar-0{display:grid;place-items:center;width:56px;height:56px;border-radius:50%;background:#111113;color:#ffffff;font:700 1rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;letter-spacing:0;border:1px solid #d4d4d8}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_initials_1",
            name = "Avatar con Iniciales · Duotono",
            category = LibraryCategory.AVATARS.name,
            description = "Círculo con iniciales y borde de contraste. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-initials-avatar-1">LM</div>
            """.trimIndent(),
            cssSnippet = """
                .g4-initials-avatar-1{display:grid;place-items:center;width:56px;height:56px;border-radius:50%;background:#ff6b1a;color:#0e1424;font:700 1rem/1 ui-sans-serif,system-ui,sans-serif;letter-spacing:0;border:1px solid #26365c}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_initials_2",
            name = "Avatar con Iniciales · Alto contraste",
            category = LibraryCategory.AVATARS.name,
            description = "Círculo con iniciales y borde de contraste. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-initials-avatar-2">LM</div>
            """.trimIndent(),
            cssSnippet = """
                .g4-initials-avatar-2{display:grid;place-items:center;width:56px;height:56px;border-radius:50%;background:#ffd400;color:#000000;font:700 1rem/1 ui-sans-serif,system-ui,sans-serif;letter-spacing:0;border:2px solid #ffffff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_initials_3",
            name = "Avatar con Iniciales · Gradiente",
            category = LibraryCategory.AVATARS.name,
            description = "Círculo con iniciales y borde de contraste. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-initials-avatar-3">LM</div>
            """.trimIndent(),
            cssSnippet = """
                .g4-initials-avatar-3{display:grid;place-items:center;width:56px;height:56px;border-radius:50%;background:#ffffff;color:#2b1055;font:700 1rem/1 ui-sans-serif,system-ui,sans-serif;letter-spacing:0;border:1px solid rgba(255,255,255,.34)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_initials_4",
            name = "Avatar con Iniciales · Suizo",
            category = LibraryCategory.AVATARS.name,
            description = "Círculo con iniciales y borde de contraste. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-initials-avatar-4">LM</div>
            """.trimIndent(),
            cssSnippet = """
                .g4-initials-avatar-4{display:grid;place-items:center;width:56px;height:56px;border-radius:50%;background:#e11d48;color:#ffffff;font:700 1rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;letter-spacing:-.01em;border:1px solid #dcdcd8}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_status_0",
            name = "Avatar con Estado · Clay",
            category = LibraryCategory.AVATARS.name,
            description = "Retrato circular con punto de disponibilidad superpuesto. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-status-avatar-0"><span>RS</span><i></i></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-status-avatar-0{position:relative;display:inline-grid;place-items:center;width:58px;height:58px;border-radius:50%;background:#efe6de;color:#3d2c22;font:700 1rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;border:1px solid #e6d9cf}
                .g4-status-avatar-0 i{position:absolute;right:2px;bottom:2px;width:14px;height:14px;border-radius:50%;background:#22c55e;border:2px solid #f6f1ec}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_status_1",
            name = "Avatar con Estado · Cyber",
            category = LibraryCategory.AVATARS.name,
            description = "Retrato circular con punto de disponibilidad superpuesto. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-status-avatar-1"><span>RS</span><i></i></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-status-avatar-1{position:relative;display:inline-grid;place-items:center;width:58px;height:58px;border-radius:50%;background:#111a30;color:#e6f1ff;font:700 1rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;border:1px solid #1b2b4a}
                .g4-status-avatar-1 i{position:absolute;right:2px;bottom:2px;width:14px;height:14px;border-radius:50%;background:#22c55e;border:2px solid #05070f}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_status_2",
            name = "Avatar con Estado · Papel",
            category = LibraryCategory.AVATARS.name,
            description = "Retrato circular con punto de disponibilidad superpuesto. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-status-avatar-2"><span>RS</span><i></i></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-status-avatar-2{position:relative;display:inline-grid;place-items:center;width:58px;height:58px;border-radius:50%;background:#f4efe2;color:#2b2a26;font:700 1rem/1 Georgia,'Times New Roman',serif;border:1px solid #ded7c5}
                .g4-status-avatar-2 i{position:absolute;right:2px;bottom:2px;width:14px;height:14px;border-radius:50%;background:#22c55e;border:2px solid #fdfbf4}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_status_3",
            name = "Avatar con Estado · Nórdico",
            category = LibraryCategory.AVATARS.name,
            description = "Retrato circular con punto de disponibilidad superpuesto. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-status-avatar-3"><span>RS</span><i></i></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-status-avatar-3{position:relative;display:inline-grid;place-items:center;width:58px;height:58px;border-radius:50%;background:#e2e9ef;color:#1d2a33;font:700 1rem/1 system-ui,'Segoe UI',sans-serif;border:1px solid #d3dee6}
                .g4-status-avatar-3 i{position:absolute;right:2px;bottom:2px;width:14px;height:14px;border-radius:50%;background:#22c55e;border:2px solid #eef2f5}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_status_4",
            name = "Avatar con Estado · Pixel",
            category = LibraryCategory.AVATARS.name,
            description = "Retrato circular con punto de disponibilidad superpuesto. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-status-avatar-4"><span>RS</span><i></i></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-status-avatar-4{position:relative;display:inline-grid;place-items:center;width:58px;height:58px;border-radius:50%;background:#282d47;color:#f2f2f7;font:700 1rem/1 ui-monospace,'Courier New',monospace;border:3px solid #7cf47c}
                .g4-status-avatar-4 i{position:absolute;right:2px;bottom:2px;width:14px;height:14px;border-radius:50%;background:#22c55e;border:2px solid #171a2b}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_stack_0",
            name = "Grupo Apilado · Botánico",
            category = LibraryCategory.AVATARS.name,
            description = "Tres avatares superpuestos y contador de participantes. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-stack-avatar-0"><span>AL</span><span>MP</span><span>JR</span><b>+12</b></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-stack-avatar-0{display:flex;align-items:center}
                .g4-stack-avatar-0 span{display:grid;place-items:center;width:40px;height:40px;border-radius:50%;background:#e3ecdd;color:#22331f;font:700 .72rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;border:2px solid #f2f6ef;margin-left:-10px}
                .g4-stack-avatar-0 span:first-child{margin-left:0;background:#4f7a3a;color:#ffffff}
                .g4-stack-avatar-0 b{margin-left:8px;font:600 .74rem/1 ui-monospace,Menlo,monospace;color:#697d64}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_stack_1",
            name = "Grupo Apilado · Lujo",
            category = LibraryCategory.AVATARS.name,
            description = "Tres avatares superpuestos y contador de participantes. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-stack-avatar-1"><span>AL</span><span>MP</span><span>JR</span><b>+12</b></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-stack-avatar-1{display:flex;align-items:center}
                .g4-stack-avatar-1 span{display:grid;place-items:center;width:40px;height:40px;border-radius:50%;background:#26221e;color:#f5efe6;font:700 .72rem/1 Georgia,'Times New Roman',serif;border:2px solid #12100e;margin-left:-10px}
                .g4-stack-avatar-1 span:first-child{margin-left:0;background:#c9a227;color:#12100e}
                .g4-stack-avatar-1 b{margin-left:8px;font:600 .74rem/1 ui-monospace,Menlo,monospace;color:#a99e8f}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_stack_2",
            name = "Grupo Apilado · Monocromo",
            category = LibraryCategory.AVATARS.name,
            description = "Tres avatares superpuestos y contador de participantes. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-stack-avatar-2"><span>AL</span><span>MP</span><span>JR</span><b>+12</b></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-stack-avatar-2{display:flex;align-items:center}
                .g4-stack-avatar-2 span{display:grid;place-items:center;width:40px;height:40px;border-radius:50%;background:#e4e4e7;color:#111113;font:700 .72rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;border:2px solid #ffffff;margin-left:-10px}
                .g4-stack-avatar-2 span:first-child{margin-left:0;background:#111113;color:#ffffff}
                .g4-stack-avatar-2 b{margin-left:8px;font:600 .74rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;color:#6b7280}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_stack_3",
            name = "Grupo Apilado · Duotono",
            category = LibraryCategory.AVATARS.name,
            description = "Tres avatares superpuestos y contador de participantes. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-stack-avatar-3"><span>AL</span><span>MP</span><span>JR</span><b>+12</b></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-stack-avatar-3{display:flex;align-items:center}
                .g4-stack-avatar-3 span{display:grid;place-items:center;width:40px;height:40px;border-radius:50%;background:#1d2a49;color:#eef2ff;font:700 .72rem/1 ui-sans-serif,system-ui,sans-serif;border:2px solid #0e1424;margin-left:-10px}
                .g4-stack-avatar-3 span:first-child{margin-left:0;background:#ff6b1a;color:#0e1424}
                .g4-stack-avatar-3 b{margin-left:8px;font:600 .74rem/1 ui-monospace,Menlo,monospace;color:#8fa3c8}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_stack_4",
            name = "Grupo Apilado · Alto contraste",
            category = LibraryCategory.AVATARS.name,
            description = "Tres avatares superpuestos y contador de participantes. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-stack-avatar-4"><span>AL</span><span>MP</span><span>JR</span><b>+12</b></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-stack-avatar-4{display:flex;align-items:center}
                .g4-stack-avatar-4 span{display:grid;place-items:center;width:40px;height:40px;border-radius:50%;background:#111111;color:#ffffff;font:700 .72rem/1 ui-sans-serif,system-ui,sans-serif;border:2px solid #000000;margin-left:-10px}
                .g4-stack-avatar-4 span:first-child{margin-left:0;background:#ffd400;color:#000000}
                .g4-stack-avatar-4 b{margin-left:8px;font:600 .74rem/1 ui-monospace,Menlo,monospace;color:#d4d4d4}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_row_0",
            name = "Fila de Identidad · Gradiente",
            category = LibraryCategory.AVATARS.name,
            description = "Avatar, nombre y rol en una fila lista para listados. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-row-avatar-0"><span>VB</span><div><b>Vera Blanco</b><small>Ingeniera de producto</small></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-row-avatar-0{display:flex;align-items:center;gap:11px;padding:10px 12px;background:rgba(255,255,255,.14);border:1px solid rgba(255,255,255,.34);border-radius:20px;max-width:320px}
                .g4-row-avatar-0 span{display:grid;place-items:center;flex:0 0 40px;height:40px;border-radius:50%;background:#ffffff;color:#2b1055;font:700 .78rem/1 ui-sans-serif,system-ui,sans-serif}
                .g4-row-avatar-0 b{display:block;font:600 .88rem/1.3 ui-sans-serif,system-ui,sans-serif;color:#ffffff}
                .g4-row-avatar-0 small{font:400 .74rem/1.4 ui-sans-serif,system-ui,sans-serif;color:#e0e7ff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_row_1",
            name = "Fila de Identidad · Suizo",
            category = LibraryCategory.AVATARS.name,
            description = "Avatar, nombre y rol en una fila lista para listados. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-row-avatar-1"><span>VB</span><div><b>Vera Blanco</b><small>Ingeniera de producto</small></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-row-avatar-1{display:flex;align-items:center;gap:11px;padding:10px 12px;background:#ffffff;border:1px solid #dcdcd8;border-radius:0px;max-width:320px}
                .g4-row-avatar-1 span{display:grid;place-items:center;flex:0 0 40px;height:40px;border-radius:50%;background:#e11d48;color:#ffffff;font:700 .78rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif}
                .g4-row-avatar-1 b{display:block;font:600 .88rem/1.3 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#0a0a0a}
                .g4-row-avatar-1 small{font:400 .74rem/1.4 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#767676}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_row_2",
            name = "Fila de Identidad · Clay",
            category = LibraryCategory.AVATARS.name,
            description = "Avatar, nombre y rol en una fila lista para listados. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-row-avatar-2"><span>VB</span><div><b>Vera Blanco</b><small>Ingeniera de producto</small></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-row-avatar-2{display:flex;align-items:center;gap:11px;padding:10px 12px;background:#ffffff;border:1px solid #e6d9cf;border-radius:26px;max-width:320px}
                .g4-row-avatar-2 span{display:grid;place-items:center;flex:0 0 40px;height:40px;border-radius:50%;background:#e07a5f;color:#ffffff;font:700 .78rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif}
                .g4-row-avatar-2 b{display:block;font:600 .88rem/1.3 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#3d2c22}
                .g4-row-avatar-2 small{font:400 .74rem/1.4 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#8a7365}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_row_3",
            name = "Fila de Identidad · Cyber",
            category = LibraryCategory.AVATARS.name,
            description = "Avatar, nombre y rol en una fila lista para listados. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-row-avatar-3"><span>VB</span><div><b>Vera Blanco</b><small>Ingeniera de producto</small></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-row-avatar-3{display:flex;align-items:center;gap:11px;padding:10px 12px;background:#0b1020;border:1px solid #1b2b4a;border-radius:6px;max-width:320px}
                .g4-row-avatar-3 span{display:grid;place-items:center;flex:0 0 40px;height:40px;border-radius:50%;background:#00e5ff;color:#05070f;font:700 .78rem/1 ui-monospace,SFMono-Regular,Menlo,monospace}
                .g4-row-avatar-3 b{display:block;font:600 .88rem/1.3 ui-monospace,SFMono-Regular,Menlo,monospace;color:#e6f1ff}
                .g4-row-avatar-3 small{font:400 .74rem/1.4 ui-monospace,SFMono-Regular,Menlo,monospace;color:#7c8db5}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_row_4",
            name = "Fila de Identidad · Papel",
            category = LibraryCategory.AVATARS.name,
            description = "Avatar, nombre y rol en una fila lista para listados. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-row-avatar-4"><span>VB</span><div><b>Vera Blanco</b><small>Ingeniera de producto</small></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-row-avatar-4{display:flex;align-items:center;gap:11px;padding:10px 12px;background:#fffdf7;border:1px solid #ded7c5;border-radius:3px;max-width:320px}
                .g4-row-avatar-4 span{display:grid;place-items:center;flex:0 0 40px;height:40px;border-radius:50%;background:#a8452a;color:#fdfbf4;font:700 .78rem/1 Georgia,'Times New Roman',serif}
                .g4-row-avatar-4 b{display:block;font:600 .88rem/1.3 Georgia,'Times New Roman',serif;color:#2b2a26}
                .g4-row-avatar-4 small{font:400 .74rem/1.4 Georgia,'Times New Roman',serif;color:#86837a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_tile_0",
            name = "Avatar Cuadrado · Nórdico",
            category = LibraryCategory.AVATARS.name,
            description = "Tarjeta de perfil compacta con iniciales y etiqueta. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-tile-avatar-0"><span>NT</span><b>Nora Toledo</b><small>Diseño</small></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-tile-avatar-0{display:flex;flex-direction:column;align-items:center;gap:6px;width:104px;padding:14px 10px;background:#ffffff;border:1px solid #d3dee6;border-radius:12px;text-align:center}
                .g4-tile-avatar-0 span{display:grid;place-items:center;width:44px;height:44px;border-radius:8px;background:#2563eb;color:#ffffff;font:700 .82rem/1 system-ui,'Segoe UI',sans-serif}
                .g4-tile-avatar-0 b{font:600 .78rem/1.3 system-ui,'Segoe UI',sans-serif;color:#1d2a33}
                .g4-tile-avatar-0 small{font:400 .68rem/1 ui-monospace,Menlo,monospace;color:#6b7f8c;letter-spacing:.08em;text-transform:uppercase}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_tile_1",
            name = "Avatar Cuadrado · Pixel",
            category = LibraryCategory.AVATARS.name,
            description = "Tarjeta de perfil compacta con iniciales y etiqueta. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-tile-avatar-1"><span>NT</span><b>Nora Toledo</b><small>Diseño</small></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-tile-avatar-1{display:flex;flex-direction:column;align-items:center;gap:6px;width:104px;padding:14px 10px;background:#20243a;border:3px solid #7cf47c;border-radius:0px;text-align:center}
                .g4-tile-avatar-1 span{display:grid;place-items:center;width:44px;height:44px;border-radius:0px;background:#7cf47c;color:#171a2b;font:700 .82rem/1 ui-monospace,'Courier New',monospace}
                .g4-tile-avatar-1 b{font:600 .78rem/1.3 ui-monospace,'Courier New',monospace;color:#f2f2f7}
                .g4-tile-avatar-1 small{font:400 .68rem/1 ui-monospace,'Courier New',monospace;color:#9aa0bd;letter-spacing:.08em;text-transform:uppercase}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_tile_2",
            name = "Avatar Cuadrado · Botánico",
            category = LibraryCategory.AVATARS.name,
            description = "Tarjeta de perfil compacta con iniciales y etiqueta. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-tile-avatar-2"><span>NT</span><b>Nora Toledo</b><small>Diseño</small></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-tile-avatar-2{display:flex;flex-direction:column;align-items:center;gap:6px;width:104px;padding:14px 10px;background:#ffffff;border:1px solid #d5e2cc;border-radius:18px;text-align:center}
                .g4-tile-avatar-2 span{display:grid;place-items:center;width:44px;height:44px;border-radius:12px;background:#4f7a3a;color:#ffffff;font:700 .82rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif}
                .g4-tile-avatar-2 b{font:600 .78rem/1.3 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#22331f}
                .g4-tile-avatar-2 small{font:400 .68rem/1 ui-monospace,Menlo,monospace;color:#697d64;letter-spacing:.08em;text-transform:uppercase}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_tile_3",
            name = "Avatar Cuadrado · Lujo",
            category = LibraryCategory.AVATARS.name,
            description = "Tarjeta de perfil compacta con iniciales y etiqueta. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-tile-avatar-3"><span>NT</span><b>Nora Toledo</b><small>Diseño</small></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-tile-avatar-3{display:flex;flex-direction:column;align-items:center;gap:6px;width:104px;padding:14px 10px;background:#1c1917;border:1px solid #3a332b;border-radius:2px;text-align:center}
                .g4-tile-avatar-3 span{display:grid;place-items:center;width:44px;height:44px;border-radius:2px;background:#c9a227;color:#12100e;font:700 .82rem/1 Georgia,'Times New Roman',serif}
                .g4-tile-avatar-3 b{font:600 .78rem/1.3 Georgia,'Times New Roman',serif;color:#f5efe6}
                .g4-tile-avatar-3 small{font:400 .68rem/1 ui-monospace,Menlo,monospace;color:#a99e8f;letter-spacing:.08em;text-transform:uppercase}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_avatar_tile_4",
            name = "Avatar Cuadrado · Monocromo",
            category = LibraryCategory.AVATARS.name,
            description = "Tarjeta de perfil compacta con iniciales y etiqueta. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-tile-avatar-4"><span>NT</span><b>Nora Toledo</b><small>Diseño</small></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-tile-avatar-4{display:flex;flex-direction:column;align-items:center;gap:6px;width:104px;padding:14px 10px;background:#f4f4f5;border:1px solid #d4d4d8;border-radius:10px;text-align:center}
                .g4-tile-avatar-4 span{display:grid;place-items:center;width:44px;height:44px;border-radius:6px;background:#111113;color:#ffffff;font:700 .82rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif}
                .g4-tile-avatar-4 b{font:600 .78rem/1.3 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113}
                .g4-tile-avatar-4 small{font:400 .68rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;color:#6b7280;letter-spacing:.08em;text-transform:uppercase}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val cardDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g4_card_pricing_0",
            name = "Tarjeta de Precio · Monocromo",
            category = LibraryCategory.CARDS.name,
            description = "Plan con cifra grande, lista de ventajas y acción. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-pricing-card-0"><header><small>Plan Pro</small><strong>29€</strong><span>/mes</span></header><ul><li>Proyectos ilimitados</li><li>Exportar a APK</li><li>Soporte en 24 h</li></ul><button type="button">Elegir</button></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-pricing-card-0{max-width:300px;padding:20px;background:#f4f4f5;border:1px solid #d4d4d8;border-radius:10px;box-shadow:0 1px 2px rgba(17,17,19,.08)}
                .g4-pricing-card-0 header{display:flex;align-items:baseline;gap:5px;margin-bottom:14px}
                .g4-pricing-card-0 small{font:700 .64rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;letter-spacing:.18em;text-transform:uppercase;color:#111113}
                .g4-pricing-card-0 strong{font:800 2rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113}
                .g4-pricing-card-0 span{font:400 .8rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#6b7280}
                .g4-pricing-card-0 ul{margin:0 0 16px;padding:0;list-style:none}
                .g4-pricing-card-0 li{padding:7px 0;border-top:1px solid #d4d4d8;font:400 .86rem/1.4 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113}
                .g4-pricing-card-0 button{width:100%;padding:11px;border:0;border-radius:6px;background:#111113;color:#ffffff;font:700 .86rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_pricing_1",
            name = "Tarjeta de Precio · Duotono",
            category = LibraryCategory.CARDS.name,
            description = "Plan con cifra grande, lista de ventajas y acción. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-pricing-card-1"><header><small>Plan Pro</small><strong>29€</strong><span>/mes</span></header><ul><li>Proyectos ilimitados</li><li>Exportar a APK</li><li>Soporte en 24 h</li></ul><button type="button">Elegir</button></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-pricing-card-1{max-width:300px;padding:20px;background:#16203a;border:1px solid #26365c;border-radius:14px;box-shadow:0 10px 26px rgba(4,8,18,.5)}
                .g4-pricing-card-1 header{display:flex;align-items:baseline;gap:5px;margin-bottom:14px}
                .g4-pricing-card-1 small{font:700 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.18em;text-transform:uppercase;color:#ff6b1a}
                .g4-pricing-card-1 strong{font:800 2rem/1 ui-sans-serif,system-ui,sans-serif;color:#eef2ff}
                .g4-pricing-card-1 span{font:400 .8rem/1 ui-sans-serif,system-ui,sans-serif;color:#8fa3c8}
                .g4-pricing-card-1 ul{margin:0 0 16px;padding:0;list-style:none}
                .g4-pricing-card-1 li{padding:7px 0;border-top:1px solid #26365c;font:400 .86rem/1.4 ui-sans-serif,system-ui,sans-serif;color:#eef2ff}
                .g4-pricing-card-1 button{width:100%;padding:11px;border:0;border-radius:8px;background:#ff6b1a;color:#0e1424;font:700 .86rem/1 ui-sans-serif,system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_pricing_2",
            name = "Tarjeta de Precio · Alto contraste",
            category = LibraryCategory.CARDS.name,
            description = "Plan con cifra grande, lista de ventajas y acción. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-pricing-card-2"><header><small>Plan Pro</small><strong>29€</strong><span>/mes</span></header><ul><li>Proyectos ilimitados</li><li>Exportar a APK</li><li>Soporte en 24 h</li></ul><button type="button">Elegir</button></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-pricing-card-2{max-width:300px;padding:20px;background:#000000;border:2px solid #ffffff;border-radius:4px;box-shadow:none}
                .g4-pricing-card-2 header{display:flex;align-items:baseline;gap:5px;margin-bottom:14px}
                .g4-pricing-card-2 small{font:700 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.18em;text-transform:uppercase;color:#ffd400}
                .g4-pricing-card-2 strong{font:800 2rem/1 ui-sans-serif,system-ui,sans-serif;color:#ffffff}
                .g4-pricing-card-2 span{font:400 .8rem/1 ui-sans-serif,system-ui,sans-serif;color:#d4d4d4}
                .g4-pricing-card-2 ul{margin:0 0 16px;padding:0;list-style:none}
                .g4-pricing-card-2 li{padding:7px 0;border-top:2px solid #ffffff;font:400 .86rem/1.4 ui-sans-serif,system-ui,sans-serif;color:#ffffff}
                .g4-pricing-card-2 button{width:100%;padding:11px;border:0;border-radius:2px;background:#ffd400;color:#000000;font:700 .86rem/1 ui-sans-serif,system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_pricing_3",
            name = "Tarjeta de Precio · Gradiente",
            category = LibraryCategory.CARDS.name,
            description = "Plan con cifra grande, lista de ventajas y acción. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-pricing-card-3"><header><small>Plan Pro</small><strong>29€</strong><span>/mes</span></header><ul><li>Proyectos ilimitados</li><li>Exportar a APK</li><li>Soporte en 24 h</li></ul><button type="button">Elegir</button></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-pricing-card-3{max-width:300px;padding:20px;background:rgba(255,255,255,.14);border:1px solid rgba(255,255,255,.34);border-radius:20px;box-shadow:0 16px 40px rgba(20,8,48,.45)}
                .g4-pricing-card-3 header{display:flex;align-items:baseline;gap:5px;margin-bottom:14px}
                .g4-pricing-card-3 small{font:700 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.18em;text-transform:uppercase;color:#ffffff}
                .g4-pricing-card-3 strong{font:800 2rem/1 ui-sans-serif,system-ui,sans-serif;color:#ffffff}
                .g4-pricing-card-3 span{font:400 .8rem/1 ui-sans-serif,system-ui,sans-serif;color:#e0e7ff}
                .g4-pricing-card-3 ul{margin:0 0 16px;padding:0;list-style:none}
                .g4-pricing-card-3 li{padding:7px 0;border-top:1px solid rgba(255,255,255,.34);font:400 .86rem/1.4 ui-sans-serif,system-ui,sans-serif;color:#ffffff}
                .g4-pricing-card-3 button{width:100%;padding:11px;border:0;border-radius:12px;background:#ffffff;color:#2b1055;font:700 .86rem/1 ui-sans-serif,system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_pricing_4",
            name = "Tarjeta de Precio · Suizo",
            category = LibraryCategory.CARDS.name,
            description = "Plan con cifra grande, lista de ventajas y acción. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-pricing-card-4"><header><small>Plan Pro</small><strong>29€</strong><span>/mes</span></header><ul><li>Proyectos ilimitados</li><li>Exportar a APK</li><li>Soporte en 24 h</li></ul><button type="button">Elegir</button></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-pricing-card-4{max-width:300px;padding:20px;background:#ffffff;border:1px solid #dcdcd8;border-radius:0px;box-shadow:none}
                .g4-pricing-card-4 header{display:flex;align-items:baseline;gap:5px;margin-bottom:14px}
                .g4-pricing-card-4 small{font:700 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.18em;text-transform:uppercase;color:#e11d48}
                .g4-pricing-card-4 strong{font:800 2rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#0a0a0a}
                .g4-pricing-card-4 span{font:400 .8rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#767676}
                .g4-pricing-card-4 ul{margin:0 0 16px;padding:0;list-style:none}
                .g4-pricing-card-4 li{padding:7px 0;border-top:1px solid #dcdcd8;font:400 .86rem/1.4 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#0a0a0a}
                .g4-pricing-card-4 button{width:100%;padding:11px;border:0;border-radius:0px;background:#e11d48;color:#ffffff;font:700 .86rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_stat_0",
            name = "Tarjeta de Métrica · Clay",
            category = LibraryCategory.CARDS.name,
            description = "Cifra principal, variación y contexto temporal. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-stat-card-0"><small>Ingresos del mes</small><strong>18.240€</strong><footer><span class="up">+12,4%</span> vs. mes anterior</footer></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-stat-card-0{max-width:250px;padding:18px;background:#ffffff;border:1px solid #e6d9cf;border-radius:26px}
                .g4-stat-card-0 small{font:600 .62rem/1 ui-monospace,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#8a7365}
                .g4-stat-card-0 strong{display:block;margin:9px 0 10px;font:800 1.7rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#3d2c22;letter-spacing:0}
                .g4-stat-card-0 footer{display:flex;align-items:center;gap:5px;font:400 .72rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#8a7365}
                .g4-stat-card-0 .up{color:#16a34a;font-weight:700}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_stat_1",
            name = "Tarjeta de Métrica · Cyber",
            category = LibraryCategory.CARDS.name,
            description = "Cifra principal, variación y contexto temporal. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-stat-card-1"><small>Ingresos del mes</small><strong>18.240€</strong><footer><span class="up">+12,4%</span> vs. mes anterior</footer></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-stat-card-1{max-width:250px;padding:18px;background:#0b1020;border:1px solid #1b2b4a;border-radius:6px}
                .g4-stat-card-1 small{font:600 .62rem/1 ui-monospace,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#7c8db5}
                .g4-stat-card-1 strong{display:block;margin:9px 0 10px;font:800 1.7rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;color:#e6f1ff;letter-spacing:.06em}
                .g4-stat-card-1 footer{display:flex;align-items:center;gap:5px;font:400 .72rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;color:#7c8db5}
                .g4-stat-card-1 .up{color:#16a34a;font-weight:700}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_stat_2",
            name = "Tarjeta de Métrica · Papel",
            category = LibraryCategory.CARDS.name,
            description = "Cifra principal, variación y contexto temporal. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-stat-card-2"><small>Ingresos del mes</small><strong>18.240€</strong><footer><span class="up">+12,4%</span> vs. mes anterior</footer></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-stat-card-2{max-width:250px;padding:18px;background:#fffdf7;border:1px solid #ded7c5;border-radius:3px}
                .g4-stat-card-2 small{font:600 .62rem/1 ui-monospace,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#86837a}
                .g4-stat-card-2 strong{display:block;margin:9px 0 10px;font:800 1.7rem/1 Georgia,'Times New Roman',serif;color:#2b2a26;letter-spacing:0}
                .g4-stat-card-2 footer{display:flex;align-items:center;gap:5px;font:400 .72rem/1 Georgia,'Times New Roman',serif;color:#86837a}
                .g4-stat-card-2 .up{color:#16a34a;font-weight:700}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_stat_3",
            name = "Tarjeta de Métrica · Nórdico",
            category = LibraryCategory.CARDS.name,
            description = "Cifra principal, variación y contexto temporal. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-stat-card-3"><small>Ingresos del mes</small><strong>18.240€</strong><footer><span class="up">+12,4%</span> vs. mes anterior</footer></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-stat-card-3{max-width:250px;padding:18px;background:#ffffff;border:1px solid #d3dee6;border-radius:12px}
                .g4-stat-card-3 small{font:600 .62rem/1 ui-monospace,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#6b7f8c}
                .g4-stat-card-3 strong{display:block;margin:9px 0 10px;font:800 1.7rem/1 system-ui,'Segoe UI',sans-serif;color:#1d2a33;letter-spacing:0}
                .g4-stat-card-3 footer{display:flex;align-items:center;gap:5px;font:400 .72rem/1 system-ui,'Segoe UI',sans-serif;color:#6b7f8c}
                .g4-stat-card-3 .up{color:#16a34a;font-weight:700}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_stat_4",
            name = "Tarjeta de Métrica · Pixel",
            category = LibraryCategory.CARDS.name,
            description = "Cifra principal, variación y contexto temporal. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-stat-card-4"><small>Ingresos del mes</small><strong>18.240€</strong><footer><span class="up">+12,4%</span> vs. mes anterior</footer></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-stat-card-4{max-width:250px;padding:18px;background:#20243a;border:3px solid #7cf47c;border-radius:0px}
                .g4-stat-card-4 small{font:600 .62rem/1 ui-monospace,'Courier New',monospace;letter-spacing:.16em;text-transform:uppercase;color:#9aa0bd}
                .g4-stat-card-4 strong{display:block;margin:9px 0 10px;font:800 1.7rem/1 ui-monospace,'Courier New',monospace;color:#f2f2f7;letter-spacing:.1em}
                .g4-stat-card-4 footer{display:flex;align-items:center;gap:5px;font:400 .72rem/1 ui-monospace,'Courier New',monospace;color:#9aa0bd}
                .g4-stat-card-4 .up{color:#16a34a;font-weight:700}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_article_0",
            name = "Tarjeta de Artículo · Botánico",
            category = LibraryCategory.CARDS.name,
            description = "Antetítulo, titular y resumen con firma al pie. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-article-card-0"><p class="k">Proceso</p><h3>Recortar sin perder el sentido</h3><p>Tres criterios para decidir qué se queda fuera de la página.</p><footer>Ana Ruiz · 6 min</footer></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-article-card-0{max-width:400px;padding:20px;background:#ffffff;border:1px solid #d5e2cc;border-radius:18px}
                .g4-article-card-0 .k{margin:0 0 10px;font:700 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.18em;text-transform:uppercase;color:#4f7a3a}
                .g4-article-card-0 h3{margin:0 0 9px;font:700 1.3rem/1.24 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#22331f;letter-spacing:0}
                .g4-article-card-0 p:not(.k){margin:0 0 14px;font:400 .88rem/1.6 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#697d64}
                .g4-article-card-0 footer{padding-top:11px;border-top:1px solid #d5e2cc;font:500 .7rem/1 ui-monospace,Menlo,monospace;color:#697d64}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_article_1",
            name = "Tarjeta de Artículo · Lujo",
            category = LibraryCategory.CARDS.name,
            description = "Antetítulo, titular y resumen con firma al pie. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-article-card-1"><p class="k">Proceso</p><h3>Recortar sin perder el sentido</h3><p>Tres criterios para decidir qué se queda fuera de la página.</p><footer>Ana Ruiz · 6 min</footer></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-article-card-1{max-width:400px;padding:20px;background:#1c1917;border:1px solid #3a332b;border-radius:2px}
                .g4-article-card-1 .k{margin:0 0 10px;font:700 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.18em;text-transform:uppercase;color:#c9a227}
                .g4-article-card-1 h3{margin:0 0 9px;font:700 1.3rem/1.24 Georgia,'Times New Roman',serif;color:#f5efe6;letter-spacing:.04em}
                .g4-article-card-1 p:not(.k){margin:0 0 14px;font:400 .88rem/1.6 Georgia,'Times New Roman',serif;color:#a99e8f}
                .g4-article-card-1 footer{padding-top:11px;border-top:1px solid #3a332b;font:500 .7rem/1 ui-monospace,Menlo,monospace;color:#a99e8f}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_article_2",
            name = "Tarjeta de Artículo · Monocromo",
            category = LibraryCategory.CARDS.name,
            description = "Antetítulo, titular y resumen con firma al pie. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-article-card-2"><p class="k">Proceso</p><h3>Recortar sin perder el sentido</h3><p>Tres criterios para decidir qué se queda fuera de la página.</p><footer>Ana Ruiz · 6 min</footer></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-article-card-2{max-width:400px;padding:20px;background:#f4f4f5;border:1px solid #d4d4d8;border-radius:10px}
                .g4-article-card-2 .k{margin:0 0 10px;font:700 .64rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;letter-spacing:.18em;text-transform:uppercase;color:#111113}
                .g4-article-card-2 h3{margin:0 0 9px;font:700 1.3rem/1.24 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113;letter-spacing:0}
                .g4-article-card-2 p:not(.k){margin:0 0 14px;font:400 .88rem/1.6 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#6b7280}
                .g4-article-card-2 footer{padding-top:11px;border-top:1px solid #d4d4d8;font:500 .7rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;color:#6b7280}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_article_3",
            name = "Tarjeta de Artículo · Duotono",
            category = LibraryCategory.CARDS.name,
            description = "Antetítulo, titular y resumen con firma al pie. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-article-card-3"><p class="k">Proceso</p><h3>Recortar sin perder el sentido</h3><p>Tres criterios para decidir qué se queda fuera de la página.</p><footer>Ana Ruiz · 6 min</footer></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-article-card-3{max-width:400px;padding:20px;background:#16203a;border:1px solid #26365c;border-radius:14px}
                .g4-article-card-3 .k{margin:0 0 10px;font:700 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.18em;text-transform:uppercase;color:#ff6b1a}
                .g4-article-card-3 h3{margin:0 0 9px;font:700 1.3rem/1.24 ui-sans-serif,system-ui,sans-serif;color:#eef2ff;letter-spacing:0}
                .g4-article-card-3 p:not(.k){margin:0 0 14px;font:400 .88rem/1.6 ui-sans-serif,system-ui,sans-serif;color:#8fa3c8}
                .g4-article-card-3 footer{padding-top:11px;border-top:1px solid #26365c;font:500 .7rem/1 ui-monospace,Menlo,monospace;color:#8fa3c8}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_article_4",
            name = "Tarjeta de Artículo · Alto contraste",
            category = LibraryCategory.CARDS.name,
            description = "Antetítulo, titular y resumen con firma al pie. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-article-card-4"><p class="k">Proceso</p><h3>Recortar sin perder el sentido</h3><p>Tres criterios para decidir qué se queda fuera de la página.</p><footer>Ana Ruiz · 6 min</footer></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-article-card-4{max-width:400px;padding:20px;background:#000000;border:2px solid #ffffff;border-radius:4px}
                .g4-article-card-4 .k{margin:0 0 10px;font:700 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.18em;text-transform:uppercase;color:#ffd400}
                .g4-article-card-4 h3{margin:0 0 9px;font:700 1.3rem/1.24 ui-sans-serif,system-ui,sans-serif;color:#ffffff;letter-spacing:0}
                .g4-article-card-4 p:not(.k){margin:0 0 14px;font:400 .88rem/1.6 ui-sans-serif,system-ui,sans-serif;color:#d4d4d4}
                .g4-article-card-4 footer{padding-top:11px;border-top:2px solid #ffffff;font:500 .7rem/1 ui-monospace,Menlo,monospace;color:#d4d4d4}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_profile_0",
            name = "Tarjeta de Perfil · Gradiente",
            category = LibraryCategory.CARDS.name,
            description = "Presentación con iniciales, nombre, rol y dos acciones. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-profile-card-0"><span>IM</span><h3>Irene Mora</h3><p>Arquitecta front-end</p><div class="row"><button type="button">Seguir</button><button class="ghost" type="button">Mensaje</button></div></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-profile-card-0{max-width:270px;padding:20px;background:rgba(255,255,255,.14);border:1px solid rgba(255,255,255,.34);border-radius:20px;text-align:center}
                .g4-profile-card-0 span{display:grid;place-items:center;width:54px;height:54px;margin:0 auto 12px;border-radius:50%;background:#ffffff;color:#2b1055;font:700 .95rem/1 ui-sans-serif,system-ui,sans-serif}
                .g4-profile-card-0 h3{margin:0 0 4px;font:700 1rem/1.3 ui-sans-serif,system-ui,sans-serif;color:#ffffff}
                .g4-profile-card-0 p{margin:0 0 14px;font:400 .8rem/1.4 ui-sans-serif,system-ui,sans-serif;color:#e0e7ff}
                .g4-profile-card-0 .row{display:flex;gap:7px}
                .g4-profile-card-0 button{flex:1;padding:9px;border:0;border-radius:12px;background:#ffffff;color:#2b1055;font:700 .78rem/1 ui-sans-serif,system-ui,sans-serif;cursor:pointer}
                .g4-profile-card-0 button.ghost{background:transparent;color:#ffffff;border:1px solid rgba(255,255,255,.34)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_profile_1",
            name = "Tarjeta de Perfil · Suizo",
            category = LibraryCategory.CARDS.name,
            description = "Presentación con iniciales, nombre, rol y dos acciones. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-profile-card-1"><span>IM</span><h3>Irene Mora</h3><p>Arquitecta front-end</p><div class="row"><button type="button">Seguir</button><button class="ghost" type="button">Mensaje</button></div></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-profile-card-1{max-width:270px;padding:20px;background:#ffffff;border:1px solid #dcdcd8;border-radius:0px;text-align:center}
                .g4-profile-card-1 span{display:grid;place-items:center;width:54px;height:54px;margin:0 auto 12px;border-radius:50%;background:#e11d48;color:#ffffff;font:700 .95rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif}
                .g4-profile-card-1 h3{margin:0 0 4px;font:700 1rem/1.3 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#0a0a0a}
                .g4-profile-card-1 p{margin:0 0 14px;font:400 .8rem/1.4 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#767676}
                .g4-profile-card-1 .row{display:flex;gap:7px}
                .g4-profile-card-1 button{flex:1;padding:9px;border:0;border-radius:0px;background:#e11d48;color:#ffffff;font:700 .78rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;cursor:pointer}
                .g4-profile-card-1 button.ghost{background:transparent;color:#0a0a0a;border:1px solid #dcdcd8}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_profile_2",
            name = "Tarjeta de Perfil · Clay",
            category = LibraryCategory.CARDS.name,
            description = "Presentación con iniciales, nombre, rol y dos acciones. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-profile-card-2"><span>IM</span><h3>Irene Mora</h3><p>Arquitecta front-end</p><div class="row"><button type="button">Seguir</button><button class="ghost" type="button">Mensaje</button></div></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-profile-card-2{max-width:270px;padding:20px;background:#ffffff;border:1px solid #e6d9cf;border-radius:26px;text-align:center}
                .g4-profile-card-2 span{display:grid;place-items:center;width:54px;height:54px;margin:0 auto 12px;border-radius:50%;background:#e07a5f;color:#ffffff;font:700 .95rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif}
                .g4-profile-card-2 h3{margin:0 0 4px;font:700 1rem/1.3 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#3d2c22}
                .g4-profile-card-2 p{margin:0 0 14px;font:400 .8rem/1.4 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#8a7365}
                .g4-profile-card-2 .row{display:flex;gap:7px}
                .g4-profile-card-2 button{flex:1;padding:9px;border:0;border-radius:16px;background:#e07a5f;color:#ffffff;font:700 .78rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;cursor:pointer}
                .g4-profile-card-2 button.ghost{background:transparent;color:#3d2c22;border:1px solid #e6d9cf}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_profile_3",
            name = "Tarjeta de Perfil · Cyber",
            category = LibraryCategory.CARDS.name,
            description = "Presentación con iniciales, nombre, rol y dos acciones. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-profile-card-3"><span>IM</span><h3>Irene Mora</h3><p>Arquitecta front-end</p><div class="row"><button type="button">Seguir</button><button class="ghost" type="button">Mensaje</button></div></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-profile-card-3{max-width:270px;padding:20px;background:#0b1020;border:1px solid #1b2b4a;border-radius:6px;text-align:center}
                .g4-profile-card-3 span{display:grid;place-items:center;width:54px;height:54px;margin:0 auto 12px;border-radius:50%;background:#00e5ff;color:#05070f;font:700 .95rem/1 ui-monospace,SFMono-Regular,Menlo,monospace}
                .g4-profile-card-3 h3{margin:0 0 4px;font:700 1rem/1.3 ui-monospace,SFMono-Regular,Menlo,monospace;color:#e6f1ff}
                .g4-profile-card-3 p{margin:0 0 14px;font:400 .8rem/1.4 ui-monospace,SFMono-Regular,Menlo,monospace;color:#7c8db5}
                .g4-profile-card-3 .row{display:flex;gap:7px}
                .g4-profile-card-3 button{flex:1;padding:9px;border:0;border-radius:3px;background:#00e5ff;color:#05070f;font:700 .78rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;cursor:pointer}
                .g4-profile-card-3 button.ghost{background:transparent;color:#e6f1ff;border:1px solid #1b2b4a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_profile_4",
            name = "Tarjeta de Perfil · Papel",
            category = LibraryCategory.CARDS.name,
            description = "Presentación con iniciales, nombre, rol y dos acciones. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-profile-card-4"><span>IM</span><h3>Irene Mora</h3><p>Arquitecta front-end</p><div class="row"><button type="button">Seguir</button><button class="ghost" type="button">Mensaje</button></div></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-profile-card-4{max-width:270px;padding:20px;background:#fffdf7;border:1px solid #ded7c5;border-radius:3px;text-align:center}
                .g4-profile-card-4 span{display:grid;place-items:center;width:54px;height:54px;margin:0 auto 12px;border-radius:50%;background:#a8452a;color:#fdfbf4;font:700 .95rem/1 Georgia,'Times New Roman',serif}
                .g4-profile-card-4 h3{margin:0 0 4px;font:700 1rem/1.3 Georgia,'Times New Roman',serif;color:#2b2a26}
                .g4-profile-card-4 p{margin:0 0 14px;font:400 .8rem/1.4 Georgia,'Times New Roman',serif;color:#86837a}
                .g4-profile-card-4 .row{display:flex;gap:7px}
                .g4-profile-card-4 button{flex:1;padding:9px;border:0;border-radius:2px;background:#a8452a;color:#fdfbf4;font:700 .78rem/1 Georgia,'Times New Roman',serif;cursor:pointer}
                .g4-profile-card-4 button.ghost{background:transparent;color:#2b2a26;border:1px solid #ded7c5}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_testimonial_0",
            name = "Tarjeta de Testimonio · Nórdico",
            category = LibraryCategory.CARDS.name,
            description = "Cita de cliente con valoración y autor. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-testimonial-card-0"><p class="stars">★★★★★</p><blockquote>“Pasamos de la idea al APK en una tarde.”</blockquote><footer><span>DC</span><div><b>Diego Cano</b><small>Fundador, Kernel</small></div></footer></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-testimonial-card-0{max-width:360px;padding:20px;background:#ffffff;border:1px solid #d3dee6;border-radius:12px}
                .g4-testimonial-card-0 .stars{margin:0 0 10px;color:#2563eb;font-size:.9rem;letter-spacing:.18em}
                .g4-testimonial-card-0 blockquote{margin:0 0 16px;font:400 .98rem/1.55 system-ui,'Segoe UI',sans-serif;color:#1d2a33}
                .g4-testimonial-card-0 footer{display:flex;align-items:center;gap:9px;padding-top:12px;border-top:1px solid #d3dee6}
                .g4-testimonial-card-0 footer span{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#2563eb;color:#ffffff;font:700 .68rem/1 system-ui,'Segoe UI',sans-serif}
                .g4-testimonial-card-0 b{display:block;font:600 .78rem/1.3 system-ui,'Segoe UI',sans-serif;color:#1d2a33}
                .g4-testimonial-card-0 small{font:400 .7rem/1.3 system-ui,'Segoe UI',sans-serif;color:#6b7f8c}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_testimonial_1",
            name = "Tarjeta de Testimonio · Pixel",
            category = LibraryCategory.CARDS.name,
            description = "Cita de cliente con valoración y autor. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-testimonial-card-1"><p class="stars">★★★★★</p><blockquote>“Pasamos de la idea al APK en una tarde.”</blockquote><footer><span>DC</span><div><b>Diego Cano</b><small>Fundador, Kernel</small></div></footer></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-testimonial-card-1{max-width:360px;padding:20px;background:#20243a;border:3px solid #7cf47c;border-radius:0px}
                .g4-testimonial-card-1 .stars{margin:0 0 10px;color:#7cf47c;font-size:.9rem;letter-spacing:.18em}
                .g4-testimonial-card-1 blockquote{margin:0 0 16px;font:400 .98rem/1.55 ui-monospace,'Courier New',monospace;color:#f2f2f7}
                .g4-testimonial-card-1 footer{display:flex;align-items:center;gap:9px;padding-top:12px;border-top:3px solid #7cf47c}
                .g4-testimonial-card-1 footer span{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#7cf47c;color:#171a2b;font:700 .68rem/1 ui-monospace,'Courier New',monospace}
                .g4-testimonial-card-1 b{display:block;font:600 .78rem/1.3 ui-monospace,'Courier New',monospace;color:#f2f2f7}
                .g4-testimonial-card-1 small{font:400 .7rem/1.3 ui-monospace,'Courier New',monospace;color:#9aa0bd}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_testimonial_2",
            name = "Tarjeta de Testimonio · Botánico",
            category = LibraryCategory.CARDS.name,
            description = "Cita de cliente con valoración y autor. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-testimonial-card-2"><p class="stars">★★★★★</p><blockquote>“Pasamos de la idea al APK en una tarde.”</blockquote><footer><span>DC</span><div><b>Diego Cano</b><small>Fundador, Kernel</small></div></footer></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-testimonial-card-2{max-width:360px;padding:20px;background:#ffffff;border:1px solid #d5e2cc;border-radius:18px}
                .g4-testimonial-card-2 .stars{margin:0 0 10px;color:#4f7a3a;font-size:.9rem;letter-spacing:.18em}
                .g4-testimonial-card-2 blockquote{margin:0 0 16px;font:400 .98rem/1.55 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#22331f}
                .g4-testimonial-card-2 footer{display:flex;align-items:center;gap:9px;padding-top:12px;border-top:1px solid #d5e2cc}
                .g4-testimonial-card-2 footer span{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#4f7a3a;color:#ffffff;font:700 .68rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif}
                .g4-testimonial-card-2 b{display:block;font:600 .78rem/1.3 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#22331f}
                .g4-testimonial-card-2 small{font:400 .7rem/1.3 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#697d64}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_testimonial_3",
            name = "Tarjeta de Testimonio · Lujo",
            category = LibraryCategory.CARDS.name,
            description = "Cita de cliente con valoración y autor. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-testimonial-card-3"><p class="stars">★★★★★</p><blockquote>“Pasamos de la idea al APK en una tarde.”</blockquote><footer><span>DC</span><div><b>Diego Cano</b><small>Fundador, Kernel</small></div></footer></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-testimonial-card-3{max-width:360px;padding:20px;background:#1c1917;border:1px solid #3a332b;border-radius:2px}
                .g4-testimonial-card-3 .stars{margin:0 0 10px;color:#c9a227;font-size:.9rem;letter-spacing:.18em}
                .g4-testimonial-card-3 blockquote{margin:0 0 16px;font:400 .98rem/1.55 Georgia,'Times New Roman',serif;color:#f5efe6}
                .g4-testimonial-card-3 footer{display:flex;align-items:center;gap:9px;padding-top:12px;border-top:1px solid #3a332b}
                .g4-testimonial-card-3 footer span{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#c9a227;color:#12100e;font:700 .68rem/1 Georgia,'Times New Roman',serif}
                .g4-testimonial-card-3 b{display:block;font:600 .78rem/1.3 Georgia,'Times New Roman',serif;color:#f5efe6}
                .g4-testimonial-card-3 small{font:400 .7rem/1.3 Georgia,'Times New Roman',serif;color:#a99e8f}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_card_testimonial_4",
            name = "Tarjeta de Testimonio · Monocromo",
            category = LibraryCategory.CARDS.name,
            description = "Cita de cliente con valoración y autor. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <article class="g4-testimonial-card-4"><p class="stars">★★★★★</p><blockquote>“Pasamos de la idea al APK en una tarde.”</blockquote><footer><span>DC</span><div><b>Diego Cano</b><small>Fundador, Kernel</small></div></footer></article>
            """.trimIndent(),
            cssSnippet = """
                .g4-testimonial-card-4{max-width:360px;padding:20px;background:#f4f4f5;border:1px solid #d4d4d8;border-radius:10px}
                .g4-testimonial-card-4 .stars{margin:0 0 10px;color:#111113;font-size:.9rem;letter-spacing:.18em}
                .g4-testimonial-card-4 blockquote{margin:0 0 16px;font:400 .98rem/1.55 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113}
                .g4-testimonial-card-4 footer{display:flex;align-items:center;gap:9px;padding-top:12px;border-top:1px solid #d4d4d8}
                .g4-testimonial-card-4 footer span{display:grid;place-items:center;width:32px;height:32px;border-radius:50%;background:#111113;color:#ffffff;font:700 .68rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif}
                .g4-testimonial-card-4 b{display:block;font:600 .78rem/1.3 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113}
                .g4-testimonial-card-4 small{font:400 .7rem/1.3 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#6b7280}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val heroDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g4_hero_centered_0",
            name = "Hero Centrado · Monocromo",
            category = LibraryCategory.HERO.name,
            description = "Titular centrado, subtítulo y dos acciones simétricas. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-centered-hero-0"><h1>Interfaces que se entienden solas</h1><p>Del boceto al APK, sin cambiar de herramienta.</p><div class="row"><button type="button">Empezar</button><button class="ghost" type="button">Ver demo</button></div></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-centered-hero-0{padding:34px 20px;background:#ffffff;text-align:center}
                .g4-centered-hero-0 h1{margin:0 0 12px;font:800 clamp(1.7rem,6.5vw,2.7rem)/1.1 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113;letter-spacing:0;text-transform:none}
                .g4-centered-hero-0 p{margin:0 auto 20px;max-width:38ch;font:400 .92rem/1.6 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#6b7280}
                .g4-centered-hero-0 .row{display:flex;gap:9px;justify-content:center;flex-wrap:wrap}
                .g4-centered-hero-0 button{padding:11px 20px;border:0;border-radius:6px;background:#111113;color:#ffffff;font:700 .86rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;cursor:pointer}
                .g4-centered-hero-0 button.ghost{background:transparent;color:#111113;border:1px solid #d4d4d8}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_centered_1",
            name = "Hero Centrado · Duotono",
            category = LibraryCategory.HERO.name,
            description = "Titular centrado, subtítulo y dos acciones simétricas. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-centered-hero-1"><h1>Interfaces que se entienden solas</h1><p>Del boceto al APK, sin cambiar de herramienta.</p><div class="row"><button type="button">Empezar</button><button class="ghost" type="button">Ver demo</button></div></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-centered-hero-1{padding:34px 20px;background:#0e1424;text-align:center}
                .g4-centered-hero-1 h1{margin:0 0 12px;font:800 clamp(1.7rem,6.5vw,2.7rem)/1.1 ui-sans-serif,system-ui,sans-serif;color:#eef2ff;letter-spacing:0;text-transform:none}
                .g4-centered-hero-1 p{margin:0 auto 20px;max-width:38ch;font:400 .92rem/1.6 ui-sans-serif,system-ui,sans-serif;color:#8fa3c8}
                .g4-centered-hero-1 .row{display:flex;gap:9px;justify-content:center;flex-wrap:wrap}
                .g4-centered-hero-1 button{padding:11px 20px;border:0;border-radius:8px;background:#ff6b1a;color:#0e1424;font:700 .86rem/1 ui-sans-serif,system-ui,sans-serif;cursor:pointer}
                .g4-centered-hero-1 button.ghost{background:transparent;color:#eef2ff;border:1px solid #26365c}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_centered_2",
            name = "Hero Centrado · Alto contraste",
            category = LibraryCategory.HERO.name,
            description = "Titular centrado, subtítulo y dos acciones simétricas. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-centered-hero-2"><h1>Interfaces que se entienden solas</h1><p>Del boceto al APK, sin cambiar de herramienta.</p><div class="row"><button type="button">Empezar</button><button class="ghost" type="button">Ver demo</button></div></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-centered-hero-2{padding:34px 20px;background:#000000;text-align:center}
                .g4-centered-hero-2 h1{margin:0 0 12px;font:800 clamp(1.7rem,6.5vw,2.7rem)/1.1 ui-sans-serif,system-ui,sans-serif;color:#ffffff;letter-spacing:0;text-transform:none}
                .g4-centered-hero-2 p{margin:0 auto 20px;max-width:38ch;font:400 .92rem/1.6 ui-sans-serif,system-ui,sans-serif;color:#d4d4d4}
                .g4-centered-hero-2 .row{display:flex;gap:9px;justify-content:center;flex-wrap:wrap}
                .g4-centered-hero-2 button{padding:11px 20px;border:0;border-radius:2px;background:#ffd400;color:#000000;font:700 .86rem/1 ui-sans-serif,system-ui,sans-serif;cursor:pointer}
                .g4-centered-hero-2 button.ghost{background:transparent;color:#ffffff;border:2px solid #ffffff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_centered_3",
            name = "Hero Centrado · Gradiente",
            category = LibraryCategory.HERO.name,
            description = "Titular centrado, subtítulo y dos acciones simétricas. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-centered-hero-3"><h1>Interfaces que se entienden solas</h1><p>Del boceto al APK, sin cambiar de herramienta.</p><div class="row"><button type="button">Empezar</button><button class="ghost" type="button">Ver demo</button></div></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-centered-hero-3{padding:34px 20px;background:linear-gradient(150deg,#2b1055,#7597de);text-align:center}
                .g4-centered-hero-3 h1{margin:0 0 12px;font:800 clamp(1.7rem,6.5vw,2.7rem)/1.1 ui-sans-serif,system-ui,sans-serif;color:#ffffff;letter-spacing:0;text-transform:none}
                .g4-centered-hero-3 p{margin:0 auto 20px;max-width:38ch;font:400 .92rem/1.6 ui-sans-serif,system-ui,sans-serif;color:#e0e7ff}
                .g4-centered-hero-3 .row{display:flex;gap:9px;justify-content:center;flex-wrap:wrap}
                .g4-centered-hero-3 button{padding:11px 20px;border:0;border-radius:12px;background:#ffffff;color:#2b1055;font:700 .86rem/1 ui-sans-serif,system-ui,sans-serif;cursor:pointer}
                .g4-centered-hero-3 button.ghost{background:transparent;color:#ffffff;border:1px solid rgba(255,255,255,.34)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_centered_4",
            name = "Hero Centrado · Suizo",
            category = LibraryCategory.HERO.name,
            description = "Titular centrado, subtítulo y dos acciones simétricas. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-centered-hero-4"><h1>Interfaces que se entienden solas</h1><p>Del boceto al APK, sin cambiar de herramienta.</p><div class="row"><button type="button">Empezar</button><button class="ghost" type="button">Ver demo</button></div></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-centered-hero-4{padding:34px 20px;background:#f7f7f5;text-align:center}
                .g4-centered-hero-4 h1{margin:0 0 12px;font:800 clamp(1.7rem,6.5vw,2.7rem)/1.1 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#0a0a0a;letter-spacing:-.01em;text-transform:none}
                .g4-centered-hero-4 p{margin:0 auto 20px;max-width:38ch;font:400 .92rem/1.6 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#767676}
                .g4-centered-hero-4 .row{display:flex;gap:9px;justify-content:center;flex-wrap:wrap}
                .g4-centered-hero-4 button{padding:11px 20px;border:0;border-radius:0px;background:#e11d48;color:#ffffff;font:700 .86rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;cursor:pointer}
                .g4-centered-hero-4 button.ghost{background:transparent;color:#0a0a0a;border:1px solid #dcdcd8}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_split_0",
            name = "Hero Partido · Clay",
            category = LibraryCategory.HERO.name,
            description = "Texto a la izquierda y bloque de código a la derecha. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-split-hero-0"><div class="txt"><h1>Escribe. Compila. Publica.</h1><p>Un flujo, tres pasos.</p></div><pre class="code">npm create forge@latest
                ✓ 39 archivos
                ✓ listo en 4s</pre></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-split-hero-0{display:grid;grid-template-columns:1fr;gap:16px;padding:26px 20px;background:#f6f1ec;border-radius:26px}
                .g4-split-hero-0 h1{margin:0 0 9px;font:800 clamp(1.5rem,5vw,2.2rem)/1.12 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#3d2c22;letter-spacing:0;text-transform:none}
                .g4-split-hero-0 p{margin:0;font:400 .9rem/1.5 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#8a7365}
                .g4-split-hero-0 .code{margin:0;padding:14px;background:#ffffff;border:1px solid #e6d9cf;border-radius:16px;font:400 .76rem/1.7 ui-monospace,Menlo,monospace;color:#3d2c22;white-space:pre-wrap;overflow-x:auto}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_split_1",
            name = "Hero Partido · Cyber",
            category = LibraryCategory.HERO.name,
            description = "Texto a la izquierda y bloque de código a la derecha. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-split-hero-1"><div class="txt"><h1>Escribe. Compila. Publica.</h1><p>Un flujo, tres pasos.</p></div><pre class="code">npm create forge@latest
                ✓ 39 archivos
                ✓ listo en 4s</pre></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-split-hero-1{display:grid;grid-template-columns:1fr;gap:16px;padding:26px 20px;background:#05070f;border-radius:6px}
                .g4-split-hero-1 h1{margin:0 0 9px;font:800 clamp(1.5rem,5vw,2.2rem)/1.12 ui-monospace,SFMono-Regular,Menlo,monospace;color:#e6f1ff;letter-spacing:.06em;text-transform:uppercase}
                .g4-split-hero-1 p{margin:0;font:400 .9rem/1.5 ui-monospace,SFMono-Regular,Menlo,monospace;color:#7c8db5}
                .g4-split-hero-1 .code{margin:0;padding:14px;background:#0b1020;border:1px solid #1b2b4a;border-radius:3px;font:400 .76rem/1.7 ui-monospace,Menlo,monospace;color:#e6f1ff;white-space:pre-wrap;overflow-x:auto}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_split_2",
            name = "Hero Partido · Papel",
            category = LibraryCategory.HERO.name,
            description = "Texto a la izquierda y bloque de código a la derecha. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-split-hero-2"><div class="txt"><h1>Escribe. Compila. Publica.</h1><p>Un flujo, tres pasos.</p></div><pre class="code">npm create forge@latest
                ✓ 39 archivos
                ✓ listo en 4s</pre></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-split-hero-2{display:grid;grid-template-columns:1fr;gap:16px;padding:26px 20px;background:#fdfbf4;border-radius:3px}
                .g4-split-hero-2 h1{margin:0 0 9px;font:800 clamp(1.5rem,5vw,2.2rem)/1.12 Georgia,'Times New Roman',serif;color:#2b2a26;letter-spacing:0;text-transform:none}
                .g4-split-hero-2 p{margin:0;font:400 .9rem/1.5 Georgia,'Times New Roman',serif;color:#86837a}
                .g4-split-hero-2 .code{margin:0;padding:14px;background:#fffdf7;border:1px solid #ded7c5;border-radius:2px;font:400 .76rem/1.7 ui-monospace,Menlo,monospace;color:#2b2a26;white-space:pre-wrap;overflow-x:auto}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_split_3",
            name = "Hero Partido · Nórdico",
            category = LibraryCategory.HERO.name,
            description = "Texto a la izquierda y bloque de código a la derecha. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-split-hero-3"><div class="txt"><h1>Escribe. Compila. Publica.</h1><p>Un flujo, tres pasos.</p></div><pre class="code">npm create forge@latest
                ✓ 39 archivos
                ✓ listo en 4s</pre></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-split-hero-3{display:grid;grid-template-columns:1fr;gap:16px;padding:26px 20px;background:#eef2f5;border-radius:12px}
                .g4-split-hero-3 h1{margin:0 0 9px;font:800 clamp(1.5rem,5vw,2.2rem)/1.12 system-ui,'Segoe UI',sans-serif;color:#1d2a33;letter-spacing:0;text-transform:none}
                .g4-split-hero-3 p{margin:0;font:400 .9rem/1.5 system-ui,'Segoe UI',sans-serif;color:#6b7f8c}
                .g4-split-hero-3 .code{margin:0;padding:14px;background:#ffffff;border:1px solid #d3dee6;border-radius:8px;font:400 .76rem/1.7 ui-monospace,Menlo,monospace;color:#1d2a33;white-space:pre-wrap;overflow-x:auto}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_split_4",
            name = "Hero Partido · Pixel",
            category = LibraryCategory.HERO.name,
            description = "Texto a la izquierda y bloque de código a la derecha. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-split-hero-4"><div class="txt"><h1>Escribe. Compila. Publica.</h1><p>Un flujo, tres pasos.</p></div><pre class="code">npm create forge@latest
                ✓ 39 archivos
                ✓ listo en 4s</pre></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-split-hero-4{display:grid;grid-template-columns:1fr;gap:16px;padding:26px 20px;background:#171a2b;border-radius:0px}
                .g4-split-hero-4 h1{margin:0 0 9px;font:800 clamp(1.5rem,5vw,2.2rem)/1.12 ui-monospace,'Courier New',monospace;color:#f2f2f7;letter-spacing:.1em;text-transform:uppercase}
                .g4-split-hero-4 p{margin:0;font:400 .9rem/1.5 ui-monospace,'Courier New',monospace;color:#9aa0bd}
                .g4-split-hero-4 .code{margin:0;padding:14px;background:#20243a;border:3px solid #7cf47c;border-radius:0px;font:400 .76rem/1.7 ui-monospace,'Courier New',monospace;color:#f2f2f7;white-space:pre-wrap;overflow-x:auto}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_eyebrow_0",
            name = "Hero con Antetítulo · Botánico",
            category = LibraryCategory.HERO.name,
            description = "Etiqueta de versión, titular y prueba social en una línea. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-eyebrow-hero-0"><span class="tag">v1.3 disponible</span><h1>Ahora con 600 diseños</h1><p>Y un actualizador que no te manda al navegador.</p><div class="proof"><b>4.8/5</b><span>·</span><span>2.100 equipos</span></div></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-eyebrow-hero-0{padding:30px 22px;background:#f2f6ef;max-width:620px}
                .g4-eyebrow-hero-0 .tag{display:inline-block;margin-bottom:14px;padding:5px 11px;border-radius:999px;background:#e3ecdd;border:1px solid #d5e2cc;color:#4f7a3a;font:700 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase}
                .g4-eyebrow-hero-0 h1{margin:0 0 10px;font:800 clamp(1.6rem,6vw,2.4rem)/1.1 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#22331f;letter-spacing:0}
                .g4-eyebrow-hero-0 p{margin:0 0 16px;font:400 .92rem/1.6 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#697d64;max-width:36ch}
                .g4-eyebrow-hero-0 .proof{display:flex;align-items:center;gap:7px;font:400 .76rem/1 ui-monospace,Menlo,monospace;color:#697d64}
                .g4-eyebrow-hero-0 .proof b{color:#22331f}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_eyebrow_1",
            name = "Hero con Antetítulo · Lujo",
            category = LibraryCategory.HERO.name,
            description = "Etiqueta de versión, titular y prueba social en una línea. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-eyebrow-hero-1"><span class="tag">v1.3 disponible</span><h1>Ahora con 600 diseños</h1><p>Y un actualizador que no te manda al navegador.</p><div class="proof"><b>4.8/5</b><span>·</span><span>2.100 equipos</span></div></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-eyebrow-hero-1{padding:30px 22px;background:#12100e;max-width:620px}
                .g4-eyebrow-hero-1 .tag{display:inline-block;margin-bottom:14px;padding:5px 11px;border-radius:999px;background:#26221e;border:1px solid #3a332b;color:#c9a227;font:700 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase}
                .g4-eyebrow-hero-1 h1{margin:0 0 10px;font:800 clamp(1.6rem,6vw,2.4rem)/1.1 Georgia,'Times New Roman',serif;color:#f5efe6;letter-spacing:.04em}
                .g4-eyebrow-hero-1 p{margin:0 0 16px;font:400 .92rem/1.6 Georgia,'Times New Roman',serif;color:#a99e8f;max-width:36ch}
                .g4-eyebrow-hero-1 .proof{display:flex;align-items:center;gap:7px;font:400 .76rem/1 ui-monospace,Menlo,monospace;color:#a99e8f}
                .g4-eyebrow-hero-1 .proof b{color:#f5efe6}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_eyebrow_2",
            name = "Hero con Antetítulo · Monocromo",
            category = LibraryCategory.HERO.name,
            description = "Etiqueta de versión, titular y prueba social en una línea. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-eyebrow-hero-2"><span class="tag">v1.3 disponible</span><h1>Ahora con 600 diseños</h1><p>Y un actualizador que no te manda al navegador.</p><div class="proof"><b>4.8/5</b><span>·</span><span>2.100 equipos</span></div></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-eyebrow-hero-2{padding:30px 22px;background:#ffffff;max-width:620px}
                .g4-eyebrow-hero-2 .tag{display:inline-block;margin-bottom:14px;padding:5px 11px;border-radius:999px;background:#e4e4e7;border:1px solid #d4d4d8;color:#111113;font:700 .64rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase}
                .g4-eyebrow-hero-2 h1{margin:0 0 10px;font:800 clamp(1.6rem,6vw,2.4rem)/1.1 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113;letter-spacing:0}
                .g4-eyebrow-hero-2 p{margin:0 0 16px;font:400 .92rem/1.6 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#6b7280;max-width:36ch}
                .g4-eyebrow-hero-2 .proof{display:flex;align-items:center;gap:7px;font:400 .76rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;color:#6b7280}
                .g4-eyebrow-hero-2 .proof b{color:#111113}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_eyebrow_3",
            name = "Hero con Antetítulo · Duotono",
            category = LibraryCategory.HERO.name,
            description = "Etiqueta de versión, titular y prueba social en una línea. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-eyebrow-hero-3"><span class="tag">v1.3 disponible</span><h1>Ahora con 600 diseños</h1><p>Y un actualizador que no te manda al navegador.</p><div class="proof"><b>4.8/5</b><span>·</span><span>2.100 equipos</span></div></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-eyebrow-hero-3{padding:30px 22px;background:#0e1424;max-width:620px}
                .g4-eyebrow-hero-3 .tag{display:inline-block;margin-bottom:14px;padding:5px 11px;border-radius:999px;background:#1d2a49;border:1px solid #26365c;color:#ff6b1a;font:700 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase}
                .g4-eyebrow-hero-3 h1{margin:0 0 10px;font:800 clamp(1.6rem,6vw,2.4rem)/1.1 ui-sans-serif,system-ui,sans-serif;color:#eef2ff;letter-spacing:0}
                .g4-eyebrow-hero-3 p{margin:0 0 16px;font:400 .92rem/1.6 ui-sans-serif,system-ui,sans-serif;color:#8fa3c8;max-width:36ch}
                .g4-eyebrow-hero-3 .proof{display:flex;align-items:center;gap:7px;font:400 .76rem/1 ui-monospace,Menlo,monospace;color:#8fa3c8}
                .g4-eyebrow-hero-3 .proof b{color:#eef2ff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_eyebrow_4",
            name = "Hero con Antetítulo · Alto contraste",
            category = LibraryCategory.HERO.name,
            description = "Etiqueta de versión, titular y prueba social en una línea. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-eyebrow-hero-4"><span class="tag">v1.3 disponible</span><h1>Ahora con 600 diseños</h1><p>Y un actualizador que no te manda al navegador.</p><div class="proof"><b>4.8/5</b><span>·</span><span>2.100 equipos</span></div></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-eyebrow-hero-4{padding:30px 22px;background:#000000;max-width:620px}
                .g4-eyebrow-hero-4 .tag{display:inline-block;margin-bottom:14px;padding:5px 11px;border-radius:999px;background:#111111;border:2px solid #ffffff;color:#ffd400;font:700 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase}
                .g4-eyebrow-hero-4 h1{margin:0 0 10px;font:800 clamp(1.6rem,6vw,2.4rem)/1.1 ui-sans-serif,system-ui,sans-serif;color:#ffffff;letter-spacing:0}
                .g4-eyebrow-hero-4 p{margin:0 0 16px;font:400 .92rem/1.6 ui-sans-serif,system-ui,sans-serif;color:#d4d4d4;max-width:36ch}
                .g4-eyebrow-hero-4 .proof{display:flex;align-items:center;gap:7px;font:400 .76rem/1 ui-monospace,Menlo,monospace;color:#d4d4d4}
                .g4-eyebrow-hero-4 .proof b{color:#ffffff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_app_0",
            name = "Hero de Descarga · Gradiente",
            category = LibraryCategory.HERO.name,
            description = "Promoción de app móvil con dos botones de tienda simulados. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-app-hero-0"><h1>Lleva tu taller al bolsillo</h1><p>Genera, revisa y exporta desde el móvil.</p><div class="stores"><span>App Store</span><span>Google Play</span></div></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-app-hero-0{padding:30px 20px;background:rgba(255,255,255,.14);border-radius:20px;text-align:center;border:1px solid rgba(255,255,255,.34)}
                .g4-app-hero-0 h1{margin:0 0 9px;font:700 clamp(1.5rem,5vw,2.1rem)/1.15 ui-sans-serif,system-ui,sans-serif;color:#ffffff;letter-spacing:0}
                .g4-app-hero-0 p{margin:0 0 18px;font:400 .9rem/1.5 ui-sans-serif,system-ui,sans-serif;color:#e0e7ff}
                .g4-app-hero-0 .stores{display:flex;gap:8px;justify-content:center;flex-wrap:wrap}
                .g4-app-hero-0 .stores span{padding:10px 18px;border-radius:12px;background:#ffffff;color:linear-gradient(150deg,#2b1055,#7597de);font:700 .76rem/1 ui-sans-serif,system-ui,sans-serif;letter-spacing:.02em}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_app_1",
            name = "Hero de Descarga · Suizo",
            category = LibraryCategory.HERO.name,
            description = "Promoción de app móvil con dos botones de tienda simulados. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-app-hero-1"><h1>Lleva tu taller al bolsillo</h1><p>Genera, revisa y exporta desde el móvil.</p><div class="stores"><span>App Store</span><span>Google Play</span></div></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-app-hero-1{padding:30px 20px;background:#ffffff;border-radius:0px;text-align:center;border:1px solid #dcdcd8}
                .g4-app-hero-1 h1{margin:0 0 9px;font:700 clamp(1.5rem,5vw,2.1rem)/1.15 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#0a0a0a;letter-spacing:-.01em}
                .g4-app-hero-1 p{margin:0 0 18px;font:400 .9rem/1.5 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#767676}
                .g4-app-hero-1 .stores{display:flex;gap:8px;justify-content:center;flex-wrap:wrap}
                .g4-app-hero-1 .stores span{padding:10px 18px;border-radius:0px;background:#0a0a0a;color:#f7f7f5;font:700 .76rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;letter-spacing:.02em}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_app_2",
            name = "Hero de Descarga · Clay",
            category = LibraryCategory.HERO.name,
            description = "Promoción de app móvil con dos botones de tienda simulados. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-app-hero-2"><h1>Lleva tu taller al bolsillo</h1><p>Genera, revisa y exporta desde el móvil.</p><div class="stores"><span>App Store</span><span>Google Play</span></div></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-app-hero-2{padding:30px 20px;background:#ffffff;border-radius:26px;text-align:center;border:1px solid #e6d9cf}
                .g4-app-hero-2 h1{margin:0 0 9px;font:700 clamp(1.5rem,5vw,2.1rem)/1.15 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#3d2c22;letter-spacing:0}
                .g4-app-hero-2 p{margin:0 0 18px;font:400 .9rem/1.5 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#8a7365}
                .g4-app-hero-2 .stores{display:flex;gap:8px;justify-content:center;flex-wrap:wrap}
                .g4-app-hero-2 .stores span{padding:10px 18px;border-radius:16px;background:#3d2c22;color:#f6f1ec;font:700 .76rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;letter-spacing:.02em}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_app_3",
            name = "Hero de Descarga · Cyber",
            category = LibraryCategory.HERO.name,
            description = "Promoción de app móvil con dos botones de tienda simulados. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-app-hero-3"><h1>Lleva tu taller al bolsillo</h1><p>Genera, revisa y exporta desde el móvil.</p><div class="stores"><span>App Store</span><span>Google Play</span></div></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-app-hero-3{padding:30px 20px;background:#0b1020;border-radius:6px;text-align:center;border:1px solid #1b2b4a}
                .g4-app-hero-3 h1{margin:0 0 9px;font:700 clamp(1.5rem,5vw,2.1rem)/1.15 ui-monospace,SFMono-Regular,Menlo,monospace;color:#e6f1ff;letter-spacing:.06em}
                .g4-app-hero-3 p{margin:0 0 18px;font:400 .9rem/1.5 ui-monospace,SFMono-Regular,Menlo,monospace;color:#7c8db5}
                .g4-app-hero-3 .stores{display:flex;gap:8px;justify-content:center;flex-wrap:wrap}
                .g4-app-hero-3 .stores span{padding:10px 18px;border-radius:3px;background:#e6f1ff;color:#05070f;font:700 .76rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;letter-spacing:.02em}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_app_4",
            name = "Hero de Descarga · Papel",
            category = LibraryCategory.HERO.name,
            description = "Promoción de app móvil con dos botones de tienda simulados. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-app-hero-4"><h1>Lleva tu taller al bolsillo</h1><p>Genera, revisa y exporta desde el móvil.</p><div class="stores"><span>App Store</span><span>Google Play</span></div></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-app-hero-4{padding:30px 20px;background:#fffdf7;border-radius:3px;text-align:center;border:1px solid #ded7c5}
                .g4-app-hero-4 h1{margin:0 0 9px;font:700 clamp(1.5rem,5vw,2.1rem)/1.15 Georgia,'Times New Roman',serif;color:#2b2a26;letter-spacing:0}
                .g4-app-hero-4 p{margin:0 0 18px;font:400 .9rem/1.5 Georgia,'Times New Roman',serif;color:#86837a}
                .g4-app-hero-4 .stores{display:flex;gap:8px;justify-content:center;flex-wrap:wrap}
                .g4-app-hero-4 .stores span{padding:10px 18px;border-radius:2px;background:#2b2a26;color:#fdfbf4;font:700 .76rem/1 Georgia,'Times New Roman',serif;letter-spacing:.02em}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_statement_0",
            name = "Hero Manifiesto · Nórdico",
            category = LibraryCategory.HERO.name,
            description = "Frase corta en gran tamaño sobre filete superior grueso. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-statement-hero-0"><span class="rule"></span><h1>Menos ruido.<br>Más producto.</h1><p>Herramientas que no piden permiso.</p></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-statement-hero-0{padding:30px 22px;background:#eef2f5;max-width:560px}
                .g4-statement-hero-0 .rule{display:block;width:56px;height:6px;background:#2563eb;margin-bottom:20px}
                .g4-statement-hero-0 h1{margin:0 0 14px;font:800 clamp(1.9rem,8vw,3rem)/1.02 system-ui,'Segoe UI',sans-serif;color:#1d2a33;letter-spacing:0;text-transform:none}
                .g4-statement-hero-0 p{margin:0;font:500 .92rem/1.5 ui-monospace,Menlo,monospace;color:#6b7f8c}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_statement_1",
            name = "Hero Manifiesto · Pixel",
            category = LibraryCategory.HERO.name,
            description = "Frase corta en gran tamaño sobre filete superior grueso. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-statement-hero-1"><span class="rule"></span><h1>Menos ruido.<br>Más producto.</h1><p>Herramientas que no piden permiso.</p></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-statement-hero-1{padding:30px 22px;background:#171a2b;max-width:560px}
                .g4-statement-hero-1 .rule{display:block;width:56px;height:6px;background:#7cf47c;margin-bottom:20px}
                .g4-statement-hero-1 h1{margin:0 0 14px;font:800 clamp(1.9rem,8vw,3rem)/1.02 ui-monospace,'Courier New',monospace;color:#f2f2f7;letter-spacing:.1em;text-transform:uppercase}
                .g4-statement-hero-1 p{margin:0;font:500 .92rem/1.5 ui-monospace,'Courier New',monospace;color:#9aa0bd}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_statement_2",
            name = "Hero Manifiesto · Botánico",
            category = LibraryCategory.HERO.name,
            description = "Frase corta en gran tamaño sobre filete superior grueso. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-statement-hero-2"><span class="rule"></span><h1>Menos ruido.<br>Más producto.</h1><p>Herramientas que no piden permiso.</p></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-statement-hero-2{padding:30px 22px;background:#f2f6ef;max-width:560px}
                .g4-statement-hero-2 .rule{display:block;width:56px;height:6px;background:#4f7a3a;margin-bottom:20px}
                .g4-statement-hero-2 h1{margin:0 0 14px;font:800 clamp(1.9rem,8vw,3rem)/1.02 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#22331f;letter-spacing:0;text-transform:none}
                .g4-statement-hero-2 p{margin:0;font:500 .92rem/1.5 ui-monospace,Menlo,monospace;color:#697d64}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_statement_3",
            name = "Hero Manifiesto · Lujo",
            category = LibraryCategory.HERO.name,
            description = "Frase corta en gran tamaño sobre filete superior grueso. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-statement-hero-3"><span class="rule"></span><h1>Menos ruido.<br>Más producto.</h1><p>Herramientas que no piden permiso.</p></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-statement-hero-3{padding:30px 22px;background:#12100e;max-width:560px}
                .g4-statement-hero-3 .rule{display:block;width:56px;height:6px;background:#c9a227;margin-bottom:20px}
                .g4-statement-hero-3 h1{margin:0 0 14px;font:800 clamp(1.9rem,8vw,3rem)/1.02 Georgia,'Times New Roman',serif;color:#f5efe6;letter-spacing:.04em;text-transform:none}
                .g4-statement-hero-3 p{margin:0;font:500 .92rem/1.5 ui-monospace,Menlo,monospace;color:#a99e8f}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_hero_statement_4",
            name = "Hero Manifiesto · Monocromo",
            category = LibraryCategory.HERO.name,
            description = "Frase corta en gran tamaño sobre filete superior grueso. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <header class="g4-statement-hero-4"><span class="rule"></span><h1>Menos ruido.<br>Más producto.</h1><p>Herramientas que no piden permiso.</p></header>
            """.trimIndent(),
            cssSnippet = """
                .g4-statement-hero-4{padding:30px 22px;background:#ffffff;max-width:560px}
                .g4-statement-hero-4 .rule{display:block;width:56px;height:6px;background:#111113;margin-bottom:20px}
                .g4-statement-hero-4 h1{margin:0 0 14px;font:800 clamp(1.9rem,8vw,3rem)/1.02 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113;letter-spacing:0;text-transform:none}
                .g4-statement-hero-4 p{margin:0;font:500 .92rem/1.5 ui-monospace,SFMono-Regular,Menlo,monospace;color:#6b7280}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val navigationDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g4_nav_links_0",
            name = "Navegación Horizontal · Monocromo",
            category = LibraryCategory.NAVIGATION.name,
            description = "Marca a la izquierda y enlaces alineados a la derecha. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-links-nav-0"><b>forja</b><div><a class="on" href="#">Producto</a><a href="#">Docs</a><a href="#">Precios</a></div></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-links-nav-0{display:flex;align-items:center;justify-content:space-between;gap:12px;padding:12px 16px;background:#f4f4f5;border:1px solid #d4d4d8;border-radius:10px;flex-wrap:wrap}
                .g4-links-nav-0 b{font:800 1rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113;letter-spacing:0;text-transform:none}
                .g4-links-nav-0 div{display:flex;gap:16px}
                .g4-links-nav-0 a{color:#6b7280;font:600 .8rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;text-decoration:none;padding:4px 0}
                .g4-links-nav-0 a.on{color:#111113;border-bottom:2px solid #111113}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_links_1",
            name = "Navegación Horizontal · Duotono",
            category = LibraryCategory.NAVIGATION.name,
            description = "Marca a la izquierda y enlaces alineados a la derecha. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-links-nav-1"><b>forja</b><div><a class="on" href="#">Producto</a><a href="#">Docs</a><a href="#">Precios</a></div></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-links-nav-1{display:flex;align-items:center;justify-content:space-between;gap:12px;padding:12px 16px;background:#16203a;border:1px solid #26365c;border-radius:14px;flex-wrap:wrap}
                .g4-links-nav-1 b{font:800 1rem/1 ui-sans-serif,system-ui,sans-serif;color:#eef2ff;letter-spacing:0;text-transform:none}
                .g4-links-nav-1 div{display:flex;gap:16px}
                .g4-links-nav-1 a{color:#8fa3c8;font:600 .8rem/1 ui-sans-serif,system-ui,sans-serif;text-decoration:none;padding:4px 0}
                .g4-links-nav-1 a.on{color:#ff6b1a;border-bottom:2px solid #ff6b1a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_links_2",
            name = "Navegación Horizontal · Alto contraste",
            category = LibraryCategory.NAVIGATION.name,
            description = "Marca a la izquierda y enlaces alineados a la derecha. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-links-nav-2"><b>forja</b><div><a class="on" href="#">Producto</a><a href="#">Docs</a><a href="#">Precios</a></div></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-links-nav-2{display:flex;align-items:center;justify-content:space-between;gap:12px;padding:12px 16px;background:#000000;border:2px solid #ffffff;border-radius:4px;flex-wrap:wrap}
                .g4-links-nav-2 b{font:800 1rem/1 ui-sans-serif,system-ui,sans-serif;color:#ffffff;letter-spacing:0;text-transform:none}
                .g4-links-nav-2 div{display:flex;gap:16px}
                .g4-links-nav-2 a{color:#d4d4d4;font:600 .8rem/1 ui-sans-serif,system-ui,sans-serif;text-decoration:none;padding:4px 0}
                .g4-links-nav-2 a.on{color:#ffd400;border-bottom:2px solid #ffd400}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_links_3",
            name = "Navegación Horizontal · Gradiente",
            category = LibraryCategory.NAVIGATION.name,
            description = "Marca a la izquierda y enlaces alineados a la derecha. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-links-nav-3"><b>forja</b><div><a class="on" href="#">Producto</a><a href="#">Docs</a><a href="#">Precios</a></div></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-links-nav-3{display:flex;align-items:center;justify-content:space-between;gap:12px;padding:12px 16px;background:rgba(255,255,255,.14);border:1px solid rgba(255,255,255,.34);border-radius:20px;flex-wrap:wrap}
                .g4-links-nav-3 b{font:800 1rem/1 ui-sans-serif,system-ui,sans-serif;color:#ffffff;letter-spacing:0;text-transform:none}
                .g4-links-nav-3 div{display:flex;gap:16px}
                .g4-links-nav-3 a{color:#e0e7ff;font:600 .8rem/1 ui-sans-serif,system-ui,sans-serif;text-decoration:none;padding:4px 0}
                .g4-links-nav-3 a.on{color:#ffffff;border-bottom:2px solid #ffffff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_links_4",
            name = "Navegación Horizontal · Suizo",
            category = LibraryCategory.NAVIGATION.name,
            description = "Marca a la izquierda y enlaces alineados a la derecha. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-links-nav-4"><b>forja</b><div><a class="on" href="#">Producto</a><a href="#">Docs</a><a href="#">Precios</a></div></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-links-nav-4{display:flex;align-items:center;justify-content:space-between;gap:12px;padding:12px 16px;background:#ffffff;border:1px solid #dcdcd8;border-radius:0px;flex-wrap:wrap}
                .g4-links-nav-4 b{font:800 1rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#0a0a0a;letter-spacing:-.01em;text-transform:none}
                .g4-links-nav-4 div{display:flex;gap:16px}
                .g4-links-nav-4 a{color:#767676;font:600 .8rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;text-decoration:none;padding:4px 0}
                .g4-links-nav-4 a.on{color:#e11d48;border-bottom:2px solid #e11d48}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_sidebar_0",
            name = "Menú Lateral · Clay",
            category = LibraryCategory.NAVIGATION.name,
            description = "Columna vertical con el destino activo resaltado. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-sidebar-nav-0"><a class="on" href="#">Panel</a><a href="#">Proyectos</a><a href="#">Biblioteca</a><a href="#">Agentes</a><a href="#">Ajustes</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-sidebar-nav-0{display:flex;flex-direction:column;gap:2px;max-width:200px;padding:9px;background:#ffffff;border:1px solid #e6d9cf;border-radius:26px}
                .g4-sidebar-nav-0 a{padding:10px 13px;border-radius:16px;color:#8a7365;font:600 .8rem/1.3 ui-rounded,'Segoe UI',system-ui,sans-serif;text-decoration:none}
                .g4-sidebar-nav-0 a.on{background:#e07a5f;color:#ffffff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_sidebar_1",
            name = "Menú Lateral · Cyber",
            category = LibraryCategory.NAVIGATION.name,
            description = "Columna vertical con el destino activo resaltado. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-sidebar-nav-1"><a class="on" href="#">Panel</a><a href="#">Proyectos</a><a href="#">Biblioteca</a><a href="#">Agentes</a><a href="#">Ajustes</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-sidebar-nav-1{display:flex;flex-direction:column;gap:2px;max-width:200px;padding:9px;background:#0b1020;border:1px solid #1b2b4a;border-radius:6px}
                .g4-sidebar-nav-1 a{padding:10px 13px;border-radius:3px;color:#7c8db5;font:600 .8rem/1.3 ui-monospace,SFMono-Regular,Menlo,monospace;text-decoration:none}
                .g4-sidebar-nav-1 a.on{background:#00e5ff;color:#05070f}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_sidebar_2",
            name = "Menú Lateral · Papel",
            category = LibraryCategory.NAVIGATION.name,
            description = "Columna vertical con el destino activo resaltado. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-sidebar-nav-2"><a class="on" href="#">Panel</a><a href="#">Proyectos</a><a href="#">Biblioteca</a><a href="#">Agentes</a><a href="#">Ajustes</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-sidebar-nav-2{display:flex;flex-direction:column;gap:2px;max-width:200px;padding:9px;background:#fffdf7;border:1px solid #ded7c5;border-radius:3px}
                .g4-sidebar-nav-2 a{padding:10px 13px;border-radius:2px;color:#86837a;font:600 .8rem/1.3 Georgia,'Times New Roman',serif;text-decoration:none}
                .g4-sidebar-nav-2 a.on{background:#a8452a;color:#fdfbf4}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_sidebar_3",
            name = "Menú Lateral · Nórdico",
            category = LibraryCategory.NAVIGATION.name,
            description = "Columna vertical con el destino activo resaltado. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-sidebar-nav-3"><a class="on" href="#">Panel</a><a href="#">Proyectos</a><a href="#">Biblioteca</a><a href="#">Agentes</a><a href="#">Ajustes</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-sidebar-nav-3{display:flex;flex-direction:column;gap:2px;max-width:200px;padding:9px;background:#ffffff;border:1px solid #d3dee6;border-radius:12px}
                .g4-sidebar-nav-3 a{padding:10px 13px;border-radius:8px;color:#6b7f8c;font:600 .8rem/1.3 system-ui,'Segoe UI',sans-serif;text-decoration:none}
                .g4-sidebar-nav-3 a.on{background:#2563eb;color:#ffffff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_sidebar_4",
            name = "Menú Lateral · Pixel",
            category = LibraryCategory.NAVIGATION.name,
            description = "Columna vertical con el destino activo resaltado. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-sidebar-nav-4"><a class="on" href="#">Panel</a><a href="#">Proyectos</a><a href="#">Biblioteca</a><a href="#">Agentes</a><a href="#">Ajustes</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-sidebar-nav-4{display:flex;flex-direction:column;gap:2px;max-width:200px;padding:9px;background:#20243a;border:3px solid #7cf47c;border-radius:0px}
                .g4-sidebar-nav-4 a{padding:10px 13px;border-radius:0px;color:#9aa0bd;font:600 .8rem/1.3 ui-monospace,'Courier New',monospace;text-decoration:none}
                .g4-sidebar-nav-4 a.on{background:#7cf47c;color:#171a2b}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_tabs_0",
            name = "Pestañas con Línea · Botánico",
            category = LibraryCategory.NAVIGATION.name,
            description = "Pestañas en fila con subrayado en la activa. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-tabs-nav-0"><a class="on" href="#">General</a><a href="#">Miembros</a><a href="#">Facturación</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-tabs-nav-0{display:flex;gap:20px;padding:0 4px;border-bottom:1px solid #d5e2cc;background:#f2f6ef;overflow-x:auto}
                .g4-tabs-nav-0 a{padding:11px 0;color:#697d64;font:600 .82rem/1.2 ui-rounded,'Segoe UI',system-ui,sans-serif;text-decoration:none;white-space:nowrap;border-bottom:2px solid transparent}
                .g4-tabs-nav-0 a.on{color:#22331f;border-bottom-color:#4f7a3a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_tabs_1",
            name = "Pestañas con Línea · Lujo",
            category = LibraryCategory.NAVIGATION.name,
            description = "Pestañas en fila con subrayado en la activa. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-tabs-nav-1"><a class="on" href="#">General</a><a href="#">Miembros</a><a href="#">Facturación</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-tabs-nav-1{display:flex;gap:20px;padding:0 4px;border-bottom:1px solid #3a332b;background:#12100e;overflow-x:auto}
                .g4-tabs-nav-1 a{padding:11px 0;color:#a99e8f;font:600 .82rem/1.2 Georgia,'Times New Roman',serif;text-decoration:none;white-space:nowrap;border-bottom:2px solid transparent}
                .g4-tabs-nav-1 a.on{color:#f5efe6;border-bottom-color:#c9a227}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_tabs_2",
            name = "Pestañas con Línea · Monocromo",
            category = LibraryCategory.NAVIGATION.name,
            description = "Pestañas en fila con subrayado en la activa. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-tabs-nav-2"><a class="on" href="#">General</a><a href="#">Miembros</a><a href="#">Facturación</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-tabs-nav-2{display:flex;gap:20px;padding:0 4px;border-bottom:1px solid #d4d4d8;background:#ffffff;overflow-x:auto}
                .g4-tabs-nav-2 a{padding:11px 0;color:#6b7280;font:600 .82rem/1.2 ui-sans-serif,system-ui,-apple-system,sans-serif;text-decoration:none;white-space:nowrap;border-bottom:2px solid transparent}
                .g4-tabs-nav-2 a.on{color:#111113;border-bottom-color:#111113}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_tabs_3",
            name = "Pestañas con Línea · Duotono",
            category = LibraryCategory.NAVIGATION.name,
            description = "Pestañas en fila con subrayado en la activa. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-tabs-nav-3"><a class="on" href="#">General</a><a href="#">Miembros</a><a href="#">Facturación</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-tabs-nav-3{display:flex;gap:20px;padding:0 4px;border-bottom:1px solid #26365c;background:#0e1424;overflow-x:auto}
                .g4-tabs-nav-3 a{padding:11px 0;color:#8fa3c8;font:600 .82rem/1.2 ui-sans-serif,system-ui,sans-serif;text-decoration:none;white-space:nowrap;border-bottom:2px solid transparent}
                .g4-tabs-nav-3 a.on{color:#eef2ff;border-bottom-color:#ff6b1a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_tabs_4",
            name = "Pestañas con Línea · Alto contraste",
            category = LibraryCategory.NAVIGATION.name,
            description = "Pestañas en fila con subrayado en la activa. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-tabs-nav-4"><a class="on" href="#">General</a><a href="#">Miembros</a><a href="#">Facturación</a></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-tabs-nav-4{display:flex;gap:20px;padding:0 4px;border-bottom:2px solid #ffffff;background:#000000;overflow-x:auto}
                .g4-tabs-nav-4 a{padding:11px 0;color:#d4d4d4;font:600 .82rem/1.2 ui-sans-serif,system-ui,sans-serif;text-decoration:none;white-space:nowrap;border-bottom:2px solid transparent}
                .g4-tabs-nav-4 a.on{color:#ffffff;border-bottom-color:#ffd400}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_cta_0",
            name = "Barra con Acción · Gradiente",
            category = LibraryCategory.NAVIGATION.name,
            description = "Enlaces más un botón de acción al final de la barra. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-cta-nav-0"><b>Kernel</b><a href="#">Blog</a><a href="#">Casos</a><button type="button">Probar</button></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-cta-nav-0{display:flex;align-items:center;gap:14px;padding:10px 14px;background:rgba(255,255,255,.14);border:1px solid rgba(255,255,255,.34);border-radius:20px;flex-wrap:wrap}
                .g4-cta-nav-0 b{margin-right:auto;font:800 .95rem/1 ui-sans-serif,system-ui,sans-serif;color:#ffffff;letter-spacing:0}
                .g4-cta-nav-0 a{color:#e0e7ff;font:600 .78rem/1 ui-sans-serif,system-ui,sans-serif;text-decoration:none}
                .g4-cta-nav-0 button{padding:9px 15px;border:0;border-radius:12px;background:#ffffff;color:#2b1055;font:700 .78rem/1 ui-sans-serif,system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_cta_1",
            name = "Barra con Acción · Suizo",
            category = LibraryCategory.NAVIGATION.name,
            description = "Enlaces más un botón de acción al final de la barra. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-cta-nav-1"><b>Kernel</b><a href="#">Blog</a><a href="#">Casos</a><button type="button">Probar</button></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-cta-nav-1{display:flex;align-items:center;gap:14px;padding:10px 14px;background:#ffffff;border:1px solid #dcdcd8;border-radius:0px;flex-wrap:wrap}
                .g4-cta-nav-1 b{margin-right:auto;font:800 .95rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#0a0a0a;letter-spacing:-.01em}
                .g4-cta-nav-1 a{color:#767676;font:600 .78rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;text-decoration:none}
                .g4-cta-nav-1 button{padding:9px 15px;border:0;border-radius:0px;background:#e11d48;color:#ffffff;font:700 .78rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_cta_2",
            name = "Barra con Acción · Clay",
            category = LibraryCategory.NAVIGATION.name,
            description = "Enlaces más un botón de acción al final de la barra. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-cta-nav-2"><b>Kernel</b><a href="#">Blog</a><a href="#">Casos</a><button type="button">Probar</button></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-cta-nav-2{display:flex;align-items:center;gap:14px;padding:10px 14px;background:#ffffff;border:1px solid #e6d9cf;border-radius:26px;flex-wrap:wrap}
                .g4-cta-nav-2 b{margin-right:auto;font:800 .95rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#3d2c22;letter-spacing:0}
                .g4-cta-nav-2 a{color:#8a7365;font:600 .78rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;text-decoration:none}
                .g4-cta-nav-2 button{padding:9px 15px;border:0;border-radius:16px;background:#e07a5f;color:#ffffff;font:700 .78rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_cta_3",
            name = "Barra con Acción · Cyber",
            category = LibraryCategory.NAVIGATION.name,
            description = "Enlaces más un botón de acción al final de la barra. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-cta-nav-3"><b>Kernel</b><a href="#">Blog</a><a href="#">Casos</a><button type="button">Probar</button></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-cta-nav-3{display:flex;align-items:center;gap:14px;padding:10px 14px;background:#0b1020;border:1px solid #1b2b4a;border-radius:6px;flex-wrap:wrap}
                .g4-cta-nav-3 b{margin-right:auto;font:800 .95rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;color:#e6f1ff;letter-spacing:.06em}
                .g4-cta-nav-3 a{color:#7c8db5;font:600 .78rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;text-decoration:none}
                .g4-cta-nav-3 button{padding:9px 15px;border:0;border-radius:3px;background:#00e5ff;color:#05070f;font:700 .78rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_cta_4",
            name = "Barra con Acción · Papel",
            category = LibraryCategory.NAVIGATION.name,
            description = "Enlaces más un botón de acción al final de la barra. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-cta-nav-4"><b>Kernel</b><a href="#">Blog</a><a href="#">Casos</a><button type="button">Probar</button></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-cta-nav-4{display:flex;align-items:center;gap:14px;padding:10px 14px;background:#fffdf7;border:1px solid #ded7c5;border-radius:3px;flex-wrap:wrap}
                .g4-cta-nav-4 b{margin-right:auto;font:800 .95rem/1 Georgia,'Times New Roman',serif;color:#2b2a26;letter-spacing:0}
                .g4-cta-nav-4 a{color:#86837a;font:600 .78rem/1 Georgia,'Times New Roman',serif;text-decoration:none}
                .g4-cta-nav-4 button{padding:9px 15px;border:0;border-radius:2px;background:#a8452a;color:#fdfbf4;font:700 .78rem/1 Georgia,'Times New Roman',serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_steps_0",
            name = "Ruta de Pasos · Nórdico",
            category = LibraryCategory.NAVIGATION.name,
            description = "Migas de pan numeradas que indican avance. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-steps-nav-0"><span class="done">1 Datos</span><span class="now">2 Pago</span><span>3 Listo</span></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-steps-nav-0{display:flex;align-items:center;gap:8px;padding:10px 12px;background:#ffffff;border:1px solid #d3dee6;border-radius:12px;flex-wrap:wrap}
                .g4-steps-nav-0 span{flex:1;min-width:70px;padding:8px 6px;text-align:center;border-radius:8px;font:600 .72rem/1 ui-monospace,Menlo,monospace;letter-spacing:.06em;color:#6b7f8c;background:#e2e9ef}
                .g4-steps-nav-0 .done{color:#1d2a33}
                .g4-steps-nav-0 .now{background:#2563eb;color:#ffffff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_steps_1",
            name = "Ruta de Pasos · Pixel",
            category = LibraryCategory.NAVIGATION.name,
            description = "Migas de pan numeradas que indican avance. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-steps-nav-1"><span class="done">1 Datos</span><span class="now">2 Pago</span><span>3 Listo</span></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-steps-nav-1{display:flex;align-items:center;gap:8px;padding:10px 12px;background:#20243a;border:3px solid #7cf47c;border-radius:0px;flex-wrap:wrap}
                .g4-steps-nav-1 span{flex:1;min-width:70px;padding:8px 6px;text-align:center;border-radius:0px;font:600 .72rem/1 ui-monospace,'Courier New',monospace;letter-spacing:.06em;color:#9aa0bd;background:#282d47}
                .g4-steps-nav-1 .done{color:#f2f2f7}
                .g4-steps-nav-1 .now{background:#7cf47c;color:#171a2b}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_steps_2",
            name = "Ruta de Pasos · Botánico",
            category = LibraryCategory.NAVIGATION.name,
            description = "Migas de pan numeradas que indican avance. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-steps-nav-2"><span class="done">1 Datos</span><span class="now">2 Pago</span><span>3 Listo</span></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-steps-nav-2{display:flex;align-items:center;gap:8px;padding:10px 12px;background:#ffffff;border:1px solid #d5e2cc;border-radius:18px;flex-wrap:wrap}
                .g4-steps-nav-2 span{flex:1;min-width:70px;padding:8px 6px;text-align:center;border-radius:12px;font:600 .72rem/1 ui-monospace,Menlo,monospace;letter-spacing:.06em;color:#697d64;background:#e3ecdd}
                .g4-steps-nav-2 .done{color:#22331f}
                .g4-steps-nav-2 .now{background:#4f7a3a;color:#ffffff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_steps_3",
            name = "Ruta de Pasos · Lujo",
            category = LibraryCategory.NAVIGATION.name,
            description = "Migas de pan numeradas que indican avance. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-steps-nav-3"><span class="done">1 Datos</span><span class="now">2 Pago</span><span>3 Listo</span></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-steps-nav-3{display:flex;align-items:center;gap:8px;padding:10px 12px;background:#1c1917;border:1px solid #3a332b;border-radius:2px;flex-wrap:wrap}
                .g4-steps-nav-3 span{flex:1;min-width:70px;padding:8px 6px;text-align:center;border-radius:2px;font:600 .72rem/1 ui-monospace,Menlo,monospace;letter-spacing:.06em;color:#a99e8f;background:#26221e}
                .g4-steps-nav-3 .done{color:#f5efe6}
                .g4-steps-nav-3 .now{background:#c9a227;color:#12100e}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_nav_steps_4",
            name = "Ruta de Pasos · Monocromo",
            category = LibraryCategory.NAVIGATION.name,
            description = "Migas de pan numeradas que indican avance. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <nav class="g4-steps-nav-4"><span class="done">1 Datos</span><span class="now">2 Pago</span><span>3 Listo</span></nav>
            """.trimIndent(),
            cssSnippet = """
                .g4-steps-nav-4{display:flex;align-items:center;gap:8px;padding:10px 12px;background:#f4f4f5;border:1px solid #d4d4d8;border-radius:10px;flex-wrap:wrap}
                .g4-steps-nav-4 span{flex:1;min-width:70px;padding:8px 6px;text-align:center;border-radius:6px;font:600 .72rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;letter-spacing:.06em;color:#6b7280;background:#e4e4e7}
                .g4-steps-nav-4 .done{color:#111113}
                .g4-steps-nav-4 .now{background:#111113;color:#ffffff}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val formDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g4_form_stack_0",
            name = "Formulario Apilado · Monocromo",
            category = LibraryCategory.FORMS.name,
            description = "Campos a ancho completo con etiquetas y acción final. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-stack-form-0"><label>Nombre<input placeholder="Tu nombre"></label><label>Correo<input type="email" placeholder="tu@correo.com"></label><label>Mensaje<textarea rows="3" placeholder="Cuéntanos"></textarea></label><button type="button">Enviar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-stack-form-0{display:flex;flex-direction:column;gap:12px;max-width:360px;padding:20px;background:#f4f4f5;border:1px solid #d4d4d8;border-radius:10px}
                .g4-stack-form-0 label{display:flex;flex-direction:column;gap:6px;font:600 .66rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase;color:#6b7280}
                .g4-stack-form-0 input,.g4-stack-form-0 textarea{padding:10px 12px;border-radius:6px;border:1px solid #d4d4d8;background:#ffffff;color:#111113;font:400 .9rem/1.5 ui-sans-serif,system-ui,-apple-system,sans-serif;resize:vertical}
                .g4-stack-form-0 input:focus,.g4-stack-form-0 textarea:focus{outline:2px solid #111113;outline-offset:1px}
                .g4-stack-form-0 button{padding:12px;border:0;border-radius:6px;background:#111113;color:#ffffff;font:700 .88rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_stack_1",
            name = "Formulario Apilado · Duotono",
            category = LibraryCategory.FORMS.name,
            description = "Campos a ancho completo con etiquetas y acción final. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-stack-form-1"><label>Nombre<input placeholder="Tu nombre"></label><label>Correo<input type="email" placeholder="tu@correo.com"></label><label>Mensaje<textarea rows="3" placeholder="Cuéntanos"></textarea></label><button type="button">Enviar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-stack-form-1{display:flex;flex-direction:column;gap:12px;max-width:360px;padding:20px;background:#16203a;border:1px solid #26365c;border-radius:14px}
                .g4-stack-form-1 label{display:flex;flex-direction:column;gap:6px;font:600 .66rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase;color:#8fa3c8}
                .g4-stack-form-1 input,.g4-stack-form-1 textarea{padding:10px 12px;border-radius:8px;border:1px solid #26365c;background:#0e1424;color:#eef2ff;font:400 .9rem/1.5 ui-sans-serif,system-ui,sans-serif;resize:vertical}
                .g4-stack-form-1 input:focus,.g4-stack-form-1 textarea:focus{outline:2px solid #ff6b1a;outline-offset:1px}
                .g4-stack-form-1 button{padding:12px;border:0;border-radius:8px;background:#ff6b1a;color:#0e1424;font:700 .88rem/1 ui-sans-serif,system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_stack_2",
            name = "Formulario Apilado · Alto contraste",
            category = LibraryCategory.FORMS.name,
            description = "Campos a ancho completo con etiquetas y acción final. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-stack-form-2"><label>Nombre<input placeholder="Tu nombre"></label><label>Correo<input type="email" placeholder="tu@correo.com"></label><label>Mensaje<textarea rows="3" placeholder="Cuéntanos"></textarea></label><button type="button">Enviar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-stack-form-2{display:flex;flex-direction:column;gap:12px;max-width:360px;padding:20px;background:#000000;border:2px solid #ffffff;border-radius:4px}
                .g4-stack-form-2 label{display:flex;flex-direction:column;gap:6px;font:600 .66rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase;color:#d4d4d4}
                .g4-stack-form-2 input,.g4-stack-form-2 textarea{padding:10px 12px;border-radius:2px;border:2px solid #ffffff;background:#000000;color:#ffffff;font:400 .9rem/1.5 ui-sans-serif,system-ui,sans-serif;resize:vertical}
                .g4-stack-form-2 input:focus,.g4-stack-form-2 textarea:focus{outline:2px solid #ffd400;outline-offset:1px}
                .g4-stack-form-2 button{padding:12px;border:0;border-radius:2px;background:#ffd400;color:#000000;font:700 .88rem/1 ui-sans-serif,system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_stack_3",
            name = "Formulario Apilado · Gradiente",
            category = LibraryCategory.FORMS.name,
            description = "Campos a ancho completo con etiquetas y acción final. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-stack-form-3"><label>Nombre<input placeholder="Tu nombre"></label><label>Correo<input type="email" placeholder="tu@correo.com"></label><label>Mensaje<textarea rows="3" placeholder="Cuéntanos"></textarea></label><button type="button">Enviar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-stack-form-3{display:flex;flex-direction:column;gap:12px;max-width:360px;padding:20px;background:rgba(255,255,255,.14);border:1px solid rgba(255,255,255,.34);border-radius:20px}
                .g4-stack-form-3 label{display:flex;flex-direction:column;gap:6px;font:600 .66rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase;color:#e0e7ff}
                .g4-stack-form-3 input,.g4-stack-form-3 textarea{padding:10px 12px;border-radius:12px;border:1px solid rgba(255,255,255,.34);background:linear-gradient(150deg,#2b1055,#7597de);color:#ffffff;font:400 .9rem/1.5 ui-sans-serif,system-ui,sans-serif;resize:vertical}
                .g4-stack-form-3 input:focus,.g4-stack-form-3 textarea:focus{outline:2px solid #ffffff;outline-offset:1px}
                .g4-stack-form-3 button{padding:12px;border:0;border-radius:12px;background:#ffffff;color:#2b1055;font:700 .88rem/1 ui-sans-serif,system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_stack_4",
            name = "Formulario Apilado · Suizo",
            category = LibraryCategory.FORMS.name,
            description = "Campos a ancho completo con etiquetas y acción final. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-stack-form-4"><label>Nombre<input placeholder="Tu nombre"></label><label>Correo<input type="email" placeholder="tu@correo.com"></label><label>Mensaje<textarea rows="3" placeholder="Cuéntanos"></textarea></label><button type="button">Enviar</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-stack-form-4{display:flex;flex-direction:column;gap:12px;max-width:360px;padding:20px;background:#ffffff;border:1px solid #dcdcd8;border-radius:0px}
                .g4-stack-form-4 label{display:flex;flex-direction:column;gap:6px;font:600 .66rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase;color:#767676}
                .g4-stack-form-4 input,.g4-stack-form-4 textarea{padding:10px 12px;border-radius:0px;border:1px solid #dcdcd8;background:#f7f7f5;color:#0a0a0a;font:400 .9rem/1.5 'Helvetica Neue',Helvetica,Arial,sans-serif;resize:vertical}
                .g4-stack-form-4 input:focus,.g4-stack-form-4 textarea:focus{outline:2px solid #e11d48;outline-offset:1px}
                .g4-stack-form-4 button{padding:12px;border:0;border-radius:0px;background:#e11d48;color:#ffffff;font:700 .88rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_stepper_0",
            name = "Formulario por Pasos · Clay",
            category = LibraryCategory.FORMS.name,
            description = "Indicador de progreso, pregunta actual y navegación atrás/seguir. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-stepper-form-0"><ol><li class="done">1</li><li class="now">2</li><li>3</li></ol><p class="q">¿Cómo se llama tu proyecto?</p><input placeholder="mi-forja"><div class="row"><button class="ghost" type="button">Atrás</button><button type="button">Seguir</button></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-stepper-form-0{max-width:340px;padding:20px;background:#ffffff;border:1px solid #e6d9cf;border-radius:26px}
                .g4-stepper-form-0 ol{display:flex;gap:7px;margin:0 0 16px;padding:0;list-style:none}
                .g4-stepper-form-0 li{display:grid;place-items:center;width:26px;height:26px;border-radius:50%;border:1px solid #e6d9cf;color:#8a7365;font:700 .7rem/1 ui-monospace,Menlo,monospace}
                .g4-stepper-form-0 li.done{background:#e07a5f;color:#ffffff;border-color:#e07a5f}
                .g4-stepper-form-0 li.now{border-color:#e07a5f;color:#e07a5f}
                .g4-stepper-form-0 .q{margin:0 0 10px;font:600 .95rem/1.4 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#3d2c22}
                .g4-stepper-form-0 input{width:100%;box-sizing:border-box;margin-bottom:15px;padding:10px 12px;border-radius:16px;border:1px solid #e6d9cf;background:#f6f1ec;color:#3d2c22;font:400 .9rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif}
                .g4-stepper-form-0 .row{display:flex;gap:8px}
                .g4-stepper-form-0 button{flex:1;padding:10px;border:0;border-radius:16px;background:#e07a5f;color:#ffffff;font:700 .8rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;cursor:pointer}
                .g4-stepper-form-0 button.ghost{background:transparent;color:#3d2c22;border:1px solid #e6d9cf}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_stepper_1",
            name = "Formulario por Pasos · Cyber",
            category = LibraryCategory.FORMS.name,
            description = "Indicador de progreso, pregunta actual y navegación atrás/seguir. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-stepper-form-1"><ol><li class="done">1</li><li class="now">2</li><li>3</li></ol><p class="q">¿Cómo se llama tu proyecto?</p><input placeholder="mi-forja"><div class="row"><button class="ghost" type="button">Atrás</button><button type="button">Seguir</button></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-stepper-form-1{max-width:340px;padding:20px;background:#0b1020;border:1px solid #1b2b4a;border-radius:6px}
                .g4-stepper-form-1 ol{display:flex;gap:7px;margin:0 0 16px;padding:0;list-style:none}
                .g4-stepper-form-1 li{display:grid;place-items:center;width:26px;height:26px;border-radius:50%;border:1px solid #1b2b4a;color:#7c8db5;font:700 .7rem/1 ui-monospace,Menlo,monospace}
                .g4-stepper-form-1 li.done{background:#00e5ff;color:#05070f;border-color:#00e5ff}
                .g4-stepper-form-1 li.now{border-color:#00e5ff;color:#00e5ff}
                .g4-stepper-form-1 .q{margin:0 0 10px;font:600 .95rem/1.4 ui-monospace,SFMono-Regular,Menlo,monospace;color:#e6f1ff}
                .g4-stepper-form-1 input{width:100%;box-sizing:border-box;margin-bottom:15px;padding:10px 12px;border-radius:3px;border:1px solid #1b2b4a;background:#05070f;color:#e6f1ff;font:400 .9rem/1 ui-monospace,SFMono-Regular,Menlo,monospace}
                .g4-stepper-form-1 .row{display:flex;gap:8px}
                .g4-stepper-form-1 button{flex:1;padding:10px;border:0;border-radius:3px;background:#00e5ff;color:#05070f;font:700 .8rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;cursor:pointer}
                .g4-stepper-form-1 button.ghost{background:transparent;color:#e6f1ff;border:1px solid #1b2b4a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_stepper_2",
            name = "Formulario por Pasos · Papel",
            category = LibraryCategory.FORMS.name,
            description = "Indicador de progreso, pregunta actual y navegación atrás/seguir. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-stepper-form-2"><ol><li class="done">1</li><li class="now">2</li><li>3</li></ol><p class="q">¿Cómo se llama tu proyecto?</p><input placeholder="mi-forja"><div class="row"><button class="ghost" type="button">Atrás</button><button type="button">Seguir</button></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-stepper-form-2{max-width:340px;padding:20px;background:#fffdf7;border:1px solid #ded7c5;border-radius:3px}
                .g4-stepper-form-2 ol{display:flex;gap:7px;margin:0 0 16px;padding:0;list-style:none}
                .g4-stepper-form-2 li{display:grid;place-items:center;width:26px;height:26px;border-radius:50%;border:1px solid #ded7c5;color:#86837a;font:700 .7rem/1 ui-monospace,Menlo,monospace}
                .g4-stepper-form-2 li.done{background:#a8452a;color:#fdfbf4;border-color:#a8452a}
                .g4-stepper-form-2 li.now{border-color:#a8452a;color:#a8452a}
                .g4-stepper-form-2 .q{margin:0 0 10px;font:600 .95rem/1.4 Georgia,'Times New Roman',serif;color:#2b2a26}
                .g4-stepper-form-2 input{width:100%;box-sizing:border-box;margin-bottom:15px;padding:10px 12px;border-radius:2px;border:1px solid #ded7c5;background:#fdfbf4;color:#2b2a26;font:400 .9rem/1 Georgia,'Times New Roman',serif}
                .g4-stepper-form-2 .row{display:flex;gap:8px}
                .g4-stepper-form-2 button{flex:1;padding:10px;border:0;border-radius:2px;background:#a8452a;color:#fdfbf4;font:700 .8rem/1 Georgia,'Times New Roman',serif;cursor:pointer}
                .g4-stepper-form-2 button.ghost{background:transparent;color:#2b2a26;border:1px solid #ded7c5}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_stepper_3",
            name = "Formulario por Pasos · Nórdico",
            category = LibraryCategory.FORMS.name,
            description = "Indicador de progreso, pregunta actual y navegación atrás/seguir. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-stepper-form-3"><ol><li class="done">1</li><li class="now">2</li><li>3</li></ol><p class="q">¿Cómo se llama tu proyecto?</p><input placeholder="mi-forja"><div class="row"><button class="ghost" type="button">Atrás</button><button type="button">Seguir</button></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-stepper-form-3{max-width:340px;padding:20px;background:#ffffff;border:1px solid #d3dee6;border-radius:12px}
                .g4-stepper-form-3 ol{display:flex;gap:7px;margin:0 0 16px;padding:0;list-style:none}
                .g4-stepper-form-3 li{display:grid;place-items:center;width:26px;height:26px;border-radius:50%;border:1px solid #d3dee6;color:#6b7f8c;font:700 .7rem/1 ui-monospace,Menlo,monospace}
                .g4-stepper-form-3 li.done{background:#2563eb;color:#ffffff;border-color:#2563eb}
                .g4-stepper-form-3 li.now{border-color:#2563eb;color:#2563eb}
                .g4-stepper-form-3 .q{margin:0 0 10px;font:600 .95rem/1.4 system-ui,'Segoe UI',sans-serif;color:#1d2a33}
                .g4-stepper-form-3 input{width:100%;box-sizing:border-box;margin-bottom:15px;padding:10px 12px;border-radius:8px;border:1px solid #d3dee6;background:#eef2f5;color:#1d2a33;font:400 .9rem/1 system-ui,'Segoe UI',sans-serif}
                .g4-stepper-form-3 .row{display:flex;gap:8px}
                .g4-stepper-form-3 button{flex:1;padding:10px;border:0;border-radius:8px;background:#2563eb;color:#ffffff;font:700 .8rem/1 system-ui,'Segoe UI',sans-serif;cursor:pointer}
                .g4-stepper-form-3 button.ghost{background:transparent;color:#1d2a33;border:1px solid #d3dee6}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_stepper_4",
            name = "Formulario por Pasos · Pixel",
            category = LibraryCategory.FORMS.name,
            description = "Indicador de progreso, pregunta actual y navegación atrás/seguir. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-stepper-form-4"><ol><li class="done">1</li><li class="now">2</li><li>3</li></ol><p class="q">¿Cómo se llama tu proyecto?</p><input placeholder="mi-forja"><div class="row"><button class="ghost" type="button">Atrás</button><button type="button">Seguir</button></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-stepper-form-4{max-width:340px;padding:20px;background:#20243a;border:3px solid #7cf47c;border-radius:0px}
                .g4-stepper-form-4 ol{display:flex;gap:7px;margin:0 0 16px;padding:0;list-style:none}
                .g4-stepper-form-4 li{display:grid;place-items:center;width:26px;height:26px;border-radius:50%;border:3px solid #7cf47c;color:#9aa0bd;font:700 .7rem/1 ui-monospace,'Courier New',monospace}
                .g4-stepper-form-4 li.done{background:#7cf47c;color:#171a2b;border-color:#7cf47c}
                .g4-stepper-form-4 li.now{border-color:#7cf47c;color:#7cf47c}
                .g4-stepper-form-4 .q{margin:0 0 10px;font:600 .95rem/1.4 ui-monospace,'Courier New',monospace;color:#f2f2f7}
                .g4-stepper-form-4 input{width:100%;box-sizing:border-box;margin-bottom:15px;padding:10px 12px;border-radius:0px;border:3px solid #7cf47c;background:#171a2b;color:#f2f2f7;font:400 .9rem/1 ui-monospace,'Courier New',monospace}
                .g4-stepper-form-4 .row{display:flex;gap:8px}
                .g4-stepper-form-4 button{flex:1;padding:10px;border:0;border-radius:0px;background:#7cf47c;color:#171a2b;font:700 .8rem/1 ui-monospace,'Courier New',monospace;cursor:pointer}
                .g4-stepper-form-4 button.ghost{background:transparent;color:#f2f2f7;border:3px solid #7cf47c}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_choices_0",
            name = "Encuesta de Opciones · Botánico",
            category = LibraryCategory.FORMS.name,
            description = "Pregunta con opciones seleccionables tipo radio. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-choices-form-0"><p>¿Qué te frena más?</p><label><input type="radio" name="r" checked><span>Falta de tiempo</span></label><label><input type="radio" name="r"><span>Herramientas</span></label><label><input type="radio" name="r"><span>Claridad</span></label></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-choices-form-0{max-width:340px;padding:18px;background:#ffffff;border:1px solid #d5e2cc;border-radius:18px}
                .g4-choices-form-0 p{margin:0 0 12px;font:600 .9rem/1.35 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#22331f}
                .g4-choices-form-0 label{display:block;margin-bottom:7px;cursor:pointer}
                .g4-choices-form-0 input{position:absolute;opacity:0}
                .g4-choices-form-0 span{display:block;padding:10px 12px;border:1px solid #d5e2cc;border-radius:12px;font:500 .84rem/1.3 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#22331f}
                .g4-choices-form-0 input:checked+span{background:#4f7a3a;color:#ffffff;border-color:#4f7a3a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_choices_1",
            name = "Encuesta de Opciones · Lujo",
            category = LibraryCategory.FORMS.name,
            description = "Pregunta con opciones seleccionables tipo radio. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-choices-form-1"><p>¿Qué te frena más?</p><label><input type="radio" name="r" checked><span>Falta de tiempo</span></label><label><input type="radio" name="r"><span>Herramientas</span></label><label><input type="radio" name="r"><span>Claridad</span></label></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-choices-form-1{max-width:340px;padding:18px;background:#1c1917;border:1px solid #3a332b;border-radius:2px}
                .g4-choices-form-1 p{margin:0 0 12px;font:600 .9rem/1.35 Georgia,'Times New Roman',serif;color:#f5efe6}
                .g4-choices-form-1 label{display:block;margin-bottom:7px;cursor:pointer}
                .g4-choices-form-1 input{position:absolute;opacity:0}
                .g4-choices-form-1 span{display:block;padding:10px 12px;border:1px solid #3a332b;border-radius:2px;font:500 .84rem/1.3 Georgia,'Times New Roman',serif;color:#f5efe6}
                .g4-choices-form-1 input:checked+span{background:#c9a227;color:#12100e;border-color:#c9a227}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_choices_2",
            name = "Encuesta de Opciones · Monocromo",
            category = LibraryCategory.FORMS.name,
            description = "Pregunta con opciones seleccionables tipo radio. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-choices-form-2"><p>¿Qué te frena más?</p><label><input type="radio" name="r" checked><span>Falta de tiempo</span></label><label><input type="radio" name="r"><span>Herramientas</span></label><label><input type="radio" name="r"><span>Claridad</span></label></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-choices-form-2{max-width:340px;padding:18px;background:#f4f4f5;border:1px solid #d4d4d8;border-radius:10px}
                .g4-choices-form-2 p{margin:0 0 12px;font:600 .9rem/1.35 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113}
                .g4-choices-form-2 label{display:block;margin-bottom:7px;cursor:pointer}
                .g4-choices-form-2 input{position:absolute;opacity:0}
                .g4-choices-form-2 span{display:block;padding:10px 12px;border:1px solid #d4d4d8;border-radius:6px;font:500 .84rem/1.3 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113}
                .g4-choices-form-2 input:checked+span{background:#111113;color:#ffffff;border-color:#111113}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_choices_3",
            name = "Encuesta de Opciones · Duotono",
            category = LibraryCategory.FORMS.name,
            description = "Pregunta con opciones seleccionables tipo radio. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-choices-form-3"><p>¿Qué te frena más?</p><label><input type="radio" name="r" checked><span>Falta de tiempo</span></label><label><input type="radio" name="r"><span>Herramientas</span></label><label><input type="radio" name="r"><span>Claridad</span></label></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-choices-form-3{max-width:340px;padding:18px;background:#16203a;border:1px solid #26365c;border-radius:14px}
                .g4-choices-form-3 p{margin:0 0 12px;font:600 .9rem/1.35 ui-sans-serif,system-ui,sans-serif;color:#eef2ff}
                .g4-choices-form-3 label{display:block;margin-bottom:7px;cursor:pointer}
                .g4-choices-form-3 input{position:absolute;opacity:0}
                .g4-choices-form-3 span{display:block;padding:10px 12px;border:1px solid #26365c;border-radius:8px;font:500 .84rem/1.3 ui-sans-serif,system-ui,sans-serif;color:#eef2ff}
                .g4-choices-form-3 input:checked+span{background:#ff6b1a;color:#0e1424;border-color:#ff6b1a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_choices_4",
            name = "Encuesta de Opciones · Alto contraste",
            category = LibraryCategory.FORMS.name,
            description = "Pregunta con opciones seleccionables tipo radio. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-choices-form-4"><p>¿Qué te frena más?</p><label><input type="radio" name="r" checked><span>Falta de tiempo</span></label><label><input type="radio" name="r"><span>Herramientas</span></label><label><input type="radio" name="r"><span>Claridad</span></label></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-choices-form-4{max-width:340px;padding:18px;background:#000000;border:2px solid #ffffff;border-radius:4px}
                .g4-choices-form-4 p{margin:0 0 12px;font:600 .9rem/1.35 ui-sans-serif,system-ui,sans-serif;color:#ffffff}
                .g4-choices-form-4 label{display:block;margin-bottom:7px;cursor:pointer}
                .g4-choices-form-4 input{position:absolute;opacity:0}
                .g4-choices-form-4 span{display:block;padding:10px 12px;border:2px solid #ffffff;border-radius:2px;font:500 .84rem/1.3 ui-sans-serif,system-ui,sans-serif;color:#ffffff}
                .g4-choices-form-4 input:checked+span{background:#ffd400;color:#000000;border-color:#ffd400}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_inline_0",
            name = "Suscripción en Línea · Gradiente",
            category = LibraryCategory.FORMS.name,
            description = "Campo y botón en la misma línea con aviso legal. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-inline-form-0"><h3>Una carta cada viernes</h3><div class="line"><input type="email" placeholder="tu@correo.com"><button type="button">Suscribirme</button></div><small>Sin ruido. Baja cuando quieras.</small></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-inline-form-0{max-width:440px;padding:20px;background:rgba(255,255,255,.14);border:1px solid rgba(255,255,255,.34);border-radius:20px}
                .g4-inline-form-0 h3{margin:0 0 14px;font:700 1.1rem/1.3 ui-sans-serif,system-ui,sans-serif;color:#ffffff;letter-spacing:0}
                .g4-inline-form-0 .line{display:flex;gap:0;flex-wrap:wrap}
                .g4-inline-form-0 input{flex:1;min-width:150px;padding:11px 12px;border:1px solid rgba(255,255,255,.34);border-radius:12px 0 0 12px;background:linear-gradient(150deg,#2b1055,#7597de);color:#ffffff;font:400 .88rem/1 ui-sans-serif,system-ui,sans-serif}
                .g4-inline-form-0 button{padding:11px 16px;border:0;border-radius:0 12px 12px 0;background:#ffffff;color:#2b1055;font:700 .8rem/1 ui-sans-serif,system-ui,sans-serif;cursor:pointer}
                .g4-inline-form-0 small{display:block;margin-top:10px;font:400 .7rem/1 ui-sans-serif,system-ui,sans-serif;color:#e0e7ff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_inline_1",
            name = "Suscripción en Línea · Suizo",
            category = LibraryCategory.FORMS.name,
            description = "Campo y botón en la misma línea con aviso legal. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-inline-form-1"><h3>Una carta cada viernes</h3><div class="line"><input type="email" placeholder="tu@correo.com"><button type="button">Suscribirme</button></div><small>Sin ruido. Baja cuando quieras.</small></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-inline-form-1{max-width:440px;padding:20px;background:#ffffff;border:1px solid #dcdcd8;border-radius:0px}
                .g4-inline-form-1 h3{margin:0 0 14px;font:700 1.1rem/1.3 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#0a0a0a;letter-spacing:-.01em}
                .g4-inline-form-1 .line{display:flex;gap:0;flex-wrap:wrap}
                .g4-inline-form-1 input{flex:1;min-width:150px;padding:11px 12px;border:1px solid #dcdcd8;border-radius:0px 0 0 0px;background:#f7f7f5;color:#0a0a0a;font:400 .88rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif}
                .g4-inline-form-1 button{padding:11px 16px;border:0;border-radius:0 0px 0px 0;background:#e11d48;color:#ffffff;font:700 .8rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;cursor:pointer}
                .g4-inline-form-1 small{display:block;margin-top:10px;font:400 .7rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#767676}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_inline_2",
            name = "Suscripción en Línea · Clay",
            category = LibraryCategory.FORMS.name,
            description = "Campo y botón en la misma línea con aviso legal. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-inline-form-2"><h3>Una carta cada viernes</h3><div class="line"><input type="email" placeholder="tu@correo.com"><button type="button">Suscribirme</button></div><small>Sin ruido. Baja cuando quieras.</small></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-inline-form-2{max-width:440px;padding:20px;background:#ffffff;border:1px solid #e6d9cf;border-radius:26px}
                .g4-inline-form-2 h3{margin:0 0 14px;font:700 1.1rem/1.3 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#3d2c22;letter-spacing:0}
                .g4-inline-form-2 .line{display:flex;gap:0;flex-wrap:wrap}
                .g4-inline-form-2 input{flex:1;min-width:150px;padding:11px 12px;border:1px solid #e6d9cf;border-radius:16px 0 0 16px;background:#f6f1ec;color:#3d2c22;font:400 .88rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif}
                .g4-inline-form-2 button{padding:11px 16px;border:0;border-radius:0 16px 16px 0;background:#e07a5f;color:#ffffff;font:700 .8rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;cursor:pointer}
                .g4-inline-form-2 small{display:block;margin-top:10px;font:400 .7rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#8a7365}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_inline_3",
            name = "Suscripción en Línea · Cyber",
            category = LibraryCategory.FORMS.name,
            description = "Campo y botón en la misma línea con aviso legal. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-inline-form-3"><h3>Una carta cada viernes</h3><div class="line"><input type="email" placeholder="tu@correo.com"><button type="button">Suscribirme</button></div><small>Sin ruido. Baja cuando quieras.</small></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-inline-form-3{max-width:440px;padding:20px;background:#0b1020;border:1px solid #1b2b4a;border-radius:6px}
                .g4-inline-form-3 h3{margin:0 0 14px;font:700 1.1rem/1.3 ui-monospace,SFMono-Regular,Menlo,monospace;color:#e6f1ff;letter-spacing:.06em}
                .g4-inline-form-3 .line{display:flex;gap:0;flex-wrap:wrap}
                .g4-inline-form-3 input{flex:1;min-width:150px;padding:11px 12px;border:1px solid #1b2b4a;border-radius:3px 0 0 3px;background:#05070f;color:#e6f1ff;font:400 .88rem/1 ui-monospace,SFMono-Regular,Menlo,monospace}
                .g4-inline-form-3 button{padding:11px 16px;border:0;border-radius:0 3px 3px 0;background:#00e5ff;color:#05070f;font:700 .8rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;cursor:pointer}
                .g4-inline-form-3 small{display:block;margin-top:10px;font:400 .7rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;color:#7c8db5}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_inline_4",
            name = "Suscripción en Línea · Papel",
            category = LibraryCategory.FORMS.name,
            description = "Campo y botón en la misma línea con aviso legal. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-inline-form-4"><h3>Una carta cada viernes</h3><div class="line"><input type="email" placeholder="tu@correo.com"><button type="button">Suscribirme</button></div><small>Sin ruido. Baja cuando quieras.</small></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-inline-form-4{max-width:440px;padding:20px;background:#fffdf7;border:1px solid #ded7c5;border-radius:3px}
                .g4-inline-form-4 h3{margin:0 0 14px;font:700 1.1rem/1.3 Georgia,'Times New Roman',serif;color:#2b2a26;letter-spacing:0}
                .g4-inline-form-4 .line{display:flex;gap:0;flex-wrap:wrap}
                .g4-inline-form-4 input{flex:1;min-width:150px;padding:11px 12px;border:1px solid #ded7c5;border-radius:2px 0 0 2px;background:#fdfbf4;color:#2b2a26;font:400 .88rem/1 Georgia,'Times New Roman',serif}
                .g4-inline-form-4 button{padding:11px 16px;border:0;border-radius:0 2px 2px 0;background:#a8452a;color:#fdfbf4;font:700 .8rem/1 Georgia,'Times New Roman',serif;cursor:pointer}
                .g4-inline-form-4 small{display:block;margin-top:10px;font:400 .7rem/1 Georgia,'Times New Roman',serif;color:#86837a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_grid_0",
            name = "Formulario en Dos Columnas · Nórdico",
            category = LibraryCategory.FORMS.name,
            description = "Pares de campos cortos y uno largo, con nota de privacidad. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-grid-form-0"><div class="two"><label>Nombre<input placeholder="Ana"></label><label>Apellido<input placeholder="Ruiz"></label></div><label>Empresa<input placeholder="Kernel SL"></label><label>¿Qué necesitas?<textarea rows="3" placeholder="Describe el proyecto"></textarea></label><button type="button">Enviar solicitud</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-grid-form-0{display:flex;flex-direction:column;gap:11px;max-width:420px;padding:20px;background:#ffffff;border:1px solid #d3dee6;border-radius:12px}
                .g4-grid-form-0 .two{display:grid;grid-template-columns:1fr 1fr;gap:9px}
                .g4-grid-form-0 label{display:flex;flex-direction:column;gap:5px;font:600 .62rem/1 ui-monospace,Menlo,monospace;letter-spacing:.12em;text-transform:uppercase;color:#6b7f8c}
                .g4-grid-form-0 input,.g4-grid-form-0 textarea{padding:9px 11px;border-radius:8px;border:1px solid #d3dee6;background:#eef2f5;color:#1d2a33;font:400 .88rem/1.5 system-ui,'Segoe UI',sans-serif;resize:vertical}
                .g4-grid-form-0 button{padding:11px;border:0;border-radius:8px;background:#2563eb;color:#ffffff;font:700 .86rem/1 system-ui,'Segoe UI',sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_grid_1",
            name = "Formulario en Dos Columnas · Pixel",
            category = LibraryCategory.FORMS.name,
            description = "Pares de campos cortos y uno largo, con nota de privacidad. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-grid-form-1"><div class="two"><label>Nombre<input placeholder="Ana"></label><label>Apellido<input placeholder="Ruiz"></label></div><label>Empresa<input placeholder="Kernel SL"></label><label>¿Qué necesitas?<textarea rows="3" placeholder="Describe el proyecto"></textarea></label><button type="button">Enviar solicitud</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-grid-form-1{display:flex;flex-direction:column;gap:11px;max-width:420px;padding:20px;background:#20243a;border:3px solid #7cf47c;border-radius:0px}
                .g4-grid-form-1 .two{display:grid;grid-template-columns:1fr 1fr;gap:9px}
                .g4-grid-form-1 label{display:flex;flex-direction:column;gap:5px;font:600 .62rem/1 ui-monospace,'Courier New',monospace;letter-spacing:.12em;text-transform:uppercase;color:#9aa0bd}
                .g4-grid-form-1 input,.g4-grid-form-1 textarea{padding:9px 11px;border-radius:0px;border:3px solid #7cf47c;background:#171a2b;color:#f2f2f7;font:400 .88rem/1.5 ui-monospace,'Courier New',monospace;resize:vertical}
                .g4-grid-form-1 button{padding:11px;border:0;border-radius:0px;background:#7cf47c;color:#171a2b;font:700 .86rem/1 ui-monospace,'Courier New',monospace;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_grid_2",
            name = "Formulario en Dos Columnas · Botánico",
            category = LibraryCategory.FORMS.name,
            description = "Pares de campos cortos y uno largo, con nota de privacidad. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-grid-form-2"><div class="two"><label>Nombre<input placeholder="Ana"></label><label>Apellido<input placeholder="Ruiz"></label></div><label>Empresa<input placeholder="Kernel SL"></label><label>¿Qué necesitas?<textarea rows="3" placeholder="Describe el proyecto"></textarea></label><button type="button">Enviar solicitud</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-grid-form-2{display:flex;flex-direction:column;gap:11px;max-width:420px;padding:20px;background:#ffffff;border:1px solid #d5e2cc;border-radius:18px}
                .g4-grid-form-2 .two{display:grid;grid-template-columns:1fr 1fr;gap:9px}
                .g4-grid-form-2 label{display:flex;flex-direction:column;gap:5px;font:600 .62rem/1 ui-monospace,Menlo,monospace;letter-spacing:.12em;text-transform:uppercase;color:#697d64}
                .g4-grid-form-2 input,.g4-grid-form-2 textarea{padding:9px 11px;border-radius:12px;border:1px solid #d5e2cc;background:#f2f6ef;color:#22331f;font:400 .88rem/1.5 ui-rounded,'Segoe UI',system-ui,sans-serif;resize:vertical}
                .g4-grid-form-2 button{padding:11px;border:0;border-radius:12px;background:#4f7a3a;color:#ffffff;font:700 .86rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_grid_3",
            name = "Formulario en Dos Columnas · Lujo",
            category = LibraryCategory.FORMS.name,
            description = "Pares de campos cortos y uno largo, con nota de privacidad. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-grid-form-3"><div class="two"><label>Nombre<input placeholder="Ana"></label><label>Apellido<input placeholder="Ruiz"></label></div><label>Empresa<input placeholder="Kernel SL"></label><label>¿Qué necesitas?<textarea rows="3" placeholder="Describe el proyecto"></textarea></label><button type="button">Enviar solicitud</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-grid-form-3{display:flex;flex-direction:column;gap:11px;max-width:420px;padding:20px;background:#1c1917;border:1px solid #3a332b;border-radius:2px}
                .g4-grid-form-3 .two{display:grid;grid-template-columns:1fr 1fr;gap:9px}
                .g4-grid-form-3 label{display:flex;flex-direction:column;gap:5px;font:600 .62rem/1 ui-monospace,Menlo,monospace;letter-spacing:.12em;text-transform:uppercase;color:#a99e8f}
                .g4-grid-form-3 input,.g4-grid-form-3 textarea{padding:9px 11px;border-radius:2px;border:1px solid #3a332b;background:#12100e;color:#f5efe6;font:400 .88rem/1.5 Georgia,'Times New Roman',serif;resize:vertical}
                .g4-grid-form-3 button{padding:11px;border:0;border-radius:2px;background:#c9a227;color:#12100e;font:700 .86rem/1 Georgia,'Times New Roman',serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_form_grid_4",
            name = "Formulario en Dos Columnas · Monocromo",
            category = LibraryCategory.FORMS.name,
            description = "Pares de campos cortos y uno largo, con nota de privacidad. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <form class="g4-grid-form-4"><div class="two"><label>Nombre<input placeholder="Ana"></label><label>Apellido<input placeholder="Ruiz"></label></div><label>Empresa<input placeholder="Kernel SL"></label><label>¿Qué necesitas?<textarea rows="3" placeholder="Describe el proyecto"></textarea></label><button type="button">Enviar solicitud</button></form>
            """.trimIndent(),
            cssSnippet = """
                .g4-grid-form-4{display:flex;flex-direction:column;gap:11px;max-width:420px;padding:20px;background:#f4f4f5;border:1px solid #d4d4d8;border-radius:10px}
                .g4-grid-form-4 .two{display:grid;grid-template-columns:1fr 1fr;gap:9px}
                .g4-grid-form-4 label{display:flex;flex-direction:column;gap:5px;font:600 .62rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;letter-spacing:.12em;text-transform:uppercase;color:#6b7280}
                .g4-grid-form-4 input,.g4-grid-form-4 textarea{padding:9px 11px;border-radius:6px;border:1px solid #d4d4d8;background:#ffffff;color:#111113;font:400 .88rem/1.5 ui-sans-serif,system-ui,-apple-system,sans-serif;resize:vertical}
                .g4-grid-form-4 button{padding:11px;border:0;border-radius:6px;background:#111113;color:#ffffff;font:700 .86rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val layoutDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g4_layout_grid2_0",
            name = "Rejilla de Dos Columnas · Monocromo",
            category = LibraryCategory.LAYOUT.name,
            description = "Cuatro celdas iguales separadas por espacio constante. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-grid2-layout-0"><div><b>01</b>Idea</div><div><b>02</b>Diseño</div><div><b>03</b>Código</div><div><b>04</b>Publicación</div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-grid2-layout-0{display:grid;grid-template-columns:1fr 1fr;gap:9px;padding:14px;background:#ffffff;border-radius:10px}
                .g4-grid2-layout-0 div{padding:16px 14px;background:#f4f4f5;border:1px solid #d4d4d8;border-radius:6px;font:600 .9rem/1.3 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113}
                .g4-grid2-layout-0 b{display:block;margin-bottom:6px;font:700 .66rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;letter-spacing:.12em;color:#111113}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_grid2_1",
            name = "Rejilla de Dos Columnas · Duotono",
            category = LibraryCategory.LAYOUT.name,
            description = "Cuatro celdas iguales separadas por espacio constante. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-grid2-layout-1"><div><b>01</b>Idea</div><div><b>02</b>Diseño</div><div><b>03</b>Código</div><div><b>04</b>Publicación</div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-grid2-layout-1{display:grid;grid-template-columns:1fr 1fr;gap:9px;padding:14px;background:#0e1424;border-radius:14px}
                .g4-grid2-layout-1 div{padding:16px 14px;background:#16203a;border:1px solid #26365c;border-radius:8px;font:600 .9rem/1.3 ui-sans-serif,system-ui,sans-serif;color:#eef2ff}
                .g4-grid2-layout-1 b{display:block;margin-bottom:6px;font:700 .66rem/1 ui-monospace,Menlo,monospace;letter-spacing:.12em;color:#ff6b1a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_grid2_2",
            name = "Rejilla de Dos Columnas · Alto contraste",
            category = LibraryCategory.LAYOUT.name,
            description = "Cuatro celdas iguales separadas por espacio constante. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-grid2-layout-2"><div><b>01</b>Idea</div><div><b>02</b>Diseño</div><div><b>03</b>Código</div><div><b>04</b>Publicación</div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-grid2-layout-2{display:grid;grid-template-columns:1fr 1fr;gap:9px;padding:14px;background:#000000;border-radius:4px}
                .g4-grid2-layout-2 div{padding:16px 14px;background:#000000;border:2px solid #ffffff;border-radius:2px;font:600 .9rem/1.3 ui-sans-serif,system-ui,sans-serif;color:#ffffff}
                .g4-grid2-layout-2 b{display:block;margin-bottom:6px;font:700 .66rem/1 ui-monospace,Menlo,monospace;letter-spacing:.12em;color:#ffd400}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_grid2_3",
            name = "Rejilla de Dos Columnas · Gradiente",
            category = LibraryCategory.LAYOUT.name,
            description = "Cuatro celdas iguales separadas por espacio constante. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-grid2-layout-3"><div><b>01</b>Idea</div><div><b>02</b>Diseño</div><div><b>03</b>Código</div><div><b>04</b>Publicación</div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-grid2-layout-3{display:grid;grid-template-columns:1fr 1fr;gap:9px;padding:14px;background:linear-gradient(150deg,#2b1055,#7597de);border-radius:20px}
                .g4-grid2-layout-3 div{padding:16px 14px;background:rgba(255,255,255,.14);border:1px solid rgba(255,255,255,.34);border-radius:12px;font:600 .9rem/1.3 ui-sans-serif,system-ui,sans-serif;color:#ffffff}
                .g4-grid2-layout-3 b{display:block;margin-bottom:6px;font:700 .66rem/1 ui-monospace,Menlo,monospace;letter-spacing:.12em;color:#ffffff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_grid2_4",
            name = "Rejilla de Dos Columnas · Suizo",
            category = LibraryCategory.LAYOUT.name,
            description = "Cuatro celdas iguales separadas por espacio constante. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-grid2-layout-4"><div><b>01</b>Idea</div><div><b>02</b>Diseño</div><div><b>03</b>Código</div><div><b>04</b>Publicación</div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-grid2-layout-4{display:grid;grid-template-columns:1fr 1fr;gap:9px;padding:14px;background:#f7f7f5;border-radius:0px}
                .g4-grid2-layout-4 div{padding:16px 14px;background:#ffffff;border:1px solid #dcdcd8;border-radius:0px;font:600 .9rem/1.3 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#0a0a0a}
                .g4-grid2-layout-4 b{display:block;margin-bottom:6px;font:700 .66rem/1 ui-monospace,Menlo,monospace;letter-spacing:.12em;color:#e11d48}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_bento_0",
            name = "Bento Asimétrico · Clay",
            category = LibraryCategory.LAYOUT.name,
            description = "Celdas de distinto peso: una grande, dos medianas y una ancha. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-bento-layout-0"><div class="big">Sistema<small>completo</small></div><div>Tokens</div><div>Agentes</div><div class="wide">600 diseños listos</div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-bento-layout-0{display:grid;grid-template-columns:1fr 1fr;gap:9px;padding:14px;background:#f6f1ec;border-radius:26px}
                .g4-bento-layout-0 div{padding:15px;background:#ffffff;border:1px solid #e6d9cf;border-radius:16px;font:700 .85rem/1.3 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#3d2c22}
                .g4-bento-layout-0 .big{grid-row:span 2;display:flex;flex-direction:column;justify-content:flex-end;font-size:1.15rem;background:#e07a5f;color:#ffffff}
                .g4-bento-layout-0 .big small{display:block;margin-top:4px;font:400 .72rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;opacity:.8}
                .g4-bento-layout-0 .wide{grid-column:span 2;background:#efe6de}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_bento_1",
            name = "Bento Asimétrico · Cyber",
            category = LibraryCategory.LAYOUT.name,
            description = "Celdas de distinto peso: una grande, dos medianas y una ancha. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-bento-layout-1"><div class="big">Sistema<small>completo</small></div><div>Tokens</div><div>Agentes</div><div class="wide">600 diseños listos</div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-bento-layout-1{display:grid;grid-template-columns:1fr 1fr;gap:9px;padding:14px;background:#05070f;border-radius:6px}
                .g4-bento-layout-1 div{padding:15px;background:#0b1020;border:1px solid #1b2b4a;border-radius:3px;font:700 .85rem/1.3 ui-monospace,SFMono-Regular,Menlo,monospace;color:#e6f1ff}
                .g4-bento-layout-1 .big{grid-row:span 2;display:flex;flex-direction:column;justify-content:flex-end;font-size:1.15rem;background:#00e5ff;color:#05070f}
                .g4-bento-layout-1 .big small{display:block;margin-top:4px;font:400 .72rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;opacity:.8}
                .g4-bento-layout-1 .wide{grid-column:span 2;background:#111a30}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_bento_2",
            name = "Bento Asimétrico · Papel",
            category = LibraryCategory.LAYOUT.name,
            description = "Celdas de distinto peso: una grande, dos medianas y una ancha. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-bento-layout-2"><div class="big">Sistema<small>completo</small></div><div>Tokens</div><div>Agentes</div><div class="wide">600 diseños listos</div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-bento-layout-2{display:grid;grid-template-columns:1fr 1fr;gap:9px;padding:14px;background:#fdfbf4;border-radius:3px}
                .g4-bento-layout-2 div{padding:15px;background:#fffdf7;border:1px solid #ded7c5;border-radius:2px;font:700 .85rem/1.3 Georgia,'Times New Roman',serif;color:#2b2a26}
                .g4-bento-layout-2 .big{grid-row:span 2;display:flex;flex-direction:column;justify-content:flex-end;font-size:1.15rem;background:#a8452a;color:#fdfbf4}
                .g4-bento-layout-2 .big small{display:block;margin-top:4px;font:400 .72rem/1 Georgia,'Times New Roman',serif;opacity:.8}
                .g4-bento-layout-2 .wide{grid-column:span 2;background:#f4efe2}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_bento_3",
            name = "Bento Asimétrico · Nórdico",
            category = LibraryCategory.LAYOUT.name,
            description = "Celdas de distinto peso: una grande, dos medianas y una ancha. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-bento-layout-3"><div class="big">Sistema<small>completo</small></div><div>Tokens</div><div>Agentes</div><div class="wide">600 diseños listos</div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-bento-layout-3{display:grid;grid-template-columns:1fr 1fr;gap:9px;padding:14px;background:#eef2f5;border-radius:12px}
                .g4-bento-layout-3 div{padding:15px;background:#ffffff;border:1px solid #d3dee6;border-radius:8px;font:700 .85rem/1.3 system-ui,'Segoe UI',sans-serif;color:#1d2a33}
                .g4-bento-layout-3 .big{grid-row:span 2;display:flex;flex-direction:column;justify-content:flex-end;font-size:1.15rem;background:#2563eb;color:#ffffff}
                .g4-bento-layout-3 .big small{display:block;margin-top:4px;font:400 .72rem/1 system-ui,'Segoe UI',sans-serif;opacity:.8}
                .g4-bento-layout-3 .wide{grid-column:span 2;background:#e2e9ef}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_bento_4",
            name = "Bento Asimétrico · Pixel",
            category = LibraryCategory.LAYOUT.name,
            description = "Celdas de distinto peso: una grande, dos medianas y una ancha. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-bento-layout-4"><div class="big">Sistema<small>completo</small></div><div>Tokens</div><div>Agentes</div><div class="wide">600 diseños listos</div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-bento-layout-4{display:grid;grid-template-columns:1fr 1fr;gap:9px;padding:14px;background:#171a2b;border-radius:0px}
                .g4-bento-layout-4 div{padding:15px;background:#20243a;border:3px solid #7cf47c;border-radius:0px;font:700 .85rem/1.3 ui-monospace,'Courier New',monospace;color:#f2f2f7}
                .g4-bento-layout-4 .big{grid-row:span 2;display:flex;flex-direction:column;justify-content:flex-end;font-size:1.15rem;background:#7cf47c;color:#171a2b}
                .g4-bento-layout-4 .big small{display:block;margin-top:4px;font:400 .72rem/1 ui-monospace,'Courier New',monospace;opacity:.8}
                .g4-bento-layout-4 .wide{grid-column:span 2;background:#282d47}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_masonry_0",
            name = "Mosaico en Columnas · Botánico",
            category = LibraryCategory.LAYOUT.name,
            description = "Dos columnas de bloques con alturas distintas. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-masonry-layout-0"><div style="height:88px">Notas</div><div style="height:124px">Ideas</div><div style="height:66px">Tareas</div><div style="height:104px">Enlaces</div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-masonry-layout-0{columns:2;column-gap:9px;padding:14px;background:#f2f6ef;border-radius:18px}
                .g4-masonry-layout-0 div{break-inside:avoid;margin-bottom:9px;padding:14px;background:#ffffff;border:1px solid #d5e2cc;border-radius:18px;font:600 .82rem/1.3 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#22331f}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_masonry_1",
            name = "Mosaico en Columnas · Lujo",
            category = LibraryCategory.LAYOUT.name,
            description = "Dos columnas de bloques con alturas distintas. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-masonry-layout-1"><div style="height:88px">Notas</div><div style="height:124px">Ideas</div><div style="height:66px">Tareas</div><div style="height:104px">Enlaces</div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-masonry-layout-1{columns:2;column-gap:9px;padding:14px;background:#12100e;border-radius:2px}
                .g4-masonry-layout-1 div{break-inside:avoid;margin-bottom:9px;padding:14px;background:#1c1917;border:1px solid #3a332b;border-radius:2px;font:600 .82rem/1.3 Georgia,'Times New Roman',serif;color:#f5efe6}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_masonry_2",
            name = "Mosaico en Columnas · Monocromo",
            category = LibraryCategory.LAYOUT.name,
            description = "Dos columnas de bloques con alturas distintas. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-masonry-layout-2"><div style="height:88px">Notas</div><div style="height:124px">Ideas</div><div style="height:66px">Tareas</div><div style="height:104px">Enlaces</div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-masonry-layout-2{columns:2;column-gap:9px;padding:14px;background:#ffffff;border-radius:10px}
                .g4-masonry-layout-2 div{break-inside:avoid;margin-bottom:9px;padding:14px;background:#f4f4f5;border:1px solid #d4d4d8;border-radius:10px;font:600 .82rem/1.3 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_masonry_3",
            name = "Mosaico en Columnas · Duotono",
            category = LibraryCategory.LAYOUT.name,
            description = "Dos columnas de bloques con alturas distintas. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-masonry-layout-3"><div style="height:88px">Notas</div><div style="height:124px">Ideas</div><div style="height:66px">Tareas</div><div style="height:104px">Enlaces</div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-masonry-layout-3{columns:2;column-gap:9px;padding:14px;background:#0e1424;border-radius:14px}
                .g4-masonry-layout-3 div{break-inside:avoid;margin-bottom:9px;padding:14px;background:#16203a;border:1px solid #26365c;border-radius:14px;font:600 .82rem/1.3 ui-sans-serif,system-ui,sans-serif;color:#eef2ff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_masonry_4",
            name = "Mosaico en Columnas · Alto contraste",
            category = LibraryCategory.LAYOUT.name,
            description = "Dos columnas de bloques con alturas distintas. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-masonry-layout-4"><div style="height:88px">Notas</div><div style="height:124px">Ideas</div><div style="height:66px">Tareas</div><div style="height:104px">Enlaces</div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-masonry-layout-4{columns:2;column-gap:9px;padding:14px;background:#000000;border-radius:4px}
                .g4-masonry-layout-4 div{break-inside:avoid;margin-bottom:9px;padding:14px;background:#000000;border:2px solid #ffffff;border-radius:4px;font:600 .82rem/1.3 ui-sans-serif,system-ui,sans-serif;color:#ffffff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_split_0",
            name = "Bloque Partido · Gradiente",
            category = LibraryCategory.LAYOUT.name,
            description = "Contenido a la izquierda y resumen destacado a la derecha. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-split-layout-0"><div class="main"><h3>Propuesta</h3><p>Una estructura en dos tiempos para leer sin esfuerzo.</p></div><aside><b>3</b><small>bloques</small></aside></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-split-layout-0{display:grid;grid-template-columns:1fr;gap:10px;padding:14px;background:linear-gradient(150deg,#2b1055,#7597de);border-radius:20px;border:1px solid rgba(255,255,255,.34)}
                .g4-split-layout-0 .main h3{margin:0 0 8px;font:700 1.15rem/1.25 ui-sans-serif,system-ui,sans-serif;color:#ffffff}
                .g4-split-layout-0 .main p{margin:0;font:400 .86rem/1.6 ui-sans-serif,system-ui,sans-serif;color:#e0e7ff}
                .g4-split-layout-0 aside{display:grid;place-items:center;padding:16px;background:#ffffff;color:#2b1055;border-radius:12px;text-align:center}
                .g4-split-layout-0 aside b{font:800 1.8rem/1 ui-sans-serif,system-ui,sans-serif}
                .g4-split-layout-0 aside small{font:600 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_split_1",
            name = "Bloque Partido · Suizo",
            category = LibraryCategory.LAYOUT.name,
            description = "Contenido a la izquierda y resumen destacado a la derecha. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-split-layout-1"><div class="main"><h3>Propuesta</h3><p>Una estructura en dos tiempos para leer sin esfuerzo.</p></div><aside><b>3</b><small>bloques</small></aside></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-split-layout-1{display:grid;grid-template-columns:1fr;gap:10px;padding:14px;background:#f7f7f5;border-radius:0px;border:1px solid #dcdcd8}
                .g4-split-layout-1 .main h3{margin:0 0 8px;font:700 1.15rem/1.25 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#0a0a0a}
                .g4-split-layout-1 .main p{margin:0;font:400 .86rem/1.6 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#767676}
                .g4-split-layout-1 aside{display:grid;place-items:center;padding:16px;background:#e11d48;color:#ffffff;border-radius:0px;text-align:center}
                .g4-split-layout-1 aside b{font:800 1.8rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif}
                .g4-split-layout-1 aside small{font:600 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_split_2",
            name = "Bloque Partido · Clay",
            category = LibraryCategory.LAYOUT.name,
            description = "Contenido a la izquierda y resumen destacado a la derecha. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-split-layout-2"><div class="main"><h3>Propuesta</h3><p>Una estructura en dos tiempos para leer sin esfuerzo.</p></div><aside><b>3</b><small>bloques</small></aside></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-split-layout-2{display:grid;grid-template-columns:1fr;gap:10px;padding:14px;background:#f6f1ec;border-radius:26px;border:1px solid #e6d9cf}
                .g4-split-layout-2 .main h3{margin:0 0 8px;font:700 1.15rem/1.25 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#3d2c22}
                .g4-split-layout-2 .main p{margin:0;font:400 .86rem/1.6 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#8a7365}
                .g4-split-layout-2 aside{display:grid;place-items:center;padding:16px;background:#e07a5f;color:#ffffff;border-radius:16px;text-align:center}
                .g4-split-layout-2 aside b{font:800 1.8rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif}
                .g4-split-layout-2 aside small{font:600 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_split_3",
            name = "Bloque Partido · Cyber",
            category = LibraryCategory.LAYOUT.name,
            description = "Contenido a la izquierda y resumen destacado a la derecha. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-split-layout-3"><div class="main"><h3>Propuesta</h3><p>Una estructura en dos tiempos para leer sin esfuerzo.</p></div><aside><b>3</b><small>bloques</small></aside></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-split-layout-3{display:grid;grid-template-columns:1fr;gap:10px;padding:14px;background:#05070f;border-radius:6px;border:1px solid #1b2b4a}
                .g4-split-layout-3 .main h3{margin:0 0 8px;font:700 1.15rem/1.25 ui-monospace,SFMono-Regular,Menlo,monospace;color:#e6f1ff}
                .g4-split-layout-3 .main p{margin:0;font:400 .86rem/1.6 ui-monospace,SFMono-Regular,Menlo,monospace;color:#7c8db5}
                .g4-split-layout-3 aside{display:grid;place-items:center;padding:16px;background:#00e5ff;color:#05070f;border-radius:3px;text-align:center}
                .g4-split-layout-3 aside b{font:800 1.8rem/1 ui-monospace,SFMono-Regular,Menlo,monospace}
                .g4-split-layout-3 aside small{font:600 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_split_4",
            name = "Bloque Partido · Papel",
            category = LibraryCategory.LAYOUT.name,
            description = "Contenido a la izquierda y resumen destacado a la derecha. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-split-layout-4"><div class="main"><h3>Propuesta</h3><p>Una estructura en dos tiempos para leer sin esfuerzo.</p></div><aside><b>3</b><small>bloques</small></aside></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-split-layout-4{display:grid;grid-template-columns:1fr;gap:10px;padding:14px;background:#fdfbf4;border-radius:3px;border:1px solid #ded7c5}
                .g4-split-layout-4 .main h3{margin:0 0 8px;font:700 1.15rem/1.25 Georgia,'Times New Roman',serif;color:#2b2a26}
                .g4-split-layout-4 .main p{margin:0;font:400 .86rem/1.6 Georgia,'Times New Roman',serif;color:#86837a}
                .g4-split-layout-4 aside{display:grid;place-items:center;padding:16px;background:#a8452a;color:#fdfbf4;border-radius:2px;text-align:center}
                .g4-split-layout-4 aside b{font:800 1.8rem/1 Georgia,'Times New Roman',serif}
                .g4-split-layout-4 aside small{font:600 .64rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_rows_0",
            name = "Lista de Filas · Nórdico",
            category = LibraryCategory.LAYOUT.name,
            description = "Filas apiladas con etiqueta, valor y separador. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-rows-layout-0"><div><b>Dominio</b><span>forja.app</span></div><div><b>Región</b><span>eu-west</span></div><div><b>Estado</b><span class="ok">Activo</span></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-rows-layout-0{background:#ffffff;border:1px solid #d3dee6;border-radius:12px;overflow:hidden;max-width:380px}
                .g4-rows-layout-0 div{display:flex;align-items:center;justify-content:space-between;padding:13px 15px;border-bottom:1px solid #d3dee6}
                .g4-rows-layout-0 div:last-child{border-bottom:0}
                .g4-rows-layout-0 b{font:600 .74rem/1 ui-monospace,Menlo,monospace;letter-spacing:.1em;text-transform:uppercase;color:#6b7f8c}
                .g4-rows-layout-0 span{font:600 .84rem/1.3 system-ui,'Segoe UI',sans-serif;color:#1d2a33}
                .g4-rows-layout-0 .ok{color:#16a34a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_rows_1",
            name = "Lista de Filas · Pixel",
            category = LibraryCategory.LAYOUT.name,
            description = "Filas apiladas con etiqueta, valor y separador. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-rows-layout-1"><div><b>Dominio</b><span>forja.app</span></div><div><b>Región</b><span>eu-west</span></div><div><b>Estado</b><span class="ok">Activo</span></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-rows-layout-1{background:#20243a;border:3px solid #7cf47c;border-radius:0px;overflow:hidden;max-width:380px}
                .g4-rows-layout-1 div{display:flex;align-items:center;justify-content:space-between;padding:13px 15px;border-bottom:3px solid #7cf47c}
                .g4-rows-layout-1 div:last-child{border-bottom:0}
                .g4-rows-layout-1 b{font:600 .74rem/1 ui-monospace,'Courier New',monospace;letter-spacing:.1em;text-transform:uppercase;color:#9aa0bd}
                .g4-rows-layout-1 span{font:600 .84rem/1.3 ui-monospace,'Courier New',monospace;color:#f2f2f7}
                .g4-rows-layout-1 .ok{color:#16a34a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_rows_2",
            name = "Lista de Filas · Botánico",
            category = LibraryCategory.LAYOUT.name,
            description = "Filas apiladas con etiqueta, valor y separador. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-rows-layout-2"><div><b>Dominio</b><span>forja.app</span></div><div><b>Región</b><span>eu-west</span></div><div><b>Estado</b><span class="ok">Activo</span></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-rows-layout-2{background:#ffffff;border:1px solid #d5e2cc;border-radius:18px;overflow:hidden;max-width:380px}
                .g4-rows-layout-2 div{display:flex;align-items:center;justify-content:space-between;padding:13px 15px;border-bottom:1px solid #d5e2cc}
                .g4-rows-layout-2 div:last-child{border-bottom:0}
                .g4-rows-layout-2 b{font:600 .74rem/1 ui-monospace,Menlo,monospace;letter-spacing:.1em;text-transform:uppercase;color:#697d64}
                .g4-rows-layout-2 span{font:600 .84rem/1.3 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#22331f}
                .g4-rows-layout-2 .ok{color:#16a34a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_rows_3",
            name = "Lista de Filas · Lujo",
            category = LibraryCategory.LAYOUT.name,
            description = "Filas apiladas con etiqueta, valor y separador. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-rows-layout-3"><div><b>Dominio</b><span>forja.app</span></div><div><b>Región</b><span>eu-west</span></div><div><b>Estado</b><span class="ok">Activo</span></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-rows-layout-3{background:#1c1917;border:1px solid #3a332b;border-radius:2px;overflow:hidden;max-width:380px}
                .g4-rows-layout-3 div{display:flex;align-items:center;justify-content:space-between;padding:13px 15px;border-bottom:1px solid #3a332b}
                .g4-rows-layout-3 div:last-child{border-bottom:0}
                .g4-rows-layout-3 b{font:600 .74rem/1 ui-monospace,Menlo,monospace;letter-spacing:.1em;text-transform:uppercase;color:#a99e8f}
                .g4-rows-layout-3 span{font:600 .84rem/1.3 Georgia,'Times New Roman',serif;color:#f5efe6}
                .g4-rows-layout-3 .ok{color:#16a34a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_layout_rows_4",
            name = "Lista de Filas · Monocromo",
            category = LibraryCategory.LAYOUT.name,
            description = "Filas apiladas con etiqueta, valor y separador. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-rows-layout-4"><div><b>Dominio</b><span>forja.app</span></div><div><b>Región</b><span>eu-west</span></div><div><b>Estado</b><span class="ok">Activo</span></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-rows-layout-4{background:#f4f4f5;border:1px solid #d4d4d8;border-radius:10px;overflow:hidden;max-width:380px}
                .g4-rows-layout-4 div{display:flex;align-items:center;justify-content:space-between;padding:13px 15px;border-bottom:1px solid #d4d4d8}
                .g4-rows-layout-4 div:last-child{border-bottom:0}
                .g4-rows-layout-4 b{font:600 .74rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;letter-spacing:.1em;text-transform:uppercase;color:#6b7280}
                .g4-rows-layout-4 span{font:600 .84rem/1.3 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113}
                .g4-rows-layout-4 .ok{color:#16a34a}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val dashboardDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g4_dash_kpis_0",
            name = "Fila de KPIs · Monocromo",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tres métricas en columnas con etiqueta y delta. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-kpis-dash-0"><div><small>Sesiones</small><b>12.4k</b><i class="up">+8%</i></div><div><small>Conversión</small><b>3,2%</b><i class="up">+0,4</i></div><div><small>Rebote</small><b>41%</b><i class="down">-3%</i></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-kpis-dash-0{display:grid;grid-template-columns:repeat(3,1fr);gap:8px;padding:12px;background:#ffffff;border-radius:10px}
                .g4-kpis-dash-0 div{padding:13px 11px;background:#f4f4f5;border:1px solid #d4d4d8;border-radius:6px}
                .g4-kpis-dash-0 small{display:block;font:600 .58rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase;color:#6b7280}
                .g4-kpis-dash-0 b{display:block;margin:7px 0 5px;font:800 1.05rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113}
                .g4-kpis-dash-0 i{font:600 .64rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;font-style:normal}
                .g4-kpis-dash-0 .up{color:#16a34a}.g4-kpis-dash-0 .down{color:#dc2626}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_kpis_1",
            name = "Fila de KPIs · Duotono",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tres métricas en columnas con etiqueta y delta. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-kpis-dash-1"><div><small>Sesiones</small><b>12.4k</b><i class="up">+8%</i></div><div><small>Conversión</small><b>3,2%</b><i class="up">+0,4</i></div><div><small>Rebote</small><b>41%</b><i class="down">-3%</i></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-kpis-dash-1{display:grid;grid-template-columns:repeat(3,1fr);gap:8px;padding:12px;background:#0e1424;border-radius:14px}
                .g4-kpis-dash-1 div{padding:13px 11px;background:#16203a;border:1px solid #26365c;border-radius:8px}
                .g4-kpis-dash-1 small{display:block;font:600 .58rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase;color:#8fa3c8}
                .g4-kpis-dash-1 b{display:block;margin:7px 0 5px;font:800 1.05rem/1 ui-sans-serif,system-ui,sans-serif;color:#eef2ff}
                .g4-kpis-dash-1 i{font:600 .64rem/1 ui-monospace,Menlo,monospace;font-style:normal}
                .g4-kpis-dash-1 .up{color:#16a34a}.g4-kpis-dash-1 .down{color:#dc2626}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_kpis_2",
            name = "Fila de KPIs · Alto contraste",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tres métricas en columnas con etiqueta y delta. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-kpis-dash-2"><div><small>Sesiones</small><b>12.4k</b><i class="up">+8%</i></div><div><small>Conversión</small><b>3,2%</b><i class="up">+0,4</i></div><div><small>Rebote</small><b>41%</b><i class="down">-3%</i></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-kpis-dash-2{display:grid;grid-template-columns:repeat(3,1fr);gap:8px;padding:12px;background:#000000;border-radius:4px}
                .g4-kpis-dash-2 div{padding:13px 11px;background:#000000;border:2px solid #ffffff;border-radius:2px}
                .g4-kpis-dash-2 small{display:block;font:600 .58rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase;color:#d4d4d4}
                .g4-kpis-dash-2 b{display:block;margin:7px 0 5px;font:800 1.05rem/1 ui-sans-serif,system-ui,sans-serif;color:#ffffff}
                .g4-kpis-dash-2 i{font:600 .64rem/1 ui-monospace,Menlo,monospace;font-style:normal}
                .g4-kpis-dash-2 .up{color:#16a34a}.g4-kpis-dash-2 .down{color:#dc2626}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_kpis_3",
            name = "Fila de KPIs · Gradiente",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tres métricas en columnas con etiqueta y delta. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-kpis-dash-3"><div><small>Sesiones</small><b>12.4k</b><i class="up">+8%</i></div><div><small>Conversión</small><b>3,2%</b><i class="up">+0,4</i></div><div><small>Rebote</small><b>41%</b><i class="down">-3%</i></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-kpis-dash-3{display:grid;grid-template-columns:repeat(3,1fr);gap:8px;padding:12px;background:linear-gradient(150deg,#2b1055,#7597de);border-radius:20px}
                .g4-kpis-dash-3 div{padding:13px 11px;background:rgba(255,255,255,.14);border:1px solid rgba(255,255,255,.34);border-radius:12px}
                .g4-kpis-dash-3 small{display:block;font:600 .58rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase;color:#e0e7ff}
                .g4-kpis-dash-3 b{display:block;margin:7px 0 5px;font:800 1.05rem/1 ui-sans-serif,system-ui,sans-serif;color:#ffffff}
                .g4-kpis-dash-3 i{font:600 .64rem/1 ui-monospace,Menlo,monospace;font-style:normal}
                .g4-kpis-dash-3 .up{color:#16a34a}.g4-kpis-dash-3 .down{color:#dc2626}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_kpis_4",
            name = "Fila de KPIs · Suizo",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tres métricas en columnas con etiqueta y delta. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-kpis-dash-4"><div><small>Sesiones</small><b>12.4k</b><i class="up">+8%</i></div><div><small>Conversión</small><b>3,2%</b><i class="up">+0,4</i></div><div><small>Rebote</small><b>41%</b><i class="down">-3%</i></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-kpis-dash-4{display:grid;grid-template-columns:repeat(3,1fr);gap:8px;padding:12px;background:#f7f7f5;border-radius:0px}
                .g4-kpis-dash-4 div{padding:13px 11px;background:#ffffff;border:1px solid #dcdcd8;border-radius:0px}
                .g4-kpis-dash-4 small{display:block;font:600 .58rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase;color:#767676}
                .g4-kpis-dash-4 b{display:block;margin:7px 0 5px;font:800 1.05rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#0a0a0a}
                .g4-kpis-dash-4 i{font:600 .64rem/1 ui-monospace,Menlo,monospace;font-style:normal}
                .g4-kpis-dash-4 .up{color:#16a34a}.g4-kpis-dash-4 .down{color:#dc2626}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_chart_0",
            name = "Gráfico de Área · Clay",
            category = LibraryCategory.DASHBOARD.name,
            description = "Serie temporal en SVG con degradado y eje de días. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-chart-dash-0"><header><small>Visitas</small><b>1.284</b></header><svg viewBox="0 0 200 64" preserveAspectRatio="none"><defs><linearGradient id="ga" x1="0" y1="0" x2="0" y2="1"><stop offset="0%" stop-color="#e07a5f" stop-opacity=".45"/><stop offset="100%" stop-color="#e07a5f" stop-opacity="0"/></linearGradient></defs><path d="M0 52 L25 40 L50 46 L75 26 L100 31 L125 17 L150 23 L175 9 L200 13 L200 64 L0 64 Z" fill="url(#ga)"/><path d="M0 52 L25 40 L50 46 L75 26 L100 31 L125 17 L150 23 L175 9 L200 13" fill="none" stroke="#e07a5f" stroke-width="2"/></svg><footer><span>L</span><span>M</span><span>X</span><span>J</span><span>V</span></footer></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-chart-dash-0{padding:15px;background:#ffffff;border:1px solid #e6d9cf;border-radius:26px;max-width:340px}
                .g4-chart-dash-0 header{display:flex;align-items:baseline;justify-content:space-between;margin-bottom:9px}
                .g4-chart-dash-0 small{font:600 .6rem/1 ui-monospace,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#8a7365}
                .g4-chart-dash-0 b{font:800 1.15rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#3d2c22}
                .g4-chart-dash-0 svg{display:block;width:100%;height:64px}
                .g4-chart-dash-0 footer{display:flex;justify-content:space-between;margin-top:8px;font:600 .58rem/1 ui-monospace,Menlo,monospace;color:#8a7365}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_chart_1",
            name = "Gráfico de Área · Cyber",
            category = LibraryCategory.DASHBOARD.name,
            description = "Serie temporal en SVG con degradado y eje de días. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-chart-dash-1"><header><small>Visitas</small><b>1.284</b></header><svg viewBox="0 0 200 64" preserveAspectRatio="none"><defs><linearGradient id="ga" x1="0" y1="0" x2="0" y2="1"><stop offset="0%" stop-color="#00e5ff" stop-opacity=".45"/><stop offset="100%" stop-color="#00e5ff" stop-opacity="0"/></linearGradient></defs><path d="M0 52 L25 40 L50 46 L75 26 L100 31 L125 17 L150 23 L175 9 L200 13 L200 64 L0 64 Z" fill="url(#ga)"/><path d="M0 52 L25 40 L50 46 L75 26 L100 31 L125 17 L150 23 L175 9 L200 13" fill="none" stroke="#00e5ff" stroke-width="2"/></svg><footer><span>L</span><span>M</span><span>X</span><span>J</span><span>V</span></footer></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-chart-dash-1{padding:15px;background:#0b1020;border:1px solid #1b2b4a;border-radius:6px;max-width:340px}
                .g4-chart-dash-1 header{display:flex;align-items:baseline;justify-content:space-between;margin-bottom:9px}
                .g4-chart-dash-1 small{font:600 .6rem/1 ui-monospace,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#7c8db5}
                .g4-chart-dash-1 b{font:800 1.15rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;color:#e6f1ff}
                .g4-chart-dash-1 svg{display:block;width:100%;height:64px}
                .g4-chart-dash-1 footer{display:flex;justify-content:space-between;margin-top:8px;font:600 .58rem/1 ui-monospace,Menlo,monospace;color:#7c8db5}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_chart_2",
            name = "Gráfico de Área · Papel",
            category = LibraryCategory.DASHBOARD.name,
            description = "Serie temporal en SVG con degradado y eje de días. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-chart-dash-2"><header><small>Visitas</small><b>1.284</b></header><svg viewBox="0 0 200 64" preserveAspectRatio="none"><defs><linearGradient id="ga" x1="0" y1="0" x2="0" y2="1"><stop offset="0%" stop-color="#a8452a" stop-opacity=".45"/><stop offset="100%" stop-color="#a8452a" stop-opacity="0"/></linearGradient></defs><path d="M0 52 L25 40 L50 46 L75 26 L100 31 L125 17 L150 23 L175 9 L200 13 L200 64 L0 64 Z" fill="url(#ga)"/><path d="M0 52 L25 40 L50 46 L75 26 L100 31 L125 17 L150 23 L175 9 L200 13" fill="none" stroke="#a8452a" stroke-width="2"/></svg><footer><span>L</span><span>M</span><span>X</span><span>J</span><span>V</span></footer></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-chart-dash-2{padding:15px;background:#fffdf7;border:1px solid #ded7c5;border-radius:3px;max-width:340px}
                .g4-chart-dash-2 header{display:flex;align-items:baseline;justify-content:space-between;margin-bottom:9px}
                .g4-chart-dash-2 small{font:600 .6rem/1 ui-monospace,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#86837a}
                .g4-chart-dash-2 b{font:800 1.15rem/1 Georgia,'Times New Roman',serif;color:#2b2a26}
                .g4-chart-dash-2 svg{display:block;width:100%;height:64px}
                .g4-chart-dash-2 footer{display:flex;justify-content:space-between;margin-top:8px;font:600 .58rem/1 ui-monospace,Menlo,monospace;color:#86837a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_chart_3",
            name = "Gráfico de Área · Nórdico",
            category = LibraryCategory.DASHBOARD.name,
            description = "Serie temporal en SVG con degradado y eje de días. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-chart-dash-3"><header><small>Visitas</small><b>1.284</b></header><svg viewBox="0 0 200 64" preserveAspectRatio="none"><defs><linearGradient id="ga" x1="0" y1="0" x2="0" y2="1"><stop offset="0%" stop-color="#2563eb" stop-opacity=".45"/><stop offset="100%" stop-color="#2563eb" stop-opacity="0"/></linearGradient></defs><path d="M0 52 L25 40 L50 46 L75 26 L100 31 L125 17 L150 23 L175 9 L200 13 L200 64 L0 64 Z" fill="url(#ga)"/><path d="M0 52 L25 40 L50 46 L75 26 L100 31 L125 17 L150 23 L175 9 L200 13" fill="none" stroke="#2563eb" stroke-width="2"/></svg><footer><span>L</span><span>M</span><span>X</span><span>J</span><span>V</span></footer></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-chart-dash-3{padding:15px;background:#ffffff;border:1px solid #d3dee6;border-radius:12px;max-width:340px}
                .g4-chart-dash-3 header{display:flex;align-items:baseline;justify-content:space-between;margin-bottom:9px}
                .g4-chart-dash-3 small{font:600 .6rem/1 ui-monospace,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#6b7f8c}
                .g4-chart-dash-3 b{font:800 1.15rem/1 system-ui,'Segoe UI',sans-serif;color:#1d2a33}
                .g4-chart-dash-3 svg{display:block;width:100%;height:64px}
                .g4-chart-dash-3 footer{display:flex;justify-content:space-between;margin-top:8px;font:600 .58rem/1 ui-monospace,Menlo,monospace;color:#6b7f8c}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_chart_4",
            name = "Gráfico de Área · Pixel",
            category = LibraryCategory.DASHBOARD.name,
            description = "Serie temporal en SVG con degradado y eje de días. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-chart-dash-4"><header><small>Visitas</small><b>1.284</b></header><svg viewBox="0 0 200 64" preserveAspectRatio="none"><defs><linearGradient id="ga" x1="0" y1="0" x2="0" y2="1"><stop offset="0%" stop-color="#7cf47c" stop-opacity=".45"/><stop offset="100%" stop-color="#7cf47c" stop-opacity="0"/></linearGradient></defs><path d="M0 52 L25 40 L50 46 L75 26 L100 31 L125 17 L150 23 L175 9 L200 13 L200 64 L0 64 Z" fill="url(#ga)"/><path d="M0 52 L25 40 L50 46 L75 26 L100 31 L125 17 L150 23 L175 9 L200 13" fill="none" stroke="#7cf47c" stroke-width="2"/></svg><footer><span>L</span><span>M</span><span>X</span><span>J</span><span>V</span></footer></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-chart-dash-4{padding:15px;background:#20243a;border:3px solid #7cf47c;border-radius:0px;max-width:340px}
                .g4-chart-dash-4 header{display:flex;align-items:baseline;justify-content:space-between;margin-bottom:9px}
                .g4-chart-dash-4 small{font:600 .6rem/1 ui-monospace,'Courier New',monospace;letter-spacing:.16em;text-transform:uppercase;color:#9aa0bd}
                .g4-chart-dash-4 b{font:800 1.15rem/1 ui-monospace,'Courier New',monospace;color:#f2f2f7}
                .g4-chart-dash-4 svg{display:block;width:100%;height:64px}
                .g4-chart-dash-4 footer{display:flex;justify-content:space-between;margin-top:8px;font:600 .58rem/1 ui-monospace,'Courier New',monospace;color:#9aa0bd}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_progress_0",
            name = "Barras de Progreso · Botánico",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tres objetivos con barra y porcentaje. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-progress-dash-0"><div><b>Onboarding</b><span>76%</span><i style="--w:76%"></i></div><div><b>Activación</b><span>54%</span><i style="--w:54%"></i></div><div><b>Retención</b><span>91%</span><i style="--w:91%"></i></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-progress-dash-0{display:flex;flex-direction:column;gap:11px;padding:16px;background:#ffffff;border:1px solid #d5e2cc;border-radius:18px;max-width:330px}
                .g4-progress-dash-0 div{display:grid;grid-template-columns:1fr auto;gap:4px 8px;align-items:center}
                .g4-progress-dash-0 b{font:600 .78rem/1.2 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#22331f}
                .g4-progress-dash-0 span{font:700 .72rem/1 ui-monospace,Menlo,monospace;color:#4f7a3a}
                .g4-progress-dash-0 i{grid-column:span 2;position:relative;display:block;height:7px;border-radius:99px;background:#e3ecdd;overflow:hidden}
                .g4-progress-dash-0 i::after{content:"";position:absolute;inset:0 auto 0 0;width:var(--w);background:#4f7a3a;border-radius:99px}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_progress_1",
            name = "Barras de Progreso · Lujo",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tres objetivos con barra y porcentaje. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-progress-dash-1"><div><b>Onboarding</b><span>76%</span><i style="--w:76%"></i></div><div><b>Activación</b><span>54%</span><i style="--w:54%"></i></div><div><b>Retención</b><span>91%</span><i style="--w:91%"></i></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-progress-dash-1{display:flex;flex-direction:column;gap:11px;padding:16px;background:#1c1917;border:1px solid #3a332b;border-radius:2px;max-width:330px}
                .g4-progress-dash-1 div{display:grid;grid-template-columns:1fr auto;gap:4px 8px;align-items:center}
                .g4-progress-dash-1 b{font:600 .78rem/1.2 Georgia,'Times New Roman',serif;color:#f5efe6}
                .g4-progress-dash-1 span{font:700 .72rem/1 ui-monospace,Menlo,monospace;color:#c9a227}
                .g4-progress-dash-1 i{grid-column:span 2;position:relative;display:block;height:7px;border-radius:99px;background:#26221e;overflow:hidden}
                .g4-progress-dash-1 i::after{content:"";position:absolute;inset:0 auto 0 0;width:var(--w);background:#c9a227;border-radius:99px}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_progress_2",
            name = "Barras de Progreso · Monocromo",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tres objetivos con barra y porcentaje. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-progress-dash-2"><div><b>Onboarding</b><span>76%</span><i style="--w:76%"></i></div><div><b>Activación</b><span>54%</span><i style="--w:54%"></i></div><div><b>Retención</b><span>91%</span><i style="--w:91%"></i></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-progress-dash-2{display:flex;flex-direction:column;gap:11px;padding:16px;background:#f4f4f5;border:1px solid #d4d4d8;border-radius:10px;max-width:330px}
                .g4-progress-dash-2 div{display:grid;grid-template-columns:1fr auto;gap:4px 8px;align-items:center}
                .g4-progress-dash-2 b{font:600 .78rem/1.2 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113}
                .g4-progress-dash-2 span{font:700 .72rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;color:#111113}
                .g4-progress-dash-2 i{grid-column:span 2;position:relative;display:block;height:7px;border-radius:99px;background:#e4e4e7;overflow:hidden}
                .g4-progress-dash-2 i::after{content:"";position:absolute;inset:0 auto 0 0;width:var(--w);background:#111113;border-radius:99px}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_progress_3",
            name = "Barras de Progreso · Duotono",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tres objetivos con barra y porcentaje. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-progress-dash-3"><div><b>Onboarding</b><span>76%</span><i style="--w:76%"></i></div><div><b>Activación</b><span>54%</span><i style="--w:54%"></i></div><div><b>Retención</b><span>91%</span><i style="--w:91%"></i></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-progress-dash-3{display:flex;flex-direction:column;gap:11px;padding:16px;background:#16203a;border:1px solid #26365c;border-radius:14px;max-width:330px}
                .g4-progress-dash-3 div{display:grid;grid-template-columns:1fr auto;gap:4px 8px;align-items:center}
                .g4-progress-dash-3 b{font:600 .78rem/1.2 ui-sans-serif,system-ui,sans-serif;color:#eef2ff}
                .g4-progress-dash-3 span{font:700 .72rem/1 ui-monospace,Menlo,monospace;color:#ff6b1a}
                .g4-progress-dash-3 i{grid-column:span 2;position:relative;display:block;height:7px;border-radius:99px;background:#1d2a49;overflow:hidden}
                .g4-progress-dash-3 i::after{content:"";position:absolute;inset:0 auto 0 0;width:var(--w);background:#ff6b1a;border-radius:99px}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_progress_4",
            name = "Barras de Progreso · Alto contraste",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tres objetivos con barra y porcentaje. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-progress-dash-4"><div><b>Onboarding</b><span>76%</span><i style="--w:76%"></i></div><div><b>Activación</b><span>54%</span><i style="--w:54%"></i></div><div><b>Retención</b><span>91%</span><i style="--w:91%"></i></div></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-progress-dash-4{display:flex;flex-direction:column;gap:11px;padding:16px;background:#000000;border:2px solid #ffffff;border-radius:4px;max-width:330px}
                .g4-progress-dash-4 div{display:grid;grid-template-columns:1fr auto;gap:4px 8px;align-items:center}
                .g4-progress-dash-4 b{font:600 .78rem/1.2 ui-sans-serif,system-ui,sans-serif;color:#ffffff}
                .g4-progress-dash-4 span{font:700 .72rem/1 ui-monospace,Menlo,monospace;color:#ffd400}
                .g4-progress-dash-4 i{grid-column:span 2;position:relative;display:block;height:7px;border-radius:99px;background:#111111;overflow:hidden}
                .g4-progress-dash-4 i::after{content:"";position:absolute;inset:0 auto 0 0;width:var(--w);background:#ffd400;border-radius:99px}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_table_0",
            name = "Tabla de Datos · Gradiente",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tabla compacta con cabecera en versalitas y cifras alineadas. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <table class="g4-table-dash-0"><thead><tr><th>Origen</th><th>Sesiones</th><th>Conv.</th></tr></thead><tbody><tr><td>Directo</td><td>4.120</td><td>3,8%</td></tr><tr><td>Buscadores</td><td>2.884</td><td>2,9%</td></tr><tr><td>Social</td><td>1.702</td><td>1,4%</td></tr></tbody></table>
            """.trimIndent(),
            cssSnippet = """
                .g4-table-dash-0{width:100%;border-collapse:collapse;background:rgba(255,255,255,.14);font-family:ui-sans-serif,system-ui,sans-serif;color:#ffffff;border-radius:20px;overflow:hidden}
                .g4-table-dash-0 th,.g4-table-dash-0 td{padding:10px 12px;text-align:left;border-bottom:1px solid rgba(255,255,255,.34);font-size:.82rem}
                .g4-table-dash-0 th{font:700 .6rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase;color:#e0e7ff;background:rgba(255,255,255,.22)}
                .g4-table-dash-0 td:not(:first-child),.g4-table-dash-0 th:not(:first-child){text-align:right}
                .g4-table-dash-0 tbody tr:last-child td{border-bottom:0}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_table_1",
            name = "Tabla de Datos · Suizo",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tabla compacta con cabecera en versalitas y cifras alineadas. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <table class="g4-table-dash-1"><thead><tr><th>Origen</th><th>Sesiones</th><th>Conv.</th></tr></thead><tbody><tr><td>Directo</td><td>4.120</td><td>3,8%</td></tr><tr><td>Buscadores</td><td>2.884</td><td>2,9%</td></tr><tr><td>Social</td><td>1.702</td><td>1,4%</td></tr></tbody></table>
            """.trimIndent(),
            cssSnippet = """
                .g4-table-dash-1{width:100%;border-collapse:collapse;background:#ffffff;font-family:'Helvetica Neue',Helvetica,Arial,sans-serif;color:#0a0a0a;border-radius:0px;overflow:hidden}
                .g4-table-dash-1 th,.g4-table-dash-1 td{padding:10px 12px;text-align:left;border-bottom:1px solid #dcdcd8;font-size:.82rem}
                .g4-table-dash-1 th{font:700 .6rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase;color:#767676;background:#efefec}
                .g4-table-dash-1 td:not(:first-child),.g4-table-dash-1 th:not(:first-child){text-align:right}
                .g4-table-dash-1 tbody tr:last-child td{border-bottom:0}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_table_2",
            name = "Tabla de Datos · Clay",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tabla compacta con cabecera en versalitas y cifras alineadas. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <table class="g4-table-dash-2"><thead><tr><th>Origen</th><th>Sesiones</th><th>Conv.</th></tr></thead><tbody><tr><td>Directo</td><td>4.120</td><td>3,8%</td></tr><tr><td>Buscadores</td><td>2.884</td><td>2,9%</td></tr><tr><td>Social</td><td>1.702</td><td>1,4%</td></tr></tbody></table>
            """.trimIndent(),
            cssSnippet = """
                .g4-table-dash-2{width:100%;border-collapse:collapse;background:#ffffff;font-family:ui-rounded,'Segoe UI',system-ui,sans-serif;color:#3d2c22;border-radius:26px;overflow:hidden}
                .g4-table-dash-2 th,.g4-table-dash-2 td{padding:10px 12px;text-align:left;border-bottom:1px solid #e6d9cf;font-size:.82rem}
                .g4-table-dash-2 th{font:700 .6rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase;color:#8a7365;background:#efe6de}
                .g4-table-dash-2 td:not(:first-child),.g4-table-dash-2 th:not(:first-child){text-align:right}
                .g4-table-dash-2 tbody tr:last-child td{border-bottom:0}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_table_3",
            name = "Tabla de Datos · Cyber",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tabla compacta con cabecera en versalitas y cifras alineadas. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <table class="g4-table-dash-3"><thead><tr><th>Origen</th><th>Sesiones</th><th>Conv.</th></tr></thead><tbody><tr><td>Directo</td><td>4.120</td><td>3,8%</td></tr><tr><td>Buscadores</td><td>2.884</td><td>2,9%</td></tr><tr><td>Social</td><td>1.702</td><td>1,4%</td></tr></tbody></table>
            """.trimIndent(),
            cssSnippet = """
                .g4-table-dash-3{width:100%;border-collapse:collapse;background:#0b1020;font-family:ui-monospace,SFMono-Regular,Menlo,monospace;color:#e6f1ff;border-radius:6px;overflow:hidden}
                .g4-table-dash-3 th,.g4-table-dash-3 td{padding:10px 12px;text-align:left;border-bottom:1px solid #1b2b4a;font-size:.82rem}
                .g4-table-dash-3 th{font:700 .6rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase;color:#7c8db5;background:#111a30}
                .g4-table-dash-3 td:not(:first-child),.g4-table-dash-3 th:not(:first-child){text-align:right}
                .g4-table-dash-3 tbody tr:last-child td{border-bottom:0}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_table_4",
            name = "Tabla de Datos · Papel",
            category = LibraryCategory.DASHBOARD.name,
            description = "Tabla compacta con cabecera en versalitas y cifras alineadas. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <table class="g4-table-dash-4"><thead><tr><th>Origen</th><th>Sesiones</th><th>Conv.</th></tr></thead><tbody><tr><td>Directo</td><td>4.120</td><td>3,8%</td></tr><tr><td>Buscadores</td><td>2.884</td><td>2,9%</td></tr><tr><td>Social</td><td>1.702</td><td>1,4%</td></tr></tbody></table>
            """.trimIndent(),
            cssSnippet = """
                .g4-table-dash-4{width:100%;border-collapse:collapse;background:#fffdf7;font-family:Georgia,'Times New Roman',serif;color:#2b2a26;border-radius:3px;overflow:hidden}
                .g4-table-dash-4 th,.g4-table-dash-4 td{padding:10px 12px;text-align:left;border-bottom:1px solid #ded7c5;font-size:.82rem}
                .g4-table-dash-4 th{font:700 .6rem/1 ui-monospace,Menlo,monospace;letter-spacing:.14em;text-transform:uppercase;color:#86837a;background:#f4efe2}
                .g4-table-dash-4 td:not(:first-child),.g4-table-dash-4 th:not(:first-child){text-align:right}
                .g4-table-dash-4 tbody tr:last-child td{border-bottom:0}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_feed_0",
            name = "Actividad Reciente · Nórdico",
            category = LibraryCategory.DASHBOARD.name,
            description = "Cronología con punto, autor, acción y hora. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-feed-dash-0"><header>Actividad</header><ul><li><i></i><p><b>Ana</b> publicó Martes de forja<time>hace 4 m</time></p></li><li><i></i><p><b>Iker</b> exportó un APK<time>hace 22 m</time></p></li><li><i></i><p><b>Nora</b> añadió 3 diseños<time>hace 1 h</time></p></li></ul></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-feed-dash-0{max-width:340px;padding:16px;background:#ffffff;border:1px solid #d3dee6;border-radius:12px}
                .g4-feed-dash-0 header{padding-bottom:11px;border-bottom:1px solid #d3dee6;font:700 .68rem/1 ui-monospace,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#6b7f8c}
                .g4-feed-dash-0 ul{margin:0;padding:0;list-style:none}
                .g4-feed-dash-0 li{display:flex;gap:9px;padding:11px 0;border-bottom:1px solid #d3dee6}
                .g4-feed-dash-0 li:last-child{border-bottom:0;padding-bottom:0}
                .g4-feed-dash-0 i{flex:0 0 7px;height:7px;margin-top:5px;border-radius:50%;background:#2563eb}
                .g4-feed-dash-0 p{margin:0;font:400 .8rem/1.45 system-ui,'Segoe UI',sans-serif;color:#6b7f8c}
                .g4-feed-dash-0 b{color:#1d2a33;font-weight:600}
                .g4-feed-dash-0 time{display:block;margin-top:3px;font:400 .66rem/1 ui-monospace,Menlo,monospace;color:#6b7f8c}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_feed_1",
            name = "Actividad Reciente · Pixel",
            category = LibraryCategory.DASHBOARD.name,
            description = "Cronología con punto, autor, acción y hora. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-feed-dash-1"><header>Actividad</header><ul><li><i></i><p><b>Ana</b> publicó Martes de forja<time>hace 4 m</time></p></li><li><i></i><p><b>Iker</b> exportó un APK<time>hace 22 m</time></p></li><li><i></i><p><b>Nora</b> añadió 3 diseños<time>hace 1 h</time></p></li></ul></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-feed-dash-1{max-width:340px;padding:16px;background:#20243a;border:3px solid #7cf47c;border-radius:0px}
                .g4-feed-dash-1 header{padding-bottom:11px;border-bottom:3px solid #7cf47c;font:700 .68rem/1 ui-monospace,'Courier New',monospace;letter-spacing:.16em;text-transform:uppercase;color:#9aa0bd}
                .g4-feed-dash-1 ul{margin:0;padding:0;list-style:none}
                .g4-feed-dash-1 li{display:flex;gap:9px;padding:11px 0;border-bottom:3px solid #7cf47c}
                .g4-feed-dash-1 li:last-child{border-bottom:0;padding-bottom:0}
                .g4-feed-dash-1 i{flex:0 0 7px;height:7px;margin-top:5px;border-radius:50%;background:#7cf47c}
                .g4-feed-dash-1 p{margin:0;font:400 .8rem/1.45 ui-monospace,'Courier New',monospace;color:#9aa0bd}
                .g4-feed-dash-1 b{color:#f2f2f7;font-weight:600}
                .g4-feed-dash-1 time{display:block;margin-top:3px;font:400 .66rem/1 ui-monospace,'Courier New',monospace;color:#9aa0bd}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_feed_2",
            name = "Actividad Reciente · Botánico",
            category = LibraryCategory.DASHBOARD.name,
            description = "Cronología con punto, autor, acción y hora. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-feed-dash-2"><header>Actividad</header><ul><li><i></i><p><b>Ana</b> publicó Martes de forja<time>hace 4 m</time></p></li><li><i></i><p><b>Iker</b> exportó un APK<time>hace 22 m</time></p></li><li><i></i><p><b>Nora</b> añadió 3 diseños<time>hace 1 h</time></p></li></ul></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-feed-dash-2{max-width:340px;padding:16px;background:#ffffff;border:1px solid #d5e2cc;border-radius:18px}
                .g4-feed-dash-2 header{padding-bottom:11px;border-bottom:1px solid #d5e2cc;font:700 .68rem/1 ui-monospace,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#697d64}
                .g4-feed-dash-2 ul{margin:0;padding:0;list-style:none}
                .g4-feed-dash-2 li{display:flex;gap:9px;padding:11px 0;border-bottom:1px solid #d5e2cc}
                .g4-feed-dash-2 li:last-child{border-bottom:0;padding-bottom:0}
                .g4-feed-dash-2 i{flex:0 0 7px;height:7px;margin-top:5px;border-radius:50%;background:#4f7a3a}
                .g4-feed-dash-2 p{margin:0;font:400 .8rem/1.45 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#697d64}
                .g4-feed-dash-2 b{color:#22331f;font-weight:600}
                .g4-feed-dash-2 time{display:block;margin-top:3px;font:400 .66rem/1 ui-monospace,Menlo,monospace;color:#697d64}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_feed_3",
            name = "Actividad Reciente · Lujo",
            category = LibraryCategory.DASHBOARD.name,
            description = "Cronología con punto, autor, acción y hora. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-feed-dash-3"><header>Actividad</header><ul><li><i></i><p><b>Ana</b> publicó Martes de forja<time>hace 4 m</time></p></li><li><i></i><p><b>Iker</b> exportó un APK<time>hace 22 m</time></p></li><li><i></i><p><b>Nora</b> añadió 3 diseños<time>hace 1 h</time></p></li></ul></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-feed-dash-3{max-width:340px;padding:16px;background:#1c1917;border:1px solid #3a332b;border-radius:2px}
                .g4-feed-dash-3 header{padding-bottom:11px;border-bottom:1px solid #3a332b;font:700 .68rem/1 ui-monospace,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#a99e8f}
                .g4-feed-dash-3 ul{margin:0;padding:0;list-style:none}
                .g4-feed-dash-3 li{display:flex;gap:9px;padding:11px 0;border-bottom:1px solid #3a332b}
                .g4-feed-dash-3 li:last-child{border-bottom:0;padding-bottom:0}
                .g4-feed-dash-3 i{flex:0 0 7px;height:7px;margin-top:5px;border-radius:50%;background:#c9a227}
                .g4-feed-dash-3 p{margin:0;font:400 .8rem/1.45 Georgia,'Times New Roman',serif;color:#a99e8f}
                .g4-feed-dash-3 b{color:#f5efe6;font-weight:600}
                .g4-feed-dash-3 time{display:block;margin-top:3px;font:400 .66rem/1 ui-monospace,Menlo,monospace;color:#a99e8f}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_dash_feed_4",
            name = "Actividad Reciente · Monocromo",
            category = LibraryCategory.DASHBOARD.name,
            description = "Cronología con punto, autor, acción y hora. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <section class="g4-feed-dash-4"><header>Actividad</header><ul><li><i></i><p><b>Ana</b> publicó Martes de forja<time>hace 4 m</time></p></li><li><i></i><p><b>Iker</b> exportó un APK<time>hace 22 m</time></p></li><li><i></i><p><b>Nora</b> añadió 3 diseños<time>hace 1 h</time></p></li></ul></section>
            """.trimIndent(),
            cssSnippet = """
                .g4-feed-dash-4{max-width:340px;padding:16px;background:#f4f4f5;border:1px solid #d4d4d8;border-radius:10px}
                .g4-feed-dash-4 header{padding-bottom:11px;border-bottom:1px solid #d4d4d8;font:700 .68rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;letter-spacing:.16em;text-transform:uppercase;color:#6b7280}
                .g4-feed-dash-4 ul{margin:0;padding:0;list-style:none}
                .g4-feed-dash-4 li{display:flex;gap:9px;padding:11px 0;border-bottom:1px solid #d4d4d8}
                .g4-feed-dash-4 li:last-child{border-bottom:0;padding-bottom:0}
                .g4-feed-dash-4 i{flex:0 0 7px;height:7px;margin-top:5px;border-radius:50%;background:#111113}
                .g4-feed-dash-4 p{margin:0;font:400 .8rem/1.45 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#6b7280}
                .g4-feed-dash-4 b{color:#111113;font-weight:600}
                .g4-feed-dash-4 time{display:block;margin-top:3px;font:400 .66rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;color:#6b7280}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val widgetDesigns: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g4_widget_toast_0",
            name = "Aviso Flotante · Monocromo",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Confirmación breve con acción de deshacer. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-toast-widget-0"><i>✓</i><div><b>Proyecto guardado</b><small>hace un momento</small></div><button type="button">Deshacer</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-toast-widget-0{display:flex;align-items:center;gap:10px;max-width:340px;padding:11px 13px;background:#f4f4f5;border:1px solid #d4d4d8;border-radius:10px;box-shadow:0 1px 2px rgba(17,17,19,.08)}
                .g4-toast-widget-0 i{display:grid;place-items:center;flex:0 0 24px;height:24px;border-radius:50%;background:#111113;color:#ffffff;font:800 .74rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;font-style:normal}
                .g4-toast-widget-0 b{display:block;font:600 .84rem/1.3 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113}
                .g4-toast-widget-0 small{font:400 .7rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#6b7280}
                .g4-toast-widget-0 button{margin-left:auto;padding:7px 10px;border:1px solid #d4d4d8;border-radius:99px;background:transparent;color:#111113;font:700 .72rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_toast_1",
            name = "Aviso Flotante · Duotono",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Confirmación breve con acción de deshacer. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-toast-widget-1"><i>✓</i><div><b>Proyecto guardado</b><small>hace un momento</small></div><button type="button">Deshacer</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-toast-widget-1{display:flex;align-items:center;gap:10px;max-width:340px;padding:11px 13px;background:#16203a;border:1px solid #26365c;border-radius:14px;box-shadow:0 10px 26px rgba(4,8,18,.5)}
                .g4-toast-widget-1 i{display:grid;place-items:center;flex:0 0 24px;height:24px;border-radius:50%;background:#ff6b1a;color:#0e1424;font:800 .74rem/1 ui-sans-serif,system-ui,sans-serif;font-style:normal}
                .g4-toast-widget-1 b{display:block;font:600 .84rem/1.3 ui-sans-serif,system-ui,sans-serif;color:#eef2ff}
                .g4-toast-widget-1 small{font:400 .7rem/1 ui-sans-serif,system-ui,sans-serif;color:#8fa3c8}
                .g4-toast-widget-1 button{margin-left:auto;padding:7px 10px;border:1px solid #26365c;border-radius:99px;background:transparent;color:#ff6b1a;font:700 .72rem/1 ui-sans-serif,system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_toast_2",
            name = "Aviso Flotante · Alto contraste",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Confirmación breve con acción de deshacer. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-toast-widget-2"><i>✓</i><div><b>Proyecto guardado</b><small>hace un momento</small></div><button type="button">Deshacer</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-toast-widget-2{display:flex;align-items:center;gap:10px;max-width:340px;padding:11px 13px;background:#000000;border:2px solid #ffffff;border-radius:4px;box-shadow:none}
                .g4-toast-widget-2 i{display:grid;place-items:center;flex:0 0 24px;height:24px;border-radius:50%;background:#ffd400;color:#000000;font:800 .74rem/1 ui-sans-serif,system-ui,sans-serif;font-style:normal}
                .g4-toast-widget-2 b{display:block;font:600 .84rem/1.3 ui-sans-serif,system-ui,sans-serif;color:#ffffff}
                .g4-toast-widget-2 small{font:400 .7rem/1 ui-sans-serif,system-ui,sans-serif;color:#d4d4d4}
                .g4-toast-widget-2 button{margin-left:auto;padding:7px 10px;border:2px solid #ffffff;border-radius:99px;background:transparent;color:#ffd400;font:700 .72rem/1 ui-sans-serif,system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_toast_3",
            name = "Aviso Flotante · Gradiente",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Confirmación breve con acción de deshacer. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-toast-widget-3"><i>✓</i><div><b>Proyecto guardado</b><small>hace un momento</small></div><button type="button">Deshacer</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-toast-widget-3{display:flex;align-items:center;gap:10px;max-width:340px;padding:11px 13px;background:rgba(255,255,255,.14);border:1px solid rgba(255,255,255,.34);border-radius:20px;box-shadow:0 16px 40px rgba(20,8,48,.45)}
                .g4-toast-widget-3 i{display:grid;place-items:center;flex:0 0 24px;height:24px;border-radius:50%;background:#ffffff;color:#2b1055;font:800 .74rem/1 ui-sans-serif,system-ui,sans-serif;font-style:normal}
                .g4-toast-widget-3 b{display:block;font:600 .84rem/1.3 ui-sans-serif,system-ui,sans-serif;color:#ffffff}
                .g4-toast-widget-3 small{font:400 .7rem/1 ui-sans-serif,system-ui,sans-serif;color:#e0e7ff}
                .g4-toast-widget-3 button{margin-left:auto;padding:7px 10px;border:1px solid rgba(255,255,255,.34);border-radius:99px;background:transparent;color:#ffffff;font:700 .72rem/1 ui-sans-serif,system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_toast_4",
            name = "Aviso Flotante · Suizo",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Confirmación breve con acción de deshacer. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-toast-widget-4"><i>✓</i><div><b>Proyecto guardado</b><small>hace un momento</small></div><button type="button">Deshacer</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-toast-widget-4{display:flex;align-items:center;gap:10px;max-width:340px;padding:11px 13px;background:#ffffff;border:1px solid #dcdcd8;border-radius:0px;box-shadow:none}
                .g4-toast-widget-4 i{display:grid;place-items:center;flex:0 0 24px;height:24px;border-radius:50%;background:#e11d48;color:#ffffff;font:800 .74rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;font-style:normal}
                .g4-toast-widget-4 b{display:block;font:600 .84rem/1.3 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#0a0a0a}
                .g4-toast-widget-4 small{font:400 .7rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#767676}
                .g4-toast-widget-4 button{margin-left:auto;padding:7px 10px;border:1px solid #dcdcd8;border-radius:99px;background:transparent;color:#e11d48;font:700 .72rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_sheet_0",
            name = "Hoja Inferior · Clay",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Panel modal con asa, título y acciones apiladas. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-sheet-widget-0"><span class="handle"></span><h3>Antes de salir</h3><p>Se guardará tu borrador automáticamente.</p><button type="button">Guardar y salir</button><button class="ghost" type="button">Seguir aquí</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-sheet-widget-0{max-width:420px;padding:12px 18px 20px;background:#ffffff;border:1px solid #e6d9cf;border-radius:26px 26px 0 0;box-shadow:0 14px 30px rgba(189,160,140,.35)}
                .g4-sheet-widget-0 .handle{display:block;width:40px;height:4px;margin:0 auto 14px;border-radius:99px;background:#e6d9cf}
                .g4-sheet-widget-0 h3{margin:0 0 8px;font:700 1rem/1.3 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#3d2c22}
                .g4-sheet-widget-0 p{margin:0 0 15px;font:400 .84rem/1.55 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#8a7365}
                .g4-sheet-widget-0 button{width:100%;padding:11px;border:0;border-radius:16px;background:#e07a5f;color:#ffffff;font:700 .84rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;cursor:pointer;margin-bottom:7px}
                .g4-sheet-widget-0 button.ghost{background:transparent;color:#3d2c22;border:1px solid #e6d9cf;margin-bottom:0}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_sheet_1",
            name = "Hoja Inferior · Cyber",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Panel modal con asa, título y acciones apiladas. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-sheet-widget-1"><span class="handle"></span><h3>Antes de salir</h3><p>Se guardará tu borrador automáticamente.</p><button type="button">Guardar y salir</button><button class="ghost" type="button">Seguir aquí</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-sheet-widget-1{max-width:420px;padding:12px 18px 20px;background:#0b1020;border:1px solid #1b2b4a;border-radius:6px 6px 0 0;box-shadow:0 0 0 1px rgba(0,229,255,.18),0 0 24px rgba(0,229,255,.14)}
                .g4-sheet-widget-1 .handle{display:block;width:40px;height:4px;margin:0 auto 14px;border-radius:99px;background:#1b2b4a}
                .g4-sheet-widget-1 h3{margin:0 0 8px;font:700 1rem/1.3 ui-monospace,SFMono-Regular,Menlo,monospace;color:#e6f1ff}
                .g4-sheet-widget-1 p{margin:0 0 15px;font:400 .84rem/1.55 ui-monospace,SFMono-Regular,Menlo,monospace;color:#7c8db5}
                .g4-sheet-widget-1 button{width:100%;padding:11px;border:0;border-radius:3px;background:#00e5ff;color:#05070f;font:700 .84rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;cursor:pointer;margin-bottom:7px}
                .g4-sheet-widget-1 button.ghost{background:transparent;color:#e6f1ff;border:1px solid #1b2b4a;margin-bottom:0}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_sheet_2",
            name = "Hoja Inferior · Papel",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Panel modal con asa, título y acciones apiladas. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-sheet-widget-2"><span class="handle"></span><h3>Antes de salir</h3><p>Se guardará tu borrador automáticamente.</p><button type="button">Guardar y salir</button><button class="ghost" type="button">Seguir aquí</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-sheet-widget-2{max-width:420px;padding:12px 18px 20px;background:#fffdf7;border:1px solid #ded7c5;border-radius:3px 3px 0 0;box-shadow:0 2px 0 rgba(43,42,38,.12)}
                .g4-sheet-widget-2 .handle{display:block;width:40px;height:4px;margin:0 auto 14px;border-radius:99px;background:#ded7c5}
                .g4-sheet-widget-2 h3{margin:0 0 8px;font:700 1rem/1.3 Georgia,'Times New Roman',serif;color:#2b2a26}
                .g4-sheet-widget-2 p{margin:0 0 15px;font:400 .84rem/1.55 Georgia,'Times New Roman',serif;color:#86837a}
                .g4-sheet-widget-2 button{width:100%;padding:11px;border:0;border-radius:2px;background:#a8452a;color:#fdfbf4;font:700 .84rem/1 Georgia,'Times New Roman',serif;cursor:pointer;margin-bottom:7px}
                .g4-sheet-widget-2 button.ghost{background:transparent;color:#2b2a26;border:1px solid #ded7c5;margin-bottom:0}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_sheet_3",
            name = "Hoja Inferior · Nórdico",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Panel modal con asa, título y acciones apiladas. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-sheet-widget-3"><span class="handle"></span><h3>Antes de salir</h3><p>Se guardará tu borrador automáticamente.</p><button type="button">Guardar y salir</button><button class="ghost" type="button">Seguir aquí</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-sheet-widget-3{max-width:420px;padding:12px 18px 20px;background:#ffffff;border:1px solid #d3dee6;border-radius:12px 12px 0 0;box-shadow:0 8px 22px rgba(29,42,51,.10)}
                .g4-sheet-widget-3 .handle{display:block;width:40px;height:4px;margin:0 auto 14px;border-radius:99px;background:#d3dee6}
                .g4-sheet-widget-3 h3{margin:0 0 8px;font:700 1rem/1.3 system-ui,'Segoe UI',sans-serif;color:#1d2a33}
                .g4-sheet-widget-3 p{margin:0 0 15px;font:400 .84rem/1.55 system-ui,'Segoe UI',sans-serif;color:#6b7f8c}
                .g4-sheet-widget-3 button{width:100%;padding:11px;border:0;border-radius:8px;background:#2563eb;color:#ffffff;font:700 .84rem/1 system-ui,'Segoe UI',sans-serif;cursor:pointer;margin-bottom:7px}
                .g4-sheet-widget-3 button.ghost{background:transparent;color:#1d2a33;border:1px solid #d3dee6;margin-bottom:0}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_sheet_4",
            name = "Hoja Inferior · Pixel",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Panel modal con asa, título y acciones apiladas. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-sheet-widget-4"><span class="handle"></span><h3>Antes de salir</h3><p>Se guardará tu borrador automáticamente.</p><button type="button">Guardar y salir</button><button class="ghost" type="button">Seguir aquí</button></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-sheet-widget-4{max-width:420px;padding:12px 18px 20px;background:#20243a;border:3px solid #7cf47c;border-radius:0px 0px 0 0;box-shadow:4px 4px 0 #0d0f1a}
                .g4-sheet-widget-4 .handle{display:block;width:40px;height:4px;margin:0 auto 14px;border-radius:99px;background:#7cf47c}
                .g4-sheet-widget-4 h3{margin:0 0 8px;font:700 1rem/1.3 ui-monospace,'Courier New',monospace;color:#f2f2f7}
                .g4-sheet-widget-4 p{margin:0 0 15px;font:400 .84rem/1.55 ui-monospace,'Courier New',monospace;color:#9aa0bd}
                .g4-sheet-widget-4 button{width:100%;padding:11px;border:0;border-radius:0px;background:#7cf47c;color:#171a2b;font:700 .84rem/1 ui-monospace,'Courier New',monospace;cursor:pointer;margin-bottom:7px}
                .g4-sheet-widget-4 button.ghost{background:transparent;color:#f2f2f7;border:3px solid #7cf47c;margin-bottom:0}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_alert_0",
            name = "Alerta de Error · Botánico",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Bloqueo con franja de color, mensaje y dos salidas. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-alert-widget-0"><strong>No se pudo guardar</strong><p>La conexión se cortó a mitad de envío.</p><div class="row"><button type="button">Reintentar</button><button class="ghost" type="button">Descartar</button></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-alert-widget-0{max-width:360px;padding:16px;background:#ffffff;border:1px solid #d5e2cc;border-left:5px solid #dc2626;border-radius:12px}
                .g4-alert-widget-0 strong{display:block;margin-bottom:7px;font:700 .86rem/1.3 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#22331f}
                .g4-alert-widget-0 p{margin:0 0 13px;font:400 .82rem/1.5 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#697d64}
                .g4-alert-widget-0 .row{display:flex;gap:7px}
                .g4-alert-widget-0 button{padding:8px 13px;border:0;border-radius:12px;background:#dc2626;color:#fff;font:700 .74rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;cursor:pointer}
                .g4-alert-widget-0 button.ghost{background:transparent;color:#22331f;border:1px solid #d5e2cc}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_alert_1",
            name = "Alerta de Error · Lujo",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Bloqueo con franja de color, mensaje y dos salidas. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-alert-widget-1"><strong>No se pudo guardar</strong><p>La conexión se cortó a mitad de envío.</p><div class="row"><button type="button">Reintentar</button><button class="ghost" type="button">Descartar</button></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-alert-widget-1{max-width:360px;padding:16px;background:#1c1917;border:1px solid #3a332b;border-left:5px solid #dc2626;border-radius:2px}
                .g4-alert-widget-1 strong{display:block;margin-bottom:7px;font:700 .86rem/1.3 Georgia,'Times New Roman',serif;color:#f5efe6}
                .g4-alert-widget-1 p{margin:0 0 13px;font:400 .82rem/1.5 Georgia,'Times New Roman',serif;color:#a99e8f}
                .g4-alert-widget-1 .row{display:flex;gap:7px}
                .g4-alert-widget-1 button{padding:8px 13px;border:0;border-radius:2px;background:#dc2626;color:#fff;font:700 .74rem/1 Georgia,'Times New Roman',serif;cursor:pointer}
                .g4-alert-widget-1 button.ghost{background:transparent;color:#f5efe6;border:1px solid #3a332b}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_alert_2",
            name = "Alerta de Error · Monocromo",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Bloqueo con franja de color, mensaje y dos salidas. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-alert-widget-2"><strong>No se pudo guardar</strong><p>La conexión se cortó a mitad de envío.</p><div class="row"><button type="button">Reintentar</button><button class="ghost" type="button">Descartar</button></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-alert-widget-2{max-width:360px;padding:16px;background:#f4f4f5;border:1px solid #d4d4d8;border-left:5px solid #dc2626;border-radius:6px}
                .g4-alert-widget-2 strong{display:block;margin-bottom:7px;font:700 .86rem/1.3 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#111113}
                .g4-alert-widget-2 p{margin:0 0 13px;font:400 .82rem/1.5 ui-sans-serif,system-ui,-apple-system,sans-serif;color:#6b7280}
                .g4-alert-widget-2 .row{display:flex;gap:7px}
                .g4-alert-widget-2 button{padding:8px 13px;border:0;border-radius:6px;background:#dc2626;color:#fff;font:700 .74rem/1 ui-sans-serif,system-ui,-apple-system,sans-serif;cursor:pointer}
                .g4-alert-widget-2 button.ghost{background:transparent;color:#111113;border:1px solid #d4d4d8}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_alert_3",
            name = "Alerta de Error · Duotono",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Bloqueo con franja de color, mensaje y dos salidas. Piel Duotono.",
            variantTag = "Duotono",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-alert-widget-3"><strong>No se pudo guardar</strong><p>La conexión se cortó a mitad de envío.</p><div class="row"><button type="button">Reintentar</button><button class="ghost" type="button">Descartar</button></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-alert-widget-3{max-width:360px;padding:16px;background:#16203a;border:1px solid #26365c;border-left:5px solid #dc2626;border-radius:8px}
                .g4-alert-widget-3 strong{display:block;margin-bottom:7px;font:700 .86rem/1.3 ui-sans-serif,system-ui,sans-serif;color:#eef2ff}
                .g4-alert-widget-3 p{margin:0 0 13px;font:400 .82rem/1.5 ui-sans-serif,system-ui,sans-serif;color:#8fa3c8}
                .g4-alert-widget-3 .row{display:flex;gap:7px}
                .g4-alert-widget-3 button{padding:8px 13px;border:0;border-radius:8px;background:#dc2626;color:#fff;font:700 .74rem/1 ui-sans-serif,system-ui,sans-serif;cursor:pointer}
                .g4-alert-widget-3 button.ghost{background:transparent;color:#eef2ff;border:1px solid #26365c}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_alert_4",
            name = "Alerta de Error · Alto contraste",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Bloqueo con franja de color, mensaje y dos salidas. Piel Alto contraste.",
            variantTag = "Alto contraste",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-alert-widget-4"><strong>No se pudo guardar</strong><p>La conexión se cortó a mitad de envío.</p><div class="row"><button type="button">Reintentar</button><button class="ghost" type="button">Descartar</button></div></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-alert-widget-4{max-width:360px;padding:16px;background:#000000;border:2px solid #ffffff;border-left:5px solid #dc2626;border-radius:2px}
                .g4-alert-widget-4 strong{display:block;margin-bottom:7px;font:700 .86rem/1.3 ui-sans-serif,system-ui,sans-serif;color:#ffffff}
                .g4-alert-widget-4 p{margin:0 0 13px;font:400 .82rem/1.5 ui-sans-serif,system-ui,sans-serif;color:#d4d4d4}
                .g4-alert-widget-4 .row{display:flex;gap:7px}
                .g4-alert-widget-4 button{padding:8px 13px;border:0;border-radius:2px;background:#dc2626;color:#fff;font:700 .74rem/1 ui-sans-serif,system-ui,sans-serif;cursor:pointer}
                .g4-alert-widget-4 button.ghost{background:transparent;color:#ffffff;border:2px solid #ffffff}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_tooltip_0",
            name = "Globo de Ayuda · Gradiente",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Consejo contextual con flecha y botón de confirmación. Piel Gradiente.",
            variantTag = "Gradiente",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-tooltip-widget-0"><p>Arrastra un componente al lienzo para empezar.</p><footer><span>1 de 3</span><button type="button">Entendido</button></footer></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-tooltip-widget-0{position:relative;max-width:260px;padding:14px 15px;background:rgba(255,255,255,.14);border:1px solid rgba(255,255,255,.34);border-radius:20px;box-shadow:0 16px 40px rgba(20,8,48,.45)}
                .g4-tooltip-widget-0::after{content:"";position:absolute;left:26px;bottom:-7px;width:14px;height:14px;background:rgba(255,255,255,.14);border-right:1px solid rgba(255,255,255,.34);border-bottom:1px solid rgba(255,255,255,.34);transform:rotate(45deg)}
                .g4-tooltip-widget-0 p{margin:0 0 11px;font:400 .82rem/1.55 ui-sans-serif,system-ui,sans-serif;color:#ffffff}
                .g4-tooltip-widget-0 footer{display:flex;align-items:center;justify-content:space-between}
                .g4-tooltip-widget-0 span{font:600 .66rem/1 ui-monospace,Menlo,monospace;color:#e0e7ff}
                .g4-tooltip-widget-0 button{padding:7px 12px;border:0;border-radius:99px;background:#ffffff;color:#2b1055;font:700 .74rem/1 ui-sans-serif,system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_tooltip_1",
            name = "Globo de Ayuda · Suizo",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Consejo contextual con flecha y botón de confirmación. Piel Suizo.",
            variantTag = "Suizo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-tooltip-widget-1"><p>Arrastra un componente al lienzo para empezar.</p><footer><span>1 de 3</span><button type="button">Entendido</button></footer></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-tooltip-widget-1{position:relative;max-width:260px;padding:14px 15px;background:#ffffff;border:1px solid #dcdcd8;border-radius:0px;box-shadow:none}
                .g4-tooltip-widget-1::after{content:"";position:absolute;left:26px;bottom:-7px;width:14px;height:14px;background:#ffffff;border-right:1px solid #dcdcd8;border-bottom:1px solid #dcdcd8;transform:rotate(45deg)}
                .g4-tooltip-widget-1 p{margin:0 0 11px;font:400 .82rem/1.55 'Helvetica Neue',Helvetica,Arial,sans-serif;color:#0a0a0a}
                .g4-tooltip-widget-1 footer{display:flex;align-items:center;justify-content:space-between}
                .g4-tooltip-widget-1 span{font:600 .66rem/1 ui-monospace,Menlo,monospace;color:#767676}
                .g4-tooltip-widget-1 button{padding:7px 12px;border:0;border-radius:99px;background:#e11d48;color:#ffffff;font:700 .74rem/1 'Helvetica Neue',Helvetica,Arial,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_tooltip_2",
            name = "Globo de Ayuda · Clay",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Consejo contextual con flecha y botón de confirmación. Piel Clay.",
            variantTag = "Clay",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-tooltip-widget-2"><p>Arrastra un componente al lienzo para empezar.</p><footer><span>1 de 3</span><button type="button">Entendido</button></footer></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-tooltip-widget-2{position:relative;max-width:260px;padding:14px 15px;background:#ffffff;border:1px solid #e6d9cf;border-radius:26px;box-shadow:0 14px 30px rgba(189,160,140,.35)}
                .g4-tooltip-widget-2::after{content:"";position:absolute;left:26px;bottom:-7px;width:14px;height:14px;background:#ffffff;border-right:1px solid #e6d9cf;border-bottom:1px solid #e6d9cf;transform:rotate(45deg)}
                .g4-tooltip-widget-2 p{margin:0 0 11px;font:400 .82rem/1.55 ui-rounded,'Segoe UI',system-ui,sans-serif;color:#3d2c22}
                .g4-tooltip-widget-2 footer{display:flex;align-items:center;justify-content:space-between}
                .g4-tooltip-widget-2 span{font:600 .66rem/1 ui-monospace,Menlo,monospace;color:#8a7365}
                .g4-tooltip-widget-2 button{padding:7px 12px;border:0;border-radius:99px;background:#e07a5f;color:#ffffff;font:700 .74rem/1 ui-rounded,'Segoe UI',system-ui,sans-serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_tooltip_3",
            name = "Globo de Ayuda · Cyber",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Consejo contextual con flecha y botón de confirmación. Piel Cyber.",
            variantTag = "Cyber",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-tooltip-widget-3"><p>Arrastra un componente al lienzo para empezar.</p><footer><span>1 de 3</span><button type="button">Entendido</button></footer></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-tooltip-widget-3{position:relative;max-width:260px;padding:14px 15px;background:#0b1020;border:1px solid #1b2b4a;border-radius:6px;box-shadow:0 0 0 1px rgba(0,229,255,.18),0 0 24px rgba(0,229,255,.14)}
                .g4-tooltip-widget-3::after{content:"";position:absolute;left:26px;bottom:-7px;width:14px;height:14px;background:#0b1020;border-right:1px solid #1b2b4a;border-bottom:1px solid #1b2b4a;transform:rotate(45deg)}
                .g4-tooltip-widget-3 p{margin:0 0 11px;font:400 .82rem/1.55 ui-monospace,SFMono-Regular,Menlo,monospace;color:#e6f1ff}
                .g4-tooltip-widget-3 footer{display:flex;align-items:center;justify-content:space-between}
                .g4-tooltip-widget-3 span{font:600 .66rem/1 ui-monospace,Menlo,monospace;color:#7c8db5}
                .g4-tooltip-widget-3 button{padding:7px 12px;border:0;border-radius:99px;background:#00e5ff;color:#05070f;font:700 .74rem/1 ui-monospace,SFMono-Regular,Menlo,monospace;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_tooltip_4",
            name = "Globo de Ayuda · Papel",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Consejo contextual con flecha y botón de confirmación. Piel Papel.",
            variantTag = "Papel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-tooltip-widget-4"><p>Arrastra un componente al lienzo para empezar.</p><footer><span>1 de 3</span><button type="button">Entendido</button></footer></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-tooltip-widget-4{position:relative;max-width:260px;padding:14px 15px;background:#fffdf7;border:1px solid #ded7c5;border-radius:3px;box-shadow:0 2px 0 rgba(43,42,38,.12)}
                .g4-tooltip-widget-4::after{content:"";position:absolute;left:26px;bottom:-7px;width:14px;height:14px;background:#fffdf7;border-right:1px solid #ded7c5;border-bottom:1px solid #ded7c5;transform:rotate(45deg)}
                .g4-tooltip-widget-4 p{margin:0 0 11px;font:400 .82rem/1.55 Georgia,'Times New Roman',serif;color:#2b2a26}
                .g4-tooltip-widget-4 footer{display:flex;align-items:center;justify-content:space-between}
                .g4-tooltip-widget-4 span{font:600 .66rem/1 ui-monospace,Menlo,monospace;color:#86837a}
                .g4-tooltip-widget-4 button{padding:7px 12px;border:0;border-radius:99px;background:#a8452a;color:#fdfbf4;font:700 .74rem/1 Georgia,'Times New Roman',serif;cursor:pointer}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_log_0",
            name = "Registro de Eventos · Nórdico",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Visor con marcas de tiempo y niveles por color. Piel Nórdico.",
            variantTag = "Nórdico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-log-widget-0"><div class="head">build.log</div><pre>10:41 INFO  compilando
                10:42 WARN  icono sin texto
                10:43 ERROR falta permiso</pre><footer>3 líneas</footer></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-log-widget-0{max-width:400px;background:#ffffff;border:1px solid #d3dee6;border-radius:12px;overflow:hidden;font-family:ui-monospace,Menlo,monospace}
                .g4-log-widget-0 .head{padding:8px 11px;background:#e2e9ef;border-bottom:1px solid #d3dee6;color:#6b7f8c;font-size:.66rem;letter-spacing:.1em}
                .g4-log-widget-0 pre{margin:0;padding:11px;font-size:.72rem;line-height:1.7;color:#1d2a33;white-space:pre-wrap;overflow-x:auto}
                .g4-log-widget-0 footer{padding:7px 11px;background:#e2e9ef;border-top:1px solid #d3dee6;color:#6b7f8c;font-size:.6rem;letter-spacing:.08em}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_log_1",
            name = "Registro de Eventos · Pixel",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Visor con marcas de tiempo y niveles por color. Piel Pixel.",
            variantTag = "Pixel",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-log-widget-1"><div class="head">build.log</div><pre>10:41 INFO  compilando
                10:42 WARN  icono sin texto
                10:43 ERROR falta permiso</pre><footer>3 líneas</footer></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-log-widget-1{max-width:400px;background:#20243a;border:3px solid #7cf47c;border-radius:0px;overflow:hidden;font-family:ui-monospace,'Courier New',monospace}
                .g4-log-widget-1 .head{padding:8px 11px;background:#282d47;border-bottom:3px solid #7cf47c;color:#9aa0bd;font-size:.66rem;letter-spacing:.1em}
                .g4-log-widget-1 pre{margin:0;padding:11px;font-size:.72rem;line-height:1.7;color:#f2f2f7;white-space:pre-wrap;overflow-x:auto}
                .g4-log-widget-1 footer{padding:7px 11px;background:#282d47;border-top:3px solid #7cf47c;color:#9aa0bd;font-size:.6rem;letter-spacing:.08em}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_log_2",
            name = "Registro de Eventos · Botánico",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Visor con marcas de tiempo y niveles por color. Piel Botánico.",
            variantTag = "Botánico",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-log-widget-2"><div class="head">build.log</div><pre>10:41 INFO  compilando
                10:42 WARN  icono sin texto
                10:43 ERROR falta permiso</pre><footer>3 líneas</footer></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-log-widget-2{max-width:400px;background:#ffffff;border:1px solid #d5e2cc;border-radius:18px;overflow:hidden;font-family:ui-monospace,Menlo,monospace}
                .g4-log-widget-2 .head{padding:8px 11px;background:#e3ecdd;border-bottom:1px solid #d5e2cc;color:#697d64;font-size:.66rem;letter-spacing:.1em}
                .g4-log-widget-2 pre{margin:0;padding:11px;font-size:.72rem;line-height:1.7;color:#22331f;white-space:pre-wrap;overflow-x:auto}
                .g4-log-widget-2 footer{padding:7px 11px;background:#e3ecdd;border-top:1px solid #d5e2cc;color:#697d64;font-size:.6rem;letter-spacing:.08em}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_log_3",
            name = "Registro de Eventos · Lujo",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Visor con marcas de tiempo y niveles por color. Piel Lujo.",
            variantTag = "Lujo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-log-widget-3"><div class="head">build.log</div><pre>10:41 INFO  compilando
                10:42 WARN  icono sin texto
                10:43 ERROR falta permiso</pre><footer>3 líneas</footer></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-log-widget-3{max-width:400px;background:#1c1917;border:1px solid #3a332b;border-radius:2px;overflow:hidden;font-family:ui-monospace,Menlo,monospace}
                .g4-log-widget-3 .head{padding:8px 11px;background:#26221e;border-bottom:1px solid #3a332b;color:#a99e8f;font-size:.66rem;letter-spacing:.1em}
                .g4-log-widget-3 pre{margin:0;padding:11px;font-size:.72rem;line-height:1.7;color:#f5efe6;white-space:pre-wrap;overflow-x:auto}
                .g4-log-widget-3 footer{padding:7px 11px;background:#26221e;border-top:1px solid #3a332b;color:#a99e8f;font-size:.6rem;letter-spacing:.08em}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g4_widget_log_4",
            name = "Registro de Eventos · Monocromo",
            category = LibraryCategory.WIDGET_JS.name,
            description = "Visor con marcas de tiempo y niveles por color. Piel Monocromo.",
            variantTag = "Monocromo",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = false,
            htmlSnippet = """
                <div class="g4-log-widget-4"><div class="head">build.log</div><pre>10:41 INFO  compilando
                10:42 WARN  icono sin texto
                10:43 ERROR falta permiso</pre><footer>3 líneas</footer></div>
            """.trimIndent(),
            cssSnippet = """
                .g4-log-widget-4{max-width:400px;background:#f4f4f5;border:1px solid #d4d4d8;border-radius:10px;overflow:hidden;font-family:ui-monospace,SFMono-Regular,Menlo,monospace}
                .g4-log-widget-4 .head{padding:8px 11px;background:#e4e4e7;border-bottom:1px solid #d4d4d8;color:#6b7280;font-size:.66rem;letter-spacing:.1em}
                .g4-log-widget-4 pre{margin:0;padding:11px;font-size:.72rem;line-height:1.7;color:#111113;white-space:pre-wrap;overflow-x:auto}
                .g4-log-widget-4 footer{padding:7px 11px;background:#e4e4e7;border-top:1px solid #d4d4d8;color:#6b7280;font-size:.6rem;letter-spacing:.08em}
            """.trimIndent(),
            jsSnippet = ""
        ),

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

    val styles: List<String> by lazy { all.map { it.variantTag }.distinct().sorted() }

    val countByCategory: Map<LibraryCategory, Int> by lazy {
        all.groupingBy { it.parsedCategory() }.eachCount()
    }
}
