package com.hao.dailynews.data.remote

import com.hao.dailynews.data.entity.News

/**
 * 转换扩展函数：DTO → Entity
 */
fun ArticleDto.toEntity(): News {
    return News(
        url = url,
        title = title,
        description = description,
        imageUrl = urlToImage,
        publishedAt = publishedAt,
        sourceName = source.name,
        isBookmarked = false
    )
}