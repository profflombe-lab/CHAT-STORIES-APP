package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.ui.theme.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.betweenUsPrefs: DataStore<Preferences> by preferencesDataStore(name = "between_us_prefs")

data class UserPrefs(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val includeMatureTopics: Boolean = true,
    val partnerAName: String = "Person A",
    val partnerBName: String = "Person B"
)

class UserPreferencesRepository(private val context: Context) {
    private object Keys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val INCLUDE_MATURE = booleanPreferencesKey("include_mature_topics")
        val PARTNER_A_NAME = stringPreferencesKey("partner_a_name")
        val PARTNER_B_NAME = stringPreferencesKey("partner_b_name")
    }

    val userPrefs: Flow<UserPrefs> = context.betweenUsPrefs.data.map { prefs ->
        val modeName = prefs[Keys.THEME_MODE] ?: ThemeMode.SYSTEM.name
        val mode = runCatching { ThemeMode.valueOf(modeName) }.getOrDefault(ThemeMode.SYSTEM)
        UserPrefs(
            themeMode = mode,
            includeMatureTopics = prefs[Keys.INCLUDE_MATURE] ?: true,
            partnerAName = prefs[Keys.PARTNER_A_NAME]?.takeIf { it.isNotBlank() } ?: "Person A",
            partnerBName = prefs[Keys.PARTNER_B_NAME]?.takeIf { it.isNotBlank() } ?: "Person B"
        )
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.betweenUsPrefs.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setIncludeMatureTopics(include: Boolean) {
        context.betweenUsPrefs.edit { it[Keys.INCLUDE_MATURE] = include }
    }

    suspend fun setPartnerNames(nameA: String, nameB: String) {
        context.betweenUsPrefs.edit {
            it[Keys.PARTNER_A_NAME] = nameA.trim().ifBlank { "Person A" }.take(20)
            it[Keys.PARTNER_B_NAME] = nameB.trim().ifBlank { "Person B" }.take(20)
        }
    }
}
