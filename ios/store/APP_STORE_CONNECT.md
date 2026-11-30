# Releasing on the App Store

Everything App Store Connect asks for, in order. Texts are in
`ios/fastlane/metadata/` and screenshots in `ios/fastlane/screenshots/`
(standard fastlane `deliver` layout; copying them in by hand works too).

## Read first: donation links and Guideline 3.1.1

Apple's guideline 3.1.1 says tips to developers must use In-App Purchase,
and App Review applies this to external "Buy Me a Coffee" or Ko-fi links,
even on the US storefront, where external purchase links are otherwise
allowed since 2025. Expect PhantomFund in its current form to be rejected
under 3.1.1 (and possibly 4.2, minimum functionality).

Options:

1. Submit as is and ask App Review for a ruling; appeal if rejected.
2. Replace the three links in the iOS app with an In-App Purchase tip jar
   (consumables such as "Small thank you", "Big thank you"; StoreKit 2,
   about 100 lines). Apple keeps its commission (15% under the Small
   Business Program). Keep the thank-you screen. GitHub Sponsors,
   Buy Me a Coffee and Ko-fi can still be named in the README and on the
   project page, just not linked from inside the app.
3. Skip the App Store and keep the iOS project for TestFlight or sideloading.

Option 2 is the one most likely to pass review. With it, also remove the
"HOW SUPPORT WORKS" paragraph and the platform names from `description.txt`
(3.1.1 covers metadata too) and say that tips use In-App Purchase.

## 0. Before you start

- Apple Developer Program membership.
- Publish `PRIVACY.md` (repository root); its URL is in `privacy_url.txt`.
- In Xcode, select your team under Signing & Capabilities, then
  Product > Archive and upload with the Organizer.

## 1. Create the app (Apps > + > New App)

| Field | Value |
|---|---|
| Platforms | iOS |
| Name | PhantomFund |
| Primary language | English (U.S.) |
| Bundle ID | de.ngagesdk.phantomfund |
| SKU | phantomfund |
| User access | Full access |

## 2. App information

| Field | Value / file |
|---|---|
| Subtitle (30) | `en-US/subtitle.txt` |
| Category | Utilities (`primary_category.txt`); secondary optional: Lifestyle |
| Content rights | Does not contain third-party content |
| Age rating | Answer No/None to every question; "Unrestricted web access": No (links open Safari). Result: 4+ |
| Privacy policy URL | `en-US/privacy_url.txt` |

Add German (Deutsch) as a localisation with the files in `de-DE/`.

## 3. Pricing and availability

Price: Free. Availability: all countries (or the United States only, if you
want to try option 1 there first).

## 4. App Privacy

Data collection: "No, we do not collect data from this app." The label
then reads *Data Not Collected*.

## 5. Version 1.0.0

| Field | File |
|---|---|
| Promotional text (170) | `en-US/promotional_text.txt` |
| Description (4000) | `en-US/description.txt` |
| Keywords (100) | `en-US/keywords.txt` |
| Support URL | `en-US/support_url.txt` |
| Marketing URL | `en-US/marketing_url.txt` |
| Copyright | `copyright.txt` |
| iPhone 6.9" screenshots (1320x2868) | `screenshots/en-US/iphone_*.png` |
| iPad 13" screenshots (2064x2752) | `screenshots/en-US/ipad_*.png` |
| Build | the uploaded 1.0.0 (1) |

The iPad screenshots are required because the app runs on iPad
(`TARGETED_DEVICE_FAMILY = 1,2`); remove iPad support in Xcode to skip them.

The screenshots are renders of the screen in `ContentView.swift`, set in
Inter instead of San Francisco. Before submitting, compare them with the
Simulator (iPhone 16 Pro Max / iPad Pro 13", Cmd+S saves a screenshot at
the right size) and replace them with real captures if anything differs.

App Review information: contact details are in `review_information/`
(add a phone number, Apple requires one); notes in `notes.txt`. No sign-in
required.

Export compliance: already answered in the build
(`ITSAppUsesNonExemptEncryption = NO`).

## 6. Submit

Add for Review, release manually or automatically after approval.

## Each update

Raise `MARKETING_VERSION` and/or `CURRENT_PROJECT_VERSION` in the Xcode
project, add `release_notes.txt` to each locale, archive, upload, submit.
