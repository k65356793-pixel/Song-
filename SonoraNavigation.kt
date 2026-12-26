package com.sonora.player.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.sonora.player.ui.screens.PhaseScreen

private enum class Tab(
    val route: String, val label: String, val icon: ImageVector, val note: String
) {
    Home("home", "Home", Icons.Filled.Home, "Aapke gaane Phase 2 ke baad yahan dikhenge."),
    Search("search", "Search", Icons.Filled.Search, "Local search Phase 2 mein, online search Phase 5 mein."),
    Music("music", "My Music", Icons.Filled.PlayArrow, "Phone ke gaano ki scanning Phase 2 mein aayegi."),
    Mood("mood", "AI Mood", Icons.Filled.Favorite, "Mood categories Phase 4 mein aayengi."),
    Settings("settings", "Settings", Icons.Filled.Settings, "Settings Phase 6 mein aayengi.")
}

@Composable
fun SonoraNavigation() {
    val nav = rememberNavController()
    val entry by nav.currentBackStackEntryAsState()

    Scaffold(
        bottomBar = {
            NavigationBar {
                Tab.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = entry?.destination?.route == tab.route,
                        onClick = {
                            nav.navigate(tab.route) {
                                popUpTo(nav.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(tab.icon, contentDescription = null) },
                        label = { Text(tab.label, maxLines = 1) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(nav, startDestination = Tab.Home.route, modifier = Modifier.padding(padding)) {
            Tab.entries.forEach { tab ->
                composable(tab.route) {
                    PhaseScreen(if (tab == Tab.Home) "SONORA" else tab.label, tab.note)
                }
            }
        }
    }
}
