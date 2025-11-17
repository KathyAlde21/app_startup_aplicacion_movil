**_<h1 align="center">:vulcan_salute: Proyecto Realizado con Andoid Studio - App Startup:computer:</h1>_**

**<h3>:blue_book: Contexto de la Actividad:</h3>**

<p>Una pequeña startup de desarrollo móvil tiene una aplicación Android hecha en Java que presenta varios problemas de mantenibilidad, errores de NullPointerException y dificultad para implementar nuevas funcionalidades modernas.</p>
<p>La empresa decidió migrar parte del código a Kotlin y te han contratado para realizar un diagnóstico y proponer mejoras.</p>

**<h3>:orange_book: Requerimiento:</h3>**

<p>Debe analizar el proyecto, identificar los beneficios de usar Kotlin, reconocer las diferencias con Java y desarrollar un pequeño módulo de ejemplo en Kotlin que demuestre:</p>
<ul>
    <li>Uso de Null Safety</li>
    <li>Scope Functions (let, apply, run)</li>
    <li>Manejo de datos con map y filter</li>
    <li>Un ejemplo básico de ViewBinding y uso de un companion object</li>
</ul>
<p>Al finalizar, deberá presentar:</p>
<ul>
    <li>Ventajas encontradas al usar Kotlin frente a Java Código Kotlin desarrollado como ejemplo de modernización Reflexión sobre el uso de Kotlin en la arquitectura y ciclo de vida de la app.</li>
</ul>

**<h3>📁 Estructura del Proyecto Android:</h3>**

```Android
📘 README.md
📁 app
├── 📁 manifest
│   └── 🟧 AndroidManifest.xml
├── 📁 java
│   ├── 📁 com.example.holamundo
│   │   ├── 📁 ui
│   │   │   └── 📁 theme
│   │   │    ├── 🟦 Color.kt
│   │   │    ├── 🟦 Theme.kt
│   │   │    └── 🟦 Type.kt
|   |   ├── 🟦 DeveloperProfile.kt
|   |   ├── 🟦 KotlinFeaturesDemo.kt
│   │   └── 🟦 MainActivity.kt
│   ├── 📁 com.example.holamundo (android Test)
│   │   └── 🟦 ExampleInstrumentedTest.java
│   └── 📁 com.example.holamundo (test)
│       └── 🟦 ExampleUnitTest.java
├── 📁 java (generated)
├── 📁 res
│   ├── 📁 drawable
│   │   │    ├── 🖼️ codigo_proyecto.jpg
│   │   │    ├── 🖼️ startup_emulador.png
│   │   │    ├── 🟧 ic_launcher_background.xml
│   │   │    └── 🟧 ic_launcher_foreground.xml
│   ├── 📁 layout
│   ├── 📁 mipmap
│   │   ├── 📁 ic_launcher
│   │   └── 📁 ic_launcher_round
│   ├── 📁 values
│   │   ├── 📁themes
│   │   │   ├── 🟧 themes.xml
│   │   │   └── 🟧 themes.xml (night)
│   │   ├── 🟧 colors.xml
│   │   └── 🟧 strings.xml
│   └── 📁 xml
📁 Gradle Scripts
├── 🟦 build.gradle.kts (Project: HolaMundo)
├── 🟦 build.gradle.kts (Module: app)
├── 🟦 proguard-rules.pro (ProGuard rules for ":app")
├── 🟦 gradle.properties (Project properties)
├── 🟦 gradle-wrapper.properties (Gradle Version)
├── 🟦 libs.versions.toml (version Catalog "libs")
├── 🟦 local.properties (SDK Location)
└── 🟦 settings.gradle.kts (Project Settings)
```

**<h3>:book: Imagen general del proyecto:</h3>**

<img src="./app/src/main/res/drawable/codigo_proyecto.jpg" alt="Proyecto Vista General" style="width: 80%;">

**<h3>:book: Capturas de pantalla de la interfaz de usuario final:</h3>**

<img src="./app/src/main/res/drawable/startup_emulador.png" alt="Vista Celular" style="width: 40%;">