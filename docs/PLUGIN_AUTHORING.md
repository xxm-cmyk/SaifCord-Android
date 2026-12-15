# SaifCord Plugin Authoring Contract

This guide defines the shared plugin contract for SaifCord Android and Desktop.

## 1. Declare the target platform

The first non-empty line in the plugin entry source must be exactly one of:

```ts
// @platform android
// @platform desktop
// @platform universal
```

The manifest `platform` value must match the source directive. A mismatch is rejected.

## 2. Manifest

Every plugin ships a `saifcord.plugin.json` file using schema version 1:

```json
{
  "schemaVersion": 1,
  "id": "dev.example.my-plugin",
  "name": "My Plugin",
  "version": "1.0.0",
  "platform": "universal",
  "apiVersion": {
    "min": { "major": 1, "minor": 0, "patch": 0 },
    "max": { "major": 1, "minor": 9, "patch": 9 }
  },
  "entry": "src/index.ts"
}
```

The plugin API range is inclusive. Hosts reject a plugin when their API version falls outside that range.

## 3. Universal means shared APIs only

A universal plugin may only depend on the documented SaifCord shared API. It must not import Android framework, Xposed, desktop operating-system, or platform-specific UI APIs. If it needs a platform-specific capability, publish separate Android and Desktop plugins or split the feature behind a future capability API.

The platform label is a compatibility declaration, not a sandbox. It does not make untrusted code safe.

## 4. Host compatibility checks

Both hosts must perform these checks before installation and again before loading:

1. Parse the manifest and reject unknown schema versions.
2. Validate required fields, plugin ID, semantic version, entry path, and API range.
3. Read the first non-empty line of the entry source and compare its platform directive with the manifest.
4. Reject platform mismatch.
5. Reject an incompatible host API version.
6. Apply host permission and trust policy before executing plugin code.

Android accepts `android` and `universal`. Desktop accepts `desktop` and `universal`.

## 5. User-facing compatibility message

For a platform mismatch, use:

> هذه الإضافة غير متوافقة مع نسختك.

Do not silently skip the plugin or attempt to run it on the wrong host.

## 6. Shared conformance tests

The `plugin-sdk/tests` suite is the reference behavior for both clients. Android and Desktop adapters should run the same test vectors against their native manifest readers before either adapter is considered complete.
