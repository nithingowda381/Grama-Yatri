package com.gramayatri.app.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.gramayatri.app.ui.AuthState
import com.gramayatri.app.ui.MainViewModel
import com.gramayatri.app.ui.auth.AuthScreen
import com.gramayatri.app.ui.auth.RegisterScreen
import com.gramayatri.app.ui.dashboard.DashboardScreen
import com.gramayatri.app.ui.district.DistrictSelectionScreen

sealed class Screen(val route: String) {
    object Auth : Screen("auth")
    object Register : Screen("register")
    object DistrictSelection : Screen("district_selection")
    object Dashboard : Screen("dashboard")
}

@Composable
fun GramaYatriNavHost(mainViewModel: MainViewModel = hiltViewModel()) {
    val navController = rememberNavController()
    val authState by mainViewModel.authState.collectAsState()

    val startDestination = when (authState) {
        is AuthState.Authenticated -> Screen.Dashboard.route
        is AuthState.NeedsDistrict -> Screen.DistrictSelection.route
        else -> Screen.Auth.route
    }

    if (authState == AuthState.Loading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    NavHost(navController = navController, startDestination = startDestination) {
        composable(Screen.Auth.route) {
            AuthScreen(
                onAuthSuccess = {
                    navController.navigate(Screen.DistrictSelection.route) {
                        popUpTo(Screen.Auth.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                }
            )
        }
        composable(Screen.Register.route) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(Screen.DistrictSelection.route) {
                        popUpTo(Screen.Auth.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }
        composable(Screen.DistrictSelection.route) {
            DistrictSelectionScreen(onDistrictSelected = {
                navController.navigate(Screen.Dashboard.route) {
                    popUpTo(Screen.DistrictSelection.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Dashboard.route) {
            DashboardScreen(onLogout = {
                navController.navigate(Screen.Auth.route) {
                    popUpTo(Screen.Dashboard.route) { inclusive = true }
                }
            })
        }
    }
}
