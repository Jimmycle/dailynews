package com.hao.dailynews.ui.common

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun ErrorContent(message: String) {
    Box {
        Text(text = message)
    }
}