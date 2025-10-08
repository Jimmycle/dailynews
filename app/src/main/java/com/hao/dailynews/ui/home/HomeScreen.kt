package com.hao.dailynews.ui.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.hao.dailynews.ui.component.NewsItem

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun HomeScreen(
    onNewsClick: (String) -> Unit
) {
    val viewModel: HomeViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()

    val pullRefreshState = rememberPullRefreshState(
        refreshing = uiState.isRefreshing,
        onRefresh = { viewModel.refreshNews() }
    )

    Box(modifier = Modifier.pullRefresh(pullRefreshState)) {

        LazyColumn {
            items(uiState.newsList) { news ->
                NewsItem(
                    news = news,
                    onBookmarkClick = { viewModel.toggleBookmark(it) },
                    onClick = { onNewsClick(news.url) }
                )
            }
        }
        PullRefreshIndicator(
            refreshing = uiState.isRefreshing,
            state = pullRefreshState,
            modifier = Modifier.align(Alignment.TopCenter)
        )
    }
}

