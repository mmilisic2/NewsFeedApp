package etf.ri.rma.newsfeedapp.data

import etf.ri.rma.newsfeedapp.model.NewsItem

object NewsData {
    fun getAllNews(): List<NewsItem> = listOf(
        NewsItem("1", "Vijest vijest naslov naslov", "Snippet snippet tekst tekst snippet snippet", null, "Politika", false, "Avaz", "2025-04-01"),
        NewsItem("2", "Naslov naslov vijest vijest", "Tekst snippet tekst snippet vijest snippet", null, "Politika", true, "Klix", "2025-03-28"),
        NewsItem("3", "Vijest naslov naslov vijest", "Snippet tekst snippet tekst snippet tekst", null, "Sport", true, "SportSport.ba", "2025-04-03"),
        NewsItem("4", "Naslov vijest vijest naslov", "Tekst tekst snippet snippet tekst snippet", null, "Sport", false, "N1", "2025-03-30"),
        NewsItem("5", "Vijest naslov tekst tekst", "Snippet snippet snippet tekst naslov tekst", null, "Nauka/tehnologija", true, "Oslobođenje", "2025-03-29"),
        NewsItem("6", "Naslov vijest tekst snippet", "Tekst snippet tekst snippet naslov snippet", null, "Nauka/tehnologija", false, "Oslobođenje", "2025-04-02"),
        NewsItem("7", "Vijest tekst naslov naslov", "Snippet snippet vijest snippet tekst tekst", null, "Politika", false, "Avaz", "2025-03-27"),
        NewsItem("8", "Naslov naslov snippet tekst", "Vijest snippet tekst tekst snippet snippet", null, "Sport", true, "Avaz", "2025-03-31"),
        NewsItem("9", "Vijest tekst naslov snippet", "Snippet tekst snippet tekst snippet tekst", null, "Nauka/tehnologija", true, "Klix", "2025-04-04"),
        NewsItem("10", "Naslov vijest snippet naslov", "Tekst snippet snippet tekst tekst snippet", null, "Politika", false, "Oslobođenje", "2025-03-26"),
        NewsItem("11", "Vijest naslov tekst vijest", "Snippet tekst snippet snippet naslov tekst", null, "Sport", false, "SportSport.ba", "2025-04-05"),
        NewsItem("12", "Tekst naslov snippet vijest", "Vijest snippet tekst tekst snippet snippet", null, "Nauka/tehnologija", false, "Avaz", "2025-04-01"),
        NewsItem("13", "Naslov snippet vijest tekst", "Snippet tekst snippet tekst naslov tekst", null, "Politika", true, "Klix", "2025-03-25"),
        NewsItem("14", "Vijest tekst snippet naslov", "Snippet snippet tekst tekst vijest tekst", null, "Sport", true, "N1", "2025-03-24"),
        NewsItem("15", "Naslov tekst vijest snippet", "Tekst snippet naslov snippet snippet tekst", null, "Nauka/tehnologija", true, "Oslobođenje", "2025-03-28"),
        NewsItem("16", "Vijest naslov naslov tekst", "Snippet snippet snippet tekst vijest tekst", null, "Politika", false, "Avaz", "2025-03-23"),
        NewsItem("17", "Naslov snippet vijest naslov", "Vijest tekst snippet snippet tekst snippet", null, "Sport", false, "N1", "2025-04-06"),
        NewsItem("18", "Tekst tekst naslov vijest", "Snippet snippet tekst snippet naslov snippet", null, "Nauka/tehnologija", false, "Oslobođenje", "2025-03-22"),
        NewsItem("19", "Vijest naslov tekst snippet", "Tekst snippet snippet tekst naslov snippet", null, "Politika", true, "Klix", "2025-03-21"),
        NewsItem("20", "Naslov tekst vijest tekst", "Snippet snippet snippet tekst tekst snippet", null, "Sport", true, "SportSport.ba", "2025-04-07")
    )
}
