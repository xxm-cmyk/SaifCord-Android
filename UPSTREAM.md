# Valenced upstream baseline

SaifCord Android is based on the Valenced mobile client modification.

- Repository: https://github.com/Valenced/valenced
- Selected branch at audit: `main`
- Pinned source commit: `9ca0d587c8b5a7efce554276d2a213eb84976c29`
- Commit date: 2026-12-08
- Current upstream release observed during the audit: `1.3.0`

## Relevant upstream architecture

- `bundle`: TypeScript/Hermes code loaded inside the official Discord mobile app.
- `core`: Kotlin Multiplatform shared loader/plugin infrastructure.
- `android`: Android Xposed loader and native plugin API.
- `android/patches`: Discord patching project used by the manager; separately licensed.

## License obligations

The upstream repository declares GPL-3.0. The `android/patches` component declares AGPL-3.0 and includes its own license and notice files. Any source imported or modified from those components must retain the applicable notices and comply with the corresponding license terms. Do not remove upstream copyright or attribution.

This file records the inspected baseline. It does not mean upstream source has already been copied into this repository.
