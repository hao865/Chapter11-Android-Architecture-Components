plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false

    // KSP hỗ trợ AGP 9
    id("com.google.devtools.ksp") version "2.3.6" apply false
}