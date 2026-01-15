/*
 * Copyright 2015-2024 Ritense BV, the Netherlands.
 *
 * Licensed under EUPL, Version 1.2 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * https://joinup.ec.europa.eu/collection/eupl/eupl-text-eupl-12
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" basis,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.ritense.openmeteo.plugin

import com.ritense.openmeteo.client.OpenMeteoClient
import com.ritense.plugin.annotation.Plugin
import com.ritense.plugin.annotation.PluginAction
import com.ritense.plugin.annotation.PluginActionProperty
import com.ritense.processlink.domain.ActivityTypeWithEventName
import io.github.oshai.kotlinlogging.KotlinLogging
import org.operaton.bpm.engine.delegate.DelegateExecution

@Plugin(
    key = "open-meteo",
    title = "Open-Meteo Weather Plugin",
    description = "Fetches current weather data from the Open-Meteo API"
)
class OpenMeteoPlugin(
    private val openMeteoClient: OpenMeteoClient
) {

    @PluginAction(
        key = "get-current-weather",
        title = "Get Current Weather",
        description = "Fetches current weather for a given location and stores it in process variables",
        activityTypes = [ActivityTypeWithEventName.SERVICE_TASK_START]
    )
    fun getCurrentWeather(
        execution: DelegateExecution,
        @PluginActionProperty properties: GetWeatherProperties
    ) {
        logger.info { "Fetching weather for latitude=${properties.latitude}, longitude=${properties.longitude}" }

        val response = openMeteoClient.getCurrentWeather(
            properties.latitude.toDouble(),
            properties.longitude.toDouble()
        )

        execution.setVariable("weatherTemperature", response.currentWeather.temperature)
        execution.setVariable("weatherWindspeed", response.currentWeather.windspeed)
        execution.setVariable("weatherWinddirection", response.currentWeather.winddirection)
        execution.setVariable("weatherCode", response.currentWeather.weathercode)
        execution.setVariable("weatherIsDay", response.currentWeather.isDay)
        execution.setVariable("weatherTime", response.currentWeather.time)
        execution.setVariable("weatherLatitude", response.latitude)
        execution.setVariable("weatherLongitude", response.longitude)

        logger.info { "Weather data stored: temperature=${response.currentWeather.temperature}, windspeed=${response.currentWeather.windspeed}" }
    }

    data class GetWeatherProperties(
        val latitude: String,
        val longitude: String
    )

    companion object {
        private val logger = KotlinLogging.logger {}
    }
}
