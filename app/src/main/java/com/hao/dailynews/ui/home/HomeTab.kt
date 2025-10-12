package com.hao.dailynews.ui.home

import android.content.Context
import com.hao.dailynews.R

sealed class HomeTab(val getTitle: (Context) -> String) {
    object News : HomeTab({ it.getString(R.string.home_tab_title_news) })
    object Video : HomeTab({ it.getString(R.string.home_tab_title_video) })
    object PH1 : HomeTab({ it.getString(R.string.home_tab_title_placeholder1) })
    object PH2 : HomeTab({ it.getString(R.string.home_tab_title_placeholder2) })
}