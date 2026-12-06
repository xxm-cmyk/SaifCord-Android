package com.saifcord.android.plugins.api

import android.content.Context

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
 * A deliberately small host context. Add capability-specific APIs as the
 * plugin system grows instead of exposing unrestricted host internals.
 */
class PluginContext internal constructor(
    val applicationContext: Context
)
