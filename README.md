# ANIS Global Jobs AI — Android starter project

Native Android starter built with Kotlin and Jetpack Compose.

## Current status
This is a real Android project foundation with:
- Home screen and bottom navigation
- Job search entry screen (no fake listings)
- CV, interview coach and profile placeholder screens
- Trust/safety messaging

Not connected yet:
- Live job providers and source attribution
- Secure AI backend / Gemini API
- Login, database, notifications and application tracking
- AdMob and Play Billing

Do not put API keys in the Android app. Add AI and job-provider credentials only on a secure backend.

## Build in cloud with GitHub Actions
1. Create a GitHub repository and upload all project files.
2. Open the repository's **Actions** tab.
3. Enable workflows if GitHub asks.
4. Run **Build Android APK and AAB** using **Run workflow**.
5. When complete, open the workflow run and download the artifact.
6. APK is for testing. The release AAB produced here is unsigned; sign it with a Play App Signing-compatible upload key before Play Console upload.

## Package
`ai.anis.globaljobs`

## Version
`1.0.0`
