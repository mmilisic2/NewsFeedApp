package etf.ri.rma.newsfeedapp.data.network

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import etf.ri.rma.newsfeedapp.data.NewsData
import etf.ri.rma.newsfeedapp.data.NewsDatabase
import etf.ri.rma.newsfeedapp.data.RetrofitInstance
import etf.ri.rma.newsfeedapp.data.network.api.NewsApiService
import etf.ri.rma.newsfeedapp.data.network.exception.InvalidUUIDException
import etf.ri.rma.newsfeedapp.dto.toNewsItem
import etf.ri.rma.newsfeedapp.model.NewsItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.UUID

class NewsDAO(private val context: Context) {
    private var api: NewsApiService = RetrofitInstance.newsApi
    private val apiToken = "k1zOyIqqDwInNlEnIWEcSyh5f280HXXzDlkiWdz4"
    private val allStories = mutableListOf<NewsItem>()
    private val lastFetchTime = mutableMapOf<String, Long>()
    private val FETCH_INTERVAL_MS = 30_000

    private val similarStoriesCache = mutableMapOf<String, List<NewsItem>>()
    private val similarStoriesDetailsCache = mutableMapOf<String, NewsItem>()

    private val categoryMapping = mapOf(
        "Sve" to null,
        "Politika" to "politics",
        "Sport" to "sports",
        "Nauka" to "science",
        "Tehnologija" to "tech",
        "Biznis" to "business"
    )

    private val database by lazy { NewsDatabase.getDatabase(context) }
    private val savedNewsDao by lazy { database.savedNewsDAO() }

    init {
        allStories.addAll(NewsData.getAllNews())
        saveInitialNewsToDatabase()
    }

    private fun saveInitialNewsToDatabase() {
        GlobalScope.launch {
            try {
                val initialNews = NewsData.getAllNews()
                initialNews.forEach { newsItem ->
                    val existingNews = savedNewsDao.getNewsByUuid(newsItem.newsEntity.uuid)
                    if (existingNews == null) {
                        val newsToSave = newsItem.copy(
                            newsEntity = newsItem.newsEntity.copy(isFeatured = false)
                        )
                        savedNewsDao.saveNews(newsToSave)
                        if (newsItem.tags.isNotEmpty()) {
                            val tags = newsItem.tags.map { it.value }
                            addTagsToStory(newsItem.newsEntity.uuid, tags)
                        }
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun setApiService(apiService: NewsApiService) {
        this.api = apiService
    }

    suspend fun ensureInitialNewsInDatabase() {
        withContext(Dispatchers.IO) {
            try {
                val initialNews = NewsData.getAllNews()
                initialNews.forEach { newsItem ->
                    val existingNews = savedNewsDao.getNewsByUuid(newsItem.newsEntity.uuid)
                    if (existingNews == null) {
                        val newsToSave = newsItem.copy(
                            newsEntity = newsItem.newsEntity.copy(isFeatured = false)
                        )
                        savedNewsDao.saveNews(newsToSave)
                        if (newsItem.tags.isNotEmpty()) {
                            val tags = newsItem.tags.map { it.value }
                            addTagsToStory(newsItem.newsEntity.uuid, tags)
                        }
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    suspend fun fetchCategoryData(category: String) {
        ensureInitialNewsInDatabase()

        val currentTime = System.currentTimeMillis()
        val lastTime = lastFetchTime[category] ?: 0L

        if (currentTime - lastTime < FETCH_INTERVAL_MS) return

        if (!isOnline()) {
            lastFetchTime[category] = currentTime
            return
        }

        try {
            val newStories = withContext(Dispatchers.IO) {
                val response = api.getTopStories(category, apiToken)
                response.news.map {
                    val item = it.toNewsItem()
                    item.copy(newsEntity = item.newsEntity.copy(category = category))
                }
            }

            if (newStories.isNotEmpty()) {
                withContext(Dispatchers.IO) {
                    savedNewsDao.resetFeaturedByCategory(category)
                    newStories.forEach { story ->
                        val featuredStory = story.copy(newsEntity = story.newsEntity.copy(isFeatured = true))
                        savedNewsDao.saveNews(featuredStory)
                        story.newsEntity.imageUrl?.let {
                            try {
                                val imageTags = ImagaDAO.instance.getTags(it)
                                if (imageTags.isNotEmpty()) addTagsToStory(story.newsEntity.uuid, imageTags)
                            } catch (_: Exception) {}
                        }
                    }
                }

                val updated = newStories.map {
                    it.copy(newsEntity = it.newsEntity.copy(isFeatured = true))
                }
                allStories.removeAll { it.newsEntity.category == category && it.newsEntity.isFeatured }
                allStories.addAll(0, updated)
            }
            lastFetchTime[category] = currentTime

        } catch (e: Exception) {
            e.printStackTrace()
            lastFetchTime[category] = currentTime
        }
    }

    private fun isOnline(): Boolean {
        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = connectivityManager.activeNetwork ?: return false
        val networkCapabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
        return networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }

    suspend fun getTopStoriesByCategory(category: String): List<NewsItem> {
        fetchCategoryData(category)
        return withContext(Dispatchers.IO) {
            savedNewsDao.getNewsWithCategory(category)
                .sortedByDescending { it.newsEntity.publishedDate }
                .take(3)
        }
    }

    fun getAllStories(): List<NewsItem> = allStories.toList()

    suspend fun getSimilarStories(uuid: String): List<NewsItem> {
        similarStoriesCache[uuid]?.let { return it }

        return withContext(Dispatchers.IO) {
            try {
                UUID.fromString(uuid)
            } catch (_: IllegalArgumentException) {
                throw InvalidUUIDException("Invalid UUID format: $uuid")
            }

            try {
                val response = api.getSimilarStories(uuid, apiToken)
                val similarStories = response.news.map { it.toNewsItem() }.take(2)

                similarStories.forEach { story ->
                    val storyToSave = story.copy(newsEntity = story.newsEntity.copy(isFeatured = false))
                    savedNewsDao.saveNews(storyToSave)

                    if (!allStories.any { it.newsEntity.uuid == story.newsEntity.uuid }) {
                        allStories.add(storyToSave)
                    }
                    similarStoriesDetailsCache[story.newsEntity.uuid] = storyToSave

                    story.newsEntity.imageUrl?.let { imageUrl ->
                        try {
                            val imageTags = ImagaDAO.instance.getTags(imageUrl)
                            if (imageTags.isNotEmpty()) {
                                addTagsToStory(story.newsEntity.uuid, imageTags)
                            }
                        } catch (_: Exception) {
                        }
                    }
                }

                similarStoriesCache[uuid] = similarStories
                return@withContext similarStories

            } catch (e: Exception) {

                val originalStory = getStoryFromCache(uuid)
                if (originalStory == null) {
                    similarStoriesCache[uuid] = emptyList()
                    return@withContext emptyList()
                }

                val storyTags = getStoryTags(uuid)

                val similarFromDb = if (storyTags.isNotEmpty()) {
                    val allSimilar = savedNewsDao.getSimilarNews(storyTags)

                    val filtered = allSimilar
                        .filter { it.newsEntity.uuid != uuid }
                        .take(2)

                    filtered
                } else {
                    val fallbackStories = if (originalStory.newsEntity.category != null) {
                        savedNewsDao.getNewsWithCategory(originalStory.newsEntity.category!!)
                            .filter { it.newsEntity.uuid != uuid }
                            .take(2)
                    } else {
                        savedNewsDao.getAllNewsWithTags()
                            .filter { it.newsEntity.uuid != uuid }
                            .sortedByDescending { it.newsEntity.publishedDate }
                            .take(2)
                    }

                    fallbackStories
                }

                similarStoriesCache[uuid] = similarFromDb
                return@withContext similarFromDb
            }
        }
    }

    fun getStoryFromCache(uuid: String): NewsItem? {
        return similarStoriesDetailsCache[uuid]
            ?: allStories.find { it.newsEntity.uuid == uuid }
            ?: NewsData.getAllNews().find { it.newsEntity.uuid == uuid }
    }

    suspend fun getStoryTags(uuid: String): List<String> {
        return withContext(Dispatchers.IO) {
            val story = getStoryFromCache(uuid)
            if (story != null && story.tags.isNotEmpty()) return@withContext story.tags.map { it.value }
            val newsEntity = savedNewsDao.getNewsByUuid(uuid)
            if (newsEntity != null) {
                val tagsFromDb = savedNewsDao.getTags(newsEntity.id)
                if (tagsFromDb.isNotEmpty()) return@withContext tagsFromDb
                val storyWithImage = getStoryFromCache(uuid)
                storyWithImage?.newsEntity?.imageUrl?.let {
                    try {
                        val imageTags = ImagaDAO.instance.getTags(it)
                        if (imageTags.isNotEmpty()) {
                            addTagsToStory(uuid, imageTags)
                            return@withContext imageTags
                        }
                    } catch (_: Exception) {}
                }
            }
            emptyList()
        }
    }

    suspend fun addTagsToStory(uuid: String, tags: List<String>) {
        withContext(Dispatchers.IO) {
            val newsEntity = savedNewsDao.getNewsByUuid(uuid)
            newsEntity?.let { savedNewsDao.addTags(tags, it.id) }
        }
    }

    companion object {
        @Volatile
        private var INSTANCE: NewsDAO? = null

        fun getInstance(context: Context): NewsDAO {
            return INSTANCE ?: synchronized(this) {
                val instance = NewsDAO(context.applicationContext)
                INSTANCE = instance
                instance
            }
        }
    }
}