# Host snapshot · 2026-12-29

PASS indicates detection. Build readiness fails on the NDK. Follow-up detection after owner installation. No build executed.

|Probe|Result|Observation|
|---|---|---|
|sw_vers, uname, sysctl|PASS|macOS 27.3.1 (26C91), arm64, Apple M4, 10 logical CPUs|
|RAM, vm_stat|PASS|16 GiB physical, 7155 free pages × 16 KiB ≈ 112 MiB immediately free, 270416 inactive pages ≈ 4.13 GiB, reclaimability varies|
|df -h .|PASS|42 GiB available on workspace volume|
|java -version, java_home -V|PASS|Temurin 17.0.19+10 ARM64 only. CI JDK 21 absent|
|Android Studio|PASS|2026.2 in ~/Applications, bundled JBR 25.0.4.1. Secondary SDK at ~/Library/Android/sdk has no ndk directory|
|ANDROID_HOME|PASS|/Volumes/DevSSD/android-sdk, platforms 35, 36, 36.1. API 37 absent, upstream compiles against 36|
|Build tools|PASS|34.0.0, 35.0.0, 36.1.0, 37.0.0. CMake 3.22.1|
|NDK|FAIL|23.1.7779620, 25.1.8937393, 26.1.10909125, 27.1.12297006 installed. Missing 29.0.14206865|
|Gradle|PASS|Wrapper 8.14.4 present, standalone absent. Execution NOT TESTED|
|Git|PASS|2.54.0, clone succeeded|
|ADB|PASS|Homebrew 1.0.41 / 37.0.0-14910828. Host daemon started, adb devices -l now lists one authorized USB tablet, SM_X200 gta8wifi|
|Tablet and phone runtime|NOT TESTED|See [0.0.2 inventory](COMPATIBILITY_INVENTORY.md) for subsequent device probes. OS, installed version, sensors, projection and audio are owner context or pending checks|
|Build|PASS|[0.0.3 debug build](BUILD_BASELINE.md) added Platform 34. Tests and profiling pending|
