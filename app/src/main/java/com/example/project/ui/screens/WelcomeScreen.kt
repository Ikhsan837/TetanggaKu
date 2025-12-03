package com.example.project.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project.R
import com.example.project.ui.theme.WarmBackground
import com.example.project.ui.theme.PrimaryText

@Composable
fun WelcomeScreen(onLogin: () -> Unit, onSignUp: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmBackground)
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("Hello ✨", fontSize = 44.sp, color = PrimaryText)
                Text("Welcome to TetanggaKu")
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Button(onClick = onLogin, modifier = Modifier.fillMaxWidth()) {
                    Text("Log in")
                }

                Spacer(Modifier.height(12.dp))

                Button(onClick = onSignUp, modifier = Modifier.fillMaxWidth()) {
                    Text("Sign up")
                }
            }
        }

        Image(
            painter = painterResource(id = R.drawable.meerkat),
            contentDescription = null,
            modifier = Modifier.align(Alignment.BottomCenter).height(150.dp)
        )
    }
}
