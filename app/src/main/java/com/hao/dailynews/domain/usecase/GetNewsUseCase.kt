package com.hao.dailynews.domain.usecase

import com.hao.dailynews.domain.model.NewsEntity
import com.hao.dailynews.domain.repository.NewsRepository

class GetNewsUseCase(private val repository: NewsRepository) {
    suspend operator fun invoke(country: String, category: String): Result<List<NewsEntity>> {
        return repository.getLatestNews(country, category)
    }
}