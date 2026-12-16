plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.ck107.skydiveai"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.ck107.skydiveai"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
