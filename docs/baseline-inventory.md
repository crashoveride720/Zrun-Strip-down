# Baseline APK inventory

## Artifact identity

- Application package: `com.zijun.zrun`
- App version: ZRun 2.9.9
- Build identifier previously observed: `2026112019`
- Uploaded artifact name in this session: `com.zijun.zrun_2.9.9(2).apk`
- File size: 362,567,428 bytes (approximately 346 MiB)
- SHA-256: `294d88470b554d5351297777fbfde3112d160c93578d4e3ae3fed39d6f06ccf1`

The APK is intentionally not stored in this repository. Retain the local original as the immutable baseline.

## Container structure observed

- 7,331 ZIP entries.
- Six DEX files: `classes.dex` through `classes6.dex`.
- Native libraries for ARM64 and ARMv7.
- Manifest is Android binary XML; manual string-pool inspection found approximately 340 strings and a manifest payload around 56 KB.

## Relevant implementation clues

Observed class/package/string indicators include:

- `BluetoothOTAManager`
- `JlOtaRescue`
- `com.qix.library.ota`
- OTA fields including `firmwareFilePath`, `otaFilePath`, `isSupportOTA`, and `isMandatoryOTA`.
- `com.zijun.zrun.ui.upgrade.UpgradeActivity`
- Media activities:
  - `/app/VideoConverterActivity`
  - `/app/VideoDialActivity`
  - `/app/VideoEditActivity`
- Strings and code references associated with GIF, image, and video conversion/upload.
- JieLi RCSP libraries and associated image/video transfer functionality.

These are leads for targeted reverse engineering, not proof that every class is on the active E05 data path.

## Tracking/advertising indicators observed

- `libumeng-spy.so`
- `libumonitor.so`
- Umeng SDK strings / `umeng-asms-1.2.x.aar` indicator.
- Google Mobile Ads classes, including `com.google.android.gms.ads.*`.
- Manifest component indicators such as `AdActivity`, `AdService`, and `MobileAdsInitProvider`.
- OAID / advertising identifier strings including `OAIDBLACK`, `OAIDSTATUS`, and a Vivo OAID provider indicator.

Need identify initialization points, active code paths, network endpoints, and whether any shared SDK classes are required by core code before removal.

## Permissions observed in manifest strings

The following permission names were extracted from the compiled manifest. This list is a candidate inventory; each must be mapped to requesting component and runtime behavior before editing.

- `ACCESS_ADSERVICES_AD_ID`
- `ACCESS_ADSERVICES_ATTRIBUTION`
- `ACCESS_ADSERVICES_TOPICS`
- `ACCESS_COARSE_LOCATION`
- `ACCESS_FINE_LOCATION`
- `ACCESS_NETWORK_STATE`
- `ACCESS_WIFI_STATE`
- `ACTIVITY_RECOGNITION`
- `ANSWER_PHONE_CALLS`
- `BLUETOOTH`
- `BLUETOOTH_ADMIN`
- `BLUETOOTH_CONNECT`
- `BLUETOOTH_SCAN`
- `CAMERA`
- `CHANGE_WIFI_STATE`
- `DUMP`
- `FOREGROUND_SERVICE`
- `FOREGROUND_SERVICE_HEALTH`
- `FOREGROUND_SERVICE_LOCATION`
- `FOREGROUND_SERVICE_REMOTE_MESSAGING`
- `FOREGROUND_SERVICE_CONNECTED_DEVICE`
- `HIGH_SAMPLING_RATE_SENSORS`
- `INTERNET`
- `MODIFY_AUDIO_SETTINGS`
- `POST_NOTIFICATIONS`
- `READ_CALL_LOG`
- `READ_CONTACTS`
- `READ_EXTERNAL_STORAGE`
- `READ_MEDIA_IMAGES`
- `READ_MEDIA_VIDEO`
- `READ_MEDIA_VISUAL_USER_SELECTED`
- `READ_PHONE_NUMBERS`
- `READ_PHONE_STATE`
- `READ_SMS`
- `RECEIVE_SMS`
- `RECORD_AUDIO`
- `REORDER_TASKS`
- `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS`
- `SYSTEM_ALERT_WINDOW`
- `USE_FULL_SCREEN_INTENT`
- `VIBRATE`
- `WAKE_LOCK`
- `WRITE_EXTERNAL_STORAGE`

This list is provisional, not a recommendation to remove all entries. Bluetooth scan/connect, media access, network access for updates, and other permissions may be required by retained functionality.

## Known limitation

The prior analysis used ZIP inspection and string extraction/manual binary manifest parsing. A complete decoded manifest, resource table, DEX call graph, network endpoint map, and signature/certificate report remain outstanding.
