# Releasing on Google Play

Everything the Play Console asks for, in the order it asks. Texts and
graphics are in `android/fastlane/metadata/android/` (standard fastlane
layout, so `fastlane supply` can upload them, and F-Droid reads the same
folder; copying them in by hand works too).

## Read first: donation links and Play policy

Google Play's Payments policy requires Play Billing for digital goods and
services and exempts only a few cases, such as tax-exempt donations. Tips to
an individual developer through GitHub Sponsors, Buy Me a Coffee or Ko-fi
are not tax-exempt, so a reviewer may treat the links as an alternative
payment method. Outcomes vary; options if Google objects:

1. Limit the Play release to the United States, where Google currently
   allows external links under its external content links program (check
   enrolment and fee requirements in the Play Console first).
2. Replace the links with a Play Billing tip jar (one-time products such as
   "Small thank you"). Google keeps its service fee.
3. Skip Google Play and publish on F-Droid and as an APK on GitHub
   Releases. F-Droid welcomes donation links and uses this metadata as-is.

## 0. Before you start

- Google Play developer account. New personal accounts must run a closed
  test with at least 12 testers for 14 days before publishing to
  production; check the current rule in the Play Console.
- Publish `PRIVACY.md` (repository root) and use its URL as the privacy
  policy: `https://github.com/ngagesdk/PhantomFund/blob/main/PRIVACY.md`
- Build a signed bundle: create `android/keystore.properties` (same format
  as PhantomLink), then `./gradlew bundleRelease`.

## 1. Create the app

| Field | Value |
|---|---|
| App name | PhantomFund |
| Package name | de.ngagesdk.phantomfund |
| Default language | English (United States), en-US |
| App or game | App |
| Free or paid | Free |

## 2. Store listing (Grow > Store presence > Main store listing)

| Field | File |
|---|---|
| App name (30) | `en-US/title.txt` |
| Short description (80) | `en-US/short_description.txt` |
| Full description (4000) | `en-US/full_description.txt` |
| App icon 512x512 | `en-US/images/icon.png` |
| Feature graphic 1024x500 | `en-US/images/featureGraphic.png` |
| Phone screenshots (2 to 8) | `en-US/images/phoneScreenshots/*.png` (1080x2160) |

Add the German translation (Translations > Add > German, de-DE) with the
files in `de-DE/`; the graphics are shared.

The screenshots are renders of the app's screen (same layout, colours and
texts as the Compose code, set in Inter like PhantomLink's). Compare them
with the app on a phone and replace any that differ with real captures
(`adb exec-out screencap -p > shot.png`, 1080 px wide, 2:1 at most).

Store settings:

| Field | Value |
|---|---|
| Category | Tools (alternative: Lifestyle) |
| Email | mail@michael-fitzmayer.de (or your support address) |
| Website | https://github.com/ngagesdk/PhantomFund |

## 3. App content (Policy > App content)

Privacy policy: the URL from step 0.

Ads: No.

App access: All functionality is available without special access. Note for
reviewers, in "Any other instructions":

> PhantomFund is a free, open source thank-you app for the PhantomLink
> community. Its single screen shows a thank-you message and three links
> that open in the browser: GitHub Sponsors, Buy Me a Coffee and Ko-fi.
> Supporting is voluntary; the app sells and unlocks nothing and collects
> no data. Source: https://github.com/ngagesdk/PhantomFund

Content rating (IARC questionnaire):
- Category: "All other app types".
- Violence, sexuality, language, controlled substances, gambling: No.
- Users can interact or exchange content: No. Shares location: No.
- Allows purchases: No (nothing is sold in the app; the links lead to
  external websites).

Target audience: 13 and older (13-15, 16-17, 18+). Appeals to children: No.
(Choosing under-13 groups pulls the app into the Families policy, which
restricts links to payment pages.)

News, COVID-19, government, financial features, health: No / None.

Data safety:
- Does the app collect or share user data? No.
- (Google then asks nothing further about data types.)
- Security practices: no data is transmitted, so encryption and deletion
  questions do not apply.

Advertising ID: No.

## 4. Release

1. Testing > Closed testing > Create track, add testers.
2. Create release, upload `app-release.aab`, release name `1.0.0 (1)`,
   release notes from `en-US/changelogs/1.txt` (and `de-DE`).
3. Countries: all, or only the United States (see "Read first").
4. Review and roll out; after the testing period, promote to Production.

Play App Signing is on by default: Google keeps the app signing key, you
keep the upload key (your keystore). Back it up.

## 5. Each update

1. Raise `versionCode` (and `versionName`) in `android/app/build.gradle.kts`.
2. Add `fastlane/metadata/android/<lang>/changelogs/<versionCode>.txt`.
3. `./gradlew bundleRelease`, upload, roll out.
