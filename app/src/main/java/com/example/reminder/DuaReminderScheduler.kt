package com.example.reminder

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.SystemClock
import com.example.data.model.ReminderInterval

object DuaReminderScheduler {

    private const val REQUEST_CODE = 8401

    private fun reminderPendingIntent(context: Context): PendingIntent {
        val intent = Intent(context, DuaReminderReceiver::class.java).apply {
            action = DuaReminderReceiver.ACTION_SHOW_DUA
        }
        return PendingIntent.getBroadcast(
            context,
            REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    fun schedule(context: Context, interval: ReminderInterval) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
        DuaReminderHelper.ensureNotificationChannel(context)

        val pendingIntent = reminderPendingIntent(context)
        alarmManager.cancel(pendingIntent)

        val triggerAt = SystemClock.elapsedRealtime() + interval.intervalMillis
        alarmManager.setInexactRepeating(
            AlarmManager.ELAPSED_REALTIME_WAKEUP,
            triggerAt,
            interval.intervalMillis,
            pendingIntent
        )
    }

    fun cancel(context: Context) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
        alarmManager.cancel(reminderPendingIntent(context))
    }
}
