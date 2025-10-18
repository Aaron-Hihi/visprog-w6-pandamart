package com.aaron.pandamartapp.routing

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.aaron.pandamartapp.ui.view.fooddelivery.FoodDeliveryScreen
import com.aaron.pandamartapp.ui.view.home.HomeScreen
import com.aaron.pandamartapp.ui.view.pandamart.PandamartScreen


enum class AppView(val title: String, val image: ImageVector? = null) {
    HomeScreen("Home Screen"),
    FoodDeliveryActivity("Food Delivery"),
    PandamartActivity("Pandamart")
}

//@Composable
//fun PandaMartTopNavBar() {
//    currentView: AppValue?,
//
//}
//


@Composable
fun AppRouting() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val currentRoute = currentDestination?.route
    val currentView = AppView.entries.find { it.name == currentRoute }

    Scaffold (

    ) { innerPadding ->
        NavHost(
            modifier = Modifier.padding(innerPadding),
            navController = navController,
            startDestination = AppView.HomeScreen.name
        ) {
            composable(route = AppView.HomeScreen.name) {
                HomeScreen(navController = navController)
            }

            composable(route = AppView.FoodDeliveryActivity.name) {
                FoodDeliveryScreen()
            }

            composable(route = AppView.PandamartActivity.name) {
                PandamartScreen(navController = navController)
            }
        }
    }
}