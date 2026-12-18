# Rest Arc

An early interval timer for a PICO spatial window. Select Quick (4 × 20s with 10s breaks), Steady (6 × 45s with 15s breaks), or Focus (3 × 5 minutes with 1 minute breaks). Start, pause, resume, reset or replay a session. Changing presets clears the current session.

The panel shows round, phase, remaining time and overall progress. A monotonic clock keeps time across delayed redraws. The final round ends without an extra break. Session state lives in memory and is lost when the window is recreated.

The standalone check covers phase boundaries, pause and resume, completion and replay.

## Build and test

Created with PICO CLI using the planar template and PICO Spatial SDK 6.3.4. Built with AI assistance from Codex. The app uses a PICO DefaultWindowContainer with Compose controls. Headset interaction has yet to be verified.

Use JDK 21 and Android SDK platform 35. Set ANDROID_HOME to your SDK directory, then run `./gradlew assembleDebug`. With a connected PICO device or emulator, run `pico-cli app install app/build/outputs/apk/debug/app-debug.apk` and open the app from the launcher.

To run the logic checks separately with Kotlin 2.x and a JDK, use the following commands from the repository root.

```sh
kotlinc app/src/main/java/dev/orbit/restarc/content/Interval.kt checks/*.kt -include-runtime -d /tmp/RestArc-check.jar
java -jar /tmp/RestArc-check.jar
```
