# ZRun 2.9.9 — Application Architecture and Network Audit

**Scope:** Decompiled source and decoded resources from the original `com.zijun.zrun` 2.9.9 APK (build `2026112019`) in this repository.

**Status:** Static reverse-engineering audit. This is reconstructed JADX Java, not the vendor's original source. JADX reported 199 decompilation errors; native libraries and original Gradle/build/signing project are not recovered. A code path being present does not prove it ran during a particular device session. Runtime packet captures are needed to confirm actual destinations, headers, payloads, and feature use.

## 1. What the app is

ZRun is a multi-device wearable/companion platform, not a badge-only utility. The decoded manifest and app classes show device setup, health and sports tracking, notification forwarding, contact/call/SMS features, alarms/reminders, camera remote control, dial/watch-face management, photo/video media preparation, music, navigation/location, AI functions, and firmware/UI upgrades.

The application initializes more than one Bluetooth stack:
- Qix BLE command/transfer stack.
- JieLi Bluetooth/watch stack, including its own OTA implementation.

Some device functions are conditional on the connected device's feature bitmap. The app reads the device's function bytes and tests individual capability bits before initializing or exposing functions.

## 2. Device families

The app enum `pk.EnumC17471d` defines these device types:

| Enum | Numeric type | Display name |
|---|---:|---|
| WATCH | 185 | Watch |
| PHONE_CASE | 176 | Phone case |
| ALARM_CLOCK | 177 | Alarm clock |
| SPEAKER | 178 | Speaker |
| BAJI | 179 | Badge |

The device-list UI has explicit navigation handling for WATCH, SPEAKER, ALARM_CLOCK and BAJI. PHONE_CASE is defined in the enum, but is not handled in that particular navigation switch. The BLE scan/connect code also carries device type and shape information from advertisements.

The legacy `LegacyConnection` scanner specifically filters for `DeviceType.BAJI`; it decodes the badge shape and device address from manufacturer advertisement data. That is a separate badge-oriented path from the app's newer device scanner.

## 3. Startup and local state

The application startup sequence in `com/zijun/zrun/MyApp.java` includes:
- Initialize the Room database wrapper (`zrun_room`).
- Initialize MMKV key/value storage.
- Initialize DialogX UI components.
- Initialize JieLi Bluetooth support.
- Configure the HTTP client with `https://www.zgntec.com/` as its base URL.
- Initialize the app BLE manager.
- Initialize Baidu map/location components after privacy consent.
- Initialize application services and lifecycle callbacks.
- Initialize WeChat slider-verification integration when its feature/configuration is enabled.
- Initialize Google/AdMob app-open-ad handling when its configuration condition is enabled.

MMKV is used for persistent values such as device MAC, advertisement MAC, device type, serial number, firmware version, UI version, feature bytes, connection/binding state, test mode, OTA state, and a generated application user ID. The app also uses a Room database named `zrun_room`.

The OTA manager reads `device_serial_num`, `device_firmware_version`, `device_ui_version`, and `device_mac` from local app state. The bind-response model includes serial number, firmware version, UI version, protocol version, platform, and function/configuration flags. The exact complete writer path from the BLE bind response into the stored `device_serial_num` key remains to be pinned down in the partially reconstructed source.

## 4. Bluetooth architecture

### Qix BLE GATT

The Qix stack is implemented in `com/qix/library/bluetooth/BLEBluetooth.java`, `ConstantsUUID.java`, `BTBluetoothManager.java`, and `BTCommandManager.java`.

Known GATT identifiers:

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

The GATT implementation performs service discovery, characteristic selection, CCCD notification subscription, reads/writes, MTU/packet sizing, and notification dispatch. The source includes hex logging of received notification payloads, which is useful for protocol reconstruction.

The Qix command parser handles device binding/version information and many device functions: steps, sleep, heart rate, blood pressure, oxygen, temperature, blood sugar, uric acid, blood fat, stress, MET, sports, battery, alarms, reminders, themes/dials, QR code configuration, camera status, notification/message events, and AI audio/configuration events.

### JieLi Bluetooth

The app also initializes `com.jieli.watchtool.JLBluetoothHelper`, `WatchRecordManager`, and JieLi connection/OTA classes. On devices whose feature bitmap advertises JieLi-supported features, the app initializes the related SDK components. This is not the same protocol implementation as the Qix GATT command path.

## 5. Media and file operations

The badge-oriented legacy transfer stack includes:
- `LegacyFileTransfer.java`: readiness checks, file validation, file-type handshake (ACK `0xDC`), transfer task, progress, cancellation, timeout and error handling.
- `JieLiFileOperate.java`: JieLi file browsing and transfer tasks, listing/browsing folders, reading files by name/cluster, and sending files.
- `DialTool.java`: preparation paths for Alipay/WeChat payment images, boot animation, dial files, health images, map images, video files, and payment/contact cards.

The legacy transfer validator explicitly accepts AVI and JPEG. The source proves image/video preparation paths exist, but the full GIF selection → conversion → encoding → transfer route has not yet been established. Do not infer GIF support from the presence of a generic media picker or video/dial classes.

## 6. Outside services and network destinations

### Vendor cloud / app API

The app configures its HTTP client with base URL:

`https://www.zgntec.com/`

The shared client uses 30-second connect, read, and write timeouts, plus request/response interceptors. The OTA check uses a direct absolute URL under this domain (details in section 7).

### Tencent Cloud Object Storage (COS)

The OTA configuration resolver downloads:

`https://share-1304639232.cos.ap-shanghai.myqcloud.com/appconfig/qxOtaConfig.json`

If the online fetch throws/fails, it falls back to the APK asset `assets/qxOtaConfig.json`. The result is cached in memory. The fallback is on exceptions; an empty but successfully parsed online list is not equivalent to a failed request.

### Firmware file host

The OTA metadata response supplies `download_address`. The app performs an HTTP GET against that supplied URL, converts the response to a local `File`, then copies the downloaded `.ufw` into a fixed app-managed location before starting the device transfer. The actual firmware host is dynamic and cannot be named from this APK alone; it is selected by the server response.

### Baidu

The manifest contains Baidu LBS metadata and a Baidu location service. `MyApp` initializes Baidu map/location/navigation-related components only after the privacy-consent flag is set. The manifest includes Baidu navigation activities and the Baidu LBS API key metadata. The app also contains Baidu weather handling and navigation/voice UI strings.

### Advertising / analytics / monitoring

The manifest declares Google advertising ID and AdServices permissions and includes the AdMob application ID metadata, AdMob activities/providers/services, and Google Play Services components. `MyApp` includes app-open-ad lifecycle handling under its configuration gate.

The APK also bundles Umeng analytics classes and EFS memory-leak monitoring service components. Presence in the APK/manifest proves inclusion/declaration, not exactly what data was transmitted or whether every component ran.

### WeChat / WhatsApp

The app bundles `com.artillery.wechat` and `com.watchchat.whatsapp.sdk` components. Startup registers WeChat account-state and slider-verification listeners under a configuration gate. The app has WeChat/WhatsApp notification pages and device-message parsing. This is separate from the Bluetooth connection itself.

### AI / speech services

The app has an AI manager with modes for chat, AI dial/image creation, interpretation, translation, AI schedule/alarm, recording, and WeChat-related functions. The provider enum defaults to `CT_HELPER`; when the provider is configured as `SPARK_CHAIN`, the app initializes IFlytek speech transcription components. The source includes a default transcription API-key value in app code/preferences. Provider credentials and endpoints should be treated as embedded third-party integration material; the actual runtime provider and network payloads depend on device capability bits and settings.

### Weather

The app converts weather responses identified as `QWeather` or `BaiduWeather` into the compact weather structure sent over BLE to the device. The exact weather HTTP endpoint and request payload are not established by the inspected code paths yet.

## 7. OTA and upgrade pipeline — exact trace

There are two distinct update mechanisms. The app first checks the device's capability bit and chooses the transfer protocol after downloading the firmware.

### 7.1 Configuration mapping

The resolver is reconstructed as `p585ql.C17765s0` (original Kotlin class name: `OtaConfigResolver`). Its model `cm.C2296u0` confirms these fields:

- `cur_serial`
- `new_serial`
- `update_mode`
- `version`

It attempts the Tencent COS URL above, falls back to the bundled JSON on fetch failure, and caches the list. The resolver's matching loop compares the current serial and version, then replaces the request model with `new_serial`. The matching loop does **not** read or test `update_mode`.

Bundled mappings:

| cur_serial | new_serial | update_mode | version |
|---:|---:|---:|---|
| 783 | 795 | 1 | 1.7.1 |
| 790 | 796 | 1 | 2.5.0 |
| 790 | 797 | 1 | 2.5.1 |

The same current serial 790 can map to different target serials depending on exact firmware version. The table alone does not identify which physical product owns each serial.

### 7.2 How the app builds the upgrade URL

The app reads the `test_mode` MMKV boolean:
- `true` → path segment `dev`
- `false` (default) → path segment `prod`

The resulting URL is therefore exactly one of:

- `https://www.zgntec.com/hy-cloud/app/dev/upgrade`
- `https://www.zgntec.com/hy-cloud/app/prod/upgrade`

This path selection is explicit in `OTACheckManager.m86628m()`.

### 7.3 How the POST JSON is built

The app reads:
- `device_serial_num`
- `device_firmware_version` for OTA, or `device_ui_version` for UI checks.

For firmware OTA, it splits the stored firmware version on dots and constructs the request version from split elements 1, 2, and 3. This is a specific string transformation, not a general semantic-version parser. For UI checks, it uses the stored UI version string directly.

It then resolves the model serial using the config map and creates a JSON POST body:

For firmware:
```json
{
  "model": "<resolved serial>",
  "type": "OTA",
  "version": "<normalized firmware version>",
  "appversion": "2.9.9"
}
```

For UI resources:
```json
{
  "model": "<resolved serial>",
  "type": "UI",
  "version": "<stored UI version>"
}
```

The app sets `Content-type: application/json`. The hard-coded `appversion` field is added only when `type == "OTA"`.

### 7.4 Metadata response

The response is parsed as `UpgradeInfoModel`:
- top-level `code`
- top-level `msg`
- `body.upgrade_content`
- `body.download_address`
- `body.upgrade_title`
- `body.upgrade_version`
- `body.upgrade_size`
- `body.homePopStyle`

The `download_address` is then used for a separate HTTP GET. The downloaded file is treated as a `.ufw` image, copied into an app-managed fixed location, and passed to the firmware-update selector.

### 7.5 Preconditions and update selection

Before checking/downloading, the upgrade ViewModel requires network connectivity and device battery of at least 30%.

The OTA check trigger observes connection and classic Bluetooth bond state. It triggers after BLE binding for devices that do not require classic Bluetooth, or after classic Bluetooth pairing for devices that do.

The app records OTA-check times by device MAC and suppresses repeat checks for 12 hours. It also stores pending forced-upgrade popup state by device MAC.

After download, the app checks bit 37 in the device function bytes:
- Bit 37 = 0: legacy Qix `UpdateManager` path.
- Bit 37 = 1: newer JieLi OTA path.

### 7.6 Legacy Qix OTA protocol

`com.qix.library.sdk.UpdateManager`:
- Splits the firmware file into a 27-byte header and payload.
- Sends the header with the request-update command.
- Reads the device's permitted chunk length and starting offset.
- Sends chunks with length and offset fields.
- Processes progress/offset responses and final result.
- Uses a stop-update command on cancellation/error.

The transfer is a device-level BLE protocol. It is not the HTTP upgrade metadata protocol.

### 7.7 JieLi OTA protocol

`com.qix.library.ota.OTAManager` extends JieLi's `BluetoothOTAManager`. It is configured with authentication enabled, MTU 20, no JieLi server, and no automatic reconnect in its initial configuration.

The app:
- Switches the device into OTA mode.
- Waits for the main BLE connection to drop.
- Connects to the OTA BLE endpoint.
- Uses the downloaded local `.ufw` file for the upgrade.
- Handles progress, disconnects, errors, and completion.
- Saves forced-update/resume state and supports resuming from a previously stored `.ufw`.
- Includes a fallback reconnect attempt using the base MAC plus one when normal OTA reconnect times out.

### 7.8 Request-construction addendum

A second static trace was recorded in [upgrade-url-and-request-construction.md](upgrade-url-and-request-construction.md). It clarifies that both the automatic OTA check manager (`p585ql.C17755n0`) and the upgrade ViewModel (`com.zijun.zrun.p266ui.upgrade.C12851a`) build requests against the same `/hy-cloud/app/{environment}/upgrade` route. The automatic checker explicitly derives `{environment}` from MMKV key `test_mode` (`dev` when true, `prod` otherwise); the ViewModel receives the path segment as an argument.

The POST builder sets `Content-type: application/json`. The request fields are `model`, `type`, and `version`, with `appversion: "2.9.9"` added only for OTA. The model serial is passed through `OtaConfigResolver.resolveRequestModel(serial, version)` before serialization. The response model's exact field names are defined in `cm.C2271k1`; its nested `download_address` is the URL for a separate GET. This is a dynamic URL supplied by the server, not a hard-coded firmware host.

## 8. Manifest permissions and privacy implications

The decoded manifest declares permissions for:
- Bluetooth scan/connect and legacy Bluetooth.
- Coarse/fine location and GPS.
- Internet/network/Wi-Fi state.
- Camera and media image/video access.
- Microphone and audio settings.
- Contacts.
- SMS read/receive.
- Phone state, phone numbers, call log, and answering calls.
- Notification listener binding.
- Activity recognition and health foreground service.
- Overlay windows, wake lock, battery-optimization exemption, notifications, and advertising identifiers.

These are declared capabilities, not proof every permission is requested or every data category is transmitted. Several clearly correspond to visible app functions (contacts, notifications, calls/SMS, camera, voice, sport/location). Others require call-site tracing before deciding whether they are unnecessary.

The manifest's network security configuration sets `cleartextTrafficPermitted="true"` globally. This permits cleartext HTTP traffic; it does not prove that the OTA POST or every vendor API call uses HTTP. The identified vendor OTA endpoints are HTTPS.

## 9. What remains unresolved

1. The exact code path that writes `device_serial_num`, `device_firmware_version`, and `device_ui_version` into MMKV after the bind handshake.
2. Which serial numbers in the OTA mapping correspond to the E05 badge, watch, phone case, alarm clock, or speaker.
3. The exact runtime OTA metadata response for the user's device, including the actual `download_address` host and file hash.
4. The exact download request headers, cookies, authentication, redirect chain, and integrity/signature validation.
5. The full GIF conversion/transfer path. Existing code confirms image/video preparation but the legacy transfer validator names JPEG and AVI.
6. Exact weather-provider URLs and payloads.
7. Exact analytics/advertising/AI/WeChat data sent during runtime; static presence and initialization paths are not a substitute for packet capture.
8. The 199 JADX errors, missing native source, and obfuscated/reconstructed Kotlin mean some code paths may be absent or inaccurate.

## 10. Next highest-value work

1. Trace the bind-response parser and all MMKV writes for serial, firmware, UI version, feature bytes, and MAC.
2. Compare those values against the user's E05 device-info and BLE capture files.
3. Capture the OTA config GET, metadata POST, response, and firmware GET in one controlled update-check session (without starting a flash).
4. Instrument the original app's OkHttp/Drake Net and BLE write/notify paths to record the actual request/response and packet sequence.
5. Trace GIF upload from picker through media conversion and file transfer, then isolate only the necessary app components for the stripped APK.
