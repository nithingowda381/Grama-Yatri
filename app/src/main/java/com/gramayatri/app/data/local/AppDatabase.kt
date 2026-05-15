package com.gramayatri.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.gramayatri.app.data.local.dao.RouteDao
import com.gramayatri.app.data.local.entity.RouteEntity

@Database(entities = [RouteEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun routeDao(): RouteDao
}
