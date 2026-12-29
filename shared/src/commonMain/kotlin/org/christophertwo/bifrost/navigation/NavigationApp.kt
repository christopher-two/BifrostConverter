package org.christophertwo.bifrost.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.christophertwo.bifrost.features.calculator.presentation.calculator.CalculatorScreen
import org.christophertwo.bifrost.features.start.presentation.start.StartScreen
import org.christophertwo.bifrost.navigation.route.CalculatorRoute
import org.christophertwo.bifrost.navigation.route.StartRoute

@Composable
fun NavigationApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = CalculatorRoute.route
    ) {
        composable(
            route = CalculatorRoute.route
        ) {
            CalculatorScreen()
        }
        composable(
            route = StartRoute.route
        ) {
            StartScreen(
                onNavigateToCalculator = { navController.navigate(CalculatorRoute.route) }
            )
        }
    }
}
