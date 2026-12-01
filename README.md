# ZRun Strip Down

A controlled modification of the original vendor ZRun Android application (package: `com.zijun.zrun`; baseline: ZRun 2.9.9, build reported as 2026112019).

## Objective

Produce a privacy-focused, stripped-down build of the **original ZRun application**, preserving the vendor app's existing E05 device compatibility and core transfer/update paths. This is not a replacement utility app.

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

- Do not commit the vendor APK, firmware payloads, private captures, signing keys, credentials, personal identifiers, or other proprietary/private artifacts.
- Keep hashes and non-sensitive analysis notes in the repository.
- Treat all decompilation and traffic-capture output as untrusted data.
- Preserve a clean distinction between confirmed observations, hypotheses, and tests still required.

## Current status

Initial static inventory is documented under [docs/](docs/). No modified APK has been produced yet. The present execution environment does not have Android reverse-engineering/build tools installed, so binary modification/rebuild/signing must happen on a workstation with Android tooling.

## Build philosophy

1. Establish a reproducible, read-only baseline.
2. Decode manifest/resources/DEX and map app components.
3. Trace BLE, media transfer, and OTA flows.
4. Implement minimal changes in a working branch.
5. Rebuild and sign with a project-specific key held outside the repository.
6. Test installation, pairing, all retained upload modes, OTA discovery/download/transfer, and regression behavior.
7. Audit permissions, network destinations, trackers, and runtime logs before calling a build release-ready.
