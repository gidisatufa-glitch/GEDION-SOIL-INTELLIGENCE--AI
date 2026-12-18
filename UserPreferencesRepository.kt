package com.gedion.soilintelligence.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.gedion.soilintelligence.domain.model.AgroZone
import com.gedion.soilintelligence.localization.AppLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "gedion_soil_prefs")

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val LANGUAGE_CODE = stringPreferencesKey("language_code")
        val DEFAULT_ZONE = stringPreferencesKey("default_agro_zone")
        val ONBOARDING_DONE = booleanPreferencesKey("onboarding_done")
    }

    val languageFlow: Flow<AppLanguage> = context.dataStore.data.map { prefs ->
        AppLanguage.fromCode(prefs[Keys.LANGUAGE_CODE] ?: AppLanguage.ENGLISH.code)
    }

    val defaultZoneFlow: Flow<AgroZone> = context.dataStore.data.map { prefs ->
        val raw = prefs[Keys.DEFAULT_ZONE]
        runCatching { if (raw != null) AgroZone.valueOf(raw) else AgroZone.MIDLAND_WEYNA_DEGA }
            .getOrDefault(AgroZone.MIDLAND_WEYNA_DEGA)
    }

    val onboardingDoneFlow: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[Keys.ONBOARDING_DONE] ?: false
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.dataStore.edit { prefs ->
            prefs[Keys.LANGUAGE_CODE] = language.code
        }
    }

    suspend fun setDefaultZone(zone: AgroZone) {
        context.dataStore.edit { prefs ->
            prefs[Keys.DEFAULT_ZONE] = zone.name
        }
    }

    suspend fun markOnboardingDone() {
        context.dataStore.edit { prefs ->
            prefs[Keys.ONBOARDING_DONE] = true
        }
    }
}
