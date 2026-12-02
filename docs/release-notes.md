# ZRun Strip Down v1.0.0

A privacy-reduced rebuild of the original ZRun 2.9.9 Android application for use with the E05 badge.

## Purpose

Remove advertising and unnecessary data-collection pathways while retaining the vendor app's core BLE device setup and content-upload functionality.

## Validated
- App installs and launches.
- E05 device discovery/add-device flow works.
- Picture uploads to the badge successfully.

## Removed or disabled
- AdMob SDK bytecode, app-open ad handling, startup ad initialization, ad activities/services/providers, and ad configuration metadata.
- Selected EFS, launch-tracing, and memory-leak telemetry methods.
- Advertising ID and Android AdServices permissions.
- Unneeded contacts, camera, microphone, SMS, call-log, phone, activity-recognition, overlay, notification-listener, sensor, and unrelated foreground-service permissions.
- Unrelated vendor notification/reminder services and Baidu location component/metadata.
- Android app backup.

## Privacy

The original app requested broad permissions and included third-party advertising and measurement infrastructure unrelated to the badge's core content-upload purpose. Removing those components reduces unnecessary access and advertising/attribution pathways and applies least-privilege to the app.

This does not establish that all analytics or network communication has been eliminated. Selected telemetry paths were disabled, and a comprehensive runtime network audit was not part of acceptance testing. Coarse/fine location permissions remain because the vendor's BLE discovery and QR/device setup flow requires them on the tested Android version.

## Retained

BLE discovery, pairing, device communication, QR setup, and the existing media-transfer implementation remain. Picture upload is the confirmed end-to-end test. GIF/video code remains but was not independently validated in the final acceptance test. Firmware/OTA code remains, but firmware download was outside this project's completion criteria and was not validated.

## Build provenance
- Source commit: `5b2cb2ebfc7f6975376b3c5b79631326ac50d2a2`
- Successful build: [GitHub Actions run 46932828272](https://github.com/crashoveride720/Zrun-Strip-down/actions/runs/46932828272)
- Original baseline SHA-256: `294d88470b554d5351297777fbfde3112d160c93578d4e3ae3fed39d6f06ccf1`

See [PROJECT-CLOSEOUT.md](PROJECT-CLOSEOUT.md) for the full findings and implementation history.