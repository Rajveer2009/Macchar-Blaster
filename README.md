# Machhar Blaster

An endless one-touch shooter for Android. Sharma Ji is trying to sleep and the mosquitoes won't let him.

- **Hold** the screen and the aim line sweeps back and forth from his zapper.
- **Release** to fire the laser. One shot can hit several mosquitoes for a combo.
- Gold mosquitoes are worth 3. Three bites and the game is over.

## Get the APK
Every push runs the **Build Android APK** workflow (GitHub → Actions). Open the latest run and download
the `MachharBlaster-apk` artifact, unzip it, and install `app-debug.apk` on your phone
(allow "install unknown apps").

## Build locally
Open the folder in Android Studio, or run `gradle :app:assembleDebug` with the Android SDK installed.

## Play in a browser
Open `web/index.html`. The Android app is a fullscreen WebView around that same file.
