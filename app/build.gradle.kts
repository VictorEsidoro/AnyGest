// Copyright (C) 2026  Victor Eduardo (@victoresidoro)
//
// This file is part of AnyGest.
//
// This program is free software: you can redistribute it and/or modify
// it under the terms of the GNU General Public License as published by
// the Free Software Foundation, either version 3 of the License, or
// (at your option) any later version.
//
// This program is distributed in the hope that it will be useful,
// but WITHOUT ANY WARRANTY; without even the implied warranty of
// MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
// GNU General Public License for more details.
//
// You should have received a copy of the GNU General Public License
// along with this program.  If not, see <https://www.gnu.org/licenses/>.


plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "io.github.victoresidoro.anygest"
    compileSdk = 37
    // The build image installs exactly this version, so nothing is fetched at build time.
    buildToolsVersion = "37.0.0"

    defaultConfig {
        applicationId = "io.github.victoresidoro.anygest"
        // The strips are placed from WindowMetrics insets, which start at Android 11.
        minSdk = 30
        targetSdk = 37
        versionCode = 90
        versionName = "5.0.0-test.20"
    }

    // CI writes the keystore from a secret; a local build without one is left unsigned.
    val keystore = rootProject.file(System.getenv("KEYSTORE_PATH") ?: "android.keystore")
    val password: String? = System.getenv("KEYSTORE_PASSWORD")
    if (keystore.exists() && !password.isNullOrBlank()) {
        signingConfigs.create("release") {
            storeFile = keystore
            storePassword = password
            keyAlias = System.getenv("KEYSTORE_ALIAS") ?: "hypergesture"
            keyPassword = System.getenv("KEYSTORE_KEY_PASSWORD") ?: password
            enableV1Signing = true
            enableV2Signing = true
        }
    } else {
        logger.lifecycle("No keystore or KEYSTORE_PASSWORD: the release APK is built unsigned.")
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = signingConfigs.findByName("release")
        }
    }

    buildFeatures {
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    // Errors stop CI; warnings from libraries do not.
    lint {
        abortOnError = true
        warningsAsErrors = false
        checkDependencies = true
    }

    testOptions {
        unitTests.isReturnDefaultValues = true
    }
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.core)
    implementation(libs.androidx.datastore.preferences)
    implementation(libs.kotlinx.coroutines.android)

    testImplementation(libs.junit)
}
