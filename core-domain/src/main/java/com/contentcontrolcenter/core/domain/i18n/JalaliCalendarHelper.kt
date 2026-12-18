package com.contentcontrolcenter.core.domain.i18n

import java.util.Calendar
import java.util.TimeZone

/**
 * Pure algorithmic conversion between Gregorian date and Solar Hijri (Jalali / Persian) calendar.
 */
object JalaliCalendarHelper {

    val PERSIAN_MONTH_NAMES = listOf(
        "فروردین", "اردیبهشت", "خرداد", "تیر", "مرداد", "شهریور",
        "مهر", "آبان", "آذر", "دی", "بهمن", "اسفند"
    )

    data class JalaliDate(val year: Int, val month: Int, val day: Int) {
        val monthName: String get() = PERSIAN_MONTH_NAMES.getOrElse(month - 1) { "" }
        override fun toString(): String = "%04d/%02d/%02d".format(year, month, day)
    }

    fun fromGregorian(gy: Int, gm: Int, gd: Int): JalaliDate {
        val gDaysInMonth = intArrayOf(0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334)
        var gy2 = if (gm > 2) gy + 1 else gy
        var gDayNo = 365 * gy + (gy2 + 3) / 4 - (gy2 + 99) / 100 + (gy2 + 399) / 400 - 80 + gd + gDaysInMonth[gm - 1]
        var jy = 979 + 33 * (gDayNo / 12053)
        gDayNo %= 12053
        jy += 4 * (gDayNo / 1461)
        gDayNo %= 1461
        if (gDayNo >= 366) {
            jy += (gDayNo - 1) / 365
            gDayNo = (gDayNo - 1) % 365
        }
        val jm = if (gDayNo < 186) 1 + gDayNo / 31 else 7 + (gDayNo - 186) / 30
        val jd = 1 + if (gDayNo < 186) gDayNo % 31 else (gDayNo - 186) % 30
        return JalaliDate(jy, jm, jd)
    }

    fun fromTimestampMillis(timestampMillis: Long): JalaliDate {
        val cal = Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply {
            timeInMillis = timestampMillis
        }
        return fromGregorian(
            cal.get(Calendar.YEAR),
            cal.get(Calendar.MONTH) + 1,
            cal.get(Calendar.DAY_OF_MONTH)
        )
    }

    fun format(timestampMillis: Long): String {
        val jDate = fromTimestampMillis(timestampMillis)
        return "${jDate.day} ${jDate.monthName} ${jDate.year}"
    }
}
