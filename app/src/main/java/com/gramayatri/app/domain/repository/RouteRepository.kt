package com.gramayatri.app.domain.repository

import com.gramayatri.app.data.local.entity.RouteEntity
import kotlinx.coroutines.flow.Flow

interface RouteRepository {
    fun getRoutesByDistrict(district: String): Flow<List<RouteEntity>>
    suspend fun syncRoutes(district: String)
}
