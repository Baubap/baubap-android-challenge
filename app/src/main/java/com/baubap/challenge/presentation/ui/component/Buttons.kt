package com.baubap.challenge.presentation.ui.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PrimaryButton(
    onClick: () -> Unit,
    enabled: Boolean,
    isLoading: Boolean? = null,
    label: String,
    loadingLabel: String? = null
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        enabled = enabled
    ) {
        if (isLoading != null && isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(16.dp),
                strokeWidth = 2.dp
            )
            Text(loadingLabel ?: "")
        } else {
            Text(label)
        }
    }
}

@Composable
fun SecondaryButton(
    onClick: () -> Unit,
    enabled: Boolean,
    label: String
) {
    TextButton(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        onClick = onClick,
        enabled = enabled
    ) {
        Text(label)
    }
}