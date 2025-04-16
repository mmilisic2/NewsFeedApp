package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.rememberLazyListState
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
import etf.ri.rma.newsfeedapp.data.NewsData

@Composable
fun NewsFeedScreen() {
    val allNews = NewsData.getAllNews()
    var selectedCategory by remember { mutableStateOf("Sve") }
    var sortOption by remember { mutableStateOf<SortOption?>(null) }
    val listState = rememberLazyListState()

    val filteredNews = when (selectedCategory) {
        "Politika" -> allNews.filter { it.category == "Politika" }
        "Sport" -> allNews.filter { it.category == "Sport" }
        "Nauka/tehnologija" -> allNews.filter { it.category == "Nauka/tehnologija" }
        "Biznis" -> allNews.filter { it.category == "Biznis" }
        else -> allNews
    }

    val sortedNews = when (sortOption) {
        SortOption.DATE_ASC -> filteredNews.sortedBy { it.publishedDate }
        SortOption.DATE_DESC -> filteredNews.sortedByDescending { it.publishedDate }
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            FilterChipNews(
                selectedCategory = selectedCategory,
                onCategorySelected = { category ->
                    if (selectedCategory != category) {
                        selectedCategory = category
                    }
                }
            )
            SortingChips(
                sortOption = sortOption,
                onSortOptionSelected = { selectedOption ->
                    sortOption = if (sortOption == selectedOption) null else selectedOption
                }
            )
            NewsList(newsItems = sortedNews, listState = listState, selectedCategory)
        }
    }
}
