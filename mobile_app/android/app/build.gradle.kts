plugins {
    id("com.android.application")
    // The Flutter Gradle Plugin must be applied after the Android and Kotlin Gradle plugins.
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.example.aiassistant.ai_assistant"
    compileSdk = 36
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    defaultConfig {
        // Masterclass Students: Replace this with your own unique Application ID.
        applicationId = "com.example.aiassistant.ai_assistant"
        minSdk = 26
        targetSdk = 35
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    flavorDimensions += "mode"

    productFlavors {
        create("strict") {
            dimension = "mode"
            applicationIdSuffix = ".strict"
            // App Name: "My AI Assistant" (set in src/strict/res/values/strings.xml)
        }
        create("upisafe") {
            dimension = "mode"
            applicationIdSuffix = ".safe"
            // App Name: "My AI Safe" (set in src/upisafe/res/values/strings.xml)
            // Isolated flavor: ZERO AccessibilityService, ZERO DeviceAdminReceiver, ZERO VpnService.
        }
    }

    buildTypes {
        release {
            // TODO: Add your own signing config for the release build.
            // Signing with the debug keys for now, so `flutter run --release` works.
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
    }
}

flutter {
    source = "../.."
}

dependencies {
    testImplementation("junit:junit:4.13.2")
}
