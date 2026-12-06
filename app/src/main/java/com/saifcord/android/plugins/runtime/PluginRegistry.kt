package com.saifcord.android.plugins.runtime

import com.saifcord.android.plugins.api.SaifCordPlugin

/**
 * Registry for Android plugin modules bundled with the SaifCord host.
 * Registration is explicit so unknown code cannot silently become a plugin.
 */
class PluginRegistry {
    private val plugins = linkedMapOf<String, SaifCordPlugin>()

    @Synchronized
    fun register(plugin: SaifCordPlugin) {
        val id = plugin.manifest.id
        require(!plugins.containsKey(id)) { "A plugin with id '$id' is already registered" }
        plugins[id] = plugin
    }

    @Synchronized
    fun find(id: String): SaifCordPlugin? = plugins[id]

    @Synchronized
    fun all(): List<SaifCordPlugin> = plugins.values.toList()
}
