package etf.ri.rma.newsfeedapp.data.network

import etf.ri.rma.newsfeedapp.data.NewsData
import etf.ri.rma.newsfeedapp.data.RetrofitInstance
import etf.ri.rma.newsfeedapp.data.network.api.NewsApiService
import etf.ri.rma.newsfeedapp.data.network.exception.InvalidUUIDException
import etf.ri.rma.newsfeedapp.dto.toNewsItem
import etf.ri.rma.newsfeedapp.model.NewsItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.UUID

class NewsDAO {
    private var api: NewsApiService = RetrofitInstance.newsApi
    private val apiToken = "D18aKYgSrLNiNMAqxGscUk4oJG11Y930vEPSFtC5"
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

    init {
        allStories.addAll(NewsData.getAllNews())
    }

    fun setApiService(apiService: NewsApiService) {
        this.api = apiService
    }

    suspend fun fetchCategoryData(category: String) {
        val currentTime = System.currentTimeMillis()
        val lastTime = lastFetchTime[category] ?: 0L

        if (currentTime - lastTime < FETCH_INTERVAL_MS) {
            return
        }

        try {
            val newStories = withContext(Dispatchers.IO) {
                val response = api.getTopStories(category, apiToken)
                response.news.map {
                    it.toNewsItem().copy(category = category)
                }
            }

            val updatedNewStories = newStories.map { it.copy(isFeatured = true) }

            allStories.removeAll { it.category == category && updatedNewStories.any { new -> new.uuid == it.uuid } }
            allStories.addAll(0, updatedNewStories)

            lastFetchTime[category] = currentTime
        } catch (e: Exception) {
            e.printStackTrace()
            lastFetchTime[category] = currentTime
        }
    }

    suspend fun getTopStoriesByCategory(category: String): List<NewsItem> {
        fetchCategoryData(category)
        return allStories
            .filter { it.category == category }
            .sortedByDescending { it.isFeatured }
            .take(3)
    }

    fun getAllStories(): List<NewsItem> = allStories.toList()

    suspend fun getSimilarStories(uuid: String): List<NewsItem> {
        similarStoriesCache[uuid]?.let {
            return it
        }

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
                    if (!allStories.any { it.uuid == story.uuid }) {
                        allStories.add(story)
                    }
                    similarStoriesDetailsCache[story.uuid] = story
                }

                similarStoriesCache[uuid] = similarStories
                similarStories
            } catch (_: Exception) {
                similarStoriesCache[uuid] = emptyList()
                emptyList()
            }
        }
    }

    fun getStoryFromCache(uuid: String): NewsItem? {
        return similarStoriesDetailsCache[uuid] ?: allStories.find { it.uuid == uuid }
        ?: NewsData.getAllNews().find { it.uuid == uuid }
    }

    companion object {
        val instance = NewsDAO()
    }
}