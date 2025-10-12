package com.hao.dailynews.ui.search

//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
//import androidx.compose.material3.Icon
//import androidx.compose.material3.IconButton
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Surface
//import androidx.compose.material3.Text
//import androidx.compose.material3.TextField
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.collectAsState
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.unit.dp
//import androidx.hilt.navigation.compose.hiltViewModel
//import com.hao.dailynews.R
//import com.hao.dailynews.ui.home.news.NewsItem

//@Composable
//fun SearchScreen(
//    onBack: () -> Unit,
//    onNewsClick: (String) -> Unit
//) {
//    var query by remember { mutableStateOf("") }
//    val viewModel: SearchViewModel = hiltViewModel()
//    val results by viewModel.searchResults.collectAsState()
//
//    Scaffold(
//        topBar = {
//            SearchTopBar(query = query, onQueryChange = { query = it }, onBack = onBack)
//        }
//    ) { padding ->
//        LazyColumn(modifier = Modifier.padding(padding)) {
//            items(results) { news ->
//                NewsItem(news = news, onBookmarkClick = {}, onClick = { onNewsClick(news.url) })
//            }
//        }
//    }
//}
//
//@Composable
//fun SearchTopBar(
//    query: String,
//    onQueryChange: (String) -> Unit,
//    onBack: () -> Unit
//) {
//    Surface(
//        modifier = Modifier
//            .fillMaxWidth()
//            .height(56.dp),
//        color = MaterialTheme.colorScheme.surface,
//        shadowElevation = 4.dp
//    ) {
//        TextField(
//            value = query,
//            onValueChange = onQueryChange,
//            leadingIcon = {
//                IconButton(onClick = onBack) {
//                    Icon(painter = painterResource(R.drawable.outline_arrow_back_24), null)
//                }
//            },
//            placeholder = { Text("搜索新闻...") },
//            modifier = Modifier.fillMaxWidth()
//        )
//    }
//}

