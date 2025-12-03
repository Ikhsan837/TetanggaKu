package com.example.project.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onOpenRequests: () -> Unit,
    onOpenProfile: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text("Home", style = MaterialTheme.typography.headlineLarge)

        Spacer(Modifier.height(20.dp))

        Button(onClick = onOpenRequests, modifier = Modifier.fillMaxWidth()) {
            Text("Lihat Permintaan")
        }

        Spacer(Modifier.height(10.dp))

        Button(onClick = onOpenProfile, modifier = Modifier.fillMaxWidth()) {
            Text("Profil")
        }
    }
}
