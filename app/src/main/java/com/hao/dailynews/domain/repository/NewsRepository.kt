package com.hao.dailynews.domain.repository

import android.util.Log
import com.hao.dailynews.data.local.NewsDao
import com.hao.dailynews.data.remote.NewsApi
import com.hao.dailynews.data.remote.toEntity
import com.hao.dailynews.domain.model.NewsEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

interface NewsRepository {
    suspend fun getLatestNews(country: String, category: String): Result<List<NewsEntity>>
    suspend fun refreshLatestNews(country: String, category: String): Result<List<NewsEntity>>
    suspend fun searchNews(query: String): List<NewsEntity>
    suspend fun getNewsByUrl(url: String): NewsEntity?
    suspend fun toggleBookmark(news: NewsEntity): NewsEntity
}

const val TAG = "NewsRepositoryImpl"

class NewsRepositoryImpl(
    private val newsApi: NewsApi,
    private val newsDao: NewsDao,
) : NewsRepository {

    override suspend fun getLatestNews(
        country: String,
        category: String,
    ): Result<List<NewsEntity>> {
        // 1. 先尝试从数据库加载
        var cached = newsDao.getAllNews().first() // 触发 flow 执行
        if (cached.isNotEmpty()) {
            Log.e(TAG, "getLatestNews from cached")
            // 2. 后台更新数据库
            CoroutineScope(Dispatchers.IO).launch {
                getNewsFromNetwork(country, category)
            }
            return Result.success(cached)
        }
        // 3. 如果没有缓存，从网络加载
        var newsList = getNewsFromNetwork(country, category)
        newsList.getOrNull()?.forEach {
            newsDao.insert(it)
        }
        return newsList
    }

    override suspend fun refreshLatestNews(
        country: String,
        category: String,
    ): Result<List<NewsEntity>> {
        var newsList = getNewsFromNetwork(country, category)
        newsList.getOrNull()?.forEach {
            newsDao.insert(it)
        }
        return newsList
    }

    private suspend fun getNewsFromNetwork(
        country: String,
        category: String,
    ): Result<List<NewsEntity>> {
        Log.i(TAG, "getNewsFromNetwork")
        try {
            val response = newsApi.getTopHeadlines(country, category)
            if (response.status == "ok") {
                val newsList = response.articles.map { it.toEntity() }
                return Result.success(newsList)
            }
            return Result.failure(Exception("API Error: ${response.status}"))
        } catch (e: Exception) {
            Log.e(TAG, "getNewsFromNetwork error : ${e.message}")
            return Result.failure(Exception(e))
        }
    }

    override suspend fun searchNews(query: String): List<NewsEntity> {
        return emptyList()
    }

    override suspend fun getNewsByUrl(url: String): NewsEntity? {
        return newsDao.getNewsByUrl(url)
    }

    override suspend fun toggleBookmark(news: NewsEntity): NewsEntity {
        val updated = if (news.isBookmarked) {
            news.copy(isBookmarked = false)
        } else {
            news.copy(isBookmarked = true)
        }
        newsDao.update(updated)
        return updated
    }
}
