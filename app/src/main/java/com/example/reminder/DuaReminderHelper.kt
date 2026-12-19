package com.example.reminder

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.widget.RemoteViews
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.MainActivity
import com.example.R
import com.example.data.model.DuaEntity
import com.example.data.model.SourceType
import com.example.data.seed.DuaSeedData
import java.util.Calendar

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

    fun pickDuaOfTheDayEntity(): DuaEntity {
        val all = DuaSeedData.duas
        val candidates = all.filter { it.isFeaturedCandidate }
            .sortedBy { it.id }
            .ifEmpty { all.sortedBy { it.id } }
        val dayOfYear = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
        return candidates[dayOfYear % candidates.size]
    }

    fun formatSourceLine(context: Context, dua: DuaEntity): String {
        return when (dua.parsedSourceType) {
            SourceType.QURAN -> buildString {
                append(dua.sourceName)
                if (!dua.referenceDetail.isNullOrBlank()) append(" — ${dua.referenceDetail}")
            }
            SourceType.SUNNAH -> buildString {
                append(dua.sourceName)
                if (!dua.referenceDetail.isNullOrBlank()) append(" (${dua.referenceDetail})")
                if (!dua.hadithGrade.isNullOrBlank()) append(" • ${dua.hadithGrade}")
            }
            SourceType.GENERAL -> "${dua.sourceName} — ${context.getString(R.string.general_disclaimer)}"
        }
    }

    fun formatPlainShareText(context: Context, dua: DuaEntity): String = buildString {
        appendLine(dua.title)
        appendLine()
        appendLine(dua.textVocalized)
        appendLine()
        appendLine("المصدر: ${formatSourceLine(context, dua)}")
        append("— عبر تطبيق كَنْزُ الدُّعَاءِ")
    }

    fun showDuaOfTheDayNotification(context: Context) {
        showDuaNotification(
            context = context,
            dua = pickDuaOfTheDayEntity(),
            headerLabel = context.getString(R.string.section_dua_of_the_day)
        )
    }

    fun showDuaNotification(
        context: Context,
        dua: DuaEntity = pickNextDua(context),
        headerLabel: String = context.getString(R.string.section_dua_of_the_day)
    ) {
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

        val shareText = formatPlainShareText(context, dua)
        val sourceLine = formatSourceLine(context, dua)

        val copyIntent = Intent(context, DuaCopyReceiver::class.java).apply {
            action = DuaCopyReceiver.ACTION_COPY_DUA
            putExtra(DuaCopyReceiver.EXTRA_COPY_TITLE, dua.title)
            putExtra(DuaCopyReceiver.EXTRA_COPY_TEXT, shareText)
        }
        val copyPendingIntent = PendingIntent.getBroadcast(
            context,
            dua.id.hashCode() + 31,
            copyIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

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

        val collapsedView = RemoteViews(context.packageName, R.layout.notification_dua_collapsed).apply {
            setTextViewText(R.id.notif_label, headerLabel)
            setTextViewText(R.id.notif_source_badge, dua.parsedSourceType.arabicLabel)
            setTextViewText(R.id.notif_dua_preview, dua.textVocalized)
        }

        val expandedView = RemoteViews(context.packageName, R.layout.notification_dua_expanded).apply {
            setTextViewText(R.id.notif_expanded_label, headerLabel)
            setTextViewText(R.id.notif_expanded_title, dua.title)
            setTextViewText(R.id.notif_expanded_badge, dua.parsedSourceType.arabicLabel)
            setTextViewText(R.id.notif_expanded_text, dua.textVocalized)
            setTextViewText(R.id.notif_expanded_source, sourceLine)
        }

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_stat_kanz)
            .setContentTitle(headerLabel)
            .setContentText(dua.textVocalized)
            .setSubText(context.getString(R.string.app_name))
            .setStyle(NotificationCompat.DecoratedCustomViewStyle())
            .setCustomContentView(collapsedView)
            .setCustomBigContentView(expandedView)
            .setCustomHeadsUpContentView(expandedView)
            .setColor(ContextCompat.getColor(context, R.color.emerald_primary))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_REMINDER)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setSilent(true)
            .setAutoCancel(true)
            .setContentIntent(openPendingIntent)
            .addAction(0, context.getString(R.string.notif_action_copy), copyPendingIntent)
            .addAction(0, context.getString(R.string.notif_action_share), sharePendingIntent)
            .addAction(0, context.getString(R.string.notif_action_read), openPendingIntent)
            .build()

        try {
            NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification)
        } catch (_: SecurityException) {
            // Permission may have been revoked between check and notify
        }
    }
}
