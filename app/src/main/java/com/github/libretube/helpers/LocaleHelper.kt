package com.github.libretube.helpers

import android.app.LocaleManager
import android.content.Context
import android.os.Build
import android.os.LocaleList
import android.telephony.TelephonyManager
import androidx.core.content.getSystemService
import androidx.core.os.ConfigurationCompat
import com.github.libretube.constants.PreferenceKeys
import com.github.libretube.obj.Country
import java.util.Locale

object LocaleHelper {
    private const val DEFAULT_LANGUAGE = "vi"

    /** Set the ViTube default once; later language choices remain under user control. */
    fun initializeAppLocale(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (PreferenceHelper.getBoolean(PreferenceKeys.PLATFORM_LOCALE_INITIALIZED, false)) return
            val manager = context.getSystemService(LocaleManager::class.java) ?: return
            if (manager.applicationLocales.isEmpty) {
                // Preserve the choice of a user upgrading from the legacy language selector.
                val previousLanguage = if (PreferenceHelper.getBoolean(
                        PreferenceKeys.VITUBE_LOCALE_INITIALIZED, false
                    )) {
                    PreferenceHelper.getString(PreferenceKeys.LANGUAGE, DEFAULT_LANGUAGE)
                } else {
                    DEFAULT_LANGUAGE
                }
                if (previousLanguage != "sys") {
                    val tag = getLocaleFromAndroidCode(previousLanguage).toLanguageTag()
                    manager.applicationLocales = LocaleList.forLanguageTags(tag)
                }
            }
            PreferenceHelper.putBoolean(PreferenceKeys.PLATFORM_LOCALE_INITIALIZED, true)
        } else if (!PreferenceHelper.getBoolean(PreferenceKeys.VITUBE_LOCALE_INITIALIZED, false)) {
            // Replace the old system-language default once, without discarding explicit languages.
            if (PreferenceHelper.getString(PreferenceKeys.LANGUAGE, "sys") == "sys") {
                PreferenceHelper.putString(PreferenceKeys.LANGUAGE, DEFAULT_LANGUAGE)
            }
            PreferenceHelper.putBoolean(PreferenceKeys.VITUBE_LOCALE_INITIALIZED, true)
        }
    }

    @Deprecated("Only used for SDKs below 33 for compatibility")
    fun getAppLocale(): Locale {
        val languageName = PreferenceHelper.getString(PreferenceKeys.LANGUAGE, DEFAULT_LANGUAGE)
        return when {
            languageName == "sys" -> Locale.getDefault()
            else -> getLocaleFromAndroidCode(languageName)
        }
    }

    fun isPerAppLocaleSettingSupported(): Boolean {
        return Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
    }

    fun getLocaleFromAndroidCode(code: String): Locale {
        val normalizedCode = code.replace("-r", "-").replace('_', '-')
        return if (normalizedCode.contains("-")) {
            val parts = normalizedCode.split("-", limit = 2)
            Locale(parts[0], parts[1].uppercase())
        } else {
            Locale(normalizedCode)
        }
    }

    fun getDetectedCountry(context: Context): String {
        return detectSIMCountry(context)
            ?: detectNetworkCountry(context)
            ?: detectLocaleCountry(context)
            ?: "UK"
    }

    private fun detectSIMCountry(context: Context): String? {
        return context.getSystemService<TelephonyManager>()?.simCountryIso?.ifEmpty { null }
    }

    private fun detectNetworkCountry(context: Context): String? {
        return context.getSystemService<TelephonyManager>()?.networkCountryIso?.ifEmpty { null }
    }

    private fun detectLocaleCountry(context: Context): String? {
        return ConfigurationCompat.getLocales(context.resources.configuration)[0]!!.country
            .ifEmpty { null }
    }

    fun getAvailableCountries(): List<Country> {
        return Locale.getISOCountries()
            .map { Country(Locale("", it).displayCountry, it) }
            .sortedBy { it.name }
    }

    fun getAvailableLocales(): List<Country> {
        return Locale.getAvailableLocales()
            .distinctBy { it.language }
            .map { Country(it.displayLanguage, it.language) }
            .sortedBy { it.name }
    }
}
