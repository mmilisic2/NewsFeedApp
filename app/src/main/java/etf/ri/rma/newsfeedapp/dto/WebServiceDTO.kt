package etf.ri.rma.newsfeedapp.dto

import com.google.gson.annotations.SerializedName
import etf.ri.rma.newsfeedapp.model.NewsEntity
import etf.ri.rma.newsfeedapp.model.NewsItem
import etf.ri.rma.newsfeedapp.model.TagsEntity
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

data class NewsResponse(
    @SerializedName("data") val news: List<NewsItemDTO>
)

data class NewsItemDTO(
    @SerializedName("uuid") val uuid: String,
    @SerializedName("title") val title: String,
    @SerializedName("snippet") val snippet: String,
    @SerializedName("image_url") val imageUrl: String? = null,
    @SerializedName("categories") val categories: List<String>,
    @SerializedName("source") val source: String,
    @SerializedName("published_at") val publishedDate: String
)

fun NewsItemDTO.toNewsItem(): NewsItem {
    val formattedDate = try {
        val parsedDate = Instant.parse(publishedDate)
            .atZone(ZoneId.systemDefault())
            .toLocalDate()
        parsedDate.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"))
    } catch (e: Exception) {
        publishedDate
    }

    val newsEntity = NewsEntity(
        id = 0,
        uuid = uuid,
        title = title,
        snippet = snippet,
        imageUrl = imageUrl,
        category = categories.firstOrNull()?.lowercase() ?: "general",
        isFeatured = false,
        source = source,
        publishedDate = formattedDate
    )

    return NewsItem(
        newsEntity = newsEntity,
        tags = emptyList()
    )
}

data class ImageTagsResponse(
    @SerializedName("result") val result: TagResult?
)

data class TagResult(
    @SerializedName("tags") val tags: List<TagConfidence>
)

data class TagConfidence(
    @SerializedName("confidence") val confidence: Double,
    @SerializedName("tag") val tag: Tag
)

data class Tag(
    @SerializedName("en") val en: String
)

fun ImageTagsResponse.getTagsName(): ArrayList<String> {
    return ArrayList(result?.tags?.map { it.tag.en } ?: emptyList())
}

fun List<String>.toTagsEntityList(): List<TagsEntity> {
    return this.map { TagsEntity(id = 0, value = it) }
}