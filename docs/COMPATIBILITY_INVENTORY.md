# 0.0.2 · Read-only compatibility inventory

29 December 2026. After reconnection adb -d selected one authorized SM-X200 gta8wifi. Read-only results follow.

|Probe|Observed|
|---|---|
|getprop and getconf PAGE_SIZE|Android 17 API 37, unofficial LineageOS 24.0 dated 20261219, arm64-v8a plus armeabi-v7a and armeabi, 4096-byte pages|
|wm size|1200 × 1920 physical, 1920 × 1200 landscape before insets|
|pm list features|GPS, accelerometer, gyroscope, compass, ambient light, Bluetooth Classic and LE, Wi-Fi Direct declared. Sensor accuracy and live readings untested|
|pm list packages and dumpsys package|Open Headunit 4.2.2 code 133 target 36, Brave com.brave.browser installed. No com.google.android.gms entry|
|Receiver service and focus checks|No visible wireless mode. Hotspot topology alone cannot identify the transport. Pending owner observation of the working Wireless Mode label. No private settings accessed|

## Coexistence matrix

Compared v.4.2.3 (version code 134) app/build.gradle.kts, app/src/main/AndroidManifest.xml and contract HeadUnitIntent.kt. Installed 4.2.2 owns the package, signature permission and both provider authorities below. The candidate merged manifest remains unverified.

|Surface|Evidence|Disposition before installation|
|---|---|---|
|Package|com.andrerinas.headunitrevived, distinct from namespace com.andrerinas.openheadunit|Block original ID. Assign independent ID and signing key. Retain class namespace initially|
|Navigation|Fixed com.andrerinas.headunitrevived.permission.NAVIGATION_UPDATE, signature protection|Block duplicate declaration. Rename declaration and contract together. Preserve signature protection|
|Providers|Application ID prefixes .fileprovider and .shizuku|Conditional on new ID and merged dependency authorities. Exclude privileged paths|
|Automation and USB|Fixed com.andrerinas.openheadunit.ACTION_* including ACTION_CONNECT and ACTION_USB_DEVICE_PERMISSION|Separate senders and receivers together. Audit explicit package targeting and legacy key broadcasts|
|Startup|BOOT_COMPLETED, LOCKED_BOOT_COMPLETED, USB_DEVICE_ATTACHED|Disable automatic entry points in candidate before coexistence tests to prevent competing launches|
|Wireless|Separate apps can contend for the same listener and Bluetooth session|Require one active receiver. Confirm working mode before testing|

A build-only trial can proceed independently once the toolchain is ready. Installation remains blocked pending identity isolation and merged-manifest review.
