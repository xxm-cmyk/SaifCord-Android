# Android runtime integration boundary

This directory describes SaifCord's integration boundary around the pinned Valenced Android loader.

## Current upstream facts

- Valenced Android module: `:android`
- Android package/namespace upstream: `app.valenced.xposed`
- Discord target package: `com.discord`
- Xposed API level declared upstream: `82`
- Android minimum SDK: `24`
- Java toolchain: `25`
- Bundle runtime: Deno-built Hermes bundle, embedded as Android assets
- Pinned source: `9ca0d587c8b5a7efce554276d2a213eb84976c29`

The upstream Android APK is a loader/module for the official Discord app. It is **not** a standalone Discord client APK. The current CI artifact is deliberately named as an upstream debug build and must not be presented as a finished SaifCord release.

## SaifCord plugin compatibility boundary

The shared SDK remains the source of truth for plugin platform and API-version compatibility. Android integration must check the SaifCord manifest before forwarding a plugin to the Valenced Android plugin runtime.

- `android`: eligible for Android runtime after manifest and source checks.
- `desktop`: rejected on Android.
- `universal`: eligible only when it uses the documented shared SaifCord API surface.
- A compatibility pass is not a security review. Third-party plugin code still needs trust and permission controls.

## Implemented in this repository

- A written Android bridge contract in `PLUGIN_BRIDGE_CONTRACT.md`.
- Stable compatibility error codes and the required pre-load sequence.
- Shared SDK conformance tests covering Android, Desktop, and Universal platform declarations.
- CI builds the pinned upstream Android module and runs upstream Kotlin/Bundle tests.

These are specifications and automated checks. They do not mean the Android runtime has been patched to enforce the SaifCord gate yet.

## Remaining integration work

1. Implement the Android-side manifest parser and compatibility gate in the actual Android runtime.
2. Adapt the Valenced plugin bridge without breaking existing Android plugin support.
3. Add SaifCord-owned branding and package identity in a maintained integration layer.
4. Build and test the SaifCord-branded module and verify installation on a supported test device.
5. Review distribution and license obligations before publishing artifacts.
