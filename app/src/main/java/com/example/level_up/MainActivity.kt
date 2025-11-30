package com.example.level_up

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.level_up.navigation.AppNav
import com.example.level_up.ui.theme.BlackBackground
import com.example.level_up.ui.theme.Level_upTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Level_upTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = BlackBackground
                ) {
                    // CONECTAMOS LA NAVEGACIÓN REAL
                    AppNav()
                }
            }
        }
    }
}