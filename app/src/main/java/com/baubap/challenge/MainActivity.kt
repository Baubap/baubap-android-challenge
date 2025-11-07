package com.baubap.challenge

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.baubap.challenge.auth.presentation.login.LoginScreen
import com.baubap.challenge.auth.presentation.register.RegisterScreen
import com.baubap.challenge.home.presentation.HomeScreen
import com.baubap.challenge.navigation.Routes
import com.baubap.challenge.navigation.UserNavType
import com.baubap.challenge.ui.theme.BaubapChallengeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BaubapChallengeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AuthApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun AuthApp(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN,
        modifier = modifier
    ) {
        composable(
            route = Routes.HOME,
            arguments = listOf(navArgument(Routes.HOME_ARG) { type = UserNavType })
        ) { backStackEntry ->
            val user = backStackEntry.arguments?.getParcelable<com.baubap.challenge.auth.domain.model.User>(Routes.HOME_ARG)
            if (user != null) {
                HomeScreen(navController = navController, user = user)
            }
        }

        composable(Routes.REGISTER) {
            RegisterScreen(navController = navController)
        }

        composable(Routes.LOGIN) {
            LoginScreen(navController = navController)
        }
    }
}