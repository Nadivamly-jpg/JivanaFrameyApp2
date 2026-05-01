package com.example.jivanaframeyapp.ui.screen

import androidx.compose.runtime.Composable

import androidx.compose.runtime.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jivanaframeyapp.Navigation.Screen

@Composable
fun HomeScreen(backStack: MutableList<Screen>) {

    val frames = listOf("Lucu", "Bunga", "Aesthetic")

    LazyVerticalGrid(columns = GridCells.Fixed(2)) {

        items(frames) { frame ->

            Card(
                modifier = Modifier
                    .padding(10.dp)
                    .clickable {
                        backStack.add(Screen.Detail(frame))
                    }
            ) {
                Box(
                    modifier = Modifier
                        .height(120.dp)
                        .fillMaxWidth(),
                    contentAlignment = androidx.compose.ui.Alignment.Center
                ) {
                    Text(frame)
                }
            }
        }
    }
}