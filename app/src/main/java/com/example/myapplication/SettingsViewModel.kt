package com.example.myapplication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class SettingsViewModel(private val repository: SettingsRepository) : ViewModel() {

    fun isDarkModeEnabled(): Boolean {
        return repository.isDarkModeEnabled()
    }

    fun setDarkModeEnabled(enabled: Boolean) {
        repository.setDarkModeEnabled(enabled)
    }

    class Factory(private val repository: SettingsRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(SettingsViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return SettingsViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
