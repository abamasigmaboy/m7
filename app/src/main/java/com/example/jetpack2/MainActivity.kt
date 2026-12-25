package com.example.jetpack2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.jetpack2.ui.screens.DashboardScreen
import com.example.jetpack2.ui.screens.GraphScreen
import com.example.jetpack2.ui.screens.OnboardingScreen
import com.example.jetpack2.ui.theme.JetPack2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetPack2Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Простая навигация по экранам без сторонних библиотек:
                    // 0 — онбординг, 1 — график, 2 — дашборд
                    var screen by rememberSaveable { mutableIntStateOf(0) }
                    Crossfade(targetState = screen, label = "screen") { current ->
                        when (current) {
                            0 -> OnboardingScreen(onNext = { screen = 1 })
                            1 -> GraphScreen(onNext = { screen = 2 })
                            else -> DashboardScreen()
                        }
                    }
                }
            }
        }
    }
}
