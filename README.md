# AutoDrive Android

 Parked vehicle telemetry simulator. A portfolio prototype built with StateFlow, Java vehicle model, Compose, AAOS emulator compatible.

 ## Build
 JDK 17, Android SDK 35, Gradle 8.9, AGP 8.7.3. Copy `gradlew`, `gradlew.bat` and `gradle/wrapper/gradle-wrapper.jar` from a trusted Gradle 8.9 project (such as your working FinTrack), or run `gradle wrapper --gradle-version 8.9` using installed Gradle. Then run `./gradlew testDebugUnitTest assembleDebug`. Open in Android Studio and run on API 26+.

 ## Verification
 Generated AI-assisted source; compilation and device tests are pending. CI builds and runs lint and tests on push. Add actual screenshots after running.

 ## Architecture
 StateFlow, Java vehicle model, Compose, AAOS emulator compatible. See source files and the feature notes below. No employer code or secrets are included.

 ## Portfolio practice
 Explain the state flow, add a feature and test it before publishing. Use real commits and document limitations.

## Feature notes and limitations
Simulated charging, range and cabin controls. Runs as an ordinary Android activity; no privileged Car APIs, driving approval or real vehicle connection. Test on parked AAOS emulator.
