package org.kukro.wheresnow.api

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.kukro.wheresnow.WeatherType
import org.kukro.wheresnow.models.LocationWeather

object HeFeng {
//        val BASE_URL = "http://192.168.1.241:10000"
    val BASE_URL = "https://api.jkot.net"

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

    suspend fun getPlaceByWeatherType(weatherType: WeatherType): Result<List<LocationWeather>> {
        return try {
            val res =
                client
                    .get("${BASE_URL}/place/${weatherType.desc}")
                    .body<List<LocationWeather>>()

            Result.success(res)
        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure(e)
        }
    }

    suspend fun getSupportedCities(): Result<List<LocationWeather>> {
        return try {
            val res = client
                .get("$BASE_URL/cities")
                .body<List<LocationWeather>>()

            Result.success(res)
        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure(e)
        }
    }

}

