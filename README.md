# AI Assistant Starter Template (Flutter + Kotlin Android)

A clean, standalone, offline-ready **Flutter + Kotlin Android** starter template pre-configured with dual product flavors (`strict` and `upisafe`), a starter Kotlin unit test, and a battle-tested GitHub Actions workflow so Masterclass students can start building immediately from **Prompt 2** with zero Gradle or CI errors.

## What Is Included

- **100% Standalone & Offline-Ready**: Zero Firebase, zero cloud databases, zero API keys, and zero personal or commercial secrets.
- **Android Kotlin Setup** (`mobile_app/android/app/build.gradle.kts`):
  - `compileSdk = 36`
  - `minSdk = 26`
  - `targetSdk = 35`
  - Java 17 / Kotlin `jvmTarget = 17`
- **Dual Product Flavors**:
  - `strict` — App Name: **My AI Assistant**, `applicationIdSuffix = ".strict"` (`mobile_app/android/app/src/strict/`)
  - `upisafe` — App Name: **My AI Safe**, `applicationIdSuffix = ".safe"` (`mobile_app/android/app/src/upisafe/`) — completely isolated with **zero** `AccessibilityService`, **zero** `DeviceAdminReceiver`, and **zero** `VpnService`.
- **Backup Hardening**: `android:allowBackup="false"` and `android:fullBackupContent="false"` in `mobile_app/android/app/src/main/AndroidManifest.xml`.
- **Starter Tests**:
  - Dart widget test: `mobile_app/test/widget_test.dart`
  - Kotlin JVM unit test: `mobile_app/android/app/src/test/kotlin/StrictFlavorSmokeTest.kt` (`junit:junit:4.13.2`)
- **Gradle Wrapper Tracked in Git**: `gradlew`, `gradlew.bat`, `gradle-wrapper.jar`, and `gradle-wrapper.properties` are committed and un-ignored.
- **CI Workflow**: `.github/workflows/build_ai_apk.yml` builds `strict` and `upisafe` debug APKs in separate jobs on `ubuntu-latest` with disk cleanup and artifact uploads.

## Quick Start for Students

1. Click **Use this template** → **Create a new repository** on GitHub.
2. Clone your new repository locally (or open it in GitHub Codespaces / your IDE).
3. Push to `main` (or trigger **Actions → Build AI Assistant APKs → Run workflow**) to verify both APKs build automatically.
4. Open [`PROGRESS_CHECKPOINT.md`](PROGRESS_CHECKPOINT.md) and continue directly from **Prompt 2**.

## Customizing Your App Name & Package ID

- Update `applicationId` in `mobile_app/android/app/build.gradle.kts` to your own unique reverse-domain ID.
- Update the display name in:
  - `mobile_app/android/app/src/main/res/values/strings.xml`
  - `mobile_app/android/app/src/strict/res/values/strings.xml`
  - `mobile_app/android/app/src/upisafe/res/values/strings.xml`
  - `mobile_app/lib/main.dart`

## Local Verification Commands

```bash
cd mobile_app
flutter pub get
flutter analyze
flutter test

# Windows (PowerShell)
cd android
.\gradlew.bat :app:testStrictDebugUnitTest --no-daemon

# macOS / Linux
cd android
chmod +x gradlew
./gradlew :app:testStrictDebugUnitTest --no-daemon
```

## Build Debug APKs Locally

```bash
cd mobile_app
flutter build apk --debug --flavor strict
flutter build apk --debug --flavor upisafe
```

## Project Structure

```text
.
├── .github/workflows/build_ai_apk.yml
├── .gitignore
├── PROGRESS_CHECKPOINT.md
├── README.md
└── mobile_app/
    ├── android/
    │   ├── app/
    │   │   ├── build.gradle.kts
    │   │   └── src/
    │   │       ├── main/AndroidManifest.xml
    │   │       ├── main/res/values/strings.xml
    │   │       ├── strict/AndroidManifest.xml
    │   │       ├── strict/res/values/strings.xml
    │   │       ├── upisafe/AndroidManifest.xml
    │   │       ├── upisafe/res/values/strings.xml
    │   │       └── test/kotlin/StrictFlavorSmokeTest.kt
    │   ├── gradle/wrapper/
    │   │   ├── gradle-wrapper.jar
    │   │   └── gradle-wrapper.properties
    │   ├── gradlew
    │   └── gradlew.bat
    ├── lib/main.dart
    ├── pubspec.yaml
    └── test/widget_test.dart
```
