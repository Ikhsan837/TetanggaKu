package com.example.project.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RequestListScreen(
    onOpenDetail: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {

        Text("Daftar Permintaan", style = MaterialTheme.typography.headlineMedium)

        Spacer(Modifier.height(20.dp))

        // Dummy item
        Button(
            onClick = { onOpenDetail("1") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Permintaan #1")
        }

        Spacer(Modifier.height(10.dp))
    }
}
