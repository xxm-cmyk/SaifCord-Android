# SaifCord Android

SaifCord Android is a Discord mobile client modification built on the pinned Valenced Android runtime, with SaifCord branding and a shared plugin development model for Android and Desktop.

## Project direction

- Adapt the Valenced Android loader and embedded client bundle.
- Preserve upstream history, attribution, and applicable GPL-3.0 / AGPL-3.0 notices.
- Keep the SaifCord Plugin SDK as the shared contract for Android and Desktop.
- Require every plugin to declare `android`, `desktop`, or `universal`.
- Reject incompatible plugins before installation and loading.

## Repository layout

- `plugin-sdk/`: shared manifest types and platform/API compatibility checks.
- `examples/plugins/`: Android, Desktop, and Universal manifest examples.
- `upstream/valenced/`: pinned Valenced source submodule.
- `integration/android/`: SaifCord Android runtime integration contract.
- `docs/PLUGIN_SYSTEM.md`: shared plugin architecture.
- `docs/VALENCED_INTEGRATION.md`: upstream source and license notes.

## Current status

- [x] Shared plugin manifest and compatibility SDK.
- [x] Valenced source pinned as a Git submodule.
- [x] CI verifies the upstream pin and SDK tests.
- [ ] Build and test the upstream Android loader in SaifCord CI.
- [ ] Add the Android-side SaifCord plugin compatibility gate.
- [ ] Apply SaifCord package identity, name, icons, and UI branding.
- [ ] Produce and device-test a SaifCord-branded Android build.

**Important:** Valenced's Android APK is an Xposed loader/module targeting the official Discord app. It is not a standalone Discord client. Until branding and runtime integration are complete, any CI APK is an upstream test artifact, not a SaifCord release.

## Build prerequisites

The pinned upstream revision requires JDK 25 and Deno 2.9.7. The Windows Java 8 installation is not sufficient for this revision.
