package com.example.reminder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.data.preferences.UserPreferencesRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class DuaReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action != ACTION_SHOW_DUA) return
        val pendingResult = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val prefs = UserPreferencesRepository(context.applicationContext).preferences.first()
                val isQuiet = QuietHoursUtils.isNowQuiet(
                    enabled = prefs.quietHoursEnabled,
                    startHour = prefs.quietStartHour,
                    endHour = prefs.quietEndHour
                )
                if (prefs.remindersEnabled && !isQuiet && DuaReminderHelper.hasNotificationPermission(context)) {
                    DuaReminderHelper.showDuaNotification(context.applicationContext)
                }
            } finally {
                pendingResult.finish()
            }
        }
    }

    companion object {
        const val ACTION_SHOW_DUA = "com.aistudio.kanzaldua.ACTION_SHOW_DUA_REMINDER"
    }
}

class BootCompletedReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action != Intent.ACTION_BOOT_COMPLETED) return
        val pendingResult = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val prefs = UserPreferencesRepository(context.applicationContext).preferences.first()
                if (prefs.remindersEnabled && DuaReminderHelper.hasNotificationPermission(context)) {
                    DuaReminderScheduler.schedule(context.applicationContext, prefs.reminderInterval)
                }
            } finally {
                pendingResult.finish()
            }
        }
    }
}
