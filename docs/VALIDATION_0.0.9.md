# DriveHub 0.0.9 · Validation and stabilization

## 1. Executive summary

**NO-GO for accepting a new tablet baseline or advancing.** Retain 0.0.9d for stationary evaluation. Its first-turn direction, distance and road matched Android Auto and cleared after cancellation according to the owner. The projection view stayed attached during 20 controlled panel round trips. Audio Sink was off. The candidate contains source repairs that have only been exercised on the host. The full test task is red. Hardware recovery, vehicle routing and the second turn have gaps.

This review stops at 0.0.9. Evidence labels distinguish owner observations, current tablet observations, static inspection and host simulations. Pending items in older phase documents describe the state when those checks were written.

## 2. Versions and artifacts

|Item|Evidence|
|---|---|
|Tablet|SM-X200, Android 17 API 37, unofficial LineageOS 24.0, 240 dpi. One USB tablet. No Play Services package detected|
|Phone|Owner reports Galaxy S24 Ultra, Android Auto 18.2.664664-release. Phone package and OS were not independently queried|
|Vehicle|Owner scope is Volvo XC40 T5 (2022). Phone Bluetooth is the intended route. No vehicle changes, OBD, root or launcher changes|
|Installed|dev.drivehub 4.2.3 code 134 githubDebug target 36, project revision 0.0.9d. Separate com.andrerinas.headunitrevived 4.2.2 remains installed. Quickstep HOME|
|Installed and retained 009d SHA-256|cc7ddfda76903979d1c4842eb0f6ef23ef2641f76ea6df1a8c1c19788c8c095c|
|Forced rebuild of 009d SHA-256|907d30d1c8fcc3e50aaf14f0b9ed93e1e2c7a0a5168edc1c3e8d40b7ade16aa5|
|Stabilized host candidate SHA-256|7fca6c196fbd7815b187aa67513927092f985d91e907a88204cbee266c5a89d7|

All uncompressed ZIP entries of the rebuilt and retained 009d APKs matched byte for byte. Container hashes differ. The exact cause was not isolated. Both installed and candidate APK scans found zero GMS DEX class descriptors. The baseline runtime graph had no Play Services dependency. This does not certify every flavor or phone combination.

## 3. Recovery and scope

Last accepted parent v0.0.8 (99599b5). Installed candidate checkpoint 3bf6e0a includes pending guidance work and the milestone gate. No acceptance tag. The original Open Headunit reference stayed clean at dd8e61c35234. Preserve the derivative's AGPL licence, native notices and attribution. Unrelated IDE files remain untracked. Parent Git tracks patches, while upstream/drivehub-004 is an ignored derivative with a mixed index. The APK embeds an upstream dirty Git description. Use the parent commit, ordered patch series and hashes for exact identification.

Recreate in a fresh ignored directory from the reference pin using the [identity instructions](IDENTITY_ISOLATION.md). Apply the numbered patches in lexical order. Stop after 0009-live-guidance.patch for 009d. Add 0009a-validation-repairs.patch for translations and the test, then 0009b-navigation-stability.patch for navigation. Verified a fresh temporary Git index from the pin plus all six patches matched the working tree exactly. Keep the private debug key outside source control. The local ignored APKs are upstream/drivehub-009d-debug.apk and upstream/drivehub-009-validation-debug.apk. Neither a source checkout nor a debug APK backs up settings.

The stock app owns the original service, discovery, rendering, input, notifications and presentation state. 0004 isolates ID, signature permission, authorities, actions and shortcuts, and disables competing automatic receivers. 0005 removes Google Nearby, retires strategy 2 and preserves persisted IDs. 0007 reserves a separate toolbar and switches local panels above the attached surface. 0009 collects the receiver's session-owned navigation state in AapProjectionActivity and renders a primary maneuver, step distance, optional following icon and street. AapNavigationHelper reads the current step, formatted phone distance and legacy updates. NightOverlayState rejects retired owners. No companion, subscription or extra location lookup required.

The 0.0.9 gate is live maneuver and step distance on owned panels, preserving touch and projection, handling missing fields and clearing stale guidance on stop/session retirement. The following icon requires the immediate next step from the same message. Destination distance must never substitute for step distance. Media control and sensors belong to later gates.

## 4. Feature matrix

|Feature|Status|Evidence and limit|
|---|---|---|
|Startup|PASS|Installed checksum verified. Cold launch and foreground projection observed on 009d|
|Fresh onboarding|PARTIAL|Reached onboarding in 0.0.6. Existing user completed setup. No destructive data reset or fresh-install replay|
|Landscape and toolbar|PASS|Physical 1920 × 1200 landscape. Horizontal five selectors and right-hand guidance observed. AUTO, VLC, disabled video, radio, sensors|
|Panel switching and Back|PASS|All three demo panels opened and returned. Back hid the panel. Video tap left projection in focus|
|Projection viewport|PASS|1920 × 84 bar, 1920 × 1116 receiver and TextureProjectionView below it. Encoded frame crop and letterboxing not measured|
|Touch|PARTIAL|Current button centers responded. Earlier owner edge taps, drag, pinch and toolbar isolation passed. No exhaustive current coordinate or latency trace|
|Projection continuity|PARTIAL|20/20 round trips kept process, service and projection view. Protocol session identity, first decoded frames after return and audio uninterrupted throughout remain unverified|
|Guidance on owned panels|PASS|Owner compared one arrow, step distance and road and confirmed cancel clears. Live view confirmed right alignment. No guarantee for other navigation apps|
|Following turn, reroute, stale-session recovery|PARTIAL|Two-step, shorter route, STOP and retired session cases covered in JVM tests. No second maneuver in sampled hardware messages. Reroute and reconnect after cancellation need controlled comparison|
|Dynamic toolbar|PARTIAL|Live navigation takes priority on projection and local screens. Media is demo text. Connection and status fallback incomplete|
|Live VLC, internet radio and toolbar controls|NOT IMPLEMENTED|Local panels show samples. No transport command should be inferred from the displayed symbols. Existing projected phone controls are separate|
|DriveHub sensor dashboard|NOT IMPLEMENTED|Speed, distance and altitude are fixed samples. Hardware feature declarations alone cannot establish functioning instruments|
|Home and return|PARTIAL|Foreground restored, same service and process. Texture view recreated. No protocol continuity proof|
|DriveHub video selector|PASS|Disabled in source and stationary tap check. No speed-based unlock. External parked playback NOT IMPLEMENTED|
|Device-wide video enforcement|BLOCKED|No reliable park input. Upstream favorites can launch external apps. The standalone tablet remains outside toolbar control. Do not authorize a video flow using this result|

## 5. Automated evidence

Host only. No signing material, route names, phone identifiers, private logs or projected content captured in this report. Use the existing SDK and separate user directories per [build baseline](BUILD_BASELINE.md). Run from the derivative with the wrapper, no daemon, four workers. Preserve runtime preferences.

- PASS — forced offline :app:assembleGithubDebug --rerun-tasks --no-build-cache :app:dependencies --configuration githubDebugRuntimeClasspath. 67 tasks executed in 67 s. Candidate assembly also completed. D8 AndroidX Navigation method warning persists.
- FAIL — :app:testGithubDebugUnitTest initially 7,615 tests, 17 failed, two skipped. After repairs 7,616 tests, 7,599 passed, 15 failed, two skipped. Combined Gradle invocation exited 1. :contract:testDebugUnitTest had no source.
- PASS — 20 focused tests across DriveHubGuidanceTest (5), NightOverlayNavigationTest (5), NightOverlayStateTest (6) and NightOverlayDistanceTest (4). These validate formatting, zero and unknown values, queue shortening, two steps, clear, track retention and ownership. Tests do not exercise projection hardware.
- PASS — AutomationCommandPolicyTest 35 and SettingsStringLimitsTest 9 after corrections. RemoteTouchPolicyTest 24, TouchCoordinateMapperTest 7, AudioSinkAnnouncementPolicyTest 5, DiscoveryModePolicyTest 6, UserExitHotspotPolicyTest 16. Counts are subsets of the total.
- PASS — Python host-connection/run.py and host-audio/run.py returned 0 with 46 and 92 PASS lines respectively on baseline. Initial attempts missed the default compiler cache. Repeated using a temporary HOME pointing to the populated Gradle cache. These exercise JVM fixtures and doubles. They cannot establish actual wireless association or Bluetooth routing.
- NOT TESTED — full device instrumentation, native CTest and release builds.

|Remaining suite failures|Count|Diagnosis|
|---|---:|---|
|LockdownClientTest and ConscryptInitializerTest|6|Host native macOS ARM64 Conscrypt library missing. Cached host jar contains macOS x86_64. This is separate from the tablet library|
|SystemUIInsetsTest|1|Robolectric API 36 requires Java 21. Test process used Java 17|
|FrameworkRestartWatchTest|7|Missing persisted mark. Code reads Linux boot ID under /proc, unavailable on macOS. Confirm on Linux|
|CarPlayNativeManagerTest|1|Shutdown ordering assertion failed. Cause remains open|
|Skipped|2|NearbySocketRetirementTest and JvmAirPlaySocketFactoryTest have one skipped case each|

The same 15 failures appeared in the initial run. Their attribution to upstream versus derivative remains unproven without a matched stock test run. Keep failed tests visible. No new dependencies introduced.

## 6. Physical device evidence

The owner confirmed a stationary setup. ADB saw one authorized tablet. Tests operated only the installed DriveHub app. No permissions, audio preferences, hotspots, Bluetooth pairings or launcher defaults were changed. No reference app launch or installation in this validation.

- PASS — tapped projection and disabled video separately. Video left the local panel gone and projection focused. Checked Back from the first demo. No phone-side map command was injected.
- PASS — 20 round trips using the measured y=42 selector centers, seven VLC, seven radio and six instruments. Panel was visible on all 20 opens and gone on all 20 returns. The same visible texture object was observed at every open and return. Process checks and service snapshots were stable. The initial radio panel was selected before the trial. Ended on projection.
- PARTIAL — Home for 3 s, return via launcher. Same process and AapService, new visible texture. Surface recreation alone does not establish a phone session restart.
- PASS — a single authorized restart of DriveHub returned to projection. Owner confirmed guidance matched and cleared on cancellation. Active route samples showed a primary right turn and departure with different distance representations. No second turn was available. No raw road names retained.
- PARTIAL — [earlier owner evidence](RECEIVER_BASELINE.md) includes ten hotspot recoveries on the older build and [20 previous switches](TOOLBAR_PROTOTYPE.md). These are separate cohorts from today's test.

## 7. Wireless comparison

[Mode-by-mode investigation and fallback procedure](WIRELESS_INVESTIGATION.md)


Owner phone version 18.2.664664-release. Phone absent from ADB. The tablet reported mode 1 (AUTO). Keep that mode and phone hotspot as fallback. No pairings or network experiments performed. Evidence comes from the pinned receiver's README, WifiLauncherAuto, DiscoveryModePolicy, NetworkDiscovery, WifiLauncherNative, NativeStrategy, NativeAaHandshakeManager and WifiLauncherHelper. [Google server instructions](https://developer.android.com/training/cars/testing/dhu) describe manual server activation. [Wireless pairing prerequisites](https://support.google.com/androidauto/answer/6348029?hl=en) describe compatible wireless receivers. Neither establishes remote server control for DriveHub.

|Mode|Network|Detection|Projection start|Developer server|Recovery and status|
|---|---|---|---|---|---|
|Server + phone hotspot|Tablet joins S24 hotspot|NSD or saved/discovered endpoint, TCP 5277|Receiver negotiates with listening phone|Owner starts it on phone. No supported remote start identified|PASS for observed setup. Restore network, allow discovery, tap Wi-Fi if required. Stopped server failed previously|
|Native Wi-Fi Direct|Tablet owns P2P group|Bluetooth handshake, previously paired compatible phone|Native wireless negotiation hands off to Wi-Fi|Independent of developer server by design|NOT TESTED. Session rearm depends on pairing, permissions, P2P and phone support. May interrupt hotspot, Internet or Volvo Bluetooth|
|Native head unit hotspot|Tablet hosts AP, phone joins|Bluetooth handshake provides network details|Native wireless projection over tablet AP|Independent by design|NOT TESTED. Upstream labels experimental. Test local-only hotspot compatibility and mobile data separately|
|Wireless Helper|Shared Wi-Fi, P2P or a hotspot|Companion and applicable discovery path, helper probe 5289 distinct from 5277|Phone helper requests launch if permitted|Helper trigger and developer server startup are different operations|BLOCKED for dependable automatic launch. Upstream warns of restrictions from 17.4. No companion deployed. Google Nearby removed|

Native is a plausible way to avoid manual startup. Its availability on this build and phone remains unverified. Make the first Native evaluation a reversible, separate parked experiment only after approval. Keep the existing server profile, record settings locally, permit one active receiver and revert on audio diversion or projection instability. No root, downgrade, privileged shortcut or new dependency. A joined network or discovered phone is insufficient proof of a projected frame.

## 8. Audio

**PASS** for configuration. A scoped read returned enable-audio-sink=false. AudioSessionConfig and AudioSinkAnnouncementPolicy suppress advertised speech and media sinks on this path. One focus snapshot found zero matching tablet focus entries. A damaged analog jack and tablet speaker output are irrelevant to the intended S24 Ultra → Volvo Bluetooth route.

|Case|Status|Evidence|
|---|---|---|
|Music, steering pause/resume, radio takeover, guidance duck and return|PARTIAL|Owner previously reported success on 0.0.6. Current 009d end-to-end car output was not observed|
|Continuity across all panels, route change and reconnect|NOT TESTED|No synchronized audible confirmation during this run|
|Call interruption, microphone, resume, Bluetooth loss and recovery|NOT TESTED|Stationary owner test needed. Confirm car controls, actual sound source and resumption|

## 9. Performance

Installed debug build on USB power. These are short, instrumented samples. Diagnostic polling adds overhead. No stock or release-speed comparison.

|Measure|Observation|
|---|---|
|Startup|Single cold MainActivity 2,036 ms, ADB wait 2,046 ms. Home return hot 340 ms, wait 342 ms|
|CPU|Process gained 134 ticks at 100 Hz over 6.15 s, about 21.8% of one core. No per-core trace|
|Memory|PSS at 0/5/10/15/20 round trips in KiB was 142480, 132206, 132347, 132365, 132386. RSS 239964 → 225776 KiB. No net PSS increase. Last 15 rounds rose 180 KiB. A longer soak is needed for leak assessment|
|Rendering|26 s loop, gfxinfo delta 327 UI frames and 2 janky (0.61%). Separate post-restart sample 499 frames, 13 janky (2.61%), p50/90/95/99 8/10/10/77 ms. Android UI timing cannot measure phone encoder or decoder loss|
|Thermal and energy|USB powered. Battery temperature 26.0 °C at both loop endpoints. Later 26.4 °C, thermal status 0. Battery 56% during loop. Discharge rate NOT TESTED|
|Latency|Map correctness owner-reported on 0.0.7. End-to-end touch-to-photon time, decoder frame drops, first usable frame, sustained load and throttling NOT TESTED|

## 10. Defects, fixes and risks

- PASS — restored 25 localized helper explanations after removal of Nearby and corrected the package filter in the automation contract test. The additional validation patch leaves connection choices unchanged.
- PASS on host — the legacy distance notification treated absent protobuf meters as zero. Toolbar already checked presence. Both now share a presence and nonnegative check, including a regression for absent, negative, zero and positive values.
- PASS by source inspection — removed street names, precise distances and ETA from receiver navigation packet debug lines. Reduced DriveHub guidance logging to debug-only availability changes. These edits are in the candidate only. Existing 009d can still write sensitive diagnostics. Do not share raw logs.
- PARTIAL — shared legacy and structured messages can have different update times. The helper keeps separate fields and the flow protects session ownership. Mixed reroutes and a long silence within a still-active session need evidence before selecting an expiry policy. No synthetic arrow, destination substitution or guessed second step.
- PARTIAL — upstream includes app shortcuts, root and Shizuku-related declarations, debug facilities, identifier-bearing logs and optional navigation sharing. The DriveHub video tab is disabled. Upstream favorites can open external activities. Review export, log redaction and external launch surfaces before distribution. No evidence of a complete vehicle-wide video interlock. Avoid expanding privileges.
- PARTIAL — scattered package constants, temporary debug signing storage, inherited 4.2.3 version label, ignored source and patch order complicate recovery. Keep private signing material outside Git. Existing 0.0.7 toolbar and 0009 patches are cumulative by phase. A current install cannot be identified by version name alone.
- NOT IMPLEMENTED — live media controls and sensors. The sample title and transport glyphs are placeholders. Keep the next phase gated.

## 11. Recommended fixes

1. Review the privacy and distance candidate before any install. Repeat the same guidance test and permission/audio checks on the exact candidate. Keep 009d available for recovery.
2. Run the full suite under the upstream CI JDK 21 on Linux with compatible native test libraries. Investigate remaining receiver and shutdown failures separately. Avoid production changes for test-host mismatches.
3. Before any route policy change replay mixed modern/legacy steps, stalled updates and pending cancellation. Do not invalidate a valid long instruction based solely on a timer.
4. Keep phone Bluetooth stable and video disabled. A wider launcher and sensitive logging review needs its own scope. Confirm parked safeguards before considering any external video.

## 12. Owner-assisted checks still needed

While stationary, run one receiver at a time. Stop if preserving the current setup requires changing stock. Use a stopwatch. Record only case, cycle, mode, action, first projected frame, first accurate touch, audible resume, manual taps and error category. Avoid screenshots with names, locations or personal content.

|Case|Status|Protocol|
|---|---|---|
|Ten consecutive losses|PARTIAL|Earlier 10/10 owner pass under 30 s each with USB detached, server running. Repeat on candidate. Stop hotspot until loss, restart it, time each trial and record spontaneous versus manual returns|
|Temporary Wi-Fi loss separate from hotspot restart|NOT TESTED|Keep hotspot on. Briefly disconnect only tablet Wi-Fi, restore, compare time to dashboard and first responsive tap|
|Bluetooth loss and return|NOT TESTED|Pause only the phone-to-car audio link while parked. Verify projection, audio destination and recovery without routing through the tablet|
|Phone locked|NOT TESTED|With phone unlocked establish baseline, lock, check active session and retry discovery while locked|
|Tablet sleep/wake|NOT TESTED|Check actual sleep versus dimming, first frame on return and audio continuity|
|Home and return|PARTIAL|Repeat the measured Home trial with music and confirm continued sound and no projection handshake|
|Process restart|PARTIAL|One approved trial. Main cold start and return to projection foreground 4.33 s after force-stop completion. Time first usable frame and audio separately|
|Tablet and phone reboots|NOT TESTED|Independently restart each only with owner action. Record unlock, hotspot and server status separately before measuring recovery|
|Guidance|PARTIAL|Compare two different maneuvers and a route with two close turns. Verify one-step fallback, reroute, cancellation and reconnection. Record only field presence|
|Volvo audio|NOT TESTED on candidate|Check VLC, radio, prompts, an ordinary consented call and resume through panel swaps and one loss. Report source and outcome without caller details|

## 13. Proposed 0.0.10 scope, pending approval

One change only: replace the mock title on the projection tab with read-only, session-bound projected media title and artist. Clear on retirement, show unavailable state, keep Audio Sink off and verify playback continues on the phone. Defer transport controls, phone companion, sensor implementation, mode migration and external video. No 0.0.10 work started.

## 14. Decision

**NO-GO for phase acceptance and promotion.** The installed first-turn path passed the owner check. A candidate needs hardware confirmation, full-suite failure triage, a bounded comparison for restart and audio, and an explicit decision on second-step coverage. Parked-only hardware validation may resume with approval. Keep the accepted 0.0.8 tag and the 0.0.9d checkpoint. No 0.0.10 authorization is implied.
