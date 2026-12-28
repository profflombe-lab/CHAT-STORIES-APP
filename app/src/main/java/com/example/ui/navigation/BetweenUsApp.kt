package com.example.ui.navigation

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.Style
import androidx.compose.material.icons.outlined.WbTwilight
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.WbTwilight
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.R
import com.example.ui.screens.CategoryDetailScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.PlayDeckScreen
import com.example.ui.screens.SavedScreen
import com.example.ui.screens.ScenariosScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.TonightScreen
import com.example.ui.screens.TopicDetailScreen
import com.example.ui.state.BetweenUsViewModel

object Routes {
    const val TONIGHT = "tonight"
    const val LIBRARY = "library"
    const val PLAY = "play"
    const val SCENARIOS = "scenarios"
    const val SAVED = "saved"
    const val SETTINGS = "settings"
    const val CATEGORY_DETAIL = "category/{categoryId}"
    const val TOPIC_DETAIL = "topic/{topicId}"

    fun categoryDetail(id: String) = "category/$id"
    fun topicDetail(id: String) = "topic/$id"
}

private data class TopLevelTab(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val tag: String
)

private val topTabs = listOf(
    TopLevelTab(Routes.TONIGHT, R.string.nav_tonight, Icons.Rounded.WbTwilight, Icons.Outlined.WbTwilight, "nav_tonight"),
    TopLevelTab(Routes.LIBRARY, R.string.nav_library, Icons.Rounded.AutoStories, Icons.Outlined.AutoStories, "nav_library"),
    TopLevelTab(Routes.PLAY, R.string.nav_play, Icons.Rounded.Style, Icons.Outlined.Style, "nav_play"),
    TopLevelTab(Routes.SCENARIOS, R.string.nav_scenarios, Icons.Rounded.Forum, Icons.Outlined.Forum, "nav_scenarios")
)

@Composable
fun BetweenUsApp(
    viewModel: BetweenUsViewModel,
    navController: NavHostController = rememberNavController()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showTopChrome = topTabs.any { it.route == currentRoute }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.feedbackMessage) {
        val msg = state.feedbackMessage
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg, duration = SnackbarDuration.Short)
            viewModel.clearFeedback()
        }
    }

    val navigateTab: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (showTopChrome && !useRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 2.dp
                    ) {
                        topTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = stringResource(tab.labelRes)
                                    )
                                },
                                label = { Text(stringResource(tab.labelRes)) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                ),
                                modifier = Modifier.testTag(tab.tag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showTopChrome && useRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        topTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = stringResource(tab.labelRes)
                                    )
                                },
                                label = { Text(stringResource(tab.labelRes)) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                ),
                                modifier = Modifier.testTag(tab.tag)
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = Routes.TONIGHT,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(Routes.TONIGHT) {
                        TonightScreen(
                            state = state,
                            onStartDeck = { catId, style, aud, type ->
                                viewModel.startDeck(
                                    categoryId = catId,
                                    style = style,
                                    audience = aud,
                                    contentType = type,
                                    shuffle = true
                                )
                                navigateTab(Routes.PLAY)
                            },
                            onSetSetupAudience = viewModel::setSetupAudience,
                            onSetSetupMood = viewModel::setSetupMood,
                            onSetSetupType = viewModel::setSetupType,
                            onOpenCategory = { catId ->
                                navController.navigate(Routes.categoryDetail(catId))
                            },
                            onOpenScenarios = { catId ->
                                if (catId != null) viewModel.setScenarioCategoryFilter(catId)
                                navigateTab(Routes.SCENARIOS)
                            },
                            onOpenSaved = { navController.navigate(Routes.SAVED) },
                            onOpenSettings = { navController.navigate(Routes.SETTINGS) },
                            onRefreshSpotlight = { viewModel.refreshSpotlight() },
                            onToggleSave = { id, kind -> viewModel.toggleSaved(id, kind) },
                            onFeedback = viewModel::postFeedback
                        )
                    }

                    composable(Routes.LIBRARY) {
                        LibraryScreen(
                            state = state,
                            onSearchChange = viewModel::setSearchQuery,
                            onStyleFilterToggle = viewModel::setLibraryStyleFilter,
                            onAudienceFilterSelect = viewModel::setLibraryAudienceFilter,
                            onOpenCategory = { catId ->
                                navController.navigate(Routes.categoryDetail(catId))
                            },
                            onToggleSave = { id, kind -> viewModel.toggleSaved(id, kind) },
                            onToggleDiscussed = viewModel::toggleDiscussed,
                            onAddCustomCard = viewModel::addCustomCard,
                            onFeedback = viewModel::postFeedback
                        )
                    }

                    composable(Routes.PLAY) {
                        PlayDeckScreen(
                            state = state,
                            onShuffle = viewModel::shuffleDeck,
                            onSetCategoryFilter = viewModel::setDeckCategoryFilter,
                            onSetStyleFilter = viewModel::setDeckStyleFilter,
                            onSetAudienceFilter = viewModel::setDeckAudienceFilter,
                            onSetContentType = viewModel::setDeckContentType,
                            onToggleSave = { id, kind -> viewModel.toggleSaved(id, kind) },
                            onMoveToFolder = viewModel::moveSavedToFolder,
                            onToggleDiscussed = viewModel::toggleDiscussed,
                            onAddCustomCard = viewModel::addCustomCard,
                            onFeedback = viewModel::postFeedback
                        )
                    }

                    composable(Routes.SCENARIOS) {
                        ScenariosScreen(
                            state = state,
                            onSetCategoryFilter = viewModel::setScenarioCategoryFilter,
                            onToggleSave = { id, kind -> viewModel.toggleSaved(id, kind) },
                            onSaveStances = viewModel::recordScenarioStances,
                            onFeedback = viewModel::postFeedback
                        )
                    }

                    composable(Routes.SAVED) {
                        SavedScreen(
                            state = state,
                            onBack = { navController.popBackStack() },
                            onSelectFolderFilter = viewModel::setSavedFolderFilter,
                            onToggleSave = { id, kind -> viewModel.toggleSaved(id, kind) },
                            onMoveToFolder = viewModel::moveSavedToFolder,
                            onToggleDiscussed = viewModel::toggleDiscussed,
                            onSaveStances = viewModel::recordScenarioStances,
                            onAddCustomCard = viewModel::addCustomCard,
                            onDeleteCustomCard = viewModel::deleteCustomCard,
                            onFeedback = viewModel::postFeedback
                        )
                    }

                    composable(Routes.SETTINGS) {
                        SettingsScreen(
                            state = state,
                            onBack = { navController.popBackStack() },
                            onSetThemeMode = viewModel::setThemeMode,
                            onSetIncludeMature = viewModel::setIncludeMatureTopics,
                            onSetPartnerNames = viewModel::setPartnerNames,
                            onResetProgress = viewModel::resetProgress,
                            onBuildBackupJson = viewModel::buildBackupJson,
                            onImportBackupJson = viewModel::importBackupJson,
                            onFeedback = viewModel::postFeedback
                        )
                    }

                    composable(
                        route = Routes.CATEGORY_DETAIL,
                        arguments = listOf(navArgument("categoryId") { type = NavType.StringType })
                    ) { entry ->
                        val catId = entry.arguments?.getString("categoryId").orEmpty()
                        CategoryDetailScreen(
                            categoryId = catId,
                            state = state,
                            onBack = { navController.popBackStack() },
                            onOpenTopic = { topicId ->
                                navController.navigate(Routes.topicDetail(topicId))
                            },
                            onPlayCategoryDeck = { id ->
                                viewModel.startDeck(categoryId = id, shuffle = true)
                                navigateTab(Routes.PLAY)
                            }
                        )
                    }

                    composable(
                        route = Routes.TOPIC_DETAIL,
                        arguments = listOf(navArgument("topicId") { type = NavType.StringType })
                    ) { entry ->
                        val topicId = entry.arguments?.getString("topicId").orEmpty()
                        TopicDetailScreen(
                            topicId = topicId,
                            state = state,
                            onBack = { navController.popBackStack() },
                            onPlayTopicDeck = { id ->
                                viewModel.startDeck(topicId = id, shuffle = true)
                                navigateTab(Routes.PLAY)
                            },
                            onToggleSave = { id, kind -> viewModel.toggleSaved(id, kind) },
                            onToggleDiscussed = viewModel::toggleDiscussed,
                            onSaveStances = viewModel::recordScenarioStances,
                            onFeedback = viewModel::postFeedback
                        )
                    }
                }
            }
        }
    }
}
