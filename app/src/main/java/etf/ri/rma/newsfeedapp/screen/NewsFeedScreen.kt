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
    var allNews by remember { mutableStateOf(NewsDAO.instance.getAllStories()) }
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
            if (selectedCategory != "Sve") {
                val apiCategory = categoryMapping[selectedCategory]
                apiCategory?.let {
                    val fetchedNews = withContext(Dispatchers.IO) {
                        NewsDAO.instance.getTopStoriesByCategory(it)
                    }
                    allNews = NewsDAO.instance.getAllStories()
                }
            } else {
                allNews = NewsDAO.instance.getAllStories()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            isLoading = false
            listState.scrollToItem(0)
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
                LocalDate.parse(news.publishedDate, dateFormat)
            } catch (_: Exception) {
                null
            }

            (selectedCategory == "Sve" || news.category == categoryMapping[selectedCategory]) &&
                    (startDate == null || (newsDate != null && !newsDate.isBefore(startDate))) &&
                    (endDate == null || (newsDate != null && !newsDate.isAfter(endDate))) &&
                    unwantedWords.none { word ->
                        news.title.contains(word, ignoreCase = true) ||
                                news.snippet.contains(word, ignoreCase = true)
                    }
        }
    }

    val filteredNews = remember(filtersApplied, selectedCategory, startDate, endDate, unwantedWords, allNews) {
        if (filtersApplied) {
            applyFilters()
        } else {
            if (selectedCategory == "Sve") {
                allNews
            } else {
                allNews.filter { news ->
                    news.category == categoryMapping[selectedCategory]
                }.sortedByDescending { it.isFeatured }
            }
        }
    }

    val sortedNews = when (sortOption) {
        SortOption.DATE_ASC -> filteredNews.sortedBy {
            try {
                LocalDate.parse(it.publishedDate, DateTimeFormatter.ofPattern("dd-MM-yyyy"))
            } catch (_: Exception) {
                LocalDate.MIN
            }
        }
        SortOption.DATE_DESC -> filteredNews.sortedByDescending {
            try {
                LocalDate.parse(it.publishedDate, DateTimeFormatter.ofPattern("dd-MM-yyyy"))
            } catch (_: Exception) {
                LocalDate.MIN
            }
        }
        null -> filteredNews
    }

    LaunchedEffect(selectedCategory, sortOption) {
        listState.scrollToItem(0)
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
                    newsItems = sortedNews,
                    listState = listState,
                    selectedCategory = selectedCategory,
                    navController = navController
                )
            }
        }
    }
}