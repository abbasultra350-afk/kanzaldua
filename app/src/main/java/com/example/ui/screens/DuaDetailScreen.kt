package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Notes
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.DuaUiModel
import com.example.data.model.FolderWithCount
import com.example.data.model.FontScalePreset
import com.example.data.model.SourceType
import com.example.ui.components.DuaListCard
import com.example.ui.components.DuaOrganizeDialog
import com.example.ui.components.FavoriteIconButton
import com.example.ui.components.FolderNameDialog
import com.example.ui.components.SectionHeader
import com.example.ui.components.SourceTypeBadge
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.LocalKanzColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DuaDetailScreen(
    dua: DuaUiModel?,
    relatedDuas: List<DuaUiModel>,
    folders: List<FolderWithCount>,
    fontScale: Float,
    onBack: () -> Unit,
    onBackToCategory: (String) -> Unit,
    onIncreaseFont: () -> Unit,
    onDecreaseFont: () -> Unit,
    onToggleFavorite: (String) -> Unit,
    onCopyDua: (DuaUiModel) -> Unit,
    onShareDua: (DuaUiModel) -> Unit,
    onCreateFolder: (String, onCreated: (String) -> Unit) -> Unit,
    onUpdateOrganization: (duaId: String, folderId: String?, note: String?) -> Unit,
    onRelatedClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    if (dua == null) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "تعذّر العثور على هذا الدعاء",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedButton(onClick = onBack) {
                Text(stringResource(R.string.action_back))
            }
        }
        return
    }

    val extended = LocalKanzColors.current
    var showOrganizeDialog by remember { mutableStateOf(false) }
    var showCreateFolderDialog by remember { mutableStateOf(false) }
    var pendingNewFolderId by remember { mutableStateOf<String?>(null) }
    val baseDuaFontSize = (26f * fontScale).coerceIn(20f, 38f)
    val duaLineHeight = (baseDuaFontSize * 1.98f)
    val preset = FontScalePreset.nearest(fontScale)
    val canDecrease = preset != FontScalePreset.SMALL
    val canIncrease = preset != FontScalePreset.XLARGE

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("dua_detail_screen")
    ) {
        TopAppBar(
            title = {
                Text(
                    text = dua.categoryTitle,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            },
            navigationIcon = {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("detail_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = stringResource(R.string.cd_back)
                    )
                }
            },
            actions = {
                FavoriteIconButton(
                    isFavorite = dua.isFavorite,
                    onToggle = { onToggleFavorite(dua.id) }
                )
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.background,
                titleContentColor = MaterialTheme.colorScheme.onBackground
            )
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // Main Sanctuary Reading Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, extended.goldAccent.copy(alpha = 0.35f)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Source & Subcategory Header
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            SourceTypeBadge(sourceType = dua.sourceType)
                            if (!dua.dua.subCategory.isNullOrBlank()) {
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = dua.dua.subCategory,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Title
                        Text(
                            text = dua.dua.title,
                            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Subtle Gold Hairline Accent
                        Box(
                            modifier = Modifier
                                .width(56.dp)
                                .height(2.dp)
                                .background(
                                    color = extended.goldAccent.copy(alpha = 0.6f),
                                    shape = RoundedCornerShape(50)
                                )
                        )

                        Spacer(modifier = Modifier.height(22.dp))

                        // Full Vocalized Dua Text in Amiri
                        Text(
                            text = dua.dua.textVocalized,
                            fontFamily = AmiriFontFamily,
                            fontSize = baseDuaFontSize.sp,
                            lineHeight = duaLineHeight.sp,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("dua_detail_text")
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        // Font Size Stepper Toolbar
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.surfaceContainer,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                IconButton(
                                    onClick = onDecreaseFont,
                                    enabled = canDecrease,
                                    modifier = Modifier.testTag("detail_font_decrease")
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Remove,
                                        contentDescription = stringResource(R.string.action_font_decrease),
                                        modifier = Modifier.size(20.dp)
                                    )
                                }

                                Text(
                                    text = "حجم الخط: ${preset.label}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(horizontal = 6.dp)
                                )

                                IconButton(
                                    onClick = onIncreaseFont,
                                    enabled = canIncrease,
                                    modifier = Modifier.testTag("detail_font_increase")
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Add,
                                        contentDescription = stringResource(R.string.action_font_increase),
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        // Authenticity & Source Box
                        SourceVerificationCard(dua = dua)
                    }
                }
            }

            // Action Buttons: Favorite / Copy / Share
            item {
                val favBg by animateColorAsState(
                    targetValue = if (dua.isFavorite) {
                        MaterialTheme.colorScheme.secondaryContainer
                    } else {
                        MaterialTheme.colorScheme.surfaceContainerHigh
                    },
                    label = "detail_fav_bg"
                )
                val favFg by animateColorAsState(
                    targetValue = if (dua.isFavorite) {
                        MaterialTheme.colorScheme.onSecondaryContainer
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    },
                    label = "detail_fav_fg"
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    FilledTonalButton(
                        onClick = { onToggleFavorite(dua.id) },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("detail_favorite_action"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = favBg,
                            contentColor = favFg
                        ),
                        contentPadding = PaddingValues(horizontal = 10.dp)
                    ) {
                        Icon(
                            imageVector = if (dua.isFavorite) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                            contentDescription = null,
                            modifier = Modifier.size(19.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (dua.isFavorite) {
                                stringResource(R.string.action_favorited)
                            } else {
                                stringResource(R.string.action_favorite)
                            },
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1,
                            softWrap = false
                        )
                    }

                    FilledTonalButton(
                        onClick = { onCopyDua(dua) },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("detail_copy_action"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                        ),
                        contentPadding = PaddingValues(horizontal = 10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.ContentCopy,
                            contentDescription = null,
                            modifier = Modifier.size(19.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.action_copy),
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1,
                            softWrap = false
                        )
                    }

                    FilledTonalButton(
                        onClick = { onShareDua(dua) },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("detail_share_action"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                            contentColor = MaterialTheme.colorScheme.onSurface
                        ),
                        contentPadding = PaddingValues(horizontal = 10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Share,
                            contentDescription = null,
                            modifier = Modifier.size(19.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.action_share),
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }
            }

            // Personal Note & Folder Card (shown subtly only when dua is saved in Favorites)
            if (dua.isFavorite) {
                item {
                    Surface(
                        onClick = { showOrganizeDialog = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("detail_personal_note_card"),
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, extended.goldAccent.copy(alpha = 0.35f))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Notes,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(
                                        text = stringResource(R.string.personal_note_label),
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    if (!dua.folderName.isNullOrBlank()) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f),
                                            shape = RoundedCornerShape(50)
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Outlined.Folder,
                                                    contentDescription = null,
                                                    tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                                    modifier = Modifier.size(13.dp)
                                                )
                                                Text(
                                                    text = dua.folderName,
                                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                                )
                                            }
                                        }
                                    }
                                    Icon(
                                        imageVector = Icons.Outlined.Edit,
                                        contentDescription = stringResource(R.string.cd_organize_dua),
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(17.dp)
                                    )
                                }
                            }

                            if (!dua.personalNote.isNullOrBlank()) {
                                Text(
                                    text = dua.personalNote,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    lineHeight = 22.sp
                                )
                            } else {
                                Text(
                                    text = stringResource(R.string.personal_note_empty_action),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // Explicit Return to Previous Category
            item {
                OutlinedButton(
                    onClick = { onBackToCategory(dua.dua.categoryId) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("detail_return_to_category"),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.MenuBook,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "${stringResource(R.string.action_back_to_category)}: ${dua.categoryTitle}",
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            // Related Duas
            if (relatedDuas.isNotEmpty()) {
                item {
                    SectionHeader(
                        title = stringResource(R.string.section_related_duas),
                        modifier = Modifier.padding(top = 6.dp)
                    )
                }
                items(relatedDuas, key = { "rel_${it.id}" }) { rel ->
                    DuaListCard(
                        item = rel,
                        onClick = { onRelatedClick(rel.id) },
                        onToggleFavorite = { onToggleFavorite(rel.id) },
                        onCopy = { onCopyDua(rel) },
                        onShare = { onShareDua(rel) }
                    )
                }
            }
        }
    }

    if (showOrganizeDialog) {
        val dialogDua = pendingNewFolderId?.let { dua.copy(folderId = it) } ?: dua
        DuaOrganizeDialog(
            dua = dialogDua,
            folders = folders,
            onDismiss = {
                showOrganizeDialog = false
                pendingNewFolderId = null
            },
            onCreateFolderRequest = { showCreateFolderDialog = true },
            onSave = { folderId, note ->
                showOrganizeDialog = false
                pendingNewFolderId = null
                onUpdateOrganization(dua.id, folderId, note)
            }
        )
    }

    if (showCreateFolderDialog) {
        FolderNameDialog(
            title = stringResource(R.string.folder_new_title),
            confirmLabel = stringResource(R.string.action_create),
            onDismiss = { showCreateFolderDialog = false },
            onConfirm = { name ->
                showCreateFolderDialog = false
                onCreateFolder(name) { createdId ->
                    pendingNewFolderId = createdId
                }
            }
        )
    }
}

@Composable
private fun SourceVerificationCard(dua: DuaUiModel) {
    val extended = LocalKanzColors.current
    val (bgColor, accentColor, icon) = when (dua.sourceType) {
        SourceType.QURAN -> Triple(
            extended.quranBadgeBg.copy(alpha = 0.65f),
            extended.quranBadgeFg,
            Icons.Outlined.MenuBook
        )
        SourceType.SUNNAH -> Triple(
            extended.sunnahBadgeBg.copy(alpha = 0.65f),
            extended.sunnahBadgeFg,
            Icons.Outlined.Verified
        )
        SourceType.GENERAL -> Triple(
            extended.generalBadgeBg.copy(alpha = 0.7f),
            extended.generalBadgeFg,
            Icons.Outlined.Info
        )
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = bgColor,
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.22f))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = stringResource(R.string.source_label),
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = accentColor
                )
            }

            when (dua.sourceType) {
                SourceType.QURAN -> {
                    Text(
                        text = buildString {
                            append(dua.dua.sourceName)
                            if (!dua.dua.referenceDetail.isNullOrBlank()) {
                                append(" — ")
                                append(dua.dua.referenceDetail)
                            }
                        },
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                SourceType.SUNNAH -> {
                    Text(
                        text = buildString {
                            append(dua.dua.sourceName)
                            if (!dua.dua.referenceDetail.isNullOrBlank()) {
                                append(" • ")
                                append(dua.dua.referenceDetail)
                            }
                        },
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (!dua.dua.hadithGrade.isNullOrBlank()) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "${stringResource(R.string.grade_label)}: ${dua.dua.hadithGrade}",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                color = accentColor
                            )
                        }
                    }
                    if (!dua.dua.gradeReference.isNullOrBlank()) {
                        Text(
                            text = dua.dua.gradeReference,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                SourceType.GENERAL -> {
                    Text(
                        text = dua.dua.sourceName,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = stringResource(R.string.general_disclaimer),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
