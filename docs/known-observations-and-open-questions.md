# Known observations and open questions

## Confirmed from the prior static inspection notes

- Package name: `com.zijun.zrun`.
- Six DEX files are present.
- ARM64 and ARMv7 native libraries are present.
- OTA-related identifiers include `BluetoothOTAManager`, `JlOtaRescue`, `com.qix.library.ota`, and `UpgradeActivity`.
- Media activity identifiers include video conversion, video dial, and video edit activities.
- Advertising/analytics indicators include Google Mobile Ads, Umeng libraries, and OAID references.
- The manifest includes a broad permission set, including Bluetooth, media, SMS, contacts, phone state, camera, microphone, overlay, and foreground-service permissions.

## Open questions to resolve

1. What exact BLE service/characteristic UUIDs and command framing does this build use for E05?
2. Which transfer protocol is shared by still images, GIFs, multi-image uploads, and videos?
3. Are media conversion steps performed locally, through a vendor service, or by a shared library?
4. How does firmware update discovery work? Where are update metadata and binary hosted?
5. Does OTA use a signed/encrypted payload, checksum, version gate, or recovery mode?
6. Which SDKs are initialized at app startup, and what data do they send?
7. Which listed permissions are truly needed by the retained functions on current Android versions?
8. Which vendor features are implemented as separate modules versus coupled to shared screens or services?
9. Can the app's package/signature be changed while preserving device compatibility? Does the badge authenticate the app or only the BLE protocol?
10. Which runtime logging points can be added without changing transfer timing or stability?

## Confidence labels

Use these labels in future notes:
- **Observed:** directly present in APK/capture/log.
- **Confirmed behavior:** reproduced on device.
- **Inference:** plausible explanation, not yet tested.
- **Unknown:** evidence not yet collected.
