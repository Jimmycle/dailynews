package com.hao.dailynews.ui.main

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRailDefaults.windowInsets
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.hao.dailynews.R
import com.hao.dailynews.ui.camera.CameraScreen
import com.hao.dailynews.ui.home.HomeScreen
import com.hao.dailynews.ui.mine.MineScreen
import com.hao.dailynews.ui.theme.dark_navigation_bar_bg_color

@Composable
fun MainScreen() {
    var selectedScreen by remember { mutableStateOf<MainTab>(MainTab.Home) }
    val navigateTo = { screen: MainTab ->
        if (screen != MainTab.Camera) {
            selectedScreen = screen  // Screen.Camera 需要不能选中的效果！
        }
    }
    Scaffold(
        bottomBar = {
            val bottomPadding = with(LocalDensity.current) {
                windowInsets.getBottom(LocalDensity.current).toDp()
            }
            CustomBottomNavigationBar(
                modifier = Modifier.padding(bottom = bottomPadding),
                onHomeClick = { navigateTo(MainTab.Home) },
                onCameraClick = { navigateTo(MainTab.Camera) },
                onMineClick = { navigateTo(MainTab.Mine) },
                currentTab = selectedScreen
            )
        },
        content = { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = padding.calculateTopPadding(), bottom = 12.dp)
            ) {
                if (selectedScreen == MainTab.Home) {
                    HomeScreen()
                } else if (selectedScreen == MainTab.Mine) {
                    MineScreen()
                } else {
                    CameraScreen()
                }
            }
        }
    )
}

@Composable
fun CustomBottomNavigationBar(
    modifier: Modifier,
    onHomeClick: () -> Unit,
    onCameraClick: () -> Unit,
    onMineClick: () -> Unit,
    currentTab: MainTab,
) {
    val tonalElevation = 1.dp
    Surface(
        color = dark_navigation_bar_bg_color,
        tonalElevation = tonalElevation,
        shadowElevation = 2.dp,
    ) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .height(56.dp)
                .background(dark_navigation_bar_bg_color),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomBarItem(
                label = stringResource(R.string.main_tab_title_home),
                icon = ImageVector.vectorResource(R.drawable.outline_home_24),
                selected = currentTab == MainTab.Home,
                onClick = onHomeClick,
            )
            // 中间 - 仅图标
            Box(
                modifier = Modifier
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onCameraClick
                    )
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.outline_add_circle_outline_24),
                    contentDescription = "Camera",
                    tint = Color.White,
                    modifier = Modifier.size(42.dp)
                )
            }
            BottomBarItem(
                label = stringResource(R.string.main_tab_title_mine),
                icon = ImageVector.vectorResource(R.drawable.outline_person_24),
                selected = currentTab == MainTab.Mine,
                onClick = onMineClick,
            )
        }
    }
}

@Composable
private fun BottomBarItem(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val textColor = if (selected) Color.White else Color.Gray
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .clickable(
                onClick = onClick,
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            )
            .padding(6.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = textColor,
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = label,
            color = textColor,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}