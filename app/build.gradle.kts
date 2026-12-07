import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.google.gradle.ksp)
    alias(libs.plugins.hilt.android)
    alias(libs.plugins.google.service) apply false
}

val googleServicesFile = file("google-services.json")
if (googleServicesFile.exists() && googleServicesFile.readText().contains("com.obscura.wallpapers")) {
    apply(plugin = libs.plugins.google.service.get().pluginId)
}

fun loadPropertiesFile(file: File): Properties {
    val props = Properties()
    if (file.exists()) {
        file.inputStream().use { props.load(it) }
    }
    return props
}

val keystoreProperties = loadPropertiesFile(rootProject.file("keystore.properties"))
val secretsProperties = loadPropertiesFile(rootProject.file("secrets.properties"))

fun signingValue(environmentName: String, propertyName: String): String? =
    System.getenv(environmentName)?.takeIf { it.isNotBlank() }
        ?: keystoreProperties.getProperty(propertyName)?.takeIf { it.isNotBlank() }

fun secretOrDefault(key: String, defaultValue: String = ""): String {
    val value = secretsProperties.getProperty(key)?.trim().orEmpty()
    return if (value.isNotEmpty()) value else defaultValue
}

android {
    namespace = "com.obscura.wallpapers"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.obscura.wallpapers"
        minSdk = 25
        targetSdk = 37
        versionCode = 8
        versionName = "2.0.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        val storeFilePath = signingValue("SIGNING_STORE_PATH", "storeFile")
        if (!storeFilePath.isNullOrBlank() && file(storeFilePath).exists()) {
            create("release") {
                storeFile = file(storeFilePath)
                storePassword = signingValue("SIGNING_STORE_PASSWORD", "storePassword") ?: ""
                keyAlias = signingValue("SIGNING_KEY_ALIAS", "keyAlias") ?: ""
                keyPassword = signingValue("SIGNING_KEY_PASSWORD", "keyPassword") ?: ""
            }
        }
    }

    buildTypes {
        val unsplashApiKey = secretOrDefault("UNSPLASH_API_KEY")
        val unsplashSecretKey = secretOrDefault("UNSPLASH_SECRET_KEY")
        val pexelsApiKey = secretOrDefault("PEXELS_API_KEY")
        val pixabayApiKey = secretOrDefault("PIXABAY_API_KEY")
        val wallhavenApiKey = secretOrDefault("WALLHAVEN_API_KEY")
        val appsflyerDevKey = secretOrDefault("APPSFLYER_DEV_KEY")
        val apiBaseUrl = secretOrDefault("API_BASE_URL", "https://api.example.com")
        val legalBaseUrl = secretOrDefault("LEGAL_BASE_URL", "https://example.com")

        release {
            isMinifyEnabled = true
            signingConfig = signingConfigs.findByName("release") ?: signingConfigs.getByName("debug")
            buildConfigField("String", "UNSPLASH_API_KEY", "\"$unsplashApiKey\"")
            buildConfigField("String", "UNSPLASH_SECRET_KEY", "\"$unsplashSecretKey\"")
            buildConfigField("String", "PEXELS_API_KEY", "\"$pexelsApiKey\"")
            buildConfigField("String", "PIXABAY_API_KEY", "\"$pixabayApiKey\"")
            buildConfigField("String", "WALLHAVEN_API_KEY", "\"$wallhavenApiKey\"")
            buildConfigField("String", "APPSFLYER_DEV_KEY", "\"$appsflyerDevKey\"")
            buildConfigField("String", "API_BASE_URL", "\"$apiBaseUrl\"")
            buildConfigField("String", "LEGAL_BASE_URL", "\"$legalBaseUrl\"")
            buildConfigField("boolean", "IS_DEV_MODE", "false")
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro"
            )
        }
        debug {
            isDebuggable = true
            isMinifyEnabled = false
            versionNameSuffix = ".test"
            buildConfigField("String", "UNSPLASH_API_KEY", "\"$unsplashApiKey\"")
            buildConfigField("String", "UNSPLASH_SECRET_KEY", "\"$unsplashSecretKey\"")
            buildConfigField("String", "PEXELS_API_KEY", "\"$pexelsApiKey\"")
            buildConfigField("String", "PIXABAY_API_KEY", "\"$pixabayApiKey\"")
            buildConfigField("String", "WALLHAVEN_API_KEY", "\"$wallhavenApiKey\"")
            buildConfigField("String", "APPSFLYER_DEV_KEY", "\"$appsflyerDevKey\"")
            buildConfigField("String", "API_BASE_URL", "\"$apiBaseUrl\"")
            buildConfigField("String", "LEGAL_BASE_URL", "\"$legalBaseUrl\"")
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
//    kotlinOptions {
//        jvmTarget = "17"
//    }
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
    implementation(libs.compose.cloudy)
    implementation(libs.haze)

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
    implementation(libs.retrofit.converter.kotlinx.serialization)
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging.interceptor)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.gson)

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
    implementation(libs.google.play.billing.ktx)

    // Google Auth
    implementation(libs.google.auth)
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.firestore)

    debugImplementation(libs.ui.tooling)

    implementation(libs.af.android.sdk)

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
                    "com.obscura.wallpapers/.ui.EntryActivity"
                )
                isIgnoreExitValue = true // 忽略退出代码
            }
            println("\n\n应用已成功编译、安装并启动\n\n")
        } catch (e: Exception) {
            println("\n\n启动应用时出错: ${e.message}\n\n")
        }
    }
}
