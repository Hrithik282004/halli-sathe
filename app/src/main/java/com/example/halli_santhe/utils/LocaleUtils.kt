package com.example.halli_santhe.utils

import android.content.Context
import android.content.res.Configuration
import java.util.*

object LocaleUtils {
    private const val PREFS_NAME = "halli_santhe_prefs"
    private const val KEY_LANG = "selected_lang"

    fun applyLocale(context: Context) {
        val lang = getSavedLanguage(context)
        val locale = Locale(lang)
        Locale.setDefault(locale)
        
        val resources = context.resources
        val config = Configuration(resources.configuration)
        config.setLocale(locale)
        
        // This is deprecated but works for ComponentActivity to update resources immediately
        resources.updateConfiguration(config, resources.displayMetrics)
    }

    fun saveLanguage(context: Context, lang: String) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_LANG, lang).apply()
        applyLocale(context)
    }

    fun getSavedLanguage(context: Context): String {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_LANG, "en") ?: "en"
    }
}