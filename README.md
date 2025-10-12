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
![首页](screenshots/img_1.jpg "首页")

## ▶ 如何正常运行
1. 注册 [NewsAPI](https://newsapi.org) 获取 API Key
2. 在 `local.properties` 添加：


## 项目架构
```
app/
├── data/                       # 数据层        
│   ├── local/                  # Room 数据库
│   │   ├── NewsDao.kt
│   │   └── AppDatabase.kt
│   ├── remote/            
│   │   ├── DtoExtensions.kt
│   │   ├── NewsResponse.kt
│   │   └── NewsService.kt      # Retrofit 接口
│   └── repository/             # 统一数据源
│       └── NewsRepository.kt
│
├── domain/                     # 业务逻辑
│   ├── model                   # 统一数据源
│   ├── repository              # 统一数据管理
│   └── usercase                # 定义case
│
├── ui/                         # 表现层
│   ├── common/                 # 公共页面
│   └── home/                   # 首页
│       └── news                # 新闻页
│           └── NewsScreen      # 视图
│           └── NewsViewModel   # VM
│   ├── home/                   # 首页
│   ├── main/                   # 主页
│   ├── navigation/             # 路由配置
│   └── theme/                  # 主题
│── di/                         # Hilt 依赖注入
│    └── AppModule.kt
├── MainActivity
└── MyApplication 
 
```
## 核心技术栈
| 模块       | 技术选型                            |
|----------|---------------------------------|
| 语言       | Kotlin                          |
| 构建工具     | Gradle (AGP)                    |
| 架构       | MVVM                            |
| UI       | Jetpack Compose（推荐）或 ViewBinding + Fragment |
| 网络       | Retrofit + OkHttp + Moshi       |
| 异步       | Kotlin Coroutines + Flow        |
| 本地存储     | Room Database                   |
| 图片加载     | Coil                            |
| 依赖注入     | Hilt                            |
| 导航       | Jetpack Navigation              |
| 状态管理     | StateFlow / LiveData            |
| 主题       | DayNight Theme (Material3)      |
| 内存泄露检测工具 | LeakCanary                      |