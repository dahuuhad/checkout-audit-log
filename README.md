# Library borrowing (Android, Kotlin)

![arm64](https://img.shields.io/badge/ABI-arm64--v8a-lightgrey) ![Kotlin](https://img.shields.io/badge/Kotlin-1.9-7F52FF) ![MIT](https://img.shields.io/badge/license-MIT-green)

Logs every decision for the borrowers to an append-only file, with no images, and can purge by age. A self-service desk recognises a registered borrower so they can check out without scanning a card.

> Sample-quality code written against the SDK's Kotlin reference. Pin the aar build you use.

## Features

- Append-only JSON-lines decision log
- Never writes images
- Size-based rotation
- Purge by age

## Quick start

1. The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/`.
2. You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`.
3. Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24.
4. Deploy to a phone, not an emulator.
5. Identify a few photos, then watch the history fill. *Purge* removes old entries.

## Configuration

| Setting | Value | What it does |
|---|---|---|
| `Policy.MATCH` | 0.78 | similarity needed to count as the same borrower |
| `Policy.LIVENESS` | 0.50 | liveness score needed before a match is even tried |
| `Policy.COOLDOWN_SEC` | 10 | seconds before the same borrower can trigger again |
| `Policy.MAX_FAILS` | 3 | failed tries before it hands over to a person |

Tune these on photos from your own devices before trusting them.

## Project layout

- `App.kt`
- `AuditLog.kt`
- `FaceSdk.kt`
- `MainActivity.kt`
- `Policy.kt`
- `Ui.kt`

## Roadmap

- [x] Append-only JSON-lines decision log
- [ ] Daily summary screen
- [ ] Share the log as a file
- [ ] Hash-chain entries so tampering shows up
- [ ] Configurable retention in settings

## Related

Face matching and liveness come from the FaceOnLive Android SDK, so the images never leave the phone: [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android).

If a face check is only one step in your onboarding (ID scan, liveness, then match), the [idv-agent](https://github.com/faceonlive/idv-agent) repo chains those together on the server side.

## License

MIT. See `LICENSE`.
