package etf.ri.rma.newsfeedapp.data

import etf.ri.rma.newsfeedapp.model.NewsItem

object NewsData {
    fun getAllNews(): List<NewsItem> = listOf(
        NewsItem("1", "Vijest vijest naslov naslov", "Snippet snippet tekst tekst snippet snippet", null, "Politika", false, "Avaz", "01-04-2025"),
        NewsItem("2", "Naslov naslov vijest vijest", "Tekst snippet tekst snippet vijest snippet", null, "Politika", true, "Klix", "28-03-2025"),
        NewsItem("3", "Vijest naslov naslov vijest", "Snippet tekst snippet tekst snippet tekst", null, "Sport", true, "SportSport.ba", "03-04-2025"),
        NewsItem("4", "Naslov vijest vijest naslov", "Tekst tekst snippet snippet tekst snippet", null, "Sport", false, "N1", "30-03-2025"),
        NewsItem("5", "Vijest naslov tekst tekst", "Snippet snippet snippet tekst naslov tekst", null, "Nauka/tehnologija", true, "Oslobođenje", "29-03-2025"),
        NewsItem("6", "Naslov vijest tekst snippet", "Tekst snippet tekst snippet naslov snippet", null, "Nauka/tehnologija", false, "Oslobođenje", "02-04-2025"),
        NewsItem("7", "Vijest tekst naslov naslov", "Snippet snippet vijest snippet tekst tekst", null, "Politika", false, "Avaz", "27-03-2025"),
        NewsItem("8", "Naslov naslov snippet tekst", "Vijest snippet tekst tekst snippet snippet", null, "Sport", true, "Avaz", "31-03-2025"),
        NewsItem("9", "Vijest tekst naslov snippet", "Snippet tekst snippet tekst snippet tekst", null, "Nauka/tehnologija", true, "Klix", "04-04-2025"),
        NewsItem("10", "Naslov vijest snippet naslov", "Tekst snippet snippet tekst tekst snippet", null, "Politika", false, "Oslobođenje", "26-03-2025"),
        NewsItem("11", "Vijest naslov tekst vijest", "Snippet tekst snippet snippet naslov tekst", null, "Sport", false, "SportSport.ba", "05-04-2025"),
        NewsItem("12", "Tekst naslov snippet vijest", "Vijest snippet tekst tekst snippet snippet", null, "Nauka/tehnologija", false, "Avaz", "01-04-2025"),
        NewsItem("13", "Naslov snippet vijest tekst", "Snippet tekst snippet tekst naslov tekst", null, "Politika", true, "Klix", "25-03-2025"),
        NewsItem("14", "Vijest tekst snippet naslov", "Snippet snippet tekst tekst vijest tekst", null, "Sport", true, "N1", "24-03-2025"),
        NewsItem("15", "Naslov tekst vijest snippet", "Tekst snippet naslov snippet snippet tekst", null, "Nauka/tehnologija", true, "Oslobođenje", "28-03-2025"),
        NewsItem("16", "Vijest naslov naslov tekst", "Snippet snippet snippet tekst vijest tekst", null, "Politika", false, "Avaz", "23-03-2025"),
        NewsItem("17", "Naslov snippet vijest naslov", "Vijest tekst snippet snippet tekst snippet", null, "Sport", false, "N1", "06-04-2025"),
        NewsItem("18", "Tekst tekst naslov vijest", "Snippet snippet tekst snippet naslov snippet", null, "Nauka/tehnologija", false, "Oslobođenje", "22-03-2025"),
        NewsItem("19", "Vijest naslov tekst snippet", "Tekst snippet snippet tekst naslov snippet", null, "Politika", true, "Klix", "21-03-2025"),
        NewsItem("20", "Naslov tekst vijest tekst", "Snippet snippet snippet tekst tekst snippet", null, "Sport", true, "SportSport.ba", "07-04-2025")
    )
}
