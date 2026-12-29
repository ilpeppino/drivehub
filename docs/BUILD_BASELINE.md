# 0.0.3 · Upstream debug build passed

Pinned v.4.2.3 at dd8e61c35234540858d68d0801ea8a129007ff7c. Fresh detached shallow clone, Temurin 17, Gradle wrapper 8.14.4, SDK 36, CMake 3.22.1 and NDK 29.0.14206865. Gradle downloaded the NDK into temporary storage under the existing SDK license. The shared platforms symlink allowed Gradle to add Platform 34 revision 3 to the host SDK. Shared NDK maximum remains 27.1.12297006.

For a repeat run use a private writable SDK copy including existing licenses, platforms 34 and 36, build tools and CMake. Set ANDROID_HOME and ANDROID_SDK_ROOT to that copy and GRADLE_USER_HOME to a fresh directory. From a separate clone at the README pin run

    ./gradlew --no-daemon --max-workers=4 :app:assembleGithubDebug

Build succeeded in 172 seconds, 65 tasks executed and one from cache. D8 warned about AndroidX Navigation NavType.Companion.fromArgType. Deprecated APIs and Gradle 9 incompatibility warnings remain. Runtime effects untested.

Temporary [APK](/private/tmp/drivehub003.yoHKxg/src/app/build/outputs/apk/github/debug/com.andrerinas.headunitrevived_4.2.3_debug.apk) and [log](/private/tmp/drivehub003.yoHKxg/build.log) may expire. SHA-256 for this debug output is a99294ddee5055d9e3ef930701eb2bdd62f2dcfd0d70e04eda9e598801825afb. Debug signing may vary across machines.

apksigner verified v1 and v2. aapt confirmed com.andrerinas.headunitrevived 4.2.3 code 134 with arm64-v8a, armeabi-v7a, x86 and x86_64. This package overlaps the installed receiver. Keep it off the tablet. Both source trees were clean. No runtime tests. Next gate is identity isolation and merged manifest inspection.
