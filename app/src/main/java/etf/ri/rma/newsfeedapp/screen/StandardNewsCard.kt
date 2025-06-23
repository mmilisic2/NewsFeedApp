package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import etf.ri.rma.newsfeedapp.model.NewsItem


@Composable
fun StandardNewsCard(newsItem: NewsItem,
                     onNewsItemClick: () -> Unit = {}){
    Row(modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp)
        .clickable {
            onNewsItemClick()
        }){
        // ovaj row je sve je u jednom redu
        // sada kreiram ovaj sadrzaj s lijeve strane, to ce biti column
        // prvo cu napraviti sadrzaj s desne strane to ce biti slika
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(newsItem.newsEntity.imageUrl)
                .build(),
            contentDescription = "News image",
            modifier = Modifier
                .width(80.dp)
                .height(80.dp),
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            // ovo 1f znaci da ce zauzeti onoliko prostora koliko je
            // ostalo u redu
            // sada unutar te column sta ce biti
            // to su title1, title2, snippet text, source i date
            Text(newsItem.newsEntity.title,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colorScheme.onBackground)
            Spacer(modifier = Modifier.height(4.dp))
            // sada drugi tekst za snippet
            Text(newsItem.newsEntity.snippet,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colorScheme.onBackground)
            Spacer(modifier = Modifier.height(4.dp))
            // sada u istom row mi treba source i date
            Text(
                text = "${newsItem.newsEntity.source} • ${newsItem.newsEntity.publishedDate}",
                style = MaterialTheme.typography.labelSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}
