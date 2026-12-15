import {
  checkPluginCompatibility,
  validatePlatformDeclaration,
} from "../src/index.ts";

const manifest = {
  schemaVersion: 1,
  id: "dev.saifcord.matrix.fixture",
  name: "Platform Matrix Fixture",
  version: "1.0.0",
  platform: "android",
  apiVersion: {
    min: { major: 1, minor: 0, patch: 0 },
    max: { major: 1, minor: 9, patch: 9 },
  },
  entry: "src/index.ts",
};

Deno.test("Android plugin matrix: Android accepts, Desktop rejects", () => {
  const android = checkPluginCompatibility(manifest, {
    platform: "android",
    apiVersion: "1.0.0",
  });
  const desktop = checkPluginCompatibility(manifest, {
    platform: "desktop",
    apiVersion: "1.0.0",
  });

  if (!android.compatible) throw new Error("Android host should accept Android plugin.");
  if (desktop.status !== "platform_mismatch") {
    throw new Error("Desktop host must reject Android-only plugin.");
  }
});

Deno.test("Desktop plugin matrix: Desktop accepts, Android rejects", () => {
  const desktopManifest = { ...manifest, platform: "desktop" };
  const desktop = checkPluginCompatibility(desktopManifest, {
    platform: "desktop",
    apiVersion: "1.0.0",
  });
  const android = checkPluginCompatibility(desktopManifest, {
    platform: "android",
    apiVersion: "1.0.0",
  });

  if (!desktop.compatible) throw new Error("Desktop host should accept Desktop plugin.");
  if (android.status !== "platform_mismatch") {
    throw new Error("Android host must reject Desktop-only plugin.");
  }
});

Deno.test("Universal plugin declaration is explicit and accepted", () => {
  const source = "// @platform universal\nexport const plugin = {};";
  const result = validatePlatformDeclaration(source, "universal");
  if (!result.valid) throw new Error(result.error ?? "Expected a valid universal directive.");
});

Deno.test("platform directive must be the first non-empty source line", () => {
  const source = "/* header */\n// @platform android\nexport const plugin = {};";
  const result = validatePlatformDeclaration(source, "android");
  if (result.valid) throw new Error("A directive after another source line must fail.");
});
