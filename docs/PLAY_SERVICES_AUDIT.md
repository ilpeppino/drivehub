# 0.0.5 · Tablet dependency audit

Apply patches/0005-remove-play-services.patch after 0004 in the [independent copy](IDENTITY_ISOLATION.md) using git apply from that clone. Both patches are required. The automation contract now generates the same dev.drivehub actions as the manifest. Earlier 0.0.4 still generated upstream prefixes in HeadUnitCommand.

Removed play-services-nearby, manifest overrides, discovery manager, selection dialog, command, service dispatch and restart path. Removed three SDK-specific tests and adjusted policy fixtures. Android's Nearby Devices permission group remains necessary for Bluetooth and Wi-Fi. Legacy socket helpers remain in source without the Google client.

Helper defaults to Common Wi-Fi (NSD). Retired ID 2 falls back to Common Wi-Fi. Existing 0, 1, 3 and 4 retain their meanings. The chooser maps row positions to enum entries. All 26 strategy arrays have four items. Helper help initially fell back to English. Patch 0009a restores 25 translations. Native AA, manual, server, Wi-Fi Direct and hotspot paths remain candidates. Confirm the working receiver mode before transport testing. Nearby-only setups require a different transport.

## Verification

Run the baseline Gradle wrapper in the derivative with the separate debug key directory.

    ./gradlew --no-daemon --max-workers=4 :app:assembleGithubDebug :app:dependencies --configuration githubDebugRuntimeClasspath

The first offline attempt missed coroutines-core 1.6.4. Online resolution succeeded in 79 seconds. The debug runtime graph contained zero FAILED entries and zero matches for com.google.android.gms, play-services or com.google.firebase. The merged manifest had no GMS entry. apksigner verified the debug APK. The baseline D8 Navigation warning persists.

Scanned all five DEX files for dotted and slash-form GMS references. No GMS class descriptors, NearbyManager or ACTION_NEARBY_CONNECT found. Build Tools 36.1.0 dexdump -d attributed the remaining strings to AndroidX PickVisualMedia and PickMultipleVisualMedia (PICK_IMAGES and PICK_IMAGES_MAX) and org.conscrypt.NativeCryptoJni (com.google.android.gms.org.conscrypt). These are compatibility strings. This check covers the githubDebug artifact only.

No tablet changes. Unit tests, projection, audio, wireless discovery and runtime behavior without GMS remain untested. Keep the candidate off the installed receiver tablet pending separate approval.
