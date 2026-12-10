plugins {
    id("com.android.application")
}

android {
    namespace = "com.midiflux.app"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.midiflux.app"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "0.1.0"

        ndk {
            abiFilters += listOf("arm64-v8a", "armeabi-v7a")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
