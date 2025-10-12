package com.hao.dailynews

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.hao.dailynews.ui.main.MainScreen
import com.hao.dailynews.ui.theme.MyAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyAppTheme {
                MainScreen()
//                AppNavHost() // 直接调用，路由全在这里注册
            }

//            val systemUiController = rememberSystemUiController()
//            val useDarkIcons = !isSystemInDarkTheme()
//
//            SideEffect {
//                // 修改系统导航栏属性
//                systemUiController.setNavigationBarColor(
//                    color = dark_navigation_bar_bg_color,
//                    darkIcons = false,
//                    navigationBarContrastEnforced = false
//                )
//                // 修改系统状态栏属性
//                systemUiController.setStatusBarColor(
//                    color = Color.Transparent,
//                    darkIcons = useDarkIcons
//                )
//            }

//            val navController = rememberNavController()
//            NavHost(
//                navController = navController,
//                startDestination = Routes.HOME
//            ) {

//                composable("main") {
//                    MainScreen(
//                            onNewsClick = { url ->
//                                val encodedUrl = URLEncoder.encode(url, "UTF-8")
//                                navController.navigate("detail/$encodedUrl")
//                            },
//                            onSearchClick = {
//                                navController.navigate("search")
//                            }
//                    )
//                }
//                    composable("search") {
//                        SearchScreen(
//                            onBack = {
//                                navController.popBackStack()
//                            },
//                            onNewsClick = { url ->
//                                val encodedUrl = URLEncoder.encode(url, "UTF-8")
//                                navController.navigate("detail/$encodedUrl")
//                            }
//                        )
//                    }
//                    composable("detail/{url}") { backStackEntry ->
//                        val url = backStackEntry.arguments?.getString("url")!!
//                        val decodedUrl = Uri.decode(url)
//                        DetailScreen(url = decodedUrl, navController = navController)
//                    }
//            }
        }
    }

}

