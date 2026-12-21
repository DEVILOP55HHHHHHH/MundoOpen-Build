# Metadata — mundo-analysis / mundo-sdk-reconstructed

## Project
- Input: `/storage/emulated/0/blackbox/mundo-release1.aar`
- Goal: decompile/reconstruct the "open source" of the Mundo SDK AAR.
- Real identity: `top.bienvenido.mundo` — app-virtualization + automation SDK.

## What was done
- 2026-09-19: Extracted AAR → `classes.jar` (521 classes), native `libxdfw8yegr.so`,
  proguard rules, binary manifest. Decompiled with CFR 0.152 (339 readable Java),
  dumped all 521 classes with `javap -c -p`. Sanitized offensive CJK identifiers
  (899 unique `\uXXXX` runs) into clean tokens (`mN_`, `ymN_`); long file names
  remapped (see `docs/mapping.txt`).
- 2026-09-19: Completed coverage — per-class CFR retry on the 156 skipped classes
  → 495/521 readable Java; 26 stay bytecode-only (filesystem-name limits).
- 2026-09-19: Built `mundo-sdk-reconstructed/` = **hybrid module**: builds against
  original `libs/classes.jar` (+ kotlin-stdlib) so it compiles in AndroidIDE and
  behaves like the AAR; decompiled sources live un-compiled in `src/reference/java`.
  Full copy placed at `/storage/emulated/0/blackbox/MundoOpen/` for AndroidIDE.
  Groovy DSL (AGP 8.5.2), minimal AGP-safe manifest, docs/API.md, docs/MANIFEST.md.

## Findings
- Public API = `net_62v.external.*` (Meta*Managers); internals = `top.bienvenido.*`
  (stub providers/receivers, `task1..N`, `FBLoginAbility`, VPN + job services,
  splash launcher). Obfuscation is deliberately hostile (long obscene CJK class
  names, non-UTF8 entries) — treat as untrustworthy closed-source sandbox code.
- Notable: license activation (remote server), per-app proxy, multi-user
  profiles, process preloading, IPC interpretation hook (`addServiceInterpreter`).

- 2026-09-19: Final — bundled full original AAR contents (`mundo-sdk/aar-original/` raw
  extract + `libs/mundo-release1.aar`) per user request. Both copies (~/opencode and
  /storage/emulated/0/blackbox/MundoOpen) identical & committed. Task closed by user.

- 2026-09-20: AndroidIDE build fixes — Gradle 8.7 wrapper (AGP 8.5.2 needs 8.7+),
  removed custom `reference` sourceSet (AGP rejects it), restored vanished
  `libs/classes.jar`, single AAR output via `collectReleaseAar` rename task
  (`build/outputs/aar/mundo-release.aar`). Build now succeeds; AGP auto-generates
  internal `libs` folder under build/intermediates (normal, ignore).
- 2026-09-20: Loader `Mundo-Source` compile fix from the SDK side: app's
  `libhelper/ApkEnv.java` catches `RemoteException` around net_62v.external.*
  calls. Patched libs/classes.jar to declare `throws RemoteException` on those
  16 methods (MetaPackageManager/MetaActivityManager/MetaApplicationInstaller/
  MetaStorageManager) via tools/throws-patch/PatchThrows.java + javassist.
  Updated libs/classes.jar in both copies + replaced libs/classes.jar inside
  app/libs/mundo-release.aar (root classes.jar kept = PanelConnector module jar).
  Also disabled google-services plugin in Mundo-Source (no google-services.json)
  and fixed its missing `}` in plugins block (my earlier mistake).
- Added net_62v.external.PanelConnector (activation/heartbeat vs f-bx.in panel;
  no remote command execution) + INTERNET perm in module manifest.

- 2026-12-21: Google login made working with the user-supplied **Desktop/Installed**
  OAuth client (`http://localhost` redirect). `OAuthEngine` now binds a one-shot
  loopback HTTP server on 127.0.0.1:free-port and uses `http://localhost:<port>` as
  the redirect; the browser callback is forwarded to the same state/P code exchange.
  `GoogleLogin.configure(ctx,id,secret,redirectUri)` overload added for web clients.
  Demo auto-loads credentials from `assets/google_oauth.json`; this file is gitignored
  and injected by the GitHub Actions workflow from repo variables
  `GOOGLE_CLIENT_ID` / `GOOGLE_CLIENT_SECRET` (push protection blocks literals in git).
  CI build succeeded (run 50800599547); AAR + APK in `/workspace/mundo-social-login-artifact`.

## Next
- If user wants: decode the binary manifest more precisely, or reverse the native
  `.so` (requires ghidra/radare2 on a Linux host). Decompiled source is reference —
  making it self-compile would need stubbing the 26 missing classes + de-CFR fixes.