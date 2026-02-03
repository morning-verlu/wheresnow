package org.kukro.wheresnow.api

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.kukro.wheresnow.models.WeatherNowResponse

class HeFeng {
    private val API_HOST = "k55n8he33b.re.qweatherapi.com"
    val BASE_URL = "https://$API_HOST/"
    val API_KEY = "808f6dbbf57f46139ef22fa5c54dfe0b"

    val targetLocationIds = listOf<String>("101010200", "101010300")

    private val client = HttpClient() {
        install(ContentNegotiation) {
            json(Json {
                prettyPrint = true
                ignoreUnknownKeys = true
            })
        }
    }

    suspend fun getWeatherNow(locationId: String): Result<WeatherNowResponse> {
        return try {
            val res = client.get("${BASE_URL}v7/weather/now") {
                parameter("location", locationId)
                parameter("key", API_KEY)
            }.body<WeatherNowResponse>()

            Result.success(res)
        } catch (e: Exception) {
            println("❌ 错误: ${e.message}")
            e.printStackTrace()
            Result.failure(e)
        }
    }

}

