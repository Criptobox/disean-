package com.example.model

import com.example.model.catalog.BottomBarsAndAvatarsCatalog
import com.example.model.catalog.CardsAndNavigationCatalog
import com.example.model.catalog.DashboardsAndWidgetsCatalog
import com.example.model.catalog.FormsAndLayoutsCatalog
import com.example.model.catalog.LoginAndButtonsCatalog
import com.example.model.catalog.PremiumDesignCatalog
import com.example.model.catalog.TypographyAndHeroCatalog

/**
 * Fuente única del catálogo del sistema.
 *
 * Generación 1: 120 piezas de arranque (6 archivos `*Catalog.kt`).
 * Generación 2: 120 piezas Premium (PremiumDesignCatalog), con prefijo `g2-`.
 * Total: 240 diseños, 20 por categoría.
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

    /** Catálogo completo: 240 piezas listas para sembrar en la biblioteca. */
    val starterComponentsAll: List<LibraryComponent> = starterComponents + premiumComponents

    val totalCount: Int get() = starterComponentsAll.size

    val countByCategory: Map<LibraryCategory, Int> by lazy {
        starterComponentsAll.groupingBy { it.parsedCategory() }.eachCount()
    }

    /** Piezas de una categoría concreta, sin importar la generación. */
    fun byCategory(category: LibraryCategory): List<LibraryComponent> =
        starterComponentsAll.filter { it.parsedCategory() == category }
}
