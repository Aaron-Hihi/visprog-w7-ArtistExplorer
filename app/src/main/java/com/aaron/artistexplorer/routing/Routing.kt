package com.aaron.artistexplorer.routing

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.aaron.artistexplorer.ui.view.component.TopBar
import com.aaron.artistexplorer.ui.view.screen.AlbumDetailScreen
import com.aaron.artistexplorer.ui.view.screen.HomeScreen

enum class AppView(val title: String) {
    HomeScreen("Home"),
    AlbumDetail("Album")
}

@Composable
fun AppRouting(topBarTitle: String) {

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val currentRoute = currentDestination?.route
    val currentView = AppView.entries.find { it.name == currentRoute }

    Scaffold(
        topBar = {
            TopBar(
                title = topBarTitle
            )
        }

    ) { innerPadding ->
        NavHost(
            modifier = Modifier.padding(innerPadding),
            navController = navController,
            startDestination = AppView.HomeScreen.name
        ) {

            // Home routing
            composable(route = AppView.HomeScreen.name) {
                HomeScreen(navController = navController)
            }

            // Album detail routing
            composable(route = AppView.AlbumDetail.name + "/{albumId}") { backStackEntry ->
                val albumId = backStackEntry.arguments?.getString("albumId")?.toIntOrNull()
                AlbumDetailScreen(albumId = albumId)
            }
        }
    }

}