# 0.0.11A · Visual candidate awaiting tablet acceptance

The owner accepted 0.0.10 and authorized only visual development. Accepted baseline is tag v0.0.10 at ef53001. Baseline rebuild succeeded in 5 s with SHA256 0d15e7d98151fce6b17405e8b41fc6e14c21dd0d3affd31622a9e100d8a82516. The retained APK upstream/drivehub-010-debug.apk supports recovery using the existing signing identity. No reference app or private settings were modified. IDE changes preserved.

Owner's current working configuration is Native, Wi-Fi Direct, configured 1440p, 30 FPS, Audio Sink off, phone directly to Volvo Bluetooth. Owner reports 30 FPS resolved Maps drag and pinch latency. This session could not independently verify settings or measure performance because ADB listed zero devices.

## Implementation and boundaries

Existing Views, Kotlin and canvas drawing. DriveHubBar still controls the same selectors and context. Only the sensor selection opens SensorDashboard, covering the attached receiver surface. Other panels and the contextual guidance/media flow retain existing behavior. No second global toolbar. Sensor page owns Drive, Trip and System navigation and manual day/night controls.

SimulatedTelemetry is the common immutable sample model. TelemetrySimulation produces 15 deterministic scenarios and 61 bounded chart samples with explicit gaps. SensorDashboard uses one selected sample, independent of receiver metadata. No timers, polling, location requests, sensor listeners, database, network or file persistence. Charts draw when the view changes. Real data integration requires approval.

Visual tokens are centralized in SensorDashboard. Night uses graphite #10161c, card #18232c, foreground #edf4fa and accent #66d4e5. Day uses #e6edf2, white cards, #152e3b text and #007b91 accent. Existing 56 dp global toolbar remains. Dashboard uses 20 dp outer horizontal space, 44 dp segments and 48 dp preview controls. Primary gauges receive roughly 49% of the Drive canvas, secondary metrics 17%, and chart the remainder. Trip and System scroll independently. Trip actions display a preview notification and record nothing.

All preview values are marked SIMULATED. Release builds show an unavailable sensor panel instead of the simulated dashboard. Chart gaps remain disconnected. Stationary course is unavailable. Direction is labelled GNSS course. G-force is a simulated illustration, with no calibration claim. System distinguishes configured 1440p/30 FPS from unavailable negotiated/measured values. Battery temperature is labelled. No vehicle odometer, RPM, fuel, outside temperature or parking state is fabricated.

## Scope reconciliation

The previous Sensors panel contained fixed text, not live instruments. Live toolbar title/artist is implemented, while toolbar transport symbols are illustrative. No live controls were added. No standalone sensor entry point exists yet. The initial prototype uses the existing projection activity host. Phone-independent entry and lifecycle integration need a separate approved step without making telemetry depend on the receiver. Real GNSS, trips, motion calibration, runtime capability inventory, automatic light switching and system instrumentation remain NOT IMPLEMENTED.

The prior runtime feature list does not prove sensor quality. A later inventory must use SensorManager.getSensorList and inspect Sensor properties, then validate actual events. See the [official Android sensor overview](https://developer.android.com/develop/sensors-and-location/sensors/sensors_overview). API-level permissions and hardware behavior will be reviewed at their functional gates.

## Validation and visual gate

Baseline build PASS. Candidate tests and APK details recorded below. Device installation, before/after screenshots, actual CPU/RAM changes, long-road toolbar behavior, portrait fallback and actual touch/scroll acceptance are BLOCKED by absent ADB tablet. No screenshots were produced or claimed. Store real Drive, Trip, System screenshots in both appearances under graphics/review/0.0.11A after reconnecting the tablet and obtaining a view free of personal navigation/media content.

On a stationary tablet select Sensors, inspect Drive, Trip and System in Night and Day. Scroll Trip/System to the bottom. Exercise Start/Stop/Reset preview feedback. Use Simulated scenario to inspect all 15 cases, especially unknown speed, stale GPS, absent motion, no phone and low battery. Return to Android Auto and compare pan/pinch responsiveness and audio against 0.0.10. Verify the 1440p/30 FPS settings and Audio Sink off. Capture all six main views after clearing personal route/media content. Explicit visual acceptance is required before 11B. This prototype is not an approved layout baseline.

Candidate githubDebug assembly PASS in 17 s. Thirteen focused tests passed (2 simulation, 5 guidance, 6 session state). Existing Navigation D8 warning persists. Full suite was not rerun. Application 4.2.3 code 134, project candidate 0.0.11A. APK upstream/drivehub-011a-debug.apk. SHA256 0fb3cc75acb02aa3ae633a340929df419ef0f1c0fab9d22acb911910b49a6465. Patch 0011a applies after 0010 and the earlier numbered patches. No accepted visual tag. Canvas instrument labels lack individual accessibility nodes, a known prototype limitation. All real hardware tests remain pending.

## Physical capture session

Installed 0.0.11A in place after baseline checksum verification. Captured six screenshots under graphics/review/0.0.11A, Drive, Trip and System in day and night. Native mode 3, resolutionId 3, fps-limit 30 and Audio Sink false confirmed before installation. Selector navigation and manual theme switching worked during capture. Drive G-force value overlaps BRAKE label, a confirmed visual defect pending correction. Scrolling content and standalone access still need review. The dashboard was left on Drive in day appearance. No visual acceptance claimed.

## Visual acceptance

Owner accepted the visual prototype with “looks good”. Approved visual reference is the installed APK SHA256 0fb3cc75acb02aa3ae633a340929df419ef0f1c0fab9d22acb911910b49a6465, application 4.2.3 code 134, patch 0011a and six screenshots captured in commit 674b6a9. Preserve layout, palettes, typography and proportions during functional integration. The reported G-force/BRAKE overlap remains an open defect. Acceptance does not establish sensor accuracy, projection latency or extended performance. No permission to start 11B inferred.
