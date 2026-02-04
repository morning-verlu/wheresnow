package org.kukro.wheresnow

import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.response.respond
import io.ktor.server.response.respondText
import io.ktor.server.routing.get
import io.ktor.server.routing.routing
import kotlinx.serialization.json.Json
import org.kukro.wheresnow.WeatherRepository.getPlacesByWeatherType
import org.kukro.wheresnow.models.LocationWeather

fun main() {
    WeatherRepository
    embeddedServer(Netty, port = SERVER_PORT, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    install(ContentNegotiation) {
        json(Json {
            prettyPrint = true
            ignoreUnknownKeys = true
        })
    }

    routing {
        get("/") {
            call.respondText("Ktor: ${Greeting().greet()}")
        }

        get("/place/{weatherType}") {
            val weatherTypeStr = call.parameters["weatherType"] ?: run {
                call.respond(
                    HttpStatusCode.BadRequest,
                    "天气类型参数不能为空"
                )
                return@get
            }

            val weatherType = WeatherType.fromString(weatherTypeStr) ?: run {
                val validTypes = WeatherType.getAllValidDescriptions().joinToString(",")
                call.respond(
                    HttpStatusCode.BadRequest,
                    "天气类型不合法，合法值：$validTypes"
                )
                return@get
            }

            val res = try {
                getPlacesByWeatherType(weatherType)
            } catch (e: Exception) {
                call.respond(
                    HttpStatusCode.InternalServerError,
                    "查询天气数据失败：${e.message}"
                )
                return@get
            }

            call.respond<List<LocationWeather>>(
                HttpStatusCode.OK, res
            )
        }

        get("/cities") {
            call.respond(
                HttpStatusCode.OK,
                WeatherRepository.getSupportedCities()
            )
        }
    }
}