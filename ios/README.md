# iOS

PhantomFund for iOS and iPadOS: the same screen, texts and colours as the
[Android app](../android/README.md), with iOS controls.

- UI: Swift, SwiftUI, no dependencies. The colours (`Theme.swift`) are the
  PhantomLink palette and follow the system's light or dark mode.
- The links are in `FundLink.swift` and open in Safari (`openURL`).
- No permissions, no network code, no stored data, no third-party code.
- On iPad the content is centred in a column of at most 560 pt.

| Setting | Value |
|---|---|
| Bundle ID | `de.ngagesdk.phantomfund` |
| Version | 1.0.0 (build 1) |
| Deployment target | iOS 17.0, iPhone and iPad |

## Building

Open `PhantomFund.xcodeproj` in Xcode 16 or newer, select your team under
**Signing & Capabilities** and run.

The project uses a folder-synced group: every file in `PhantomFund/` is part
of the app without adding it to the project. The Info.plist is generated from
the build settings; the app icon and the ghost artwork are in
`PhantomFund/Assets.xcassets`.

## Release build

**Product > Archive**, then upload from the Organizer. Export compliance is
already answered in the build settings (`ITSAppUsesNonExemptEncryption = NO`).

## Store listing

Texts (en-US, de-DE) are in `fastlane/metadata/` and screenshots (iPhone
6.9", iPad 13") in `fastlane/screenshots/`, the standard fastlane `deliver`
layout. See [store/APP_STORE_CONNECT.md](store/APP_STORE_CONNECT.md) for
every App Store Connect field, and read its first section on Apple's rules
for tip links before submitting.
