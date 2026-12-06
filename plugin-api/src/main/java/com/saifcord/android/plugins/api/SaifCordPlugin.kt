package com.saifcord.android.plugins.api

import android.content.Context
import android.content.SharedPreferences

/**
 * Entry point implemented by an Android plugin module compiled for SaifCord.
 *
 * The first runtime version registers trusted plugin modules with the host.
 * It does not execute downloaded APKs, DEX files, scripts, or arbitrary code.
 */
interface SaifCordPlugin {
    val manifest: PluginManifest

    fun onEnable(context: PluginContext) = Unit

    fun onDisable(context: PluginContext) = Unit
}

/**
 * Small per-plugin context. Each plugin receives its own private preferences
 * namespace instead of direct access to the host Activity or application object.
 */
class PluginContext internal constructor(
    context: Context,
    val pluginId: String,
    val hostApiVersion: Int
) {
    private val appContext = context.applicationContext

    val preferences: SharedPreferences
        get() = appContext.getSharedPreferences(
            "saifcord_plugin_data_$pluginId",
            Context.MODE_PRIVATE
        )
}
