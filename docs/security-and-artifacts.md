# Security, privacy, and artifact handling

## Repository exclusions

Never commit:
- Original ZRun APK or modified APKs.
- Vendor firmware blobs or downloaded OTA payloads.
- Private BLE/USB traffic captures unless explicitly reviewed and redacted.
- User/device identifiers, Bluetooth MAC addresses, access tokens, credentials, phone numbers, message/contact data.
- Android signing keystores, private keys, passwords, or local.properties.

## Logging policy

The added diagnostic log must be local-only by default. It must not include media contents, message contents, contacts, credentials, or raw tokens. Stable device identifiers should be redacted or hashed where possible.

## Security claims

A rebuilt APK is not automatically safe because ads or analytics were removed. Validate:
- Manifest permissions/components.
- Embedded SDKs and native libraries.
- Runtime network destinations and DNS behavior.
- Dynamic code loading and downloaded code/firmware handling.
- Storage and exported component exposure.
- Signing identity and install/update behavior.

Use precise claims such as "analytics SDK initialization removed and verified by static/runtime checks"; avoid unsupported claims such as "malware-free."
