package com.gramayatri.app.data.repository

import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.gramayatri.app.domain.model.*
import com.gramayatri.app.domain.repository.DistrictRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class DistrictRepositoryImpl @Inject constructor(
    private val db: FirebaseDatabase
) : DistrictRepository {

    override fun getRoutes(districtId: String): Flow<List<Route>> = callbackFlow {
        val ref = db.getReference("districts/$districtId/routes")
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val routes = snapshot.children.mapNotNull { it.getValue(Route::class.java) }
                trySend(routes)
            }
            override fun onCancelled(error: DatabaseError) {}
        }
        ref.addValueEventListener(listener)
        awaitClose { ref.removeEventListener(listener) }
    }

    override fun getLiveTracking(districtId: String): Flow<List<LiveTracking>> = callbackFlow {
        val ref = db.getReference("districts/$districtId/live_tracking")
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val tracking = snapshot.children.mapNotNull { it.getValue(LiveTracking::class.java) }
                trySend(tracking)
            }
            override fun onCancelled(error: DatabaseError) {}
        }
        ref.addValueEventListener(listener)
        awaitClose { ref.removeEventListener(listener) }
    }

    override fun getFeed(districtId: String): Flow<List<FeedPost>> = callbackFlow {
        val ref = db.getReference("districts/$districtId/feed")
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val posts = snapshot.children.mapNotNull { it.getValue(FeedPost::class.java) }
                    .sortedByDescending { it.timestamp }
                trySend(posts)
            }
            override fun onCancelled(error: DatabaseError) {}
        }
        ref.addValueEventListener(listener)
        awaitClose { ref.removeEventListener(listener) }
    }

    override suspend fun postToFeed(districtId: String, post: FeedPost) {
        val ref = db.getReference("districts/$districtId/feed").push()
        ref.setValue(post.copy(id = ref.key ?: "")).await()
    }

    override suspend fun sendPing(districtId: String, ping: Ping) {
        val ref = db.getReference("districts/$districtId/pings").push()
        ref.setValue(ping.copy(id = ref.key ?: "")).await()
    }

    override suspend fun updateLocation(districtId: String, tracking: LiveTracking) {
        db.getReference("districts/$districtId/live_tracking/${tracking.busId}")
            .setValue(tracking).await()
    }

    override suspend fun seedSampleData() {
        try {
            val districts = listOf("bengaluru_rural", "tumakuru")
            districts.forEach { districtId ->
                val routesRef = db.getReference("districts/$districtId/routes")
                val check = routesRef.get().await()
                if (!check.exists()) {
                    val sampleRoutes = if (districtId == "bengaluru_rural") {
                        listOf(
                            Route("r1", "DB1", "Doddaballapura → Devanahalli", "KSRTC"),
                            Route("r2", "HW1", "Hoskote → Whitefield", "BMTC")
                        )
                    } else {
                        listOf(
                            Route("r3", "TK1", "Tumakuru → Kunigal", "Private"),
                            Route("r4", "GT1", "Gubbi → Tumakuru", "KSRTC")
                        )
                    }
                    sampleRoutes.forEach { routesRef.child(it.id).setValue(it) }
                    
                    // Seed some feed posts
                    val feedRef = db.getReference("districts/$districtId/feed")
                    val post = FeedPost("", "system", "System", "Welcome to Grama Yatri in ${districtId.replace("_", " ")}!", "General")
                    feedRef.push().setValue(post)
                }
            }
        } catch (e: Exception) {
            // Log and ignore for now if Firebase is not reachable
            android.util.Log.e("DistrictRepo", "Seed failed", e)
        }
    }
}
