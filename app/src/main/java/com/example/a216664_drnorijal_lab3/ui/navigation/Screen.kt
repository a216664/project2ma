package com.example.a216664_drnorijal_lab3.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Home : Screen("home", "Feed", Icons.Default.Home)
    object AddDonation : Screen("add_donation", "Donate", Icons.Default.AddCircle)
    object Calculation : Screen("calculation", "Calculation", Icons.Default.Analytics)
    object SummaryList : Screen("summary_list", "Summary List", Icons.AutoMirrored.Filled.List)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)

    object Detail : Screen("detail/{fridgeId}", "Item Detail", Icons.Default.Info) {
        fun createRoute(fridgeId: Int) = "detail/$fridgeId"
    }

    object Directions : Screen("directions/{fridgeName}", "Route Directions", Icons.Default.LocationOn) {
        fun createRoute(fridgeName: String) = "directions/$fridgeName"
    }
}
