package org.kukro.wheresnow.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Card
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.kukro.wheresnow.WeatherType
import org.kukro.wheresnow.api.HeFeng
import org.kukro.wheresnow.models.Location
import org.kukro.wheresnow.models.LocationWeather
import org.kukro.wheresnow.models.NowWeather
import org.kukro.wheresnow.models.ReferInfo
import org.kukro.wheresnow.models.WeatherNowResponse

class MatchedCitiesScreen(val weatherType: WeatherType) : Screen {
    @OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
    @Composable
    override fun Content() {
        var locationWeathers by remember { mutableStateOf(emptyList<LocationWeather>()) }
        val navigator = LocalNavigator.currentOrThrow
        var isLoading: Boolean by remember { mutableStateOf(false) }
        var showNetworkError: Boolean by remember { mutableStateOf(false) }
        var errorMsg: String? by remember { mutableStateOf("") }

        LaunchedEffect(Unit) {
            isLoading = true
            HeFeng().getPlaceByWeatherType(weatherType)
                .onSuccess {
                    locationWeathers = it
                    isLoading = false
                }
                .onFailure {
                    isLoading = false
                    errorMsg = it.message
                    showNetworkError = true
                }
        }

        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text("Matched Cities")
                    }, navigationIcon = {
                        IconButton(onClick = { navigator.pop() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = null
                            )
                        }
                    }
                )
            }
        ) { paddingValues ->
            LazyColumn(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize(),
                contentPadding = PaddingValues(vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                when {
                    isLoading -> {
                        item {
                            Box(
                                modifier = Modifier.fillParentMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                LoadingIndicator()
                            }
                        }
                    }

                    showNetworkError -> {
                        item {
                            Box(
                                modifier = Modifier.fillParentMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text("网络错误")
                                    errorMsg?.let {
                                        Text(
                                            text = it,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }

                    locationWeathers.isEmpty() -> {
                        item {
                            Box(
                                modifier = Modifier.fillParentMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("暂无符合该条件的城市")
                            }
                        }
                    }

                    else -> {
                        items(
                            items = locationWeathers,
                            key = { it.location.id }
                        ) { locationWeather ->
                            MatchedCityItem(
                                locationWeather = locationWeather,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp)
                                    .animateItem()
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MatchedCityItem(
    locationWeather: LocationWeather,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // 主要信息行
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // 左侧：城市名和主要天气
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = locationWeather.location.name,
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text(
                        text = "${locationWeather.weather.now.temp}°",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Text(
                        text = locationWeather.weather.now.text,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

                // 右侧：展开/收起按钮
                IconButton(
                    onClick = { expanded = !expanded }
                ) {
                    Icon(
                        imageVector = if (expanded) {
                            Icons.Default.KeyboardArrowUp
                        } else {
                            Icons.Default.KeyboardArrowDown
                        },
                        contentDescription = if (expanded) "收起" else "展开"
                    )
                }
            }

            AnimatedVisibility(
                visible = expanded
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

                    // 详细天气信息
                    WeatherDetailRow("体感温度", "${locationWeather.weather.now.feelsLike}°")
                    WeatherDetailRow(
                        "风向风力",
                        "${locationWeather.weather.now.windDir} ${locationWeather.weather.now.windScale}级"
                    )
                    WeatherDetailRow("湿度", "${locationWeather.weather.now.humidity}%")
                    WeatherDetailRow("能见度", "${locationWeather.weather.now.vis}km")
                    WeatherDetailRow("气压", "${locationWeather.weather.now.pressure}hPa")

                    Text(
                        text = "更新时间: ${formatUpdateTime(locationWeather.weather.now.obsTime)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun WeatherDetailRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

private fun formatUpdateTime(isoTime: String): String {
    return isoTime.substringAfter("T").substringBefore("+")
}

@Composable
@Preview
fun MatchedCityItemPreview() {
    val locationWeather = LocationWeather(
        location = Location(
            id = "101010100",
            name = "镇安",
        ),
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
    )

    MatchedCityItem(locationWeather = locationWeather)
}