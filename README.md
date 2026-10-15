# Volunteer shift check-in (Android, Kotlin)

_Working notes for a small project. Work in progress. Things move around between releases._

## Where it is at

Watches the live camera at the volunteer tent and reports one decision per volunteer per cooldown window. The use case I had in mind: checks volunteers in for a shift so coordinators know who is actually on the ground.

FaceOnLive provides the engine ([Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)); this project is the use-case code on top of it.

## What I learned

- Frames are dropped on purpose: one engine call at a time, with a minimum gap, or the phone gets hot.
- Keep the camera at face height. Looking down at a tablet on a wall gives poor templates.
- The analyzer closes every `ImageProxy`. If you add code that holds one, close it or the preview freezes.
- Volunteers are in a hurry and in a good mood. Do not annoy them with strict settings for a low-stakes check.

## Rough edges

- No instrumented tests that need a licence, so the SDK calls are only exercised by hand.
- The UI is deliberately plain.
- Thresholds (0.76 match, 0.50 liveness) are a first guess, not a measurement.

## Next

- [x] Continuous camera stream with a throttled analyzer
- [ ] Hold-to-confirm to avoid walk-by triggers
- [ ] Sound and vibration feedback
- [ ] Per-person cooldown persisted across restarts
- [ ] Door relay output over HTTP

## Running it

Grab `facerecognitionsdk.aar` from https://github.com/FaceOnLive/Face-Recognition-SDK-Android and drop it in `app/libs/`. Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`. Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24. Deploy to a phone, not an emulator. Grant the camera permission and stand in front of the phone. The banner changes when someone is recognised.

## See also

If a face check is only one step in your onboarding (ID scan, liveness, then match), the [idv-agent](https://github.com/faceonlive/idv-agent) repo chains those together on the server side.
