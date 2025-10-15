package com.baubap.challenge.presentation.nav

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.baubap.challenge.presentation.ui.home.HomeScreenScaffold
import com.baubap.challenge.presentation.ui.login.LoginScreen
import com.baubap.challenge.presentation.ui.register.RegisterScreen
import com.baubap.challenge.presentation.viewmodel.AuthViewModel

@Composable
fun AuthApp(
    modifier: Modifier = Modifier,
    authViewModel: AuthViewModel = hiltViewModel()
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AuthRoutes.LOGIN,
        modifier = modifier
    ) {
        // Pantalla de Login
        composable(AuthRoutes.LOGIN) {
            LoginScreen(
                onNavigateToRegister = { navController.navigate(AuthRoutes.REGISTER) },
                onNavigateToHome = { navController.navigate(AuthRoutes.HOME) {
                    popUpTo(AuthRoutes.LOGIN) { inclusive = true }
                } },
                viewModel = authViewModel
            )
        }

        // Pantalla de Registro
        composable(AuthRoutes.REGISTER) {
            RegisterScreen(
                onNavigateToLogin = { navController.navigate(AuthRoutes.LOGIN) {
                    popUpTo(AuthRoutes.REGISTER) { inclusive = true }
                } },
                onNavigateToHome = { navController.navigate(AuthRoutes.HOME) {
                    popUpTo(AuthRoutes.REGISTER) { inclusive = true }
                } },
                viewModel = authViewModel
            )
        }

        composable(AuthRoutes.HOME) {
            HomeScreenScaffold(
                authViewModel = authViewModel,
                onLogout = {
                    authViewModel.logout()
                    navController.navigate(AuthRoutes.LOGIN) {
                        popUpTo(AuthRoutes.HOME) { inclusive = true }
                    }
                }
            )
        }


    }
}


