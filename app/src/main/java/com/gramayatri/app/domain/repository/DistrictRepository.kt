package com.gramayatri.app.domain.repository

import com.gramayatri.app.domain.model.*
import kotlinx.coroutines.flow.Flow

interface DistrictRepository {
    fun getRoutes(districtId: String): Flow<List<Route>>
    fun getLiveTracking(districtId: String): Flow<List<LiveTracking>>
    fun getFeed(districtId: String): Flow<List<FeedPost>>
    suspend fun postToFeed(districtId: String, post: FeedPost)
    suspend fun sendPing(districtId: String, ping: Ping)
    suspend fun updateLocation(districtId: String, tracking: LiveTracking)
    suspend fun seedSampleData()
}
