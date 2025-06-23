package etf.ri.rma.newsfeedapp.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "News")
data class NewsEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0, // autoincrement id za relacije
    val uuid: String,
    val title: String,
    val snippet: String,
    val imageUrl: String?, // URL slike - ne koristi se sada
    val category: String, // primjer "Politika", "Sport"
    val isFeatured: Boolean, // Tip novosti "Featured" ili "Non featured"
    val source: String,
    val publishedDate: String,
)

@Entity(tableName = "Tags")
data class TagsEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val value: String
)

@Entity(tableName = "NewsTags", primaryKeys = ["newsId", "tagsId"])
data class NewsTagsEntity(
    val newsId: Int, // id vijesti
    val tagsId: Int
)