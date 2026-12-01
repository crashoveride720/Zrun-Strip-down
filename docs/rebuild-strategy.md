# Rebuilding ZRun as a stripped original application

## Chosen implementation strategy

The first implementation path is to rebuild the original APK from its decoded resources and Smali using Apktool, then make controlled changes to that rebuilt application. This preserves the vendor's existing Java/Kotlin bytecode, native libraries, resource wiring, protocol stacks and navigation much more faithfully than starting with a blank Android project and trying to recreate every screen.

The decompiled JADX Java remains the analysis/reference layer. It is not treated as the build source because JADX reported 199 decompilation errors and did not recover the original Gradle project.

## Milestone 1: reproducible baseline rebuild

Workflow: **Actions → Rebuild original ZRun baseline → Run workflow**.

The workflow:
1. Downloads the original ZRun 2.9.9 APK from this repository's `Strip_down` release.
2. Verifies its known SHA-256 before processing.
3. Decodes the complete APK with Apktool, including Smali.
4. Rebuilds it without intentional feature changes.
5. Aligns and signs it with a temporary CI-only key.
6. Verifies the APK signature and package metadata.
7. Publishes the rebuilt APK as a short-lived workflow artifact.

This is deliberately a baseline, not the stripped release. It proves whether the original APK can be reconstructed before we touch its functionality.

**Signature note:** The CI-generated signing key is temporary. The rebuilt APK cannot update the vendor-signed installation in place. Testing it requires uninstalling the vendor-signed app first or using a separately modified package ID. A release build must use a project signing key stored securely outside the repository.

## Milestone 2: controlled feature stripping

Only after the baseline rebuild succeeds:
- Patch the Application startup path to skip ad and analytics initialization.
- Remove ad/analytics-only manifest components, metadata and permissions after call-site review.
- Remove unwanted SMS/message, calculator, countdown, business-card and camera-trigger entry points and their receivers/services.
- Retain both Bluetooth stacks and all device/media/OTA code until their E05 call paths are proven unnecessary.
- Rebuild after each logical patch group and run the retained-feature regression suite.

Do not delete whole SDK packages just because they are ad/analytics branded. Some libraries can be shared or referenced by retained screens.

## Milestone 3: E05 regression

Test on the physical E05:
- Discovery, binding, connection, reconnect and app restart.
- Device identity, firmware/UI versions and capability reporting.
- Single and multiple picture upload.
- GIF conversion and upload.
- Video conversion/upload if the E05 supports the original route.
- OTA metadata check, firmware download, validation and controlled installation/recovery.

The current repository evidence identifies Qix and JieLi Bluetooth/OTA implementations, but source presence alone is not proof that every path works on this exact badge. GIF end-to-end behavior and the actual OTA response/package still need runtime validation.

## Release requirements

A release is not considered complete until:
- The stripped APK builds reproducibly.
- The retained E05 feature matrix passes on hardware.
- Ads/analytics/tracking do not initialize or make network requests.
- Remaining network destinations and permissions are documented.
- The APK is signed with the project's persistent private signing key.
- The release includes SHA-256 and test evidence.

Never commit the original APK, rebuilt APK, firmware packages, signing keys or private traffic captures to the Git source tree.
