package org.kukro.wheresnow.models

import kotlinx.serialization.Serializable

/**
 * 和风天气实时天气 API 响应根对象
 */
@Serializable
data class WeatherNowResponse(
    // 状态码（200 表示成功）
    val code: String,
    // API 最近更新时间（格式：yyyy-MM-dd'T'HH:mm+08:00）
    val updateTime: String,
    // 响应式页面链接
    val fxLink: String,
    // 实时天气数据
    val now: NowWeather,
    // 数据来源/许可信息
    val refer: ReferInfo
)

/**
 * 实时天气详情
 */
@Serializable
data class NowWeather(
    // 数据观测时间
    val obsTime: String,
    // 温度（摄氏度）
    val temp: String,
    // 体感温度（摄氏度）
    val feelsLike: String,
    // 天气图标代码
    val icon: String,
    // 天气文字描述（如：多云、晴）
    val text: String,
    // 风向 360 角度
    val wind360: String,
    // 风向（如：东南风）
    val windDir: String,
    // 风力等级
    val windScale: String,
    // 风速（公里/小时）
    val windSpeed: String,
    // 相对湿度（百分比）
    val humidity: String,
    // 过去1小时降水量（毫米）
    val precip: String,
    // 大气压强（百帕）
    val pressure: String,
    // 能见度（公里）
    val vis: String,
    // 云量（百分比，可能为空）
    val cloud: String?,
    // 露点温度（可能为空）
    val dew: String?
)

/**
 * 数据来源/许可信息
 */
@Serializable
data class ReferInfo(
    // 原始数据来源（可能为空）
    val sources: List<String>? = emptyList(),
    // 数据许可/版权声明（可能为空）
    val license: List<String>? = emptyList()
)

/**
 * 绑定 地区ID + 对应的天气数据
 * @param locationId 地区唯一标识（如bwi/sha）
 * @param weather 天气详情数据
 */
@Serializable
data class LocationWeather(
    val locationId: String,
    val locationName: String,
    val weather: WeatherNowResponse
)