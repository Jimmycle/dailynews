package com.hao.dailynews.ui.navigation

import android.net.Uri

sealed class Routes(val path: String) {
    // 一级
    object MAIN : Routes("main")

    // 二级
    object HOME : Routes("home")
    object CAMERA : Routes("camera")
    object ME : Routes("me")

    object NEWS : Routes("news")
    object NEWS_DETAIL : Routes("news/{url}") {
        fun createRoute(url: String): String = "news/${Uri.encode(url)}"
    }
}