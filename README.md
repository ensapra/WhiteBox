# WhiteBox

WhiteBox is an Android library that installs and runs APKs inside your own app, without installing them on the system. Each app inside gets its own private folders under your app's storage, so your app can read and write them, for example to back up or sync game saves.

It is a slimmed-down fork of [NewBlackbox](https://github.com/ALEX5402/NewBlackbox), maintained for [Romora](https://github.com/ensapra/romora).

## What it does

- Installs an APK into a private container and starts it like a normal app.
- Redirects each app's data folder and shared storage into your app's own storage.
- Needs no root.
- Runs on 64-bit ARM (arm64-v8a) phones with Android 7.0 (API 24) or newer.

## Use it

Add the modules to your `settings.gradle`:

```groovy
include ':Bcore', ':black-reflection', ':compiler'
project(':Bcore').projectDir = file('WhiteBox/Bcore')
project(':black-reflection').projectDir = file('WhiteBox/black-reflection')
project(':compiler').projectDir = file('WhiteBox/compiler')
```

Add JitPack to your repositories (for FreeReflection), then depend on the engine:

```groovy
dependencies { implementation project(':Bcore') }
```

Start the engine from your `Application`:

```kotlin
class MyApplication : Application() {
    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(base)
        WhiteBoxCore.get().doAttachBaseContext(base, object : ClientConfiguration() {
            override fun getHostPackageName() = base.packageName
            override fun isEnableDaemonService() = false
        })
    }

    override fun onCreate() {
        super.onCreate()
        WhiteBoxCore.get().doCreate()
    }
}
```

Imports come from `com.ensapra.whitebox` (`WhiteBoxCore`, `app.configuration.ClientConfiguration`).

Then install and launch apps:

```kotlin
val result = WhiteBoxCore.get().installPackageAsUser(File(apkPath), 0)
WhiteBoxCore.get().launchApk(result.packageName, 0)
```

The host app must use `targetSdk 28`. The engine reads APKs through a hidden Android parser that newer target levels block.

## Build

```bash
./gradlew :Bcore:assembleRelease
```

You need JDK 21, the Android SDK (API 36) and an NDK. The build uses the NDK in `NDK_HOME` if set.

## Changes from NewBlackbox

- Removed the crash log upload. NewBlackbox sent the device's full logcat to a third-party server on every crash.
- Cut the declared permissions from 226 to 13: network, controllers, sound, vibration, staying awake, notifications and the engine's own service. Apps inside the container can't get more than the host declares.
- Removed the VPN service, the hardware feature requirements and plain-HTTP traffic.
- Removed the demo app, its video and the Telegram build workflow.
- Ships its keep rules to the host app, so R8 release builds keep the engine's framework stand-ins.
- The engine's build file no longer needs values from a root project, so it works as a module in any Android project.
- 64-bit ARM only.
- Log messages in English only.
- Renamed: Java packages are `com.ensapra.whitebox` (engine), `com.ensapra.whitebox.reflection` (reflection helpers) and `com.ensapra.whitebox.jnihook`; the entry class is `WhiteBoxCore`, and the engine's folder, native library and process are named `whitebox`.

## License

Apache License 2.0. See [LICENSE](LICENSE) and [NOTICE](NOTICE).
