# Vistara

<p align="center">
  <img src="app/screenshots/1024x500.png" alt="Vistara Banner" width="720" />
</p>

<p align="center">
  <a href="https://play.google.com/store/apps/details?id=com.vistara.aestheticwalls">
    <img src="https://img.shields.io/badge/Google%20Play-Download-34A853?style=for-the-badge&logo=google-play&logoColor=white" alt="Download on Google Play" />
  </a>
  <a href="LICENSE">
    <img src="https://img.shields.io/badge/License-Apache%202.0-blue?style=for-the-badge" alt="Apache 2.0 License" />
  </a>
</p>

Vistara is an Android photo & live video wallpaper application built with **Jetpack Compose**, supporting static and dynamic wallpaper browsing, search, favorites, local downloads, editing, Google Sign-In, and subscription / diamond purchases.

- **Google Play**: [Download Vistara on Google Play](https://play.google.com/store/apps/details?id=com.vistara.aestheticwalls)

## Screenshots

<p align="center">
  <img src="app/screenshots/Screenshot_20250418_185500.png" alt="Screenshot 1" width="220" />
  <img src="app/screenshots/Screenshot_20250418_185512.png" alt="Screenshot 2" width="220" />
  <img src="app/screenshots/Screenshot_20250418_185531.png" alt="Screenshot 3" width="220" />
</p>
<p align="center">
  <img src="app/screenshots/Screenshot_20250418_185546.png" alt="Screenshot 4" width="220" />
  <img src="app/screenshots/Screenshot_20250507_165409.png" alt="Screenshot 5" width="220" />
  <img src="app/screenshots/Screenshot_20250507_171213.png" alt="Screenshot 6" width="220" />
</p>

## Project Overview

- **Application ID**: `com.vistara.aestheticwalls`
- **Namespace**: `com.vistara.aestheticwalls`
- **Version**: `1.0.1` (`versionCode = 2`)
- **Min SDK**: API 24
- **Target SDK**: API 36
- **Compile SDK**: API 37
- **Java Target**: Java 21
- **Build Tools**: Gradle Wrapper 9.6.1, Android Gradle Plugin 9.3.0

## Tech Stack & Dependencies

Versions are managed in `gradle/libs.versions.toml` (Compose artifacts without explicit versions are managed by the Compose BOM).

| Category | Library | Version |
| --- | --- | --- |
| Kotlin | Kotlin / Compose Compiler Plugin | 2.4.10 |
| Android Build | Android Gradle Plugin | 9.3.0 |
| AndroidX Core | core-ktx | 1.19.0 |
| Lifecycle | lifecycle-runtime-ktx / lifecycle-viewmodel-compose | 2.11.0 |
| Activity | activity-compose | 1.13.0 |
| Compose | Compose BOM | 2026.06.01 |
| Compose UI | ui / ui-graphics / tooling | BOM-managed; tooling 1.11.4 |
| Material | material / material3 / material-icons-core | BOM-managed; icons 1.7.8 |
| Navigation | navigation-compose | 2.9.8 |
| ConstraintLayout | constraintlayout-compose | 1.1.1 |
| Hilt | hilt-android / compiler | 2.60.1 |
| Room | room-runtime / room-ktx / compiler | 2.8.4 |
| DataStore | datastore-preferences | 1.2.1 |
| WorkManager | work-runtime-ktx | 2.11.2 |
| Retrofit | retrofit / converter-gson | 3.0.0 |
| OkHttp | okhttp / logging-interceptor | 5.4.0 |
| Coil | coil-compose | 2.7.0 |
| Glide | glide / compiler | 4.16.0 |
| Glide Compose | compose | 1.0.0-beta10 |
| Media3 | exoplayer / ui / common / ui-compose | 1.10.1 |
| Image Cropper | android-image-cropper | 4.7.0 |
| Firebase | Firebase BOM / Firestore | 34.16.0 / 26.4.1 |
| AppsFlyer | af-android-sdk | 7.0.0 |
| Google Play Billing | billing / billing-ktx | 9.1.0 |
| Google Sign-In | play-services-auth | 21.6.0 |
| AppCompat | appcompat | 1.7.1 |
| SplashScreen | core-splashscreen | 1.2.0 |
| Testing | JUnit / Mockito / Truth | 4.13.2 / 5.23.0 / 1.4.2 |
| Coroutines Test | kotlinx-coroutines-test / Turbine | 1.11.0 / 1.2.1 |

Direct Accompanist dependencies have been removed in favor of official AndroidX/Compose APIs (`FlowRow`, pull-to-refresh, and system bar handling).

## Prerequisites

- Android Studio with JDK 21 (CI uses Temurin 21)
- Android SDK Platform 37
- Configured Android SDK and `local.properties`

## Configuration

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
   - `API_BASE_URL` (optional)

   > If `secrets.properties` is absent, the project compiles cleanly using safe empty/placeholder defaults.

2. **Firebase (Optional)**

   Copy `app/google-services.json.example` to `app/google-services.json` and fill in your own Firebase project configuration. The `com.google.gms.google-services` plugin is automatically skipped when no matching `app/google-services.json` is present.

3. **Release Signing (Optional)**

   `app/build.gradle.kts` supports both environment variables (preferred in CI) and a local `keystore.properties` file (copied from `keystore.properties.example`, ignored by Git):

   | Environment Variable | Local `keystore.properties` Key |
   | --- | --- |
   | `SIGNING_STORE_PATH` | `storeFile` |
   | `SIGNING_STORE_PASSWORD` | `storePassword` |
   | `SIGNING_KEY_ALIAS` | `keyAlias` |
   | `SIGNING_KEY_PASSWORD` | `keyPassword` |

   For GitHub Actions release builds (`.github/workflows/build-release.yml`), configure:
   - `SIGNING_STORE_BASE64` (Base64-encoded keystore)
   - `SIGNING_STORE_PASSWORD`
   - `SIGNING_KEY_ALIAS`
   - `SIGNING_KEY_PASSWORD`

## Build & Test

```bash
./gradlew :app:testDebugUnitTest
./gradlew :app:assembleDebug
./gradlew :app:assembleRelease
./gradlew :app:bundleRelease
```

On Windows PowerShell:

```powershell
.\gradlew.bat :app:testDebugUnitTest
.\gradlew.bat :app:assembleDebug
```

Debug APKs are output to `app/build/outputs/apk/debug/`, and Release AABs are output to `app/build/outputs/bundle/release/`.

## Project Structure

```text
app/src/main/java/com/vistara/aestheticwalls/
├── data/       Models, local Room database, remote APIs, and repositories
├── billing/    Google Play Billing integration
├── di/         Hilt, network, and Glide modules
├── manager/    Wallpaper, locale, and system managers
├── service/    Live video wallpaper service
└── ui/         Activities, Compose screens, components, and theme
```

## License

This project is licensed under the **Apache License 2.0** — see the [LICENSE](LICENSE) file for details.
