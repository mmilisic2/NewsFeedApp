package etf.ri.rma.newsfeedapp.model

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation

data class NewsItem(
    @Embedded val newsEntity: NewsEntity,
    @Relation(
        parentColumn = "id",
        entity = TagsEntity::class,
        entityColumn = "id",
        associateBy = Junction(
            value = NewsTagsEntity::class,
            parentColumn = "newsId",
            entityColumn = "tagsId"
        )
    )
    val tags: List<TagsEntity>
) {
    val title: String
        get() = newsEntity.title

    val snippet: String
        get() = newsEntity.snippet

    val category: String
        get() = newsEntity.category

    val imageUrl: String
        get() = newsEntity.imageUrl.toString()

    val isFeatured: Boolean
        get() = newsEntity.isFeatured

    val publishedDate: String
        get() = newsEntity.publishedDate

    val source: String
        get() = newsEntity.source

    val uuid: String
        get() = newsEntity.uuid

    val imageTags: List<TagsEntity>
        get() = tags

    constructor(
        uuid: String,
        title: String,
        snippet: String,
        category: String,
        imageUrl: String,
        isFeatured: Boolean,
        publishedDate: String,
        source: String
    ) : this(
        newsEntity = NewsEntity(
            uuid = uuid,
            title = title,
            snippet = snippet,
            category = category,
            imageUrl = imageUrl,
            isFeatured = isFeatured,
            publishedDate = publishedDate,
            source = source
        ),
        tags = emptyList()
    )
}
