package com.example.startupappmovil

import android.util.Log

// 1. Data Class y Null Safety
data class Developer(val name: String, var language: String, var seniority: String?)

fun demonstrateNullSafety() {
    // Creamos un desarrollador con seniority nulo
    val juniorDeveloper = Developer("Kathy", "Kotlin", null)

    // Uso seguro del operador ?.
    // Si seniority es nulo, la expresion devuelve null en lugar de un NullPointerException
    val seniorityLength = juniorDeveloper.seniority?.length
    Log.d("NullSafety", "Longitud del seniority: ${seniorityLength ?: "No especificado"}") // Elvis operator ?:

    // Cambiamos el seniority
    juniorDeveloper.seniority = "Junior"
    val newSeniorityLength = juniorDeveloper.seniority?.length
    Log.d("NullSafety", "Nueva longitud del seniority: $newSeniorityLength")
}

// 2. Scope Functions (let, apply, run)
fun demonstrateScopeFunctions() {
    val developer = Developer("Alex", "Kotlin", "Semi-Senior")

    // A. 'apply': Se usa para configurar un objeto. Retorna el mismo objeto.
    val configuredDeveloper = developer.apply {
        this.seniority = "Senior" // 'this' se refiere a 'developer'
        Log.d("ScopeFunctions", "Dentro de apply: El seniority de ${this.name} es ${this.seniority}")
    }
    Log.d("ScopeFunctions", "Fuera de apply: El seniority de ${configuredDeveloper.name} es ${configuredDeveloper.seniority}")


    // B. 'let': Se usa para ejecutar un bloque de código en un objeto no nulo. Retorna el resultado del bloque.
    val resultFromLet = developer.seniority?.let { currentSeniority ->
        // 'it' (o 'currentSeniority') es el valor no nulo de developer.seniority
        Log.d("ScopeFunctions", "Dentro de let: El seniority es $currentSeniority")
        "El seniority actual es: $currentSeniority" // Esta es la ultima expresion, la que se retorna
    }
    Log.d("ScopeFunctions", "Resultado de let: $resultFromLet")


    // C. 'run': Combina 'let' y 'apply'. Accede al objeto como 'this' y retorna el resultado de la lambda.
    val resultFromRun = developer.run {
        Log.d("ScopeFunctions", "Dentro de run: Modificando a ${this.name}")
        this.language = "Java" // Podemos modificar el objeto
        "Cambiado a ${this.language}" // Y tambien retornar un valor diferente
    }
    Log.d("ScopeFunctions", "Resultado de run: $resultFromRun. Lenguaje actual: ${developer.language}")
}


// 3. Manejo de datos con map y filter
fun demonstrateCollections() {
    val developers = listOf(
        Developer("Maria", "Kotlin", "Senior"),
        Developer("Carlos", "Java", "Junior"),
        Developer("Laura", "Kotlin", "Semi-Senior"),
        Developer("Pedro", "Python", "Junior")
    )

    // 'filter': Seleccionar solo los desarrolladores de Kotlin
    val kotlinDevelopers = developers.filter { it.language == "Kotlin" }
    Log.d("Collections", "Desarrolladores Kotlin: $kotlinDevelopers")

    // 'map': Obtener solo los nombres de los desarrolladores de Kotlin
    val kotlinDeveloperNames = kotlinDevelopers.map { it.name }
    Log.d("Collections", "Nombres de desarrolladores Kotlin: $kotlinDeveloperNames")

    // Combinando filter y map
    val juniorNames = developers.filter { it.seniority == "Junior" }.map { it.name }
    Log.d("Collections", "Nombres de desarrolladores Junior: $juniorNames")
}

