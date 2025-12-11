plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    // --- CORRECCIÓN FINAL: VERSIÓN EXACTA PARA KOTLIN 2.0.21 ---
    id("com.google.devtools.ksp") version "2.0.21-1.0.27"
}

android {
    namespace = "com.example.level_up"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.level_up"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    // Kotlin 2.0 funciona mejor con Java 17
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")

    // --- NUEVAS DEPENDENCIAS AGREGADAS ---

    // 1. Jetpack Compose & Activity
    implementation("androidx.activity:activity-compose:1.9.0") // Actualizado a 1.9.0
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0") // ViewModel para Compose

    // 2. Retrofit y Gson (Para API)
    implementation("com.squareup.retrofit2:retrofit:2.11.0") // Versión más reciente
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")

    // 3. Corrutinas (Para tareas asíncronas)
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.0")

    // -------------------------------------

    implementation(platform("androidx.compose:compose-bom:2024.02.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")

    implementation("androidx.navigation:navigation-compose:2.7.7")

    // Room Database
    val roomVersion = "2.6.1"
    implementation("androidx.room:room-runtime:$roomVersion")
    implementation("androidx.room:room-ktx:$roomVersion")
    ksp("androidx.room:room-compiler:$roomVersion")

    // Coil (Imágenes)
    implementation("io.coil-kt:coil-compose:2.6.0")

    // Iconos Material Extendidos
    implementation("androidx.compose.material:material-icons-extended:1.6.0")

    // Testing
    testImplementation("io.mockk:mockk:1.13.7")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.7.3")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation(platform("androidx.compose:compose-bom:2024.02.00"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}