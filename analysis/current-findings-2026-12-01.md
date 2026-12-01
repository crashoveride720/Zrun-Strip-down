# E05 / ZRun APK Reverse-Engineering — Current Findings

**Date:** 2026-12-01  
**Reference repository:** `crashoveride720/Zrun-Strip-down`  
**APK analyzed:** ZRun `com.zijun.zrun`, version `2.9.9`, build `2026112019`  
**Method:** Static analysis of the decompiled JADX source and decoded Apktool resources in this repository.

> This report records what the reconstructed application code is written to do. It is not proof that every path ran on the E05 during a particular session. Runtime captures are still required to confirm actual requests, response values, headers, redirects, and device behavior. JADX reported 199 decompilation errors, so conclusions must be checked against bytecode or runtime evidence where relevant.

## 1. Executive summary

The ZRun APK is a multi-device companion application, not an E05-only utility. It contains device setup and binding, health/activity features, notification forwarding, alarms/reminders, camera control, dial/watch-face management, media preparation and transfer, navigation/location, and firmware/UI upgrade functionality.

The application uses more than one Bluetooth implementation:

- Qix BLE GATT command/transfer stack.
- JieLi Bluetooth/watch stack, including a separate OTA implementation.

The OTA metadata flow is distinct from the BLE firmware-transfer flow:

1. The app obtains OTA serial-remapping configuration from Tencent Cloud Object Storage (COS), with a bundled JSON asset used as an exception fallback.
2. It locally constructs a vendor HTTPS upgrade endpoint and sends a JSON POST.
3. The vendor response contains a dynamic `download_address`.
4. The app downloads the file from that returned address, stores it locally as an app-managed `.ufw` file, and passes the local file path to the applicable BLE OTA engine.

The APK does **not** contain one fixed firmware CDN URL in the inspected OTA path. The actual firmware host is supplied by the server response.

## 2. OTA configuration and serial remapping

**Source:** `decompiled/jadx/sources/p585ql/C17765s0.java`  
**Original class name in JADX metadata:** `com.zijun.zrun.core.manager.OtaConfigResolver`  
**Data model:** `decompiled/jadx/sources/cm/C2296u0.java`

The resolver performs an HTTP GET to:

```text
https://share-1304639232.cos.ap-shanghai.myqcloud.com/appconfig/qxOtaConfig.json
```

The JSON is deserialized as a list of objects with four string fields:

- `cur_serial`
- `new_serial`
- `update_mode`
- `version`

Bundled fallback asset:

`decompiled/apktool/assets/qxOtaConfig.json`

Bundled content observed in the repository:

```json
[
  {"cur_serial":"783","new_serial":"795","update_mode":"1","version":"1.7.1"},
  {"cur_serial":"790","new_serial":"796","update_mode":"1","version":"2.5.0"},
  {"cur_serial":"790","new_serial":"797","update_mode":"1","version":"2.5.1"}
]
```

Resolver behavior reconstructed from the source:

1. Return the in-memory cached list if it has already been loaded.
2. Otherwise attempt the online COS GET.
3. If the request throws/fails, log a fallback message and read the APK asset.
4. Cache the resulting list in memory.
5. A successful online response containing an empty list is still treated as success; the code does not automatically load the asset merely because the list is empty.

The matching method `m86982h(serial, version)` starts with the supplied serial converted to a string. It compares the supplied serial and version with `cur_serial` and `version`; on a match it substitutes `new_serial`. The inspected matching method does not use `update_mode`.

**Implications and limits:**

- The model identifier sent to the vendor API may differ from the serial stored locally.
- Serial 790 has two version-specific mappings in the bundled asset.
- The asset does not establish which physical product corresponds to serial 783 or 790.
- The meaning of `update_mode` is not established by this resolver method and must not be guessed.
- The mapping actually applied to this E05 has not yet been confirmed from a live transaction.

## 3. Vendor OTA endpoint construction

**Automatic checker source:** `decompiled/jadx/sources/p585ql/C17755n0.java`  
**Upgrade screen/ViewModel source:** `decompiled/jadx/sources/com/zijun/zrun/p266ui/upgrade/C12851a.java`

The endpoint pattern is:

```text
https://www.zgntec.com/hy-cloud/app/{environment}/upgrade
```

The automatic checker reads the MMKV boolean key `test_mode`:

- `test_mode = true` selects `dev`.
- `test_mode = false` (default) selects `prod`.

Therefore the two endpoint variants are:

```text
https://www.zgntec.com/hy-cloud/app/dev/upgrade
https://www.zgntec.com/hy-cloud/app/prod/upgrade
```

The upgrade ViewModel constructs the same URL pattern using the environment/path string passed into its coroutine. These are two code paths around the same vendor host and route pattern, not evidence of separate vendor hostnames.

The app's shared HTTP client is configured with `https://www.zgntec.com/` as its base URL in `com/zijun/zrun/MyApp.java`. The shared client has 30-second connect, read, and write timeouts and request/response interceptors. Exact runtime interceptor effects and headers still require a request capture.

## 4. OTA JSON request construction

The automatic checker and upgrade ViewModel build the following core request fields.

### Firmware OTA

| JSON field | Source / transformation |
|---|---|
| `model` | `device_serial_num` from MMKV, after OTA serial remapping |
| `type` | Caller-supplied update type, `OTA` |
| `version` | Normalized firmware version |
| `appversion` | Literal `2.9.9`; included for OTA |

Request shape:

```json
{
  "model": "<resolved serial>",
  "type": "OTA",
  "version": "<normalized firmware version>",
  "appversion": "2.9.9"
}
```

### UI update check

| JSON field | Source / transformation |
|---|---|
| `model` | `device_serial_num` from MMKV, after OTA serial remapping |
| `type` | Caller-supplied update type, `UI` |
| `version` | Stored `device_ui_version`, used directly |

Request shape:

```json
{
  "model": "<resolved serial>",
  "type": "UI",
  "version": "<stored UI version>"
}
```

The request-building callback sets:

```http
Content-type: application/json
```

The local MMKV store is named `ZRunApp` in `p789zl.C21275b0`.

### Firmware version normalization

For OTA, the app reads `device_firmware_version`, splits the string on periods, and constructs the request version from split elements 1, 2, and 3:

```text
request version = parts[1] + "." + parts[2] + "." + parts[3]
```

This is a positional string transformation, not a general semantic-version parser. The code rejects missing/incomplete version data rather than sending an incomplete request.

For UI checks, the app reads `device_ui_version` and uses that string directly; it rejects an empty UI version.

The inspected request-field list does not include the BLE MAC address or user ID. This does not rule out headers, interceptors, cookies, or transport metadata not represented in that field list.

## 5. Upgrade response and firmware download

**Response model:** `decompiled/jadx/sources/cm/C2271k1.java`

The reconstructed response model contains:

- Top level: `code`, `msg`, `body`
- Body:
  - `upgrade_content`
  - `download_address`
  - `upgrade_title`
  - `upgrade_version`
  - `upgrade_size`
  - `homePopStyle`

The app uses the returned `body.download_address` as the URL for a separate HTTP GET. It downloads the response to a local file and stores/copies the update as an app-managed `.ufw` file before passing the local file path to the updater.

**Important:** The vendor API route is statically established. The firmware download hostname and path are dynamic and cannot be determined from the APK alone without observing a real response.

The inspected code does not yet establish:

- Whether the downloaded firmware is cryptographically verified.
- Whether HTTP redirects occur.
- Which authorization, cookie, or other headers accompany the download.
- The actual `download_address` returned for this E05.

## 6. OTA preconditions and local state

The upgrade ViewModel checks:

- Network connectivity.
- Device battery level of at least 30%.
- Presence of `device_serial_num`.
- Valid firmware version for OTA or UI version for UI checks.

The automatic checker stores check timestamps keyed by device MAC and suppresses another check for 12 hours.

Pending forced-upgrade popup state is stored in MMKV. The reconstructed state includes device MAC, download URL, version information, popup style, update type, timestamp, upgrade content, and title.

This local scheduling/state management is separate from the JSON fields sent in the upgrade POST.

## 7. BLE OTA engines

The app selects the device-side OTA implementation based on capability bit 37 in the device function bytes:

- Bit 37 clear: legacy Qix OTA using `com.qix.library.sdk.UpdateManager`.
- Bit 37 set: JieLi OTA using `com.qix.library.ota.OTAManager`.

### Qix legacy updater

Source: `decompiled/jadx/sources/com/qix/library/sdk/UpdateManager.java`

The reconstructed flow:

1. Split the firmware image into a 27-byte header and remaining payload.
2. Send the header with the request-update command.
3. Wait for the device response containing allowed chunk length and starting offset.
4. Send payload blocks with length and offset fields.
5. Process device offset/progress responses and final status.
6. Send a stop-update command on cancellation or error.

### JieLi updater

Source: `decompiled/jadx/sources/com/qix/library/ota/OTAManager.java`

This wraps JieLi's `BluetoothOTAManager`, bridges app BLE connection events/data to the JieLi OTA engine, and configures authentication, MTU 20, no JieLi cloud server, and no automatic reconnect in the initial configuration. The ViewModel handles switching to OTA mode, reconnecting, progress, failure, completion, and resume state.

The HTTPS update check and BLE firmware transfer are separate protocols and should be analyzed independently.

## 8. BLE GATT identifiers

Source: `decompiled/jadx/sources/com/qix/library/bluetooth/ConstantsUUID.java`

| Purpose | UUID |
|---|---|
| Main Qix service | `C2E6FD00-E966-1000-8000-BEF9C223DF6A` |
| Notify characteristic | `C2E6FD01-E966-1000-8000-BEF9C223DF6A` |
| Write characteristic | `C2E6FD02-E966-1000-8000-BEF9C223DF6A` |
| Control point | `C2E6FD03-E966-1000-8000-BEF9C223DF6A` |
| Camera fast write | `C2E6FD04-E966-1000-8000-BEF9C223DF6A` |
| Camera fast notify | `C2E6FD05-E966-1000-8000-BEF9C223DF6A` |
| Secondary service | `00003802-0000-1000-8000-00805f9b34fb` |
| Secondary write/notify | `00004a02-0000-1000-8000-00805f9b34fb` |
| HID | `00001812-0000-1000-8000-00805f9b34fb` |

The GATT implementation performs service discovery, characteristic selection, CCCD notification subscription, reads/writes, MTU/packet sizing, and notification dispatch. The source includes hex logging of received notification payloads.

## 9. Badge file transfer and media

The badge-oriented legacy transfer stack includes:

- `com/qix/library/legacysdk/internal/transfer/LegacyFileTransfer.java`: readiness checks, file validation, file-type handshake (ACK `0xDC`), transfer task, progress, cancellation, timeout, and error handling.
- `JieLiFileOperate.java`: JieLi file browsing and transfer tasks, including folder listing/browsing and file reads by name/cluster.
- `DialTool.java`: preparation paths for payment images, boot animation, dial files, health images, map images, video files, and payment/contact cards.

The inspected legacy transfer validator explicitly accepts AVI and JPEG. The source establishes image/video preparation and file-transfer functionality, but the complete GIF selection → conversion → encoding → transfer route has not yet been reconstructed. Generic media-picker or video/dial classes alone are not proof of GIF support.

## 10. Other external services visible in the APK

| Service | Static evidence | Current confidence / limitation |
|---|---|---|
| `www.zgntec.com` | App API base URL and OTA metadata POST route | Exact OTA route is established; other app API routes need endpoint-by-endpoint tracing |
| Tencent COS | Online `qxOtaConfig.json` GET | Exact URL is established |
| Dynamic firmware host | GET to server-returned `download_address` | Host is runtime-dependent |
| Baidu LBS/navigation | Manifest metadata, location service, map/navigation components | Presence and initialization are visible; runtime endpoints and payloads are not fully traced |
| Google AdMob / Play Services | App ID metadata, manifest components, app-open-ad lifecycle code | Packaged and initialized under a configuration gate; actual ad traffic not captured |
| Umeng | Analytics classes and manifest-related components | SDK inclusion is established; actual data categories and destinations require runtime tracing |
| EFS | Memory-leak monitoring components | Packaged/declaration evidence; runtime behavior not proven |
| WeChat integration | Helper classes, account-state and slider-verification listeners | Conditional startup integration; runtime requests not captured |

## 11. Current gaps and next investigation steps

The following questions remain open and should be addressed in order:

1. **E05 binding identity:** Trace the binding handshake and identify the exact serial, firmware version, UI version, protocol/platform fields, and capability bytes reported by this badge. Pin down the code path that writes these values into MMKV.
2. **HTTP request details:** Trace shared request/response interceptors, headers, generated identifiers, cookies, and any signing/authentication logic. Confirm the actual request with a runtime capture.
3. **Live OTA response:** Capture the vendor response for the E05 and record the real `download_address`, response metadata, redirects, and firmware host.
4. **Firmware integrity:** Determine whether the app verifies a checksum, signature, length, or other integrity value before BLE transfer.
5. **Media pipeline:** Trace the full GIF and still-image selection, conversion, encoding, file-type selection, and BLE transfer path. Confirm formats accepted by the E05 rather than extrapolating from other badge/device types.
6. **Correlate captures:** Compare the source-derived command and payload formats against the existing E05 BLE, traffic, device-info, and firmware captures.
7. **Decompilation gaps:** Resolve the relevant portions of the 199 JADX errors using DEX/bytecode inspection or runtime behavior before relying on incomplete reconstructed methods.

## 12. Evidence discipline

Use these labels in subsequent notes:

- **Confirmed statically:** Directly visible in reconstructed source/resources.
- **Confirmed at runtime:** Observed in a capture or controlled test on the E05.
- **Inferred:** Consistent with evidence but not yet directly established.
- **Unknown:** Insufficient evidence.

Do not label a static endpoint as a captured live destination. Do not claim a particular firmware host until the vendor response's `download_address` has been captured. Do not claim a media format is supported by the E05 solely because the APK contains a generic media or transfer class.

## 13. Related repository analysis

- `analysis/application-architecture-and-network-audit.md`
- `analysis/upgrade-url-and-request-construction.md`
- `analysis/decompilation-gap-audit.md`

This document is an additive status snapshot. It does not replace or modify the existing reports or decompiled artifacts.
