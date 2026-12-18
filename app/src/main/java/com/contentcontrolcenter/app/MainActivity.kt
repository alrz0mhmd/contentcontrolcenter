package com.contentcontrolcenter.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import com.contentcontrolcenter.app.ui.navigation.AppScreen
import com.contentcontrolcenter.app.ui.onboarding.OnboardingScreen
import com.contentcontrolcenter.app.ui.shell.MainShellScreen
import com.contentcontrolcenter.app.ui.splash.SplashScreen
import com.contentcontrolcenter.core.data.repository.PreferencesRepositoryImpl
import com.contentcontrolcenter.core.domain.model.UserSettings
import com.contentcontrolcenter.core.ui.theme.ContentControlCenterTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val preferencesRepository = PreferencesRepositoryImpl(applicationContext)

        setContent {
            val userSettingsFlow = remember { preferencesRepository.getUserSettings() }
            val userSettings by userSettingsFlow.collectAsState(initial = UserSettings())
            val scope = rememberCoroutineScope()

            var currentScreen by remember { mutableStateOf<AppScreen>(AppScreen.Splash) }

            val layoutDirection = if (userSettings.language.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr

            CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
                ContentControlCenterTheme(darkTheme = userSettings.isDarkTheme) {
                    when (currentScreen) {
                        is AppScreen.Splash -> {
                            SplashScreen(
                                isOnboardingCompleted = userSettings.isOnboardingCompleted,
                                onNavigateToOnboarding = { currentScreen = AppScreen.Onboarding },
                                onNavigateToMain = { currentScreen = AppScreen.MainShell }
                            )
                        }
                        is AppScreen.Onboarding -> {
                            OnboardingScreen(
                                onSavePreferences = { lang, cal, curr ->
                                    scope.launch {
                                        preferencesRepository.updateLanguage(lang)
                                        preferencesRepository.updateCalendar(cal)
                                        preferencesRepository.updateCurrency(curr)
                                        preferencesRepository.setOnboardingCompleted(true)
                                        currentScreen = AppScreen.MainShell
                                    }
                                }
                            )
                        }
                        is AppScreen.MainShell -> {
                            MainShellScreen(
                                userSettings = userSettings,
                                onToggleTheme = { isDark ->
                                    scope.launch {
                                        preferencesRepository.updateDarkTheme(isDark)
                                    }
                                },
                                onToggleLanguage = { lang ->
                                    scope.launch {
                                        preferencesRepository.updateLanguage(lang)
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
