package com.neurova.data.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "neurova_prefs")

class UserSessionDataStore(private val context: Context) {

    companion object {
        val KEY_USER_ID = stringPreferencesKey("user_id")
        val KEY_USER_ROLE = stringPreferencesKey("user_role")
        val KEY_PRIVACY_CONSENT = booleanPreferencesKey("privacy_consent")
        val KEY_ONBOARDING_DONE = booleanPreferencesKey("onboarding_done")
    }

    val userIdFlow: Flow<String?> = context.dataStore.data.map { preferences ->
        preferences[KEY_USER_ID]
    }

    val userRoleFlow: Flow<String?> = context.dataStore.data.map { preferences ->
        preferences[KEY_USER_ROLE]
    }

    val privacyConsentFlow: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[KEY_PRIVACY_CONSENT] ?: false
    }

    val onboardingDoneFlow: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[KEY_ONBOARDING_DONE] ?: false
    }

    suspend fun saveSession(userId: String, role: String) {
        context.dataStore.edit { preferences ->
            preferences[KEY_USER_ID] = userId
            preferences[KEY_USER_ROLE] = role
        }
    }

    suspend fun savePrivacyConsent(consented: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[KEY_PRIVACY_CONSENT] = consented
        }
    }

    suspend fun saveOnboardingDone(done: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[KEY_ONBOARDING_DONE] = done
        }
    }

    suspend fun clearSession() {
        context.dataStore.edit { preferences ->
            preferences.remove(KEY_USER_ID)
            preferences.remove(KEY_USER_ROLE)
        }
    }
}
