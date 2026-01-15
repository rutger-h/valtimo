/*
 * Copyright 2015-2025 Ritense BV, the Netherlands.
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

import {PluginSpecification} from '../../models';
import {OPEN_METEO_PLUGIN_LOGO_BASE64} from './assets';
import {OpenMeteoConfigurationComponent} from './components/open-meteo-configuration/open-meteo-configuration.component';
import {GetCurrentWeatherConfigurationComponent} from './components/get-current-weather-configuration/get-current-weather-configuration.component';

const openMeteoPluginSpecification: PluginSpecification = {
  pluginId: 'open-meteo',
  pluginConfigurationComponent: OpenMeteoConfigurationComponent,
  pluginLogoBase64: OPEN_METEO_PLUGIN_LOGO_BASE64,
  functionConfigurationComponents: {
    'get-current-weather': GetCurrentWeatherConfigurationComponent,
  },
  pluginTranslations: {
    nl: {
      title: 'Open-Meteo Weer',
      description: 'Haalt actuele weergegevens op van de Open-Meteo API',
      configurationTitle: 'Configuratienaam',
      configurationTitleTooltip:
        'Geef een naam voor deze plugin configuratie. Deze naam wordt gebruikt om de plugin te herkennen in de applicatie',
      'get-current-weather': 'Huidig weer ophalen',
      latitude: 'Breedtegraad',
      longitude: 'Lengtegraad',
      latitudeTooltip:
        'De breedtegraad van de locatie (bijv. 52.37 voor Amsterdam). Ondersteunt ook procesvariabelen zoals pv:latitude',
      longitudeTooltip:
        'De lengtegraad van de locatie (bijv. 4.89 voor Amsterdam). Ondersteunt ook procesvariabelen zoals pv:longitude',
    },
    en: {
      title: 'Open-Meteo Weather',
      description: 'Fetches current weather data from the Open-Meteo API',
      configurationTitle: 'Configuration name',
      configurationTitleTooltip:
        'Enter a name for this plugin configuration. This name will be used to identify the plugin throughout the application',
      'get-current-weather': 'Get Current Weather',
      latitude: 'Latitude',
      longitude: 'Longitude',
      latitudeTooltip:
        'The latitude of the location (e.g., 52.37 for Amsterdam). Also supports process variables like pv:latitude',
      longitudeTooltip:
        'The longitude of the location (e.g., 4.89 for Amsterdam). Also supports process variables like pv:longitude',
    },
  },
};

export {openMeteoPluginSpecification};
