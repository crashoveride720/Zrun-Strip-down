# ZRun 2.9.9 — first-pass findings

**Source:** Original release asset `com.zijun.zrun_2.9.9.apk`  
**Release:** [Zrun strip down / Strip_down](https://github.com/crashoveride720/Zrun-Strip-down/releases/tag/Strip_down)  
**SHA-256:** `294d88470b554d5351297777fbfde3112d160c93578d4e3ae3fed39d6f06ccf1`

This document records direct observations from the APK's binary AndroidManifest.xml and DEX string tables. It is triage, not a full decompilation or proof that every declared component executes.

## Manifest identity and size

- Application class: `com.zijun.zrun.MyApp`
- Version name: `2.9.9`
- Manifest declares 50 permission entries (47 unique permission names).
- Components declared: 106 activities, 15 services, 10 receivers, and 8 providers.
- Google Mobile Ads application ID metadata is present: `ca-app-pub-4366565240346802~1052708666`.

## Declared permissions

The following 47 unique permission names were read from the binary manifest:

- `android.permission.ACCESS_ADSERVICES_AD_ID`
- `android.permission.ACCESS_ADSERVICES_ATTRIBUTION`
- `android.permission.ACCESS_ADSERVICES_TOPICS`
- `android.permission.ACCESS_COARSE_LOCATION`
- `android.permission.ACCESS_FINE_LOCATION`
- `android.permission.ACCESS_GPS`
- `android.permission.ACCESS_NETWORK_STATE`
- `android.permission.ACCESS_WIFI_STATE`
- `android.permission.ACTIVITY_RECOGNITION`
- `android.permission.ANSWER_PHONE_CALLS`
- `android.permission.BIND_NOTIFICATION_LISTENER_SERVICE`
- `android.permission.BLUETOOTH`
- `android.permission.BLUETOOTH_ADMIN`
- `android.permission.BLUETOOTH_CONNECT`
- `android.permission.BLUETOOTH_SCAN`
- `android.permission.BROADCAST_STICKY`
- `android.permission.CAMERA`
- `android.permission.CHANGE_WIFI_STATE`
- `android.permission.FOREGROUND_SERVICE`
- `android.permission.FOREGROUND_SERVICE_CONNECTED_DEVICE`
- `android.permission.FOREGROUND_SERVICE_HEALTH`
- `android.permission.FOREGROUND_SERVICE_LOCATION`
- `android.permission.FOREGROUND_SERVICE_REMOTE_MESSAGING`
- `android.permission.HIGH_SAMPLING_RATE_SENSORS`
- `android.permission.INTERNET`
- `android.permission.MODIFY_AUDIO_SETTINGS`
- `android.permission.POST_NOTIFICATIONS`
- `android.permission.READ_CALL_LOG`
- `android.permission.READ_CONTACTS`
- `android.permission.READ_EXTERNAL_STORAGE`
- `android.permission.READ_MEDIA_IMAGES`
- `android.permission.READ_MEDIA_VIDEO`
- `android.permission.READ_MEDIA_VISUAL_USER_SELECTED`
- `android.permission.READ_PHONE_NUMBERS`
- `android.permission.READ_PHONE_STATE`
- `android.permission.READ_SMS`
- `android.permission.RECEIVE_SMS`
- `android.permission.RECORD_AUDIO`
- `android.permission.REORDER_TASKS`
- `android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS`
- `android.permission.SYSTEM_ALERT_WINDOW`
- `android.permission.USE_FULL_SCREEN_INTENT`
- `android.permission.VIBRATE`
- `android.permission.WAKE_LOCK`
- `android.permission.WRITE_EXTERNAL_STORAGE`
- `com.google.android.gms.permission.AD_ID`
- `com.zijun.zrun.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

Some permissions are declared more than once or carry SDK caps/flags. Those attributes must be retained in the complete decoded manifest before proposing removals.

## Notable declared components

- Main app class: `com.zijun.zrun.MyApp`
- App activities include device connection, camera remote control, contacts, notifications, alarms, health monitoring, dial customization, video conversion/editing, and card management.
- `com.google.android.gms.ads.AdActivity`
- `com.google.android.gms.ads.MobileAdsInitProvider`
- `com.google.android.gms.ads.AdService`
- `com.efs.sdk.memleaksdk.monitor.UMonitorService`
- `com.zijun.zrun.core.services.NotificationReceiver`
- `com.zijun.zrun.core.services.BluetoothStateReceiver`

The manifest contains an Ads application ID and ad SDK components. This is direct evidence of packaged ad infrastructure; it does not by itself establish the exact ad display paths.

## DEX string indicators

String identifiers in the six DEX files include:

- BLE/GATT classes and methods, including `BluetoothGatt`, `BluetoothGattCallback`, `BluetoothOTAManager`, `JlOtaRescue`, and `com.qix.library.ota`.
- OTA-related names such as `firmwareFilePath`, `otaFilePath`, `isSupportOTA`, and `isMandatoryOTA`.
- Media activities `VideoConverterActivity`, `VideoDialActivity`, and `VideoEditActivity`, plus GIF decoding and image/video upload-related strings.
- Umeng-related identifiers, Google Mobile Ads identifiers, OAID/ad-services strings, and attribution-related strings.
- SMS, contacts, call-log, phone-state, camera, and microphone permission identifiers.

A string match only proves that the string is in a DEX string table. The decompiled call sites and runtime tests are required to determine whether a feature is used and which library owns it.

## Initial keep/remove implications

| Area | Initial handling |
|---|---|
| BLE discovery, pairing, GATT communication | Preserve; core device functionality |
| OTA / firmware upgrade | Preserve pending call-graph and protocol analysis |
| Image/GIF/video conversion and upload | Preserve and test against the E05 |
| Ads / attribution / analytics | Candidate for removal after tracing initialization and shared dependencies |
| SMS / contacts / call log / phone state | Candidate for removal if not needed by retained notification features |
| Camera / microphone / media access | Do not remove blindly; media creation and upload may depend on them |
| Location / activity recognition / health services | Trace sport/health modules and vendor dependencies before removal |
| Background services / receivers / providers | Map each to retained functionality before removal |

## Next required analysis

1. JADX source decompilation of all six DEX files.
2. Apktool resource and manifest decode.
3. Cross-reference manifest components and permissions to code call sites.
4. Trace BLE transport, image/GIF/video upload, and OTA end-to-end.
5. Trace ad/analytics SDK initialization and remove only isolated, unnecessary paths.
6. Build, sign, install, and regression-test a modified APK.
