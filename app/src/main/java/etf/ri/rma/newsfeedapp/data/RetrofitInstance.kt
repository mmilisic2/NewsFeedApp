package etf.ri.rma.newsfeedapp.data

import etf.ri.rma.newsfeedapp.data.network.api.ImagaApiService
import etf.ri.rma.newsfeedapp.data.network.api.NewsApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    private val retrofitNews by lazy {
        Retrofit.Builder()
            .baseUrl("https://api.thenewsapi.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val newsApi: NewsApiService by lazy {
        retrofitNews.create(NewsApiService::class.java)
    }

    private val retrofitImage by lazy {
        Retrofit.Builder()
            .baseUrl("https://api.imagga.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val imageApi: ImagaApiService by lazy {
        retrofitImage.create(ImagaApiService::class.java)
    }
}
