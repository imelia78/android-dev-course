package com.example.cinemareview

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.cinemareview.navigation.Screen
import com.example.cinemareview.ui.screens.AddMovieScreen
import com.example.cinemareview.ui.screens.MovieDetailScreen
import com.example.cinemareview.ui.screens.MoviesScreen
import com.example.cinemareview.ui.screens.StatsScreen
import com.example.cinemareview.ui.theme.CinemaReviewTheme
import com.example.cinemareview.viewmodel.MovieViewModel


data class BottomNavItem(
    val label: String,
    val icon: ImageVector,
    val screen: Screen
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CinemaReviewTheme {
                val navController = rememberNavController()
                val viewModel: MovieViewModel = viewModel()

                val bottomNavItems = listOf(
                    BottomNavItem("My films", Icons.AutoMirrored.Filled.List, Screen.MovieList),
                    BottomNavItem("Add", Icons.Default.Add, Screen.AddMovie),
                    BottomNavItem("Stats", Icons.Default.Insights, Screen.Stats)
                )

                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                val showBottomBar = currentDestination?.route != Screen.MovieDetail.route

                Scaffold(
                    bottomBar = {
                        if (showBottomBar) {
                            NavigationBar {
                                bottomNavItems.forEach { item ->
                                    NavigationBarItem(
                                        icon = {
                                            Icon(item.icon, contentDescription = item.label)
                                        },
                                        label = { Text(item.label) },
                                        selected = currentDestination?.hierarchy?.any {
                                            it.route == item.screen.route
                                        } == true,
                                        onClick = {
                                            navController.navigate(item.screen.route) {
                                                popUpTo(navController.graph.findStartDestination().id) {
                                                    saveState = true
                                                }
                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        }
                                    )
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Screen.MovieList.route,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(Screen.MovieList.route) {
                            MoviesScreen(
                                viewModel = viewModel,
                                onMovieClick = { movieId ->
                                    navController.navigate(
                                        Screen.MovieDetail.createRoute(movieId)
                                    )
                                }
                            )
                        }
                        composable(Screen.AddMovie.route) {
                            AddMovieScreen(
                                viewModel = viewModel,
                                onMovieAdded = {
                                    navController.navigate(Screen.MovieList.route) {
                                        popUpTo(Screen.MovieList.route) {
                                            inclusive = true
                                        }
                                    }
                                }
                            )
                        }
                        composable(Screen.MovieDetail.route) { backStackEntry ->
                            val movieId = backStackEntry.arguments?.getString("movieId") ?: ""
                            MovieDetailScreen(
                                movieId = movieId,
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() }
                            )


                        }
                        composable(Screen.Stats.route) {
                            StatsScreen(viewModel = viewModel)
                        }
                        composable(Screen.MovieDetail.route) { backStackEntry ->
                            val movieId = backStackEntry.arguments?.getString("movieId") ?: ""
                            MovieDetailScreen(
                                movieId = movieId,
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }

    }

}