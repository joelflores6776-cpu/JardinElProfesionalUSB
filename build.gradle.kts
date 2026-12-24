plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.jardinelprofesional.usbtool"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.jardinelprofesional.usbtool"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
