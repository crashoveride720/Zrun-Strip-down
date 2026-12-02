# ZRun Strip Down

A privacy-reduced rebuild of the original vendor ZRun Android application (`com.zijun.zrun`, baseline ZRun 2.9.9) for the E05 badge.

## Project status

**COMPLETE — SUCCESS.** The objective was to remove advertising and unnecessary data-collection/permission/background-service bloat while retaining the core function of connecting to the E05 badge and uploading content for display.

Validated on the test phone:
- The modified APK installs and launches.
- E05 device discovery/add-device works.
- Pictures upload successfully to the badge.

See [Project Closeout](docs/PROJECT-CLOSEOUT.md) for the findings, exact changes, privacy rationale, validation history, and limitations. See [Release Notes](docs/release-notes.md) for the v1.0.0 release summary.

## What changed

- Removed AdMob SDK bytecode, startup initialization/hooks, activities, provider/service declarations, and ad metadata.
- Disabled selected EFS reporter, launch tracing, and memory-leak telemetry methods.
- Removed advertising ID and Android AdServices permissions.
- Removed unrelated contacts, camera, microphone, SMS, call, phone, overlay, notification-listener, sensor, activity-recognition, and background-service permissions/components.
- Removed the Baidu location component and API-key metadata, plus vendor notification/reminder components.
- Disabled Android application backup.

**Privacy note:** These changes reduce unnecessary advertising and selected telemetry pathways; they do not prove that all analytics or network communication has been eliminated. Coarse/fine location permissions remain because the vendor BLE discovery and QR/device-setup flow requires them on the tested Android version. Network access remains for app functionality.

## Retained functionality

- BLE discovery, pairing, connection, and badge communication.
- QR-based device setup.
- Existing media selection and transfer implementation.
- Existing firmware/OTA code (firmware download was not a completion criterion and its complete path was not validated).

Picture upload is the confirmed end-to-end media test. GIF and video transfer code remains in the APK but was not independently validated in the final acceptance test.

## Build and release

- [ZRun Strip Down v1.0.0 release](https://github.com/crashoveride720/Zrun-Strip-down/releases/tag/v1.0.0)
- [Successful validation build](https://github.com/crashoveride720/Zrun-Strip-down/actions/runs/46932828272)
- [Build workflow](.github/workflows/rebuild-zrun-baseline.yml)
- [Strip-down script](scripts/strip_ads.py)
- [Full project closeout](docs/PROJECT-CLOSEOUT.md)

The release workflow publishes the APK and its SHA-256 file after a successful build on `privacy-strip-zrun`. The build generates a signing key per run, so APKs from separate runs may have different signing certificates and may not install as updates over each other.

## Original baseline

- [Original ZRun 2.9.9 APK](https://github.com/crashoveride720/Zrun-Strip-down/releases/tag/Strip_down)
- SHA-256: `294d88470b554d5351297777fbfde3112d160c93578d4e3ae3fed39d6f06ccf1`

## Repository policy

- Keep the original vendor APK and rebuilt APKs as GitHub Release assets, not in the Git source tree.
- Do not commit firmware payloads, private captures, signing keys, credentials, personal identifiers, or other proprietary/private artifacts.
- Keep hashes and non-sensitive analysis notes in the repository.
- Distinguish confirmed observations from hypotheses and untested paths.