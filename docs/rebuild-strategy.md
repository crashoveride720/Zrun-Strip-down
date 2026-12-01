# Rebuilding ZRun as a stripped original application

## Implementation strategy

Rebuild the original APK from decoded resources and Smali using Apktool, then make controlled changes to the rebuilt application. This preserves the vendor's existing bytecode, native libraries, resources, protocol stacks and navigation more faithfully than recreating the app from a blank Android project.

JADX output remains the analysis/reference layer. It is not the build source: JADX reported 199 decompilation errors and did not recover the original Gradle project.

## Reproducible CI build

Workflow: **Actions → Rebuild original ZRun baseline → Run workflow**.

The workflow downloads the ZRun 2.9.9 release asset, verifies its pinned SHA-256, decodes it, builds an untouched reference APK, then creates a second copy with the first ad-removal patch. Both APKs are aligned, signed with a temporary CI-only key, verified, and uploaded as a short-lived artifact.

The build uses the verified Apktool 3.0.3 release. Apktool 2.7 from the Ubuntu package repository could decode this APK but could not rebuild its resource filenames; the newer toolchain uses AAPT2.

## First controlled strip: advertising

`scripts/strip_ads.py` currently:
- Routes the splash consent and app-open-ad entry methods directly to the original post-splash navigation method.
- Removes the conditional AdMob startup and app-open-ad lifecycle callback registration from `MyApp.onCreate()`.
- Removes AdMob application ID metadata and advertising/attribution identifier permissions from the manifest.
- Leaves shared SDK classes and native libraries in place until dependency/call-graph review proves they are safe to remove.

It intentionally does not modify Bluetooth, media conversion, picture/GIF transfer, or OTA code.

This is the first stripped build stage, not yet the final privacy-clean release. Analytics/tracking and non-E05 feature removal still require separate call-site review and runtime verification.

## Signature note

The CI-generated signing key is temporary. The rebuilt APK cannot update the vendor-signed installation in place. Testing requires uninstalling the vendor-signed app first, or using a separately modified package ID. A release build must use a persistent project signing key stored securely outside the repository.

## Next feature-removal stages

After the first stripped build compiles:
- Trace and disable analytics/tracking initialization and outbound telemetry without breaking retained features.
- Remove unwanted SMS/message reading, calculator, countdown, business-card and camera-trigger entry points and their receivers/services.
- Retain both Bluetooth stacks and all device/media/OTA code until E05 call paths are proven unnecessary.
- Rebuild after each logical patch group and run the retained-feature regression suite.

Do not delete whole SDK packages just because their names suggest ads or analytics. Some libraries can be shared or referenced by retained screens.

## E05 regression

Test on the physical E05:
- Discovery, binding, connection, reconnect and app restart.
- Device identity, firmware/UI versions and capability reporting.
- Single and multiple picture upload.
- GIF conversion and upload.
- Video conversion/upload if the E05 supports the original route.
- OTA metadata check, firmware download, validation and controlled installation/recovery.

The repository identifies Qix and JieLi Bluetooth/OTA implementations, but source presence alone does not prove every path works on this badge. GIF end-to-end behavior and the actual OTA response/package still need runtime validation.

## Release requirements

A release is not complete until:
- The stripped APK builds reproducibly.
- The retained E05 feature matrix passes on hardware.
- Ads, analytics and tracking do not initialize or make network requests.
- Remaining network destinations and permissions are documented.
- The APK is signed with the project's persistent private signing key.
- The release includes SHA-256 and test evidence.

Never commit the original APK, rebuilt APK, firmware packages, signing keys or private traffic captures to the Git source tree.
