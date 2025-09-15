package com.example.miapp.navigation

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.miapp.screens.AgendaScreen
import com.example.miapp.screens.ForgotPasswordScreen
import com.example.miapp.screens.HomeScreen
import com.example.miapp.screens.LoginApp

import com.example.miapp.ui.screens.RegisterScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNav() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.LOGIN) {
        composable(Routes.LOGIN) {
            LoginApp(
                onGoRegister = { navController.navigate(Routes.REGISTER) },
                onGoForgot = { navController.navigate(Routes.FORGOT) },
                onLoggedIn = {
                    // Navega a Home y limpia para que no vuelva al Login con “atrás”
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }
        composable(Routes.REGISTER) {
            RegisterScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.FORGOT) {
            ForgotPasswordScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.HOME) {
            HomeScreen(
                onLogout = {
                    // Vuelve al login y limpia
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(0) { inclusive = true }
                        launchSingleTop = true
                    }
                },
                onGoAgendar = { navController.navigate(Routes.AGENDA) }
            )
        }
        composable(Routes.AGENDA) {
            AgendaScreen(
                onBack = { navController.popBackStack() },
                onConfirm = { seleccion, total ->

                    // Por ahora, volvemos a HOME.
                    navController.popBackStack()
                }
            )
        }
    }
}