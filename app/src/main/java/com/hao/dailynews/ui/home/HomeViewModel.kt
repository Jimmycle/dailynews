package com.hao.dailynews.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hao.dailynews.data.entity.News
import com.hao.dailynews.data.repository.NewsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


data class HomeUiState(
    val newsList: List<News> = emptyList(),
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: NewsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadNewsList()
    }

    private fun loadNewsList() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val result = repository.getTopHeadlines()
            if (result.isSuccess) {
                _uiState.update {
                    it.copy(
                        newsList = result.getOrNull() ?: emptyList(),
                        isLoading = false
                    )
                }
            } else {
                _uiState.update {
                    it.copy(
                        error = result.exceptionOrNull()?.message ?: "未知错误",
                        isLoading = false
                    )
                }
            }
        }
    }

    fun refreshNews() {
        _uiState.update { it.copy(isRefreshing = true) }
        viewModelScope.launch {
            try {
                val result = repository.getTopHeadlines(isRefreshing = true)
                if (result.isSuccess && result.getOrNull()?.isNotEmpty() == true) {
                    _uiState.update {
                        it.copy(newsList = result.getOrNull()!!)
                    }
                }
            } finally {
                _uiState.update { it.copy(isRefreshing = false) }
            }
        }
    }

    fun toggleBookmark(news: News) {
        viewModelScope.launch {
            val updated = repository.toggleBookmark(news)
            val newList = _uiState.value.newsList.map { if (it.url == news.url) updated else it }
            _uiState.value = _uiState.value.copy(newsList = newList)
        }
    }

}

