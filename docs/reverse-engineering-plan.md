# Reverse-engineering and modification plan

## Phase 1 — establish toolchain and baseline

1. Preserve original APK read-only; verify SHA-256.
2. Record package/version, min/target SDK, signing certificate, ABIs, split/embedded payloads.
3. Decode with current Apktool; inspect with JADX and DEX tooling.
4. Save decoded output and tool versions outside public Git if it contains proprietary vendor source/binary material.
5. Produce a manifest component and permission inventory.

## Phase 2 — trace device workflows

1. Identify app startup and BLE manager lifecycle.
2. Identify service discovery, characteristic UUIDs, notification subscriptions, command framing, retry and reconnect behavior.
3. Trace file selection and conversion for still images, GIFs, multi-image sets, and video.
4. Identify the shared transfer implementation and device capability negotiation.
5. Trace firmware update discovery, metadata, download URL, file validation, bootloader/OTA handshake, progress, and recovery behavior.
6. Correlate static results with the user's existing BLE logs and captures. Keep capture timestamps and device/app version with every observation.

## Phase 3 — privacy and feature reduction

1. Locate ad SDK initialization and manifest declarations.
2. Locate analytics/attribution/OAID initialization and all call sites.
3. Locate SMS/notification listener services and related permissions.
4. Identify calculator, countdown, business-card, and camera-trigger features.
5. Remove at the narrowest safe layer; do not remove shared dependencies blindly.
6. Remove permissions and components only after verifying no retained workflow needs them.

## Phase 4 — diagnostic logging

Add local, user-accessible logging for:
- BLE scan start/stop and discovered device identifiers (prefer locally redacted address/name).
- Connection/disconnection and GATT service discovery.
- Transfer start/type/file metadata (avoid storing image/video contents), progress, completion and error.
- OTA check/download/validation/transfer stage and error.
- App exceptions relevant to device communication.

Logging requirements:
- Local by default; no remote log upload.
- User-controlled export and clear.
- Bounded file size/rotation.
- Redact tokens, credentials, phone contacts, message contents, file contents and unnecessary stable identifiers.
- Never log firmware contents or media contents.

## Phase 5 — build and validation

1. Rebuild with reproducible documented tool versions.
2. Sign with a private project key stored outside Git.
3. Confirm package identity and signature behavior; expect a different signing certificate unless the original signing key is available.
4. Install on a test Android device.
5. Test all retained functions and common failure/reconnect cases.
6. Audit manifest, SDK initialization, network traffic, filesystem behavior and runtime logs.
7. Publish checksums and test report for the resulting APK; do not describe it as malware-free without a defensible audit.

## Current tooling blocker

The assistant-side runtime was previously inspected and did not contain Apktool, JADX, AAPT/AAPT2, apksigner, zipalign, smali/baksmali, Android SDK build tools, Gradle, or a DEX parser package. Network/DNS access from that runtime to GitHub failed. The actual binary decode/rebuild therefore needs a workstation with the Android toolchain.
