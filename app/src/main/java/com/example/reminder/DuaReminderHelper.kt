package com.example.reminder

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.MainActivity
import com.example.R
import com.example.data.model.DuaEntity
import com.example.data.model.SourceType
import com.example.data.seed.DuaSeedData

object DuaReminderHelper {

    const val CHANNEL_ID = "kanz_dua_reminders_silent_v1"
    const val NOTIFICATION_ID = 7001
    const val EXTRA_DUA_ID = "extra_dua_id"

    private const val PREFS_NAME = "kanz_reminder_rotation"
    private const val KEY_NEXT_INDEX = "next_dua_index"

    fun hasNotificationPermission(context: Context): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            NotificationManagerCompat.from(context).areNotificationsEnabled()
        }
    }

    fun ensureNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
                ?: return
            val existing = manager.getNotificationChannel(CHANNEL_ID)
            if (existing != null) return

            val channel = NotificationChannel(
                CHANNEL_ID,
                context.getString(R.string.notif_channel_name),
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = context.getString(R.string.notif_channel_description)
                // Strictly silent: zero audio playback or ringtone per app design
                setSound(null, null)
                enableVibration(true)
                enableLights(true)
                setShowBadge(true)
            }
            manager.createNotificationChannel(channel)
        }
    }

    fun pickNextDua(context: Context): DuaEntity {
        val list = DuaSeedData.duas
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val index = prefs.getInt(KEY_NEXT_INDEX, 0).mod(list.size)
        prefs.edit().putInt(KEY_NEXT_INDEX, (index + 1) % list.size).apply()
        return list[index]
    }

    fun showDuaNotification(context: Context, dua: DuaEntity = pickNextDua(context)) {
        if (!hasNotificationPermission(context)) return
        ensureNotificationChannel(context)

        val openIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            putExtra(EXTRA_DUA_ID, dua.id)
        }
        val openPendingIntent = PendingIntent.getActivity(
            context,
            dua.id.hashCode(),
            openIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val sourceLine = when (dua.parsedSourceType) {
            SourceType.QURAN -> buildString {
                append(dua.sourceName)
                if (!dua.referenceDetail.isNullOrBlank()) append(" — ${dua.referenceDetail}")
            }
            SourceType.SUNNAH -> buildString {
                append(dua.sourceName)
                if (!dua.referenceDetail.isNullOrBlank()) append(" (${dua.referenceDetail})")
                if (!dua.hadithGrade.isNullOrBlank()) append(" • ${dua.hadithGrade}")
            }
            SourceType.GENERAL -> context.getString(R.string.general_disclaimer)
        }

        val shareText = buildString {
            appendLine(dua.title)
            appendLine()
            appendLine(dua.textVocalized)
            appendLine()
            appendLine("المصدر: $sourceLine")
            append("— عبر تطبيق كَنْزُ الدُّعَاءِ")
        }
        val shareIntent = Intent.createChooser(
            Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, dua.title)
                putExtra(Intent.EXTRA_TEXT, shareText)
            },
            context.getString(R.string.share_chooser_title)
        )
        val sharePendingIntent = PendingIntent.getActivity(
            context,
            dua.id.hashCode() + 17,
            shareIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val bigBody = "${dua.textVocalized}\n\n$sourceLine"

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_stat_kanz)
            .setContentTitle(dua.title)
            .setContentText(dua.textVocalized)
            .setSubText(context.getString(R.string.app_name))
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .setBigContentTitle(dua.title)
                    .bigText(bigBody)
                    .setSummaryText(dua.parsedSourceType.arabicLabel)
            )
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_REMINDER)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setSilent(true)
            .setAutoCancel(true)
            .setContentIntent(openPendingIntent)
            .addAction(0, context.getString(R.string.notif_action_read), openPendingIntent)
            .addAction(0, context.getString(R.string.notif_action_share), sharePendingIntent)
            .build()

        try {
            NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification)
        } catch (_: SecurityException) {
            // Permission may have been revoked between check and notify
        }
    }
}
