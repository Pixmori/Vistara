# Vistara (Obscura Wallpapers)

A modern Android photo & live video wallpaper application built with **Jetpack Compose**, **Material 3**, **Hilt**, **Room**, and **Media3**.

- **Google Play**: [Download on Google Play](https://play.google.com/store/apps/details?id=com.obscura.wallpapers)

## Features

- **HD Photo Wallpapers**: Browse and search high-resolution wallpapers across multiple sources (Unsplash, Pexels, Pixabay, Wallhaven) and set them for home screen, lock screen, or both.
- **Live Video Wallpapers**: Smooth video wallpaper playback powered by Media3 ExoPlayer and Android `WallpaperService`.
- **Favorites & Downloads**: Save favorite wallpapers and download assets locally for offline use.
- **Auto Wallpaper Changer**: Schedule automatic wallpaper rotation via WorkManager.
- **Multi-language Support**: Localized UI with Material 3 adaptive styling.

## Tech Stack

- **Language & UI**: Kotlin, Jetpack Compose, Material 3, Haze, Cloudy
- **Architecture & DI**: MVVM / Repository pattern, Hilt, Navigation Compose
- **Networking & Serialization**: Retrofit, OkHttp, Kotlinx Serialization, Gson, Coil
- **Local Storage**: Room, Jetpack DataStore Preferences
- **Background & Media**: WorkManager, Media3 ExoPlayer, Android Image Cropper

## Getting Started

### Prerequisites

- Android Studio (with JDK 21)
- Android SDK (`compileSdk = 37`, `targetSdk = 37`, `minSdk = 25`)

### Configuration

1. **API Keys & Endpoints (Optional for basic build)**

   Copy the template file and fill in your own keys:

   ```bash
   cp secrets.properties.example secrets.properties
   ```

   Supported keys in `secrets.properties`:
   - `UNSPLASH_API_KEY` / `UNSPLASH_SECRET_KEY`
   - `PEXELS_API_KEY`
   - `PIXABAY_API_KEY`
   - `WALLHAVEN_API_KEY`
   - `APPSFLYER_DEV_KEY` (optional)
   - `API_BASE_URL` / `LEGAL_BASE_URL` (optional)

   > If `secrets.properties` is not present, the project still compiles using safe empty/placeholder defaults.

2. **Firebase (Optional)**

   If you want to enable Firebase Firestore / Google Sign-In features, copy `app/google-services.json.example` to `app/google-services.json` and replace it with your own Firebase project configuration.
   The `com.google.gms.google-services` Gradle plugin is automatically skipped when `app/google-services.json` is absent.

3. **Release Signing (Optional)**

   Copy `keystore.properties.example` to `keystore.properties` and configure your release keystore before running release builds:

   ```bash
   cp keystore.properties.example keystore.properties
   ```

### Build & Test

```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

## License

This project is licensed under the **Apache License 2.0** — see the [LICENSE](LICENSE) file for details.
