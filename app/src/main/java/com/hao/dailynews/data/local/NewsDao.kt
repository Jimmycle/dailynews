package com.hao.dailynews.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.hao.dailynews.domain.model.NewsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface NewsDao {
    @Query("SELECT * FROM news ORDER BY publishedAt DESC")
    fun getAllNews(): Flow<List<NewsEntity>>

    @Query("SELECT * FROM news WHERE isBookmarked = 1 ORDER BY publishedAt DESC")
    fun getBookmarkedNews(): Flow<List<NewsEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(news: NewsEntity)

    @Update
    suspend fun update(news: NewsEntity)

    @Query("SELECT * FROM news WHERE url = :url")
    suspend fun getNewsByUrl(url: String): NewsEntity?
}