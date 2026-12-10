plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
val buildNumber = (System.getenv("GITHUB_RUN_NUMBER") ?: "1").toInt()
android {
    namespace = "de.aze.waechter"
    compileSdk = 35
    defaultConfig {
        applicationId = "de.aze.waechter"
        minSdk = 21
        targetSdk = 35
        versionCode = buildNumber
        versionName = "1.0.$buildNumber"
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            // feste, öffentliche Debug-Signatur reicht für die eigene Installation per Datei
            signingConfig = signingConfigs.getByName("debug")
        }
    }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
}
