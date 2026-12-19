package com.example.reminder

import android.content.BroadcastReceiver
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import com.example.R

class DuaCopyReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action != ACTION_COPY_DUA) return
        val title = intent.getStringExtra(EXTRA_COPY_TITLE).orEmpty()
        val text = intent.getStringExtra(EXTRA_COPY_TEXT).orEmpty()
        if (text.isBlank()) return

        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        clipboard?.setPrimaryClip(ClipData.newPlainText(title, text))

        Toast.makeText(
            context,
            context.getString(R.string.copied_snackbar),
            Toast.LENGTH_SHORT
        ).show()
    }

    companion object {
        const val ACTION_COPY_DUA = "com.aistudio.kanzaldua.ACTION_COPY_DUA"
        const val EXTRA_COPY_TITLE = "extra_copy_title"
        const val EXTRA_COPY_TEXT = "extra_copy_text"
    }
}
