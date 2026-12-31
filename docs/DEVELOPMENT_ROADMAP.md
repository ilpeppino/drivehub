# Approval gates

0.0.1 ends with this investigation. Baseline tagged v0.0.1.

1. **0.0.2 investigated, server mode confirmed** — read-only compatibility inventory. With devices available record actual version, package, visible wireless mode, API, ABI, page size, display and sensor availability. Compare manifest identifiers against installed state. Deliver a coexistence matrix and stop. No build or device changes.
2. 0.0.3 — [debug build passed](BUILD_BASELINE.md).
3. 0.0.4 — [build and identity checks passed](IDENTITY_ISOLATION.md). Scope — establish independent package identity and inspect merged manifest.
4. 0.0.5 — [debug dependency audit passed](PLAY_SERVICES_AUDIT.md). Scope — remove tablet Play Services dependency and verify dependency graph.
5. 0.0.6 — [DriveHub receiver and audio checks passed](RECEIVER_BASELINE.md). Stock comparisons pending.
6. 0.0.7 — [toolbar and projection checks passed](TOOLBAR_PROTOTYPE.md).
7. 0.0.8 — [20/20 panel switches passed](TOOLBAR_PROTOTYPE.md#008--panel-continuity-passed).
8. 0.0.9 — [validation on hold](VALIDATION_0.0.9.md). Primary guidance passed. Candidate hardware and regression checks pending.
9. Subsequent independent gates cover media, sensors, optional phone control and parked audio in turn. Video remained blocked pending safety evidence until the 0.0.14 development override below.

Commit and tag each accepted result with its test evidence.

0.0.10 accepted by owner. Disconnect/missing-artist checks deferred. v0.0.10 protects ef53001.

0.0.11A — [simulated dashboard visual candidate](SENSOR_DASHBOARD.md). No functional subphase authorized before visual acceptance.

0.0.11A visually accepted by owner. Six screenshots and installed APK identify the visual baseline. G-force label overlap remains open. 11B awaits explicit approval.

0.0.11B — native GPS candidate built, physical validation pending. See NATIVE_GPS.md. 11C remains gated.

0.0.11B core GPS checks accepted by owner. Remaining validation gaps in NATIVE_GPS.md. 11C trip computer awaits approval.


Owner authorized implementation through 0.0.11G before combined validation. C trip recording, D motion engine, E live G-force, F system diagnostics and G appearance are implemented candidates. See [combined validation](telemetry/11CG-VALIDATION.md). Owner accepted the installed combined candidate on 31 December 2026 ("validated"). Detailed scenario results were not supplied; retain documented validation gaps. Accepted baseline tag v0.0.11G. 11H remains gated. Preserve v0.0.11A visual and v0.0.11B GPS baselines.

## 0.0.12 · Internet Radio

The owner authorized tablet-local playback, superseding the earlier companion approach. The owner accepted tablet playback on 31 December 2026 after selecting This tablet. The installed build 136 matched the recorded APK hash. See [installation and physical matrix](radio/0.0.12/VALIDATION.md). Accepted tag v0.0.12. Vehicle audio and sustained projection checks remain open. Preserve the accepted sensor baseline. YouTube stays on hold until the 0.0.14 development override below.

## 0.0.14 · Development video override

The owner authorized the tablet YouTube screen to always allow playback for development purposes, independently of `VideoEvidence`, parking state or speed. Active radio still restricts playback to discovery. This supersedes the earlier video gate and YouTube hold for development; it is not a production or driving-safety approval. See [report](video/014/REPORT.md). Accepted tag v0.0.14.
