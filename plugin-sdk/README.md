# SaifCord Plugin SDK

This package defines the platform-neutral contract shared by SaifCord Android and SaifCord Desktop.

## Declare the target platform

The first non-empty line in the plugin entry file is mandatory:

```ts
// @platform android
```

Use `android`, `desktop`, or `universal`.

## Manifest

Every plugin ships a `saifcord.plugin.json` file. See `../examples/plugins` for all three supported platform declarations.

## Compatibility check

Hosts call `checkPluginCompatibility(manifest, host)` before installing or executing a plugin. Unknown or malformed manifests are rejected.

## Important distinction

The SDK shares metadata, API versioning, and compatibility rules. It does not make platform-specific code portable. Universal plugins must restrict themselves to the shared SaifCord API.
