package com.example.data.preferences

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.FontScalePreset
import com.example.data.model.ReminderInterval
import com.example.data.model.ThemeMode
import com.example.data.model.UserPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.kanzDataStore by preferencesDataStore(name = "kanz_user_prefs")

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val FONT_SCALE = floatPreferencesKey("font_scale")
        val REMINDERS_ENABLED = booleanPreferencesKey("reminders_enabled")
        val REMINDER_INTERVAL = stringPreferencesKey("reminder_interval")
        val NOTIFICATION_PROMPT_SHOWN = booleanPreferencesKey("notification_prompt_shown")
        val LAST_POPUP_SHOWN_AT = longPreferencesKey("last_popup_shown_at")
        val QUIET_HOURS_ENABLED = booleanPreferencesKey("quiet_hours_enabled")
        val QUIET_START_HOUR = intPreferencesKey("quiet_start_hour")
        val QUIET_END_HOUR = intPreferencesKey("quiet_end_hour")
    }

    val preferences: Flow<UserPreferences> = context.kanzDataStore.data.map { prefs ->
        UserPreferences(
            themeMode = ThemeMode.fromKey(prefs[Keys.THEME_MODE]),
            fontScale = (prefs[Keys.FONT_SCALE] ?: FontScalePreset.MEDIUM.scale).coerceIn(0.85f, 1.45f),
            remindersEnabled = prefs[Keys.REMINDERS_ENABLED] ?: false,
            reminderInterval = ReminderInterval.fromKey(prefs[Keys.REMINDER_INTERVAL]),
            notificationPromptShown = prefs[Keys.NOTIFICATION_PROMPT_SHOWN] ?: false,
            lastPopupShownAt = prefs[Keys.LAST_POPUP_SHOWN_AT] ?: 0L,
            quietHoursEnabled = prefs[Keys.QUIET_HOURS_ENABLED] ?: false,
            quietStartHour = (prefs[Keys.QUIET_START_HOUR] ?: 22).mod(24),
            quietEndHour = (prefs[Keys.QUIET_END_HOUR] ?: 7).mod(24)
        )
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.kanzDataStore.edit { prefs ->
            prefs[Keys.THEME_MODE] = mode.key
        }
    }

    suspend fun setFontScale(scale: Float) {
        context.kanzDataStore.edit { prefs ->
            prefs[Keys.FONT_SCALE] = scale.coerceIn(0.85f, 1.45f)
        }
    }

    suspend fun setRemindersEnabled(enabled: Boolean) {
        context.kanzDataStore.edit { prefs ->
            prefs[Keys.REMINDERS_ENABLED] = enabled
        }
    }

    suspend fun setReminderInterval(interval: ReminderInterval) {
        context.kanzDataStore.edit { prefs ->
            prefs[Keys.REMINDER_INTERVAL] = interval.key
        }
    }

    suspend fun markNotificationPromptShown() {
        context.kanzDataStore.edit { prefs ->
            prefs[Keys.NOTIFICATION_PROMPT_SHOWN] = true
        }
    }

    suspend fun setLastPopupShownAt(timestampMillis: Long) {
        context.kanzDataStore.edit { prefs ->
            prefs[Keys.LAST_POPUP_SHOWN_AT] = timestampMillis
        }
    }

    suspend fun setQuietHoursEnabled(enabled: Boolean) {
        context.kanzDataStore.edit { prefs ->
            prefs[Keys.QUIET_HOURS_ENABLED] = enabled
        }
    }

    suspend fun setQuietStartHour(hour: Int) {
        context.kanzDataStore.edit { prefs ->
            prefs[Keys.QUIET_START_HOUR] = hour.mod(24)
        }
    }

    suspend fun setQuietEndHour(hour: Int) {
        context.kanzDataStore.edit { prefs ->
            prefs[Keys.QUIET_END_HOUR] = hour.mod(24)
        }
    }
}
