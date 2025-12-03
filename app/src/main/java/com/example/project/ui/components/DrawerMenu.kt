package com.example.project.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.project.R
import com.example.project.ui.theme.DrawerBlue

@Composable
fun DrawerMenu(onNavigate: (String) -> Unit = {}) {
    Column(
        modifier = Modifier
            .fillMaxHeight()
            .width(260.dp)
            .background(DrawerBlue)
            .padding(16.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.meerkat),
            contentDescription = null,
            modifier = Modifier.size(90.dp)
        )

        Spacer(Modifier.height(20.dp))
        Text("Meerkat")

        Spacer(Modifier.height(16.dp))
        DrawerRow("Profile") { onNavigate("profile") }
        DrawerRow("History") { onNavigate("history") }
        DrawerRow("Point") { onNavigate("point") }
        DrawerRow("Setting") { onNavigate("setting") }
    }
}

@Composable
fun DrawerRow(text: String, onClick: () -> Unit) {
    Text(text, modifier = Modifier.padding(vertical = 10.dp))
}
