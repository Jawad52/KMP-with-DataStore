package com.jucode.kmpdatastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AppViewModel(private val dataStore: DataStore<Preferences>) : ViewModel() {

    private val nameKey = stringPreferencesKey("userName")

    val name = dataStore.data
        .map { prefs -> prefs[nameKey] }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            "",
        )


    fun setNewName(name: String) {
        viewModelScope.launch {
            dataStore.edit { prefs ->
                prefs[nameKey] = name
            }
        }
    }
}