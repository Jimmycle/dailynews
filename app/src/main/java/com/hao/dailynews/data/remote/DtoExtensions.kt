package com.hao.dailynews.data.remote

import com.hao.dailynews.domain.model.NewsEntity

/**
 *  convert DTO → Entity
 */
fun ArticleDto.toEntity(): NewsEntity {
    return NewsEntity(
        url = url,
        title = title,
        description = description,
        imageUrl = urlToImage,
        publishedAt = publishedAt,
        sourceName = source.name,
        isBookmarked = false
    )
}