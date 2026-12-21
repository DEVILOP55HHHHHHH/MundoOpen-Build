# Decoded component graph (source: binary AndroidManifest.xml inside the AAR)

Namespace: `top.bienvenido.mundo` — min SDK 21, targets API 34.

## Activities
- `top.bienvenido.mundo.manifest.MundoSplashLauncher` — noHistory, used as splash by
  `MetaActivityManager.obtainSplashLaunchIntent` (extras `mundo_base_string`,
  `mundo_base_bundle`).
- `top.bienvenido.mundo.manifest.MundoActivity` — the sandboxed activity host that
  actually renders cloned apps; exported=false, configChanges, supports PiP.
- `top.bienvenido.mundo.manifest.MundoIntermediary` — `targetActivity` = MundoActivity,
  launchMode, screenOrientation + PiP.

## Providers
- `top.bienvenido.mundo.manifest.MundoProvider` + `.provider.stub1` … `.provider.stub24`
  (24 runnable stub providers, used for per-process/service hosting and to defeat
  package-manager instance counting).
- `top.bienvenido.mundo.supervisor.MundoSupervisorProvider` — exported=true, authorities
  `${applicationId}.mundo.supervisor`.

## Receivers
- `top.bienvenido.mundo.manifest.MundoReceiver`
- `.mundo.receiver.stub`

## Services
- `top.bienvenido.mundo.manifest.MundoService` — BIND_JOB_SERVICE, configurable FGS type.
- `top.bienvenido.mundo.FBLoginAbility` — exported=true; declared with a scheme+host pair
  (`https://m.facebook.com`), i.e. an app-link handler for automated FB login.
- `.mundo.service.provider` — BIND_VPN_SERVICE (per-app VPN / proxy plumbing).
- `.mundo.service.shortService`.

## Other intent/attributes seen
- screenOrientation, configChanges, taskAffinity, launchMode, autoRemoveFromRecents,
  noHistory, supportsPictureInPicture, foregroundServiceType, usesCleartextTraffic,
  allowNativeHeapPointerTagging, installLocation=auto, tools:targetApi.

## Runtime tasks (classes, not manifest)
- `top.bienvenido.mundo.task1` … `task20` — scripted task runners (the "automation"
  engine) and their companions.

Note: `.provider.stubN` and `.mundo.*` entries are relative names; when merged into a
host app they are prefixed with `${applicationId}` at runtime.