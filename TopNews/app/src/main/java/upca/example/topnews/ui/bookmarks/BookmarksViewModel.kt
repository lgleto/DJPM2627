package upca.example.topnews.ui.bookmarks

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import upca.example.topnews.models.AppDatabase
import upca.example.topnews.models.Article

data class BookmarksViewState (
    val articles : List<Article> = arrayListOf(),
    val error : String? = null,
    var isLoading : Boolean = false,
)

class BookmarksViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(BookmarksViewState())
    val uiState : StateFlow<BookmarksViewState> = _uiState.asStateFlow()

    fun fetchArticles(context: Context){
        viewModelScope.launch (Dispatchers.IO) {
            val articlesInDb = AppDatabase
                .getInstance(context)
                .articleDao()
                .getAll()
            _uiState.value = _uiState.value.copy(
                articles = articlesInDb.toList()
            )
        }
    }
}