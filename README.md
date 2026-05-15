# Grama-Yatri 🛺

Grama-Yatri is a production-ready rural transit Android application built with modern technologies to empower rural transportation through real-time tracking, community updates, and seamless transit management.

## 🚀 Key Features

- **Authentication System**: Secure login via Email/Password, Google Sign-In, and Phone OTP support.
- **District-Based Operation**: Tailored experience for districts like Bengaluru Rural and Tumakuru.
- **Live GPS Tracking**: Real-time bus location broadcasting for drivers and tracking for passengers.
- **Smart Ping System**: Interactive "Ping" system for passengers to request bus arrival updates.
- **Community Feed**: Social-media style updates for transit delays, cancellations, and route news.
- **Fare Calculator**: Distance-based fare estimation for different bus types (BMTC, KSRTC, Private).
- **Google Maps Integration**: Live visualization of buses, routes, and stops.
- **Offline Support**: Local caching via Room database and background sync using WorkManager.

## 🛠 Tech Stack

- **UI**: Jetpack Compose with Material 3.
- **Architecture**: MVVM + Repository Pattern.
- **DI**: Hilt (Dagger Hilt).
- **Backend**: Firebase Authentication & Firebase Realtime Database.
- **Local DB**: Room Database.
- **Maps**: Google Maps SDK for Android.
- **Location**: Google Play Services Location API.
- **Background Work**: WorkManager.
- **Preferences**: Jetpack DataStore.
- **Build System**: Gradle Kotlin DSL with Version Catalog (libs.versions.toml).

## 📦 Setup Instructions

1. **Clone the repository**:
   ```bash
   git clone https://github.com/nithingowda381/Grama-Yatri.git
   ```

2. **Firebase Configuration**:
   - Create a project in the [Firebase Console](https://console.firebase.google.com/).
   - Add an Android app with package name `com.gramayatri.app`.
   - Download `google-services.json` and place it in the `app/` directory.

3. **Google Maps API**:
   - Get a Google Maps API Key from the [Google Cloud Console](https://console.cloud.google.com/).
   - Replace `YOUR_GOOGLE_MAPS_API_KEY` in `app/src/main/AndroidManifest.xml` with your actual key.

4. **Build and Run**:
   - Open the project in the latest stable version of Android Studio.
   - Sync Gradle and run the `app` module on an emulator or device (Min SDK 26).

## 📱 Demo Mode
The app includes a **Demo Mode** on the login screen to allow instant exploration of the dashboard and features without requiring a full Firebase setup initially.

## 📄 License
This project is licensed under the MIT License.
