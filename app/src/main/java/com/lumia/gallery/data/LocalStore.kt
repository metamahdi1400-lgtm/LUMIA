package com.lumia.gallery.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(
    name = "lumia_preferences"
)

class LocalStore(private val context: Context) {

    private val favoritesKey = stringSetPreferencesKey("favorites")
    private val trashKey = stringSetPreferencesKey("trash")

    val favorites: Flow<Set<String>> =
        context.dataStore.data.map {
            it[favoritesKey] ?: emptySet()
        }

    val trash: Flow<Set<String>> =
        context.dataStore.data.map {
            it[trashKey] ?: emptySet()
        }

    suspend fun toggleFavorite(uri: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[favoritesKey] ?: emptySet()

            prefs[favoritesKey] =
                if (uri in current) current - uri
                else current + uri
        }
    }

    suspend fun moveToTrash(uri: String) {
        context.dataStore.edit { prefs ->
            prefs[trashKey] =
                (prefs[trashKey] ?: emptySet()) + uri

            prefs[favoritesKey] =
                (prefs[favoritesKey] ?: emptySet()) - uri
        }
    }

    suspend fun restore(uri: String) {
        context.dataStore.edit { prefs ->
            prefs[trashKey] =
                (prefs[trashKey] ?: emptySet()) - uri
        }
    }

    suspend fun forget(uri: String) {
        context.dataStore.edit { prefs ->
            prefs[trashKey] =
                (prefs[trashKey] ?: emptySet()) - uri

            prefs[favoritesKey] =
                (prefs[favoritesKey] ?: emptySet()) - uri
        }
    }
}
