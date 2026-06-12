plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)

    // For dependency injection (Dagger Hilt)
    alias(libs.plugins.google.dagger.hilt.android)

    // For KSP — code generation (Room, Moshi, Hilt)
    alias(libs.plugins.google.devtools.ksp)
}

android {
    namespace = "mm.com.wave.intern.typicode"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "mm.com.wave.intern.typicode"
        minSdk = 24
        targetSdk = 36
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
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)


    // For Kotlin Coroutines — tests
    testImplementation(libs.kotlinx.coroutines.test)
    // For Kotlin Coroutines
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.kotlinx.coroutines.core)
//    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.10.0")
//    implementation(libs.androidx.lifecycle.viewmodel.compose)

    implementation(libs.androidx.lifecycle.viewmodel.compose)




    implementation("com.squareup.retrofit2:retrofit:2.11.0")

    // Moshi converter
    implementation("com.squareup.retrofit2:converter-moshi:2.11.0")

    // Moshi
    implementation("com.squareup.moshi:moshi:1.15.1")
    implementation("com.squareup.moshi:moshi-kotlin:1.15.1")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
    implementation("androidx.navigation:navigation-compose:2.8.0")


    // For dependency injection (Dagger Hilt)
    implementation(libs.hilt.android)
    implementation(libs.hilt.navigation.compose)
    "ksp"(libs.hilt.android.compiler)

}