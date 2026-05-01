package com.example.jivanaframeyapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

class AuthActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AuthScreen {
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }
    }
}

