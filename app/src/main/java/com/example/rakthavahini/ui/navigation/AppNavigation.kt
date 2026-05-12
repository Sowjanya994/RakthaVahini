package com.example.rakthavahini.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.rakthavahini.ui.screens.HomeScreen
import com.example.rakthavahini.ui.screens.RegisterScreen
import com.example.rakthavahini.ui.screens.SearchScreen
import com.example.rakthavahini.ui.screens.DonationScreen

object Routes {
    const val HOME = "home"
    const val REGISTER = "register"
    const val SEARCH = "search"
    const val DONATION = "donation"
}

@Composable
fun AppNavigation(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {

        composable(Routes.HOME) {
            HomeScreen(navController)
        }

        composable(Routes.REGISTER) {
            RegisterScreen(navController)
        }

        composable(Routes.SEARCH) {
            SearchScreen(navController)
        }
        composable(Routes.DONATION) {
            DonationScreen(navController)
        }
    }
}