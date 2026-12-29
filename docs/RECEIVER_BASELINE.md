# 0.0.6 · DriveHub receiver checks passed

Host preflight passed. After USB reconnection and explicit approval, installed the checksum-matched APK on SM-X200 API 37. DriveHub cold launch reached OnboardingActivity in 3663 ms with AapService running. No runtime permission grants or settings edits performed. Open Headunit 4.2.2 and DriveHub 4.2.3 had distinct app IDs. Quickstep remained the HOME handler.

Candidate dev.drivehub 4.2.3 code 134, target SDK 36. APK signature v1/v2 verified. Ten ARM64 libraries packaged. SHA-256 19f88f0611bf92764771d78dd0a378ece8e441e08decc19113ed89306bb40e1a. Phase 0.0.5 patch reverse check passed.

Use the [test plan](TEST_PLAN.md) while stationary. Owner confirmed Headunit Server wireless mode over the phone hotspot. Projection and audio results below are owner observations. Record stock first and run one receiver at a time. Stop if the stock configuration would need changes.

|Observation|Stock|DriveHub|
|---|---|---|
|Wireless mode and first frame|Dashboard visible|Dashboard visible|
|Ten reconnects, stalls and foreground changes|Pending|10/10 hotspot off/on cycles reconnected automatically within 30 seconds with USB unplugged and server running. Owner reported no stalls, manual intervention or foreground changes.|
|VLC, radio, guidance and resume over phone-to-Volvo Bluetooth|Pending|VLC, steering wheel pause/resume, radio takeover and navigation audio recovery passed|
|Coexistence and launcher preservation|Installed, HOME preserved|Installed, HOME preserved|

With the phone server stopped, projection failed as expected. With the server running, manual Wi-Fi connect succeeded with USB attached. Unplugged, automatic projection returned within 30 seconds. USB causality remains unverified. Radio paused VLC. Guidance interrupted or reduced VLC audio and normal playback returned afterward.

Individual timings were not collected. Stock reconnect and audio comparisons remain pending. Phase 0.0.7 awaits approval.
