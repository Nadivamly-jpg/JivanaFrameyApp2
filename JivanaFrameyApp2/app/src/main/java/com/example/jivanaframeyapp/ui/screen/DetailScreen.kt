package com.example.jivanaframeyapp.ui.screen

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import com.example.jivanaframeyapp.R

@Composable
fun DetailScreen(name: String) {

    var imageUri by remember { mutableStateOf<android.net.Uri?>(null) }

    val launcher = rememberLauncherForActivityResult(
        contract = androidx.activity.result.contract.ActivityResultContracts.GetContent()
    ) { uri ->
        imageUri = uri
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Frame: $name")

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            launcher.launch("image/*")
        }) {
            Text("Pilih Foto")
        }

        Spacer(modifier = Modifier.height(20.dp))

        // 🔥 INI BAGIAN FOTO + FRAME
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        ) {

            // FOTO USER
            imageUri?.let {
                AsyncImage(
                    model = it,
                    contentDescription = null,
                    modifier = Modifier.matchParentSize()
                )
            }

            // FRAME
            Image(
                painter = painterResource(id = R.drawable.frame_lucu),
                contentDescription = null,
                modifier = Modifier.matchParentSize()
            )
        }
    }
}