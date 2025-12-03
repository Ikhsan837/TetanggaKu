package com.example.project.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RequestDetailScreen(requestId: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {

        Text("Detail Permintaan ID: $requestId", style = MaterialTheme.typography.headlineMedium)

        Spacer(Modifier.height(20.dp))

        Button(onClick = {}, modifier = Modifier.fillMaxWidth()) {
            Text("Saya Bantu")
        }

        Spacer(Modifier.height(10.dp))

        Button(onClick = {}, modifier = Modifier.fillMaxWidth()) {
            Text("Tandai Selesai")
        }
    }
}
