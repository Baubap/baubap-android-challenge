package com.baubap.challenge.presentation.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navDeepLink
import androidx.navigation.compose.navigation
import com.baubap.challenge.presentation.ui.auth.AuthViewModel
import com.baubap.challenge.presentation.ui.auth.LoginScreen
import com.baubap.challenge.presentation.ui.auth.RegisterScreen
import com.baubap.challenge.presentation.ui.auth.HomeScreen
import kotlinx.serialization.Serializable

@Serializable
data object AppGraph

fun NavGraphBuilder.appGraph(
    navController: NavController,
    authViewModel: AuthViewModel
) {
    navigation<AppGraph>(
        startDestination = NavigationScreens.LoginScreen
    ) {
        composable<NavigationScreens.LoginScreen>(
            deepLinks = listOf(navDeepLink { uriPattern = DeepLinkPaths.LOGIN_SCREEN })
        ) {
            LoginScreen(
                onNavigateToRegister = {
                    navController.navigate(NavigationScreens.RegisterScreen)
                },
                onNavigateToHome = {
                    navController.navigate(NavigationScreens.HomeScreen)
                },
                viewModel = authViewModel
            )
        }
        composable<NavigationScreens.RegisterScreen>(
            deepLinks = listOf(navDeepLink { uriPattern = DeepLinkPaths.REGISTER_SCREEN })
        ) {
            RegisterScreen(
                onNavigateToLogin = {
                    navController.navigate(NavigationScreens.LoginScreen)
                },
                onNavigateToHome = {
                    navController.navigate(NavigationScreens.HomeScreen)
                },
                viewModel = authViewModel
            )
        }
        composable<NavigationScreens.HomeScreen>(
            deepLinks = listOf(navDeepLink { uriPattern = DeepLinkPaths.HOME_SCREEN })
        ) {
            HomeScreen(
                onLogout = {
                    navController.navigate(NavigationScreens.LoginScreen)
                },
                viewModel = authViewModel
            )
        }
    }
}
