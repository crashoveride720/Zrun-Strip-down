# APK analysis outputs

These documents are derived from the original ZRun 2.9.9 release asset and its JADX/Apktool extraction.

## Reports

- [APK structural inventory](apk-inventory.md)
- [First-pass manifest and feature findings](first-pass-findings.md)
- [Application architecture and network audit](application-architecture-and-network-audit.md)
- [Upgrade URL, request construction, and cloud flow](upgrade-url-and-request-construction.md)
- [Decompilation gap audit](decompilation-gap-audit.md)

## Original APK

The original APK is kept as a GitHub Release asset, not committed into the source tree.

- Filename: `com.zijun.zrun_2.9.9.apk`
- Package: `com.zijun.zrun`
- Version: `2.9.9`
- Build: `2026112019`
- SHA-256: `294d88470b554d5351297777fbfde3112d160c93578d4e3ae3fed39d6f06ccf1`

The inventory is reproducible with [scripts/inventory_apk.py](../scripts/inventory_apk.py).

## Analysis status

- APK structure, manifest, JADX source reconstruction, and Apktool resource extraction are present in the repository.
- The architecture/network audit covers the app's device families, major feature groups, BLE stacks, outside-service integrations, and update mechanisms.
- The dedicated upgrade trace documents the COS config fetch/fallback, serial remapping, dev/prod URL selection, JSON request fields, response schema, dynamic firmware URL, and BLE OTA handoff.
- This is static reverse engineering. JADX reported 199 decompilation errors; native libraries and the original Gradle/build/signing project are not recovered.
- No modified APK has been built or flashed. Runtime captures are still needed to prove actual request headers, live response values, firmware host, and E05 compatibility.
