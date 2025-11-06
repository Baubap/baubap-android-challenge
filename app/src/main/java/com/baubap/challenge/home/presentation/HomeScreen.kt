package com.baubap.challenge.home.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.baubap.challenge.auth.presentation.login.LoginViewModel
import com.baubap.challenge.auth.presentation.register.RegisterViewModel
import com.baubap.challenge.navigation.Route
import org.koin.androidx.compose.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState

@Composable
fun HomeScreen(
    navController: NavController,
    registerViewModel: RegisterViewModel = koinViewModel(),
    loginViewModel: LoginViewModel = koinViewModel()
) {
    val loginState by loginViewModel.collectAsState()
    val registerState by registerViewModel.collectAsState()

    val currentUser = loginState.user ?: registerState.user

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "¡Bienvenido!",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        currentUser?.let { user ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Información del Usuario",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    Text(
                        text = "Email: ${user.email}",
                        modifier = Modifier.padding(bottom = 4.dp)
                    )

                    Text(
                        text = "Token: ${user.token.take(20)}...",
                        modifier = Modifier.padding(bottom = 4.dp)
                    )

                    user.id?.let { id ->
                        Text(
                            text = "ID: $id",
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }
                }
            }
        }

        Button(
            onClick = {
                navController.navigate(Route.Home)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cerrar Sesión")
        }
    }
}