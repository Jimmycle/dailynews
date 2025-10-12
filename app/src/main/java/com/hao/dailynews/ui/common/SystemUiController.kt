package com.hao.dailynews.ui.common

import android.app.Activity
import android.os.Build
import android.view.View
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.core.view.WindowCompat

class SystemUiController(private val view: View) {

//    fun setStatusBarColor(color: Color, darkIcons: Boolean = false) {
//        val window = (view.context as? Activity)?.window ?: return
//        WindowCompat.getInsetsController(window, view).apply {
//            isAppearanceLightStatusBars = darkIcons
//        }
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
//            window.statusBarColor = color.toArgb()
//        }
//    }
//
//    fun setNavigationBarColor(color: Color, darkIcons: Boolean = false) {
//        val window = (view.context as? Activity)?.window ?: return
//        WindowCompat.getInsetsController(window, view).apply {
//            isAppearanceLightNavigationBars = darkIcons
//        }
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
//            window.navigationBarColor = color.toArgb()
//        }
//    }
}