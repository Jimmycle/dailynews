package com.hao.dailynews.ui.home.news

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.hao.dailynews.R
import com.hao.dailynews.domain.model.NewsEntity
import com.hao.dailynews.ui.common.LoadingContent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsDetailScreen(
    url: String,
    onNavigateUp: () -> Unit,
) {
    val newsViewModel: NewsViewModel = hiltViewModel()
    val newsItemState by newsViewModel.newsItemState.collectAsStateWithLifecycle()

    LaunchedEffect(url) {
        newsViewModel.loadNewsByUrl(url)
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(R.string.detail)) },
                navigationIcon = {
                    IconButton(onClick = onNavigateUp) {
                        Icon(
                            painter = painterResource(id = R.drawable.outline_arrow_back_24),
                            contentDescription = null
                        )
                    }
                }
            )
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            if (newsItemState == null) {
                LoadingContent()
            } else {
                DetailContent(
                    news = newsItemState!!,
                    onBookmarkClick = { newsViewModel.toggleBookmark(newsItemState!!, true) }
                )
            }
        }
    }
}

@Composable
fun DetailContent(
    news: NewsEntity,
    onBookmarkClick: () -> Unit = {},
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        Text(text = news.title, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        news.imageUrl?.let { url ->
            AsyncImage(
                model = url,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .height(200.dp)
            )
            Spacer(Modifier.height(16.dp))
        }
        Text(
            text = news.description ?: "",
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "${stringResource(R.string.sourceName)}${news.sourceName} | ${stringResource(R.string.publishedAt)}${news.publishedAt}",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )
        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            Button(onClick = onBookmarkClick) {
                Text(
                    if (news.isBookmarked) stringResource(R.string.favorite_saved) else stringResource(
                        R.string.favorite
                    )
                )
            }
        }
    }
}