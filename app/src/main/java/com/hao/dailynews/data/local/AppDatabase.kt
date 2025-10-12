package com.hao.dailynews.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.hao.dailynews.domain.model.NewsEntity

@Database(entities = [NewsEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun newsDao(): NewsDao
}