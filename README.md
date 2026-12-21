# MundoOpen — mundo-release1.aar, reconstructed

> **Social login (new):** Google, X (Twitter) and Facebook sign-in are included
> in the SDK plus a `login-demo` app that exercises all three flows. See
> [docs/SOCIAL_LOGIN.md](docs/SOCIAL_LOGIN.md) for the provider setup steps.


An Android library module that **builds identically to `mundo-release1.aar`**
(from `~/blackbox` / `/storage/emulated/0/blackbox`) while carrying the complete
decompiled source as reading reference.

> Library real package: `top.bienvenido.mundo` ("Mundo SDK", author tag
> `bienvenido`). Open it in **AndroidIDE** or Android Studio and build as usual.

## Important disclaimer (read first)

- **How this builds**: the module compiles against the *original* `libs/classes.jar`
  (a copy of the AAR's jar) plus the shipped native lib and proguard rules, so it
  behaves like the original AAR. The decompiled sources in `src/reference/java`
  are **not compiled** (they are for reading / for your own re-engineering).
- This is a **reconstruction**, not the original source. It was produced with
  CFR 0.152 (Java) + `javap` (bytecode) from the shipped `classes.jar`.
- The AAR was **R8-obfuscated**. The obfuscator additionally replaced internals
  with very long, offensive CJK identifiers, an anti-analysis measure. All such
  identifiers were mechanically renamed here to clean tokens (`m0_`, `m1_`, `ym0_`
  …). See `docs/mapping.txt` for the raw-name mapping and `docs/bytecode/` for the
  un-renamed `javap` disassembly.
- The native logic lives in an **un-stripped-free but opaque binary**,
  `libxdfw8yegr.so` (arm64-v8a only), shipped as-is. It cannot be regenerated
  from this repo.
- ~495 / 521 classes decompiled to readable Java (see `src/reference/java`);
  the remaining 26 had file names longer than the filesystem allows, so their
  bytecode is preserved under `docs/bytecode/`.
- The build skeleton is provided and should build out of the box in AndroidIDE
  (AGP 8.5.2, compileSdk 34, JDK 17). If your AndroidIDE ships an older AGP,
  lower the plugin version in the root `build.gradle` accordingly.
- Build output: the AAR is generated inside the module's own `build/` folder at
  `mundo-sdk/build/outputs/aar/mundo-release.aar` (forced via `archivesBaseName`).

## Panel connector (activation/status)

`net_62v.external.PanelConnector` talks to the SDK panel (default
`https://f-bx.in/api/connect/`) for **activation + heartbeat only**:

```java
PanelConnector.Result r = PanelConnector.connect(context,
        "AKSHIT001", context.getPackageName(), deviceId);
if (r.ok()) { /* activated */ }
PanelConnector.heartbeat(context, "AKSHIT001", pkg, deviceId); // keep-alive
```

- Synchronous network I/O → run off the UI thread. Needs `INTERNET` perm (already in manifest).
- Scope: this deliberately does NOT execute any server-supplied commands/tasks;
  remote execution is intentionally not wired up.

## Social login (added)
Google + X (Twitter) OAuth 2.0 Authorization Code + PKCE are implemented as real
compiled classes (`net_62v.external.SocialLogin`, `GoogleLogin`, `TwitterLogin`) with
a browser callback activity in the manifest and a runnable `login-demo` app.
Google uses a **loopback redirect** (`http://localhost:<port>`) so the bundled
*Desktop / Installed* client works without whitelisting a custom scheme; the
demo is pre-filled with that client's ID/secret. X / Twitter uses the declared
`<applicationId>.mundoauth://twitter` custom scheme.
See [docs/SOCIAL_LOGIN.md](docs/SOCIAL_LOGIN.md) for console setup and usage.

## What this library actually is

A **virtualization / multi-instance application-hosting SDK** with a heavy
automation accent:

| Area | Capability (public API in `net_62v.external`) |
|---|---|
| Activation | `MetaActivationManager` — activate SDK, change remote server URL |
| App control | `MetaActivityManager` — launch/kill/finish other apps, splash hijack, per-app proxy uri, broadcast as user |
| Install | `MetaApplicationInstaller` — clone app, install apps by path |
| Packages | `MetaPackageManager` — multi-user profiles (`createEmptyUser`, `getInstalledUserId`), query resolve, full uninstall |
| Storage | `MetaStorageManager` — per-app data dirs |
| Hook/interpreter | `MetaCore.addServiceInterpreter(name, key, InvocationHandler)` — Binder/IPC interception |
| Callbacks | `IMundoProcessCallback` — process lifecycle, Facebook browser interception |

Manifest graph (decoded) confirms the architecture:

- `MundoSplashLauncher` / `MundoActivity` / `MundoIntermediary` — splash + launch masking.
- `top.bienvenido.mundo.task1..taskN` — scripted task runners.
- `FBLoginAbility` — automated Facebook login flows.
- `.provider.stub1..24`, `.mundo.receiver.stub`, VPN/job services — process/
  component hoisting and per-process management.

Used together, these features let a host app run other apps in managed child
processes with per-process proxies, multi-account (multi-user) isolation and
IPC interception — the characteristic toolbox of **multi-account managers,
automation/farm clients and anti-detection tooling**.

**Security note:** the SDK is aggressively defensive (native `.so`, hostile-name
obfuscation, no readable metadata). Treat it, and anything you build on its
patterns, with the same caution you would apply to any closed-source sandbox
that can touch other apps' processes.

## Project layout

```
mundo-sdk/libs/mundo-release1.aar             the original AAR itself (drop-in reference)
mundo-sdk/libs/classes.jar                   original compiled classes (build source of truth)
mundo-sdk/aar-original/                       byte-for-byte extract of the AAR (all files:
                                               binary manifest, META-INF, R.txt, assets,
                                               classes.jar, jni/arm64-v8a .so, proguard.txt)
mundo-sdk/src/reference/java/net_62v/external/  public API (decompiled, readable)
mundo-sdk/src/reference/java/top/bienvenido/    core + obfuscated helpers (renamed)
mundo-sdk/src/main/jniLibs/arm64-v8a/           libxdfw8yegr.so
mundo-sdk/src/main/AndroidManifest.xml          minimal AGP-safe manifest
mundo-sdk/proguard-rules.pro                    rules shipped inside the AAR
docs/API.md                                     public API signatures + semantics
docs/MANIFEST.md                                full decoded android component graph
docs/mapping.txt                                long-name -> renamed-token map
docs/bytecode/                                  javap -c -p disassembly of every class
```

## How it was made

1. `unzip` the AAR → `classes.jar` + native lib + manifest + proguard.
2. `java -jar cfr.jar` over all 521 classes (+ per-class retry for the 156 that the
   batch run skipped) → 495 readable Java classes.
3. `javap -c -p` over all 521 classes → complete bytecode (docs/bytecode).
4. Sanitizer → clean tokens, no non-ASCII left (docs/mapping.txt tracks originals).
5. Hybrid module: build uses `libs/classes.jar`; sources kept in `src/reference`.

Public API details: see [docs/API.md](docs/API.md).