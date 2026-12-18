package com.contentcontrolcenter.core.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.contentcontrolcenter.core.domain.model.AppCalendar
import com.contentcontrolcenter.core.domain.model.AppCurrency
import com.contentcontrolcenter.core.domain.model.AppLanguage
import com.contentcontrolcenter.core.domain.model.UserSettings
import com.contentcontrolcenter.core.domain.repository.PreferencesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_settings")

class PreferencesRepositoryImpl(private val context: Context) : PreferencesRepository {

    private object Keys {
        val LANGUAGE = stringPreferencesKey("language")
        val CALENDAR = stringPreferencesKey("calendar")
        val CURRENCY = stringPreferencesKey("currency")
        val IS_DARK_THEME = booleanPreferencesKey("is_dark_theme")
        val IS_ONBOARDING_COMPLETED = booleanPreferencesKey("is_onboarding_completed")
        val IS_SECURITY_LOCK_ENABLED = booleanPreferencesKey("is_security_lock_enabled")
    }

    override fun getUserSettings(): Flow<UserSettings> {
        return context.dataStore.data.map { prefs ->
            UserSettings(
                language = AppLanguage.fromCode(prefs[Keys.LANGUAGE] ?: AppLanguage.PERSIAN.code),
                calendar = AppCalendar.fromCode(prefs[Keys.CALENDAR] ?: AppCalendar.SOLAR_HIJRI.code),
                currency = AppCurrency.fromCode(prefs[Keys.CURRENCY] ?: AppCurrency.TOMAN.code),
                isDarkTheme = prefs[Keys.IS_DARK_THEME] ?: true,
                isOnboardingCompleted = prefs[Keys.IS_ONBOARDING_COMPLETED] ?: false,
                isSecurityLockEnabled = prefs[Keys.IS_SECURITY_LOCK_ENABLED] ?: false
            )
        }
    }

    override suspend fun updateLanguage(language: AppLanguage) {
        context.dataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = language.code
        }
    }

    override suspend fun updateCalendar(calendar: AppCalendar) {
        context.dataStore.edit { prefs ->
            prefs[Keys.CALENDAR] = calendar.code
        }
    }

    override suspend fun updateCurrency(currency: AppCurrency) {
        context.dataStore.edit { prefs ->
            prefs[Keys.CURRENCY] = currency.code
        }
    }

    override suspend fun updateDarkTheme(isDark: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.IS_DARK_THEME] = isDark
        }
    }

    override suspend fun setOnboardingCompleted(completed: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.IS_ONBOARDING_COMPLETED] = completed
        }
    }
}
