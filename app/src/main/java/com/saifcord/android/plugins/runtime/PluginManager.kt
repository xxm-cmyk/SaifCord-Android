package com.saifcord.android.plugins.runtime

import android.content.Context
import com.saifcord.android.plugins.api.PluginContext
import com.saifcord.android.plugins.api.PluginManifest
import com.saifcord.android.plugins.api.PluginPlatform
import com.saifcord.android.plugins.api.SaifCordPlugin

/**
 * Owns plugin compatibility checks, lifecycle calls, and persisted enabled state.
 */
class PluginManager(
    context: Context,
    private val registry: PluginRegistry,
    private val hostApiVersion: Int = HOST_API_VERSION
) {
    private val appContext = context.applicationContext
    private val preferences = appContext.getSharedPreferences(
        PREFERENCES_NAME,
        Context.MODE_PRIVATE
    )
    private fun pluginContext(plugin: SaifCordPlugin) =
        PluginContext(appContext, plugin.manifest.id, hostApiVersion)

    fun installedPlugins(): List<PluginManifest> =
        registry.all().map { it.manifest }

    fun isEnabled(pluginId: String): Boolean =
        preferences.getBoolean(enabledKey(pluginId), false)

    fun isCompatible(plugin: SaifCordPlugin): Boolean =
        plugin.manifest.platform == PluginPlatform.ANDROID &&
            hostApiVersion >= plugin.manifest.minHostApi

    /**
     * Re-runs onEnable for registered plugins that were enabled before process death.
     * A plugin that fails to restore is disabled so it cannot repeatedly crash startup.
     */
    @Synchronized
    fun activatePersistedPlugins() {
        registry.all().forEach { plugin ->
            if (isEnabled(plugin.manifest.id)) {
                try {
                    if (isCompatible(plugin)) {
                        plugin.onEnable(pluginContext(plugin))
                    } else {
                        preferences.edit().putBoolean(enabledKey(plugin.manifest.id), false).apply()
                    }
                } catch (_: Exception) {
                    preferences.edit().putBoolean(enabledKey(plugin.manifest.id), false).apply()
                }
            }
        }
    }

    /**
     * Returns null on success, or a user-readable error when the state change fails.
     */
    @Synchronized
    fun setEnabled(pluginId: String, enabled: Boolean): String? {
        val plugin = registry.find(pluginId)
            ?: return "الإضافة غير مسجلة في SaifCord"

        if (isEnabled(pluginId) == enabled) return null

        if (enabled && !isCompatible(plugin)) {
            return "هذه الإضافة تحتاج إصدارًا أحدث من واجهة SaifCord"
        }

        return try {
            if (enabled) {
                plugin.onEnable(pluginContext(plugin))
            } else {
                plugin.onDisable(pluginContext(plugin))
            }
            preferences.edit().putBoolean(enabledKey(pluginId), enabled).apply()
            null
        } catch (error: Exception) {
            error.message?.takeIf { it.isNotBlank() }
                ?: "تعذر تغيير حالة الإضافة"
        }
    }

    private fun enabledKey(pluginId: String) = "plugin_enabled_$pluginId"

    companion object {
        const val HOST_API_VERSION = 1
        private const val PREFERENCES_NAME = "saifcord_android_plugins"
    }
}
