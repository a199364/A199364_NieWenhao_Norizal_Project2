
plugins {

    alias(libs.plugins.android.application)

    alias(libs.plugins.kotlin.compose)

    // Room Database: KSP
    alias(libs.plugins.ksp)

    // Project 2: Firebase
    id("com.google.gms.google-services")
}

android {

    namespace = "com.example.ftsmnavigator"

    compileSdk {
        version = release(37)
    }

    defaultConfig {

        applicationId = "com.example.ftsmnavigator"

        minSdk = 24
        targetSdk = 37

        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner =
            "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {

        release {

            optimization {
                enable = true

                packageScope = setOf(
                    "androidx.**",
                    "kotlin.**",
                    "kotlinx.**"
                )
            }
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

    // =========================================
    // Jetpack Compose
    // =========================================

    implementation(
        platform(libs.androidx.compose.bom)
    )

    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)

    // =========================================
    // Android Core and Lifecycle
    // =========================================

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)

    // =========================================
    // Navigation Compose
    // =========================================

    implementation(
        "androidx.navigation:navigation-compose:2.8.9"
    )

    // =========================================
    // ViewModel
    // =========================================

    implementation(
        "androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7"
    )

    // =========================================
    // Room Database
    // =========================================

    implementation(libs.androidx.room.runtime)

    implementation(libs.androidx.room.ktx)

    ksp(libs.androidx.room.compiler)

    // =========================================
    // Project 2: Firebase
    // =========================================

    // Firebase Bill of Materials
    implementation(
        platform("com.google.firebase:firebase-bom:34.19.0")
    )

    // Cloud Firestore
    implementation(
        "com.google.firebase:firebase-firestore"
    )

    // Firebase Authentication
    implementation(
        "com.google.firebase:firebase-auth"
    )

    // =========================================
    // Testing
    // =========================================

    testImplementation(libs.junit)

    androidTestImplementation(
        platform(libs.androidx.compose.bom)
    )

    androidTestImplementation(
        libs.androidx.compose.ui.test.junit4
    )

    androidTestImplementation(
        libs.androidx.espresso.core
    )

    androidTestImplementation(
        libs.androidx.junit
    )

    debugImplementation(
        libs.androidx.compose.ui.test.manifest
    )

    debugImplementation(
        libs.androidx.compose.ui.tooling
    )
}
