package com.hao.dailynews.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.hao.dailynews.data.entity.News
import kotlinx.coroutines.flow.Flow

@Dao
interface NewsDao {
    @Query("SELECT * FROM news ORDER BY publishedAt DESC")
    fun getAllNews(): Flow<List<News>>

    @Query("SELECT * FROM news WHERE isBookmarked = 1 ORDER BY publishedAt DESC")
    fun getBookmarkedNews(): Flow<List<News>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(news: News)

    @Update
    suspend fun update(news: News)

    @Query("SELECT * FROM news WHERE url = :url")
    suspend fun getNewsByUrl(url: String): News?
}