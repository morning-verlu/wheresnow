package org.kukro.wheresnow

/**
 * 天气类型枚举（仅包含第二列的天气描述，约束用户输入范围）
 * 所有可选值均来自和风天气接口的天气文字描述
 */
enum class WeatherType(val desc: String) {
    // 晴类
    SUNNY("晴"),
    CLOUDY("多云"),
    FEW_CLOUDS("少云"),
    PARTLY_CLOUDY("晴间多云"),
    OVERCAST("阴"),

    // 雨类
    SHOWER("阵雨"),
    HEAVY_SHOWER("强阵雨"),
    THUNDER_SHOWER("雷阵雨"),
    HEAVY_THUNDER_SHOWER("强雷阵雨"),
    THUNDER_SHOWER_WITH_HAIL("雷阵雨伴有冰雹"),
    LIGHT_RAIN("小雨"),
    MODERATE_RAIN("中雨"),
    HEAVY_RAIN("大雨"),
    EXTREME_RAIN("极端降雨"),
    DRIZZLE("毛毛雨/细雨"),
    TORRENTIAL_RAIN("暴雨"),
    HEAVY_TORRENTIAL_RAIN("大暴雨"),
    SEVERE_TORRENTIAL_RAIN("特大暴雨"),
    FREEZING_RAIN("冻雨"),
    LIGHT_TO_MODERATE_RAIN("小到中雨"),
    MODERATE_TO_HEAVY_RAIN("中到大雨"),
    HEAVY_TO_TORRENTIAL_RAIN("大到暴雨"),
    TORRENTIAL_TO_HEAVY_TORRENTIAL("暴雨到大暴雨"),
    HEAVY_TO_SEVERE_TORRENTIAL("大暴雨到特大暴雨"),
    RAIN("雨"),

    // 雪类
    LIGHT_SNOW("小雪"),
    MODERATE_SNOW("中雪"),
    HEAVY_SNOW("大雪"),
    BLIZZARD("暴雪"),
    SLEET("雨夹雪"),
    RAIN_AND_SNOW("雨雪天气"),
    SHOWER_WITH_SNOW("阵雨夹雪"),
    SNOW_SHOWER("阵雪"),
    LIGHT_TO_MODERATE_SNOW("小到中雪"),
    MODERATE_TO_HEAVY_SNOW("中到大雪"),
    HEAVY_TO_BLIZZARD("大到暴雪"),
    SNOW("雪"),

    // 雾霾/沙尘类
    LIGHT_FOG("薄雾"),
    FOG("雾"),
    HAZE("霾"),
    DUST_BLOWN("扬沙"),
    FLOATING_DUST("浮尘"),
    SANDSTORM("沙尘暴"),
    SEVERE_SANDSTORM("强沙尘暴"),
    DENSE_FOG("浓雾"),
    SEVERE_DENSE_FOG("强浓雾"),
    MODERATE_HAZE("中度霾"),
    HEAVY_HAZE("重度霾"),
    SEVERE_HAZE("严重霾"),
    THICK_FOG("大雾"),
    EXTREME_DENSE_FOG("特强浓雾"),

    // 其他
    HOT("热"),
    COLD("冷");

    /**
     * 核心工具方法：校验用户输入是否合法，并转换为枚举
     * @param input 用户输入的天气描述（如："晴"、"小雨"）
     * @return 匹配的枚举，无匹配则返回 UNKNOWN
     */
    companion object {
        fun fromString(input: String?): WeatherType? {
            if (input.isNullOrBlank()) return null
            val cleanInput = input.trim()
            return entries.firstOrNull { it.desc == cleanInput }
        }

        /**
         * 获取所有合法的天气描述列表（用于UI选择器、输入提示等）
         */
        fun getAllValidDescriptions(): List<String> {
            return entries.map { it.desc }
        }
    }
}