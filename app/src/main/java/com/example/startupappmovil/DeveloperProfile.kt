package com.example.startupappmovil

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.startupappmovil.ui.theme.StartupAppMovilTheme

@Composable
fun DeveloperProfile(developer: Developer, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "Nombre: ${developer.name}")
        Text(text = "Lenguaje: ${developer.language}")
        Text(text = "Seniority: ${developer.seniority ?: "No definido"}")
    }
}

// 4. Ejemplo de Companion Object y Preview en Compose (Alternativa a ViewBinding)
class DeveloperProfileDefaults {
    companion object {
        @Composable
        fun previewDeveloper(): Developer {
            return Developer("Preview Developer", "Kotlin", "Senior")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DeveloperProfilePreview() {
    StartupAppMovilTheme {
        // Usamos el companion object para obtener data de preview
        DeveloperProfile(developer = DeveloperProfileDefaults.previewDeveloper())
    }
}
