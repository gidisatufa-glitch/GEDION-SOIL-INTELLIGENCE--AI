package com.gedion.soilintelligence.localization

enum class AppLanguage(val code: String, val nativeName: String) {
    ENGLISH("en", "English"),
    AFAAN_OROMOO("om", "Afaan Oromoo"),
    AMHARIC("am", "አማርኛ (Amharic)");

    companion object {
        fun fromCode(code: String): AppLanguage =
            entries.firstOrNull { it.code == code } ?: ENGLISH
    }
}
