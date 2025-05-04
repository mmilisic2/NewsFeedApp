package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import etf.ri.rma.newsfeedapp.data.NewsData
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import kotlin.math.abs

@Composable
fun NewsDetailsScreen(
    newsId: String,
    navController: NavController
) {
    val newsItem = NewsData.getAllNews().find { it.id == newsId }
    val relatedNews = remember(newsItem) {
        NewsData.getAllNews()
            .filter { it.category == newsItem?.category && it.id != newsId }
            .sortedWith(compareBy(
                { abs(dateDifference(it.publishedDate, newsItem?.publishedDate ?: "")) },
                { it.title }
            ))
            .take(2)
    }
    newsItem?.let {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(text = it.title, modifier = Modifier.testTag("details_title"),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleLarge)
            Text(text = it.snippet, modifier = Modifier.testTag("details_snippet"),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleMedium)
            Text(text = it.category, modifier = Modifier.testTag("details_category"),
                color = MaterialTheme.colorScheme.onBackground)
            Text(text = it.source, modifier = Modifier.testTag("details_source"),
                color = MaterialTheme.colorScheme.onBackground)
            Text(text = it.publishedDate, modifier = Modifier.testTag("details_date"),
                color = MaterialTheme.colorScheme.onBackground)

            Spacer(modifier = Modifier.height(16.dp))

            Text("Povezane vijesti iz iste kategorije: ",
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleMedium)
            relatedNews.forEachIndexed { index, relatedItem ->
                Text(
                    text = relatedItem.title,
                    modifier = Modifier
                        .testTag("related_news_title_${index + 1}")
                        .clickable {
                            navController.navigate("/details/${relatedItem.id}") {
                                popUpTo("/home") { inclusive = false }
                            }
                        },
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { navController.popBackStack("/home", inclusive = false) },
                modifier = Modifier.testTag("details_close_button"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Text("Zatvori detalje",
                    color = MaterialTheme.colorScheme.onBackground)
            }
        }
    } ?: run {
        Text("Vijest nije pronađena", modifier = Modifier.padding(16.dp))
    }
}

fun dateDifference(date1: String, date2: String): Long {
    val dateFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy")
    return try {
        val d1 = LocalDate.parse(date1, dateFormat)
        val d2 = LocalDate.parse(date2, dateFormat)
        abs(d1.toEpochDay() - d2.toEpochDay())
    } catch (_: Exception) {
        Long.MAX_VALUE
    }
}



