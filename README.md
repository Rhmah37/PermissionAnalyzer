# Permission Risk Analyzer

## Overview
Permission Risk Analyzer is an Android-based static analysis tool that evaluates installed applications based on declared permissions.

The system extracts permissions using Android's PackageManager API and classifies applications into:

- Low Risk
- Medium Risk
- High Risk

## Technologies
- Kotlin
- Android Studio
- Android SDK
- RecyclerView

## Risk Classification Model
Let D be the number of dangerous permissions requested.

- High Risk: D ≥ 5
- Medium Risk: 2 ≤ D ≤ 4
- Low Risk: D ≤ 1

## How to Run
1. Clone the repository.
2. Open in Android Studio.
3. Sync Gradle.
4. Run on emulator or physical Android device.

## Author
Rahmah – 2026
