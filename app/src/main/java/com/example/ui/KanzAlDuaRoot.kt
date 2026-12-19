package com.example.ui

import android.Manifest
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.R
import com.example.data.model.DuaUiModel
import com.example.data.model.ThemeMode
import com.example.reminder.DuaReminderHelper
import com.example.reminder.DuaReminderScheduler
import com.example.reminder.QuietHoursUtils
import com.example.ui.components.DuaReminderPopupDialog
import com.example.ui.components.DuaShareBottomSheet
import com.example.ui.components.NotificationPermissionPromptDialog
import com.example.ui.navigation.BottomNavDestination
import com.example.ui.navigation.Routes
import com.example.ui.screens.CategoriesScreen
import com.example.ui.screens.CategoryDetailScreen
import com.example.ui.screens.DuaDetailScreen
import com.example.ui.screens.FavoritesScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.util.ShareAndCopyUtils
import com.example.ui.viewmodel.KanzViewModel
import kotlinx.coroutines.launch

@Composable
fun KanzAlDuaRoot(
    viewModel: KanzViewModel,
    isDarkTheme: Boolean,
    pendingNotificationDuaId: String? = null,
    onConsumeNotificationDuaId: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    var hasNotificationPermission by remember {
        mutableStateOf(DuaReminderHelper.hasNotificationPermission(context))
    }
    var showPermissionPrompt by remember { mutableStateOf(false) }
    var activePopupDuaId by remember { mutableStateOf<String?>(null) }
    var popupIsDailyDua by remember { mutableStateOf(true) }
    var shareSheetDua by remember { mutableStateOf<DuaUiModel?>(null) }

    // Keep notification permission state fresh when returning from system settings
    DisposableEffect(lifecycleOwner, context) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                hasNotificationPermission = DuaReminderHelper.hasNotificationPermission(context)
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    val showPopupForNextDua: (Boolean) -> Unit = { alsoSendSystemNotification ->
        val nextEntity = DuaReminderHelper.pickNextDua(context)
        popupIsDailyDua = false
        activePopupDuaId = nextEntity.id
        viewModel.recordPopupShown(System.currentTimeMillis())
        if (alsoSendSystemNotification && hasNotificationPermission) {
            DuaReminderHelper.showDuaNotification(
                context = context,
                dua = nextEntity,
                headerLabel = context.getString(R.string.reminder_popup_badge)
            )
        }
    }

    val showDuaOfTheDayPopup: (Boolean) -> Unit = { alsoSendSystemNotification ->
        val dailyEntity = uiState.duaOfTheDay?.dua ?: DuaReminderHelper.pickDuaOfTheDayEntity()
        popupIsDailyDua = true
        activePopupDuaId = dailyEntity.id
        if (alsoSendSystemNotification && hasNotificationPermission) {
            DuaReminderHelper.showDuaNotification(
                context = context,
                dua = dailyEntity,
                headerLabel = context.getString(R.string.section_dua_of_the_day)
            )
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasNotificationPermission = granted
        viewModel.markNotificationPromptShown()
        if (granted) {
            viewModel.setRemindersEnabled(true)
            DuaReminderScheduler.schedule(context, uiState.preferences.reminderInterval)
            scope.launch {
                snackbarHostState.showSnackbar(
                    message = context.getString(R.string.settings_reminders_enabled_snackbar),
                    duration = SnackbarDuration.Short
                )
            }
            if (uiState.allDuas.isNotEmpty()) {
                showPopupForNextDua(true)
            }
        } else {
            viewModel.setRemindersEnabled(false)
            DuaReminderScheduler.cancel(context)
            scope.launch {
                snackbarHostState.showSnackbar(
                    message = context.getString(R.string.settings_reminders_permission_required_snackbar),
                    duration = SnackbarDuration.Short
                )
            }
        }
    }

    val requestEnableReminders: () -> Unit = {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !DuaReminderHelper.hasNotificationPermission(context)) {
            permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        } else {
            viewModel.markNotificationPromptShown()
            if (DuaReminderHelper.hasNotificationPermission(context)) {
                hasNotificationPermission = true
                viewModel.setRemindersEnabled(true)
                DuaReminderScheduler.schedule(context, uiState.preferences.reminderInterval)
                scope.launch {
                    snackbarHostState.showSnackbar(
                        message = context.getString(R.string.settings_reminders_enabled_snackbar),
                        duration = SnackbarDuration.Short
                    )
                }
                if (uiState.allDuas.isNotEmpty()) {
                    showPopupForNextDua(true)
                }
            } else {
                openAppNotificationSettings(context)
            }
        }
    }

    // Prompt user on first launch once preferences are loaded
    LaunchedEffect(uiState.isPrefsLoaded, uiState.preferences.notificationPromptShown, uiState.isLoading) {
        if (uiState.isPrefsLoaded && !uiState.isLoading && !uiState.preferences.notificationPromptShown) {
            showPermissionPrompt = true
        }
    }

    // Keep AlarmManager schedule in sync with preferences and permission
    LaunchedEffect(
        uiState.isPrefsLoaded,
        uiState.preferences.remindersEnabled,
        uiState.preferences.reminderInterval,
        hasNotificationPermission
    ) {
        if (!uiState.isPrefsLoaded) return@LaunchedEffect
        if (uiState.preferences.remindersEnabled && hasNotificationPermission) {
            DuaReminderScheduler.schedule(context, uiState.preferences.reminderInterval)
        } else {
            DuaReminderScheduler.cancel(context)
        }
    }

    // Deep-link to dua details when launched from a notification tap
    LaunchedEffect(pendingNotificationDuaId, uiState.allDuas.size) {
        if (!pendingNotificationDuaId.isNullOrBlank() && uiState.allDuas.isNotEmpty()) {
            val targetId = pendingNotificationDuaId
            onConsumeNotificationDuaId()
            activePopupDuaId = null
            navController.navigate(Routes.duaDetail(targetId)) {
                launchSingleTop = true
            }
        }
    }

    // Auto-show in-app popup when reminders are enabled and configured interval has elapsed
    LaunchedEffect(
        uiState.isPrefsLoaded,
        uiState.isLoading,
        uiState.allDuas.size,
        uiState.preferences.remindersEnabled,
        uiState.preferences.reminderInterval,
        hasNotificationPermission,
        showPermissionPrompt
    ) {
        if (!uiState.isPrefsLoaded || uiState.isLoading || uiState.allDuas.isEmpty()) return@LaunchedEffect
        if (showPermissionPrompt || !pendingNotificationDuaId.isNullOrBlank()) return@LaunchedEffect
        if (!uiState.preferences.remindersEnabled || !hasNotificationPermission) return@LaunchedEffect
        if (activePopupDuaId != null) return@LaunchedEffect

        val lastShown = uiState.preferences.lastPopupShownAt
        val intervalMs = uiState.preferences.reminderInterval.intervalMillis
        val now = System.currentTimeMillis()
        val isQuietNow = QuietHoursUtils.isNowQuiet(
            enabled = uiState.preferences.quietHoursEnabled,
            startHour = uiState.preferences.quietStartHour,
            endHour = uiState.preferences.quietEndHour
        )
        if (!isQuietNow && lastShown > 0L && now - lastShown >= intervalMs) {
            showPopupForNextDua(false)
        }
    }

    val isTopLevelRoute = BottomNavDestination.entries.any { it.route == currentRoute }

    val navigateToTopLevel: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    val handleCopy: (DuaUiModel) -> Unit = { item ->
        ShareAndCopyUtils.copyDua(context, item)
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(
                message = context.getString(R.string.copied_snackbar),
                duration = SnackbarDuration.Short
            )
        }
    }

    val handleShare: (DuaUiModel) -> Unit = { item ->
        shareSheetDua = item
    }

    val handleToggleFavorite: (String) -> Unit = { duaId ->
        viewModel.toggleFavorite(duaId) { saved ->
            scope.launch {
                snackbarHostState.currentSnackbarData?.dismiss()
                if (saved) {
                    snackbarHostState.showSnackbar(
                        message = context.getString(R.string.favorite_added_snackbar),
                        duration = SnackbarDuration.Short
                    )
                } else {
                    val result = snackbarHostState.showSnackbar(
                        message = context.getString(R.string.favorite_removed_snackbar),
                        actionLabel = "تراجع",
                        duration = SnackbarDuration.Short
                    )
                    if (result == SnackbarResult.ActionPerformed) {
                        viewModel.toggleFavorite(duaId)
                    }
                }
            }
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        val useNavigationRail = maxWidth >= 840.dp && isTopLevelRoute

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (!useNavigationRail) {
                    AnimatedVisibility(
                        visible = isTopLevelRoute,
                        enter = fadeIn(),
                        exit = fadeOut()
                    ) {
                        KanzBottomBar(
                            currentRoute = currentRoute,
                            favoritesCount = uiState.favorites.size,
                            onNavigate = navigateToTopLevel
                        )
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavigationRail) {
                    KanzNavigationRail(
                        currentRoute = currentRoute,
                        favoritesCount = uiState.favorites.size,
                        onNavigate = navigateToTopLevel
                    )
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    NavHost(
                        navController = navController,
                        startDestination = Routes.HOME,
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = 840.dp)
                    ) {
                        composable(Routes.HOME) {
                            HomeScreen(
                                uiState = uiState,
                                isDarkTheme = isDarkTheme,
                                onSearchClick = { navController.navigate(Routes.SEARCH) },
                                onViewAllCategories = { navigateToTopLevel(Routes.CATEGORIES) },
                                onCategoryClick = { catId ->
                                    navController.navigate(Routes.categoryDetail(catId))
                                },
                                onDuaClick = { duaId ->
                                    navController.navigate(Routes.duaDetail(duaId))
                                },
                                onOpenFavorites = { navigateToTopLevel(Routes.FAVORITES) },
                                onOpenDuaPopup = { showDuaOfTheDayPopup(hasNotificationPermission) },
                                onToggleFavorite = handleToggleFavorite,
                                onCopyDua = handleCopy,
                                onShareDua = handleShare
                            )
                        }

                        composable(Routes.CATEGORIES) {
                            CategoriesScreen(
                                categories = uiState.categories,
                                isDarkTheme = isDarkTheme,
                                onCategoryClick = { catId ->
                                    navController.navigate(Routes.categoryDetail(catId))
                                }
                            )
                        }

                        composable(Routes.FAVORITES) {
                            FavoritesScreen(
                                favorites = uiState.favorites,
                                folders = uiState.folders,
                                onBrowseCategories = { navigateToTopLevel(Routes.CATEGORIES) },
                                onDuaClick = { duaId ->
                                    navController.navigate(Routes.duaDetail(duaId))
                                },
                                onToggleFavorite = handleToggleFavorite,
                                onCopyDua = handleCopy,
                                onShareDua = handleShare,
                                onCreateFolder = { name, onCreated ->
                                    viewModel.createFolder(name) { createdId ->
                                        onCreated(createdId)
                                        scope.launch {
                                            snackbarHostState.showSnackbar(
                                                message = context.getString(R.string.folder_created_snackbar),
                                                duration = SnackbarDuration.Short
                                            )
                                        }
                                    }
                                },
                                onRenameFolder = { folderId, newName ->
                                    viewModel.renameFolder(folderId, newName) {
                                        scope.launch {
                                            snackbarHostState.showSnackbar(
                                                message = context.getString(R.string.folder_renamed_snackbar),
                                                duration = SnackbarDuration.Short
                                            )
                                        }
                                    }
                                },
                                onDeleteFolder = { folderId ->
                                    viewModel.deleteFolder(folderId) {
                                        scope.launch {
                                            snackbarHostState.showSnackbar(
                                                message = context.getString(R.string.folder_deleted_snackbar),
                                                duration = SnackbarDuration.Short
                                            )
                                        }
                                    }
                                },
                                onUpdateOrganization = { duaId, folderId, note ->
                                    viewModel.updateFavoriteOrganization(duaId, folderId, note) {
                                        scope.launch {
                                            snackbarHostState.showSnackbar(
                                                message = context.getString(R.string.personal_note_saved_snackbar),
                                                duration = SnackbarDuration.Short
                                            )
                                        }
                                    }
                                }
                            )
                        }

                        composable(Routes.SETTINGS) {
                            SettingsScreen(
                                preferences = uiState.preferences,
                                isDarkTheme = isDarkTheme,
                                hasNotificationPermission = hasNotificationPermission,
                                onSetDarkMode = { dark ->
                                    viewModel.setThemeMode(if (dark) ThemeMode.DARK else ThemeMode.LIGHT)
                                },
                                onSelectFontScale = viewModel::setFontScale,
                                onToggleReminders = { enable ->
                                    if (enable) {
                                        requestEnableReminders()
                                    } else {
                                        viewModel.setRemindersEnabled(false)
                                        DuaReminderScheduler.cancel(context)
                                        scope.launch {
                                            snackbarHostState.showSnackbar(
                                                message = context.getString(R.string.settings_reminders_disabled_snackbar),
                                                duration = SnackbarDuration.Short
                                            )
                                        }
                                    }
                                },
                                onSelectReminderInterval = { interval ->
                                    viewModel.setReminderInterval(interval)
                                    if (uiState.preferences.remindersEnabled && hasNotificationPermission) {
                                        DuaReminderScheduler.schedule(context, interval)
                                    }
                                },
                                onToggleQuietHours = viewModel::setQuietHoursEnabled,
                                onSetQuietStartHour = viewModel::setQuietStartHour,
                                onSetQuietEndHour = viewModel::setQuietEndHour,
                                onPreviewReminder = {
                                    if (uiState.allDuas.isNotEmpty()) {
                                        showPopupForNextDua(hasNotificationPermission)
                                    }
                                },
                                onOpenNotificationSettings = { openAppNotificationSettings(context) },
                                onShareApp = { ShareAndCopyUtils.shareApp(context) }
                            )
                        }

                        composable(Routes.SEARCH) {
                            SearchScreen(
                                query = uiState.searchQuery,
                                selectedSource = uiState.searchSourceFilter,
                                results = uiState.searchResults,
                                onQueryChange = viewModel::onSearchQueryChange,
                                onSelectSource = viewModel::onSearchSourceFilterChange,
                                onClear = viewModel::clearSearch,
                                onBack = { navController.popBackStack() },
                                onDuaClick = { duaId ->
                                    navController.navigate(Routes.duaDetail(duaId))
                                },
                                onToggleFavorite = handleToggleFavorite,
                                onCopyDua = handleCopy,
                                onShareDua = handleShare
                            )
                        }

                        composable(
                            route = Routes.CATEGORY_DETAIL,
                            arguments = listOf(navArgument("categoryId") { type = NavType.StringType })
                        ) { entry ->
                            val rawId = entry.arguments?.getString("categoryId").orEmpty()
                            val categoryId = Uri.decode(rawId)
                            val categoryWithCount = uiState.categories.firstOrNull { it.category.id == categoryId }
                            val categoryDuas = remember(uiState.allDuas, categoryId) {
                                uiState.allDuas.filter { it.dua.categoryId == categoryId }
                            }
                            CategoryDetailScreen(
                                categoryWithCount = categoryWithCount,
                                duas = categoryDuas,
                                isDarkTheme = isDarkTheme,
                                onBack = { navController.popBackStack() },
                                onDuaClick = { duaId ->
                                    navController.navigate(Routes.duaDetail(duaId))
                                },
                                onToggleFavorite = handleToggleFavorite,
                                onCopyDua = handleCopy,
                                onShareDua = handleShare
                            )
                        }

                        composable(
                            route = Routes.DUA_DETAIL,
                            arguments = listOf(navArgument("duaId") { type = NavType.StringType })
                        ) { entry ->
                            val rawId = entry.arguments?.getString("duaId").orEmpty()
                            val duaId = Uri.decode(rawId)
                            val dua = uiState.allDuas.firstOrNull { it.id == duaId }
                            val related = remember(dua, uiState.allDuas) {
                                if (dua != null) viewModel.relatedDuasFor(dua, uiState.allDuas) else emptyList()
                            }
                            DuaDetailScreen(
                                dua = dua,
                                relatedDuas = related,
                                folders = uiState.folders,
                                fontScale = uiState.preferences.fontScale,
                                onBack = { navController.popBackStack() },
                                onBackToCategory = { catId ->
                                    val target = Routes.categoryDetail(catId)
                                    val popped = navController.popBackStack(Routes.CATEGORY_DETAIL, inclusive = false)
                                    if (!popped) {
                                        navController.navigate(target) {
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                onIncreaseFont = { viewModel.stepFontScale(increase = true) },
                                onDecreaseFont = { viewModel.stepFontScale(increase = false) },
                                onToggleFavorite = handleToggleFavorite,
                                onCopyDua = handleCopy,
                                onShareDua = handleShare,
                                onCreateFolder = { name, onCreated ->
                                    viewModel.createFolder(name) { createdId ->
                                        onCreated(createdId)
                                        scope.launch {
                                            snackbarHostState.showSnackbar(
                                                message = context.getString(R.string.folder_created_snackbar),
                                                duration = SnackbarDuration.Short
                                            )
                                        }
                                    }
                                },
                                onUpdateOrganization = { targetDuaId, folderId, note ->
                                    viewModel.updateFavoriteOrganization(targetDuaId, folderId, note) {
                                        scope.launch {
                                            snackbarHostState.showSnackbar(
                                                message = context.getString(R.string.personal_note_saved_snackbar),
                                                duration = SnackbarDuration.Short
                                            )
                                        }
                                    }
                                },
                                onRelatedClick = { relatedId ->
                                    navController.navigate(Routes.duaDetail(relatedId))
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    if (showPermissionPrompt) {
        NotificationPermissionPromptDialog(
            onAllowClick = {
                showPermissionPrompt = false
                requestEnableReminders()
            },
            onLaterClick = {
                showPermissionPrompt = false
                viewModel.markNotificationPromptShown()
            }
        )
    }

    val popupDua = remember(activePopupDuaId, uiState.allDuas) {
        activePopupDuaId?.let { id -> uiState.allDuas.firstOrNull { it.id == id } }
    }
    if (popupDua != null && !showPermissionPrompt) {
        DuaReminderPopupDialog(
            dua = popupDua,
            fontScale = uiState.preferences.fontScale,
            headerLabel = if (popupIsDailyDua) {
                stringResource(R.string.section_dua_of_the_day)
            } else {
                stringResource(R.string.reminder_popup_badge)
            },
            onDismiss = { activePopupDuaId = null },
            onReadFull = {
                val targetId = popupDua.id
                activePopupDuaId = null
                navController.navigate(Routes.duaDetail(targetId)) {
                    launchSingleTop = true
                }
            },
            onNextDua = {
                val nextEntity = DuaReminderHelper.pickNextDua(context)
                popupIsDailyDua = false
                activePopupDuaId = nextEntity.id
                viewModel.recordPopupShown(System.currentTimeMillis())
            },
            onToggleFavorite = { handleToggleFavorite(popupDua.id) },
            onCopy = { handleCopy(popupDua) },
            onShare = { handleShare(popupDua) }
        )
    }

    shareSheetDua?.let { targetDua ->
        DuaShareBottomSheet(
            dua = targetDua,
            onDismiss = { shareSheetDua = null },
            onError = { message ->
                scope.launch {
                    snackbarHostState.showSnackbar(
                        message = message,
                        duration = SnackbarDuration.Short
                    )
                }
            }
        )
    }
}

private fun openAppNotificationSettings(context: Context) {
    val intent = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).apply {
            putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
        }
    } else {
        Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = Uri.fromParts("package", context.packageName, null)
        }
    }
    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    try {
        context.startActivity(intent)
    } catch (_: Exception) {
        // Fallback silently if settings activity unavailable
    }
}

@Composable
private fun KanzBottomBar(
    currentRoute: String?,
    favoritesCount: Int,
    onNavigate: (String) -> Unit
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 2.dp,
        windowInsets = WindowInsets.navigationBars
    ) {
        BottomNavDestination.entries.forEach { destination ->
            val selected = currentRoute == destination.route
            NavigationBarItem(
                selected = selected,
                onClick = { onNavigate(destination.route) },
                modifier = Modifier.testTag(destination.testTag),
                icon = {
                    if (destination == BottomNavDestination.FAVORITES && favoritesCount > 0) {
                        BadgedBox(
                            badge = {
                                Badge(
                                    containerColor = MaterialTheme.colorScheme.secondary,
                                    contentColor = MaterialTheme.colorScheme.onSecondary
                                ) {
                                    Text(
                                        text = if (favoritesCount > 99) "99+" else favoritesCount.toString(),
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                }
                            }
                        ) {
                            Icon(
                                imageVector = if (selected) destination.selectedIcon else destination.unselectedIcon,
                                contentDescription = stringResource(destination.labelRes)
                            )
                        }
                    } else {
                        Icon(
                            imageVector = if (selected) destination.selectedIcon else destination.unselectedIcon,
                            contentDescription = stringResource(destination.labelRes)
                        )
                    }
                },
                label = {
                    Text(
                        text = stringResource(destination.labelRes),
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                        ),
                        maxLines = 1,
                        softWrap = false
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}

@Composable
private fun KanzNavigationRail(
    currentRoute: String?,
    favoritesCount: Int,
    onNavigate: (String) -> Unit
) {
    NavigationRail(
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        BottomNavDestination.entries.forEach { destination ->
            val selected = currentRoute == destination.route
            NavigationRailItem(
                selected = selected,
                onClick = { onNavigate(destination.route) },
                modifier = Modifier.testTag("rail_${destination.testTag}"),
                icon = {
                    if (destination == BottomNavDestination.FAVORITES && favoritesCount > 0) {
                        BadgedBox(
                            badge = {
                                Badge(
                                    containerColor = MaterialTheme.colorScheme.secondary,
                                    contentColor = MaterialTheme.colorScheme.onSecondary
                                ) {
                                    Text(text = favoritesCount.toString())
                                }
                            }
                        ) {
                            Icon(
                                imageVector = if (selected) destination.selectedIcon else destination.unselectedIcon,
                                contentDescription = stringResource(destination.labelRes)
                            )
                        }
                    } else {
                        Icon(
                            imageVector = if (selected) destination.selectedIcon else destination.unselectedIcon,
                            contentDescription = stringResource(destination.labelRes)
                        )
                    }
                },
                label = {
                    Text(
                        text = stringResource(destination.labelRes),
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                        )
                    )
                },
                colors = NavigationRailItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}
