package com.example.newsfeedsimulator

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProfileViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun toggleDarkMode() {
        _uiState.update { it.copy(darkMode = !it.darkMode) }
    }

    fun mulaiEdit() {
        _uiState.update { it.copy(draf = it.profil, sedangEdit = true) }
    }

    fun ubahDraf(baru: Profil) {
        _uiState.update { it.copy(draf = baru) }
    }

    fun simpan() {
        if (!_uiState.value.bisaSimpan) return
        _uiState.update { it.copy(profil = it.draf, sedangEdit = false) }
    }

    fun batal() {
        _uiState.update { it.copy(sedangEdit = false) }
    }
}