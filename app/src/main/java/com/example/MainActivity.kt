package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.navigation.NavGraph
import com.example.ui.screens.SplashScreen
import com.example.ui.theme.CricHubTheme
import com.example.ui.viewmodel.CricViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CricHubTheme {
                var showSplash by remember { mutableStateOf(true) }
                val viewModel: CricViewModel = viewModel()

                if (showSplash) {
                    SplashScreen(onTimeout = { showSplash = false })
                } else {
                    NavGraph(viewModel = viewModel)
                }
            }
        }
    }
}
