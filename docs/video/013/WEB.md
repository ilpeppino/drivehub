# 0.0.13 website candidate · PARTIAL

Supersedes DISCOVERY.md configuration. Previous 79 passes, discovery signer match, emulator search, titles, thumbnails, selection, streaming, pause/resume and network recovery remain historical. The previous installed tablet reached HTTP 200 alongside projection and switched screens. Intermediate native discovery APK skipped on tablet.

## Build and rollback

Derivative checkpoint/013-before-web c6aa008 and checkpoint/013-web 4406712. Apply patches/0013-web.patch after the discovery patch. Use REPORT.md focused command. PASS 80 tests including six VideoPanelTest cases, 0 failures. Updated selector expectations and added browse route test. Catalog moved to test sources. Offline and missing provider UI, renderer crash and media races lack dedicated automated coverage. Existing D8 navigation warnings persist.

Installed upstream/web013-tablet.apk GithubDebug 137 SHA256 e2d4ed320a0a2436aeae203e33aa6248977a43dba596ad4174fd3ddd9877b143 matches installed base. apksigner verified SHA256 certificate b4ba6ec9417a880391ac1396c5aaa7d18ad4ad083ba8e1dd8f97c6fe0e9dff99 matching original tablet build. To roll back end projection while stationary, adb -d install --no-incremental -r upstream/drivehub-013-tablet-debug.apk and verify installed base SHA256 b931beadd668fa3c465b57d555ba295e9ab4192791190e6df6332a65063c6013. Preserve app data. No acceptance tag.

## Architecture

DriveHubBar embeds VideoPanel with VideoWeb using system WebView, standard identity, JavaScript, DOM storage, first-party cookies, gesture media, TLS defaults, no mixed content, file/content access or JS bridge. Official mobile home, site search and history. Last safe URL survives tab switches in memory, destroying browser on leave. Scroll and full history across switches are not retained. Errors offer retry. Brave remains manual external only because lifecycle control ends there. Consent redirects outside allowlist may fail.

Unknown placement or active radio uses browsing mode. Allowlisted paths, history checks, blocked media hosts, range and media requests and denied custom views reduce preview risk. WebView request filtering cannot prove containment of all inline, cached or future formats. No driving clearance. Watch sessions require trusted Park or isolated passenger evidence, visibility, focus and inactive radio, monitored every 200 ms. No trusted deployment source or speed override. Android manages focus. Phone audio independent. Bench only via external init script, emulator model guard, HTML video telemetry every two seconds (time, paused, height, muted, volume, tracks, fullscreen, drops, readiness). Keep separate from tablet signing.

## Acceptance checks

- PASS A8 WebView 158.0.8127.92 home without credentials, nature suggestions and results, lock on thumbnail, radio ready, sensors, restored results and return to projection. First build lost typing to projection. Final build routes printable WebView keys locally. Install interrupted projection, Maps returned and TCP 5288 stayed established through tab changes. No projection settings changed.
- PARTIAL one results sample alongside projection 38.4% process CPU, 235852 KiB PSS, thermal status 0 after switching. No sustained tablet playback measurements. BLOCKED driver video. Passenger provisioning NOT IMPLEMENTED.
- PASS separate emulator bench PBS nature playback, pause at 44.48 seconds and resume, seek to 93.63 during offline stall then recovery to 96.64. Short samples at 480p (10 cumulative drops at 48.49s), 720p (20 at 58.41s), 1080p (25 at 8.61s after reload). Counters reset on quality change. No sustained rate inference. Production emulator install PASS, onboarding blocked direct projection test.
- NOT TESTED audible output, headphones, Volvo, live radio handoff, captions, fullscreen entry/exit, final bench Back outcome, A/V sync, provider loss, long runs and concurrent streaming with projection. Repeat DISCOVERY.md stationary measurement protocol on isolated equipment. Confirm safety containment before acceptance.
