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
 * @param location 包含 locationId & locationName
 * @param weather 天气详情数据
 */
@Serializable
data class LocationWeather(
    val location: Location,
    val weather: WeatherNowResponse
)

@Serializable
data class Location(
    val id: String,
    val name: String
)

/**
 * 和风天气热门城市接口响应实体
 * 对应接口：/geo/v2/city/top
 */
@Serializable
data class TopCityResponse(
    // 状态码，200表示成功
    val code: String,
    // 热门城市列表
    val topCityList: List<TopCityItem>,
    // 数据来源与许可信息
    val refer: ReferInfo
)

/**
 * 热门城市单项数据
 */
@Serializable
data class TopCityItem(
    // 城市名称（如：北京）
    val name: String,
    // 城市ID（和风天气唯一标识，如：101010100）
    val id: String,
    // 纬度
    val lat: String,
    // 经度
    val lon: String,
    // 上级行政区划名称（如：北京）
    val adm2: String,
    // 所属一级行政区域（如：北京市）
    val adm1: String,
    // 所属国家（如：中国）
    val country: String,
    // 时区（如：Asia/Shanghai）
    val tz: String,
    // UTC时间偏移（如：+08:00）
    val utcOffset: String,
    // 是否处于夏令时（0/1）
    val isDst: String,
    // 地区属性（如：city）
    val type: String,
    // 地区评分
    val rank: String,
    // 天气预报网页链接
    val fxLink: String
)
