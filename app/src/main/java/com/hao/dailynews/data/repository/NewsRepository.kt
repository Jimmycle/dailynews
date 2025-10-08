package com.hao.dailynews.data.repository

import com.hao.dailynews.data.entity.News
import com.hao.dailynews.data.local.NewsDao
import com.hao.dailynews.data.remote.NewsApi
import com.hao.dailynews.data.remote.toEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

open class NewsRepository @Inject constructor(
    private val api: NewsApi,
    private val dao: NewsDao
) {

    // 获取所有新闻（本地）
    fun getAllNewsStream(): Flow<List<News>> = dao.getAllNews()
//
//    // 获取收藏新闻（本地）
//    fun getBookmarkedNews(): Flow<List<News>> = dao.getBookmarkedNews()

    // 从网络加载新闻
    suspend fun getTopHeadlines(isRefreshing: Boolean = false): Result<List<News>> {
        // 1. 先尝试从数据库加载
        val cached = dao.getAllNews().first() // 触发 flow 执行
        if (!isRefreshing && cached.isNotEmpty()) {
            // 2. 在后台启动更新
            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val response = api.getTopHeadlines("us")
                    if (response.status == "ok") {
                        val newsList = response.articles.map { it.toEntity() }
                        newsList.forEach { dao.insert(it) }
                    }
                } catch (e: Exception) {
                    // 网络失败，继续使用缓存
                }
            }
            return Result.success(cached)
        }
        // 3. 如果没有缓存，从网络加载
        return try {
            val response = api.getTopHeadlines()
            if (response.status == "ok") {
                val newsList = response.articles.map { it.toEntity() }
                // 保存到本地
                newsList.forEach { dao.insert(it) }
                Result.success(newsList)
            } else {
                Result.failure(Exception("API Error: ${response.status}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // detail news use
    suspend fun getNewsByUrl(url: String): News? {
        return dao.getNewsByUrl(url)
    }

    // 收藏/取消收藏
    suspend fun toggleBookmark(news: News): News {
        val updated = if (news.isBookmarked) {
            news.copy(isBookmarked = false)
        } else {
            news.copy(isBookmarked = true)
        }
        dao.update(updated)
        return updated
    }
}