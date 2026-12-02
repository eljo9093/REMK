plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "eu.remk.coaching"
    compileSdk = 36

    defaultConfig {
        applicationId = "eu.remk.coaching"
        minSdk = 26
        targetSdk = 36
        versionCode = 416
        versionName = "39.6-playstore"
    }

    signingConfigs {
        create("remkFixed") {
            storeFile = file("remk_phone_fixed.jks")
            storePassword = System.getenv("REMK_KEYSTORE_PASS")?.takeIf { it.isNotBlank() } ?: "remk2026fixed"
            keyAlias = System.getenv("REMK_KEY_ALIAS")?.takeIf { it.isNotBlank() } ?: "remk_phone"
            keyPassword = System.getenv("REMK_KEY_PASS")?.takeIf { it.isNotBlank() } ?: "remk2026fixed"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            if (file("remk_phone_fixed.jks").exists()) {
                signingConfig = signingConfigs.getByName("remkFixed")
            }
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        debug {
            isMinifyEnabled = true
            isShrinkResources = true
            if (file("remk_phone_fixed.jks").exists()) {
                signingConfig = signingConfigs.getByName("remkFixed")
            }
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.webkit:webkit:1.11.0")
    implementation("androidx.health.connect:connect-client:1.1.0-alpha07")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
}
