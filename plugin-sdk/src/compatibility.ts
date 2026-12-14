import {
  compareApiVersions,
  parseApiVersion,
  validateManifest,
  type PluginPlatform,
  type SaifCordPluginManifest,
} from "./manifest.ts";

export type CompatibilityStatus =
  | "compatible"
  | "platform_mismatch"
  | "api_version_mismatch"
  | "invalid_manifest";

export interface CompatibilityResult {
  compatible: boolean;
  status: CompatibilityStatus;
  message: string;
  requiredPlatform?: PluginPlatform;
  errors?: string[];
}

export interface PluginHost {
  platform: Exclude<PluginPlatform, "universal">;
  apiVersion: string;
}

export function checkPluginCompatibility(
  manifestValue: unknown,
  host: PluginHost,
): CompatibilityResult {
  const validation = validateManifest(manifestValue);
  if (!validation.valid) {
    return {
      compatible: false,
      status: "invalid_manifest",
      message: "تعذّر التحقق من توافق الإضافة.",
      errors: validation.errors,
    };
  }

  const manifest = manifestValue as SaifCordPluginManifest;

  if (manifest.platform !== "universal" && manifest.platform !== host.platform) {
    return {
      compatible: false,
      status: "platform_mismatch",
      message: "هذه الإضافة غير متوافقة مع نسختك.",
      requiredPlatform: manifest.platform,
    };
  }

  const hostVersion = parseApiVersion(host.apiVersion);
  const min = parseApiVersion(
    `${manifest.apiVersion.min.major}.${manifest.apiVersion.min.minor}.${manifest.apiVersion.min.patch}`,
  );
  const max = parseApiVersion(
    `${manifest.apiVersion.max.major}.${manifest.apiVersion.max.minor}.${manifest.apiVersion.max.patch}`,
  );

  if (
    !hostVersion ||
    !min ||
    !max ||
    compareApiVersions(hostVersion, min) < 0 ||
    compareApiVersions(hostVersion, max) > 0
  ) {
    return {
      compatible: false,
      status: "api_version_mismatch",
      message: "هذه الإضافة تحتاج إصدارًا مختلفًا من SaifCord Plugin API.",
    };
  }

  return {
    compatible: true,
    status: "compatible",
    message: "الإضافة متوافقة مع نسختك.",
  };
}
