package com.example.jivanaframeyapp.Navigation

sealed class Screen {
    object Home : Screen()
    object Profile : Screen()
    data class Detail(val frameName: String) : Screen()
}