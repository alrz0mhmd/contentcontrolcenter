package com.contentcontrolcenter.app.ui.navigation

sealed interface AppScreen {
    data object Splash : AppScreen
    data object Onboarding : AppScreen
    data object MainShell : AppScreen
}
