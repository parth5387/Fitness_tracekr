package com.example.fitness_tracekr

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.fitness_tracekr.ui.theme.Fitness_tracekrTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Fitness_tracekrTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black) // Black background
                            .padding(innerPadding),
                        contentAlignment = Alignment.Center // Center content
                    ) {
                        Text(
                            text = "Full Screen Fitness Tracker",
                            color = Color.White // Text visible on black
                        )
                    }
                }
            }
        }
    }
}
