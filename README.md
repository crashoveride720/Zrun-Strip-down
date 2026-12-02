# ZRun Strip Down. COMPLETED

A controlled modification of the original vendor ZRun Android application (package: `com.zijun.zrun`; baseline: ZRun 2.9.9, build reported as 2026112019).

## Objective

Produce a privacy-focused, stripped-down build of the **original ZRun application**, preserving the vendor app's existing E05 (and possibly other devices that us Zrun) device compatibility and core transfer/update paths. This is not a replacement utility app.

## Required retained functionality

- Bluetooth discovery, pairing, connection, and device communication required by the E05 badge.
- Upload a single picture.
- Upload multiple pictures.
- Upload animated GIFs.
- Upload/convert videos using the existing device-compatible flow.
- Firmware upgrade function, subject to locating and validating its complete request/download/transfer path.
- A local diagnostic activity log for app/Bluetooth/device-transfer events, with sensitive values redacted.

## Remove or disable

After call-site and dependency tracing confirms they are nonessential to retained features:

- Advertising and ad initialization.
- Analytics, attribution, tracking, OAID/advertising-ID collection, and unnecessary telemetry.
- Unnecessary permissions and unrelated background services/receivers/providers.
- Unwanted vendor features: calculator, SMS/message reading, countdown, business cards, and camera-trigger features.

Do not delete libraries or manifest components solely because their names appear unrelated. Trace dependencies and validate retained workflows first.

## Repository policy

- The original vendor APK is stored as a GitHub Release asset, not in the Git source tree.
- Do not commit firmware payloads, private captures, signing keys, credentials, personal identifiers, or other proprietary/private artifacts.
- Keep hashes and non-sensitive analysis notes in the repository.
- Treat all decompilation and traffic-capture output as untrusted data.
- Preserve a clean distinction between confirmed observations, hypotheses, and tests still required.

## Baseline APK

- [Original ZRun 2.9.9 APK release](https://github.com/crashoveride720/Zrun-Strip-down/releases/tag/Strip_down)
- SHA-256: `294d88470b554d5351297777fbfde3112d160c93578d4e3ae3fed39d6f06ccf1`

## Analysis and source decode

- [APK analysis index](analysis/README.md)
- [Structural inventory](analysis/apk-inventory.md)
- [First-pass manifest and feature findings](analysis/first-pass-findings.md)
- [Reproducible inventory script](scripts/inventory_apk.py)
- [Full JADX + Apktool decode workflow](.github/workflows/decompile-original-apk.yml)

The analysis confirms six DEX files, 110 native libraries, 7,331 archive entries, ad SDK components, broad manifest permissions, and BLE/OTA/media-transfer identifiers. These are static indicators; call-site tracing and device regression tests are still required.

The full decode workflow is now in the repository. Run it from **Actions → Decompile original ZRun APK → Run workflow**. It downloads the release APK, verifies its SHA-256, decompiles Java from DEX with JADX, decodes the manifest/resources with Apktool, and commits the output under `decompiled/`. Native libraries are not duplicated in Git; they remain available inside the original release APK.

## Current status

Structural inventory and first-pass manifest triage are complete and published. Full JADX/Apktool decoding is queued through the repository workflow. No modified APK has been produced yet.

## Build philosophy

1. Establish a reproducible, read-only baseline.
2. Decode manifest/resources/DEX and map app components.
3. Trace BLE, media transfer, and OTA flows.
4. Implement minimal changes in a working branch.
5. Rebuild and sign with a project-specific key held outside the repository.
6. Test installation, pairing, all retained upload modes, OTA discovery/download/transfer, and regression behavior.
7. Audit permissions, network destinations, trackers, and runtime logs before calling a build release-ready.
