# ZovalSpaces

ZovalSpaces is a Jetpack Compose Android project with one Gradle module, `:app`.

## Project layout

```text
app/
├── build/                    Generated APKs and test reports
├── build.gradle.kts          App build configuration and dependencies
└── src/
    ├── main/
    │   ├── AndroidManifest.xml
    │   ├── keepRules/        R8 keep rules
    │   ├── res/              Android resources
    │   └── kotlin/com/project/zovalspaces/
    │       ├── launcher/     Activity and app startup
    │       ├── feature/
    │       │   └── home/      Home screen and Compose preview
    │       └── ui/
    │           └── theme/     Shared theme, colors, and typography
    ├── test/kotlin/          Local JVM tests
    └── androidTest/kotlin/   Tests for an emulator or device
```

Open the **Project** view in Android Studio to see this on-disk layout. Gradle creates `app/build/` during builds. APKs are under `app/build/outputs/apk/`.

## Build locally

Open this folder in Android Studio, install Android SDK Platform 37 through SDK Manager, and sync Gradle. Android Studio stores your local SDK path in `local.properties`.

From PowerShell, build the debug APK and run the local JVM tests.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest
```
