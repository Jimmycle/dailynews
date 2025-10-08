package com.hao.dailynews.ui.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.hao.dailynews.R
import com.hao.dailynews.ui.home.HomeScreen
import com.hao.dailynews.ui.mine.MineScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    onNewsClick: (String) -> Unit,
    onSearchClick: () -> Unit
) {
    val tabs = listOf(HomeTab.NEWS, HomeTab.MINE)
    var selectedTab by remember { mutableStateOf(HomeTab.NEWS) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = when (selectedTab) {
                            HomeTab.NEWS -> stringResource(R.string.tab_title_news)
                            HomeTab.MINE -> stringResource(R.string.tab_title_mine)
                        }
                    )
                },
                actions = {
                    if (selectedTab == HomeTab.NEWS) {
                        IconButton(onClick = onSearchClick) {
                            Icon(
                                painter = painterResource(id = R.drawable.outline_search_24),
                                contentDescription = stringResource(R.string.desc_search)
                            )
                        }
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            TabRow(
                selectedTabIndex = tabs.indexOf(selectedTab),
                containerColor = MaterialTheme.colorScheme.background
            ) {
                tabs.forEach { tab ->
                    Tab(
                        selected = selectedTab == tab,
                        onClick = { selectedTab = tab },
                        icon = {
                            Icon(
                                painter = painterResource(
                                    id = when (tab) {
                                        HomeTab.NEWS -> R.drawable.outline_newspaper_24
                                        HomeTab.MINE -> R.drawable.outline_person_24
                                    }
                                ),
                                contentDescription = null
                            )
                        },
                        text = {
                            Text(
                                text = when (tab) {
                                    HomeTab.NEWS -> stringResource(R.string.tab_title_news)
                                    HomeTab.MINE -> stringResource(R.string.tab_title_mine)
                                }
                            )
                        }
                    )
                }
            }

            // 内容区域（无动画，直接替换）
            Box(modifier = Modifier.weight(1f)) {
                when (selectedTab) {
                    HomeTab.NEWS -> HomeScreen(onNewsClick = onNewsClick)
                    HomeTab.MINE -> MineScreen()
                }
            }
        }
    }
}