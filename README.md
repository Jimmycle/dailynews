# Daily News Reader - Android 实战项目

一个现代化 Android 新闻阅读器，用于展示 Jetpack、MVVM、Kotlin 协程等核心技术。

## ✨ 功能
- 首页新闻流
- 下拉刷新 / 上拉加载
- 新闻详情查看
- 收藏功能（本地 Room 存储）
- 深色主题切换
- 搜索新闻

## 🛠 技术栈
- Kotlin + Coroutines
- MVVM 架构
- Jetpack: ViewModel, LiveData, Room, Navigation, Hilt
- Retrofit + Coil
- Jetpack Compose（ViewBinding）

## 📸 截图


## ▶ 如何正常运行
1. 注册 [NewsAPI](https://newsapi.org) 获取 API Key
2. 在 `local.properties` 添加：


## 项目架构
```
app/
├── data/                  # 数据层
│   ├── entity/            # 实体类           
│   │   └── News.kt        
│   ├── local/             # Room 数据库
│   │   └── NewsDao.kt
│   │   └── AppDatabase.kt
│   ├── remote/            
│   │   └── DtoExtensions.kt
│   │   └── NewsResponse.kt
│   │   └── NewsService.kt  # Retrofit 接口
│   └── repository/         # 统一数据源
│       └── NewsRepository.kt
│
├── domain/                     # 业务逻辑（可选）
│   └── GetNewsUseCase.kt
│
├── ui/                         # 表现层
│   ├── main/                   # 首页
│   │   ├── MainScreen.kt
│   │   └── MainViewModel.kt    # Composable组件
│   ├── detail/                 # 详情页
│   │   └── DetailScreen.kt
│   │   └── DetailViewModel.kt  # Composable组件
│   └── search/                 # 搜索
│
├── util/                  # 工具类
│   └── Extensions.kt
│
└── di/                    # Hilt 依赖注入
└── AppModule.kt
```
## 核心技术栈
| 模块     | 技术选型                                         |
| -------- | ------------------------------------------------ |
| 语言     | Kotlin                                           |
| 构建工具 | Gradle (AGP)                                     |
| 架构     | MVVM                                             |
| UI       | Jetpack Compose（推荐）或 ViewBinding + Fragment |
| 网络     | Retrofit + OkHttp + Moshi                        |
| 异步     | Kotlin Coroutines + Flow                         |
| 本地存储 | Room Database                                    |
| 图片加载 | Coil                                             |
| 依赖注入 | Hilt                                             |
| 导航     | Jetpack Navigation                               |
| 状态管理 | StateFlow / LiveData                             |
| 主题     | DayNight Theme (Material3)                       |