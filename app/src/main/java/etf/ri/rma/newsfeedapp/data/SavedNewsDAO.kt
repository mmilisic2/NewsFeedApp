package etf.ri.rma.newsfeedapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import etf.ri.rma.newsfeedapp.model.News
import etf.ri.rma.newsfeedapp.model.NewsItem
import etf.ri.rma.newsfeedapp.model.NewsTags
import etf.ri.rma.newsfeedapp.model.Tags

@Dao
abstract class SavedNewsDAO {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    abstract suspend fun insertNews(news: News): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    abstract suspend fun insertTag(tag: Tags): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    abstract suspend fun insertNewsTag(newsTag: NewsTags)

    @Query("SELECT * FROM News WHERE uuid = :uuid")
    abstract suspend fun getNewsByUuid(uuid: String): News?

    @Query("SELECT * FROM News")
    abstract suspend fun getAllNewsEntities(): List<News>

    @Query("SELECT * FROM News WHERE category = :category")
    abstract suspend fun getNewsEntitiesByCategory(category: String): List<News>

    @Query("SELECT * FROM Tags WHERE value = :tagValue")
    abstract suspend fun getTagByValue(tagValue: String): Tags?

    @Query("SELECT t.value FROM Tags t INNER JOIN NewsTags nt ON t.id = nt.tagsId WHERE nt.newsId = :newsId")
    abstract suspend fun getTagsByNewsId(newsId: Int): List<String>

    @Transaction
    @Query("SELECT * FROM News")
    abstract suspend fun getAllNewsWithTags(): List<NewsItem>

    @Transaction
    @Query("SELECT * FROM News WHERE category = :category")
    abstract suspend fun getNewsWithTagsByCategory(category: String): List<NewsItem>

    @Query("SELECT * FROM Tags")
    abstract suspend fun getAllTags(): List<Tags>

    @Query("UPDATE News SET isFeatured = 0 WHERE category = :category")
    abstract suspend fun resetFeaturedByCategory(category: String)

    @Query("UPDATE News SET isFeatured = :isFeatured WHERE uuid = :uuid")
    abstract suspend fun updateFeaturedStatus(uuid: String, isFeatured: Boolean)

    @Transaction
    @Query("""
        SELECT DISTINCT n.* FROM News n 
        INNER JOIN NewsTags nt ON n.id = nt.newsId 
        INNER JOIN Tags t ON nt.tagsId = t.id 
        WHERE t.value IN (:tags) 
        ORDER BY n.publishedDate DESC
    """)
    abstract suspend fun getNewsWithTagsOrderedByDate(tags: List<String>): List<NewsItem>

    suspend fun saveNews(news: NewsItem): Boolean {
        val existingNews = getNewsByUuid(news.newsEntity.uuid)
        if (existingNews != null) {
            return false
        }

        val newsId = insertNews(news.newsEntity)
        if (newsId == -1L) {
            return false
        }

        val actualNewsId = if (newsId > 0) newsId.toInt() else {
            getNewsByUuid(news.newsEntity.uuid)?.id ?: return false
        }

        for (tag in news.tags) {
            val tagId = insertTag(tag)
            val actualTagId = if (tagId > 0) tagId.toInt() else {
                getTagByValue(tag.value)?.id ?: continue
            }
            insertNewsTag(NewsTags(actualNewsId, actualTagId))
        }

        return true
    }

    suspend fun allNews(): List<NewsItem> {
        return getAllNewsWithTags()
    }

    suspend fun getNewsWithCategory(category: String): List<NewsItem> {
        return getNewsWithTagsByCategory(category)
    }

    suspend fun addTags(tags: List<String>, newsId: Int): Int {
        var newTagsCount = 0

        for (tagValue in tags) {
            var tag = getTagByValue(tagValue)
            if (tag == null) {
                val tagId = insertTag(Tags(value = tagValue))
                if (tagId > 0) {
                    newTagsCount++
                    tag = Tags(id = tagId.toInt(), value = tagValue)
                } else {
                    tag = getTagByValue(tagValue)
                }
            }

            tag?.let {
                insertNewsTag(NewsTags(newsId, it.id))
            }
        }

        return newTagsCount
    }

    suspend fun getTags(newsId: Int): List<String> {
        return getTagsByNewsId(newsId)
    }

    suspend fun getSimilarNews(tags: List<String>): List<NewsItem> {
        return if (tags.isEmpty()) {
            emptyList()
        } else {
            getNewsWithTagsOrderedByDate(tags)
        }
    }
}