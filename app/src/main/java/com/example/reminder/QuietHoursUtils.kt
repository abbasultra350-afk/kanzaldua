package com.example.reminder

import java.util.Calendar

object QuietHoursUtils {

    fun isWithinQuietHours(
        hourOfDay: Int,
        enabled: Boolean,
        startHour: Int,
        endHour: Int
    ): Boolean {
        if (!enabled) return false
        val h = hourOfDay.mod(24)
        val start = startHour.mod(24)
        val end = endHour.mod(24)
        if (start == end) return false
        return if (start < end) {
            h in start until end
        } else {
            // Overnight range, e.g., 22 -> 7
            h >= start || h < end
        }
    }

    fun isNowQuiet(enabled: Boolean, startHour: Int, endHour: Int): Boolean {
        val currentHour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        return isWithinQuietHours(currentHour, enabled, startHour, endHour)
    }

    fun formatArabicHour(hourOfDay: Int): String {
        val h = hourOfDay.mod(24)
        return when (h) {
            0 -> "12:00 ص"
            in 1..11 -> "$h:00 ص"
            12 -> "12:00 م"
            else -> "${h - 12}:00 م"
        }
    }
}
