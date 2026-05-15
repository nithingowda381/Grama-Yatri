package com.gramayatri.app.di

import com.gramayatri.app.data.repository.AuthRepositoryImpl
import com.gramayatri.app.data.repository.DistrictRepositoryImpl
import com.gramayatri.app.data.repository.RouteRepositoryImpl
import com.gramayatri.app.domain.repository.AuthRepository
import com.gramayatri.app.domain.repository.DistrictRepository
import com.gramayatri.app.domain.repository.RouteRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindRouteRepository(
        routeRepositoryImpl: RouteRepositoryImpl
    ): RouteRepository

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindDistrictRepository(
        districtRepositoryImpl: DistrictRepositoryImpl
    ): DistrictRepository
}
