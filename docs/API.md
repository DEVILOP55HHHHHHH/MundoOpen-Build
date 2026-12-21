# Mundo SDK — public API reference

All classes live in package **`net_62v.external`**. The rest of the library is
internal (`top.bienvenido.*`) and obfuscated.

Factory pattern: `MetaCore.attachMetaBase(context)` then use the managers.

## MetaCore

| Method | Meaning |
|---|---|
| `getHostContext()` | returns the host application Context |
| `attachMetaBase(Context)` | one-time init (delegates to `MetaActivityManager.initialize`) |
| `registerCoreCallback(Runnable)` | runs after package scanner settles |
| `setProcessLifecycleCallback(IMundoProcessCallback)` | register process lifecycle listener |
| `addServiceInterpreter(String name, String key, InvocationHandler)` | install service IPC interceptor |
| `enableCrashReport()` / `obtainAllCrashLogs()` / `clearAllCrashLogFiles()` | crash reporting under `<cache>/mundo_crash` |

## MetaActivityManager

| Method | Meaning |
|---|---|
| `initialize(Context)` | init |
| `launchApp(pkg)`, `launchApp(user, pkg)`, `launchAppWithSplash(...)`, `launchActivityExistingAppProcess(...)`, `launchExistingApp(...)` | launch apps under the SDK |
| `launchIntent(Intent, user)`, `startService(Intent, user)` | forward intents/services |
| `isAppRunning(pkg, user)` | process check |
| `killAppByPkg(pkg, user)`, `killAllApps()` | terminate apps |
| `finishApplicationActivity(...)` | finish activity in another app |
| `getRunningProcessInfo(user)`, `getRunningAppInfoByPid(pid)` | running-app inspection |
| `acquirePreloadNextProcess()` | preload next child process |
| `broadcastIntentAsUser(Intent, user)` | broadcast under a user profile |
| `setAppProxyUri(...)` | force a proxy URL onto an app |
| `obtainSplashLaunchIntent(user, pkg, ctx)` | intent targeting `MundoSplashLauncher` |

## MetaApplicationInstaller

| Method | Meaning |
|---|---|
| `cloneApp(pkg, user)` | clone an installed app |
| `installAppByPath(path)` / `installAppByPathAndMove(path)` / `installAppsByPath(...)` / `...AndMove(...)` | install from APK path |
| `convertResultToString(int)` | always `"Not Support."` |

## MetaPackageManager

| Method | Meaning |
|---|---|
| `getInstalledPackageInfos()` / `getInstalledApplicationInfos()` / `getInstalledInnerApps()` | inventory |
| `getPackageInfo(pkg)` / `getApplicationInfo(pkg)` | per-app info |
| `resolveIntentActivity(Intent)` / `resolveActivityInfo(...)` / `getLaunchIntent(pkg)` | resolution / launch intent |
| `queryIntentActivities/Receivers/Providers/Services(...)` | queries (as-sandbox) |
| `getInnerAppPackageInfo(pkg, user)` | package info of sandboxed clone |
| `createEmptyUser(pkg, name)` / `createEmptyUserById(pkg)` / `getInstalledUserId(pkg)` / `getInstalledUserName(pkg)` | multi-user (profile) management |
| `cleanPackageDataAsUser(pkg, user)` | wipe sandboxed app data |
| `uninstallAppFully(pkg)` | uninstall incl. sandbox records |
| `isInnerAppInstalled(pkg)` / `isAppInstalledAsInternal(pkg)` / `fixInternalAppAndReinstall(pkg)` | sandbox state |
| `isAppSplashExists(pkg)` / `acquireObtainAppSplash()` / `acquireReleaseAppSplash()` | splash entry presence |
| `waitForBackgroundScanner()` | block until background package scan done |
| `reloadAllApps()` | rescan |

## MetaStorageManager

| Method | Meaning |
|---|---|
| `obtainAppDataDir(pkg, user)` | get DAO dir of a sandboxed app |
| `obtainAppExternalStorageDir(pkg)` | get external dir of sandboxed app |
| `setExternalRootDirectory(path)` | deprecated |

## MetaActivationManager

| Method | Meaning |
|---|---|
| `activateSdk(key)` | activate with a license key |
| `getActivationStatus()` / `getActivationMessage()` | licensing state |
| `changeRemoteServerUrl(url)` | point SDK at a different license/config server |

## IMundoProcessCallback

```java
interface IMundoProcessCallback {
    default void onCreate(String pkg, String user) {}
    default void onCreate(String pkg, String user, String extra) {}
    default void onInitialized() {}
    default boolean shouldInterpretFacebookBrowser() { return false; }
}
```