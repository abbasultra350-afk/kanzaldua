package com.example.ui.util

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import androidx.core.content.FileProvider
import androidx.core.content.res.ResourcesCompat
import com.example.R
import com.example.data.model.DuaUiModel
import com.example.data.model.SourceType
import java.io.File
import java.io.FileOutputStream

enum class DuaCardStyle(
    val key: String,
    val label: String,
    val bgTop: Int,
    val bgBottom: Int,
    val frameColor: Int,
    val textColor: Int,
    val titleColor: Int,
    val metaColor: Int,
    val badgeBgColor: Int,
    val badgeFgColor: Int,
    val dividerColor: Int
) {
    EMERALD(
        key = "EMERALD",
        label = "الزمردي",
        bgTop = Color.parseColor("#063D28"),
        bgBottom = Color.parseColor("#0E6B47"),
        frameColor = Color.parseColor("#E5C77B"),
        textColor = Color.parseColor("#FFFFFF"),
        titleColor = Color.parseColor("#F0D999"),
        metaColor = Color.parseColor("#D6EAE0"),
        badgeBgColor = Color.parseColor("#2AFFFFFF"),
        badgeFgColor = Color.parseColor("#F5E2AD"),
        dividerColor = Color.parseColor("#88E5C77B")
    ),
    IVORY(
        key = "IVORY",
        label = "العاجي",
        bgTop = Color.parseColor("#FCF9F2"),
        bgBottom = Color.parseColor("#F3ECE0"),
        frameColor = Color.parseColor("#B58E3E"),
        textColor = Color.parseColor("#18221D"),
        titleColor = Color.parseColor("#0B5D3E"),
        metaColor = Color.parseColor("#4F5D56"),
        badgeBgColor = Color.parseColor("#D9EFE5"),
        badgeFgColor = Color.parseColor("#0B5D3E"),
        dividerColor = Color.parseColor("#99B58E3E")
    ),
    NIGHT(
        key = "NIGHT",
        label = "الليلي",
        bgTop = Color.parseColor("#0B1410"),
        bgBottom = Color.parseColor("#182C23"),
        frameColor = Color.parseColor("#DFBF72"),
        textColor = Color.parseColor("#F0F4F1"),
        titleColor = Color.parseColor("#E7CD8B"),
        metaColor = Color.parseColor("#AABCB2"),
        badgeBgColor = Color.parseColor("#3B2E13"),
        badgeFgColor = Color.parseColor("#EBD291"),
        dividerColor = Color.parseColor("#77DFBF72")
    )
}

object DuaCardImageGenerator {

    private const val WIDTH = 1080
    private const val HEIGHT = 1350

    fun renderDuaCardBitmap(
        context: Context,
        item: DuaUiModel,
        style: DuaCardStyle,
        showBranding: Boolean
    ): Bitmap {
        val bitmap = Bitmap.createBitmap(WIDTH, HEIGHT, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)

        val amiriTypeface = ResourcesCompat.getFont(context, R.font.amiri) ?: Typeface.SERIF
        val cairoTypeface = ResourcesCompat.getFont(context, R.font.cairo) ?: Typeface.SANS_SERIF

        // 1. Background gradient
        val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(
                0f, 0f, WIDTH.toFloat(), HEIGHT.toFloat(),
                style.bgTop, style.bgBottom,
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawRect(0f, 0f, WIDTH.toFloat(), HEIGHT.toFloat(), bgPaint)

        // 2. Subtle ambient glow circles
        val glowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = style.frameColor
            alpha = 18
        }
        canvas.drawCircle(WIDTH * 0.12f, HEIGHT * 0.10f, 260f, glowPaint)
        canvas.drawCircle(WIDTH * 0.90f, HEIGHT * 0.92f, 290f, glowPaint)

        // 3. Outer & inner decorative hairline frames
        val outerFrame = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.style = Paint.Style.STROKE
            strokeWidth = 3f
            color = style.frameColor
            alpha = 150
        }
        canvas.drawRoundRect(RectF(48f, 48f, WIDTH - 48f, HEIGHT - 48f), 42f, 42f, outerFrame)

        val innerFrame = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.style = Paint.Style.STROKE
            strokeWidth = 1.5f
            color = style.frameColor
            alpha = 78
        }
        canvas.drawRoundRect(RectF(66f, 66f, WIDTH - 66f, HEIGHT - 66f), 32f, 32f, innerFrame)

        // 4. Delicate top Islamic arch silhouette
        val archPath = Path().apply {
            moveTo(WIDTH * 0.18f, 240f)
            quadTo(WIDTH * 0.24f, 118f, WIDTH * 0.50f, 98f)
            quadTo(WIDTH * 0.76f, 118f, WIDTH * 0.82f, 240f)
        }
        val archPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.style = Paint.Style.STROKE
            strokeWidth = 2f
            color = style.frameColor
            alpha = 70
        }
        canvas.drawPath(archPath, archPaint)

        // Small gold diamond ornament at arch apex
        val apexPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.style = Paint.Style.FILL
            color = style.frameColor
            alpha = 190
        }
        val diamond = Path().apply {
            moveTo(WIDTH / 2f, 84f)
            lineTo(WIDTH / 2f + 12f, 98f)
            lineTo(WIDTH / 2f, 112f)
            lineTo(WIDTH / 2f - 12f, 98f)
            close()
        }
        canvas.drawPath(diamond, apexPaint)

        // 5. Source Badge Pill
        val badgeText = item.sourceType.arabicLabel
        val badgeTextPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = Typeface.create(cairoTypeface, Typeface.BOLD)
            textSize = 30f
            color = style.badgeFgColor
            textAlign = Paint.Align.CENTER
        }
        val badgeWidth = badgeTextPaint.measureText(badgeText) + 72f
        val badgeRect = RectF(
            (WIDTH - badgeWidth) / 2f,
            158f,
            (WIDTH + badgeWidth) / 2f,
            222f
        )
        val badgeBgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = style.badgeBgColor
        }
        canvas.drawRoundRect(badgeRect, 40f, 40f, badgeBgPaint)
        val badgeBaseline = badgeRect.centerY() - (badgeTextPaint.descent() + badgeTextPaint.ascent()) / 2f
        canvas.drawText(badgeText, WIDTH / 2f, badgeBaseline, badgeTextPaint)

        // 6. Dua Title
        val contentWidth = WIDTH - 196
        val titlePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = Typeface.create(cairoTypeface, Typeface.BOLD)
            textSize = 38f
            color = style.titleColor
        }
        val titleLayout = StaticLayout.Builder
            .obtain(item.dua.title, 0, item.dua.title.length, titlePaint, contentWidth)
            .setAlignment(Layout.Alignment.ALIGN_CENTER)
            .setLineSpacing(6f, 1.1f)
            .setMaxLines(2)
            .build()

        var cursorY = 266f
        canvas.save()
        canvas.translate((WIDTH - contentWidth) / 2f, cursorY)
        titleLayout.draw(canvas)
        canvas.restore()
        cursorY += titleLayout.height + 24f

        // 7. Divider line under title
        val divPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = style.dividerColor
            strokeWidth = 3f
            strokeCap = Paint.Cap.ROUND
        }
        canvas.drawLine(WIDTH / 2f - 70f, cursorY, WIDTH / 2f + 70f, cursorY, divPaint)

        // 8. Main Vocalized Dua Text (adaptive font size to fit nicely!)
        val textStartY = cursorY + 38f
        val footerReserve = if (showBranding) 295f else 195f
        val maxTextHeight = HEIGHT - textStartY - footerReserve

        val textLength = item.dua.textVocalized.length
        var duaFontSize = when {
            textLength < 90 -> 66f
            textLength < 170 -> 56f
            textLength < 280 -> 48f
            else -> 42f
        }

        var duaLayout: StaticLayout
        while (true) {
            val duaPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                typeface = amiriTypeface
                textSize = duaFontSize
                color = style.textColor
            }
            duaLayout = StaticLayout.Builder
                .obtain(item.dua.textVocalized, 0, item.dua.textVocalized.length, duaPaint, contentWidth)
                .setAlignment(Layout.Alignment.ALIGN_CENTER)
                .setLineSpacing(14f, 1.32f)
                .build()
            if (duaLayout.height <= maxTextHeight || duaFontSize <= 28f) break
            duaFontSize -= 3f
        }

        val centeredTextY = textStartY + ((maxTextHeight - duaLayout.height).coerceAtLeast(0f) / 2f)
        canvas.save()
        canvas.translate((WIDTH - contentWidth) / 2f, centeredTextY)
        duaLayout.draw(canvas)
        canvas.restore()

        // 9. Source attribution line
        val sourceLine = when (item.sourceType) {
            SourceType.QURAN -> buildString {
                append(item.dua.sourceName)
                if (!item.dua.referenceDetail.isNullOrBlank()) {
                    append(" — ${item.dua.referenceDetail}")
                }
            }
            SourceType.SUNNAH -> buildString {
                append(item.dua.sourceName)
                if (!item.dua.referenceDetail.isNullOrBlank()) {
                    append(" • ${item.dua.referenceDetail}")
                }
                if (!item.dua.hadithGrade.isNullOrBlank()) {
                    append(" (${item.dua.hadithGrade})")
                }
            }
            SourceType.GENERAL -> "${item.dua.sourceName}\nدعاء عام مباح غير منسوب إلى نصّ شرعي بعينه"
        }

        val sourcePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            typeface = cairoTypeface
            textSize = 26f
            color = style.metaColor
        }
        val sourceLayout = StaticLayout.Builder
            .obtain(sourceLine, 0, sourceLine.length, sourcePaint, contentWidth)
            .setAlignment(Layout.Alignment.ALIGN_CENTER)
            .setLineSpacing(4f, 1.15f)
            .setMaxLines(3)
            .build()

        val sourceY = if (showBranding) HEIGHT - 265f else HEIGHT - 165f
        canvas.save()
        canvas.translate((WIDTH - contentWidth) / 2f, sourceY)
        sourceLayout.draw(canvas)
        canvas.restore()

        // 10. Optional Branding Footer with app emblem
        if (showBranding) {
            val lineY = HEIGHT - 160f
            canvas.drawLine(WIDTH / 2f - 180f, lineY, WIDTH / 2f + 180f, lineY, divPaint)

            val brandPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                typeface = Typeface.create(cairoTypeface, Typeface.BOLD)
                textSize = 30f
                color = style.titleColor
                textAlign = Paint.Align.CENTER
            }
            val logoRaw = BitmapFactory.decodeResource(context.resources, R.drawable.app_logo_kenz)
            if (logoRaw != null) {
                val logoSize = 54
                val logoScaled = Bitmap.createScaledBitmap(logoRaw, logoSize, logoSize, true)
                val totalWidth = logoSize + 18f + brandPaint.measureText(context.getString(R.string.app_name))
                val startX = (WIDTH - totalWidth) / 2f
                val brandY = HEIGHT - 114f

                val logoClip = Path().apply {
                    addRoundRect(
                        RectF(startX, brandY - 27f, startX + logoSize, brandY + 27f),
                        12f, 12f, Path.Direction.CW
                    )
                }
                canvas.save()
                canvas.clipPath(logoClip)
                canvas.drawBitmap(logoScaled, startX, brandY - 27f, null)
                canvas.restore()

                brandPaint.textAlign = Paint.Align.LEFT
                val textBaseline = brandY - (brandPaint.descent() + brandPaint.ascent()) / 2f
                canvas.drawText(
                    context.getString(R.string.app_name),
                    startX + logoSize + 18f,
                    textBaseline,
                    brandPaint
                )
            } else {
                canvas.drawText(
                    context.getString(R.string.app_name),
                    WIDTH / 2f,
                    HEIGHT - 104f,
                    brandPaint
                )
            }
        }

        return bitmap
    }

    fun prepareDuaCardUri(
        context: Context,
        item: DuaUiModel,
        style: DuaCardStyle,
        showBranding: Boolean
    ): android.net.Uri {
        val bitmap = renderDuaCardBitmap(context, item, style, showBranding)
        val cacheDir = File(context.cacheDir, "shared_cards").apply { mkdirs() }
        val file = File(cacheDir, "dua_${item.id}_${style.key.lowercase()}.png")
        try {
            FileOutputStream(file).use { out ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 95, out)
            }
        } finally {
            bitmap.recycle()
        }
        return FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
    }

    fun launchShareImageIntent(
        context: Context,
        item: DuaUiModel,
        uri: android.net.Uri,
        includeText: Boolean = true
    ) {
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "image/png"
            putExtra(Intent.EXTRA_STREAM, uri)
            if (includeText) {
                putExtra(Intent.EXTRA_TEXT, ShareAndCopyUtils.formatDuaForSharing(item))
            }
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        val chooser = Intent.createChooser(shareIntent, context.getString(R.string.share_chooser_title))
        context.startActivity(chooser)
    }

    fun shareDuaAsImage(
        context: Context,
        item: DuaUiModel,
        style: DuaCardStyle,
        showBranding: Boolean,
        includeText: Boolean = true
    ) {
        val uri = prepareDuaCardUri(context, item, style, showBranding)
        launchShareImageIntent(context, item, uri, includeText)
    }
}
