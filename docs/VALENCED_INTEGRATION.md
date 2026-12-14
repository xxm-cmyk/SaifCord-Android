# Valenced integration

SaifCord Android uses Valenced as its upstream Android client-modification core.

## Pinned source

- Upstream: https://github.com/Valenced/valenced
- Path: `upstream/valenced`
- Pinned commit: `9ca0d587c8b5a7efce554276d2a213eb84976c29`
- Upstream license: GPL-3.0
- Discord patching component: AGPL-3.0, with its own notices

The source is tracked as a Git submodule so that upstream history, attribution, and license files remain intact. Initialize it after cloning with:

```sh
git submodule update --init --recursive
```

## What is included upstream

- Android Xposed loader and its bridge.
- Kotlin plugin APIs and Android native integration.
- TypeScript/Hermes client bundle.
- Existing plugin runtime, plugin repository discovery, install/update lifecycle, and bundled plugins.
- Android patching project, kept under its own AGPL-3.0 terms.

## SaifCord integration policy

1. Keep the upstream submodule pinned until a deliberate, reviewed upgrade.
2. Implement SaifCord branding and product-specific changes in SaifCord-owned integration layers where possible.
3. Preserve upstream license and copyright notices for all copied or modified upstream components.
4. Keep the SaifCord shared plugin manifest and platform compatibility contract as the cross-platform package contract.
5. Do not claim all Valenced plugins are automatically cross-platform. Existing Android plugins remain Android plugins unless a compatible Desktop implementation exists.
6. Run upstream and SaifCord SDK tests before accepting an upstream revision.

## Current scope

This step pins the Android runtime source. It does not yet produce a standalone APK or manager app. The next integration work is to map the Valenced Gradle modules and bundle build into SaifCord's build pipeline, then apply the SaifCord package identity and branding.
