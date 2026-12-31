# DriveHub · 0.0.14 development video

[0.0.14 development video override and tests](docs/video/014/REPORT.md)

The owner authorized the tablet YouTube screen to always allow playback for development purposes, independently of video evidence. Active radio still restricts playback to discovery. This is not a production or driving-safety control.

[0.0.13R accepted YouTube bench baseline](docs/video/013r/REPORT.md)

## Earlier baseline · 0.0.12 tablet radio

[Install, architecture and parked validation](docs/radio/0.0.12/VALIDATION.md) · [Screens](docs/radio/0.0.12/SCREENS.md) · [Automated evidence](docs/radio/0.0.12/TESTS.md)

Tablet playback accepted on 31 December 2026 (v0.0.12). Vehicle audio and sustained projection checks remain open. The accepted 11G derivative plus patches/0012-tablet-radio.patch builds the accepted tablet version. Historical prototypes are archived under patches/history and excluded from active patch replay.

[Sensor C–G candidate and evaluation guide](docs/telemetry/11CG-VALIDATION.md)

[Validation report and decision](docs/VALIDATION_0.0.9.md) · [Guidance evidence](docs/LIVE_GUIDANCE.md)

[Toolbar and projection checks](docs/TOOLBAR_PROTOTYPE.md)

[Play Services removal and verification](docs/PLAY_SERVICES_AUDIT.md)

[DriveHub identity and build verification](docs/IDENTITY_ISOLATION.md)

[Verified upstream build](docs/BUILD_BASELINE.md)

Personal Android infotainment application derived from Open Headunit. Start with [scope](docs/PROJECT_SCOPE.md), [feasibility](docs/FEASIBILITY_REPORT.md) and [decisions](docs/DECISIONS.md). See the [roadmap](docs/DEVELOPMENT_ROADMAP.md), [architecture](docs/ARCHITECTURE.md), [test plan](docs/TEST_PLAN.md), [environment](docs/ENVIRONMENT_REPORT.md) and [source map](docs/UPSTREAM_CODE_MAP.md).

[0.0.2 tablet inventory and coexistence matrix](docs/COMPATIBILITY_INVENTORY.md)

## Reference checkout

The nested Git clone at upstream/open-headunit is deliberate, ignored and independently tracked. Reproduce in a fresh workspace with

    git clone --depth 1 --branch v.4.2.3 https://github.com/andreknieriem/open-headunit.git upstream/open-headunit
    git -C upstream/open-headunit rev-parse HEAD

Expect dd8e61c35234540858d68d0801ea8a129007ff7c. Keep the checkout read-only. The upstream tree includes keystore.jkc. Never import that file, signing material or credentials into DriveHub. The parent records the revision through this document.
