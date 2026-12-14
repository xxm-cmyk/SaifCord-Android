# SaifCord Android

SaifCord Android is a Discord mobile client modification built on the Valenced codebase, with SaifCord branding and a shared plugin development model for Android and Desktop.

## Project direction

- Reuse and adapt the Valenced Android loader, bundle, and plugin ecosystem.
- Keep attribution and comply with the upstream licenses for every reused component.
- Build the SaifCord Plugin SDK as a shared contract for Android and Desktop.
- Require every plugin to declare its target platform: `android`, `desktop`, or `universal`.
- Reject incompatible plugins before installation or execution with a clear compatibility message.

## Repository layout

- `plugin-sdk/`: platform-neutral plugin manifest types and compatibility checks.
- `docs/PLUGIN_SYSTEM.md`: plugin architecture and authoring rules.
- `examples/plugins/`: example plugin declarations for each platform.
- `upstream/valenced/`: reserved for the pinned upstream source integration after the import and license audit.

## Plugin platform declaration

Every plugin source starts with exactly one platform directive:

```ts
// @platform android
```

Supported values are `android`, `desktop`, and `universal`. The build tooling validates this directive against the plugin manifest. A platform-specific plugin must not be installed on the other platform.

## Current status

The shared plugin contract is being implemented first. The Valenced runtime integration follows after the exact upstream revision, build requirements, and license notices are pinned.
