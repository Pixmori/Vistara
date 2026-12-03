import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.google.gradle.ksp)
    alias(libs.plugins.hilt.android)
    alias(libs.plugins.google.service) apply false
}

if (file("google-services.json").isFile) {
    apply(plugin = "com.google.gms.google-services")
}

val keystoreProperties = Properties()
rootProject.file("keystore.properties").takeIf { it.isFile }?.inputStream()?.use {
    keystoreProperties.load(it)
}

fun signingValue(environmentName: String, propertyName: String): String? =
    providers.environmentVariable(environmentName).orNull?.takeIf { it.isNotBlank() }
        ?: keystoreProperties.getProperty(propertyName)?.takeIf { it.isNotBlank() }

val releaseStoreFile = signingValue("SIGNING_STORE_PATH", "storeFile")
val releaseStorePassword = signingValue("SIGNING_STORE_PASSWORD", "storePassword")
val releaseKeyAlias = signingValue("SIGNING_KEY_ALIAS", "keyAlias")
val releaseKeyPassword = signingValue("SIGNING_KEY_PASSWORD", "keyPassword")
val hasReleaseSigning = listOf(releaseStoreFile, releaseStorePassword, releaseKeyAlias, releaseKeyPassword)
    .all { !it.isNullOrBlank() }

tasks.matching { it.name in setOf("packageRelease", "packageReleaseBundle", "signReleaseBundle") }
    .configureEach {
        doFirst {
            check(hasReleaseSigning) { "Configure the release signing environment variables or local keystore.properties." }
        }
    }

android {
    namespace = "com.vistara.aestheticwalls"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.vistara.aestheticwalls"
        minSdk = 24
        targetSdk = 36
        versionCode = 2
        versionName = "1.0.1"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    if (hasReleaseSigning) {
        signingConfigs {
            create("release") {
                storeFile = file(checkNotNull(releaseStoreFile))
                storePassword = releaseStorePassword
                keyAlias = releaseKeyAlias
                keyPassword = releaseKeyPassword
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            if (hasReleaseSigning) signingConfig = signingConfigs.getByName("release")
            buildConfigField(
                "String", "UNSPLASH_API_KEY", "\"\""
            )
            buildConfigField(
                "String", "UNSPLASH_SECRET_KEY", "\"\""
            )
            buildConfigField(
                "String",
                "PEXELS_API_KEY",
                "\"\""
            )
            buildConfigField("String", "PIXABAY_API_KEY", "\"\"")
            buildConfigField("String", "WALLHAVEN_API_KEY", "\"\"")
            buildConfigField("boolean", "IS_DEV_MODE", "false")
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro"
            )
        }
        debug {
            isDebuggable = true
            isMinifyEnabled = false
            versionNameSuffix = ".test"
            if (hasReleaseSigning) signingConfig = signingConfigs.getByName("release")
            buildConfigField(
                "String", "UNSPLASH_API_KEY", "\"\""
            )
            buildConfigField(
                "String", "UNSPLASH_SECRET_KEY", "\"\""
            )
            buildConfigField(
                "String",
                "PEXELS_API_KEY",
                "\"\""
            )
            buildConfigField("String", "PIXABAY_API_KEY", "\"\"")
            buildConfigField("String", "WALLHAVEN_API_KEY", "\"\"")
            buildConfigField("boolean", "IS_DEV_MODE", "true")
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    testOptions {
        unitTests.isReturnDefaultValues = true
    }
}

dependencies {
    // Core
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.core.splashscreen)

    // Compose
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.material) // 添加 Material 依赖，用于 PullRefresh
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.constraint.compose)
    implementation(libs.androidx.material.icons.core)

    // StaggeredGrid for waterfall layout
    implementation(libs.glide)
    implementation(libs.compose.glide)
    // 添加Glide注解处理器
    ksp(libs.glide.compiler)

    // Hilt
    implementation(libs.hilt.android)
    implementation(libs.androidx.work.runtime.ktx)
    implementation(libs.androidx.appcompat)
    ksp(libs.hilt.compiler)
    implementation(libs.androidx.hilt.navigation.compose)

    // Coil
    implementation(libs.coil.compose)

    // Retrofit & OkHttp
    implementation(libs.retrofit)
    implementation(libs.retrofit.converter.gson)
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging.interceptor)

    // Room
    implementation(libs.androidx.room.ktx)
    implementation(libs.androidx.room.runtime)
    ksp(libs.androidx.room.compiler)

    // DataStore
    implementation(libs.androidx.datastore.preferences)

    // Media3 for video playback
    implementation(libs.androidx.media3.exoplayer)
    implementation(libs.androidx.media3.ui)
    implementation(libs.androidx.media3.common)
    implementation(libs.androidx.media3.ui.compose)

    // Image Cropping
    implementation(libs.imagecropper)

    // Google Play Billing
    implementation(libs.google.play.billing)
    implementation(libs.google.play.billing.ktx)

    // Google Auth
    implementation(libs.google.auth)
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.firestore)

    // AppsFlyer SDK
    implementation(libs.af.android.sdk)
    // 如果需要广告ID,添加Google Play Services Ads
    implementation(libs.play.services.ads.identifier)

    debugImplementation(libs.ui.tooling)

    // Testing
    testImplementation(libs.junit)
    testImplementation(libs.mockito.core)
    testImplementation(libs.truth)
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(libs.turbine)
    testImplementation(libs.mockito.kotlin)
    testImplementation(libs.androidx.core.testing)
    testImplementation(libs.androidx.datastore.preferences.core)

    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.mockito.android)
    androidTestImplementation(libs.hilt.android.testing)
    androidTestImplementation(libs.hilt.android)
}

// 自定义任务：编译、安装并启动应用
tasks.register("buildInstallAndRun") {
    dependsOn("assembleDebug", "installDebug")
    doLast {
        // 启动应用
        try {
            providers.exec {
                commandLine(
                    "adb",
                    "shell",
                    "am",
                    "start",
                    "-n",
                    "com.vistara.aestheticwalls/.ui.MainActivity"
                )
                isIgnoreExitValue = true // 忽略退出代码
            }
            println("\n\n应用已成功编译、安装并启动\n\n")
        } catch (e: Exception) {
            println("\n\n启动应用时出错: ${e.message}\n\n")
        }
    }
}
