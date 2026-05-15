package com.gramayatri.app.domain.model

data class UserProfile(
    val uid: String = "",
    val fullName: String = "",
    val email: String = "",
    val phone: String = "",
    val role: String = "Passenger", // Driver or Passenger
    val state: String = "Karnataka",
    val district: String = "",
    val trustScore: Int = 0,
    val contributionPoints: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)

data class District(
    val id: String = "",
    val name: String = ""
)

data class Route(
    val id: String = "",
    val number: String = "",
    val name: String = "",
    val busType: String = "", // BMTC, KSRTC, Private
    val stops: List<Stop> = emptyList()
)

data class Stop(
    val id: String = "",
    val name: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val order: Int = 0
)

data class Bus(
    val id: String = "",
    val routeId: String = "",
    val registrationNumber: String = "",
    val driverId: String = "",
    val type: String = ""
)

data class LiveTracking(
    val busId: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val speed: Float = 0f,
    val currentStopId: String = "",
    val nextStopId: String = "",
    val lastUpdated: Long = System.currentTimeMillis()
)

data class FeedPost(
    val id: String = "",
    val userId: String = "",
    val userName: String = "",
    val message: String = "",
    val routeName: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val helpfulCount: Int = 0
)

data class Ping(
    val id: String = "",
    val userId: String = "",
    val role: String = "",
    val stopId: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val latitude: Double = 0.0,
    val longitude: Double = 0.0
)

data class FareRule(
    val busType: String = "",
    val baseFare: Double = 0.0,
    val perKmRate: Double = 0.0
)
