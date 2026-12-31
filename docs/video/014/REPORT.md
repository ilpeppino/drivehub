# DriveHub 0.0.14 · Development video override

31 December 2026 · The owner authorized the tablet YouTube screen to always allow playback for development purposes, independently of video evidence. This supersedes the earlier parked-video gate for development only. It is not a production or driving-safety approval. Active radio still restricts playback to discovery.

## Changes

- `VideoAccess.mode` in `VideoPolicy.kt` now ignores `VideoEvidence` (including `UNKNOWN`). Inactive is limited to a hidden screen or unavailable WebView; active radio selects discovery mode. The evidence-derived `"Video locked"` reason was removed. The radio reason remains `"Stop radio to continue"`.
- `VideoPanelTest.kt` now asserts that every evidence value allows playback. Evidence changes no longer downgrade or replace an active browser. The revocation and late-callback test uses radio transitions instead of evidence revocation.
- The working agreement, project scope, decision record and roadmap now document the development override. README points to this report.
- App version is 0.0.14, version code 138. Incremental patch: `patches/0014-dev-video.patch` SHA-256 `798f6a4c39ecc0f0c82b0c17ea70d49f10452152364e9f1f6b6c71f296c3c7dc`.
- The A8 benchmark fixture `docs/video/013/a8/host.py` no longer has the 1200-second deadline or socket timeout. It accepts clients and sends the heartbeat indefinitely until the client disconnects.

## Verification

- PASS · Focused Gradle run: 86 tests, zero failures, errors or skips. Selection: `*Radio*Test`, `*VideoPanelTest`, `*Dashboard*Test`, `*Guidance*Test`. `VideoPanelTest` includes 12 passing tests.
- PASS · `:app:assembleGithubDebug` successful. Existing D8 navigation warnings only.
- Built artifact: `upstream/drivehub-014-debug.apk` (ignored), SHA-256 `b08de470f087647536bb3df088eaa87db6ec708f4b9b4487f4d816871ce39b4b`.
- NOT TESTED · No device install, physical playback, release build or driving test was performed for this milestone.

## Rollback

From `upstream/drivehub-004`, check and reverse the incremental patch:

    git apply -R --check ../../patches/0014-dev-video.patch
    git apply -R ../../patches/0014-dev-video.patch

The previous accepted app candidate is `upstream/drivehub-013r-debug.apk`. Revert the outer repo rule and documentation changes with Git if the development override is withdrawn.
