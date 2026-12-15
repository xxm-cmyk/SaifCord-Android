# SaifCord Android Plugin Bridge Contract

Status: specification only. This document does not claim that the Valenced runtime has been patched yet.

## Purpose

Keep Valenced's existing Android plugin runtime usable while placing SaifCord's shared manifest and compatibility policy in front of it.

## Required load sequence

1. Discover a plugin package without executing its entry point.
2. Read and parse `saifcord.plugin.json`.
3. Validate schema version, required fields, semantic version, entry path, and API range using behavior equivalent to `plugin-sdk/src/manifest.ts`.
4. Read the entry source and validate the first non-empty `@platform` directive.
5. Check the host platform as `android` and host API version as configured by SaifCord.
6. Apply permissions and trust decisions.
7. Only then adapt the accepted plugin to the Valenced plugin bridge.

Any failure before step 7 must prevent execution and return a stable error code.

## Error codes

| Code | Meaning | Arabic user message |
|---|---|---|
| `INVALID_MANIFEST` | Invalid JSON or unsupported manifest schema | تعذّر التحقق من الإضافة. |
| `PLATFORM_MISMATCH` | Plugin targets Desktop | هذه الإضافة غير متوافقة مع نسختك. |
| `API_VERSION_MISMATCH` | Host API is outside the declared range | هذه الإضافة تحتاج إصدارًا مختلفًا من SaifCord Plugin API. |
| `SOURCE_PLATFORM_MISMATCH` | Source directive differs from manifest | تعريف منصة الإضافة غير مطابق لملفها. |
| `PERMISSION_DENIED` | Required capability was not granted | لم تسمح بالأذونات المطلوبة لهذه الإضافة. |

## Compatibility and security

A compatible manifest is not proof that plugin code is safe. The Android adapter must not treat the platform directive as a security boundary. Permission enforcement, provenance, and execution isolation require separate implementation and review.

## Non-regression requirement

Existing Valenced plugins must not be deleted or rewritten as part of this adapter. The bridge should support a migration path and clearly distinguish legacy plugins from SaifCord-manifest plugins. Legacy support must never bypass SaifCord checks for plugins that declare the SaifCord manifest.
