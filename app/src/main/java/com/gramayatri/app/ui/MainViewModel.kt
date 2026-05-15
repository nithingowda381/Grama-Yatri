package com.gramayatri.app.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gramayatri.app.data.local.DataStoreManager
import com.gramayatri.app.domain.model.UserProfile
import com.gramayatri.app.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val dataStoreManager: DataStoreManager
) : ViewModel() {

    private val _authState = MutableStateFlow<AuthState>(AuthState.Loading)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    init {
        checkAuth()
    }

    private fun checkAuth() {
        combine(
            authRepository.currentUser,
            dataStoreManager.selectedDistrict
        ) { user, district ->
            if (user != null) {
                if (district != null) AuthState.Authenticated(user)
                else AuthState.NeedsDistrict(user)
            } else {
                AuthState.Unauthenticated
            }
        }.onEach { 
            _authState.value = it
        }.launchIn(viewModelScope)
    }
}

sealed class AuthState {
    object Loading : AuthState()
    object Unauthenticated : AuthState()
    data class NeedsDistrict(val user: UserProfile) : AuthState()
    data class Authenticated(val user: UserProfile) : AuthState()
}
