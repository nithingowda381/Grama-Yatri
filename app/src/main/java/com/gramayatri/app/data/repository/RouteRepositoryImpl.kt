package com.gramayatri.app.data.repository

import com.gramayatri.app.data.local.dao.RouteDao
import com.gramayatri.app.data.local.entity.RouteEntity
import com.gramayatri.app.domain.repository.RouteRepository
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class RouteRepositoryImpl @Inject constructor(
    private val routeDao: RouteDao,
    private val firebaseDatabase: FirebaseDatabase
) : RouteRepository {

    override fun getRoutesByDistrict(district: String): Flow<List<RouteEntity>> {
        return routeDao.getRoutesByDistrict(district)
    }

    override suspend fun syncRoutes(district: String) {
        val snapshot = firebaseDatabase.getReference("routes")
            .orderByChild("district")
            .equalTo(district)
            .get()
            .await()
        
        val routes = snapshot.children.mapNotNull { it.getValue(RouteEntity::class.java) }
        routeDao.insertRoutes(routes)
    }
}
