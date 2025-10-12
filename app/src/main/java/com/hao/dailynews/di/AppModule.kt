package com.hao.dailynews.di

import android.content.Context
import androidx.room.Room
import com.hao.dailynews.BuildConfig
import com.hao.dailynews.data.local.AppDatabase
import com.hao.dailynews.data.local.NewsDao
import com.hao.dailynews.data.remote.NewsApi
import com.hao.dailynews.domain.repository.NewsRepository
import com.hao.dailynews.domain.repository.NewsRepositoryImpl
import com.hao.dailynews.domain.usecase.BookmarkNewUseCase
import com.hao.dailynews.domain.usecase.GetNewsByUrlUseCase
import com.hao.dailynews.domain.usecase.GetNewsUseCase
import com.hao.dailynews.domain.usecase.RefreshNewsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    /**
     * Hilt config
     */

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val client = OkHttpClient.Builder()
            .addInterceptor { chain ->
                val original = chain.request()
                val url = original.url.newBuilder()
                    .addQueryParameter("apiKey", BuildConfig.NEWS_API_KEY)
                    .build()
                val request = original.newBuilder().url(url).build()
                chain.proceed(request)
            }
            .connectTimeout(5, TimeUnit.SECONDS)
            .readTimeout(5, TimeUnit.SECONDS)
        if (BuildConfig.DEBUG) {
            val logging = HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }
            client.addInterceptor(logging)
        }
        return client.build()
    }

    @Provides
    @Singleton
    fun provideNewsApi(client: OkHttpClient): NewsApi {
        return Retrofit.Builder()
            .baseUrl("https://newsapi.org/v2/")
            .client(client)
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
            .create(NewsApi::class.java)
    }

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext app: Context): AppDatabase {
        return Room.databaseBuilder(app, AppDatabase::class.java, "news_db")
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideNewsDao(db: AppDatabase) = db.newsDao()


    @Provides
    @Singleton
    fun provideNewsRepository(newsApi: NewsApi, newsDao: NewsDao): NewsRepository {
        return NewsRepositoryImpl(newsApi, newsDao)
    }
    @Provides
    @Singleton
    fun provideGetNewsUseCase(repository: NewsRepository) = GetNewsUseCase(repository)

    @Provides
    @Singleton
    fun provideRefreshNewsUseCase(repository: NewsRepository) = RefreshNewsUseCase(repository)

    @Provides
    @Singleton
    fun provideBookmarkNewUseCase(repository: NewsRepository) = BookmarkNewUseCase(repository)

    @Provides
    @Singleton
    fun provideGetNewsByUrlUseCase(repository: NewsRepository) = GetNewsByUrlUseCase(repository)

}