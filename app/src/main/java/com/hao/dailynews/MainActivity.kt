package com.hao.dailynews

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.hao.dailynews.ui.detail.DetailScreen
import com.hao.dailynews.ui.main.MainScreen
import com.hao.dailynews.ui.search.SearchScreen
import com.hao.dailynews.ui.theme.NewsReaderTheme
import dagger.hilt.android.AndroidEntryPoint
import java.net.URLEncoder

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsReaderTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "main") {
                    composable("main") {
                        MainScreen(
                            onNewsClick = { url ->
                                val encodedUrl = URLEncoder.encode(url, "UTF-8")
                                navController.navigate("detail/$encodedUrl")
                            },
                            onSearchClick = {
                                navController.navigate("search")
                            }
                        )
                    }
                    composable("search") {
                        SearchScreen(
                            onBack = {
                                navController.popBackStack()
                            },
                            onNewsClick = { url ->
                                val encodedUrl = URLEncoder.encode(url, "UTF-8")
                                navController.navigate("detail/$encodedUrl")
                            }
                        )
                    }
                    composable("detail/{url}") { backStackEntry ->
                        val url = backStackEntry.arguments?.getString("url")!!
                        val decodedUrl = Uri.decode(url)
                        DetailScreen(url = decodedUrl, navController = navController)
                    }
                }
            }
        }
    }
}