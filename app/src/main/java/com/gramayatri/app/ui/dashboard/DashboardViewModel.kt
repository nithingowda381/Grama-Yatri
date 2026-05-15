package com.gramayatri.app.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gramayatri.app.data.local.DataStoreManager
import com.gramayatri.app.domain.model.*
import com.gramayatri.app.domain.repository.AuthRepository
import com.gramayatri.app.domain.repository.DistrictRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val districtRepository: DistrictRepository,
    private val dataStoreManager: DataStoreManager
) : ViewModel() {

    private val _userProfile = MutableStateFlow<UserProfile?>(null)
    val userProfile: StateFlow<UserProfile?> = _userProfile.asStateFlow()

    private val _selectedDistrict = dataStoreManager.selectedDistrict
        .map { it ?: "" }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "")

    val routes = _selectedDistrict.flatMapLatest { district ->
        if (district.isNotEmpty()) districtRepository.getRoutes(formatId(district))
        else flowOf(emptyList())
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val feed = _selectedDistrict.flatMapLatest { district ->
        if (district.isNotEmpty()) districtRepository.getFeed(formatId(district))
        else flowOf(emptyList())
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val liveTracking = _selectedDistrict.flatMapLatest { district ->
        if (district.isNotEmpty()) districtRepository.getLiveTracking(formatId(district))
        else flowOf(emptyList())
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        loadUserProfile()
    }

    private fun loadUserProfile() {
        viewModelScope.launch {
            val profile = authRepository.getCurrentUserProfile()
            if (profile != null) {
                _userProfile.value = profile
            } else {
                // Mock profile for Demo Mode
                _userProfile.value = UserProfile(
                    uid = "demo_user",
                    fullName = "Demo User",
                    email = "demo@example.com",
                    role = "Passenger",
                    district = "Bengaluru Rural"
                )
            }
        }
    }

    fun logout(onLogout: () -> Unit) {
        viewModelScope.launch {
            authRepository.signOut()
            onLogout()
        }
    }

    fun postUpdate(message: String, routeName: String) {
        viewModelScope.launch {
            val user = _userProfile.value ?: return@launch
            val district = _selectedDistrict.value
            val post = FeedPost(
                userId = user.uid,
                userName = user.fullName,
                message = message,
                routeName = routeName
            )
            districtRepository.postToFeed(formatId(district), post)
        }
    }

    fun sendPing(stopId: String) {
        viewModelScope.launch {
            val user = _userProfile.value ?: return@launch
            val district = _selectedDistrict.value
            val ping = Ping(
                userId = user.uid,
                role = user.role,
                stopId = stopId
            )
            districtRepository.sendPing(formatId(district), ping)
        }
    }

    fun startTracking(context: android.content.Context) {
        val user = _userProfile.value ?: return
        val district = _selectedDistrict.value
        val intent = android.content.Intent(context, com.gramayatri.app.util.LocationTrackingService::class.java).apply {
            putExtra("districtId", formatId(district))
            putExtra("busId", user.uid) // Using UID as sample bus ID
        }
        context.startForegroundService(intent)
    }

    fun stopTracking(context: android.content.Context) {
        val intent = android.content.Intent(context, com.gramayatri.app.util.LocationTrackingService::class.java)
        context.stopService(intent)
    }

    private fun formatId(name: String) = name.lowercase().replace(" ", "_")
}
