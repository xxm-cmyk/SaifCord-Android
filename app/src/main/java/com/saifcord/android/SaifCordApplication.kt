package com.saifcord.android

import android.app.Application
import com.saifcord.android.plugins.runtime.AndroidPluginCatalog
import com.saifcord.android.plugins.runtime.PluginManager

class SaifCordApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        registerAndroidPlugins()

        // Restore enabled plugin state after the host process starts.
        PluginManager(this, AndroidPluginCatalog.registry).activatePersistedPlugins()
    }

    private fun registerAndroidPlugins() {
        // Register first-party or separately built Android plugin modules here.
        // Example:
        // AndroidPluginCatalog.registry.register(MyAndroidPlugin())
    }
}
