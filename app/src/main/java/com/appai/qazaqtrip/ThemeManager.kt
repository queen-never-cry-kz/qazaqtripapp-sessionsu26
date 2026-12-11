package com.appai.qazaqtrip

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate

object ThemeManager {

    private const val PREFS_NAME = "app_settings"

    private const val KEY_DARK_MODE = "dark_mode"

    fun isDarkMode(context: Context): Boolean {

        return context.getSharedPreferences(
            PREFS_NAME,
            Context.MODE_PRIVATE
        ).getBoolean(
            KEY_DARK_MODE,
            false
        )
    }

    fun setDarkMode(
        context: Context,
        enabled: Boolean
    ) {

        context.getSharedPreferences(
            PREFS_NAME,
            Context.MODE_PRIVATE
        ).edit()
            .putBoolean(KEY_DARK_MODE, enabled)
            .apply()

        applyTheme(context)
    }

    fun applyTheme(context: Context) {

        val mode = if (isDarkMode(context)) {

            AppCompatDelegate.MODE_NIGHT_YES

        } else {

            AppCompatDelegate.MODE_NIGHT_NO
        }

        AppCompatDelegate.setDefaultNightMode(mode)
    }
}