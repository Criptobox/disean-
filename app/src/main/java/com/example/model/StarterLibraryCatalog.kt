package com.example.model

import com.example.model.catalog.BottomBarsAndAvatarsCatalog
import com.example.model.catalog.CardsAndNavigationCatalog
import com.example.model.catalog.DashboardsAndWidgetsCatalog
import com.example.model.catalog.FormsAndLayoutsCatalog
import com.example.model.catalog.LoginAndButtonsCatalog
import com.example.model.catalog.TypographyAndHeroCatalog

object StarterLibraryCatalog {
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

    val countByCategory: Map<LibraryCategory, Int> by lazy {
        starterComponents.groupingBy { it.parsedCategory() }.eachCount()
    }
}
