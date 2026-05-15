package com.gramayatri.app.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.gramayatri.app.domain.model.UserProfile
import com.gramayatri.app.domain.repository.AuthRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth,
    private val firebaseDatabase: FirebaseDatabase
) : AuthRepository {

    override val currentUser: Flow<UserProfile?> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            val uid = auth.currentUser?.uid
            if (uid != null) {
                firebaseDatabase.getReference("users").child(uid).get().addOnSuccessListener { snapshot ->
                    trySend(snapshot.getValue(UserProfile::class.java))
                }
            } else {
                trySend(null)
            }
        }
        firebaseAuth.addAuthStateListener(listener)
        awaitClose { firebaseAuth.removeAuthStateListener(listener) }
    }

    override suspend fun signInWithEmail(email: String, password: String): Result<UserProfile> {
        return try {
            val result = firebaseAuth.signInWithEmailAndPassword(email, password).await()
            val uid = result.user?.uid ?: return Result.failure(Exception("Login failed"))
            val profile = firebaseDatabase.getReference("users").child(uid).get().await()
                .getValue(UserProfile::class.java) ?: return Result.failure(Exception("Profile not found"))
            Result.success(profile)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun signUpWithEmail(email: String, password: String, profile: UserProfile): Result<UserProfile> {
        return try {
            val result = firebaseAuth.createUserWithEmailAndPassword(email, password).await()
            val uid = result.user?.uid ?: return Result.failure(Exception("Signup failed"))
            val finalProfile = profile.copy(uid = uid)
            firebaseDatabase.getReference("users").child(uid).setValue(finalProfile).await()
            Result.success(finalProfile)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun signOut() {
        firebaseAuth.signOut()
    }

    override suspend fun getCurrentUserProfile(): UserProfile? {
        val uid = firebaseAuth.currentUser?.uid ?: return null
        return firebaseDatabase.getReference("users").child(uid).get().await().getValue(UserProfile::class.java)
    }
}
