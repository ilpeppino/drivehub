# DriveHub 0.0.12 · Tablet Internet Radio

**Accepted baseline v0.0.12 · 31 December 2026.** Install only the tablet build. Open the fourth selector (receiver with antenna), then Browse. A phone pairing or approval dialog on this screen identifies the superseded build. This build requires no DriveHub software on the phone.

[Screen gallery](SCREENS.md) · [Test breakdown](TESTS.md) · [APK checksum](SHA256SUMS) · [Active source patch](../../../patches/0012-tablet-radio.patch)

## Owner acceptance

**PASS · tablet playback.** The SM-X200 received an in-place update to build 136. The installed base APK matched [SHA256SUMS](SHA256SUMS) after installation and again before tagging. Media3 reported Playing, Android granted audio focus, and the unmuted track was routed to a wired headset. The owner selected **Settings → Sound & vibration → Play DriveHub on → This tablet** and confirmed audible sound. Use this selector while radio is playing if the tablet detects a wired output again. Automatic speaker selection after reconnect or reboot remains unverified.

The owner accepted the tablet radio milestone. Volvo routing, simultaneous calls and guidance, tethering and sustained projection performance remain open physical checks.

## Install and recover

Package **dev.drivehub**, GitHub debug, 0.0.12, code 136, target API 36, minimum API 23. The debug signer matches the tablet backup. Media3 raises the derivative's minimum Android level to 23, including its alternate flavor. Only the Google-free debug variant was built and verified. Signing material stays outside version control.

On the Mac where the build was produced, open a terminal at the DriveHub root. While parked, finish trip recording, stop projection, connect the tablet by USB and unlock it. Check the device list. If the tablet is the sole USB Android device, use

    adb devices -l
    shasum -a 256 upstream/drivehub-012-tablet-debug.apk
    adb -d install -r upstream/drivehub-012-tablet-debug.apk
    adb -d shell dumpsys package dev.drivehub | grep versionName

The Android package installer can also open the APK directly on the tablet. Preserve data. For a signed debug downgrade, stop recording and playback first, then use the exact saved 11G APK with the package manager's debug downgrade flag. If the OS rejects it, retain the app and data. A same-signer rebuild of the accepted source with a higher build number is the recovery alternative.

    adb -d install -r -d upstream/drivehub-012-rollback.apk

The rollback APK has the owner-accepted installed hash. Radio settings use separate private preferences. Older builds ignore them. Android can reject a downgrade or require a restart. No downgrade attempted.

## Architecture and boundaries

The receiver already observes projection media text, status and media keys. It has no demonstrated operation that opens a directory URL in a chosen phone media session. The amended design authorizes the tablet to decode audio. The private Media3 service owns one ExoPlayer and one MediaSession, audio focus, noisy-output handling, network wake mode, bounded recovery and a foreground playback notification. Media3 1.8.0 session, ExoPlayer, HLS and OkHttp data source are the added modules. The tablet is the only radio application and network client. No remote-control listener, helper installation, Google Play Services, or projection audio sink is needed.

The accepted projection surface and sensor view remain mounted. Radio consumes the existing navigation context. While Media3 reports actual playing, the Maps toolbar shows radio metadata and controls. Tapping the text returns to Radio. Stop releases the player and cancels recovery. A new play starts a fresh live item. Android policy decides interruptions, focus, Bluetooth profile and output. A reported A2DP route identifies a transport, not a particular car or proof of sound. Output is a media policy query on API 33+, with a generic fallback. Low data requests the lowest available adaptive representation. Listed and player format rates are distinct. Neither measures throughput. Video tracks are disabled. Mixed station entries are never automatically merged. No station is populated as a favorite on first use.

The station directory uses a one-hour randomized server list, fallback, 16-row pages, an expiring last-page cache and cancellable debounce. Tap a result to play, star it to save, or hold to manage. Favorites, order, custom URLs, last choice, filter, adaptive preference and up to 24 successfully started stations are local. Saving URLs can retain signed query parameters in app-private storage. Use public stream URLs. Favorites need internet for the station itself. Stopping projection or switching tabs does not own the service lifetime. Explicit stop is available from Radio and the active Maps controls. No automatic startup playback.

The app uses existing Internet, network state, wake lock, foreground service and media playback declarations. It makes no radio-specific Bluetooth connection, requests no pairing, changes no routing settings, and never binds the process to a network. HTTPS streams are restricted to public destinations on 443 with certificate and hostname checks, including redirected and segmented requests. HTTP-only, nonstandard ports, protected or geoblocked stations can be unavailable. HLS, AAC/HE-AAC, FLAC and Ogg/Opus depend on source, container and device decoder. Only live MP3 was exercised. The player supplies track text when available. Station logos use a bounded 2 MiB bitmap cache with 256 KiB downloads and text fallback. Album artwork extraction is incomplete. No external song recognition.

Radio Browser sees source IP, user agent, search terms and a station UUID click after playback begins for directory items. Custom stations skip reporting. Logo hosts can receive requests when the corresponding tile appears. Selected broadcasters receive normal HTTPS requests, including manifests and segments. Details → Check internet requests the directory server list. Local favorites and history are never uploaded as lists. No subscription, account, analytics service or DriveHub cloud.

References: [Radio Browser discovery and reporting](https://api.radio-browser.info/), [Media3 session lifecycle](https://developer.android.com/media/media3/session/background-playback), [supported formats](https://developer.android.com/media/media3/exoplayer/supported-formats), [Android per-network socket APIs](https://developer.android.com/reference/android/net/Network).

## Validation record

| Status | Evidence |
| --- | --- |
| PASS | Tablet APK assembled, signature verified, installed on a fresh isolated API 37 emulator, package and version checked. Final manifest and DEX inspection excluded the temporary RadioBench activity, companion classes and GMS package references. |
| PASS | Eight radio tests including URL handling, public addresses, recovery policy, invalid cached rows, directory paging, click reporting, foreground service lifecycle, presets and screen selection. Day and night controls rendered at 1920 × 1200. |
| FAIL | Full debug unit task had 7,614 passing, 16 failing and 2 skipped. The same 16 failures by method and exception type reproduced across 49 tests in the six affected baseline classes. See TESTS.md. |
| PASS | Emulator radio harness using the candidate panel, toolbar and service. Radio Browser name search for NOAA, HTTPS details probe, artwork, MP3 buffering and playing, format and ICY text, favorite switch, wrap, recent rotation, media-key pause, Play and Stop, visible foreground notification, focus gain, dashboard switch and Home. Two distinct NOAA weather streams reached Playing. Stop removed the foreground service. Host audio disabled. |
| PASS | Emulator only. Removed the temporary emulator's default route, observed Buffering, restored it, and observed automatic Playing. Reordering survived process restart. Custom HTTP input was rejected and the corrected HTTPS entry persisted. |
| PARTIAL | Host Radio Browser checks found secure rows for Qmusic, Sky Radio, Radio 10, Sublime, BBC Radio 1 and Radio Deejay. The first Radio 538 and NPO Radio 2 pages returned no compatible HTTPS row. A directory listing is not playback evidence. |
| PARTIAL | API 37 ARM64 emulator at 1920 × 1200, 240 dpi, software graphics, temporary panel host. A cold launch took 1,462 ms on one run. A station reached Playing by a check about 2 seconds after tapping. PSS was about 100–106 MiB. One 144-frame sample reported 119 janky frames. This is a poor emulator result. Real startup, CPU, touch latency, sustained projection and sensor responsiveness need a matched tablet comparison. |
| NOT TESTED | Native hardware decoder combinations, phone focus during navigation and calls, vehicle output and external source transitions. No new sensor calibration or road claims. The prior 11G scenario limits remain. |

The temporary activity exercised the real components without opening a car session. It was supplied outside the source tree only for emulator builds. No activity shortcut or radio test fixtures ship in the APK. The ordinary debug package was installed separately after removing the temporary activity from the build. No phone was targeted. The tablet-local build subsequently replaced the previous prototype on the physical tablet.

## Connectivity and output

A physical Android 17 SM-X200 was visible over USB during the initial check. The tablet had a separate active Wi-Fi Direct group interface with two established TCP connections, and an ordinary Wi-Fi default route on wlan0. A short, discarded HTTPS response returned HTTP 200 audio/mpeg and 661,248 bytes before the six-second probe deadline. A directory search returned HTTP 200 JSON (2,241 bytes). Both peer sockets remained established at the end. This is evidence for Wi-Fi plus a concurrent peer group. It cannot establish that the group supplies internet, that concurrent access works away from this Wi-Fi, or that frames were continuously decoded. The later physical tablet playback check is recorded above. Volvo audio and projection measurements are outstanding.

| Path | Status | Decision |
| --- | --- | --- |
| Internet Wi-Fi plus Wi-Fi Direct | PARTIAL | Existing default route carried HTTPS while the local peer was present. No network changes. |
| Wi-Fi Direct alone | NOT TESTED | No group default route was observed. A peer socket is insufficient evidence of internet. |
| Bluetooth PAN | NOT TESTED | No active PAN interface observed. Test first away from external Wi-Fi if the phone and ROM expose internet sharing. |
| Phone hotspot plus projection | NOT TESTED | Requires concurrent hotspot, Wi-Fi client and direct-mode support. Can interrupt projection on some builds. |
| USB tethering | NOT TESTED | Needs tablet USB host support, compatible phone sharing and cable. Confirm power and charging behavior separately. |
| Vehicle Bluetooth | NOT TESTED | No audio route identified as the Volvo. Inspect Android output selection and the car's media source in person. |

Android can select a default network with ConnectivityManager. If a separate usable transport is later shown to be stranded, Network.getSocketFactory and Network.getAllByName allow per-client routing. This build uses normal Android routing, without process binding or changes to direct mode. The Wi-Fi Direct group and default route may use the same physical radio. Wi-Fi Direct peer reachability alone cannot guarantee an internet path.

Volvo documents two simultaneous connections with one wireless media source on the applicable 2022 system. A second connection can provide calls. When tablet media is selected, phone navigation prompts sent as phone media may be inaudible, and a call on the phone may fail to pause the tablet. Verify on this particular infotainment version. Android audio focus on one device cannot arbitrate another device's phone call. [Volvo Bluetooth device roles](https://www.volvocars.com/en-ca/support/car/xc40/2022/article/ce0dce9792b24024c0a801516b3285c9/)

## Physical limitations and acceptance

While the tablet was attached, the existing Bluetooth audio proxy was visible in the system dump. That proxy can exist without any music device connected. There was no defensible measurement of simultaneous Volvo calls, A2DP or the phone navigation path. The current temporary activity evidence includes a Sensors transition and a toolbar navigation placeholder. It does not show Maps projection or any personal navigation content.

## Stationary validation

1. Park, confirm the prior working native wireless profile, Wi-Fi Direct, 30 fps cap and disabled Audio Sink. Check the tablet's System view for configured and observed resolution. The 11G record mapped stored ID 3 to 1080p while the requested setting is 1440p. Record the displayed values before testing. No profile setting was changed.
2. Install the tablet update. Open Radio → Details → Check internet. Record the default transport and result. Browse by name for NOAA or another secure station. Play and wait for On air. Check track data, Details, actual sound and data usage. Stop and restart. Try a second station, favorites, reordering and Recent. A station's HTTP status or codec error helps distinguish a broken source from missing internet.
3. Repeat with native projection active. Compare Maps panning, touch and startup with radio stopped and playing for ten minutes. Switch to Sensors, Media and back. Verify the toolbar, live guidance, the accepted dashboard and normal phone projection. Start VLC explicitly and check focus and overlapping audio. A tab change alone should keep the radio playing.
4. If the ordinary Wi-Fi route disappears away from home, enable one standard tether option at a time manually while parked. For PAN use the S24 Bluetooth tethering switch and the tablet's Internet access profile. For hotspot confirm projection stays connected before continuing. USB is the fallback with the tablet acting as host. Recheck Details, DNS/HTTPS, actual playback and projection each time. Restore the initial connection after each trial. Do not select an unvalidated alternative automatically.
5. On the Volvo, keep the S24 assigned to calls. If the car allows a second media device, manually choose the tablet for Bluetooth media and select Bluetooth as the car source. Verify the radio is audible at low volume and the phone still handles calls. Compare phone navigation prompts with radio active, then place and receive a call. Verify whether radio pauses, ducks or continues, how calls end, and whether prompts remain audible. Stop if the sources conflict. The fallback is to restore phone media and leave tablet radio stopped.
6. While still stationary, disconnect the tablet's Bluetooth audio and check that output does not surprise the listener. Reconnect, verify the selected route and resume manually if needed. Test a brief internet interruption and recovery. Stop during retry, reconnect and check for silence. Restart DriveHub and verify saved stations with silence until Play. Report the first failing step, route, state and HTTP error or retry count. Keep identifiers and addresses private.

## Build artifacts

Debug install and rollback are local, ignored by the repository. The active source patch and review images are tracked. The APK at upstream/drivehub-012-debug.apk is byte-identical to the accepted tablet build.

- drivehub-012-rollback.apk · SHA-256 bb6318e6eef759647797a52e566ec44326b0a271f6570d12daa67cb3564025d3
- drivehub-012-tablet-debug.apk · SHA-256 dbf5432344ad3a53b7af6574c48ad8a5c22b01ffec36c56990ffeffe391a0dfc

## Source and release

- dba2e7c · Checkpoint 12E isolated radio patch with tablet playback, diagnostics and regression tests
- acdbe24 · Candidate 12d-tablet-native
- 29bbb51 · Checkpoint 12A-C radio and superseded companion prototype for recovery only


The owner-accepted 11G tag remains the baseline. For a fresh derivative, reconstruct that tag using its documented ordered patches. Apply only patches/0012-tablet-radio.patch from the derivative root with git apply --check followed by git apply. The archive/012-companion branch preserves the earlier work. Files in patches/history/radio12 are historical evidence and stay outside active replay. The ignored upstream reference and signing material remain outside the patch. Use the existing private debug signing location for a compatible update.

Build with Java 17 and the documented SDK, NDK and CMake versions. Run ./gradlew :app:assembleGithubDebug and ./gradlew :app:testGithubDebugUnitTest. For the focused checks add --tests '*RadioLocalTest' --tests '*RadioPolicyTest' to the test command. Test snapshots are written under app/build/radio-review. AGPL-3.0, upstream attribution and native notices continue to apply. Accepted tablet baseline tag v0.0.12.
