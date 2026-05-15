package com.gramayatri.app.domain.repository

import com.gramayatri.app.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val currentUser: Flow<UserProfile?>
    suspend fun signInWithEmail(email: String, password: String): Result<UserProfile>
    suspend fun signUpWithEmail(email: String, password: String, profile: UserProfile): Result<UserProfile>
    suspend fun signOut()
    suspend fun getCurrentUserProfile(): UserProfile?
}
