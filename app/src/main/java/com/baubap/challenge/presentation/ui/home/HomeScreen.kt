package com.baubap.challenge.presentation.ui.home

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.baubap.challenge.presentation.nav.AuthRoutes
import com.baubap.challenge.presentation.ui.profile.ProfileScreen
import com.baubap.challenge.presentation.viewmodel.AuthViewModel

/**
 * Scaffold that contains a bottom navigation bar with two tabs: Home list and Profile.
 * Uses a NavHost to switch between the tabs and displays the corresponding Composable.
 */
@Composable
fun HomeScreenScaffold(
    authViewModel: AuthViewModel = hiltViewModel(),
    onLogout: () -> Unit
) {
    val navController = rememberNavController()

    // Define tabs for the bottom navigation
    val tabs = listOf(
        TabItem("Home", AuthRoutes.HOME_LIST, Icons.Default.Home),
        TabItem("Profile", AuthRoutes.HOME_PROFILE, Icons.Default.Person)
    )

    Scaffold(
        // Bottom navigation bar
        bottomBar = {
            NavigationBar {
                val currentDestination =
                    navController.currentBackStackEntryAsState().value?.destination
                tabs.forEach { tab ->
                    NavigationBarItem(
                        selected = currentDestination?.route == tab.route,
                        onClick = {
                            navController.navigate(tab.route) {
                                launchSingleTop = true
                                popUpTo(AuthRoutes.HOME_LIST) { saveState = true }
                                restoreState = true
                            }
                        },
                        label = { Text(tab.title) },
                        icon = { Icon(tab.icon, contentDescription = tab.title) }
                    )
                }
            }
        }
    ) { padding ->
        // NavHost for tab navigation
        NavHost(
            navController = navController,
            startDestination = AuthRoutes.HOME_LIST,
            modifier = Modifier.padding(padding)
        ) {
            composable(AuthRoutes.HOME_LIST) {
                HomeListScreen()
            }

            composable(AuthRoutes.HOME_PROFILE) {
                ProfileScreen(
                    viewModel = authViewModel,
                    onLogout = onLogout
                )
            }
        }
    }
}


data class TabItem(val title: String, val route: String, val icon: ImageVector)

