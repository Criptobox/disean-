package com.example.model.catalog

import com.example.model.ComponentTargetPlatform
import com.example.model.LibraryCategory
import com.example.model.LibraryComponent

/**
 * MascotAvatarsCatalog — 25 avatares de robot, cada uno con personalidad propia.
 *
 * No son círculos con iniciales: la cara se construye con formas CSS (ojos, boca,
 * antena, visor) y cada robot declara un carácter que se traduce en detalles
 * concretos: cejas caídas para el cascarrabias, pestañas y estrellas para la
 * soñadora, visor con onda para el analítico, parche en el ojo para el veterano.
 *
 * Todos animados en CSS puro (parpadeo, balanceo, respiración, escaneo, lágrima),
 * sin JavaScript ni imágenes externas. Escalan de 40 px a 200 px porque el tamaño
 * se define en un único contenedor con unidades relativas.
 *
 * Prefijo `mv-`.
 */
internal object MascotAvatarsCatalog {

    val robotAvatars: List<LibraryComponent> = listOf(
        LibraryComponent(
            id = "g6_bit",
            name = "Bit · Entusiasta",
            category = LibraryCategory.AVATARS.name,
            description = "Sonrisa amplia, antena con bola y salto constante. Siempre quiere empezar ya. Personalidad: entusiasta.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-bit"><span class="ant"><i></i></span><div class="head"><div class="visor"><span class="eye"></span><span class="eye"></span></div><div class="mouth"></div></div><div class="cheek l"></div><div class="cheek r"></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-bit{position:relative;width:96px;height:96px;margin:14px 0 8px}
                .mv-bit .head{position:absolute;inset:0;border-radius:50%;background:radial-gradient(120% 120% at 30% 20%,#7dd3fc,#2563eb 70%);box-shadow:inset 0 -6px 14px rgba(3,12,40,.5),inset 0 4px 10px rgba(255,255,255,.5),0 12px 22px rgba(37,99,235,.4);animation:mvbit 2.6s ease-in-out infinite}
                @keyframes mvbit{0%,100%{transform:translateY(0)}50%{transform:translateY(-7px)}}
                .mv-bit .visor{position:absolute;top:32%;left:16%;right:16%;height:30%;border-radius:999px;background:#07122b;display:flex;align-items:center;justify-content:space-around;padding:0 12%;box-shadow:inset 0 2px 6px rgba(0,0,0,.7)}
                .mv-bit .eye{width:9px;height:9px;border-radius:50%;background:#7dd3fc;box-shadow:0 0 8px #7dd3fc;animation:mvblink 4.2s infinite}
                .mv-bit .eye:last-child{animation-delay:.08s}
                @keyframes mvblink{0%,92%,100%{transform:scaleY(1)}96%{transform:scaleY(.15)}}
                .mv-bit .mouth{position:absolute;bottom:22%;left:50%;width:24px;height:11px;margin-left:-12px;border-bottom-left-radius:24px;border-bottom-right-radius:24px;background:#07122b;box-shadow:inset 0 -2px 0 rgba(125,211,252,.5)}
                .mv-bit .ant{position:absolute;top:-13px;left:50%;width:3px;height:14px;margin-left:-1.5px;background:#94a3b8;border-radius:2px}
                .mv-bit .ant i{position:absolute;top:-8px;left:-4px;width:11px;height:11px;border-radius:50%;background:#fde047;box-shadow:0 0 10px #fde047;animation:mvant 1.4s ease-in-out infinite}
                @keyframes mvant{50%{transform:scale(1.25);box-shadow:0 0 16px #fde047}}
                .mv-bit .cheek{position:absolute;bottom:26%;width:11px;height:6px;border-radius:50%;background:rgba(248,113,113,.65);filter:blur(1px)}
                .mv-bit .cheek.l{left:14%}.mv-bit .cheek.r{right:14%}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_byte",
            name = "Byte · Tímido",
            category = LibraryCategory.AVATARS.name,
            description = "Ojos grandes, boca pequeña y rubor. Se encoge cuando lo miras de frente. Personalidad: tímido.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-byte"><div class="head"><span class="eye"></span><span class="eye"></span><span class="blush l"></span><span class="blush r"></span><span class="m"></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-byte{width:96px;height:96px}
                .mv-byte .head{position:relative;width:100%;height:100%;border-radius:52% 52% 46% 46%;background:radial-gradient(120% 120% at 32% 22%,#fbcfe8,#db2777 78%);box-shadow:inset 0 -6px 12px rgba(88,4,45,.4),inset 0 4px 10px rgba(255,255,255,.55),0 12px 22px rgba(219,39,119,.32);animation:mvshy 3.4s ease-in-out infinite}
                @keyframes mvshy{0%,100%{transform:scale(1)}50%{transform:scale(.955) translateY(2px)}}
                .mv-byte .eye{position:absolute;top:36%;width:17px;height:19px;border-radius:50%;background:#3b0723;box-shadow:inset 0 -3px 0 rgba(255,255,255,.25)}
                .mv-byte .eye::after{content:"";position:absolute;top:3px;left:3px;width:6px;height:6px;border-radius:50%;background:#fff;opacity:.9}
                .mv-byte .eye:first-child{left:24%}
                .mv-byte .eye:nth-child(2){right:24%}
                .mv-byte .blush{position:absolute;top:58%;width:14px;height:8px;border-radius:50%;background:rgba(239,68,68,.42);filter:blur(2px)}
                .mv-byte .blush.l{left:12%}.mv-byte .blush.r{right:12%}
                .mv-byte .m{position:absolute;bottom:18%;left:50%;width:10px;height:5px;margin-left:-5px;border-radius:0 0 10px 10px;background:#3b0723}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_chip",
            name = "Chip · Curioso",
            category = LibraryCategory.AVATARS.name,
            description = "Antena de tres puntas, ojos saltones sobre soportes y cabeza que gira para mirar. Personalidad: curioso.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-chip"><span class="a1"></span><span class="a2"></span><span class="a3"></span><div class="head"><span class="stalk l"><i></i></span><span class="stalk r"><i></i></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-chip{position:relative;width:100px;height:96px;margin-top:18px}
                .mv-chip .head{position:absolute;inset:0;border-radius:46%;background:linear-gradient(150deg,#a7f3d0,#059669 75%);box-shadow:inset 0 -7px 14px rgba(4,60,40,.45),inset 0 4px 10px rgba(255,255,255,.5),0 12px 22px rgba(5,150,105,.35);animation:mvtilt 5s ease-in-out infinite}
                @keyframes mvtilt{0%,100%{transform:rotate(-4deg)}50%{transform:rotate(4deg)}}
                .mv-chip .stalk{position:absolute;top:34%;width:4px;height:16px;background:#065f46;border-radius:3px}
                .mv-chip .stalk.l{left:26%}.mv-chip .stalk.r{right:26%}
                .mv-chip .stalk i{position:absolute;top:-14px;left:-8px;width:20px;height:20px;border-radius:50%;background:#f8fafc;box-shadow:inset 0 0 0 3px #065f46,inset 4px -4px 0 rgba(6,95,70,.35);animation:mvlouk 4s ease-in-out infinite}
                .mv-chip .stalk.r i{animation-delay:2s}
                @keyframes mvlouk{0%,80%,100%{transform:translateX(0)}88%{transform:translateX(5px)}}
                .mv-chip .a1,.mv-chip .a2,.mv-chip .a3{position:absolute;top:-16px;width:3px;height:16px;background:#065f46;border-radius:2px}
                .mv-chip .a1{left:38%}.mv-chip .a2{left:50%}.mv-chip .a3{left:62%}
                .mv-chip .a1::after,.mv-chip .a2::after,.mv-chip .a3::after{content:"";position:absolute;top:-5px;left:-2.5px;width:8px;height:8px;border-radius:50%;background:#fde047;box-shadow:0 0 8px #fde047}
                .mv-chip .a2::after{background:#f472b6;box-shadow:0 0 8px #f472b6}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_volt",
            name = "Volt · Gruñón",
            category = LibraryCategory.AVATARS.name,
            description = "Cejas caídas, boca plana y chispa en la antena. Refunfuña pero cumple. Personalidad: gruñón.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-volt"><span class="spark"></span><div class="head"><span class="brow l"></span><span class="brow r"></span><span class="eye l"></span><span class="eye r"></span><span class="m"></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-volt{position:relative;width:96px;height:96px;margin-top:12px}
                .mv-volt .head{position:absolute;inset:0;border-radius:38% 38% 44% 44%;background:linear-gradient(160deg,#fde68a,#d97706 78%);box-shadow:inset 0 -6px 14px rgba(69,26,3,.45),inset 0 4px 10px rgba(255,255,255,.5),0 12px 22px rgba(217,119,6,.35);animation:mvgrumble 3s ease-in-out infinite}
                @keyframes mvgrumble{0%,100%{transform:translateX(0)}46%{transform:translateX(-2px)}52%{transform:translateX(2px)}}
                .mv-volt .eye{position:absolute;top:44%;width:11px;height:7px;border-radius:3px;background:#451a03}
                .mv-volt .eye.l{left:24%}.mv-volt .eye.r{right:24%}
                .mv-volt .brow{position:absolute;top:33%;width:15px;height:4px;border-radius:3px;background:#451a03}
                .mv-volt .brow.l{left:22%;transform:rotate(12deg)}
                .mv-volt .brow.r{right:22%;transform:rotate(-12deg)}
                .mv-volt .m{position:absolute;bottom:22%;left:50%;width:20px;height:4px;margin-left:-10px;border-radius:3px;background:#451a03}
                .mv-volt .spark{position:absolute;top:-10px;left:50%;width:3px;height:12px;margin-left:-1.5px;background:#78350f;border-radius:2px}
                .mv-volt .spark::after{content:"";position:absolute;top:-9px;left:-6px;width:15px;height:15px;background:#fef08a;clip-path:polygon(50% 0,62% 38%,100% 50%,62% 62%,50% 100%,38% 62%,0 50%,38% 38%);animation:mvspark 1.1s steps(3) infinite}
                @keyframes mvspark{50%{opacity:.35;transform:scale(.8)}}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_nova",
            name = "Nova · Soñadora",
            category = LibraryCategory.AVATARS.name,
            description = "Ojos semicerrados con pestañas, lunares de estrellas y balanceo lento. Personalidad: soñadora.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-nova"><span class="star s1"></span><span class="star s2"></span><div class="head"><span class="eye l"></span><span class="eye r"></span><span class="m"></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-nova{position:relative;width:96px;height:96px}
                .mv-nova .head{position:absolute;inset:0;border-radius:50%;background:radial-gradient(130% 130% at 28% 20%,#c4b5fd,#6d28d9 78%);box-shadow:inset 0 -6px 14px rgba(35,10,80,.5),inset 0 4px 10px rgba(255,255,255,.5),0 12px 24px rgba(109,40,217,.38);animation:mvdream 4.4s ease-in-out infinite}
                @keyframes mvdream{0%,100%{transform:rotate(-3deg) translateY(0)}50%{transform:rotate(3deg) translateY(-4px)}}
                .mv-nova .eye{position:absolute;top:40%;width:15px;height:8px;border-top-left-radius:12px;border-top-right-radius:12px;border:3px solid #2e1065;border-bottom:0}
                .mv-nova .eye.l{left:23%;transform:rotate(-6deg)}
                .mv-nova .eye.r{right:23%;transform:rotate(6deg)}
                .mv-nova .m{position:absolute;bottom:24%;left:50%;width:14px;height:7px;margin-left:-7px;border-radius:0 0 14px 14px;background:#2e1065}
                .mv-nova .star{position:absolute;width:9px;height:9px;background:#fde68a;clip-path:polygon(50% 0,61% 39%,100% 50%,61% 61%,50% 100%,39% 61%,0 50%,39% 39%)}
                .mv-nova .s1{top:6%;right:2%;animation:mvtwinkle 2.2s ease-in-out infinite}
                .mv-nova .s2{bottom:8%;left:0;width:6px;height:6px;animation:mvtwinkle 2.2s ease-in-out .9s infinite}
                @keyframes mvtwinkle{50%{opacity:.25;transform:scale(.6)}}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_gadget",
            name = "Gadget · Manitas",
            category = LibraryCategory.AVATARS.name,
            description = "Visor de una pieza, tornillos en las sienes y brazo que saluda. Le encanta abrir cosas. Personalidad: manitas.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-gadget"><div class="head"><span class="visor"><i></i></span><span class="screw l"></span><span class="screw r"></span></div><span class="arm"></span></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-gadget{position:relative;width:100px;height:96px}
                .mv-gadget .head{position:absolute;inset:0;border-radius:42%;background:linear-gradient(150deg,#cbd5e1,#475569 80%);box-shadow:inset 0 -7px 14px rgba(15,23,42,.5),inset 0 4px 10px rgba(255,255,255,.45),0 12px 22px rgba(51,65,85,.4)}
                .mv-gadget .visor{position:absolute;top:26%;left:14%;right:14%;height:38%;border-radius:10px;background:#0f172a;overflow:hidden;box-shadow:inset 0 2px 8px rgba(0,0,0,.8)}
                .mv-gadget .visor i{position:absolute;top:0;left:-40%;width:40%;height:100%;background:linear-gradient(90deg,transparent,rgba(56,189,248,.85),transparent);animation:mvscan 2.4s linear infinite}
                @keyframes mvscan{to{left:110%}}
                .mv-gadget .screw{position:absolute;top:20%;width:7px;height:7px;border-radius:50%;background:#1e293b;box-shadow:inset 0 0 0 1px #94a3b8}
                .mv-gadget .screw.l{left:6%}.mv-gadget .screw.r{right:6%}
                .mv-gadget .arm{position:absolute;right:-14px;bottom:22%;width:26px;height:8px;border-radius:5px;background:#475569;transform-origin:0 50%;animation:mvwave 2.6s ease-in-out infinite}
                .mv-gadget .arm::after{content:"";position:absolute;right:-8px;top:-5px;width:14px;height:18px;border-radius:7px;background:#64748b}
                @keyframes mvwave{0%,100%{transform:rotate(0)}25%{transform:rotate(-38deg)}50%{transform:rotate(0)}75%{transform:rotate(-24deg)}}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_pixel",
            name = "Pixel · Juguetón",
            category = LibraryCategory.AVATARS.name,
            description = "Cara de bloques de 8 bits con ojos que cambian de posición. Nostálgico y ruidoso. Personalidad: juguetón.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-pixel"><div class="head"><span class="e l"></span><span class="e r"></span><span class="m1"></span><span class="m2"></span><span class="m3"></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-pixel{width:96px;height:96px}
                .mv-pixel .head{position:relative;width:100%;height:100%;border-radius:22%;background:#1e293b;box-shadow:inset 0 0 0 5px #0f172a,inset 0 -8px 0 rgba(0,0,0,.35),0 12px 22px rgba(15,23,42,.45)}
                .mv-pixel .e{position:absolute;top:32%;width:14px;height:14px;background:#4ade80;box-shadow:0 0 10px #4ade80;animation:mvpxeye 2.8s steps(1) infinite}
                .mv-pixel .e.l{left:24%}
                .mv-pixel .e.r{right:24%}
                @keyframes mvpxeye{0%,90%,100%{transform:scaleY(1)}93%{transform:scaleY(.2)}}
                .mv-pixel .m1,.mv-pixel .m2,.mv-pixel .m3{position:absolute;bottom:26%;width:10px;height:6px;background:#4ade80}
                .mv-pixel .m1{left:31%}.mv-pixel .m2{left:43%}.mv-pixel .m3{left:55%}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_momo",
            name = "Momo · Dormilón",
            category = LibraryCategory.AVATARS.name,
            description = "Ojos cerrados, boca redonda y una Z que flota. Se despierta a ratos. Personalidad: dormilón.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-momo"><span class="z">z</span><div class="head"><span class="eye l"></span><span class="eye r"></span><span class="m"></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-momo{position:relative;width:96px;height:96px}
                .mv-momo .head{position:absolute;inset:0;border-radius:50%;background:radial-gradient(120% 120% at 30% 22%,#a5b4fc,#4338ca 80%);box-shadow:inset 0 -6px 14px rgba(20,15,80,.5),inset 0 4px 10px rgba(255,255,255,.5),0 12px 22px rgba(67,56,202,.35);animation:mvbreathe 4.6s ease-in-out infinite}
                @keyframes mvbreathe{0%,100%{transform:scale(1)}50%{transform:scale(1.035)}}
                .mv-momo .eye{position:absolute;top:42%;width:16px;height:5px;border-bottom-left-radius:14px;border-bottom-right-radius:14px;border:0;border-top:0;background:#1e1b4b}
                .mv-momo .eye.l{left:22%;transform:rotate(6deg)}
                .mv-momo .eye.r{right:22%;transform:rotate(-6deg)}
                .mv-momo .m{position:absolute;bottom:24%;left:50%;width:12px;height:12px;margin-left:-6px;border-radius:50%;background:#1e1b4b}
                .mv-momo .z{position:absolute;top:2%;right:0;color:#c7d2fe;font:700 13px/1 ui-monospace,monospace;animation:mvfloat 3s ease-in-out infinite}
                @keyframes mvfloat{0%{opacity:0;transform:translate(0,6px)}40%{opacity:1}100%{opacity:0;transform:translate(8px,-10px)}}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_sonar",
            name = "Sonar · Analítico",
            category = LibraryCategory.AVATARS.name,
            description = "Visor con onda de pulso que recorre la cara. Habla poco y mide todo. Personalidad: analítico.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-sonar"><div class="head"><span class="eye l"></span><span class="eye r"></span><span class="wave"></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-sonar{width:96px;height:96px}
                .mv-sonar .head{position:relative;width:100%;height:100%;border-radius:50%;background:radial-gradient(125% 125% at 30% 20%,#67e8f9,#0e7490 80%);box-shadow:inset 0 -6px 14px rgba(8,51,68,.55),inset 0 4px 10px rgba(255,255,255,.5),0 12px 22px rgba(14,116,144,.38);overflow:hidden}
                .mv-sonar .eye{position:absolute;top:38%;width:9px;height:9px;border-radius:50%;background:#083344;box-shadow:inset 0 0 0 2px #cffafe}
                .mv-sonar .eye.l{left:28%}.mv-sonar .eye.r{right:28%}
                .mv-sonar .wave{position:absolute;left:50%;top:50%;width:16px;height:16px;margin:-8px 0 0 -8px;border-radius:50%;border:2px solid rgba(255,255,255,.85);animation:mvpulse 2.6s ease-out infinite}
                @keyframes mvpulse{0%{transform:scale(.4);opacity:.95}100%{transform:scale(6);opacity:0}}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_rusty",
            name = "Rusty · Veterano",
            category = LibraryCategory.AVATARS.name,
            description = "Remaches, óxido, parche en un ojo y parpadeo lento. Ha visto caerse tres deploy. Personalidad: veterano.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-rusty"><div class="head"><span class="eye l"></span><span class="patch"></span><span class="rivet a"></span><span class="rivet b"></span><span class="m"></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-rusty{width:96px;height:96px}
                .mv-rusty .head{position:relative;width:100%;height:100%;border-radius:44%;background:linear-gradient(155deg,#fdba74,#b45309 82%);box-shadow:inset 0 -7px 16px rgba(69,26,3,.55),inset 0 4px 10px rgba(255,255,255,.4),0 12px 22px rgba(180,83,9,.35)}
                .mv-rusty .eye{position:absolute;top:38%;left:26%;width:11px;height:11px;border-radius:50%;background:#451a03;animation:mvslow 5.6s infinite}
                @keyframes mvslow{0%,86%,100%{transform:scaleY(1)}93%{transform:scaleY(.1)}}
                .mv-rusty .patch{position:absolute;top:33%;right:20%;width:24px;height:20px;border-radius:50%;background:#78350f;transform:rotate(-12deg);box-shadow:inset 0 -2px 0 rgba(0,0,0,.35)}
                .mv-rusty .patch::after{content:"";position:absolute;top:-8px;left:-10px;width:44px;height:2px;background:#78350f;transform:rotate(-14deg)}
                .mv-rusty .rivet{position:absolute;width:6px;height:6px;border-radius:50%;background:#7c2d12;box-shadow:inset 0 1px 0 rgba(255,255,255,.5)}
                .mv-rusty .rivet.a{top:12%;left:16%}
                .mv-rusty .rivet.b{bottom:14%;right:18%}
                .mv-rusty .m{position:absolute;bottom:22%;left:50%;width:22px;height:4px;margin-left:-11px;border-radius:3px;background:#451a03;transform:rotate(-4deg)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_bloom",
            name = "Bloom · Cálido",
            category = LibraryCategory.AVATARS.name,
            description = "Pétalos alrededor de la cabeza, mejillas rosadas y boca abierta de alegría. Personalidad: cálido.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-bloom"><span class="p p1"></span><span class="p p2"></span><span class="p p3"></span><span class="p p4"></span><div class="head"><span class="eye l"></span><span class="eye r"></span><span class="m"></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-bloom{position:relative;width:112px;height:112px;display:grid;place-items:center}
                .mv-bloom .head{position:relative;width:84px;height:84px;border-radius:50%;background:radial-gradient(125% 125% at 30% 20%,#fecaca,#e11d48 80%);box-shadow:inset 0 -6px 12px rgba(76,5,25,.45),inset 0 4px 10px rgba(255,255,255,.5),0 10px 20px rgba(225,29,72,.3);animation:mvsweet 3.8s ease-in-out infinite}
                @keyframes mvsweet{0%,100%{transform:rotate(-3deg)}50%{transform:rotate(3deg)}}
                .mv-bloom .eye{position:absolute;top:36%;width:10px;height:12px;border-radius:50%;background:#4c0519}
                .mv-bloom .eye.l{left:26%}.mv-bloom .eye.r{right:26%}
                .mv-bloom .m{position:absolute;bottom:22%;left:50%;width:16px;height:10px;margin-left:-8px;border-radius:0 0 16px 16px;background:#4c0519}
                .mv-bloom .p{position:absolute;width:20px;height:20px;border-radius:60% 40% 55% 45%;background:#fb7185;opacity:.85}
                .mv-bloom .p1{top:2px;left:8px;transform:rotate(-20deg)}
                .mv-bloom .p2{top:2px;right:8px;transform:rotate(20deg)}
                .mv-bloom .p3{bottom:2px;left:2px;transform:rotate(30deg);background:#fda4af}
                .mv-bloom .p4{bottom:2px;right:2px;transform:rotate(-30deg);background:#fda4af}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_glitch",
            name = "Glitch · Impredecible",
            category = LibraryCategory.AVATARS.name,
            description = "Visor que se desincroniza a ratos, con dos colores separados. Nunca sabes qué hará. Personalidad: impredecible.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-glitch"><div class="head"><span class="e c"></span><span class="e m"></span><span class="e y"></span><span class="m"></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-glitch{width:96px;height:96px}
                .mv-glitch .head{position:relative;width:100%;height:100%;border-radius:34%;background:linear-gradient(150deg,#e2e8f0,#334155 78%);box-shadow:inset 0 0 0 3px #0f172a,inset 0 -7px 14px rgba(2,6,23,.5),0 12px 22px rgba(15,23,42,.4);overflow:hidden}
                .mv-glitch .e{position:absolute;top:34%;width:18px;height:10px;border-radius:2px}
                .mv-glitch .e.c{left:18%;background:#22d3ee;animation:mvgl1 2.2s steps(2) infinite}
                .mv-glitch .e.m{left:41%;background:#f472b6;animation:mvgl2 2.2s steps(2) infinite}
                .mv-glitch .e.y{right:18%;background:#fde047;animation:mvgl1 2.2s steps(2) .3s infinite}
                @keyframes mvgl1{0%,100%{transform:translate(0,0)}47%{transform:translate(3px,-2px)}53%{transform:translate(-2px,1px)}}
                @keyframes mvgl2{0%,100%{transform:translate(0,0)}49%{transform:translate(-3px,2px)}55%{transform:translate(2px,-1px)}}
                .mv-glitch .m{position:absolute;bottom:24%;left:50%;width:26px;height:5px;margin-left:-13px;background:#0f172a;animation:mvgl1 1.7s steps(2) infinite}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_atlas",
            name = "Atlas · Firme",
            category = LibraryCategory.AVATARS.name,
            description = "Mandíbula marcada, ojos rectangulares y sin animación de más. Solo parpadea. Personalidad: firme.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-atlas"><div class="head"><span class="brow l"></span><span class="brow r"></span><span class="eye l"></span><span class="eye r"></span><span class="m"></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-atlas{width:96px;height:96px}
                .mv-atlas .head{position:relative;width:100%;height:100%;border-radius:30% 30% 22% 22%;background:linear-gradient(155deg,#94a3b8,#1e293b 82%);box-shadow:inset 0 -8px 16px rgba(2,6,23,.6),inset 0 4px 10px rgba(255,255,255,.35),0 12px 22px rgba(15,23,42,.45)}
                .mv-atlas .brow{position:absolute;top:28%;width:20px;height:5px;border-radius:2px;background:#0f172a}
                .mv-atlas .brow.l{left:20%}.mv-atlas .brow.r{right:20%}
                .mv-atlas .eye{position:absolute;top:40%;width:16px;height:8px;border-radius:2px;background:#7dd3fc;box-shadow:0 0 8px rgba(125,211,252,.6);animation:mvatlas 6s infinite}
                @keyframes mvatlas{0%,94%,100%{transform:scaleY(1)}97%{transform:scaleY(.1)}}
                .mv-atlas .eye.l{left:20%}.mv-atlas .eye.r{right:20%}
                .mv-atlas .m{position:absolute;bottom:20%;left:32%;width:36%;height:4px;border-radius:2px;background:#0f172a}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_nube",
            name = "Nube · Tranquilo",
            category = LibraryCategory.AVATARS.name,
            description = "Cuerpo de nube con gotas que caen, ojos entornados y boca mínima. Personalidad: tranquilo.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-nube"><span class="drop d1"></span><span class="drop d2"></span><div class="head"><span class="eye l"></span><span class="eye r"></span><span class="m"></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-nube{position:relative;width:108px;height:104px;margin-top:6px}
                .mv-nube .head{position:absolute;inset:0;border-radius:50% 50% 46% 46%;background:linear-gradient(160deg,#f8fafc,#cbd5e1 78%);box-shadow:inset 0 -6px 14px rgba(71,85,105,.28),inset 0 4px 10px rgba(255,255,255,.9),0 12px 22px rgba(71,85,105,.22);animation:mvdrift 5.2s ease-in-out infinite}
                .mv-nube .head::before,.mv-nube .head::after{content:"";position:absolute;border-radius:50%;background:inherit}
                .mv-nube .head::before{top:-12%;left:8%;width:46%;height:46%}
                .mv-nube .head::after{top:-8%;right:10%;width:38%;height:38%}
                @keyframes mvdrift{0%,100%{transform:translateX(-3px)}50%{transform:translateX(3px)}}
                .mv-nube .eye{position:absolute;top:44%;width:13px;height:6px;border-top-left-radius:12px;border-top-right-radius:12px;border:2.5px solid #475569;border-bottom:0;z-index:1}
                .mv-nube .eye.l{left:26%;transform:rotate(-4deg)}
                .mv-nube .eye.r{right:26%;transform:rotate(4deg)}
                .mv-nube .m{position:absolute;bottom:26%;left:50%;width:12px;height:6px;margin-left:-6px;border-radius:0 0 12px 12px;background:#475569;z-index:1}
                .mv-nube .drop{position:absolute;bottom:-8px;width:6px;height:9px;border-radius:50% 50% 50% 50%/60% 60% 40% 40%;background:#60a5fa;animation:mvdrip 2.8s ease-in infinite}
                .mv-nube .d1{left:30%}
                .mv-nube .d2{left:64%;animation-delay:1.4s}
                @keyframes mvdrip{0%{opacity:0;transform:translateY(0)}30%{opacity:1}100%{opacity:0;transform:translateY(16px)}}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_hexa",
            name = "Hexa · Preciso",
            category = LibraryCategory.AVATARS.name,
            description = "Cabeza hexagonal, cuadrícula de píxeles en el visor y marcas de calibración. Personalidad: preciso.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-hexa"><div class="head"><span class="grid"></span><span class="eye l"></span><span class="eye r"></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-hexa{width:100px;height:96px}
                .mv-hexa .head{position:relative;width:100%;height:100%;clip-path:polygon(25% 3%,75% 3%,100% 50%,75% 97%,25% 97%,0 50%);background:linear-gradient(155deg,#c7d2fe,#4338ca 80%);display:grid;place-items:center}
                .mv-hexa .grid{position:absolute;inset:18%;background-image:linear-gradient(rgba(255,255,255,.14) 1px,transparent 1px),linear-gradient(90deg,rgba(255,255,255,.14) 1px,transparent 1px);background-size:9px 9px}
                .mv-hexa .eye{position:absolute;top:44%;width:10px;height:10px;background:#1e1b4b;box-shadow:0 0 10px rgba(199,210,254,.9);animation:mvhex 3.2s steps(1) infinite}
                .mv-hexa .eye.l{left:30%}.mv-hexa .eye.r{right:30%}
                @keyframes mvhex{0%,88%,100%{transform:scale(1)}92%{transform:scale(.2)}}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_sprout",
            name = "Sprout · Optimista",
            category = LibraryCategory.AVATARS.name,
            description = "Un brote verde le crece en la cabeza y crece un poco más cada ciclo. Personalidad: optimista.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-sprout"><span class="stem"><i class="leaf l"></i><i class="leaf r"></i></span><div class="head"><span class="eye l"></span><span class="eye r"></span><span class="m"></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-sprout{position:relative;width:96px;height:104px;margin-top:14px}
                .mv-sprout .head{position:absolute;bottom:0;left:0;right:0;height:88px;border-radius:50%;background:radial-gradient(125% 125% at 30% 20%,#bbf7d0,#15803d 80%);box-shadow:inset 0 -6px 14px rgba(5,46,22,.45),inset 0 4px 10px rgba(255,255,255,.5),0 12px 22px rgba(21,128,61,.32);animation:mvgrow 4s ease-in-out infinite}
                @keyframes mvgrow{0%,100%{transform:scale(1)}50%{transform:scale(1.03)}}
                .mv-sprout .eye{position:absolute;top:36%;width:10px;height:12px;border-radius:50%;background:#052e16}
                .mv-sprout .eye.l{left:27%}.mv-sprout .eye.r{right:27%}
                .mv-sprout .m{position:absolute;bottom:22%;left:50%;width:18px;height:9px;margin-left:-9px;border-radius:0 0 18px 18px;background:#052e16}
                .mv-sprout .stem{position:absolute;top:0;left:50%;width:3px;height:20px;margin-left:-1.5px;background:#166534;border-radius:2px}
                .mv-sprout .leaf{position:absolute;width:13px;height:9px;background:#4ade80;border-radius:60% 40% 55% 45%;transform-origin:100% 100%;animation:mvleaf 3.4s ease-in-out infinite}
                .mv-sprout .leaf.l{top:-4px;left:-12px;transform:rotate(-24deg);border-radius:40% 60% 45% 55%}
                .mv-sprout .leaf.r{top:-8px;left:0;border-radius:60% 40% 45% 55%;animation-delay:.6s}
                @keyframes mvleaf{0%,100%{transform:rotate(-18deg)}50%{transform:rotate(10deg)}}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_mono",
            name = "Mono · Minimalista",
            category = LibraryCategory.AVATARS.name,
            description = "Solo dos puntos y una línea. Todo lo que no está también comunica. Personalidad: minimalista.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-mono"><div class="head"><span class="eye l"></span><span class="eye r"></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-mono{width:96px;height:96px}
                .mv-mono .head{position:relative;width:100%;height:100%;border-radius:50%;background:#0f172a;box-shadow:inset 0 0 0 1px rgba(255,255,255,.1),0 12px 22px rgba(15,23,42,.4);display:flex;align-items:center;justify-content:center;gap:22px}
                .mv-mono .eye{width:9px;height:9px;border-radius:50%;background:#f8fafc;animation:mvmono 5s ease-in-out infinite}
                .mv-mono .eye.r{animation-delay:.15s}
                @keyframes mvmono{0%,88%,100%{transform:translateY(0);opacity:1}92%{transform:translateY(-2px);opacity:.2}94%{transform:translateY(0);opacity:1}}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_tank",
            name = "Tank · Protector",
            category = LibraryCategory.AVATARS.name,
            description = "Casco con visera, hombreras y respiración pesada marcada por el visor. Personalidad: protector.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-tank"><div class="head"><span class="visor"><i></i><i></i></span></div><span class="sh l"></span><span class="sh r"></span></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-tank{position:relative;width:104px;height:96px}
                .mv-tank .head{position:absolute;inset:0;border-radius:40% 40% 34% 34%;background:linear-gradient(160deg,#6b7280,#111827 82%);box-shadow:inset 0 -8px 16px rgba(0,0,0,.65),inset 0 4px 10px rgba(255,255,255,.35),0 12px 22px rgba(17,24,39,.5)}
                .mv-tank .visor{position:absolute;top:30%;left:12%;right:12%;height:26%;border-radius:8px;background:#0b1220;display:flex;align-items:center;justify-content:space-around;overflow:hidden}
                .mv-tank .visor i{width:16px;height:5px;border-radius:2px;background:#f87171;box-shadow:0 0 10px rgba(248,113,113,.8);animation:mvarmor 4.2s ease-in-out infinite}
                .mv-tank .sh{position:absolute;bottom:2%;width:26px;height:16px;border-radius:8px;background:#1f2937;box-shadow:inset 0 2px 0 rgba(255,255,255,.15)}
                .mv-tank .sh.l{left:-10px}
                .mv-tank .sh.r{right:-10px}
                @keyframes mvarmor{0%,100%{opacity:.75}50%{opacity:1}}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_piu",
            name = "Piu · Parlanchín",
            category = LibraryCategory.AVATARS.name,
            description = "Boca que se abre y cierra sin parar, ojos que saltan y sombrero de fiesta. Personalidad: parlanchín.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-piu"><span class="hat"></span><div class="head"><span class="eye l"></span><span class="eye r"></span><span class="m"></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-piu{position:relative;width:96px;height:106px;margin-top:12px}
                .mv-piu .head{position:absolute;bottom:0;left:0;right:0;height:88px;border-radius:50%;background:radial-gradient(125% 125% at 30% 20%,#fde047,#ca8a04 80%);box-shadow:inset 0 -6px 14px rgba(66,32,6,.45),inset 0 4px 10px rgba(255,255,255,.55),0 12px 22px rgba(202,138,4,.35);animation:mvjump 1.9s ease-in-out infinite}
                @keyframes mvjump{0%,100%{transform:translateY(0)}50%{transform:translateY(-5px)}}
                .mv-piu .eye{position:absolute;top:32%;width:11px;height:11px;border-radius:50%;background:#422006;animation:mvwide 2.4s ease-in-out infinite}
                .mv-piu .eye.l{left:27%}.mv-piu .eye.r{right:27%}
                @keyframes mvwide{0%,100%{transform:scale(1)}50%{transform:scale(1.25)}}
                .mv-piu .m{position:absolute;bottom:18%;left:50%;width:22px;height:14px;margin-left:-11px;border-radius:50%;background:#422006;animation:mvtalk .52s ease-in-out infinite}
                @keyframes mvtalk{0%,100%{height:5px;margin-top:0}50%{height:14px}}
                .mv-piu .hat{position:absolute;top:-2px;left:50%;width:26px;height:30px;margin-left:-13px;background:linear-gradient(160deg,#f472b6,#be185d);clip-path:polygon(50% 0,100% 100%,0 100%)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_calm",
            name = "Calm · Zen",
            category = LibraryCategory.AVATARS.name,
            description = "Exactamente cero prisa: un halo que respira y una sonrisa mínima. Personalidad: zen.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-calm"><span class="halo"></span><div class="head"><span class="eye l"></span><span class="eye r"></span><span class="m"></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-calm{position:relative;width:104px;height:104px;display:grid;place-items:center}
                .mv-calm .halo{position:absolute;inset:0;border-radius:50%;background:radial-gradient(circle,rgba(45,212,191,.35),transparent 68%);animation:mvhalo 5s ease-in-out infinite}
                @keyframes mvhalo{0%,100%{transform:scale(.94);opacity:.65}50%{transform:scale(1.06);opacity:1}}
                .mv-calm .head{position:relative;width:82px;height:82px;border-radius:50%;background:linear-gradient(160deg,#99f6e4,#0f766e 80%);box-shadow:inset 0 -6px 12px rgba(4,47,46,.5),inset 0 4px 10px rgba(255,255,255,.5)}
                .mv-calm .eye{position:absolute;top:42%;width:14px;height:5px;border-top-left-radius:12px;border-top-right-radius:12px;border:2.5px solid #042f2e;border-bottom:0}
                .mv-calm .eye.l{left:24%;transform:rotate(-5deg)}
                .mv-calm .eye.r{right:24%;transform:rotate(5deg)}
                .mv-calm .m{position:absolute;bottom:26%;left:50%;width:16px;height:8px;margin-left:-8px;border-radius:0 0 16px 16px;background:#042f2e}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_spark",
            name = "Spark · Impaciente",
            category = LibraryCategory.AVATARS.name,
            description = "Pies que dan golpecitos, ojos que van de un lado a otro y antena que vibra. Personalidad: impaciente.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-spark"><span class="ant"></span><div class="head"><span class="eye l"></span><span class="eye r"></span><span class="m"></span></div><span class="foot l"></span><span class="foot r"></span></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-spark{position:relative;width:96px;height:110px;margin-top:10px}
                .mv-spark .head{position:absolute;top:0;left:0;right:0;height:92px;border-radius:48%;background:radial-gradient(125% 125% at 30% 20%,#fef08a,#ea580c 82%);box-shadow:inset 0 -6px 14px rgba(67,20,7,.45),inset 0 4px 10px rgba(255,255,255,.5),0 12px 22px rgba(234,88,12,.35)}
                .mv-spark .eye{position:absolute;top:36%;width:12px;height:12px;border-radius:50%;background:#431407;animation:mvlook 1.6s ease-in-out infinite}
                .mv-spark .eye.l{left:24%}.mv-spark .eye.r{right:24%;animation-delay:.1s}
                @keyframes mvlook{0%,100%{transform:translateX(-3px)}50%{transform:translateX(3px)}}
                .mv-spark .m{position:absolute;bottom:22%;left:50%;width:20px;height:6px;margin-left:-10px;border-radius:3px;background:#431407}
                .mv-spark .ant{position:absolute;top:-10px;left:50%;width:3px;height:14px;margin-left:-1.5px;background:#9a3412;border-radius:2px;transform-origin:50% 100%;animation:mvshake .5s ease-in-out infinite}
                @keyframes mvshake{0%,100%{transform:rotate(-8deg)}50%{transform:rotate(8deg)}}
                .mv-spark .foot{position:absolute;bottom:0;width:20px;height:9px;border-radius:6px;background:#9a3412;animation:mvtap .7s ease-in-out infinite}
                .mv-spark .foot.l{left:16%}
                .mv-spark .foot.r{right:16%;animation-delay:.35s}
                @keyframes mvtap{0%,100%{transform:translateY(0)}50%{transform:translateY(-4px)}}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_kappa",
            name = "Kappa · Misterioso",
            category = LibraryCategory.AVATARS.name,
            description = "Capa con capucha, ojos que brillan en la oscuridad y ninguna boca. Nunca dice nada. Personalidad: misterioso.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-kappa"><span class="hood"></span><div class="head"><span class="eye l"></span><span class="eye r"></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-kappa{position:relative;width:100px;height:104px;margin-top:8px}
                .mv-kappa .hood{position:absolute;inset:0;background:linear-gradient(165deg,#312e81,#0b0a1f 78%);clip-path:polygon(50% 0,100% 26%,88% 100%,12% 100%,0 26%)}
                .mv-kappa .head{position:absolute;top:24%;left:22%;right:22%;height:44%;border-radius:50% 50% 44% 44%;background:radial-gradient(circle at 50% 30%,#141334,#07061a 80%);box-shadow:inset 0 0 18px rgba(129,140,248,.35)}
                .mv-kappa .eye{position:absolute;top:42%;width:11px;height:5px;border-radius:99px;background:#a5b4fc;box-shadow:0 0 12px #818cf8;animation:mvglow 3.6s ease-in-out infinite}
                .mv-kappa .eye.l{left:20%}.mv-kappa .eye.r{right:20%;animation-delay:.5s}
                @keyframes mvglow{0%,100%{opacity:.55}50%{opacity:1}}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_orbit",
            name = "Orbit · Explorador",
            category = LibraryCategory.AVATARS.name,
            description = "Un satélite le da vueltas a la cabeza. Nunca deja de buscar. Personalidad: explorador.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-orbit"><span class="ring"><i></i></span><div class="head"><span class="eye l"></span><span class="eye r"></span><span class="m"></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-orbit{position:relative;width:112px;height:112px;display:grid;place-items:center}
                .mv-orbit .head{position:relative;width:84px;height:84px;border-radius:50%;background:radial-gradient(125% 125% at 30% 20%,#a5f3fc,#0369a1 82%);box-shadow:inset 0 -6px 14px rgba(3,44,68,.5),inset 0 4px 10px rgba(255,255,255,.5)}
                .mv-orbit .eye{position:absolute;top:38%;width:11px;height:11px;border-radius:50%;background:#082f49;box-shadow:inset 0 0 0 2px #e0f2fe}
                .mv-orbit .eye.l{left:26%}.mv-orbit .eye.r{right:26%}
                .mv-orbit .m{position:absolute;bottom:24%;left:50%;width:16px;height:8px;margin-left:-8px;border-radius:0 0 16px 16px;background:#082f49}
                .mv-orbit .ring{position:absolute;inset:0;border:1px dashed rgba(165,243,252,.5);border-radius:50%;animation:mvspin 7s linear infinite}
                @keyframes mvspin{to{transform:rotate(360deg)}}
                .mv-orbit .ring i{position:absolute;top:-5px;left:50%;width:10px;height:10px;margin-left:-5px;border-radius:50%;background:#fde047;box-shadow:0 0 10px #fde047}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_foxy",
            name = "Foxy · Astuto",
            category = LibraryCategory.AVATARS.name,
            description = "Orejas puntiagudas, ojos entrecerrados y sonrisa torcida. Sabe algo que tú no. Personalidad: astuto.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-foxy"><span class="ear l"></span><span class="ear r"></span><div class="head"><span class="eye l"></span><span class="eye r"></span><span class="m"></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-foxy{position:relative;width:104px;height:104px;margin-top:16px}
                .mv-foxy .head{position:absolute;bottom:0;left:0;right:0;height:88px;border-radius:50%;background:radial-gradient(125% 125% at 30% 20%,#fed7aa,#c2410c 82%);box-shadow:inset 0 -6px 14px rgba(67,20,7,.45),inset 0 4px 10px rgba(255,255,255,.45),0 12px 22px rgba(194,65,12,.32)}
                .mv-foxy .ear{position:absolute;top:0;width:34px;height:34px;background:#c2410c;clip-path:polygon(50% 0,100% 100%,0 100%)}
                .mv-foxy .ear.l{left:8%;transform:rotate(-14deg)}
                .mv-foxy .ear.r{right:8%;transform:rotate(14deg)}
                .mv-foxy .ear.l::after,.mv-foxy .ear.r::after{content:"";position:absolute;top:9px;left:9px;width:16px;height:20px;background:#fed7aa;clip-path:polygon(50% 0,100% 100%,0 100%)}
                .mv-foxy .eye{position:absolute;top:40%;width:15px;height:6px;border-radius:8px;background:#431407}
                .mv-foxy .eye.l{left:23%;transform:rotate(-16deg)}
                .mv-foxy .eye.r{right:23%;transform:rotate(16deg)}
                .mv-foxy .m{position:absolute;bottom:24%;left:50%;width:22px;height:8px;margin-left:-11px;border-radius:0 0 6px 14px;background:#431407;transform:rotate(-6deg)}
            """.trimIndent(),
            jsSnippet = ""
        ),

        LibraryComponent(
            id = "g6_bluey",
            name = "Bluey · Sereno",
            category = LibraryCategory.AVATARS.name,
            description = "Ojos grandes con brillo y un aura de agua que sube y baja muy despacio. Personalidad: sereno.",
            variantTag = "Robot",
            targetPlatform = ComponentTargetPlatform.WEB_AND_APK,
            starterTemplate = true,
            htmlSnippet = """
                <div class="mv-bluey"><span class="aura"></span><div class="head"><span class="eye l"><i></i></span><span class="eye r"><i></i></span><span class="m"></span></div></div>
            """.trimIndent(),
            cssSnippet = """
                .mv-bluey{position:relative;width:104px;height:104px;display:grid;place-items:center}
                .mv-bluey .aura{position:absolute;inset:-6px;border-radius:50%;background:conic-gradient(from 210deg,rgba(56,189,248,.55),transparent 45%,rgba(129,140,248,.45));filter:blur(7px);animation:mvaura 6.5s linear infinite}
                @keyframes mvaura{to{transform:rotate(360deg)}}
                .mv-bluey .head{position:relative;width:80px;height:80px;border-radius:50%;background:linear-gradient(160deg,#bfdbfe,#1d4ed8 82%);box-shadow:inset 0 -6px 12px rgba(12,32,86,.5),inset 0 4px 10px rgba(255,255,255,.55)}
                .mv-bluey .eye{position:absolute;top:34%;width:14px;height:16px;border-radius:50%;background:#0c2056}
                .mv-bluey .eye.l{left:24%}.mv-bluey .eye.r{right:24%}
                .mv-bluey .eye i{position:absolute;top:3px;left:3px;width:5px;height:5px;border-radius:50%;background:#fff;opacity:.92}
                .mv-bluey .m{position:absolute;bottom:24%;left:50%;width:14px;height:7px;margin-left:-7px;border-radius:0 0 14px 14px;background:#0c2056}
            """.trimIndent(),
            jsSnippet = ""
        ),

    )

    val all: List<LibraryComponent> = robotAvatars
}
