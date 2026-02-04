package org.kukro.wheresnow.heFeng

import io.github.cdimascio.dotenv.dotenv
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.kukro.wheresnow.heFeng.HeFengReq.dotenv
import org.kukro.wheresnow.models.TopCityResponse
import org.kukro.wheresnow.models.WeatherNowResponse

object HeFengReq {

    private val dotenv = dotenv {
        ignoreIfMissing = true
    }
    private val HOST = "https://k55n8he33b.re.qweatherapi.com"
    private val API_KEY = dotenv["HEFENG_API_KEY"] ?: System.getenv("HEFENG_API_KEY") ?: ""

    private val client = HttpClient {
        install(ContentNegotiation) {
            json(Json {
                prettyPrint = true
                ignoreUnknownKeys = true
            })
        }

        install(Logging) {
            logger = object : Logger {
                override fun log(message: String) {
                    println(message)
                }
            }
            level = LogLevel.ALL
        }
    }


    suspend fun getTopCities(): Result<TopCityResponse> {
        return try {
            val res = client.get("$HOST/geo/v2/city/top") {
                parameter("key", API_KEY)
                parameter("number", 20)
                parameter("range", "cn")
            }.body<TopCityResponse>()

            Result.success(res)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getWeatherNow(location: String): Result<WeatherNowResponse> {
        return try {
            val res = client.get("$HOST/v7/weather/now") {
                parameter("key", API_KEY)
                parameter("location", location)
            }.body<WeatherNowResponse>()

            Result.success(res)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}