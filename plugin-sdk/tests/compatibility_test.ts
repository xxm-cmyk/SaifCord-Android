import {
  checkPluginCompatibility,
  validateManifest,
  validatePlatformDeclaration,
} from "../src/index.ts";

const baseManifest = {
  schemaVersion: 1,
  id: "dev.saifcord.tests.sample",
  name: "Sample Plugin",
  version: "1.0.0",
  platform: "universal",
  apiVersion: {
    min: { major: 1, minor: 0, patch: 0 },
    max: { major: 1, minor: 9, patch: 9 },
  },
  entry: "src/index.ts",
};

Deno.test("accepts a valid plugin manifest", () => {
  const result = validateManifest(baseManifest);
  if (!result.valid) throw new Error(result.errors.join("\n"));
});

Deno.test("allows universal plugins on Android and Desktop", () => {
  for (const platform of ["android", "desktop"] as const) {
    const result = checkPluginCompatibility(baseManifest, {
      platform,
      apiVersion: "1.2.0",
    });
    if (!result.compatible) throw new Error(result.message);
  }
});

Deno.test("rejects Android-only plugins on Desktop", () => {
  const result = checkPluginCompatibility(
    { ...baseManifest, platform: "android" },
    { platform: "desktop", apiVersion: "1.2.0" },
  );
  if (result.status !== "platform_mismatch") {
    throw new Error("Expected platform_mismatch.");
  }
  if (result.message !== "هذه الإضافة غير متوافقة مع نسختك.") {
    throw new Error("Expected the Arabic incompatibility message.");
  }
});

Deno.test("rejects hosts outside the plugin API range", () => {
  const result = checkPluginCompatibility(baseManifest, {
    platform: "android",
    apiVersion: "2.0.0",
  });
  if (result.status !== "api_version_mismatch") {
    throw new Error("Expected api_version_mismatch.");
  }
});

Deno.test("requires source directive to match manifest platform", () => {
  const result = validatePlatformDeclaration(
    "// @platform desktop\nexport const plugin = {};",
    "android",
  );
  if (result.valid) throw new Error("Expected mismatched declaration to fail.");
});
