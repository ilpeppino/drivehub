# DriveHub 0.0.13R · Accepted A8 bench baseline

31 December 2026 · Installed debug candidate matched the digest below. Owner confirmed stationary off-vehicle placement and clear synchronized audio. The missing host left evidence UNKNOWN. Starting a8/host.py over the existing reverse alone changed DISCOVERY to NON_VEHICLE PLAYBACK with one browser and one monitor. No rebuild or reinstall.

PASS · Home, existing Den haag results and loaded thumbnails, watch selection, 1280-wide stream, pause at 7.99 s held across UI inspection, resume to 10.32 s, seek to 45 then 49.8 s, fullscreen true then false, toolbar Back restored scrollY 350 and matching leading results. Radio active restricted selection to discovery and closed the browser on attempted watch. After radio stop and reselection video reached 2.92 s and 77 frames. Stopping host returned to UNKNOWN DISCOVERY on results. Leaving for projection showed INACTIVE with zero views and monitors and zero debugging targets. Projection TCP 5288 established. Host and reverse removed, temporary debugging forward removed. No duplicate observed.

NOT TESTED · Live Maps content, new query typing, projection resolution or FPS, route identity, VLC, sensors and release runtime. Earlier candidate observations follow.

## Baseline and trace

Outer master at 49762b2f914b154559ab21551c9b5f4af7f9e0e6 (v0.0.13-youtube-bench), following 2ef0b1f and 5d86c0a. Only untracked IDE metadata at entry. Derivative based on dd8e61c with local changes. Before edits, branch checkpoint/013r-start and Git blob refs/checkpoints/013r-sources (505c4769e047074623f7f49272868c0c48e5382b) captured the outer baseline and derivative app/src plus app/build.gradle.kts. No candidate commit or tag before acceptance. Patch SHA-256 d069c21c5f97dad7ec43e8f25909293ebebe71d3b802988a455185a73f9a85f0.

The policy already had a mode enum. The access object combined evidence, visibility, WebView availability and radio. The old panel hardcoded availability, sampled discovery on entry and captured it in a permission lambda. WebView used that immutable flag for requests, navigation, label and custom view. Its 200 ms check short-circuited evidence in discovery. Revoking playback closed the browser and requested retry. The old test failed at the still-visible lock after stopping radio with simulated Park. On the tablet the installed baseline also displayed a stopped-session retry. Its cause was not established.

The policy file owns URL validation, placement and evidence, access, provider interface and search-return checks. The attached view must have a valid display. Debug can receive the existing short-lived default-display heartbeat. Release denies that source. Shielded placement or confirmed Park retain their original predicates. Production defaults supply neither. Speed never grants access. Both build-specific session files and the existing Gradle configuration were inspected and retained.

## Changes and transitions

Before and after, excerpted from the derivative

```kotlin
val discovery = authorization.evidence(this) == VideoEvidence.UNKNOWN || radioActive()
```

```kotlin
val mode: VideoMode
        get() = when {
            !visible || !webAvailable -> VideoMode.INACTIVE
            evidence == VideoEvidence.UNKNOWN || radioActive -> VideoMode.DISCOVERY
            else -> VideoMode.PLAYBACK
        }

    val allowed get() = mode == VideoMode.PLAYBACK
```

- VideoPolicy.kt maps all inputs to one mode. Reason precedence remains evidence first. The legacy Boolean matched the matrix before consolidation.
- DriveHubBar.kt forwards the existing radio observer. Its existing screen selection, activity pause/resume and Android Back paths continue through VideoPanel.kt. The panel combines selection, attachment, visibility, focus, evidence and radio. One scheduled 200 ms check covers expiry and search capture because evidence lacks reliable push notifications. Transition logs under DriveHubVideo report state, previous mode, reason, focus, owned browser and scheduled monitor counts and last generic error. Counts describe panel ownership, not native renderer memory.
- From inactive, either active mode opens one verified browsing destination. Discovery upgrades in place and hides the lock. A downgrade destroys the media context, exits fullscreen and opens a discovery browser at a safe page. Both exits destroy the browser and cancel the monitor. Same-mode refresh keeps the session. A saved watch URL never becomes a resume command.
- VideoWeb.kt enforces supplied mode on the UI thread and exposes a volatile snapshot to request interception. Existing gesture requirement, media filters, site restrictions and controls remain. Back first handles fullscreen, then a saved results page, then browser history. Result URL and offset live in panel memory across recreation. A8 initially reset to the top. Restoration now tolerates canonical URL changes for the same query and retries during layout. Live result ordering can change. Destroyed sessions ignore late history, restoration and failure callbacks. Stale callbacks and background-thread visibility were static risks, without independently confirmed baseline crashes.
- VideoPanelTest.kt covers the regression, all 32 input combinations, evidence and radio flips, visibility, fullscreen Back, repeated entry/exit, single browser ownership, restoration and late callbacks. Robolectric uses simulated inputs and a shadow browser.

## Evidence

- PASS · Baseline focused Gradle selection succeeded after pointing both SDK variables at the existing SDK. PASS · Final 86 focused tests including 12 panel tests, zero skips. Offline :app:testGithubDebugUnitTest with --tests '*Radio*Test' --tests '*VideoPanelTest' --tests '*Dashboard*Test' --tests '*Guidance*Test'. PASS · :app:assembleGithubDebug. Existing D8 navigation warnings.
- FAIL · Isolated full suite 7,644 total, 7,626 passed, 16 failed, two skipped. All failing names reproduced on checkpoint sources in a 49-test comparison. An earlier overlapping report write was excluded. No new failing name. See list below.
- PASS · Same Android debug certificate, package and version. Baseline upstream/a8-integrated013.apk SHA-256 f76f8a62e198298e702d4785f850a09905ddfee9b4eff824251c1533ea581f94 matched installed before replacement. Candidate upstream/drivehub-013r-debug.apk version 0.0.13 code 137 SHA-256 94455d0d61d05284721100f1f12b89f746d601a834cdf13a3b68b4b061ee159c matched installed base.apk after in-place update. No application data clear.
- PASS · A8 wireless projection reconnected. Maps visible, YouTube locked home, native search, real thumbnails/titles, Radio playing then stopped, lock maintained with unknown evidence, tab switching and toolbar Back to projection. Logs showed one view and one monitor on entry and zero of both on exit.
- PARTIAL · Scrolled query returned below the top after tab recreation. Result order changed. Exact watch-to-results offset pending. Android Auto returned visibly. No sustained latency measurement.
- NOT TESTED · Authorized playback, audio and controls, fullscreen, physical authorization changes, watch Back, sustained CPU/memory/thermal performance, pinch/zoom, actual negotiated resolution and frame rate, VLC playback and live sensors. No new interlock or privilege. No stationary off-vehicle confirmation available during testing.

## Owner checklist

- [ ] Stationary off-vehicle only, verify authorized evidence independently. Confirm selection is required after unlocking.
- [ ] Start radio during authorized playback and verify immediate stop. Stop radio and verify unlock without reentry or autoplay. Repeat with evidence revocation, focus loss and tab changes.
- [ ] Verify play, pause, seek, audio, fullscreen exit via both Back paths, exact results scroll, Forward, Reload and Home.
- [ ] Cycle screens and check DriveHubVideo counts. Check sustained projection, Wi-Fi Direct, Maps pinch, 1440p/30 FPS, disabled audio sink, VLC, radio, sensors, CPU, memory and temperature.
- [ ] Record acceptance or defects before tagging.

## Rollback

With projection stopped on the bench, from repository root run `adb install --no-incremental -r upstream/a8-integrated013.apk`. Verify the installed base.apk against the baseline digest above. The version code is identical. In upstream/drivehub-004 run `git apply -R --check ../../patches/0013r.patch` then `git apply -R ../../patches/0013r.patch` if clean. To recover the checkpoint separately, pipe `git cat-file blob refs/checkpoints/013r-sources` into `tar -xf - -C <empty-directory>` from the outer repository. Preserve any subsequent edits.

## Reproduced failures

- CarPlayNativeManagerTest > aWholeSessionRunsFromAttachToUserExitAndClosesInOrder FAILED
- ConscryptInitializerTest > theProviderBuiltDirectlyCarriesTheNameTheTlsSessionAsksFor FAILED
- FrameworkRestartWatchTest > a boot broadcast in the process that wrote the mark leaves it FAILED
- FrameworkRestartWatchTest > a phone back before the boot broadcast does not hide the restart FAILED
- FrameworkRestartWatchTest > a phone on the group is marked with this process and time FAILED
- FrameworkRestartWatchTest > a restart raises the record once for the two boot broadcasts FAILED
- FrameworkRestartWatchTest > a vendor wake broadcast leaves the mark FAILED
- FrameworkRestartWatchTest > only a session still live after the window retires the record FAILED
- FrameworkRestartWatchTest > the boot broadcast after a restart spends the mark FAILED
- LockdownClientTest > aNewiPhonePairsWaitsForTrustThenOpensTheCarkitService FAILED
- LockdownClientTest > aRecordTheIphoneRejectsIsReplacedByAFreshPair FAILED
- LockdownClientTest > aSavedRecordIsReusedAndNoPairGoesOut FAILED
- LockdownClientTest > aSecondOpenWorksAfterTheFirstClosed FAILED
- LockdownClientTest > aServiceEngineThatCannotBeMadeLeavesNoServiceStreamOpen FAILED
- SystemUIInsetsTest > classMethod FAILED
- ToastUsageTest > no source file raises a toast without going through ToastUtils FAILED
