package com.debrief.app.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.debrief.app.presentation.components.PrimaryButton
import com.debrief.app.ui.theme.DeBriefTheme

@Composable
fun ThemeDemo() {

    var message by remember {
        mutableStateOf("Your paperwork, made simpler.")
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->

        Column(
            modifier = Modifier.Companion
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "De-Brief.",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = "Understand. Organise. Act.",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.Companion.height(16.dp))

            Text(
                text = message,
                style = MaterialTheme.typography.headlineMedium
            )

            PrimaryButton(
                text = "Scan a letter",
                onClick = {
                    message = "Scanner coming soon."
                }
            )

            Card(
                colors = CardDefaults.cardColors(
                    containerColor =
                        MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier.Companion.padding(16.dp)
                ) {
                    Text(
                        text = "Saved letters",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.Companion.height(8.dp))

                    Text(
                        text = "No saved letters yet.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LightThemePreview() {
    DeBriefTheme(darkTheme = false) {
        ThemeDemo()
    }
}

@Preview(showBackground = true)
@Composable
private fun DarkThemePreview() {
    DeBriefTheme(darkTheme = true) {
        ThemeDemo()
    }
}