package upca.example.topnews.models

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import org.json.JSONObject
import upca.example.topnews.toServerDateTime
import java.util.Date

@Entity
data class Article (
    var title: String? = null,
    var description : String? = null,
    @PrimaryKey
    var url : String = "",
    var urlToImage : String? = null,
    var publishedAt : Date? = null
){

    companion object {

        fun fromJson(value : JSONObject) : Article{
            val title = value.getString("title")
            val description = value.getString("description")
            val url = value.getString("url")
            val urlToImage = value.getString("urlToImage")
            val publishedAt = value.getString("publishedAt")
            val article = Article(
                title = title,
                description = description,
                url = url,
                urlToImage = urlToImage,
                publishedAt = publishedAt.toServerDateTime()
            )
            return article
        }
    }
}

@Dao
interface ArticleDao {

    @Query("SELECT * FROM article")
    suspend fun getAll(): List<Article>

    @Query("SELECT * FROM article WHERE url = :url")
    suspend fun getByUrl(url: String): Article?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(article: Article)

    @Delete
    suspend fun delete(article: Article)
}

