package com.saifcord.android.plugins.api

import android.content.Context

/**
 * Entry point implemented by an Android plugin module compiled for SaifCord.
 *
 * Plugins are registered by the host application. The first runtime version does
 * not execute downloaded APKs, DEX files, scripts, or arbitrary code.
 */
interface SaifCordPlugin {
    val manifest: PluginManifest

    fun onEnable(context: PluginContext) = Unit

    fun onDisable(context: PluginContext) = Unit
}

/**
 * A deliberately small host context. Avoid exposing unrestricted host internals
 * to plugins; add capability-specific APIs as the plugin system grows.
 */
class PluginContext internal constructor(
    val applicationContext: Context
)
