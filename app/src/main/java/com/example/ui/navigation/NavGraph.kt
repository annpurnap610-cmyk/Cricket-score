package com.example.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.screens.*
import com.example.ui.viewmodel.CricViewModel
import com.example.ui.theme.AccentGreen

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Matches : Screen("matches", "Matches", Icons.Default.SportsCricket)
    object Series : Screen("series", "Series", Icons.Default.EmojiEvents)
    object Teams : Screen("teams", "Teams", Icons.Default.Groups)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
    object MatchDetail : Screen("match_detail/{matchId}", "Match Detail", Icons.Default.Info) {
        fun createRoute(matchId: String) = "match_detail/$matchId"
    }
    object PlayerDetail : Screen("player_detail/{playerId}", "Player Detail", Icons.Default.Person) {
        fun createRoute(playerId: String) = "player_detail/$playerId"
    }
    object Search : Screen("search", "Search", Icons.Default.Search)
    object Notifications : Screen("notifications", "Notifications", Icons.Default.Notifications)
}

@Composable
fun NavGraph(viewModel: CricViewModel) {
    val navController = rememberNavController()
    val items = listOf(Screen.Home, Screen.Matches, Screen.Series, Screen.Teams, Screen.Profile)

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val showBottomBar = currentRoute in items.map { it.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                    items.forEach { screen ->
                        NavigationBarItem(
                            icon = { Icon(screen.icon, contentDescription = screen.title) },
                            label = { Text(screen.title) },
                            selected = currentRoute == screen.route,
                            onClick = {
                                if (currentRoute != screen.route) {
                                    navController.navigate(screen.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = AccentGreen, selectedTextColor = AccentGreen)
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    viewModel = viewModel,
                    onMatchClick = { matchId -> navController.navigate(Screen.MatchDetail.createRoute(matchId)) },
                    onSearchClick = { navController.navigate(Screen.Search.route) },
                    onNotificationClick = { navController.navigate(Screen.Notifications.route) },
                    onSeriesClick = { navController.navigate(Screen.Series.route) }
                )
            }
            composable(Screen.Matches.route) {
                MatchesScreen(
                    viewModel = viewModel,
                    onMatchClick = { matchId -> navController.navigate(Screen.MatchDetail.createRoute(matchId)) }
                )
            }
            composable(Screen.Series.route) {
                SeriesScreen(viewModel = viewModel)
            }
            composable(Screen.Teams.route) {
                TeamsScreen(viewModel = viewModel)
            }
            composable(Screen.Profile.route) {
                ProfileScreen(
                    viewModel = viewModel,
                    onNotificationClick = { navController.navigate(Screen.Notifications.route) }
                )
            }
            composable(
                route = Screen.MatchDetail.route,
                arguments = listOf(navArgument("matchId") { type = NavType.StringType })
            ) { backStackEntry ->
                val matchId = backStackEntry.arguments?.getString("matchId") ?: "m1"
                MatchDetailScreen(
                    matchId = matchId,
                    viewModel = viewModel,
                    onBackClick = { navController.popBackStack() }
                )
            }
            composable(
                route = Screen.PlayerDetail.route,
                arguments = listOf(navArgument("playerId") { type = NavType.StringType })
            ) { backStackEntry ->
                val playerId = backStackEntry.arguments?.getString("playerId") ?: "p1"
                PlayerDetailScreen(
                    playerId = playerId,
                    viewModel = viewModel,
                    onBackClick = { navController.popBackStack() }
                )
            }
            composable(Screen.Search.route) {
                SearchScreen(
                    viewModel = viewModel,
                    onPlayerClick = { playerId -> navController.navigate(Screen.PlayerDetail.createRoute(playerId)) },
                    onBackClick = { navController.popBackStack() }
                )
            }
            composable(Screen.Notifications.route) {
                NotificationsScreen(
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}
