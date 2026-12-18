package com.contentcontrolcenter.core.domain.i18n

import com.contentcontrolcenter.core.domain.model.AppCalendar
import com.contentcontrolcenter.core.domain.model.AppCurrency
import com.contentcontrolcenter.core.domain.model.AppLanguage

interface CalendarFormatter {
    fun formatDate(timestampMillis: Long, calendar: AppCalendar, formatPattern: String? = null): String
    fun parseDateToMillis(dateString: String, calendar: AppCalendar): Long?
    fun getCurrentYear(calendar: AppCalendar): Int
    fun getMonthNames(calendar: AppCalendar): List<String>
}

interface CurrencyFormatter {
    fun formatAmount(amount: Double, currency: AppCurrency, showSymbol: Boolean = true): String
    fun convertCurrency(amount: Double, from: AppCurrency, to: AppCurrency, exchangeRate: Double = 1.0): Double
}

interface LocalizationManager {
    fun applyLanguage(language: AppLanguage)
    fun isRtl(language: AppLanguage): Boolean
    fun formatCurrency(amount: Double, currency: AppCurrency): String
    fun formatDate(timestampMillis: Long, calendar: AppCalendar): String
}
