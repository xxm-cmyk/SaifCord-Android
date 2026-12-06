package com.saifcord.android.plugins.runtime

/**
 * Single registry owned by the Android host.
 * Android plugin modules register here during application startup.
 */
object AndroidPluginCatalog {
    val registry = PluginRegistry()
}
