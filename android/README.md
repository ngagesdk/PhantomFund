# Android

PhantomFund for Android: one screen with a thank-you message and the links
to GitHub Sponsors, Buy Me a Coffee and Ko-fi.

- UI: Kotlin, Jetpack Compose, Material 3. Its look follows the
  [PhantomLink bridge app](https://github.com/ngagesdk/PhantomLink/tree/main/android):
  the same colour scheme (`ui/Theme.kt`), cards and ghost. Light and dark
  mode follow the system.
- The links are in `FundLinks.kt` and open in the browser
  (`Intent.ACTION_VIEW`). If no browser is installed, a message shows the
  address instead.
- No permissions, no network code, no stored data. Dependencies: AndroidX
  Core, Activity Compose and Compose Material 3, nothing else.
- On tall screens (tablets) the content is centred in a column of at most
  560 dp; on small screens it scrolls.

| Setting | Value |
|---|---|
| Application ID | `de.ngagesdk.phantomfund` |
| Version | 1.0.0 (`versionCode` 1) |
| minSdk / targetSdk | 26 (Android 8.0) / 36 |

## Building

Same toolchain as PhantomLink: Android Gradle Plugin 9.5, Gradle 9.6
(wrapper included), JDK 17, Android SDK 36.

```sh
./gradlew assembleDebug        # app/build/outputs/apk/debug/
./gradlew bundleRelease        # app/build/outputs/bundle/release/
```

## Release build

Create `android/keystore.properties` (not committed):

```properties
storeFile=phantomfund.jks
storePassword=...
keyAlias=phantomfund
keyPassword=...
```

`./gradlew bundleRelease` then signs the bundle. Releases are minified and
resource-shrunk with R8.

## Store listing

Texts (en-US, de-DE), icon, feature graphic and screenshots are in
`fastlane/metadata/android/`, the standard fastlane layout that F-Droid
reads as well. See [store/PLAY_CONSOLE.md](store/PLAY_CONSOLE.md) for every
Play Console field.

The screenshots and the feature graphic are rendered by
`../media/render/render.py` from an HTML copy of the screen.
