package com.hao.dailynews.data.remote

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class NewsResponse(
    val status: String,
    val totalResults: Int,
    val articles: List<ArticleDto>
)

@JsonClass(generateAdapter = true)
data class ArticleDto(
    val source: SourceDto,
    val author: String?,
    val title: String,
    val description: String?,
    val url: String,
    val urlToImage: String?,
    val publishedAt: String,
    val content: String?
)

@JsonClass(generateAdapter = true)
data class SourceDto(
    val id: String?,
    val name: String
)