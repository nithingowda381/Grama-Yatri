package com.gramayatri.app.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.gramayatri.app.domain.repository.RouteRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class SyncWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters,
    private val routeRepository: RouteRepository
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        val district = inputData.getString("district") ?: return Result.failure()
        return try {
            routeRepository.syncRoutes(district)
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}
