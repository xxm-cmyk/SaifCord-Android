export const PLUGIN_PLATFORMS = ["android", "desktop", "universal"] as const;

export type PluginPlatform = (typeof PLUGIN_PLATFORMS)[number];

export interface ApiVersion {
  major: number;
  minor: number;
  patch: number;
}

export interface PluginApiRange {
  min: ApiVersion;
  max: ApiVersion;
}

export interface SaifCordPluginManifest {
  schemaVersion: 1;
  id: string;
  name: string;
  version: string;
  platform: PluginPlatform;
  apiVersion: PluginApiRange;
  entry: string;
}

export interface ManifestValidationResult {
  valid: boolean;
  errors: string[];
}

const VERSION_PATTERN = /^(0|[1-9]\d*)\.(0|[1-9]\d*)\.(0|[1-9]\d*)$/;
const PLUGIN_ID_PATTERN = /^[a-z0-9]+(?:[.-][a-z0-9]+)+$/;

export function parseApiVersion(value: unknown): ApiVersion | null {
  if (typeof value === "string") {
    const match = VERSION_PATTERN.exec(value);
    if (!match) return null;
    return {
      major: Number(match[1]),
      minor: Number(match[2]),
      patch: Number(match[3]),
    };
  }

  if (!value || typeof value !== "object" || Array.isArray(value)) return null;
  const version = value as Record<string, unknown>;
  const parts = [version.major, version.minor, version.patch];
  if (!parts.every((part) => Number.isSafeInteger(part) && Number(part) >= 0)) return null;

  return {
    major: Number(version.major),
    minor: Number(version.minor),
    patch: Number(version.patch),
  };
}

export function compareApiVersions(a: ApiVersion, b: ApiVersion): number {
  if (a.major !== b.major) return a.major - b.major;
  if (a.minor !== b.minor) return a.minor - b.minor;
  return a.patch - b.patch;
}

export function validateManifest(value: unknown): ManifestValidationResult {
  const errors: string[] = [];
  if (!value || typeof value !== "object" || Array.isArray(value)) {
    return { valid: false, errors: ["Manifest must be a JSON object."] };
  }

  const manifest = value as Record<string, unknown>;
  if (manifest.schemaVersion !== 1) errors.push("Unsupported manifest schemaVersion.");
  if (typeof manifest.id !== "string" || !PLUGIN_ID_PATTERN.test(manifest.id)) {
    errors.push("id must be a reverse-DNS-style identifier using lowercase letters, digits, dots, or hyphens.");
  }
  if (typeof manifest.name !== "string" || !manifest.name.trim()) errors.push("name is required.");
  if (typeof manifest.version !== "string" || !VERSION_PATTERN.test(manifest.version)) {
    errors.push("version must use MAJOR.MINOR.PATCH format.");
  }
  if (typeof manifest.platform !== "string" || !PLUGIN_PLATFORMS.includes(manifest.platform as PluginPlatform)) {
    errors.push("platform must be android, desktop, or universal.");
  }
  if (typeof manifest.entry !== "string" || !manifest.entry.trim()) errors.push("entry is required.");

  const apiVersion = manifest.apiVersion;
  if (!apiVersion || typeof apiVersion !== "object" || Array.isArray(apiVersion)) {
    errors.push("apiVersion must contain min and max versions.");
  } else {
    const range = apiVersion as Record<string, unknown>;
    const min = parseApiVersion(range.min);
    const max = parseApiVersion(range.max);
    if (!min) errors.push("apiVersion.min must use MAJOR.MINOR.PATCH format.");
    if (!max) errors.push("apiVersion.max must use MAJOR.MINOR.PATCH format.");
    if (min && max && compareApiVersions(min, max) > 0) {
      errors.push("apiVersion.min cannot be greater than apiVersion.max.");
    }
  }

  return { valid: errors.length === 0, errors };
}
