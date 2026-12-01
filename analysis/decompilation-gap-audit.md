# Decompiled Source Completeness Audit

Audit date: 2026-12-01  
Repository: `crashoveride720/Zrun-Strip-down`  
Audited revision at start: `a12b457` (decompilation commit `014e6cd` plus subsequent workflow metadata)

## Executive result

The repository contains a large, useful reconstruction of the ZRun 2.9.9 APK, but it is **not a complete original source project** and it is **not yet a clean, reproducible Android build tree**.

The current JADX run ended with exit code 3 and reported **199 decompilation errors** in its log. The workflow deliberately preserves partial output and continues to Apktool, so the GitHub Actions job passing means the extraction pipeline completed—not that JADX decompiled every class successfully.

The log records the aggregate error count but does not print a usable per-class failure list. The exact 199 affected classes therefore remain unidentified. We should not label any particular app feature as lost solely from that count.

## What is present

- 25,117 reconstructed Java source files under `decompiled/jadx/sources/`.
- 160 Java files in the app package `com/zijun/zrun/`.
- 157 Java files under `com/qix/library/`.
- 169 Java files under `com/jieli/jl_bt_ota/`.
- 109 Java files under `com/jieli/bluetooth_connect/`.
- Apktool-decoded manifest and resources under `decompiled/apktool/`.
- The untouched original APK remains available separately as the reference artifact.

The app package includes device connection, album, camera, card, contacts, dial, video conversion/editing, and firmware upgrade screens/classes.

## Confirmed E05 communication and transfer code found

### Main BLE protocol

The vendor library contains a conventional GATT implementation:

- `com/qix/library/bluetooth/BLEBluetooth.java`
- `com/qix/library/bluetooth/ConstantsUUID.java`
- `com/qix/library/sdk/BTBluetoothManager.java`
- `com/qix/library/sdk/BTCommandManager.java`
- `com/qix/library/bluetooth/A2DQueue.java`

The reconstructed UUID constants include:

- Service: `C2E6FD00-E966-1000-8000-BEF9C223DF6A`
- Notify: `C2E6FD01-E966-1000-8000-BEF9C223DF6A`
- Write: `C2E6FD02-E966-1000-8000-BEF9C223DF6A`
- Control point: `C2E6FD03-E966-1000-8000-BEF9C223DF6A`
- Camera fast write/notify: `C2E6FD04-E966-1000-8000-BEF9C223DF6A` / `C2E6FD05-E966-1000-8000-BEF9C223DF6A`
- A second service family: `00003802-0000-1000-8000-00805f9b34fb` and `00004a02-0000-1000-8000-00805f9b34fb`

The GATT callback code handles connection state, service discovery, characteristic notifications, reads, writes, CCCD subscription, chunked writes and MTU-related state. It also logs received notification payloads as hex. This is useful instrumentation territory, but the current vendor logs are not a substitute for a controlled, persistent traffic capture in our modified app.

### A second BLE/connection stack

The app also includes a newer JieLi stack alongside the Qix legacy protocol:

- `com/qix/library/legacysdk/internal/connection/LegacyConnection.java`
- `com/qix/library/legacysdk/internal/transfer/LegacyFileTransfer.java`
- `com/qix/library/legacysdk/internal/transfer/JieLiFileOperate.java`
- `com/jieli/bluetooth_connect/`
- `com/jieli/jl_bt_ota/`

The legacy connection scans for a specific parsed advertisement type (`DeviceType.BAJI`), binds using a device identifier, refreshes badge memory/picture dimensions/firmware information, and then starts a JieLi connection using the same device address.

### Media/file transfer

A file-transfer implementation is present at `LegacyFileTransfer.java`. The visible validation explicitly accepts only AVI/JPEG formats. It checks that the device is bound and the transfer channel is ready, verifies available device memory, sends a file-type handshake (ACK `0xDC`), starts the JieLi transfer task, reports progress, and has timeout/cancel/error handling.

`JieLiFileOperate.java` wraps JieLi file browsing and transfer tasks, including file listing, folder browsing, file reads by name/cluster, and file sending.

A separate image/video preparation utility exists at `com/qix/library/sdk/DialTool.java`. It contains methods for dial images, map images, boot animation images, and video file preparation. This confirms image/video payload preparation exists in the APK. It does **not**, by itself, prove the exact UI route or that animated GIFs are sent as raw GIF files.

### Firmware/OTA

There are two OTA-related code families:

1. Legacy Qix update protocol:
   - `com/qix/library/sdk/UpdateManager.java`
   - `com/qix/library/sdk/UpdateListener.java`
   - `com/qix/library/command/CommandCode.java`

   The source shows update request/header parsing, firmware data chunking, request/response handling, progress, completion/error callbacks and stop-update handling.

2. JieLi OTA protocol:
   - `com/qix/library/ota/OTAManager.java`
   - `com/jieli/jl_bt_ota/tool/RcspOTA.java`
   - `com/zijun/zrun/p266ui/upgrade/C12851a.java`

   The app's upgrade ViewModel fetches OTA metadata/file data, initializes an OTA manager, handles reconnects, tracks OTA progress and completion, and includes logic for resuming an interrupted upgrade from a saved file. The upgrade screen also observes update-check and update states.

This is strong evidence that OTA support is implemented in the app. It does not establish that we possess a firmware image or that the device's currently installed firmware accepts every OTA path.

## What is missing or not yet established

### 1. The 199 JADX failures are not mapped to classes

This is the most direct completeness gap. The run log contains the aggregate `finished with errors, count: 199`, but no actionable class-by-class report. We need to rerun with more verbose diagnostics or use a second DEX decompiler to map failures and recover the affected classes.

### 2. No original Android project/build system

The decompilation does not reconstruct the developer's original Gradle project, dependency declarations, build variants, signing configuration, source Kotlin files, generated-code setup, or release pipeline. The decoded Java is reconstructed from bytecode. A buildable project still needs to be assembled and verified.

### 3. Kotlin source is reconstructed Java

The app contains Kotlin coroutine/Flow and ViewModel code, including the upgrade screen and ViewModel. JADX output represents these as Java state machines and synthetic classes. Original Kotlin names, structure, comments and source-level intent are not fully recovered.

### 4. Obfuscation and synthetic names

Many app classes and methods have names such as `C12851a`, `m69492n1`, or generated coroutine inner classes. The app's business logic is present in many places, but readable naming and a trustworthy call graph still need to be restored.

### 5. Native libraries are not reconstructed source

The APK contains native libraries. Decompiled Java does not recover their C/C++ source. Any functionality implemented inside native libraries remains a separate reverse-engineering task.

### 6. GIF behavior is not yet proven

The current file-transfer validator explicitly names AVI/JPEG. Video/dial preparation is present elsewhere. We have not yet traced the complete GIF selection → conversion/encoding → BLE transfer path, so direct GIF support and its payload format remain open.

### 7. Runtime protocol capture and device confirmation are still needed

Static code shows protocol paths and UUIDs, but it does not prove which path the E05 actually uses for each operation. We still need to correlate source with the user's BLE captures and controlled app/device tests, especially for media transfer and OTA.

### 8. Privacy/ads removal has not been implemented

The manifest and app startup code contain advertising/analytics-related components and initialization paths. They have not yet been safely removed. We need a call-site/dependency map before deleting providers, SDKs, permissions or startup hooks.

## Priority order to close the gaps

1. Recover the exact 199 failed class names using verbose JADX output and a second decompiler.
2. Trace the E05 legacy BLE protocol from scan/bind through command queue and file transfer.
3. Trace image, video and GIF handling end-to-end, including file-type values, packet framing, chunk sizing, acknowledgements and retries.
4. Trace both OTA implementations from UI entry to downloaded firmware file to device transfer/reconnect/resume.
5. Correlate the static paths with the previously captured BLE traffic and firmware files.
6. Build a clean Android project around the recovered code and original resources/libraries, then verify a baseline build before stripping features.
7. Remove unwanted features, ads and tracking in small testable changes while preserving pairing, media transfer and OTA.

## Evidence files inspected

- `com/qix/library/bluetooth/BLEBluetooth.java`
- `com/qix/library/bluetooth/ConstantsUUID.java`
- `com/qix/library/sdk/BTBluetoothManager.java`
- `com/qix/library/sdk/BTCommandManager.java`
- `com/qix/library/sdk/UpdateManager.java`
- `com/qix/library/sdk/DialTool.java`
- `com/qix/library/legacysdk/internal/connection/LegacyConnection.java`
- `com/qix/library/legacysdk/internal/transfer/LegacyFileTransfer.java`
- `com/qix/library/legacysdk/internal/transfer/JieLiFileOperate.java`
- `com/qix/library/ota/OTAManager.java`
- `com/jieli/jl_bt_ota/tool/RcspOTA.java`
- `com/zijun/zrun/p266ui/upgrade/UpgradeActivity.java`
- `com/zijun/zrun/p266ui/upgrade/C12851a.java`
- `com/zijun/zrun/MyApp.java`
- GitHub Actions decompilation log for run `46738016543`
