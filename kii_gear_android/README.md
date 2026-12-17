# KII GEAR — Upgrade Edition (starter project)

An original Android WebView app prototype inspired by the feature categories found in the supplied CIKOO GEAR reference. It does not copy the reference APK's code, assets, branding, signatures, or proprietary integrations.

## Included in this build
- Dark gaming dashboard
- Local profile manager (create, select, persist)
- Keyboard and mouse input tester while the app is foregrounded
- Draggable control-layout editor with local persistence
- App preferences and JSON backup export
- Android WebView shell for a native APK build

## Important limitations
This is build 0.1.0. It does **not** inject input into games, alter game files, change device FPS/CPU/RAM, or implement Shizuku/Root, Nebula Mouse automation, global overlays, or system-wide key capture. Those require separate native Android development, explicit permissions, and device testing. The app intentionally requests no elevated permissions.

## Build APK
1. Install Android Studio (recent stable version) and Android SDK Platform 35.
2. Open this folder (`kii_gear_android`) in Android Studio.
3. Allow Gradle sync to finish.
4. Select **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
5. Android Studio will show the generated APK location (normally `app/build/outputs/apk/debug/app-debug.apk`).

## Test
The HTML UI can also be opened directly in a desktop/mobile browser from `app/src/main/assets/index.html`.
