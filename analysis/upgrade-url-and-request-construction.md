# ZRun 2.9.9 — Upgrade URL, Request Construction, and Cloud Flow

**APK:** `com.zijun.zrun`, version `2.9.9`, build `2026112019`  
**Analysis type:** static analysis of the JADX reconstruction and Apktool assets in this repository.  
**Important:** this documents what the code is written to do. It does not claim a live request was captured from the E05, nor does it identify the firmware host until a real server response is observed.

## Executive result

The upgrade endpoint is not assembled from a URL returned by the device. The app constructs the vendor API URL locally, chooses a `dev` or `prod` path segment, and sends a JSON POST containing a model/serial identifier, update type, and version. For firmware OTA only, it adds the app version `2.9.9`.

The model value is not always the raw serial read from local device state. Before the POST, the app downloads an OTA serial-remapping table from Tencent Cloud Object Storage (COS), with a bundled APK asset as an exception fallback. It matches the current serial and firmware version and can substitute a new serial.

The vendor API response contains a `download_address`. That returned URL is then used for a second HTTP request to download the update file. The file is stored locally and handed to one of two distinct BLE OTA engines.

## 1. Exact OTA configuration source

The resolver is reconstructed as:

- `decompiled/jadx/sources/p585ql/C17765s0.java`
- Original Kotlin class name in JADX metadata: `com.zijun.zrun.core.manager.OtaConfigResolver`
- Data model: `decompiled/jadx/sources/cm/C2296u0.java`

It performs an HTTP GET to:

```text
https://share-1304639232.cos.ap-shanghai.myqcloud.com/appconfig/qxOtaConfig.json
```

The result is deserialized as a list of objects with four string fields:

- `cur_serial`
- `new_serial`
- `update_mode`
- `version`

The current APK fallback asset is:

`decompiled/apktool/assets/qxOtaConfig.json`

Bundled content:

```json
[
  {"cur_serial":"783","new_serial":"795","update_mode":"1","version":"1.7.1"},
  {"cur_serial":"790","new_serial":"796","update_mode":"1","version":"2.5.0"},
  {"cur_serial":"790","new_serial":"797","update_mode":"1","version":"2.5.1"}
]
```

### Resolver behavior

1. The resolver first returns its in-memory cached list if already loaded.
2. Otherwise it attempts the online COS GET.
3. If that request throws/fails, it logs a fallback message and reads the APK asset.
4. It caches the resulting list in memory.
5. If the online request succeeds and returns an empty list, that is still a successful result; the code does not treat an empty list as an exception and automatically load the asset.

The matching method `C17765s0.m86982h(serial, version)` starts with the supplied serial converted to a string. It walks the config list and compares the current serial and supplied version against `cur_serial` and `version`. On a match it replaces the working serial with `new_serial`. It does not inspect `update_mode` in this matching method.

Consequences:
- The config can redirect a device's model identifier before the vendor upgrade API is called.
- Serial 790 has two version-specific mappings in the bundled asset.
- The asset alone does not tell us which physical product is serial 783 or 790.
- The meaning of `update_mode` is not established by the inspected resolver code; do not assign it a meaning without another call site or server-side evidence.

## 2. Upgrade URL construction

The endpoint path is:

```text
https://www.zgntec.com/hy-cloud/app/{environment}/upgrade
```

The automatic OTA check manager is reconstructed as:

`decompiled/jadx/sources/p585ql/C17755n0.java`

Its method `m86628m()` reads the MMKV boolean key `test_mode` through `C21275b0`:

- `test_mode = true` → `dev`
- `test_mode = false` (default) → `prod`

Therefore the exact endpoint selected by this caller is one of:

```text
https://www.zgntec.com/hy-cloud/app/dev/upgrade
https://www.zgntec.com/hy-cloud/app/prod/upgrade
```

The upgrade screen/ViewModel path is reconstructed as:

`decompiled/jadx/sources/com/zijun/zrun/p266ui/upgrade/C12851a.java`

That path also constructs the same URL pattern, using the environment/path string passed into its coroutine. The static code shows the URL template, while the automatic checker shows the explicit MMKV-to-`dev`/`prod` selection.

These are two code paths around the same vendor upgrade route, not evidence of two different vendor hostnames.

## 3. How the POST fields are calculated

The automatic checker `p585ql.C17755n0` and upgrade ViewModel `C12851a` both build the same core request fields:

| JSON field | Source / transformation |
|---|---|
| `model` | `device_serial_num` from MMKV, after `OtaConfigResolver` remapping |
| `type` | Caller-supplied update type: `OTA` or `UI` |
| `version` | Normalized firmware version for OTA; stored UI version for UI checks |
| `appversion` | Literal `2.9.9`, added only when type is `OTA` |

The local MMKV store is named `ZRunApp` in `p789zl.C21275b0`.

### Firmware version normalization

For OTA, the app reads `device_firmware_version`, splits the string on periods, and builds the request version from split elements 1, 2, and 3:

```text
request version = parts[1] + "." + parts[2] + "." + parts[3]
```

This is a positional string transformation, not a general semantic-version parser. The code rejects missing/incomplete version data rather than sending an incomplete request.

### UI version

For `type = UI`, it reads `device_ui_version` and uses that string directly. It rejects an empty UI version.

### Model remapping

The app calls:

```text
OtaConfigResolver.resolveRequestModel(device_serial_num, request_version)
```

The returned serial is what is placed in the `model` field. If no mapping matches, the original serial string is returned.

### Request body and content type

The request is a POST. The request-building callback sets:

```http
Content-type: application/json
```

The code assembles the body from the key/value entries above. The OTA body shape is:

```json
{
  "model": "<resolved serial>",
  "type": "OTA",
  "version": "<normalized firmware version>",
  "appversion": "2.9.9"
}
```

The UI body shape is:

```json
{
  "model": "<resolved serial>",
  "type": "UI",
  "version": "<stored UI version>"
}
```

No device MAC, BLE address, or user ID is added to these visible request-field lists in the inspected code. That does not rule out headers, interceptors, cookies, or transport metadata; those require a runtime request capture.

## 4. Server response schema and firmware download

The response is deserialized as:

`decompiled/jadx/sources/cm/C2271k1.java`

The reconstructed response model is `UpgradeInfoModel`:

- Top level: `code`, `msg`, `body`
- Body:
  - `upgrade_content`
  - `download_address`
  - `upgrade_title`
  - `upgrade_version`
  - `upgrade_size`
  - `homePopStyle`

The app uses the returned `download_address` as the URL for a separate HTTP GET. It downloads the response to a local file, handles download progress, and then stores/copies the update as an app-managed `.ufw` file before passing the local file path to the updater.

**Important distinction:** the API URL is known from static code; the firmware download hostname is not fixed in the APK path. It is supplied dynamically by the server in `body.download_address`. Without a captured response, it is not possible to name the actual firmware CDN/object-storage host used for the E05.

The inspected code also does not establish whether the downloaded file is cryptographically verified, whether redirects occur, or what authorization/cookie headers are sent. Those are runtime-capture questions.

## 5. Preconditions, scheduling, and update state

The upgrade ViewModel checks:
- network connectivity;
- device battery level of at least 30%;
- presence of `device_serial_num`;
- a valid firmware version for OTA or UI version for UI update checks.

The automatic OTA check manager stores check timestamps keyed by device MAC and suppresses another check for 12 hours. It stores pending forced-upgrade popup state in MMKV, including device MAC, download URL, version information, popup style, update type, timestamp, upgrade content, and title.

This is local scheduling/state management. It is separate from the JSON fields sent in the upgrade POST.

## 6. BLE transfer after the HTTP download

The app selects the device-side OTA implementation based on function/capability bit 37 in the device function bytes:

- bit 37 clear: legacy Qix OTA using `com.qix.library.sdk.UpdateManager`;
- bit 37 set: JieLi OTA using `com.qix.library.ota.OTAManager`.

### Qix legacy updater

`decompiled/jadx/sources/com/qix/library/sdk/UpdateManager.java`

- Splits the firmware image into a 27-byte header and remaining payload.
- Sends the header with the request-update command.
- Waits for device response containing allowed chunk length and starting offset.
- Sends payload blocks with length and offset fields.
- Processes device offset/progress responses and final status.
- Sends a stop-update command on cancellation/error.

### JieLi updater

`decompiled/jadx/sources/com/qix/library/ota/OTAManager.java`

This wraps JieLi's `BluetoothOTAManager`, bridges the app's BLE connection events/data to the JieLi OTA engine, and configures authentication, MTU 20, no JieLi cloud server, and no automatic reconnect in the initial configuration. The ViewModel handles switching to OTA mode, reconnecting, progress, failure, completion, and resume state.

These are device-side Bluetooth protocols. They are not the same thing as the HTTPS POST that checks whether an update exists.

## 7. Other external services visible in the static dump

The broader architecture audit is in [application-architecture-and-network-audit.md](application-architecture-and-network-audit.md). The static source/resource evidence includes:

| Service / vendor | Evidence and role | Confidence / limitation |
|---|---|---|
| `www.zgntec.com` | App API base URL and OTA metadata POST route | Exact OTA route is in code; other app API paths need endpoint-by-endpoint tracing |
| Tencent COS | Online `qxOtaConfig.json` GET | Exact URL is in resolver |
| Dynamic firmware host | GET to server-returned `download_address` | Host is runtime-dependent |
| Baidu LBS / navigation | Manifest metadata, location service, map/navigation components | Presence and initialization are visible; runtime endpoints/payloads not fully traced |
| Google AdMob / Play Services | AdMob app ID, manifest components, app-open-ad lifecycle code | Packaged and initialized under a configuration gate; exact ad traffic not captured |
| Umeng | Analytics classes and manifest-related components | SDK inclusion is established; data categories and destinations require runtime tracing |
| EFS | Memory-leak monitoring components | Packaged/declaration evidence; actual runtime behavior not proven |
| WeChat integration | WeChat helper, account-state and slider-verification listeners | Conditional startup integration; runtime requests not captured |
| WhatsApp SDK | Bundled SDK and notification-related UI/handling | SDK presence does not prove a live outbound connection |
| IFlytek / Spark Chain | Speech transcription integration when provider is configured to `SPARK_CHAIN` | Provider is conditional; endpoint and payload depend on settings |
| CT Helper | AI provider enum defaults to `CT_HELPER` | Provider implementation and live destinations need separate trace |
| QWeather / BaiduWeather | Weather response handling and conversion to BLE weather payload | Provider labels seen; exact HTTP URLs not yet established |

The manifest also permits cleartext traffic globally. That is a policy allowance, not proof that the OTA endpoints use HTTP; the identified OTA endpoints are HTTPS.

## 8. What this establishes — and what it does not

### Established from reconstructed source/assets

- The precise COS URL for the OTA serial mapping.
- The bundled fallback map and its three entries.
- The serial+version remapping behavior.
- That `update_mode` is not consulted in the inspected resolver matching loop.
- The vendor OTA URL template and the `test_mode` dev/prod selection.
- The POST fields, OTA-only appversion field, and JSON content-type header.
- The firmware/UI version source and transformation.
- The server response field names, including dynamic `download_address`.
- The second HTTP GET and subsequent local `.ufw` handoff.
- The two BLE OTA transport paths and capability-bit selection.

### Not established without device/runtime evidence

- Which config serial mapping applies to this specific E05.
- The actual online COS config contents at the time the app ran.
- The exact POST body and headers emitted on the user's phone.
- Any cookies, auth headers, generated user/device headers, redirects, or TLS behavior.
- The actual `download_address` returned for this E05 and the final resolved download host.
- Firmware file hash/signature validation and whether the E05 accepts the downloaded image.
- Whether the OTA path can safely update this exact E05 hardware revision.

## 9. Highest-value next captures

Capture an update *check only* first; do not initiate the flash until the metadata and binary are inspected.

1. Record the E05's stored serial, firmware version, UI version, and function bytes from the app/device info path.
2. Capture the COS GET and its response body.
3. Capture the vendor POST URL, exact JSON body, headers, and response.
4. Capture the follow-up GET to `download_address`, including redirects, response headers, file size, and SHA-256.
5. Inspect the downloaded `.ufw` header and compare its model/version/CRC or signature fields against the device's OTA protocol.
6. Only then consider a controlled OTA test with a recovery path.

## Source files examined

- `decompiled/jadx/sources/p585ql/C17765s0.java` — OTA config resolver.
- `decompiled/jadx/sources/cm/C2296u0.java` — OTA serial-map model.
- `decompiled/apktool/assets/qxOtaConfig.json` — bundled serial map.
- `decompiled/jadx/sources/p585ql/C17755n0.java` — automatic OTA check manager, environment selection, request construction, 12-hour check state.
- `decompiled/jadx/sources/com/zijun/zrun/p266ui/upgrade/C12851a.java` — upgrade ViewModel, request construction, download and BLE update orchestration.
- `decompiled/jadx/sources/cm/C2271k1.java` — upgrade response model.
- `decompiled/jadx/sources/p789zl/C21275b0.java` — MMKV storage wrapper.
- `decompiled/jadx/sources/com/qix/library/sdk/UpdateManager.java` — legacy Qix updater.
- `decompiled/jadx/sources/com/qix/library/ota/OTAManager.java` — JieLi OTA adapter.
- `decompiled/jadx/sources/com/zijun/zrun/MyApp.java` — application startup and shared HTTP-client setup.
