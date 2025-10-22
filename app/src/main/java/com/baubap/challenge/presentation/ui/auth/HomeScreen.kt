package com.baubap.challenge.presentation.ui.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.baubap.challenge.R
import com.baubap.challenge.presentation.theme.BaubapChallengeTheme
import com.baubap.challenge.presentation.ui.component.SecondaryButton
import org.orbitmvi.orbit.compose.collectAsState

@Composable
fun HomeScreen(
    onLogout: () -> Unit,
    viewModel: AuthViewModel
) {
    val state by viewModel.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.home_title),
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        state.user?.let { user ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = stringResource(R.string.user_information),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    Text(
                        text = stringResource(R.string.email) + ": ${user.email}",
                        modifier = Modifier.padding(bottom = 4.dp)
                    )

                    Text(
                        text = stringResource(R.string.token) + ": ${user.token.take(20)}...",
                        modifier = Modifier.padding(bottom = 4.dp)
                    )

                    user.id?.let { id ->
                        Text(
                            text = stringResource(R.string.id) + " $id",
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }
                }
            }
        }

        SecondaryButton(
            onClick = {
                viewModel.logout()
                onLogout()
            },
            enabled = true,
            label = stringResource(R.string.log_out)
        )
    }
}

@Preview
@Composable
fun HomeScreenPreview() {
    val viewModel = hiltViewModel<AuthViewModel>()
    BaubapChallengeTheme {
        HomeScreen(
            onLogout = {},
            viewModel
        )
    }
}