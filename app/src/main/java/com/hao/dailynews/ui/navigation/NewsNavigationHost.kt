package com.hao.dailynews.ui.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.hao.dailynews.ui.home.news.NewsDetailScreen
import com.hao.dailynews.ui.home.news.NewsScreen

@Composable
fun NewsNavigationHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.NEWS.path
    ) {
        composable(Routes.NEWS.path) {
            NewsScreen(
                onNewsItemClick = { news ->
                    navController.navigate(Routes.NEWS_DETAIL.createRoute(news.url))
                },
            )
        }

        composable(
            route = Routes.NEWS_DETAIL.path,
            arguments = listOf(
                navArgument("url") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val url = backStackEntry.arguments?.getString("url") ?: return@composable
            NewsDetailScreen(
                url = Uri.decode(url),
                onNavigateUp = { navController.popBackStack() }
            )
        }
    }
}