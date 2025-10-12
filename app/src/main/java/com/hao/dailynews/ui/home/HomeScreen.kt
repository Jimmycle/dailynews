package com.hao.dailynews.ui.home

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.hao.dailynews.ui.navigation.NewsNavigationHost
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun HomeScreen() {
    val context = LocalContext.current
    val tabs = listOf(
        HomeTab.News.getTitle(context),
        HomeTab.Video.getTitle(context),
        HomeTab.PH1.getTitle(context),
        HomeTab.PH2.getTitle(context)
    )
    // 提升状态：在父组件中持有 pagerState ，协调 Tab 和 HorizontalPager 联动
    val coroutineScope = rememberCoroutineScope()
    val (currentPage, setCurrentPage) = remember { mutableIntStateOf(0) }
    val pagerState = rememberPagerState(
        initialPage = currentPage,
        pageCount = { tabs.size }
    )
    // 同步 pagerState → currentPage
    LaunchedEffect(pagerState) {
        snapshotFlow { pagerState.currentPage }.collect { setCurrentPage(it) }
    }
    Scaffold(
        topBar = {
            TopTabView(
                tabs = tabs,
                selectedTabIndex = pagerState.currentPage,
                onTabSelected = {
                    coroutineScope.launch {
                        pagerState.animateScrollToPage(it)
                    }
                }
            )
        },
        content = { padding ->
            Column(modifier = Modifier.padding(padding)) {
                ContentPager(
                    pagerState = pagerState,
                    pageContent = { page ->
                        when (page) {
                            0 -> {
                                NewsNavigationHost()
                            }

                            1 -> Text("Page1")
                            2 -> Text("Page2")
                            else -> Text("未知页面")
                        }
                    }
                )
            }
        }
    )
}

@Composable
fun TopTabView(
    tabs: List<String>,
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit,
) {
    TabRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        selectedTabIndex = selectedTabIndex,
        indicator = { tabPositions ->
            if (selectedTabIndex < tabPositions.size) {
                Box(
                    modifier = Modifier
                        .tabIndicatorOffset(tabPositions[selectedTabIndex])
                        .height(2.dp)
                        .background(Color.Black)
                )
            }
        },
        contentColor = Color.Black,
        divider = @Composable { }
    ) {
        tabs.forEachIndexed { idx, tab ->
            Tab(
                text = {
                    Text(
                        text = tab,
                        style = MaterialTheme.typography.titleSmall
                    )
                },
                selected = selectedTabIndex == idx,
                onClick = { onTabSelected(idx) },
            )
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ContentPager(
    pagerState: PagerState,
    pageContent: @Composable (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    HorizontalPager(
        state = pagerState,
        modifier = modifier
            .fillMaxWidth()
            .fillMaxHeight()
    ) { page ->
        pageContent(page)
    }
}
