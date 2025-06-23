package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import etf.ri.rma.newsfeedapp.data.NewsData
import etf.ri.rma.newsfeedapp.data.network.ImagaDAO
import etf.ri.rma.newsfeedapp.data.network.NewsDAO
import etf.ri.rma.newsfeedapp.model.NewsItem
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import kotlin.math.abs

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun NewsDetailsScreen(
    newsId: String,
    navController: NavController
) {
    val context = LocalContext.current
    val newsDAO = remember { NewsDAO.getInstance(context) }
    val newsItem = newsDAO.getStoryFromCache(newsId)
        ?: newsDAO.getAllStories().find { it.newsEntity.uuid == newsId }
        ?: NewsData.getAllNews().find { it.newsEntity.uuid == newsId }

    newsItem?.let { item ->
        var imageTags by remember(item.newsEntity.uuid) { mutableStateOf<List<String>?>(null) }
        var similarStories by remember(item.newsEntity.uuid) { mutableStateOf<List<NewsItem>?>(null) }
        var isLoadingTags by remember { mutableStateOf(false) }
        var isLoadingSimilar by remember { mutableStateOf(false) }

        LaunchedEffect(item.newsEntity.uuid) {
            if (imageTags == null && item.newsEntity.imageUrl != null) {
                isLoadingTags = true
                imageTags = try {
                    ImagaDAO.instance.getTags(item.newsEntity.imageUrl)
                } catch (_: Exception) {
                    emptyList()
                }
                isLoadingTags = false
            }

            if (similarStories == null) {
                isLoadingSimilar = true
                similarStories = try {
                    newsDAO.getSimilarStories(item.newsEntity.uuid)
                } catch (_: Exception) {
                    emptyList()
                }
                isLoadingSimilar = false
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = item.newsEntity.title,
                modifier = Modifier.testTag("details_title"),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleLarge
            )

            item.newsEntity.imageUrl?.let { url ->
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(url)
                        .crossfade(true)
                        .build(),
                    contentDescription = "News image",
                    modifier = Modifier
                        .height(200.dp)
                        .testTag("details_image"),
                    contentScale = ContentScale.Crop
                )
            }

            Text(
                text = item.newsEntity.snippet,
                modifier = Modifier.testTag("details_snippet"),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = "Kategorija: ${item.newsEntity.category}",
                modifier = Modifier.testTag("details_category"),
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = "Izvor: ${item.newsEntity.source}",
                modifier = Modifier.testTag("details_source"),
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = "Datum objave: ${item.newsEntity.publishedDate}",
                modifier = Modifier.testTag("details_date"),
                color = MaterialTheme.colorScheme.onBackground
            )

            if (isLoadingTags) {
                CircularProgressIndicator()
            } else {
                imageTags?.let { tags ->
                    if (tags.isNotEmpty()) {
                        Column {
                            Text(
                                text = "Tagovi slike:",
                                color = MaterialTheme.colorScheme.onBackground,
                                style = MaterialTheme.typography.titleMedium
                            )
                            FlowRow(
                                modifier = Modifier
                                    .wrapContentWidth()
                                    .wrapContentHeight()
                            ) {
                                tags.forEach { tag ->
                                    Text(
                                        text = "#$tag ",
                                        modifier = Modifier
                                            .padding(vertical = 4.dp)
                                            .testTag("image_tag"),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Povezane vijesti:",
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleMedium
            )

            if (isLoadingSimilar) {
                CircularProgressIndicator()
            } else {
                similarStories?.let { stories ->
                    if (stories.isNotEmpty()) {
                        Column {
                            stories.forEach { relatedItem ->
                                Text(
                                    text = relatedItem.newsEntity.title,
                                    modifier = Modifier
                                        .testTag("related_news_title")
                                        .clickable {
                                            navController.navigate("/details/${relatedItem.newsEntity.uuid}") {
                                                popUpTo("/home") { inclusive = false }
                                            }
                                        }
                                        .padding(vertical = 4.dp),
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                            }
                        }
                    } else {
                        Text(
                            text = "Nema dostupnih povezanih vijesti",
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { navController.popBackStack("/home", inclusive = false) },
                modifier = Modifier
                    .testTag("details_close_button")
                    .fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Text(
                    text = "Zatvori detalje",
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
    } ?: run {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "Vijest nije pronađena",
                modifier = Modifier.padding(16.dp)
            )
        }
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