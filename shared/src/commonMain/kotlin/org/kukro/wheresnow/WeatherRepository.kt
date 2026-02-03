package org.kukro.wheresnow

import org.kukro.wheresnow.models.LocationWeather
import org.kukro.wheresnow.models.NowWeather
import org.kukro.wheresnow.models.ReferInfo
import org.kukro.wheresnow.models.WeatherNowResponse

object WeatherRepository {
    private val weatherData: List<LocationWeather> = listOf(
        // ==================== 晴 ====================
        LocationWeather(
            locationId = "101010100",
            locationName = "镇安",
            weather = WeatherNowResponse(
                code = "200",
                updateTime = "2026-02-03T09:00+08:00",
                fxLink = "http://hfx.link/2ax1",
                now = NowWeather(
                    obsTime = "2026-02-03T08:50+08:00",
                    temp = "5",
                    feelsLike = "3",
                    icon = "100",
                    text = "晴",
                    wind360 = "350",
                    windDir = "北风",
                    windScale = "2",
                    windSpeed = "8",
                    humidity = "45",
                    precip = "0.0",
                    pressure = "1020",
                    vis = "20",
                    cloud = "0",
                    dew = "-5"
                ),
                refer = ReferInfo(
                    sources = listOf("QWeather", "NMC"),
                    license = listOf("QWeather Developers License")
                )
            )
        ),
        LocationWeather(
            locationId = "101010200",
            locationName = "南京",
            weather = WeatherNowResponse(
                code = "200",
                updateTime = "2026-02-03T09:00+08:00",
                fxLink = "http://hfx.link/2ax7",
                now = NowWeather(
                    obsTime = "2026-02-03T08:50+08:00",
                    temp = "-2",
                    feelsLike = "-6",
                    icon = "100",
                    text = "晴",
                    wind360 = "280",
                    windDir = "西风",
                    windScale = "3",
                    windSpeed = "12",
                    humidity = "38",
                    precip = "0.0",
                    pressure = "1023",
                    vis = "25",
                    cloud = "0",
                    dew = "-10"
                ),
                refer = ReferInfo(
                    sources = listOf("QWeather", "NMC"),
                    license = listOf("QWeather Developers License")
                )
            )
        ),
        // ==================== 多云 ====================
        LocationWeather(
            locationId = "101010300",
            locationName = "Xian",
            weather = WeatherNowResponse(
                code = "200",
                updateTime = "2026-02-03T09:00+08:00",
                fxLink = "http://hfx.link/2ax3",
                now = NowWeather(
                    obsTime = "2026-02-03T08:50+08:00",
                    temp = "18",
                    feelsLike = "19",
                    icon = "101",
                    text = "多云",
                    wind360 = "120",
                    windDir = "东南风",
                    windScale = "3",
                    windSpeed = "12",
                    humidity = "70",
                    precip = "0.0",
                    pressure = "1010",
                    vis = "15",
                    cloud = "50",
                    dew = "15"
                ),
                refer = ReferInfo(
                    sources = listOf("QWeather", "NMC"),
                    license = listOf("QWeather Developers License")
                )
            )
        ),
        LocationWeather(
            locationName = "ShangHai",
            locationId = "101010400",
            weather = WeatherNowResponse(
                code = "200",
                updateTime = "2026-02-03T09:00+08:00",
                fxLink = "http://hfx.link/2ax8",
                now = NowWeather(
                    obsTime = "2026-02-03T08:50+08:00",
                    temp = "20",
                    feelsLike = "21",
                    icon = "101",
                    text = "多云",
                    wind360 = "110",
                    windDir = "东风",
                    windScale = "2",
                    windSpeed = "10",
                    humidity = "68",
                    precip = "0.0",
                    pressure = "1009",
                    vis = "18",
                    cloud = "45",
                    dew = "16"
                ),
                refer = ReferInfo(
                    sources = listOf("QWeather", "NMC"),
                    license = listOf("QWeather Developers License")
                )
            )
        ),
        // ==================== 小雨 ====================
        LocationWeather(
            locationId = "101010500",
            locationName = "北京9",
            weather = WeatherNowResponse(
                code = "200",
                updateTime = "2026-02-03T09:00+08:00",
                fxLink = "http://hfx.link/2ax2",
                now = NowWeather(
                    obsTime = "2026-02-03T08:50+08:00",
                    temp = "10",
                    feelsLike = "9",
                    icon = "305",
                    text = "小雨",
                    wind360 = "180",
                    windDir = "南风",
                    windScale = "1",
                    windSpeed = "3",
                    humidity = "85",
                    precip = "0.5",
                    pressure = "1015",
                    vis = "10",
                    cloud = "100",
                    dew = "8"
                ),
                refer = ReferInfo(
                    sources = listOf("QWeather", "NMC"),
                    license = listOf("QWeather Developers License")
                )
            )
        ),
        LocationWeather(
            locationId = "101010600",
            locationName = "北京8",
            weather = WeatherNowResponse(
                code = "200",
                updateTime = "2026-02-03T09:00+08:00",
                fxLink = "http://hfx.link/2ax9",
                now = NowWeather(
                    obsTime = "2026-02-03T08:50+08:00",
                    temp = "9",
                    feelsLike = "7",
                    icon = "305",
                    text = "小雨",
                    wind360 = "190",
                    windDir = "南风",
                    windScale = "2",
                    windSpeed = "5",
                    humidity = "88",
                    precip = "0.8",
                    pressure = "1014",
                    vis = "8",
                    cloud = "100",
                    dew = "7"
                ),
                refer = ReferInfo(
                    sources = listOf("QWeather", "NMC"),
                    license = listOf("QWeather Developers License")
                )
            )
        ),
        // ==================== 大雪 ====================
        LocationWeather(
            locationId = "101011100",
            locationName = "北京7",
            weather = WeatherNowResponse(
                code = "200",
                updateTime = "2026-02-03T09:00+08:00",
                fxLink = "http://hfx.link/2ax4",
                now = NowWeather(
                    obsTime = "2026-02-03T08:50+08:00",
                    temp = "-15",
                    feelsLike = "-20",
                    icon = "402",
                    text = "大雪",
                    wind360 = "300",
                    windDir = "西北风",
                    windScale = "4",
                    windSpeed = "16",
                    humidity = "65",
                    precip = "2.5",
                    pressure = "1025",
                    vis = "5",
                    cloud = "90",
                    dew = "-18"
                ),
                refer = ReferInfo(
                    sources = listOf("QWeather", "NMC"),
                    license = listOf("QWeather Developers License")
                )
            )
        ),
        LocationWeather(
            locationId = "101011200",
            locationName = "北京6",
            weather = WeatherNowResponse(
                code = "200",
                updateTime = "2026-02-03T09:00+08:00",
                fxLink = "http://hfx.link/2ax10",
                now = NowWeather(
                    obsTime = "2026-02-03T08:50+08:00",
                    temp = "-18",
                    feelsLike = "-24",
                    icon = "402",
                    text = "大雪",
                    wind360 = "290",
                    windDir = "西北风",
                    windScale = "5",
                    windSpeed = "18",
                    humidity = "70",
                    precip = "3.0",
                    pressure = "1026",
                    vis = "4",
                    cloud = "95",
                    dew = "-21"
                ),
                refer = ReferInfo(
                    sources = listOf("QWeather", "NMC"),
                    license = listOf("QWeather Developers License")
                )
            )
        ),
        // ==================== 雾 ====================
        LocationWeather(
            locationId = "101011300",
            locationName = "北京5",
            weather = WeatherNowResponse(
                code = "200",
                updateTime = "2026-02-03T09:00+08:00",
                fxLink = "http://hfx.link/2ax5",
                now = NowWeather(
                    obsTime = "2026-02-03T08:50+08:00",
                    temp = "8",
                    feelsLike = "8",
                    icon = "501",
                    text = "雾",
                    wind360 = "0",
                    windDir = "无风",
                    windScale = "0",
                    windSpeed = "0",
                    humidity = "95",
                    precip = "0.0",
                    pressure = "1018",
                    vis = "1",
                    cloud = "80",
                    dew = "7"
                ),
                refer = ReferInfo(
                    sources = listOf("QWeather", "NMC"),
                    license = listOf("QWeather Developers License")
                )
            )
        ),
        // ==================== 霾 ====================
        LocationWeather(
            locationId = "101011400",
            locationName = "北京2",
            weather = WeatherNowResponse(
                code = "200",
                updateTime = "2026-02-03T09:00+08:00",
                fxLink = "http://hfx.link/2ax6",
                now = NowWeather(
                    obsTime = "2026-02-03T08:50+08:00",
                    temp = "6",
                    feelsLike = "5",
                    icon = "502",
                    text = "霾",
                    wind360 = "60",
                    windDir = "东北风",
                    windScale = "1",
                    windSpeed = "2",
                    humidity = "60",
                    precip = "0.0",
                    pressure = "1012",
                    vis = "3",
                    cloud = "30",
                    dew = "3"
                ),
                refer = ReferInfo(
                    sources = listOf("QWeather", "NMC"),
                    license = listOf("QWeather Developers License")
                )
            )
        ),
        // ==================== 阴 ====================
        LocationWeather(
            locationId = "101011500",
            locationName = "北京1",
            weather = WeatherNowResponse(
                code = "200",
                updateTime = "2026-02-03T09:00+08:00",
                fxLink = "http://hfx.link/2ax11",
                now = NowWeather(
                    obsTime = "2026-02-03T08:50+08:00",
                    temp = "4",
                    feelsLike = "2",
                    icon = "104",
                    text = "阴",
                    wind360 = "40",
                    windDir = "东北风",
                    windScale = "2",
                    windSpeed = "7",
                    humidity = "72",
                    precip = "0.0",
                    pressure = "1017",
                    vis = "12",
                    cloud = "90",
                    dew = "1"
                ),
                refer = ReferInfo(
                    sources = listOf("QWeather", "NMC"),
                    license = listOf("QWeather Developers License")
                )
            )
        )
    )

    fun getPlacesByWeatherType(weatherType: WeatherType): List<LocationWeather> {
        return weatherData.filter { it.weather.now.text == weatherType.desc }
    }
}

