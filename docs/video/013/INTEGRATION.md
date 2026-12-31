# 0.0.13 integration candidate · acceptance pending

Preserve fd8147f checkpoint/013-pre-auth and 5d86c0a checkpoint/013-pre-integration. Apply 0013-integration.patch after 0013-auth.patch in the derivative. Reverse with git apply -R ../../patches/0013-integration.patch. The reference clone is separate. Roll back on the stationary tablet with projection stopped using adb install --no-incremental -r upstream/web013-tablet.apk. The pre-update pull matched that file (WEB.md).

The standalone bench already used production VideoWeb. The integrated panel supplies lifecycle, radio and placement gates. PlaybackAuthorization defaults deny both inputs. A trusted installation must provide continuous valid secondary passenger placement or verified Park. No speed dependency or confirmation prompt. There is no configured passenger installation on this tablet.

Toolbar Back previously bypassed custom view dismissal. One WebView history step could stay on watch. Learned Back could also reach projection. The bench had no DriveHub Android Back handler. Exact failing browser history was never captured. The common handler dismisses custom view first, then loads saved results and retries scroll after layout for up to three seconds. Native history remains the fallback. Dynamic results can change, SPA scroll containers and stale history after reload need testing. Search snapshot lives only within a player session.

GithubDebug offline Java 17 REPORT.md selection 82 passed including two new URL/snapshot policy tests, zero skips or failures. No automated real fullscreen coverage. Signed using matching Android debug key. Certificate SHA256 b4ba6ec9417a880391ac1396c5aaa7d18ad4ad083ba8e1dd8f97c6fe0e9dff99. upstream/integration013.apk SHA256 82a4dc329586e0d6247b2e4df566cc82598126a742c6626dca22c25a20410fce verified against installed base after successful in-place update.

Physical R9PT412LR6P. Projection interrupted by update and recovered on port 5288. Search nature rendered titles and thumbnails, selection displayed lock and retained results. Toolbar and No turn guidance visible. Toolbar Back reached home, system Back returned to projected map, zoom changed geometry. Issued zoom out and recenter. No latency or FPS measurement. Bluetooth route name null. Bench retained for further tests.

## Acceptance checklist

- [x] Focused regressions, signing, install and rollback archive verified
- [x] Locked discovery and projected map interaction
- [ ] Trusted passenger installation and revocation, parked playback and repeated fullscreen / watch / scrolled results / projection Back sequence
- [ ] Streaming, controls, captions, position and query across switches, active guidance and network loss/recovery
- [ ] Speakers, headphones, available Volvo route, disconnect/reconnect, focus and both live Radio handoffs
- [ ] Same clip and segment at measured 480/720/1080 for ten minutes each with identical warmup and no seeks. Collect frame rate, codec, decoder and acceleration evidence, total/dropped deltas, stalls, CPU series, PSS, system pressure, thermal, projection response and AV offset. AUTH.md samples differ in duration and interactions. Cause unresolved. No quality cap.
- [ ] Verify native wireless, Wi-Fi Direct, negotiated projection and 30 FPS, disabled sink and map response under load
- [ ] Retire bench after playback verification and obtain owner acceptance
