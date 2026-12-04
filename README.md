# StudyNote — Android starter project

StudyNote is an early native Android prototype built with Kotlin and Jetpack Compose.

## Current prototype features
- Home screen with four sections
- Basic drawing canvas with pen strokes
- Manual eraser mode, undo, and clear
- Android document picker for PDF files
- Local audio file picker and basic playback using AndroidX Media3
- GitHub Actions workflow to build a debug APK in the cloud

## Important limitations of version 0.1.0
- PDF page rendering and PDF annotation are not implemented yet.
- Drawing is a prototype: strokes are not persisted, and pressure/tilt/stylus-button handling is not implemented yet.
- The S Pen side-button eraser behavior needs device testing and a dedicated MotionEvent input layer.
- Audio playback is basic; background playback and media notification support are future work.

## Build
The GitHub Actions workflow builds `app-debug.apk` when code is pushed to `main`, or when manually started using Actions > Build Android APK > Run workflow.

## Phone-only workflow
1. Create a GitHub repository.
2. Upload the contents of this project ZIP to the repository root.
3. Open the repository's Actions tab and run "Build Android APK".
4. Download the `StudyNote-debug-apk` artifact from the completed workflow.
5. Extract the APK on the Galaxy Tab and install it. Android may ask you to allow installation from that browser/file app.

The debug APK is for testing, not Play Store publication.
