package com.animalai.studio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
override fun onCreate(savedInstanceState: Bundle?) {
super.onCreate(savedInstanceState)
setContent {
AnimalStudio()
}
}
}

@Composable
fun AnimalStudio() {
var animal by remember { mutableStateOf("Monkey") }

MaterialTheme(
    colorScheme = darkColorScheme(
        primary = Color(0xFFFFB547)
    )
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF10131B))
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            "ANIMAL AI STUDIO",
            color = Color(0xFFFFB547),
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "Create Your 3D Animal World",
            color = Color.White
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(
                    Color(0xFF293448),
                    RoundedCornerShape(20.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text("🐵  🦁  🐶", fontSize = 48.sp)
        }

        Text("SELECT ANIMAL", color = Color(0xFFFFB547))

        listOf("Monkey", "Lion", "Dog", "Cat").forEach {
            Button(
                onClick = { animal = it },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(it)
            }
        }

        Text(
            "Selected Animal: $animal",
            color = Color.White
        )

        Text("ANIMATION TOOLS", color = Color(0xFFFFB547))

        listOf(
            "Voice & Lip Sync",
            "Hand Movement",
            "Body Animation",
            "Facial Expressions",
            "Video Export"
        ).forEach {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF1C2230)
                )
            ) {
                Text(
                    it,
                    color = Color.White,
                    modifier = Modifier.padding(14.dp)
                )
            }
        }
    }
}

}
