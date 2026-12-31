# 0.0.13 discovery candidate · PARTIAL

Supersedes the selector in REPORT.md. Preserve the earlier 77 passing tests, A8 installed hash match, HTTP 200 alongside wireless AA, successful Maps, Radio, Sensors and phone media switching and effective lock as prior evidence only.

Native static results allow discovery with UNKNOWN authorization. The official mobile site can load media and autoplay previews inside the same document. Gesture requirements alone cannot enforce the gate. Use the existing gated WebView for watch pages and authorized keyless website searches. Back leaves expansion then history then returns to the retained grid. Selection indicates a request, never proof of viewing. No trusted deployment input or dedicated passenger hardware. Isolated evidence has no velocity dependency. Active radio denies playback and the existing monitor closes an open player on loss of permission. No automatic radio restart.

## Configuration

Enable YouTube Data API v3 in a Google Cloud project. In YouTube → Settings enter a disposable Android-restricted key scoped to that API and the APK package and signing certificate. Apply loads popular videos or the entered query. Key stays in panel memory, sent via HTTPS header. Forget key clears results. A client key is observable on a controlled device. Use a protected backend for shared credentials. No bundled secret, billing dependency or OAuth. Queries and thumbnail requests disclose usage to Google. Each page consumes project quota, including subsequent search requests. Check actual limits in Cloud Console. Track schema, quota and WebView changes. [Search](https://developers.google.com/youtube/v3/docs/search/list) · [Quota](https://developers.google.com/youtube/v3/determine_quota_cost) · [Videos](https://developers.google.com/youtube/v3/docs/videos/list).

The [IFrame API](https://developers.google.com/youtube/iframe_api_reference) requires client identity and embedding eligibility and supplies no catalog. The site already owns controls and publisher restrictions. NewPipe extraction and Brave external playback cannot guarantee lifecycle containment. See REPORT.md for licensing and navigation caveats. NOT IMPLEMENTED personalized recommendations, history, local bookmarks, category filters and card duration enrichment.

## Physical verification

Compare signer before update. Keep A8 stationary, Native Wi-Fi Direct, 1440p/30, sink off. Check search, thumbnails, channel labels, pagination, bad key, offline retry, screen switching and selected tile retention. With radio playing tap a result and confirm no web player. Repeat stopped at zero speed and with GPS unavailable. Verify no video. Repeat toolbar regression and check projection continuity.

On a separate authorized bench run a known playable clip, check play/pause, seek, time, captions, quality, expanded view and back. Disconnect network, exhaust buffer, reconnect, retry. Check speaker and Bluetooth, radio conflict and focus loss. For each ten-minute run begin at 720p then repeat 480p and 1080p if offered. Record actual resolution and dropped frames from provider statistics, stalls and A/V drift against a sync reference. Sample adb shell top, dumpsys meminfo, thermalservice and projection frame latency before and during runs. Mark unavailable counters explicitly. Never infer streaming from a HEAD response.

## Execution

PASS 79 focused tests (Radio*, VideoPanelTest, Dashboard*, Guidance* selection), GithubDebug build. Local debug install on API 37 emulator succeeded. Tablet re-sign verified against prior signer, SHA-256 8595a5f7f14945a0f081467838612255a3a9bf51e63e784e8fc87d74b72a72df. Tablet update NOT TESTED. Derivative checkpoints checkpoint/013-tree and checkpoint/013-discovery. Apply patches/0013-discovery.patch after prior video patch. No acceptance tag.

PASS emulator website search via injected nature query, real thumbnails, title, duration, selection, changing frames, pause/resume and return to moving picture after loss of default network and restoration with buffering observed. Android recorded stereo 48 kHz audio format. Audible output NOT TESTED. bench.png initial loading, search-web.png and paused/resumed from temporary emulator bench, discovery.png native Robolectric. Reproduce with bench/ sources outside app, Gradle -I pointing at init.gradle with source path adjusted to temporary copy. Use only disposable emulator, adb -e shell am start -n dev.drivehub/com.andrerinas.openheadunit.aap.VideoBench. Excluded from distributed APK.

BLOCKED live native results without project credential, production playback without trusted evidence. NOT TESTED expanded mode, quality, seek, captions, audio overlap, sustained projection, CPU, RAM, thermal, frame loss, sync and throughput. No tablet changes.
