
// Top-level build file

plugins {

    alias(libs.plugins.android.application) apply false

    alias(libs.plugins.kotlin.compose) apply false

    // Room Database: KSP
    alias(libs.plugins.ksp) apply false

    // Project 2: Firebase Google Services
    id("com.google.gms.google-services") version "4.6.0" apply false
}
