package com.contentcontrolcenter.core.domain.repository

import com.contentcontrolcenter.core.domain.model.AppCalendar
import com.contentcontrolcenter.core.domain.model.AppCurrency
import com.contentcontrolcenter.core.domain.model.AppLanguage
import com.contentcontrolcenter.core.domain.model.UserSettings
import kotlinx.coroutines.flow.Flow

interface PreferencesRepository {
    fun getUserSettings(): Flow<UserSettings>
    suspend fun updateLanguage(language: AppLanguage)
    suspend fun updateCalendar(calendar: AppCalendar)
    suspend fun updateCurrency(currency: AppCurrency)
    suspend fun updateDarkTheme(isDark: Boolean)
    suspend fun setOnboardingCompleted(completed: Boolean)
}
