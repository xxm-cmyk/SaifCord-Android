# SaifCord Plugin System

## Goals

SaifCord Android and SaifCord Desktop share one plugin contract, one manifest format, and one compatibility policy. They do not have to share the same native runtime implementation.

## Platform model

| Declaration | Android | Desktop |
| --- | --- | --- |
| `android` | Supported | Rejected |
| `desktop` | Rejected | Supported |
| `universal` | Supported | Supported |

A universal plugin may only use APIs included in the shared SaifCord Plugin API. Platform-specific functionality belongs in platform-specific plugins or optional platform adapters.

## Source declaration

The first line of a plugin entry file must declare its target:

```ts
// @platform universal
```

Allowed values: `android`, `desktop`, `universal`.

The packager reads this directive and checks that it matches `saifcord.plugin.json`. A mismatch is a build error. The manifest is authoritative at runtime.

## Manifest

Each package contains `saifcord.plugin.json` with:

- `schemaVersion`: manifest schema version.
- `id`: stable reverse-DNS identifier.
- `name` and `version`.
- `platform`: `android`, `desktop`, or `universal`.
- `apiVersion.min` and `apiVersion.max`: inclusive supported Plugin API range.
- `entry`: plugin entry module.

## Compatibility policy

Before installation or execution, the host checks:

1. The manifest is valid and uses a supported schema.
2. The plugin platform matches the current host, or is `universal`.
3. The host Plugin API version is inside the plugin's inclusive supported range.
4. Required dependencies are present and compatible (dependency resolution will be added to the runtime integration).

If the platform does not match, show:

> هذه الإضافة غير متوافقة مع نسختك.

The details view should identify whether the plugin requires Android or Desktop. Unknown or malformed metadata must fail closed; it must never be treated as compatible.

## Runtime architecture

- Shared contract: manifest, platform identifiers, API versioning, and compatibility rules.
- Android adapter: maps shared plugin capabilities to the Valenced Android bundle/native bridge.
- Desktop adapter: maps the same shared capabilities to SaifCord Desktop's runtime.
- Compatibility layer: preserves support for eligible Valenced plugins while clearly identifying Android-only APIs.
- UI: displays supported platform and compatibility status before installation.

The shared SDK does not promise that arbitrary Android and Desktop code can run unchanged. It guarantees a shared declaration and API contract; each host supplies its own adapter.

## Security

Plugins are executable code. Compatibility is not a security review. The host must separately enforce permissions, isolate risky operations where possible, and require explicit approval for privileged capabilities.
