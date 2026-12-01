# Feature retention and removal matrix

| Area | Decision | Validation required |
|---|---|---|
| BLE discovery/pair/connect | Retain | Scan, connect, reconnect, permissions, Android-version behavior |
| E05 command/control protocol | Retain | Confirm services, characteristics, commands and notifications |
| Single image upload | Retain | Upload and verify display on badge |
| Multi-image upload | Retain | Upload sequence, ordering, storage behavior |
| GIF upload | Retain | Frame count, timing, dimensions and loop behavior |
| Video upload | Retain | Original converter/dial path, codec and transfer constraints |
| Firmware upgrade UI | Retain if feasible | Find metadata/check endpoint, binary download, integrity check and transfer flow |
| OTA libraries/classes | Preserve until mapped | Identify exact call path and compatibility dependencies |
| Local activity log | Add | BLE state changes, transfer progress/errors, OTA stages; no secrets or personal content |
| Ads | Remove | Confirm no core dependency; verify no ad init/network requests |
| Analytics/attribution/OAID | Remove | Verify no SDK initialization, identifier access, telemetry endpoints |
| SMS/message reading | Remove | Remove UI/service/notification access and related permissions |
| Calculator | Remove | Identify entry points/resources and references |
| Countdown | Remove | Identify entry points/resources and references |
| Business cards | Remove | Identify entry points/resources and references |
| Camera-trigger features | Remove | Identify UI, receivers/services, camera permission use |
| Unnecessary permissions | Remove | Permission-to-feature mapping and regression tests |
| Unnecessary vendor services | Remove | Manifest/call-graph/runtime validation |

## Change-control rules

- Keep a baseline copy and hash.
- Make one logical change set at a time.
- Record every modified manifest component, class, resource, and library.
- Do not strip a shared SDK or native library until dependency tracing and regression tests establish it is safe.
- Keep OTA support in scope; if its update server or firmware path cannot be validated, document the limitation rather than silently deleting the feature.
