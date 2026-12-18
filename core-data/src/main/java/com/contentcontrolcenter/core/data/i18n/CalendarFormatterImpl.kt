package com.contentcontrolcenter.core.data.i18n

import com.contentcontrolcenter.core.domain.i18n.CalendarFormatter
import com.contentcontrolcenter.core.domain.i18n.JalaliCalendarHelper
import com.contentcontrolcenter.core.domain.model.AppCalendar
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CalendarFormatterImpl : CalendarFormatter {

    override fun formatDate(timestampMillis: Long, calendar: AppCalendar, formatPattern: String?): String {
        return when (calendar) {
            AppCalendar.SOLAR_HIJRI -> {
                val jDate = JalaliCalendarHelper.fromTimestampMillis(timestampMillis)
                "${jDate.day} ${jDate.monthName} ${jDate.year}"
            }
            AppCalendar.GREGORIAN -> {
                val sdf = SimpleDateFormat(formatPattern ?: "dd MMM yyyy", Locale.ENGLISH)
                sdf.format(Date(timestampMillis))
            }
        }
    }

    override fun parseDateToMillis(dateString: String, calendar: AppCalendar): Long? {
        return try {
            val sdf = SimpleDateFormat("yyyy/MM/dd", Locale.ENGLISH)
            sdf.parse(dateString)?.time
        } catch (e: Exception) {
            null
        }
    }

    override fun getCurrentYear(calendar: AppCalendar): Int {
        return when (calendar) {
            AppCalendar.SOLAR_HIJRI -> JalaliCalendarHelper.fromTimestampMillis(System.currentTimeMillis()).year
            AppCalendar.GREGORIAN -> {
                val cal = java.util.Calendar.getInstance()
                cal.get(java.util.Calendar.YEAR)
            }
        }
    }

    override fun getMonthNames(calendar: AppCalendar): List<String> {
        return when (calendar) {
            AppCalendar.SOLAR_HIJRI -> JalaliCalendarHelper.PERSIAN_MONTH_NAMES
            AppCalendar.GREGORIAN -> listOf(
                "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"
            )
        }
    }
}
