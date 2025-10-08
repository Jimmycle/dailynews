package com.hao.dailynews.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hao.dailynews.data.entity.News
import com.hao.dailynews.data.repository.NewsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

//data class MainUiState(
//    val newsList: List<News> = emptyList(),
//    val isLoading: Boolean = false,
//    val error: String? = null
//)
//
//@HiltViewModel
//class MainViewModel @Inject constructor(
//    private val repository: NewsRepository
//) : ViewModel() {
//
//    private val _uiState = MutableStateFlow(MainUiState())
//    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()
//
//    init {
//        fetchNews()
//    }
//
//    fun fetchNews() {
//        viewModelScope.launch {
//            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
//            val result = repository.getTopHeadlines()
//            if (result.isSuccess) {
//                _uiState.value = _uiState.value.copy(
//                    newsList = result.getOrNull() ?: emptyList(), isLoading = false
//                )
//            } else {
//                _uiState.value = _uiState.value.copy(
//                    error = result.exceptionOrNull()?.message ?: "未知错误", isLoading = false
//                )
//            }
//        }
//    }
//
//    fun toggleBookmark(news: News) {
//        viewModelScope.launch {
//            val updated = repository.toggleBookmark(news)
//            val newList = _uiState.value.newsList.map { if (it.url == news.url) updated else it }
//            _uiState.value = _uiState.value.copy(newsList = newList)
//        }
//    }
//}