package com.example.level_up

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.level_up.navigation.AppNav // Tu navegación completa
import com.example.level_up.ui.theme.Level_upTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Level_upTheme {
                // Volvemos a la navegación completa.
                // Como el ViewModel (dentro de AppNav -> MuestraDatosScreen)
                // llama a "inicializarDatosSiEsNecesario", la descarga
                // comenzará automáticamente apenas abra la app.
                AppNav()
            }
        }
    }
}