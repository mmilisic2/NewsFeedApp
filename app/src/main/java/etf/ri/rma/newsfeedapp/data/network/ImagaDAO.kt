package etf.ri.rma.newsfeedapp.data.network

import etf.ri.rma.newsfeedapp.data.RetrofitInstance
import etf.ri.rma.newsfeedapp.data.network.api.ImagaApiService
import etf.ri.rma.newsfeedapp.data.network.exception.InvalidImageURLException
import etf.ri.rma.newsfeedapp.dto.getTagsName
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.Credentials
import retrofit2.HttpException
import java.net.URL

class ImagaDAO {
    private var api: ImagaApiService = RetrofitInstance.imageApi
    private val credentials = Credentials.basic(
        "acc_81af4561352239a",
        "87555ac69d474820acd8f059533a8c3e"
    )

    private val cache = mutableMapOf<String, ArrayList<String>>()

    fun setApiService(apiService: ImagaApiService) {
        this.api = apiService
    }

    suspend fun getTags(imageURL: String): ArrayList<String> {
        if (imageURL.isBlank()) {
            throw InvalidImageURLException("Image URL nije unese")
        }

        if (!isValidUrl(imageURL)) {
            throw InvalidImageURLException("Neispravan URL slike")
        }

        cache[imageURL]?.let {
            return it
        }

        return withContext(Dispatchers.IO) {
            try {
                val response = api.getTags(
                    authorization = credentials,
                    image_url = imageURL,
                )
                val tags = response.getTagsName()
                cache[imageURL] = tags
                tags
            } catch (e: HttpException) {
                throw Exception("API error: ${e.code()} - ${e.message()}")
            } catch (e: Exception) {
                throw Exception("Network error: ${e.message}")
            }
        }
    }

    private fun isValidUrl(url: String): Boolean {
        return try {
            URL(url)
            true
        } catch (_: Exception) {
            false
        }
    }

    companion object {
        val instance = ImagaDAO()
    }
}