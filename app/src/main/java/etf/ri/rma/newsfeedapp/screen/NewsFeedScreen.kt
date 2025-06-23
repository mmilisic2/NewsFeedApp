package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import etf.ri.rma.newsfeedapp.data.network.NewsDAO
import etf.ri.rma.newsfeedapp.model.NewsItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Composable
fun NewsFeedScreen(navController: NavController? = null) {
    val context = LocalContext.current
    val newsDAO = remember { NewsDAO.getInstance(context) }

    var allNews by remember { mutableStateOf<List<NewsItem>>(emptyList()) }
    var isLoading by remember { mutableStateOf(false) }

    val savedStateHandle = navController?.currentBackStackEntry?.savedStateHandle
    var selectedCategory by remember { mutableStateOf("Sve") }
    var sortOption by remember { mutableStateOf<SortOption?>(null) }
    var startDate by remember { mutableStateOf<LocalDate?>(null) }
    var endDate by remember { mutableStateOf<LocalDate?>(null) }
    var unwantedWords by remember { mutableStateOf<List<String>>(emptyList()) }
    var filtersApplied by remember { mutableStateOf(false) }
    val listState = rememberLazyListState()

    val categoryMapping = mapOf(
        "Sve" to null,
        "Politika" to "politics",
        "Sport" to "sports",
        "Nauka" to "science",
        "Tehnologija" to "tech",
        "Biznis" to "business"
    )

    LaunchedEffect(selectedCategory) {
        try {
            isLoading = true
            withContext(Dispatchers.IO) {
                if (selectedCategory != "Sve") {
                    categoryMapping[selectedCategory]?.let { categoryKey ->
                        newsDAO.fetchCategoryData(categoryKey)
                    }
                }
                val stories = newsDAO.getAllStories()
                allNews = stories
            }
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            isLoading = false
            if (selectedCategory != "Sve") {
                listState.scrollToItem(0)
            }
        }
    }

    LaunchedEffect(savedStateHandle) {
        savedStateHandle?.get<Boolean>("filtersApplied")?.let {
            filtersApplied = it
        }
        savedStateHandle?.get<String>("selectedCategory")?.let {
            selectedCategory = it
        }
        savedStateHandle?.get<LocalDate>("startDate")?.let {
            startDate = it
        }
        savedStateHandle?.get<LocalDate>("endDate")?.let {
            endDate = it
        }
        savedStateHandle?.get<List<String>>("unwantedWords")?.let {
            unwantedWords = it
        }
    }

    fun applyFilters(): List<NewsItem> {
        val dateFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy")
        return allNews.filter { news ->
            val newsDate = try {
                LocalDate.parse(news.newsEntity.publishedDate, dateFormat)
            } catch (_: Exception) {
                null
            }

            val categoryMatches = selectedCategory == "Sve" ||
                    news.newsEntity.category == categoryMapping[selectedCategory]

            val dateMatches = (startDate == null || (newsDate != null && !newsDate.isBefore(startDate))) &&
                    (endDate == null || (newsDate != null && !newsDate.isAfter(endDate)))

            val wordsMatch = unwantedWords.none { word ->
                news.newsEntity.title.contains(word, ignoreCase = true) ||
                        news.newsEntity.snippet.contains(word, ignoreCase = true)
            }

            categoryMatches && dateMatches && wordsMatch
        }
    }

    val filteredNews = remember(selectedCategory, startDate, endDate, unwantedWords, allNews, filtersApplied) {
        when {
            filtersApplied -> applyFilters()
            selectedCategory == "Sve" -> allNews
            else -> {
                val categoryNews = allNews.filter { news ->
                    news.newsEntity.category == categoryMapping[selectedCategory]
                }
                categoryNews.sortedWith(
                    compareByDescending<NewsItem> { it.newsEntity.isFeatured }
                        .thenByDescending {
                            try {
                                LocalDate.parse(it.newsEntity.publishedDate, DateTimeFormatter.ofPattern("dd-MM-yyyy"))
                            } catch (_: Exception) {
                                LocalDate.MIN
                            }
                        }
                )
            }
        }
    }

    val sortedNews = when (sortOption) {
        SortOption.DATE_ASC -> filteredNews.sortedBy {
            try {
                LocalDate.parse(it.newsEntity.publishedDate, DateTimeFormatter.ofPattern("dd-MM-yyyy"))
            } catch (_: Exception) {
                LocalDate.MIN
            }
        }
        SortOption.DATE_DESC -> filteredNews.sortedByDescending {
            try {
                LocalDate.parse(it.newsEntity.publishedDate, DateTimeFormatter.ofPattern("dd-MM-yyyy"))
            } catch (_: Exception) {
                LocalDate.MIN
            }
        }
        null -> filteredNews
    }

    LaunchedEffect(sortOption) {
        if (!isLoading && sortOption != null) {
            listState.scrollToItem(0)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center)
            )
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                FilterChipNews(
                    selectedCategory = selectedCategory,
                    onCategorySelected = { category ->
                        if (category != "Više filtera ...") {
                            selectedCategory = category
                            navController?.currentBackStackEntry?.savedStateHandle?.set(
                                "selectedCategory",
                                category
                            )
                        }
                    },
                    navController = navController
                )
                SortingChips(
                    sortOption = sortOption,
                    onSortOptionSelected = { selectedOption ->
                        sortOption = if (sortOption == selectedOption) null else selectedOption
                    }
                )
                NewsList(
                    newsItems = sortedNews.distinctBy { it.newsEntity.uuid },
                    listState = listState,
                    selectedCategory = selectedCategory,
                    navController = navController
                )
            }
        }
    }
}