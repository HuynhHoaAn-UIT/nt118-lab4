plugins {
    id("com.android.application")
}

android {
    namespace = "com.example.lab04_animation"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.lab04_animation"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}
