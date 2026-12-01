# ZRun 2.9.9 APK structural inventory

- Original APK: `com.zijun.zrun_2.9.9.apk`
- Size: 362,567,428 bytes
- SHA-256: `294d88470b554d5351297777fbfde3112d160c93578d4e3ae3fed39d6f06ccf1`
- ZIP entries: 7,331
- AndroidManifest.xml string-pool entries: 340
- DEX files: 6
- DEX string identifiers decoded: 281,015
- Native libraries: 110 (51 arm64-v8a, 59 armeabi-v7a)

## DEX inventory

| File | Bytes | SHA-256 | String IDs |
|---|---:|---|---:|
| classes.dex | 7,960,416 | `087fda4d3a78e48214214c0555c717a3145ef73fa699c0afca5eb7379fdf0fa0` | 47,466 |
| classes2.dex | 8,334,180 | `b77a37d7421b9242b40fff67b618654a17dbce64231d5a6aa2e4d31a3ac362c8` | 65,330 |
| classes3.dex | 8,658,864 | `4e1e0ef527fc5c8c742da93bb09d195700d675b2720e4f171d552412d643d23c` | 60,335 |
| classes4.dex | 8,648,324 | `08dad9f8ca9ed822281b7d24db7d63a7142485f60424584cf94fc08da28b978c` | 51,056 |
| classes5.dex | 9,112,028 | `315e6f57f3fcafff862d4231d3615edf6bc5d6595453e28263dc772248a40664` | 53,487 |
| classes6.dex | 331,552 | `d297f911f90eecd22b62f7556324e3497c63f396f21ce234ad0ce83cd9715de5` | 3,341 |

## Archive size by category

| Category | Entries | Uncompressed size |
|---|---:|---:|
| Native libraries | 110 | 259.4 MiB |
| DEX bytecode | 6 | 41.1 MiB |
| Android resources | 6,818 | 41.0 MiB |
| Assets | 275 | 35.9 MiB |
| Other | 30 | 8.0 MiB |
| META-INF | 92 | less than 0.1 MiB |

## Scope and limits

This inventory reads the APK ZIP structure, DEX headers/string identifiers, Android binary XML string pool, and native library file headers. It is a structural static triage, not a JADX source decompilation, Apktool resource decode, behavioral analysis, or security certification. A string match is an indicator only, not proof of runtime execution.

The original release asset is preserved unchanged. The recorded SHA-256 matches the asset metadata on the GitHub release.
