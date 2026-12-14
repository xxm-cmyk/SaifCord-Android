import { PLUGIN_PLATFORMS, type PluginPlatform } from "./manifest.ts";

export interface PlatformDirectiveResult {
  platform: PluginPlatform | null;
  valid: boolean;
  error?: string;
}

/**
 * Reads the required // @platform directive from the first non-empty source line.
 * The packager must compare this value with saifcord.plugin.json.
 */
export function readPlatformDirective(source: string): PlatformDirectiveResult {
  const firstLine = source
    .split(/\r?\n/)
    .map((line) => line.trim())
    .find((line) => line.length > 0);

  if (!firstLine || !firstLine.startsWith("// @platform ")) {
    return {
      platform: null,
      valid: false,
      error: "The first non-empty line must declare // @platform android|desktop|universal.",
    };
  }

  const value = firstLine.slice("// @platform ".length).trim();
  if (!PLUGIN_PLATFORMS.includes(value as PluginPlatform)) {
    return {
      platform: null,
      valid: false,
      error: "Unknown platform. Use android, desktop, or universal.",
    };
  }

  return { platform: value as PluginPlatform, valid: true };
}

export function validatePlatformDeclaration(
  source: string,
  manifestPlatform: PluginPlatform,
): PlatformDirectiveResult {
  const directive = readPlatformDirective(source);
  if (!directive.valid) return directive;

  if (directive.platform !== manifestPlatform) {
    return {
      platform: directive.platform,
      valid: false,
      error: "The source @platform directive does not match saifcord.plugin.json.",
    };
  }

  return directive;
}
