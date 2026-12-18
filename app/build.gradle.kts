@file:Suppress("GradleDependency", "AndroidLintExpiredTargetSdkVersion", "AndroidLintOldTargetApi", "AndroidLintTargetSdkVersion", "ExpiredTargetSdkVersion", "OldTargetApi", "UnstableApiUsage")

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.contentcontrolcenter.app"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.contentcontrolcenter.app"
        minSdk = 29
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    androidResources {
        localeFilters += setOf("en", "fa")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

dependencies {
    // Core Modules
    implementation(project(":core"))
    implementation(project(":core-ui"))
    implementation(project(":core-domain"))
    implementation(project(":core-data"))
    implementation(project(":core-database"))

    // Feature Modules
    implementation(project(":feature-projects"))
    implementation(project(":feature-tasks"))
    implementation(project(":feature-calendar"))
    implementation(project(":feature-finance"))
    implementation(project(":feature-notes"))
    implementation(project(":feature-contacts"))
    implementation(project(":feature-goals"))
    implementation(project(":feature-files"))
    implementation(project(":feature-backup"))
    implementation(project(":feature-notifications"))
    implementation(project(":feature-settings"))
    implementation(project(":feature-security"))
    implementation(project(":feature-custom-db"))
    implementation(project(":feature-documents"))
    implementation(project(":feature-reports"))

    // AndroidX & Jetpack
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.activity.compose)

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.foundation)
    implementation(libs.androidx.compose.animation)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.navigation.compose)

    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)

    implementation(libs.androidx.datastore.preferences)
    implementation(libs.androidx.work.runtime.ktx)
    implementation(libs.androidx.paging.runtime)
    implementation(libs.androidx.paging.compose)
    implementation(libs.androidx.biometric)
    implementation(libs.coil.compose)
    implementation(libs.kotlinx.coroutines.android)

    debugImplementation(libs.androidx.compose.ui.tooling)
}
