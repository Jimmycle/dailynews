package com.hao.dailynews.ui.main

sealed class MainTab {
    object Home : MainTab()
    object Camera : MainTab()
    object Mine : MainTab()
}