package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import etf.ri.rma.newsfeedapp.model.NewsItem

@Composable
fun NewsList(newsItems: List<NewsItem>, listState: LazyListState, selectedCategory: String,
             navController: NavController?) {
    if (newsItems.isEmpty()) {
        MessageCard(selectedCategory)
    } else {
        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize().testTag("news_list"),
            contentPadding = PaddingValues(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // ovo iterira kroz newsitems, a key je id to je receno u klasi newsitem
            items(newsItems, key = { it.newsEntity.uuid }) { news ->
                if (news.newsEntity.isFeatured) {
                    // is featured ima u newsitem kao atribut to provjerava
                    // na osnovu toga pozivaju se odredjene kartice koje ce se prikazati
                    FeaturedNewsCard(newsItem = news,
                        onNewsItemClick = {
                            navController?.navigate("/details/${news.newsEntity.uuid}")
                        })
                } else {
                    StandardNewsCard(newsItem = news,
                        onNewsItemClick = {
                            navController?.navigate("/details/${news.newsEntity.uuid}")
                        })
                }
            }
        }
    }
}