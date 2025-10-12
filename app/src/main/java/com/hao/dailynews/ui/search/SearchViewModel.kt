//package com.hao.dailynews.ui.search
//
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.hao.dailynews.domain.model.News
//import com.hao.dailynews.domain.repository.NewsRepository
//import dagger.hilt.android.lifecycle.HiltViewModel
//import kotlinx.coroutines.flow.MutableStateFlow
//import kotlinx.coroutines.flow.StateFlow
//import kotlinx.coroutines.flow.asStateFlow
//import kotlinx.coroutines.flow.first
//import kotlinx.coroutines.launch
//import javax.inject.Inject
//
////@HiltViewModel
//class SearchViewModel @Inject constructor(
//    private val repository: NewsRepository
//) : ViewModel() {
//
//    private val _searchResults = MutableStateFlow<List<News>>(emptyList())
//    val searchResults: StateFlow<List<News>> = _searchResults.asStateFlow()
//
//    fun search(query: String) {
//        if (query.isBlank()) {
//            _searchResults.value = emptyList()
//            return
//        }
//
//        viewModelScope.launch {
//            // 可扩展：支持网络搜索
//            val allNews = repository.getAllNewsStream().first() // 从数据库查
//            val filtered = allNews.filter { it.title.contains(query, ignoreCase = true) }
//            _searchResults.value = filtered
//        }
//    }
//}