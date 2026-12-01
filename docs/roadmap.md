# ZRun Stripped-Down Application — Development Roadmap

**Repository:** crashoveride720/Zrun-Strip-down  
**Baseline:** ZRun 2.9.9 (reported build 2026112019)  
**Package:** com.zijun.zrun  
**Primary device:** E05 badge  
**Product goal:** A privacy-focused stripped-down build of the original ZRun application, preserving the workflows required to use the E05.

## 1. Product definition

This is a reconstruction/modification of the original ZRun Android application. It is not a diagnostic utility and not a generic replacement app with a different workflow.

### Retain
- E05 Bluetooth discovery, binding, connection, reconnect and device communication.
- Device identity, firmware/UI version, capabilities and status.
- Upload one picture and multiple pictures.
- Animated GIF preparation and upload.
- Video preparation/conversion and upload, if the original E05 route is confirmed.
- Firmware update discovery, metadata retrieval, package download, validation and installation.
- Local activity/diagnostic log for connection, transfer and update events.
- Required device configuration/settings discovered in the original app.

### Remove
- Advertisements and ad initialization.
- Analytics, attribution, OAID/advertising-ID collection and unrelated telemetry.
- SMS/message reading and notification forwarding.
- Calculator, countdown, business cards and camera-trigger features.
- Unrelated watch, health, sports, navigation, AI, weather, music and social integrations.
- Permissions, services, receivers, providers and dependencies used only by removed features.

Do not remove shared libraries or manifest components solely based on names. Trace call sites and verify retained workflows first.

## 2. Current technical baseline

The repository contains the original APK as a GitHub Release asset, decoded manifest/resources, reconstructed JADX Java, and static analysis notes. The decompilation is not original vendor source and is not a ready-to-build Android project.

Findings already recorded:
- Six DEX files and a large reconstructed codebase.
- 199 JADX decompilation errors in the recorded run; their exact affected classes have not been mapped.
- Two Bluetooth stacks are present: Qix BLE command/transfer code and JieLi connection/OTA code.
- The Qix BLE service family includes C2E6FD00 through C2E6FD05.
- Legacy badge transfer classes include LegacyConnection, LegacyFileTransfer and JieLiFileOperate.
- LegacyFileTransfer visibly accepts AVI/JPEG; the full GIF route remains to be proven.
- Two firmware update paths exist in the APK: Qix UpdateManager and JieLi OTA/OTAManager.
- OTA metadata uses the vendor API and a Tencent COS serial-mapping configuration; the actual E05 response/download host and successful installation path still need runtime verification.
- Static presence of libraries/endpoints does not prove that they are invoked for this E05 or transmit data in a given session.

Treat the existing analysis files as the source of truth and keep new findings labelled Observed, Confirmed behavior, Inference or Unknown.

## 3. Roadmap and gates

### Phase 0 — Lock the baseline and development workflow

**Goals**
- Preserve a reproducible reference for the original app.
- Establish a buildable project without modifying the reference APK/decode.
- Make changes reviewable and reversible.

**Methods**
1. Verify the baseline APK SHA-256 against the value in README.
2. Record APK package/version, min/target SDK, signing certificate, ABIs, manifest, permissions and embedded libraries.
3. Preserve the baseline decode and source APK as read-only reference artifacts.
4. Create a dedicated application build tree and working branch in this repository. Keep analysis/decompilation separate from application source.
5. Pin Android Gradle Plugin, Gradle, JDK, SDK and external dependency versions.
6. Establish CI for debug builds, lint/static checks and artifact generation. Keep signing keys in GitHub Actions secrets or local secure storage, never in Git.

**Expected outcomes**
- Reproducible baseline record and a clean source/build layout.
- CI can build an untouched scaffold APK.
- No accidental changes to the original reference files.

**Exit criteria**
- Baseline hashes and package metadata recorded.
- Clean scaffold builds successfully in CI and installs on a test phone.

### Phase 1 — Complete the feature and dependency map

**Goals**
- Know which original screens, services, SDKs and resources serve the E05 workflows.
- Identify safe removal boundaries before deleting code.

**Methods**
1. Build an app entry-point map from Application startup, launcher activity, navigation graph and service registration.
2. Trace E05-specific screen navigation and device-type gating.
3. Build call graphs for BLE scan/bind/connect, media picking/conversion, file transfer, OTA check/download and OTA transfer.
4. Map each manifest permission, activity, service, receiver, provider, SDK and native library to the retained workflows.
5. Identify the classes/resources used only by unwanted features.
6. Map and document the 199 JADX failures using verbose JADX diagnostics and a second DEX inspection/decompiler where necessary.
7. Separate reconstructed Java/Kotlin artifacts, generated code and native code; mark areas that cannot be confidently reconstructed.
8. Produce a keep/remove/conditional list with evidence references.

**Expected outcomes**
- Feature-to-class-to-library-to-permission matrix.
- Confirmed removal candidates and protected shared dependencies.
- Explicit list of source gaps and unknowns.

**Exit criteria**
- Each retained workflow has a traceable starting point and dependency chain.
- No shared library is scheduled for deletion without a regression plan.

### Phase 2 — Reconstruct and validate E05 connectivity

**Goals**
- Preserve reliable pairing, binding and normal BLE communication.

**Methods**
1. Trace both Qix and JieLi connection paths and determine which are actually used by the E05.
2. Document advertisement parsing, device-type detection, service discovery, characteristic selection, notification subscriptions and write paths.
3. Trace bind request/response parsing and identify the authoritative device serial, firmware version, UI version and capability bitmap.
4. Correlate code with existing E05 captures. Record exact timestamps, Android version, app build and badge firmware for new tests.
5. Build a connection state model: scanning, discovered, connecting, discovering services, binding, ready, disconnected and error.
6. Add bounded, local-only logs for connection transitions and protocol failures. Redact stable identifiers by default.
7. Test scan, connect, bind, disconnect, reconnect, app restart, Bluetooth-off/on and permission denial.

**Expected outcomes**
- Reliable E05 connection with correct device identity and capability information.
- Documented protocol selection and connection lifecycle.
- Useful local logs without cloud telemetry.

**Exit criteria**
- Repeatable connect/bind/reconnect tests pass on the physical E05.
- Displayed serial and versions come from the validated bind data, not generic Android Device Information values.

### Phase 3 — Reproduce picture and media workflows

**Goals**
- Preserve the original badge media experience, including image and animation workflows.

**Methods**
1. Trace the original UI flow from picker to media preprocessing to transfer invocation.
2. Document supported image dimensions, color conversion, compression, file naming, storage limits and device-specific constraints.
3. Trace single-image and multi-image flows independently.
4. Establish the complete GIF pipeline: decode frames, frame timing, scaling/cropping, palette/color conversion, output container/encoding and transfer type. Do not assume the badge accepts a raw GIF.
5. Trace video conversion separately, including codec/container, resolution, frame rate and any dial/video mode requirements.
6. Reuse original protocol/library behavior where it is understood and compatible; avoid replacing a working transport with an unverified implementation.
7. Test progress, cancellation, insufficient storage, disconnect mid-transfer, retry and duplicate filename behavior.
8. Verify each uploaded item by viewing it on the physical badge.

**Expected outcomes**
- Single and multiple image uploads work.
- GIF uploads reproduce the original supported animation behavior.
- Video upload works if confirmed as an E05-supported workflow; otherwise it is explicitly listed as unsupported rather than represented as complete.
- Transfer errors are recoverable and observable.

**Exit criteria**
- Test matrix passes for each retained media type on the E05.
- Image/GIF/video support claims match what was actually demonstrated.

### Phase 4 — Reconstruct the firmware update pipeline

**Goals**
- Preserve firmware update discovery and, ultimately, safe installation.
- Remove unrelated network dependencies without breaking required vendor update compatibility.

**Methods**
1. Trace OTA entry points and determine how the app chooses between Qix UpdateManager and JieLi OTA/OTAManager based on device capability/protocol.
2. Reproduce the serial mapping resolver and document its online COS fetch, bundled fallback behavior, matching rules and cache behavior.
3. Verify the exact OTA request URL and JSON body, including model/serial, update type, current version and app version.
4. Capture the real request and response from an authorized update-check session. Record headers, interceptors, cookies/auth, redirects and response status; distinguish static reconstruction from observed traffic.
5. Trace the dynamic download_address returned by metadata. Record redirect chain, content length, package hash and file type.
6. Determine package integrity/authenticity checks: signature, checksum, CRC, model/platform compatibility and version gates.
7. Trace the complete device transfer handshake, packet framing, chunking, acknowledgements, progress, reconnect, resume, completion and failure recovery.
8. Keep OTA check/download separate from installation. Validate a downloaded package offline before any device write/update test.
9. Perform installation testing only after confirming exact E05 hardware/firmware compatibility and a recovery path. Never use a random firmware image or infer a valid package from its filename.

**Expected outcomes**
- OTA check reproduces the vendor's expected request and displays correct update metadata.
- Package download is traceable and integrity-checked.
- OTA installation is enabled only when protocol and recovery behavior are validated.
- If the vendor endpoint is unavailable or package verification is not understood, the app reports that limitation clearly rather than presenting an unsafe update action.

**Exit criteria**
- Check, download and verification are repeatable.
- Installation test completes on the target E05 with validated success/recovery behavior before the feature is labelled production-ready.

### Phase 5 — Remove unwanted features and privacy-invasive components

**Goals**
- Remove ads, analytics, tracking and unrelated device functions without damaging shared E05 functionality.

**Methods**
1. Disable ad initialization and remove ad-only activities/providers/services/metadata.
2. Remove analytics, attribution, OAID and advertising identifier code paths and their dependencies when exclusively used for those purposes.
3. Remove unwanted SMS/message reading, countdown, calculator, business-card and camera-trigger screens and registrations.
4. Remove unrelated watch/health/sports/navigation/AI/weather/music/social modules when they are not dependencies of E05 connection, media or OTA workflows.
5. Remove permissions only after permission-to-feature tracing confirms they are not required for a retained function or Android-version compatibility.
6. Remove unnecessary background startup, jobs, alarms, receivers and services.
7. Inspect native libraries and SDK initialization rather than assuming an unused Java entry point means no runtime activity.
8. Make removals in small commits, one logical group at a time, with a build and retained-workflow regression after each group.

**Expected outcomes**
- No ad rendering or ad SDK initialization.
- No analytics/attribution/OAID collection or unrelated telemetry.
- Unwanted vendor features are absent from navigation and cannot be invoked through stale components.
- Reduced permissions, services, APK size and background activity.

**Exit criteria**
- Static dependency and manifest review complete.
- Runtime network audit shows no ad/analytics/attribution requests during retained workflows.
- Retained E05 workflows still pass after each removal set.

### Phase 6 — Build the simplified user experience

**Goals**
- Deliver a clean, badge-focused application that feels like a coherent replacement for the original ZRun experience.

**Methods**
1. Retain the original interaction patterns where they are necessary for compatibility, but simplify navigation to a small set of user-facing sections:
   - **Device:** scan/connect, badge identity, connection status and supported capabilities.
   - **Display / Media:** choose and upload pictures, GIFs and supported videos; show queue/progress/errors.
   - **Firmware:** installed versions, check for update, update details, download/verification status and installation only when safe.
   - **Settings / Logs:** essential device/app settings, local log view/export/clear, privacy and app version.
2. Use clear states and actionable error messages; do not expose protocol diagnostics as the normal UI.
3. Add accessibility labels, sensible loading states, empty states and confirmation for destructive/update actions.
4. Keep app data local by default. Any network call must be required for an explicitly retained feature.
5. Add a privacy/network inventory describing every remaining destination and its purpose.

**Expected outcomes**
- A simple E05 companion app with the original core workflows.
- No unrelated features or clutter.
- Transparent connection, transfer and firmware states.

**Exit criteria**
- A user can complete the normal E05 workflow without developer-only controls.
- All screens map to retained requirements and have no hidden removed-feature entry points.

### Phase 7 — Regression, privacy and release validation

**Goals**
- Produce an installable, maintainable APK with evidence supporting release claims.

**Methods**
1. Build clean debug and release variants using pinned toolchain versions.
2. Run unit tests for parsers, serial mapping, request construction, file validation, conversion parameters and OTA state transitions.
3. Run instrumentation/UI tests for navigation, permissions, picker flows and lifecycle handling.
4. Run physical E05 tests for pairing, reconnect, single/multiple images, GIF, supported video and OTA stages.
5. Test supported Android versions and permission models.
6. Audit merged manifest, exported components, app backup rules, storage, network security config, embedded SDKs and native libraries.
7. Capture runtime network destinations for startup and each retained workflow. Confirm only documented endpoints remain.
8. Verify logs contain no media content, message content, contacts, credentials, tokens or unnecessary stable identifiers.
9. Sign with a project-specific key held outside the repository. Document that the signing certificate differs from the vendor build unless the original signing key is available.
10. Generate SHA-256, build provenance, test report and release notes. Publish APK as a GitHub Release asset, not committed to the source tree.

**Expected outcomes**
- Reproducible signed APK.
- Build/test evidence and known-limitations list.
- Documented privacy and network behavior.
- Release artifact and checksum.

**Exit criteria**
- CI passes.
- Physical E05 regression suite passes for all features claimed as supported.
- No unexplained network destinations or permissions remain.
- Release notes distinguish confirmed, conditional and unsupported functions.

## 4. Proposed repository layout

Keep the baseline evidence separate from the new Android project.

```
.
├── .github/
│   └── workflows/
│       ├── decompile-original-apk.yml
│       ├── android-build.yml
│       └── android-release.yml
├── analysis/                 # Static and runtime reverse-engineering findings
├── decompiled/               # Read-only reconstructed reference output
├── docs/
│   ├── roadmap.md
│   ├── feature-matrix.md
│   ├── protocol/
│   ├── media/
│   ├── ota/
│   ├── privacy/
│   └── testing/
├── app/                      # New stripped-down Android application
├── gradle/
├── scripts/
└── README.md
```

The new app should not simply copy the entire decompiled tree and attempt a blind rebuild. Use the decompiled code as a reference, then recover/reuse only the classes, resources and libraries necessary for supported E05 workflows. Where a dependency is too tightly coupled to unrelated modules, isolate or reimplement the narrow interface and validate it against the physical badge.

## 5. Feature acceptance matrix

| Feature | Release requirement | Current confidence |
|---|---|---|
| BLE discovery / connection | Scan, bind, reconnect on E05 | Static implementation found; runtime regression required |
| Device identity / versions | Read authoritative bind response | Parser/model path found; validate against a complete E05 response |
| Single picture | Upload and display correctly | Transfer classes found; E05 test required |
| Multiple pictures | Upload in correct order without corruption | End-to-end route/test required |
| GIF | Animation displays correctly | Full conversion/transfer route not established |
| Video | Compatible video displays correctly | Preparation/transfer path needs end-to-end E05 validation |
| OTA check | Correct metadata for this E05 | Request construction found; live response required |
| OTA download | Download exact package and verify integrity | Dynamic URL/package validation required |
| OTA installation | Complete safely and recover from interruption | Protocol code exists; target-specific controlled test required |
| Ads/tracking removal | No ad/analytics traffic or identifier collection | Removal and runtime verification not started |
| Feature/permission reduction | No unnecessary entry points or privileges | Dependency audit/removal required |
| Local diagnostics | Useful, bounded, redacted, offline by default | To implement |

## 6. Engineering rules

- Keep the original APK and decoded baseline read-only.
- Work in feature branches and use small, reviewable commits.
- Never commit APKs, firmware payloads, traffic captures containing private data, signing keys, credentials or personal identifiers.
- Store raw sensitive captures locally; commit only reviewed, redacted findings and hashes.
- Label evidence as Observed, Confirmed behavior, Inference or Unknown.
- Never claim a feature works solely because a class or method exists in the APK.
- Never enable firmware installation until package validation, device compatibility and recovery behavior are understood.
- Keep all retained network destinations explicitly documented.
- Preserve a working build and regression baseline after each change.

## 7. Immediate execution order

1. Build the feature/dependency map and close the decompilation gaps.
2. Establish the new Android project scaffold and CI build.
3. Prove E05 BLE bind and connection lifecycle.
4. Reproduce single/multiple image transfer.
5. Recover and validate GIF conversion/transfer.
6. Reproduce video flow if supported by the badge.
7. Complete OTA request, response, download and package validation.
8. Validate OTA transfer/install and recovery.
9. Remove ads, analytics and unrelated modules in controlled increments.
10. Simplify the UI, complete privacy/regression testing and publish a signed release.

**Definition of done:** A cleanly built Android APK that connects to the E05, performs the retained media workflows, supports validated firmware updates, contains no unwanted features or ad/analytics tracking, requests only necessary permissions, and has repeatable test evidence.
