# 0.0.11C–G — accepted baseline

Owner acceptance, 31 December 2026: **PASS (owner-reported overall validation)**. Owner stated "validated" after ADB verification that the installed APK exactly matched candidate v0.0.11G-candidate.1, implementation commit 2231e92, SHA-256 `bb6318e6eef759647797a52e566ec44326b0a271f6570d12daa67cb3564025d3`. Accepted baseline tag: **v0.0.11G**. No application code or APK changed during acceptance recording.

The owner did not supply individual scenario outcomes or performance measurements. Earlier PARTIAL / NOT TESTED statuses below remain the detailed evidence record; acceptance does not turn them into independently observed passes. 0.0.11H and further screens remain gated pending explicit approval.

## Candidate report — 30 December 2026

Owner explicitly authorized implementation through G followed by combined validation. This supersedes individual implementation gates for this batch. Acceptance remains pending; do not start H or another screen. Accepted visual tag v0.0.11A and native GPS tag v0.0.11B remain rollback references. Parent commits 298a211, 70ed0be, 85752bf, e743511 and f5abea0 isolate functional areas; the integration commit containing this report completes the candidate. No acceptance tag was created.

## Delivered boundaries

| Area | Implementation | Validation |
| --- | --- | --- |
| C | Trip A/B, app odometer, manual start/stop/reset, explicitly armed automatic detection, aggregate persistence, paused recovery, last 20 trips, delete | PARTIAL: pure calculation tests pass; recording service and physical recovery not tested |
| D | Runtime discovery, gravity/linear acceleration or fallback, 25 Hz sampling, separate forward-axis selection, stationary bias calibration, stale/tilt invalidation | PARTIAL: axis math tests pass; physical calibration not tested |
| E | Calibrated lateral/longitudinal g, combined magnitude, bounded 20-point trail, unavailable state | PARTIAL: UI installed; credible dynamic measurement not tested |
| F | Public GNSS/battery/thermal/memory/network and existing receiver diagnostics, runtime capabilities dialog | PARTIAL: system screen and GPS fix observed; all values not independently calibrated |
| G | Manual day/night, ambient hysteresis and delayed transitions, local preferences, dashboard-only fade | PARTIAL: manual palettes displayed; pure policy tests pass; actual light transitions not tested |
| Optional elevation gain/loss and CSV | NOT IMPLEMENTED | Explicitly unavailable |
| Video/parking inference | No change | Video remains disabled under uncertainty |

Architecture uses existing Kotlin/Views, native Android APIs and private JSON/preferences. No new framework, database or dependency. TelemetryStore owns GPS state and trip calculation independently of panels. Explicit trip recording owns a separate non-exported location foreground service with Stop notification, no boot restart or background location permission. Motion/light listeners and rendering stop when dashboard is hidden/backgrounded. History is bounded. No route coordinates, external telemetry or cloud storage. Device identifiers and raw private logs are excluded from this report.

Detailed design: [trip engine](11C-TRIPS.md), [motion](11D-MOTION.md), [g-force](11E-GFORCE.md), [system](11F-SYSTEM.md), [appearance](11G-APPEARANCE.md). Owning source is under `upstream/drivehub-004/app/src/main/java/com/andrerinas/openheadunit/aap/`: TelemetryStore, TripEngine, TripRecordingService, DashboardMotion, MotionMath, DashboardDiagnostics, AppearancePolicy and SensorDashboard. A separate Sensors launcher entry reuses the same global bar and supports phone-independent access. It does not create another receiver. Existing automatic receiver connection can still foreground projection after launch; use its Sensors selector in that case.

## Build and tests

GMS-free Github debug APK, versionName 4.2.3 / versionCode 134 (upstream application version retained; project milestone is 0.0.11G). File: `upstream/drivehub-011g-debug.apk`. SHA-256: `bb6318e6eef759647797a52e566ec44326b0a271f6570d12daa67cb3564025d3`. Existing reference Open Headunit remains installed and untouched. No firmware, launcher default, connection or audio setting was changed. Trip recording and automatic monitoring were left off.

PASS: offline assembly and 19 selected JVM tests: TripEngineTest 2, MotionMathTest 2, AppearancePolicyTest 2, TelemetrySimulationTest 2, NightOverlayStateTest 6, DriveHubGuidanceTest 5. This is not a full-suite pass. Previously documented host/JNI and CarPlay shutdown suite failures remain outside this candidate's claim. PASS: ordered patch replay reconstructs the derivative source from the pinned upstream tree. No signing material is tracked.

Integration hardening also avoids duplicate held-fix trip accumulation, restores AtomicFile backups, invalidates cached motion immediately, caches view sections instead of rebuilding buttons every second, and gives the standalone entry immersive layout without changing the receiver canvas.

One standalone launch-theme crash was found on-device and fixed by assigning the existing AppTheme. Final launch is retested below. A system crash buffer also contained earlier vendor GNSS SUPL crashes, preceding the candidate installation; these are a ROM/vendor limitation requiring observation, not attributed to this app. No firmware workaround was attempted.

## Physical smoke observations

Replacement installation succeeded without uninstalling either application. Standalone Sensors activity opened; Drive/Trip/System and manual day/night controls rendered. GPS acquired a fix, horizontal/vertical/speed/bearing accuracy and satellite counts appeared. No location switch, recording or calibration was automatically enabled by testing. G-force stayed unavailable; this does not establish sensor failure or successful calibration. Native SensorManager inventory and listeners exist, but reliable values need owner calibration and practical verification. Runtime listing includes BMI320 accelerometer/gyro, MMC5603 magnetic sensor, dual light, gravity, linear acceleration, rotation/game vectors; no pressure sensor identified. Availability is not accuracy certification. The System capabilities dialog is the runtime per-sensor details source.

Local six-screen captures: `graphics/review/0.0.11G/` (ignored because current navigation may appear in the toolbar). These are candidate evidence, not replacements for the accepted A reference images.

Before candidate: process PSS 108213 KiB, RSS 150156 KiB, swap PSS 43866 KiB; battery 73%, battery temperature 23.9°C. Candidate after standalone screen/palette switching: PSS 156787 KiB, RSS 230632 KiB, swap PSS 16946 KiB; battery 74%, battery temperature 23.6°C on USB. Contexts and warm-up differ: these snapshots cannot prove or disprove a regression. Standalone warm launch TotalTime 136 ms / WaitTime 157 ms for the themed build. Final immersive build launch: TotalTime 177 ms / WaitTime 196 ms. CPU, projection latency, power draw, sustained memory growth and measured frame loss: NOT TESTED. Do not treat successful assembly or static screenshots as a performance GO.

Stored configuration is Native / Wi-Fi Direct, FPS 30, Audio Sink disabled. Source maps stored resolutionId 3 to 1080p, while owner describes 1440p (ID 4). Leave this discrepancy for review; do not silently change the working configuration. The System panel labels configured and observed fields separately. Projection returned following replacement installation, and the Sensors panel could be opened over it. This is a brief smoke observation, not a sustained continuity or audio validation. A diagnostics defect found during this check used the transient Connected state instead of the active TransportStarted state; it was corrected without changing receiver behavior.

## Owner evaluation

Perform interactions stationary. Open the existing Sensors selector, or the new **DriveHub Sensors** launcher entry without a phone.

1. Select **Live tablet GPS** through the source control. Review Drive, Trip and System; unknown/stale data must stay visibly unavailable. Simulated scenarios are debug-only and explicitly labelled.
2. Trip: **Start / Resume**, switch panels and return; elapsed time should continue. **Stop**, reopen the app and check saved totals. Recovered interrupted recording must be paused until explicit Resume. Use Trip options for automatic monitoring thresholds, Reset B and Delete all journeys. Monitor the Stop notification and verify no recording after Stop. Reset A and deletion require confirmation. Coordinates are never saved.
3. G-force: long-press the source control or use System → Sensor capabilities / Calibration. With the tablet mounted and stationary, choose the physical vehicle-forward direction separately, then hold still for three seconds. A vertical forward hint is rejected. Verify signs later with a passenger observing; re-calibrate after every remount, including yaw changes. Unavailable data must never be treated as calibrated zero. Do not manipulate the dashboard while driving.
4. Appearance: review Day and Night, then Automatic. Sustained ≤20 lux selects night, ≥80 lux selects day after ten seconds; alternate preset ≤10/≥120 lux delays twenty seconds. Short changes/intermediate light must not toggle. No brightness or receiver restart is expected.
5. System: scroll all sections and open Sensor capabilities. Verify battery temperature is labelled as battery, configured resolution is distinct from decoder output, unsupported diagnostics say unavailable. Bluetooth adapter state does not establish the phone-to-car audio route.
6. Reconnect Native Wi-Fi Direct using the existing working settings. Compare map drag/pinch response and audio with baseline; switch all panels repeatedly. Check continued projection, media/guidance toolbar and explicit recording across panels. This is pending owner validation.

Optional route recording is absent. Automatic detection means moving/stationary thresholds, never proof of parked state. Phone calls, Volvo audio, permission denial, process kill recovery, screen-off recording, reboot, sustained use and actual light/motion calibration remain NOT TESTED for this candidate.

## Reproduction and rollback

The ignored original clone and derivative clone are intentional. Parent Git stores patches. Apply to a fresh worktree at upstream `dd8e61c35234540858d68d0801ea8a129007ff7c` in this exact order (lexical ordering is insufficient):

`0004-drivehub-identity`, `0005-remove-play-services`, `0007-toolbar`, `0009-live-guidance`, `0009a-validation-repairs`, `0009b-navigation-stability`, `0010-live-media`, `0011a-sensor-visual`, `0011b-native-gps`, `0011b-location-switch`, `0011c-trip-computer`, `0011d-motion-engine`, `0011e-live-gforce`, `0011f-system-diagnostics`, `0011g-automatic-appearance`, `0011z-integration-stability` (all under patches/, suffix .patch).

Build GithubDebug with Java 17 and the documented SDK/NDK toolchain. Keys remain outside Git. To roll back, first Stop recording, preserve this candidate worktree and create a separate worktree from parent v0.0.11B. Reconstruct only its documented patch set and install that signed APK over DriveHub with the same private debug key; do not uninstall or clear app data. Earlier software ignores new private aggregates. Obtain device-change scope before an actual rollback. No rollback performed in this batch.

Primary references: [native sensors](https://developer.android.com/develop/sensors-and-location/sensors/sensors_overview), [motion sensors](https://developer.android.com/develop/sensors-and-location/sensors/sensors_motion), [position sensors](https://developer.android.com/develop/sensors-and-location/sensors/sensors_position), [Location](https://developer.android.com/reference/android/location/Location), [GNSS status](https://developer.android.com/reference/android/location/GnssStatus), [BatteryManager](https://developer.android.com/reference/android/os/BatteryManager). They document APIs, not this ROM's reliability.

Original candidate decision (30 December): ready for owner evaluation; physical acceptance pending at that time. Superseded by the overall owner acceptance recorded above. Detailed test limitations remain. Stop before H pending explicit approval.
