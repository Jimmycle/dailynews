package com.hao.dailynews.ui.home.news

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hao.dailynews.domain.model.NewsEntity
import com.hao.dailynews.domain.usecase.BookmarkNewUseCase
import com.hao.dailynews.domain.usecase.GetNewsByUrlUseCase
import com.hao.dailynews.domain.usecase.GetNewsUseCase
import com.hao.dailynews.domain.usecase.RefreshNewsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NewsViewModel @Inject constructor(
    private val getNewsUseCase: GetNewsUseCase,
    private val refreshNewsUseCase: RefreshNewsUseCase,
    private val bookmarkNewUseCase: BookmarkNewUseCase,
    private val getNewsByUrlUseCase: GetNewsByUrlUseCase,
) : ViewModel() {

    private val _newsUiState = MutableStateFlow<NewsUiState>(NewsUiState())
    val newsUiState = _newsUiState.asStateFlow()

    private val _newsItemState = MutableStateFlow<NewsEntity?>(null)
    val newsItemState: StateFlow<NewsEntity?> = _newsItemState.asStateFlow()

    init {
        loadNews()
    }

    fun loadNews(country: String = "us", category: String = "business") {
        _newsUiState.update { it.copy(isLoading = true, isRefreshing = false, error = null) }
        viewModelScope.launch {
            val result = getNewsUseCase(country, category)
            if (result.isSuccess) {
                _newsUiState.update {
                    it.copy(
                        newsList = result.getOrNull() ?: emptyList(),
                        isLoading = false,
                        isRefreshing = false,
                        error = null
                    )
                }
            } else {
                _newsUiState.update {
                    it.copy(
                        error = result.exceptionOrNull()?.message ?: "unknown error",
                        isLoading = false,
                        isRefreshing = false
                    )
                }
            }
        }
    }

    fun refreshNews(country: String = "us", category: String = "business") {
        _newsUiState.update { it.copy(isRefreshing = true) }
        viewModelScope.launch {
            try {
                val result = refreshNewsUseCase(country, category)
                if (result.isSuccess && result.getOrNull()?.isNotEmpty() == true) {
                    _newsUiState.update {
                        it.copy(
                            newsList = result.getOrNull()!!,
                            isLoading = false,
                            error = null
                        )
                    }
                } else {
                    _newsUiState.update {
                        it.copy(
                            error = result.exceptionOrNull()?.message ?: "unknown error",
                            isLoading = false
                        )
                    }
                }
            } finally {
                _newsUiState.update { it.copy(isRefreshing = false) }
            }
        }
    }

    fun toggleBookmark(newsEntity: NewsEntity, isNewsItemUpdate: Boolean) {
        viewModelScope.launch {
            val updated = bookmarkNewUseCase(newsEntity)
            val newList = _newsUiState.value.newsList.map { if (it.url == newsEntity.url) updated else it }
            if (!isNewsItemUpdate) {
                _newsUiState.update { it.copy(newsList = newList) }
            } else {
                _newsItemState.update { updated }
            }

        }
    }

    fun loadNewsByUrl(url: String) {
        viewModelScope.launch {
            _newsItemState.update { getNewsByUrlUseCase(url) }
        }
    }

}

data class NewsUiState(
    val newsList: List<NewsEntity> = emptyList(),
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val error: String? = null,
)