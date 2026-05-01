package com.example.jivanaframeyapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import com.example.jivanaframeyapp.Navigation.Screen
import com.example.jivanaframeyapp.ui.screen.*
import com.example.jivanaframeyapp.ui.component.BottomBar

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FrameyApp()
        }
    }
}

@Composable
fun FrameyApp() {
    val backStack = remember { mutableStateListOf<Screen>(Screen.Home) }

    Scaffold(
        bottomBar = { BottomBar(backStack) }
    ) { padding ->

        val current = backStack.last()

        Box(modifier = Modifier.padding(padding)) {
            when (current) {
                Screen.Home -> HomeScreen(backStack)
                Screen.Profile -> ProfileScreen()
                is Screen.Detail -> DetailScreen(current.frameName)
            }
        }
    }
}