package com.gramayatri.app.ui.district

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gramayatri.app.data.local.DataStoreManager
import com.gramayatri.app.domain.repository.AuthRepository
import com.gramayatri.app.domain.repository.DistrictRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DistrictViewModel @Inject constructor(
    private val dataStoreManager: DataStoreManager,
    private val districtRepository: DistrictRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    val selectedDistrict: StateFlow<String?> = dataStoreManager.selectedDistrict
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    fun selectDistrict(district: String) {
        viewModelScope.launch {
            dataStoreManager.saveDistrict(district)
            // Seed data if first time
            districtRepository.seedSampleData()
        }
    }
}
