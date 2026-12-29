# 0.0.4 · DriveHub identity

Build-only pass. The local derivative is upstream/drivehub-004, an ignored independent clone of the README pin. The parent tracks its changes as patches/0004-drivehub-identity.patch. Preserve the upstream AGPL licence and copyright files. To recreate from the repository root with a fresh destination use

    git clone --no-local --depth 1 upstream/open-headunit upstream/drivehub-004
    git -C upstream/drivehub-004 apply ../../patches/0004-drivehub-identity.patch

Follow the [build baseline](BUILD_BASELINE.md) with a fresh private ANDROID_USER_HOME for a separate debug key. This run used the prior temporary SDK and Gradle cache with --offline. Keep signing keys outside Git. The temporary key can expire with its directory. No release signing configured for DriveHub by this patch.

## Evidence

Final :app:assembleGithubDebug succeeded in 40 seconds. aapt confirmed DriveHub, dev.drivehub, 4.2.3 code 134. apksigner verified the APK and its signer differed from the 0.0.3 debug signer. Patch forward and reverse checks passed. Reference checkout clean.

Compared app/build/intermediates/merged_manifests/githubDebug/processGithubDebugManifest/AndroidManifest.xml against the stock 4.2.3 build and [installed 4.2.2 identifiers](COMPATIBILITY_INVENTORY.md).

|Check|Result|
|---|---|
|Package and classes|Independent dev.drivehub ID. Existing com.andrerinas.openheadunit class namespace retained. Launcher shortcuts explicitly target DriveHub|
|Declared permissions|Zero shared names. dev.drivehub.permission.NAVIGATION_UPDATE retains signature protection. Generated dynamic receiver permission follows app ID|
|Providers|Zero shared authorities. dev.drivehub.fileprovider, dev.drivehub.shizuku and dev.drivehub.androidx-startup|
|Automation|No shared com.andrerinas actions. Contract, USB callbacks, service actions and manifest use DriveHub identity. Retarget external automation explicitly|
|Automatic entry|Boot, Bluetooth, Wi-Fi, USB attach, remote control and car key components disabled in manifest. USB attach filter and metadata removed because settings can enable the activity. USB listening defaults off|

48 action names overlap including platform and vendor broadcasts. Manifest checks cannot establish runtime exclusivity. Dynamic listeners, audio focus, radio contention, service restarts and cross-app command routing need separate validation. Run one receiver at a time in future authorized tests. No APK installation, runtime checks or unit tests in this phase. Next approval gate is 0.0.5 removal of Play Services dependencies.
