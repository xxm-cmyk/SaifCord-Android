package com.saifcord.android.plugins.api

/**
 * Metadata required by every Android SaifCord plugin.
 *
 * This API is Android-only and intentionally independent from the Windows plugin format.
 */
data class PluginManifest(
    val id: String,
    val name: String,
    val description: String,
    val version: String,
    val author: String,
    val minHostApi: Int,
    val platform: PluginPlatform = PluginPlatform.ANDROID,
    val permissions: Set<PluginPermission> = emptySet()
) {
    init {
        require(id.matches(Regex("[a-z0-9][a-z0-9._-]{2,63}"))) {
            "Plugin id must be a stable lowercase identifier"
        }
        require(name.isNotBlank()) { "Plugin name cannot be blank" }
        require(version.isNotBlank()) { "Plugin version cannot be blank" }
        require(minHostApi > 0) { "minHostApi must be positive" }
    }
}

enum class PluginPlatform {
    ANDROID
}

/**
 * Capabilities must be declared in the manifest before a plugin can be reviewed.
 * New permissions should be added deliberately, not granted implicitly.
 */
enum class PluginPermission {
    READ_MANAGER_SETTINGS,
    SHOW_MANAGER_UI
}
