package com.hao.dailynews.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApi {
    @GET("top-headlines")
    suspend fun getTopHeadlines(
        @Query("country") country: String = "us",
        @Query("category") category: String = "business",
//        @Query("pageSize") pageSize: Int = 20,
//        @Query("page") page: Int = 1
    ): NewsResponse
}