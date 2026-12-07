package upca.example.topnews

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import upca.example.topnews.models.AppDatabase
import upca.example.topnews.models.Article
import upca.example.topnews.ui.bookmarks.BookmarksView
import upca.example.topnews.ui.components.MyBottomBar
import upca.example.topnews.ui.components.MyTopBar
import upca.example.topnews.ui.home.ArticleDetailView
import upca.example.topnews.ui.home.ArticlesView
import upca.example.topnews.ui.theme.TopNewsTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val context = LocalContext.current
            val navController = rememberNavController()
            var title by remember { mutableStateOf("Top News") }
            var isBaseScreen by remember { mutableStateOf(true) }
            var topBarActions by remember {mutableStateOf<@Composable () -> Unit>({})}
            var articleInFocus by remember { mutableStateOf<Article?>(null)}
            var isArticleInFocusOnDatabase by remember { mutableStateOf(false) }
            TopNewsTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        MyTopBar(
                            navController = navController,
                            title = title,
                            isBaseScreen = isBaseScreen,
                            actions = topBarActions
                        )
                    },
                    bottomBar = {
                        MyBottomBar(
                            navController = navController
                        )
                    }
                ) { innerPadding ->
                    NavHost(navController = navController,
                        startDestination = Screen.Home.route,
                        modifier = Modifier.padding(innerPadding)) {
                        composable( route = Screen.Home.route){
                            isBaseScreen = true
                            title = "Top News"
                            topBarActions = {}
                            ArticlesView(
                                navController = navController,
                                category = "",
                                onClickedArticle = {
                                    articleInFocus = it
                                    GlobalScope.launch(Dispatchers.IO) {
                                        val article = AppDatabase.getInstance(context).articleDao().getByUrl(articleInFocus!!.url)
                                        GlobalScope.launch(Dispatchers.Main) {
                                            isArticleInFocusOnDatabase = (article != null)
                                        }
                                    }
                                }
                            )
                        }
                        composable( route = Screen.Sports.route){
                            isBaseScreen = true
                            title = "Sports"
                            topBarActions = {}
                            ArticlesView(
                                navController = navController,
                                category = "sports",
                                onClickedArticle = {
                                    articleInFocus = it
                                    GlobalScope.launch(Dispatchers.IO) {
                                        val article = AppDatabase.getInstance(context).articleDao().getByUrl(articleInFocus!!.url)
                                        GlobalScope.launch(Dispatchers.Main) {
                                            isArticleInFocusOnDatabase = (article != null)
                                        }
                                    }
                                }
                            )
                        }
                        composable( route = Screen.Health.route){
                            isBaseScreen = true
                            title = "Health"
                            topBarActions = {}
                            ArticlesView(
                                navController = navController,
                                category = "health",
                                onClickedArticle = {
                                    articleInFocus = it
                                    GlobalScope.launch(Dispatchers.IO) {
                                        val article = AppDatabase.getInstance(context).articleDao().getByUrl(articleInFocus!!.url)
                                        GlobalScope.launch(Dispatchers.Main) {
                                            isArticleInFocusOnDatabase = (article != null)
                                        }
                                    }
                                }
                            )
                        }
                        composable( route = Screen.Technology.route){
                            isBaseScreen = true
                            title = "Technology"
                            topBarActions = {}
                            ArticlesView(
                                navController = navController,
                                category = "technology",
                                onClickedArticle = {
                                    articleInFocus = it
                                    GlobalScope.launch(Dispatchers.IO) {
                                        val article = AppDatabase.getInstance(context).articleDao().getByUrl(articleInFocus!!.url)
                                        GlobalScope.launch(Dispatchers.Main) {
                                            isArticleInFocusOnDatabase = (article != null)
                                        }
                                    }
                                }
                            )
                        }
                        composable( route = Screen.Bookmarks.route){
                            isBaseScreen = true
                            title = "Bookmarks"
                            topBarActions = {}
                            BookmarksView(
                                navController = navController,
                                onClickedArticle = {
                                    articleInFocus = it
                                    GlobalScope.launch(Dispatchers.IO) {
                                        val article = AppDatabase.getInstance(context).articleDao().getByUrl(articleInFocus!!.url)
                                        GlobalScope.launch(Dispatchers.Main) {
                                            isArticleInFocusOnDatabase = (article != null)
                                        }
                                    }
                                }
                            )
                        }
                        composable( route = Screen.ArticleDetail.route){ backStackEntry ->
                            isBaseScreen = false
                            title = backStackEntry.arguments?.getString("title")?:""
                            val url = (backStackEntry.arguments?.getString("url")?:"").decodeURL()
                            topBarActions = {
                                IconButton(
                                    onClick = {
                                        val intentShare = Intent(Intent.ACTION_SEND)
                                        intentShare.setType("text/plain")
                                        intentShare.putExtra(Intent.EXTRA_SUBJECT,title)
                                        intentShare.putExtra(Intent.EXTRA_TEXT,url)
                                        startActivity(Intent.createChooser(intentShare,"Partilhar"))
                                    }
                                ) {
                                    Icon(
                                        painter = painterResource(id = R.drawable.outline_share_24),
                                        contentDescription = "share"
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        GlobalScope.launch(Dispatchers.IO) {
                                            if (!isArticleInFocusOnDatabase) {
                                                AppDatabase
                                                    .getInstance(context)
                                                    .articleDao()
                                                    .insert(articleInFocus!!)
                                            } else {
                                                AppDatabase
                                                    .getInstance(context)
                                                    .articleDao()
                                                    .delete(articleInFocus!!)
                                            }
                                            GlobalScope.launch(Dispatchers.Main) {
                                                isArticleInFocusOnDatabase = !isArticleInFocusOnDatabase
                                            }
                                        }
                                    }
                                ) {
                                    Icon(
                                        painter = painterResource(id =
                                            if (isArticleInFocusOnDatabase)
                                                R.drawable.baseline_bookmark_24
                                            else
                                                R.drawable.outline_bookmark_24),
                                        contentDescription = "share"
                                    )
                                }
                            }
                            ArticleDetailView(
                                url = url
                            )
                        }
                    }
                }
            }
        }
    }
}

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Sports : Screen("sports")
    object Health : Screen("health")
    object Technology : Screen("technology")
    object Bookmarks : Screen("bookmarks")
    object ArticleDetail : Screen("article_detail/{title}/{url}")
}