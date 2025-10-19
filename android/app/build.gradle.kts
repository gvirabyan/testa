plugins {
    id("com.android.application")
    id("kotlin-android")
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.example.untitled1"

    // SDK и NDK для совместимости с mobile_scanner
    compileSdk = 36
    ndkVersion = "27.0.12077973"

    defaultConfig {
        applicationId = "com.example.untitled1"
        minSdk = 23
        targetSdk = 36
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_11.toString()
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("debug")
            isMinifyEnabled = true       // минификация включена
            isShrinkResources = true     // удаление неиспользуемых ресурсов включено
        }
        debug {
            signingConfig = signingConfigs.getByName("debug")
            isMinifyEnabled = false      // для debug минификация отключена
            isShrinkResources = false    // для debug удаление ресурсов отключено
        }
    }
}

flutter {
    source = "../.."
}

repositories {
    google()
    mavenCentral()
}
