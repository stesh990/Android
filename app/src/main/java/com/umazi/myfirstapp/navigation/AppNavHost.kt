package com.umazi.myfirstapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.umazi.myfirstapp.ui.theme.screens.home.HomeScreen
import com.umazi.myfirstapp.ui.theme.screens.login.LoginScreen
import com.umazi.myfirstapp.ui.theme.screens.register.RegisterScreen
import com.umazi.myfirstapp.ui.theme.screens.dashboard.DashboardScreen
import com.umazi.myfirstapp.ui.theme.screens.splash.SplashScreen
import com.umazi.myfirstapp.ui.theme.screens.intent.IntentScreen
import com.umazi.myfirstapp.ui.theme.screens.calculator.CalculatorScreen
import com.umazi.myfirstapp.ui.theme.screens.safaricom.SafaricomScreen

@Composable
fun AppNavHost(modifier: Modifier = Modifier,
               navController: NavHostController = rememberNavController(),
               startDestination: String = ROUTE_SPLASH) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = startDestination
    ) {
        composable(ROUTE_SPLASH) {
            SplashScreen(navController)
        }
        composable(ROUTE_HOME) {
            HomeScreen(navController)
        }
        composable(ROUTE_REGISTER) {
            RegisterScreen(navController)
        }
        composable(ROUTE_LOGIN) {
            LoginScreen(navController)
        }
        composable(ROUTE_DASHBOARD) {
            DashboardScreen(navController)
        }
        composable(ROUTE_INTENT) {
            IntentScreen(navController)
        }
        composable(ROUTE_CALCULATOR) {
            CalculatorScreen(navController)
        }
        composable (ROUTE_SAFARICOM){
            SafaricomScreen(navController)
        }
    }
}
