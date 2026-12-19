package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CreateNewFolder
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.SortByAlpha
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.DuaUiModel
import com.example.data.model.FolderWithCount
import com.example.data.model.SourceType
import com.example.ui.components.DuaListCard
import com.example.ui.components.DuaOrganizeDialog
import com.example.ui.components.FolderNameDialog
import com.example.ui.components.SourceFilterRow
import com.example.ui.viewmodel.FavoritesSort

private const val FOLDER_FILTER_ALL = "__ALL__"
private const val FOLDER_FILTER_UNASSIGNED = "__UNASSIGNED__"

@Composable
fun FavoritesScreen(
    favorites: List<DuaUiModel>,
    folders: List<FolderWithCount>,
    onBrowseCategories: () -> Unit,
    onDuaClick: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onCopyDua: (DuaUiModel) -> Unit,
    onShareDua: (DuaUiModel) -> Unit,
    onCreateFolder: (String, onCreated: (String) -> Unit) -> Unit,
    onRenameFolder: (String, String) -> Unit,
    onDeleteFolder: (String) -> Unit,
    onUpdateOrganization: (duaId: String, folderId: String?, note: String?) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedSource by remember { mutableStateOf<SourceType?>(null) }
    var selectedFolderFilter by remember { mutableStateOf(FOLDER_FILTER_ALL) }
    var sortMode by remember { mutableStateOf(FavoritesSort.RECENT) }

    var showCreateFolderDialog by remember { mutableStateOf(false) }
    var folderToRename by remember { mutableStateOf<FolderWithCount?>(null) }
    var folderToDelete by remember { mutableStateOf<FolderWithCount?>(null) }
    var showFolderMenu by remember { mutableStateOf(false) }
    var organizingDua by remember { mutableStateOf<DuaUiModel?>(null) }
    var creatingFolderFromOrganize by remember { mutableStateOf(false) }

    // If active folder was deleted, reset filter gracefully to All
    val activeCustomFolder = remember(folders, selectedFolderFilter) {
        if (selectedFolderFilter == FOLDER_FILTER_ALL || selectedFolderFilter == FOLDER_FILTER_UNASSIGNED) {
            null
        } else {
            folders.firstOrNull { it.folder.id == selectedFolderFilter }
        }
    }
    val effectiveFolderFilter = if (
        selectedFolderFilter != FOLDER_FILTER_ALL &&
        selectedFolderFilter != FOLDER_FILTER_UNASSIGNED &&
        activeCustomFolder == null
    ) {
        FOLDER_FILTER_ALL
    } else {
        selectedFolderFilter
    }

    val unassignedCount = remember(favorites) { favorites.count { it.folderId == null } }

    val displayedFavorites = remember(favorites, selectedSource, effectiveFolderFilter, sortMode) {
        val byFolder = when (effectiveFolderFilter) {
            FOLDER_FILTER_ALL -> favorites
            FOLDER_FILTER_UNASSIGNED -> favorites.filter { it.folderId == null }
            else -> favorites.filter { it.folderId == effectiveFolderFilter }
        }
        val filtered = if (selectedSource == null) {
            byFolder
        } else {
            byFolder.filter { it.sourceType == selectedSource }
        }
        when (sortMode) {
            FavoritesSort.RECENT -> filtered.sortedByDescending { it.savedAt ?: 0L }
            FavoritesSort.ALPHABETICAL -> filtered.sortedBy { it.dua.title }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .testTag("favorites_screen")
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = stringResource(R.string.nav_favorites),
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onBackground
                )
                if (favorites.isNotEmpty()) {
                    Text(
                        text = stringResource(R.string.dua_count_format, favorites.size),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (favorites.size > 1) {
                Surface(
                    onClick = {
                        sortMode = if (sortMode == FavoritesSort.RECENT) {
                            FavoritesSort.ALPHABETICAL
                        } else {
                            FavoritesSort.RECENT
                        }
                    },
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    modifier = Modifier.testTag("favorites_sort_toggle")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = if (sortMode == FavoritesSort.RECENT) {
                                Icons.Rounded.Schedule
                            } else {
                                Icons.Outlined.SortByAlpha
                            },
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = if (sortMode == FavoritesSort.RECENT) {
                                stringResource(R.string.favorites_sort_recent)
                            } else {
                                stringResource(R.string.favorites_sort_title)
                            },
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        if (favorites.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                        modifier = Modifier.size(76.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Outlined.BookmarkBorder,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.size(36.dp)
                            )
                        }
                    }

                    Text(
                        text = stringResource(R.string.favorites_empty_title),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = stringResource(R.string.favorites_empty_body),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Button(
                        onClick = onBrowseCategories,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("favorites_browse_categories_btn")
                    ) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.favorites_browse_button),
                            style = MaterialTheme.typography.labelLarge
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                    }
                }
            }
        } else {
            // Custom Folders Filter Row
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp, bottom = 4.dp),
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                item(key = "fld_all") {
                    val selected = effectiveFolderFilter == FOLDER_FILTER_ALL
                    FilterChip(
                        selected = selected,
                        onClick = { selectedFolderFilter = FOLDER_FILTER_ALL },
                        label = {
                            Text(
                                text = "${stringResource(R.string.folder_all)} (${favorites.size})",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                ),
                                maxLines = 1,
                                softWrap = false
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                        ),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.testTag("folder_chip_all")
                    )
                }

                if (folders.isNotEmpty() && unassignedCount > 0) {
                    item(key = "fld_unassigned") {
                        val selected = effectiveFolderFilter == FOLDER_FILTER_UNASSIGNED
                        FilterChip(
                            selected = selected,
                            onClick = { selectedFolderFilter = FOLDER_FILTER_UNASSIGNED },
                            label = {
                                Text(
                                    text = "${stringResource(R.string.folder_unassigned)} ($unassignedCount)",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                    ),
                                    maxLines = 1,
                                    softWrap = false
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                            ),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.testTag("folder_chip_unassigned")
                        )
                    }
                }

                items(folders, key = { it.folder.id }) { entry ->
                    val selected = effectiveFolderFilter == entry.folder.id
                    FilterChip(
                        selected = selected,
                        onClick = { selectedFolderFilter = entry.folder.id },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.Folder,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        label = {
                            Text(
                                text = "${entry.folder.name} (${entry.duaCount})",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                ),
                                maxLines = 1,
                                softWrap = false
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer,
                            selectedLeadingIconColor = MaterialTheme.colorScheme.onSecondaryContainer
                        ),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.testTag("folder_chip_${entry.folder.id}")
                    )
                }

                item(key = "fld_add_new") {
                    Surface(
                        onClick = { showCreateFolderDialog = true },
                        shape = RoundedCornerShape(50),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)),
                        modifier = Modifier.testTag("favorites_new_folder_btn")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.CreateNewFolder,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(17.dp)
                            )
                            Text(
                                text = stringResource(R.string.folder_new),
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.primary,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }
                }
            }

            // Active custom folder header bar with rename/delete menu
            if (activeCustomFolder != null) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 14.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Folder,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(19.dp)
                            )
                            Text(
                                text = activeCustomFolder.folder.name,
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Box {
                            IconButton(
                                onClick = { showFolderMenu = true },
                                modifier = Modifier.testTag("active_folder_options_btn")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.MoreVert,
                                    contentDescription = stringResource(R.string.cd_folder_options)
                                )
                            }
                            DropdownMenu(
                                expanded = showFolderMenu,
                                onDismissRequest = { showFolderMenu = false }
                            ) {
                                DropdownMenuItem(
                                    text = { Text(stringResource(R.string.folder_rename)) },
                                    leadingIcon = {
                                        Icon(Icons.Outlined.Edit, contentDescription = null)
                                    },
                                    onClick = {
                                        showFolderMenu = false
                                        folderToRename = activeCustomFolder
                                    }
                                )
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = stringResource(R.string.folder_delete),
                                            color = MaterialTheme.colorScheme.error
                                        )
                                    },
                                    leadingIcon = {
                                        Icon(
                                            Icons.Outlined.DeleteOutline,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.error
                                        )
                                    },
                                    onClick = {
                                        showFolderMenu = false
                                        folderToDelete = activeCustomFolder
                                    }
                                )
                            }
                        }
                    }
                }
            }

            SourceFilterRow(
                selectedSource = selectedSource,
                onSelectSource = { selectedSource = it },
                modifier = Modifier.padding(vertical = 6.dp)
            )

            if (displayedFavorites.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (activeCustomFolder != null && selectedSource == null) {
                            stringResource(R.string.folder_empty_message)
                        } else {
                            "لا توجد أدعية محفوظة من هذا المصدر"
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 28.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(displayedFavorites, key = { it.id }) { item ->
                        DuaListCard(
                            item = item,
                            showCategoryTag = true,
                            showOrganizationMeta = true,
                            onOrganizeClick = { organizingDua = item },
                            onClick = { onDuaClick(item.id) },
                            onToggleFavorite = { onToggleFavorite(item.id) },
                            onCopy = { onCopyDua(item) },
                            onShare = { onShareDua(item) }
                        )
                    }
                }
            }
        }
    }

    if (showCreateFolderDialog) {
        FolderNameDialog(
            title = stringResource(R.string.folder_new_title),
            confirmLabel = stringResource(R.string.action_create),
            onDismiss = { showCreateFolderDialog = false },
            onConfirm = { name ->
                showCreateFolderDialog = false
                onCreateFolder(name) { createdId ->
                    selectedFolderFilter = createdId
                }
            }
        )
    }

    if (creatingFolderFromOrganize) {
        FolderNameDialog(
            title = stringResource(R.string.folder_new_title),
            confirmLabel = stringResource(R.string.action_create),
            onDismiss = { creatingFolderFromOrganize = false },
            onConfirm = { name ->
                creatingFolderFromOrganize = false
                onCreateFolder(name) { createdId ->
                    organizingDua = organizingDua?.copy(folderId = createdId)
                }
            }
        )
    }

    folderToRename?.let { target ->
        FolderNameDialog(
            title = stringResource(R.string.folder_rename),
            initialName = target.folder.name,
            confirmLabel = stringResource(R.string.action_save),
            onDismiss = { folderToRename = null },
            onConfirm = { newName ->
                folderToRename = null
                onRenameFolder(target.folder.id, newName)
            }
        )
    }

    folderToDelete?.let { target ->
        AlertDialog(
            onDismissRequest = { folderToDelete = null },
            shape = RoundedCornerShape(24.dp),
            title = {
                Text(
                    text = "${stringResource(R.string.folder_delete)}: ${target.folder.name}",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.error
                )
            },
            text = {
                Text(
                    text = stringResource(R.string.folder_delete_confirm_body),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        folderToDelete = null
                        if (selectedFolderFilter == target.folder.id) {
                            selectedFolderFilter = FOLDER_FILTER_ALL
                        }
                        onDeleteFolder(target.folder.id)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(stringResource(R.string.action_delete))
                }
            },
            dismissButton = {
                TextButton(onClick = { folderToDelete = null }) {
                    Text(stringResource(R.string.action_cancel))
                }
            }
        )
    }

    organizingDua?.let { target ->
        DuaOrganizeDialog(
            dua = target,
            folders = folders,
            onDismiss = { organizingDua = null },
            onCreateFolderRequest = { creatingFolderFromOrganize = true },
            onSave = { folderId, note ->
                organizingDua = null
                onUpdateOrganization(target.id, folderId, note)
            }
        )
    }
}
