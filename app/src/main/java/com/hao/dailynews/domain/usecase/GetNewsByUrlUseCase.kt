package com.hao.dailynews.domain.usecase

import com.hao.dailynews.domain.model.NewsEntity
import com.hao.dailynews.domain.repository.NewsRepository

class GetNewsByUrlUseCase(private val repository: NewsRepository) {
    suspend operator fun invoke(url: String): NewsEntity? {
        return repository.getNewsByUrl(url)
    }
}