package com.example.afrikaai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CompassCalibration
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.afrikaai.ui.screens.AskScreen
import com.example.afrikaai.ui.screens.ExploreScreen
import com.example.afrikaai.ui.screens.TranslateScreen
import com.example.afrikaai.ui.screens.VisionScreen
import com.example.afrikaai.ui.theme.AfrikaAITheme
import com.example.afrikaai.viewmodel.AfrikaViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: AfrikaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AfrikaAITheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route ?: "ask"

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        NavigationBar {
                            NavigationBarItem(
                                selected = currentRoute == "ask",
                                onClick = {
                                    if (currentRoute != "ask") {
                                        navController.navigate("ask") {
                                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                },
                                icon = { Icon(Icons.Default.Chat, contentDescription = "Ask") },
                                label = { Text("Ask") }
                            )
                            NavigationBarItem(
                                selected = currentRoute == "translate",
                                onClick = {
                                    if (currentRoute != "translate") {
                                        navController.navigate("translate") {
                                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                },
                                icon = { Icon(Icons.Default.Language, contentDescription = "Translate") },
                                label = { Text("Translate") }
                            )
                            NavigationBarItem(
                                selected = currentRoute == "explore",
                                onClick = {
                                    if (currentRoute != "explore") {
                                        navController.navigate("explore") {
                                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                },
                                icon = { Icon(Icons.Default.CompassCalibration, contentDescription = "Explore") },
                                label = { Text("Explore") }
                            )
                            NavigationBarItem(
                                selected = currentRoute == "vision",
                                onClick = {
                                    if (currentRoute != "vision") {
                                        navController.navigate("vision") {
                                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                },
                                icon = { Icon(Icons.Default.Visibility, contentDescription = "Vision") },
                                label = { Text("Vision") }
                            )
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "ask",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("ask") {
                            AskScreen(viewModel = viewModel)
                        }
                        composable("translate") {
                            TranslateScreen(viewModel = viewModel)
                        }
                        composable("explore") {
                            ExploreScreen(
                                viewModel = viewModel,
                                onNavigateAsk = {
                                    navController.navigate("ask") {
                                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            )
                        }
                        composable("vision") {
                            VisionScreen(
                                viewModel = viewModel,
                                onNavigateAsk = {
                                    navController.navigate("ask") {
                                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                onNavigateTranslate = {
                                    navController.navigate("translate") {
                                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                onNavigateExplore = {
                                    navController.navigate("explore") {
                                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
