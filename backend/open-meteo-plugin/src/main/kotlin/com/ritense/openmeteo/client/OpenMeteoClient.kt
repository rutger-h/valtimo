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

package com.ritense.openmeteo.client

import io.github.oshai.kotlinlogging.KotlinLogging
import org.springframework.web.client.RestClient

class OpenMeteoClient(
    private val restClient: RestClient
) {
    fun getCurrentWeather(latitude: Double, longitude: Double): OpenMeteoResponse {
        logger.debug { "Fetching current weather for latitude=$latitude, longitude=$longitude" }

        return restClient.get()
            .uri("/v1/forecast?latitude={lat}&longitude={lon}&current_weather=true", latitude, longitude)
            .retrieve()
            .body(OpenMeteoResponse::class.java)
            ?: throw RuntimeException("Failed to fetch weather data from Open-Meteo API")
    }

    companion object {
        private val logger = KotlinLogging.logger {}
    }
}
