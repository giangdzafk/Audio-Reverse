package com.wavez.base.ui.onboard_language.model

import android.content.Context

object LanguageFlags {
    private val countryOf = mapOf(
        "en" to "US", "es" to "ES", "de" to "DE", "pt" to "BR", "hi" to "IN", "vi" to "VN",
        "ar" to "SA", "fr" to "FR", "in" to "ID", "fil" to "PH", "th" to "TH", "zh" to "CN",
        "ja" to "JP", "ko" to "KR", "it" to "IT", "nl" to "NL", "tr" to "TR",
    )

    fun flag(language: Language): String {
        if(language.nativeName == -1) return ""
        val country = countryOf[language.code] ?: return ""
        return country.uppercase().map { Character.toChars(0x1F1E6 + (it - 'A')).concatToString()}
            .joinToString("")
    }

    fun displayName(context: Context, language: Language): String =
        context.getString(
            if (language.nativeName == -1) com.wavez.base.R.string.device_default
            else language.nativeName
        )
}