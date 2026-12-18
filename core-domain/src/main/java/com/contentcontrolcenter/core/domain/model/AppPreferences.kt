package com.contentcontrolcenter.core.domain.model

enum class AppLanguage(val code: String, val displayName: String, val isRtl: Boolean) {
    PERSIAN("fa", "فارسی", true),
    ENGLISH("en", "English", false);

    companion object {
        fun fromCode(code: String): AppLanguage {
            return entries.find { it.code.equals(code, ignoreCase = true) } ?: PERSIAN
        }
    }
}

enum class AppCalendar(val code: String, val displayName: String) {
    SOLAR_HIJRI("solar", "خورشیدی (هجری شمسی)"),
    GREGORIAN("gregorian", "میلادی");

    companion object {
        fun fromCode(code: String): AppCalendar {
            return entries.find { it.code.equals(code, ignoreCase = true) } ?: SOLAR_HIJRI
        }
    }
}

enum class AppCurrency(val code: String, val symbol: String, val displayName: String) {
    RIAL("IRR", "ریال", "ریال (Iran Rial)"),
    TOMAN("IRT", "تومان", "تومان (Iran Toman)"),
    DOLLAR("USD", "$", "دلار (US Dollar)");

    companion object {
        fun fromCode(code: String): AppCurrency {
            return entries.find { it.code.equals(code, ignoreCase = true) } ?: TOMAN
        }
    }
}

data class UserSettings(
    val language: AppLanguage = AppLanguage.PERSIAN,
    val calendar: AppCalendar = AppCalendar.SOLAR_HIJRI,
    val currency: AppCurrency = AppCurrency.TOMAN,
    val isDarkTheme: Boolean = true,
    val isOnboardingCompleted: Boolean = false,
    val isSecurityLockEnabled: Boolean = false
)
