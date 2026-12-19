package com.example

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.ThemeMode
import com.example.reminder.DuaReminderHelper
import com.example.ui.KanzAlDuaRoot
import com.example.ui.theme.KanzAlDuaTheme
import com.example.ui.viewmodel.KanzViewModel
import com.example.ui.viewmodel.KanzViewModelFactory
import kotlinx.coroutines.flow.MutableStateFlow

class MainActivity : ComponentActivity() {

    private val viewModel: KanzViewModel by viewModels {
        val app = application as KanzAlDuaApp
        KanzViewModelFactory(app.duaRepository, app.preferencesRepository)
    }

    private val pendingDuaId = MutableStateFlow<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        extractNotificationDuaId(intent)
        DuaReminderHelper.ensureNotificationChannel(this)

        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )
        setContent {
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val pendingId by pendingDuaId.collectAsStateWithLifecycle()
            val systemDark = isSystemInDarkTheme()
            val isDarkTheme = when (uiState.preferences.themeMode) {
                ThemeMode.DARK -> true
                ThemeMode.LIGHT -> false
                ThemeMode.SYSTEM -> systemDark
            }

            LaunchedEffect(isDarkTheme) {
                if (isDarkTheme) {
                    enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
                        navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
                    )
                } else {
                    enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
                        navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
                    )
                }
            }

            KanzAlDuaTheme(darkTheme = isDarkTheme) {
                KanzAlDuaRoot(
                    viewModel = viewModel,
                    isDarkTheme = isDarkTheme,
                    pendingNotificationDuaId = pendingId,
                    onConsumeNotificationDuaId = { pendingDuaId.value = null }
                )
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        extractNotificationDuaId(intent)
    }

    private fun extractNotificationDuaId(intent: Intent?) {
        val duaId = intent?.getStringExtra(DuaReminderHelper.EXTRA_DUA_ID)
        if (!duaId.isNullOrBlank()) {
            pendingDuaId.value = duaId
            intent.removeExtra(DuaReminderHelper.EXTRA_DUA_ID)
        }
    }
}
