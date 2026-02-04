package org.kukro.wheresnow

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.launch
import org.kukro.wheresnow.heFeng.HeFengReq
import org.kukro.wheresnow.models.Location
import org.kukro.wheresnow.models.LocationWeather

object WeatherRepository {

    private val scope = CoroutineScope(Dispatchers.IO)
    private var weatherData = mutableListOf<LocationWeather>()
    val locationMap = mutableMapOf<String, String>()

    fun getPlacesByWeatherType(weatherType: WeatherType): List<LocationWeather> {
        return weatherData.filter { it.weather.now.text == weatherType.desc }
    }

    init {
        scope.launch {
            HeFengReq.getTopCities()
                .onSuccess { res ->
                    locationMap.putAll(res.topCityList.associate { it.id to it.name })

                    res.topCityList.map { city ->
                        async {
                            HeFengReq.getWeatherNow(city.id).map { weather ->
                                LocationWeather(
                                    Location(
                                        id = city.id,
                                        name = locationMap[city.id] ?: ""
                                    ),
                                    weather
                                )
                            }
                        }
                    }.awaitAll().forEach { result ->
                        result
                            .onSuccess {
                                weatherData.add(it)
                            }
                            .onFailure { println("获取天气数据失败：${it.message}") }
                    }
                    println("all weather Data: $weatherData")
                }
                .onFailure {
                    println("获取热门城市失败：${it.message}")
                }
        }
    }


    fun getSupportedCities() = weatherData
}