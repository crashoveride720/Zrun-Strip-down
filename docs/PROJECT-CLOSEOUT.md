# ZRun Strip Down — Project Closeout

**Status: COMPLETE — SUCCESS**  
**Release baseline:** ZRun 2.9.9 (`com.zijun.zrun`)  
**Completed build commit:** `5b2cb2ebfc7f6975376b3c5b79631326ac50d2a2`  
**Validation build:** [GitHub Actions run 46932828272](https://github.com/crashoveride720/Zrun-Strip-down/actions/runs/46932828272)

## Mission and acceptance criteria

The objective was to remove advertising, tracking, permission, and background-service bloat from the vendor APK while preserving the functions needed to communicate with the E05 badge and upload content for display.

The project is complete because the modified APK builds successfully, installs and launches, discovers/adds the E05 badge, and successfully uploads pictures to the badge for display.

Picture upload is the confirmed end-to-end content-transfer validation. GIF and video transfer code paths remain in the application, but are not recorded as independently verified in the final acceptance test.

Firmware downloading was investigated separately and is not a release requirement for this strip-down project. Firmware/OTA code was retained rather than removed; its complete download path was not validated as part of this closeout.

## What was removed or disabled

### Advertising
- Removed AdMob SDK smali bytecode.
- Removed AdMob activities, provider, and service declarations.
- Removed AdMob application/configuration metadata.
- Bypassed the app's AdMob initialization gate and disabled the app-resume callback used for app-open ad handling.
- Bypassed the vendor welcome/startup method's ad/consent startup route.

### Targeted telemetry
The build replaces selected methods with neutral no-op/default-return implementations in the EFS reporter, launch manager, and memory-leak manager. These include selected configuration, callback, send/flush, initialization, app/page tracing, and custom-info methods.

This is a targeted reduction, not proof that every analytics, diagnostic, or network event in the vendor application has been eliminated.

### Unneeded permissions
- Contacts and camera access.
- SMS, call-log, phone-state, phone-number, and call-answer access.
- Microphone/audio recording.
- Activity recognition and health-related foreground-service access.
- Overlay and full-screen-intent access.
- Battery-optimization exemption requests.
- Notification-listener binding.
- High-sampling-rate sensor access and vendor GPS permission.
- Google advertising ID and Android AdServices advertising ID, attribution, and topics permissions.

### Unneeded components and metadata
- Removed AdMob activities, provider, and service.
- Removed vendor notification receiver and slider-verification reminder service.
- Removed Baidu location component and API-key metadata.
- Removed EFS memory-leak monitor service.
- Disabled Android application backup with `allowBackup=false`.

## What was deliberately retained

- BLE scanning/discovery, pairing, connection, and badge communication.
- QR-based device setup.
- The media selection and transfer implementation used to send content to the badge.
- Internet/Wi-Fi access required by existing application flows.
- Firmware/OTA implementation, pending separate investigation.

**Important permission finding:** The vendor's BLE discovery and QR/device-setup flow requests coarse/fine location permissions at runtime. An earlier build limited these permissions to Android API 30 and below, breaking device setup on current Android versions. Removing that SDK limit restored the permissions on modern Android and the add-device flow worked again. These location permissions therefore remain intentionally declared.

## How the project reached completion

1. Established the original ZRun 2.9.9 APK as the immutable baseline and recorded its SHA-256.
2. Inspected the APK structure, manifest, DEX/smali, advertising components, permission declarations, and BLE/media/OTA identifiers.
3. Created a reproducible Apktool-based rebuild workflow and a scripted, narrowly scoped patch process.
4. Removed AdMob bytecode and startup hooks, disabled selected telemetry methods, and removed unrelated permissions and manifest components.
5. Rebuilt, aligned, signed, and audited the modified APK in GitHub Actions.
6. Tested the APK on the Android phone. An initial device-add failure was traced to the location-permission SDK limit.
7. Restored coarse/fine location permissions for current Android versions, rebuilt, and retested.
8. Confirmed the app launches, device setup works, and pictures upload successfully to the E05 badge.

## Privacy rationale

The original app requested access to information and device capabilities that were not needed for the core purpose: transferring display content to an E05 badge. Advertising identifiers, ad SDKs, attribution/AdServices permissions, broad phone/message/contact access, microphone/camera access, and unrelated background services expand the amount of data an application can potentially collect or expose.

Removing the ad stack and disabling selected telemetry reduces unnecessary collection and third-party advertising/measurement pathways. Removing unrelated permissions follows least-privilege: the app should not request access to contacts, messages, call history, microphone, camera, or other capabilities when those capabilities are not required to upload badge content.

This is a privacy-reduction effort, not a guarantee of zero data collection or zero network communication. BLE setup still requires the vendor's location permission flow on the tested Android version, and network access remains for app functionality. The modified app has not been certified by a comprehensive runtime network-traffic audit.

## Reproducibility and provenance

- Original APK release: [ZRun 2.9.9 baseline](https://github.com/crashoveride720/Zrun-Strip-down/releases/tag/Strip_down)
- Original APK SHA-256: `294d88470b554d5351297777fbfde3112d160c93578d4e3ae3fed39d6f06ccf1`
- Build script: [scripts/strip_ads.py](../scripts/strip_ads.py)
- Build workflow: [rebuild-zrun-baseline.yml](../.github/workflows/rebuild-zrun-baseline.yml)
- Validated build run: [46932828272](https://github.com/crashoveride720/Zrun-Strip-down/actions/runs/46932828272)

The workflow generates a signing key during each run. APKs produced by different runs may therefore have different signing certificates and may not install as in-place updates over one another; uninstalling the prior build may be required before installing a separately rebuilt APK.

## Final disposition

The strip-down objective is complete. Preserve this working build as the project's release baseline. Do not expand the scope to firmware extraction or unrelated feature removal under this project; pursue those as separate work so the validated badge-upload functionality remains stable.