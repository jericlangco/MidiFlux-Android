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

dependencies {
    implementation("org.jetbrains.kotlin:kotlin-stdlib:2.0.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.1")
    implementation("androidx.compose.material3:material3:1.3.0")
    implementation("androidx.media3:media3-extractor:1.7.0")
    implementation("androidx.recyclerview:recyclerview:1.3.0")
    implementation("androidx.work:work-runtime:2.9.1")
    implementation("androidx.core:core:1.13.1")
    implementation("androidx.activity:activity:1.9.0")
    implementation("net.lingala.zip4j:zip4j:2.11.5")
    implementation("org.fusesource.jansi:jansi:2.4.1")
    implementation("org.slf4j:slf4j-api:2.0.16")
    testImplementation("junit:junit:4.13.2")
}
