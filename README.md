# StudentPlacement

A native Android application (Java, built with Android Studio) for managing student placement.

<!-- TODO: Replace this line with a one-sentence description of what the app does, e.g. who uses it (students / placement officers / companies) and the main goal. -->

## Features

<!-- TODO: Edit this list to match the actual app. -->

- Student registration and login
- Student profile management
- Browse placement / job opportunities
- Apply for placements and track application status
- Admin / placement officer management of listings and applicants

## Tech Stack

- Language: Java
- IDE: Android Studio
- Build system: Gradle (Android Gradle Plugin 4.0.1)
- Backend: Firebase (Google Services plugin 4.3.4 is configured)

## Project Structure

```
StudentPlacement/
├── app/                  # Main Android application module
├── gradle/wrapper/       # Gradle wrapper files
├── build.gradle          # Top-level build file
├── settings.gradle
├── gradle.properties
├── gradlew
└── gradlew.bat
```

## Prerequisites

- Android Studio (Arctic Fox or newer recommended)
- JDK 8 or newer
- Android SDK with a recent platform installed via SDK Manager
- A Firebase project (see setup below)

## Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/farazramzan/StudentPlacement.git
   ```

2. Open the project in Android Studio (`File > Open` and select the `StudentPlacement` folder).

3. Add your Firebase configuration:
   - Create a project in the [Firebase Console](https://console.firebase.google.com/).
   - Register an Android app using this project's package name (check `applicationId` in `app/build.gradle`).
   - Download `google-services.json` and place it in the `app/` directory.
   - Enable the Firebase services the app uses (for example Authentication and Realtime Database / Firestore).

4. Let Gradle sync finish.

5. Run the app on an emulator or a physical device (`Run > Run 'app'`).

## Build

Debug APK:

```bash
./gradlew assembleDebug
```

On Windows:

```bat
gradlew.bat assembleDebug
```

The APK is generated in `app/build/outputs/apk/debug/`.

## Notes

- `google-services.json` and keystore files are not included in the repository. Add your own before building.
- The AGP version (4.0.1) is old. If Android Studio prompts you to upgrade Gradle or the plugin, you can accept it, but test the build afterwards.

## Author

Faraz Ramzan

- Email: faraz777.fb@gmail.com
- GitHub: [farazramzan](https://github.com/farazramzan)

## License

<!-- TODO: Add a license (for example MIT) or remove this section. -->
