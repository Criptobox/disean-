package com.example.model

import com.example.model.catalog.AppScreensCatalog
import com.example.model.catalog.BottomBarsAndAvatarsCatalog
import com.example.model.catalog.CardsAndNavigationCatalog
import com.example.model.catalog.DesignStyleCatalog
import com.example.model.catalog.ExpandedDesignCatalog
import com.example.model.catalog.DashboardsAndWidgetsCatalog
import com.example.model.catalog.FormsAndLayoutsCatalog
import com.example.model.catalog.GlassAndRoundCatalog
import com.example.model.catalog.MascotAvatarsCatalog
import com.example.model.catalog.LoginAndButtonsCatalog
import com.example.model.catalog.PremiumDesignCatalog
import com.example.model.catalog.TypographyAndHeroCatalog

/**
 * Fuente única del catálogo del sistema.
 *
 * Generación 1: 120 piezas de arranque (6 archivos `*Catalog.kt`).
 * Generación 2: 120 piezas Premium (PremiumDesignCatalog), con prefijo `g2-`.
 * Generación 3: 60 piezas de estilo (DesignStyleCatalog), con prefijo `g3-`
 *               y 8 lenguajes visuales: Glass, Neón, Brutalista, Pastel,
 *               Editorial, Orgánico, Retro y Terminal.
 * Generación 4: 300 piezas (ExpandedDesignCatalog), 25 por categoría, de la
 *               combinación sistemática de 5 estructuras x 5 pieles.
 * Total: 695 diseños. 50 en cada una de las 12 categorías clásicas, más la categoría
 * propia «Pantallas de App» con 20 pantallas completas, 25 piezas de cristal y 25
 * avatares robot animados.
 *
 * Este objeto es el único punto de entrada: lo usan la semilla de Room
 * (StudioRepository.seedCatalogIfNeeded) y los contadores de la UI, así que
 * añadir un diseño nuevo en cualquier catálogo se refleja en toda la app.
 */
object StarterLibraryCatalog {

    /** Diseños de la primera generación (120). */
    val starterComponents: List<LibraryComponent> = buildList {
        addAll(TypographyAndHeroCatalog.typographyDesigns)
        addAll(LoginAndButtonsCatalog.loginDesigns)
        addAll(LoginAndButtonsCatalog.buttonDesigns)
        addAll(BottomBarsAndAvatarsCatalog.bottomBarDesigns)
        addAll(BottomBarsAndAvatarsCatalog.avatarDesigns)
        addAll(CardsAndNavigationCatalog.cardDesigns)
        addAll(TypographyAndHeroCatalog.heroDesigns)
        addAll(CardsAndNavigationCatalog.navigationDesigns)
        addAll(FormsAndLayoutsCatalog.formDesigns)
        addAll(FormsAndLayoutsCatalog.layoutDesigns)
        addAll(DashboardsAndWidgetsCatalog.dashboardDesigns)
        addAll(DashboardsAndWidgetsCatalog.widgetDesigns)
    }

    /** Diseños de la segunda generación (120, 10 por categoría). */
    val premiumComponents: List<LibraryComponent> = PremiumDesignCatalog.all

    /** Diseños de la tercera generación (60, 5 por categoría, 8 estilos visuales). */
    val styleComponents: List<LibraryComponent> = DesignStyleCatalog.all

    /** Diseños de la cuarta generación (300: 5 estructuras x 5 pieles por categoría). */
    val expandedComponents: List<LibraryComponent> = ExpandedDesignCatalog.all

    /** Piezas de cristal (25, `backdrop-filter` real) y esquinas muy redondeadas (25). */
    val glassComponents: List<LibraryComponent> = GlassAndRoundCatalog.all

    /** Veinticinco avatares robot animados, cada uno con su propia personalidad. */
    val robotComponents: List<LibraryComponent> = MascotAvatarsCatalog.all

    /** Veinte pantallas completas de app móvil (categoría dedicada). */
    val appScreenComponents: List<LibraryComponent> = AppScreensCatalog.all

    /** Catálogo completo: 695 piezas listas para sembrar en la biblioteca. */
    val starterComponentsAll: List<LibraryComponent> =
        starterComponents + premiumComponents + styleComponents + expandedComponents +
            glassComponents + robotComponents + appScreenComponents

    val totalCount: Int get() = starterComponentsAll.size

    val countByCategory: Map<LibraryCategory, Int> by lazy {
        starterComponentsAll.groupingBy { it.parsedCategory() }.eachCount()
    }

    /** Piezas de una categoría concreta, sin importar la generación. */
    fun byCategory(category: LibraryCategory): List<LibraryComponent> =
        starterComponentsAll.filter { it.parsedCategory() == category }
}
