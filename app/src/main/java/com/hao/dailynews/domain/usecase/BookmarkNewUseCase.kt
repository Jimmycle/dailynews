package com.hao.dailynews.domain.usecase

import com.hao.dailynews.domain.model.NewsEntity
import com.hao.dailynews.domain.repository.NewsRepository

class BookmarkNewUseCase(private val repository: NewsRepository) {
    suspend operator fun invoke(news: NewsEntity): NewsEntity {
        return repository.toggleBookmark(news)
    }
}