package com.example.jivanaframeyapp.ui.screen

import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProfileScreen() {

    Column(modifier = Modifier.padding(20.dp)) {
        Text("Nama: Jihan")
        Text("Email: jihan@email.com")
    }
}