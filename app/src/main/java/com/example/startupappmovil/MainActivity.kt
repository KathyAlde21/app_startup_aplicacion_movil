package com.example.startupappmovil

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.startupappmovil.ui.theme.StartupAppMovilTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Llamando a las funciones de demostración. 
        // La salida se verá en la ventana de Logcat en Android Studio.
        demonstrateNullSafety()
        demonstrateScopeFunctions()
        demonstrateCollections()

        enableEdgeToEdge()
        setContent {
            StartupAppMovilTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Creando un desarrollador de ejemplo para mostrar en la UI
                    val mainDeveloper = Developer("Kathy", "Kotlin", "Senior")
                    
                    // Mostrando el perfil del desarrollador
                    DeveloperProfile(
                        developer = mainDeveloper,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}