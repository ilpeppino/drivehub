# Feasibility at the stable pin

Prefer a small UI patch inside an independently identified receiver fork for owned screens. A hard requirement for a bar over external Brave remains unresolved across all options.

|Criterion|1 · Fork|2 · New host with extracted code|3 · External launcher|
|---|---|---|---|
|Initial effort|Moderate, identity and dependency audit first|High, reconstruct transport, preferences, service and surface wiring|Low for launch, high for context|
|Projection risk|Lowest change to integrated pipeline if geometry validated|Highest regression risk at decoder and lifecycle boundaries|Existing binary baseline, limited control over background transitions|
|Persistent bar|Owned projection and panels|Possible after reintegration|Lost when receiver takes foreground|
|Navigation|Internal snapshots|Port handler and session retirement|Signature gate or supported targeted copy|
|Media|Internal AA feed subject to phone|Port callbacks and key routing|Conditional active session access with consent|
|Switching panels|Keep surface attached, verify continued feed|Must implement retention|External activity may stop or lose surface|
|Android 17|Test target 36 on 37, service types and visibility|Same plus new manifest|Test intents, background starts and installed version|
|GMS-free|Remove Nearby and audit dependencies|Exclude Nearby paths and verify graph|Installed app reportedly runs, binary dependencies unknown|
|Licence|AGPL derivative|Treat integrated AGPL code as covered|Independent API client can remain separate, review copied contract code|
|Updates|Rebase narrow patches|Manual reconciliation across extracted code|Track public contract changes|
|RAM and CPU estimate|One decoder and panel cost|Similar if single pipeline, duplication risk|Extra launcher process, possible surface restart|

No benchmarks. Compare PSS, CPU, frame times and thermal behavior under identical sessions. The contract is a library. The receiver lives inside the app module with service, settings, generated messages and native coupling.

## Build evidence

Root settings.gradle.kts and app/build.gradle.kts define :app and :contract. Use README.md's ./gradlew :app:assembleGithubDebug only in a future disposable build copy after toolchain approval. Gradle 8.14.4, AGP 8.13.2, R8 9.1.57 and Kotlin 2.4.20. Java and Kotlin bytecode target 8 with desugaring. Debug workflow uses JDK 17, android-ci.yml uses 21. Match CI for reproducibility. Compile and target 36, github minimum 16, playstore 21. Use pinned NDK and CMake in the environment report. Keep namespace com.andrerinas.openheadunit separate from installed ID com.andrerinas.headunitrevived.

app/src/main/cpp/CMakeLists.txt builds hur_aaudio, hur_xyauto, usbhelper, hur_soft_video and hur_time_stretch. jniLibs ships libusb1.0 for ARM32/64 and x86/64, FFmpeg avcodec, avutil and swscale for ARM32/64. Verify native provenance, packaging and page alignment before reuse.

Runtime declarations include AndroidX activity, media, fragments, navigation, lifecycle, startup, multidex, RecyclerView, Core and AppCompat, Material, protobuf-java, Bouncy Castle, Conscrypt (github 2.5.3, playstore 2.6.1), Glide, ZXing, DexMaker, Shizuku and libsu. Exclude privileged features. JUnit, Mockito, Robolectric and coroutine tests support local checks. Both flavours declare play-services-nearby 19.3.0. Remove dependency and reachable references in a future fork, inspect merged manifest and resolved runtime graph. Native Bluetooth then P2P or receiver hotspot differs from phone tethering. Identify the owner's actual working mode before selecting transport.

[Upstream licence](https://github.com/andreknieriem/open-headunit/blob/v.4.2.3/LICENSE) and COPYRIGHT_MICHAEL_REID_GPLv3AFFERO.txt must travel with derived work. Preserve notices, mark modifications and dates, provide corresponding source when conveying covered binaries and offer modified source to remote interacting users under section 13 where applicable. Review bundled third-party terms separately.

## External applications

Use a user-triggered ACTION_VIEW with HTTPS and a verified Brave package, handle unavailable handlers. A browser owns its task, recents and possible picture-in-picture. Cross-app embedding needs target cooperation. No Brave opt-in established. Even launch gating cannot revoke playback on motion. Keep the selector disabled. See [Android embedding](https://developer.android.com/develop/ui/views/layout/support-multi-window-mode/activity-embedding) and [web intents](https://developer.android.com/guide/components/intents-common#Browser).

An optional phone notification listener with explicit user access could enumerate active sessions, select an allowlisted package and relay supported MediaController transport actions and minimal metadata over an authenticated paired local channel. Require user-started connectivity, replay protection, expiry and revocation. Avoid notification content and audio transfer. Inactive apps may require manual launch. Validate radio identity, session publication, hotspot isolation and background restrictions. See [MediaSessionManager](https://developer.android.com/reference/android/media/session/MediaSessionManager).
