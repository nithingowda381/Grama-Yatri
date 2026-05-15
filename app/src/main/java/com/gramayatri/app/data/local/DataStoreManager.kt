package com.gramayatri.app.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore(name = "settings")

@Singleton
class DataStoreManager @Inject constructor(@ApplicationContext private val context: Context) {

    companion object {
        val SELECTED_DISTRICT = stringPreferencesKey("selected_district")
    }

    val selectedDistrict: Flow<String?> = context.dataStore.data.map { preferences ->
        preferences[SELECTED_DISTRICT]
    }

    suspend fun saveDistrict(district: String) {
        context.dataStore.edit { preferences ->
            preferences[SELECTED_DISTRICT] = district
        }
    }
}
