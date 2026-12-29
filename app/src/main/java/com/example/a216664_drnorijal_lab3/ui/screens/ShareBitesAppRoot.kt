package com.example.a216664_drnorijal_lab3.ui.screens

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.a216664_drnorijal_lab3.ui.navigation.Screen
import com.example.a216664_drnorijal_lab3.viewmodel.ShareBitesViewModel

@Composable
fun ShareBitesAppRoot(viewModel: ShareBitesViewModel = viewModel()) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val fridges by viewModel.filteredFridges.collectAsStateWithLifecycle()
    val allFridges by viewModel.fridges.collectAsStateWithLifecycle()
    val totalItems by viewModel.totalAvailableFoodItems.collectAsStateWithLifecycle()
    val totalMeals by viewModel.totalMealsCount.collectAsStateWithLifecycle()
    val totalCo2Saved by viewModel.calculatedCo2SavedKg.collectAsStateWithLifecycle()
    val totalMethane by viewModel.calculatedMethanePreventedKg.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()

    val topLevelScreens = listOf(
        Screen.Home,
        Screen.AddDonation,
        Screen.Calculation,
        Screen.SummaryList,
        Screen.Profile
    )

    val showBottomBar = currentRoute in topLevelScreens.map { it.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(containerColor = MaterialTheme.colorScheme.surfaceVariant) {
                    val navigateTab: (String) -> Unit = { route ->
                        navController.navigate(route) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }

                    topLevelScreens.forEach { screen ->
                        NavigationBarItem(
                            icon = { Icon(screen.icon, contentDescription = screen.title) },
                            label = { Text(screen.title, fontSize = 11.sp, maxLines = 1) },
                            selected = currentRoute == screen.route,
                            onClick = { navigateTab(screen.route) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding),
            enterTransition = { fadeIn(animationSpec = tween(300)) + slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Start, tween(300)) },
            exitTransition = { fadeOut(animationSpec = tween(300)) + slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Start, tween(300)) },
            popEnterTransition = { fadeIn(animationSpec = tween(300)) + slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.End, tween(300)) },
            popExitTransition = { fadeOut(animationSpec = tween(300)) + slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.End, tween(300)) }
        ) {
            composable(Screen.Home.route) {
                ShareBitesHomeScreen(
                    fridges = fridges,
                    searchQuery = searchQuery,
                    selectedCategory = selectedCategory,
                    onSearchQueryChange = viewModel::updateSearchQuery,
                    onCategorySelect = viewModel::updateSelectedCategory,
                    onNavigateToDirections = { fridgeName -> navController.navigate(Screen.Directions.createRoute(fridgeName)) },
                    onNavigateToDetail = { fridgeId -> navController.navigate(Screen.Detail.createRoute(fridgeId)) },
                    onNavigateToAdd = { navController.navigate(Screen.AddDonation.route) },
                    onDeleteFridge = viewModel::deleteFridge
                )
            }

            composable(Screen.AddDonation.route) {
                AddDonationScreen(
                    onAddSubmit = { name, category, location, food ->
                        viewModel.addDonation(name, category, location, food)
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Home.route) { inclusive = true }
                        }
                    },
                    onAddAnotherSubmit = { name, category, location, food ->
                        viewModel.addDonation(name, category, location, food)
                    },
                    onNavigateToHome = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Home.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.Calculation.route) {
                CalculationProcessingScreen(
                    totalItemsCount = totalItems,
                    totalMealsCount = totalMeals,
                    totalCo2Saved = totalCo2Saved,
                    totalMethanePrevented = totalMethane,
                    totalHubsCount = allFridges.size,
                    onBackToHome = { navController.navigate(Screen.Home.route) }
                )
            }

            composable(
                route = Screen.Detail.route,
                arguments = listOf(navArgument("fridgeId") { type = NavType.IntType })
            ) { backStackEntry ->
                val fridgeId = backStackEntry.arguments?.getInt("fridgeId")
                val fridge = allFridges.find { it.id == fridgeId }
                if (fridge != null) {
                    FridgeDetailScreen(
                        fridge = fridge,
                        onBack = { navController.popBackStack() },
                        onNavigateToDirections = { name -> navController.navigate(Screen.Directions.createRoute(name)) },
                        onDeleteFridge = { id ->
                            viewModel.deleteFridge(id)
                            navController.popBackStack()
                        }
                    )
                } else {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Item not found.")
                    }
                }
            }

            composable(Screen.SummaryList.route) {
                SummaryListScreen(
                    fridges = allFridges,
                    totalItemsCount = totalItems,
                    onItemClick = { id -> navController.navigate(Screen.Detail.createRoute(id)) },
                    onAddClick = { navController.navigate(Screen.AddDonation.route) },
                    onDeleteFridge = viewModel::deleteFridge
                )
            }

            composable(Screen.Profile.route) {
                ProfileScreen(
                    totalItemsCount = totalItems,
                    totalCo2Saved = totalCo2Saved,
                    totalFridgesCount = allFridges.size
                )
            }

            composable(Screen.Directions.route) { backStackEntry ->
                val fridgeName = backStackEntry.arguments?.getString("fridgeName").orEmpty()
                DirectionsScreen(fridgeName = fridgeName, onBack = { navController.popBackStack() })
            }
        }
    }
}
