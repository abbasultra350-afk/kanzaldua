package com.example.ui.util

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import com.example.R
import com.example.data.model.DuaUiModel
import com.example.data.model.SourceType

object ShareAndCopyUtils {

    fun formatDuaForSharing(item: DuaUiModel): String = buildString {
        appendLine(item.dua.title)
        appendLine()
        appendLine(item.dua.textVocalized)
        appendLine()
        when (item.sourceType) {
            SourceType.QURAN -> {
                append("المصدر: ${item.dua.sourceName}")
                if (!item.dua.referenceDetail.isNullOrBlank()) {
                    append(" — ${item.dua.referenceDetail}")
                }
                appendLine()
            }
            SourceType.SUNNAH -> {
                append("المصدر: ${item.dua.sourceName}")
                if (!item.dua.referenceDetail.isNullOrBlank()) {
                    append(" (${item.dua.referenceDetail})")
                }
                appendLine()
                if (!item.dua.hadithGrade.isNullOrBlank()) {
                    appendLine("درجة الحديث: ${item.dua.hadithGrade}")
                }
            }
            SourceType.GENERAL -> {
                appendLine("المصدر: ${item.dua.sourceName}")
                appendLine("التصنيف: دعاء عام مباح غير منسوب إلى نصّ شرعي بعينه.")
            }
        }
        appendLine()
        append("— عبر تطبيق كَنْزُ الدُّعَاءِ")
    }

    fun copyDua(context: Context, item: DuaUiModel) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        val clip = ClipData.newPlainText(item.dua.title, formatDuaForSharing(item))
        clipboard?.setPrimaryClip(clip)
    }

    fun shareDua(context: Context, item: DuaUiModel) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, item.dua.title)
            putExtra(Intent.EXTRA_TEXT, formatDuaForSharing(item))
        }
        val chooser = Intent.createChooser(intent, context.getString(R.string.share_chooser_title))
        context.startActivity(chooser)
    }

    fun shareApp(context: Context) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, context.getString(R.string.app_name))
            putExtra(Intent.EXTRA_TEXT, context.getString(R.string.share_app_text))
        }
        val chooser = Intent.createChooser(intent, context.getString(R.string.share_chooser_title))
        context.startActivity(chooser)
    }
}
