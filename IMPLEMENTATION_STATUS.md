# FAYROOZ MOTARJEM — Implementation Status

This file distinguishes source changes from features that still require implementation or device testing. A planned feature is not considered complete merely because it appears in the UI.

## Implemented in this work pass (not yet device-tested)
- Added an Arabic output-dialect selector covering MSA and the listed regional varieties.
- Connected the selected Arabic dialect to the Gemini Live system instruction; Iraqi Arabic is explicitly requested when selected.
- Corrected voice preference persistence and passed the selected prebuilt voice through to the Live API setup instead of hard-coding Kore at setup time.
- Restored the saved original-audio volume and mute values when a dubbing session starts; removed the forced mute/zero-volume override.
- Reduced the audio-capture read chunk from 40 ms to 10 ms (320 bytes at 16 kHz, 16-bit mono). This needs real-device latency/stability testing.
- Added Android Keystore AES-GCM encryption for the Gemini API key, with legacy plaintext-read compatibility; disabled Android backup to avoid restoring ciphertext without its device-bound key.
- Added unit tests for the Arabic dialect prompt mapping.
- Fixed live transcript merging so longer cumulative snapshots update the current line, stale shorter prefixes are ignored, and identical consecutive phrases are not automatically discarded (preserving possible genuine spoken repetition).
- Showing/hiding the floating subtitle overlay no longer clears the current transcript.
- Changed the default original-audio level to 100% and default mute to off; the app no longer starts with the original audio silently muted unless the user saved that choice.
- Removed embedded release-keystore passwords and aliases from Gradle configuration; release signing now requires explicit environment variables or Gradle properties.
- Fixed audio mixer behavior so a genuine Android media volume of 0 is preserved and restored exactly; it is no longer silently replaced with a fabricated 70% baseline.
- Removed a second nonlinear software gain stage from dub playback; the selected dubbing volume is now applied once through `AudioTrack`, avoiding unintended extra attenuation and preserving incoming PCM samples.
- Added transcript-merge unit tests and ran the standalone Kotlin merge checks successfully (4 checks).

## Not yet verified
- Full Android Gradle build and APK generation. Attempted `./gradlew testDebugUnitTest --no-daemon`; it stopped before Gradle startup because this environment could not resolve `services.gradle.org` (DNS/network unavailable).
- Android/JUnit test task was therefore not run; only the isolated transcript-merger Kotlin checks were compiled and executed locally.
- Runtime tests on Android 15 / Xiaomi, including MediaProjection consent, audio capture, overlay, audio output, saved settings, and session reconnects.
- Gemini API key authentication, model availability, quotas, actual dialect adherence, and audio quality with a real key.

## Known platform/model limitations still requiring design or validation
- Android playback capture only works for source apps that permit capture; DRM/protected playback may block it.
- A single configured Live API voice does not automatically provide reliable independent male/female voices per detected speaker. Speaker diarization plus separate voice generation/routing is still required.
- Dialect selection is prompt guidance; exact dialect quality depends on the model and must be tested.
- Cloud translation/dubbing cannot continue offline without a separate on-device speech/translation stack.
- App-by-app profiles, persistent character relationship memory, speaker identity tracking, and the full privacy/history/reporting controls are not yet complete.
