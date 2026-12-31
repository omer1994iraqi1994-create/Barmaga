package com.example.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "icu_prefs")

class PreferencesRepository(private val context: Context) {
    private object Keys {
        val DARK_THEME = booleanPreferencesKey("dark_theme")
        val CODE_FONT_SIZE = intPreferencesKey("code_font_size")
        val COMPACT_MODE = booleanPreferencesKey("compact_mode")
        val LAST_COURSE_ID = stringPreferencesKey("last_course_id")
    }

    val isDarkTheme: Flow<Boolean> = context.dataStore.data.map { it[Keys.DARK_THEME] ?: true }
    val codeFontSize: Flow<Int> = context.dataStore.data.map { it[Keys.CODE_FONT_SIZE] ?: 13 }
    val compactMode: Flow<Boolean> = context.dataStore.data.map { it[Keys.COMPACT_MODE] ?: false }
    val lastCourseId: Flow<String> = context.dataStore.data.map { it[Keys.LAST_COURSE_ID] ?: "python" }

    suspend fun setDarkTheme(enabled: Boolean) {
        context.dataStore.edit { it[Keys.DARK_THEME] = enabled }
    }

    suspend fun setCodeFontSize(sizeSp: Int) {
        context.dataStore.edit { it[Keys.CODE_FONT_SIZE] = sizeSp.coerceIn(11, 20) }
    }

    suspend fun setCompactMode(enabled: Boolean) {
        context.dataStore.edit { it[Keys.COMPACT_MODE] = enabled }
    }

    suspend fun setLastCourseId(courseId: String) {
        context.dataStore.edit { it[Keys.LAST_COURSE_ID] = courseId }
    }
}
