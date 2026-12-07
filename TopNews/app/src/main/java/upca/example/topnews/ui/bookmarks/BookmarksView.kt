package upca.example.topnews.ui.bookmarks

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import upca.example.topnews.Screen
import upca.example.topnews.encodeURL
import upca.example.topnews.models.Article
import upca.example.topnews.ui.home.ArticleViewRow
import upca.example.topnews.ui.theme.TopNewsTheme
import kotlin.collections.arrayListOf

@Composable
fun BookmarksView(
    modifier: Modifier = Modifier,
    navController: NavController = rememberNavController(),
    onClickedArticle : (Article)->Unit = {}
){

    val viewModel : BookmarksViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()

    val context = LocalContext.current

    BookmarksViewContent(
        modifier = modifier,
        uiState = uiState,
        navController = navController,
        onClickedArticle = onClickedArticle
    )

    LaunchedEffect(Unit) {
        viewModel.fetchArticles(context)
    }

}

@Composable
fun BookmarksViewContent(
    modifier: Modifier = Modifier,
    uiState: BookmarksViewState = BookmarksViewState(),
    navController: NavController = rememberNavController(),
    onClickedArticle : (Article)->Unit = {}
){

    when {
        uiState.error != null ->{
            Box (
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ){
                Text(
                    text = uiState.error,
                    fontSize = TextUnit(16f, TextUnitType.Sp)
                )
            }
        }
        uiState.isLoading ->{
            Box (
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ){
                CircularProgressIndicator()
            }
        }
        else -> {
            LazyColumn(
                modifier = modifier
            ) {
                itemsIndexed(
                    items = uiState.articles
                ) { index, article ->
                    ArticleViewRow(
                        modifier = Modifier
                            .clickable {
                                onClickedArticle(article)
                                navController
                                    .navigate(
                                        Screen.ArticleDetail.route
                                            .replace("{title}", article.title?:"")
                                            .replace("{url}", (article.url?:"").encodeURL())
                                    )
                            },
                        article = article)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BookmarksViewPreview() {
    TopNewsTheme() {
        BookmarksViewContent(
            uiState =
                BookmarksViewState(
                    articles = arrayListOf<Article>(
                        Article(
                            title = "Inicio de Ano na UPCA!",
                            description = "..."
                        ),
                        Article(
                            title = "O Braga foi roubado contra o Sporting!",
                            description = "..."
                        ),
                        Article(
                            title = "O Ronaldo quer volta à seleção!",
                            description = "..."
                        ),
                        Article(
                            title = "Inicio de Ano na UPCA!",
                            description = "..."
                        ),
                        Article(
                            title = "O Braga foi roubado contra o Sporting!",
                            description = "..."
                        ),
                        Article(
                            title = "O Ronaldo quer volta à seleção!",
                            description = "..."
                        ),
                    ),
                    isLoading = false,
                    error = null
                )
        )
    }
}