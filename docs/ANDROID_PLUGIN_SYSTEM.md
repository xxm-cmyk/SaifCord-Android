# SaifCord Android Plugin System

## Goal

SaifCord Android has its own plugin API. It is not compatible with SaifCord Windows plugins, Vencord plugins, Revenge plugins, or Esharq plugins.

The plugin API lives in the standalone Gradle module:

- `:plugin-api` — public plugin contract, metadata, and per-plugin context.
- `:app` — plugin registry, lifecycle manager, persisted enabled state, and Arabic UI.

## Current runtime model

The first implementation uses Android plugin modules compiled and bundled with the SaifCord host app. The host explicitly registers each plugin in `SaifCordApplication.registerAndroidPlugins()`.

This is intentional: this version does not load arbitrary downloaded APK, DEX, JAR, or JavaScript code. A remote plugin marketplace and installable plugin packages are not implemented yet.

## Plugin contract

Every plugin implements `SaifCordPlugin` and provides a `PluginManifest` containing:

- Stable lowercase plugin ID.
- Display name and description.
- Plugin version and author.
- Minimum supported SaifCord Android Plugin API version.
- Android platform identifier.
- Declared capability permissions.

The current API version is **1**.

## Minimal example

A plugin module can implement the API like this:

```kotlin
class ExamplePlugin : SaifCordPlugin {
    override val manifest = PluginManifest(
        id = "example.hello",
        name = "Hello SaifCord",
        description = "A minimal Android plugin example",
        version = "1.0.0",
        author = "Plugin Author",
        minHostApi = 1
    )

    override fun onEnable(context: PluginContext) {
        context.preferences.edit()
            .putBoolean("initialized", true)
            .apply()
    }

    override fun onDisable(context: PluginContext) {
        context.preferences.edit()
            .putBoolean("initialized", false)
            .apply()
    }
}
```

Register it from `SaifCordApplication.registerAndroidPlugins()`:

```kotlin
AndroidPluginCatalog.registry.register(ExamplePlugin())
```

The plugin module must be included as a Gradle dependency of the host app.

## Lifecycle and storage

- The manager checks the plugin's platform and minimum host API version.
- Enable and disable callbacks are called when the user changes the switch.
- Enabled state is persisted between app launches.
- Enabled plugins receive `onEnable` again when the host process starts.
- Each plugin receives a `PluginContext` with its own private preferences namespace.
- A plugin that fails during startup restoration is disabled to avoid a repeated startup failure.

## Security and current limitations

The manifest permission list is metadata for review; runtime permission enforcement is not implemented yet. Do not treat a declared permission as an enforced security boundary.

Plugins are trusted code compiled into the host app in this first version. Do not register unreviewed plugin code.

The current system manages plugins that extend SaifCord Android itself. It does not inject code into the official Discord app, modify Discord's private data, or make Windows plugins run on Android.

## Planned next stages

1. Add capability-specific APIs and enforce declared permissions.
2. Add plugin settings and UI contribution points.
3. Define a signed Android plugin package and repository index.
4. Implement explicit user-consented installation, signature verification, compatibility checks, and safe update/rollback behavior before considering external plugin loading.
