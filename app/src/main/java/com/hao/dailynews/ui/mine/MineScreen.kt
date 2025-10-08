package com.hao.dailynews.ui.mine

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

// ui/mine/MineScreen.kt
@Composable
fun MineScreen(
    onBack: () -> Unit = {}
) {
    Column(modifier = Modifier.fillMaxSize()) {
        // 模拟设置项
//        SettingItem(icon = Icons.Default.FontDownload, title = "字体大小") {
//            // 调整字体逻辑
//        }
//        SettingItem(icon = Icons.Default.InvertColors, title = "夜间模式") {
//            // 切换主题
//        }
//        SettingItem(icon = Icons.Default.Palette, title = "更换主题色") {
//            // 换肤功能
//        }
//        SettingItem(icon = Icons.Default.Info, title = "关于") {
//            // 关于页面
//        }
    }
}

@Composable
private fun SettingItem(
    icon: ImageVector,
    title: String,
    onClick: () -> Unit
) {
    ListItem(
        headlineContent = { Text(title) },
        leadingContent = { Icon(icon, null) },
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp)
    )
}