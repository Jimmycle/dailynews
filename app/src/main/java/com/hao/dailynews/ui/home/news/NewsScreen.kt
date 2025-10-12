package com.hao.dailynews.ui.home.news

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells.Fixed
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.hao.dailynews.R
import com.hao.dailynews.domain.model.NewsEntity
import com.hao.dailynews.ui.common.LoadingContent
import com.hao.dailynews.ui.common.ShowToast

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun NewsScreen(
    onNewsItemClick: (NewsEntity) -> Unit,
) {
    val newsViewModel: NewsViewModel = hiltViewModel()
    val newsUiState by newsViewModel.newsUiState.collectAsStateWithLifecycle()
    val newsItemUiState by newsViewModel.newsItemState.collectAsStateWithLifecycle()

    val pullRefreshState = rememberPullRefreshState(
        refreshing = newsUiState.isRefreshing,
        onRefresh = { newsViewModel.refreshNews() }
    )

    LaunchedEffect(newsItemUiState) {
        Log.i("LaunchedEffect", "LaunchedEffect")
        newsViewModel.loadNews()
    }

    if (newsUiState.isLoading) {
        LoadingContent()
    } else {
        val newsList = newsUiState.newsList
        Box(
            modifier = Modifier
                .pullRefresh(pullRefreshState)
                .fillMaxSize()
        ) {
            LazyVerticalGrid(
                columns = Fixed(2),
                modifier = Modifier
                    .fillMaxSize()
                    .defaultMinSize(minHeight = 200.dp)
            ) {
                items(newsList) { news ->
                    NewsItemCard(
                        news = news,
                        onNewsItemClick = onNewsItemClick,
                        onNewsBookmarkItemClick = { newsViewModel.toggleBookmark(news, false) }
                    )
                }
            }
            PullRefreshIndicator(
                refreshing = newsUiState.isRefreshing,
                state = pullRefreshState,
                modifier = Modifier.align(Alignment.TopCenter)
            )
        }

        newsUiState.error?.let {
            if (it.isNotEmpty()) {
                ShowToast(it)
            }
        }
    }
}

@Composable
fun NewsItemCard(
    news: NewsEntity,
    onNewsItemClick: (NewsEntity) -> Unit,
    onNewsBookmarkItemClick: (NewsEntity) -> Unit,
) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .aspectRatio(0.65f)
            .clickable { onNewsItemClick(news) },
        shape = RoundedCornerShape(size = 6.dp),
    ) {
        Column {
            Box(modifier = Modifier.weight(1f)) {
                news.imageUrl?.let { url ->
                    AsyncImage(
                        model = url,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        placeholder = painterResource(R.drawable.outline_image_24),
                        error = painterResource(R.drawable.outline_image_not_supported_24),
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 6.dp, end = 6.dp, top = 12.dp, bottom = 6.dp)
            ) {
                Text(
                    text = news.title,
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = news.sourceName,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Spacer(Modifier.weight(1f))
                    IconButton(
                        modifier = Modifier.size(32.dp),
                        onClick = { onNewsBookmarkItemClick(news) }
                    ) {
                        Icon(
                            painter = painterResource(
                                id = if (news.isBookmarked) {
                                    R.drawable.outline_bookmark_24
                                } else {
                                    R.drawable.outline_bookmark_border_24
                                }
                            ),
                            contentDescription = stringResource(R.string.favorite),
                            tint = if (news.isBookmarked) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.onSurface
                            }
                        )
                    }
                }
            }
        }
    }
}
