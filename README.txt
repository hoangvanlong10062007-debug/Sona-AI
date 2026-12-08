SONA AI ANDROID PROJECT + CLOUD APK BUILD WORKFLOW

This package contains Android source and a GitHub Actions workflow to build a debug APK in the cloud.
I cannot directly compile APK in this workspace because Android SDK/Gradle build environment is unavailable.

Phone steps:
1. Extract this ZIP (or upload all its contents) to a GitHub repository.
2. Make sure the repository branch is named main.
3. Open the repository's Actions tab.
4. Choose "Build Sona AI APK" > "Run workflow".
5. Wait for workflow to finish green.
6. Open the completed workflow run, find Artifacts, download "SonaAI-debug-apk".
7. Extract the artifact ZIP; install app-debug.apk on Android. If prompted, allow install from that browser/file manager.

For security, use a repository you control and do not upload private passwords or API keys.
The app's notification may require Android notification permission; exact-alarm access can be affected by Android device settings.
