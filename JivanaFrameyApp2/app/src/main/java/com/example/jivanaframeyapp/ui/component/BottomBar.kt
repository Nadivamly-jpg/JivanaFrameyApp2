package com.example.jivanaframeyapp.ui.component

import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.example.jivanaframeyapp.Navigation.Screen

@Composable
fun BottomBar(backStack: MutableList<Screen>) {

    NavigationBar {
        NavigationBarItem(
            selected = false,
            onClick = { backStack.add(Screen.Home) },
            icon = { Text("Home") }
        )

        NavigationBarItem(
            selected = false,
            onClick = { backStack.add(Screen.Profile) },
            icon = { Text("Profile") }
        )
    }
}