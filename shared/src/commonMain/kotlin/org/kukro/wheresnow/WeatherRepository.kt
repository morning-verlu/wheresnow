package org.kukro.wheresnow

import org.kukro.wheresnow.models.NowWeather
import org.kukro.wheresnow.models.ReferInfo
import org.kukro.wheresnow.models.WeatherNowResponse

object WeatherRepository {
    val data: List<WeatherNowResponse> = listOf(
        // 北京 - 晴
        WeatherNowResponse(
            code = "200",
            updateTime = "2026-02-02T10:00+08:00",
            fxLink = "http://hfx.link/2ax1",
            now = NowWeather(
                obsTime = "2026-02-02T09:50+08:00",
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
        ),
        // 上海 - 小雨
        WeatherNowResponse(
            code = "200",
            updateTime = "2026-02-02T10:00+08:00",
            fxLink = "http://hfx.link/2ax2",
            now = NowWeather(
                obsTime = "2026-02-02T09:50+08:00",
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
        ),
        // 广州 - 多云
        WeatherNowResponse(
            code = "200",
            updateTime = "2026-02-02T10:00+08:00",
            fxLink = "http://hfx.link/2ax3",
            now = NowWeather(
                obsTime = "2026-02-02T09:50+08:00",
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
        ),
        // 哈尔滨 - 大雪
        WeatherNowResponse(
            code = "200",
            updateTime = "2026-02-02T10:00+08:00",
            fxLink = "http://hfx.link/2ax4",
            now = NowWeather(
                obsTime = "2026-02-02T09:50+08:00",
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
        ),
        // 成都 - 雾
        WeatherNowResponse(
            code = "200",
            updateTime = "2026-02-02T10:00+08:00",
            fxLink = "http://hfx.link/2ax5",
            now = NowWeather(
                obsTime = "2026-02-02T09:50+08:00",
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
        ),
        // 西安 - 霾
        WeatherNowResponse(
            code = "200",
            updateTime = "2026-02-02T10:00+08:00",
            fxLink = "http://hfx.link/2ax6",
            now = NowWeather(
                obsTime = "2026-02-02T09:50+08:00",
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
    )

    fun getPlacesByWeatherType(weatherType: WeatherType): List<WeatherNowResponse> {
        return data.filter { it.now.text == weatherType.desc }
    }
}