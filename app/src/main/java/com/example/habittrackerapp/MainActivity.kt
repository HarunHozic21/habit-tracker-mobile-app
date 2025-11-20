package com.example.habittrackerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.habittrackerapp.navigation.Screen
import com.example.habittrackerapp.ui.screens.*
import com.example.habittrackerapp.ui.theme.HabitTrackerAppTheme
import com.example.habittrackerapp.ui.theme.ThemeManager

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val themeManager = viewModel<ThemeManager>()

            HabitTrackerAppTheme(
                darkTheme = themeManager.isDarkTheme
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HabitTrackerApp(themeManager = themeManager)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HabitTrackerApp(themeManager: ThemeManager) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomNavItems = listOf(
        Screen.Home,
        Screen.Achievements,
        Screen.Settings
    )

    val screensWithBottomNav = bottomNavItems.map { it.route }
    val currentScreenForTitle = Screen.fromRoute(currentRoute)

    Scaffold(
        topBar = {
            if (currentRoute != Screen.Login.route && currentRoute != "register") {
                TopAppBar(
                    title = { Text(currentScreenForTitle?.title ?: "") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    ),
                    navigationIcon = {
                        val isTopLevelBottomNavScreen = currentRoute in screensWithBottomNav
                        if (!isTopLevelBottomNavScreen && navController.previousBackStackEntry != null) {
                            IconButton(onClick = { navController.navigateUp() }) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "Back"
                                )
                            }
                        }
                    }
                )
            }
        },
        bottomBar = {
            if (currentRoute in screensWithBottomNav) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    bottomNavItems.forEach { screen ->
                        NavigationBarItem(
                            icon = { Icon(screen.icon, contentDescription = screen.title) },
                            label = { Text(screen.title) },
                            selected = currentRoute == screen.route,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Login.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Login.route) {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    },
                    onNavigateToRegister = {
                        navController.navigate("register")
                    }
                )
            }

            composable("register") {
                RegisterScreen(
                    onRegisterSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo("register") { inclusive = true }
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    },
                    onNavigateToLogin = {
                        navController.popBackStack()
                    }
                )
            }

            composable(Screen.Home.route) {
                HomeScreen(
                    onAddHabitClick = { navController.navigate(Screen.AddHabit.route) },
                    onHabitClick = { habitId -> navController.navigate("${Screen.HabitDetail.route.substringBefore("/{")}/$habitId") }
                )
            }

            composable(Screen.Achievements.route) {
                AchievementsScreen()
            }

            composable(Screen.Settings.route) {
                SettingsScreen(
                    themeManager = themeManager,
                    onNavigateBack = { navController.popBackStack() },
                    onLogoutClick = {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(Screen.AddHabit.route) {
                AddHabitScreen(
                    onHabitSaved = { navController.popBackStack() },
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable(Screen.HabitDetail.route) { backStackEntry ->
                val habitId = backStackEntry.arguments?.getString("habitId")?.toIntOrNull() ?: 0
                HabitDetailScreen(
                    habitId = habitId,
                    onNavigateBack = { navController.popBackStack() },
                    onEditHabit = { id -> navController.navigate("${Screen.EditHabit.route.substringBefore("/{")}/$id") }
                )
            }

            composable(Screen.EditHabit.route) { backStackEntry ->
                val habitId = backStackEntry.arguments?.getString("habitId")?.toIntOrNull() ?: 0
                EditHabitScreen(
                    habitId = habitId,
                    onNavigateBack = { navController.popBackStack() },
                    onHabitUpdated = { navController.popBackStack() },
                    onHabitDeleted = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Home.route) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    val themeManager = ThemeManager()
    HabitTrackerAppTheme(
        darkTheme = themeManager.isDarkTheme
    ) {
        HabitTrackerApp(themeManager = themeManager)
    }
}