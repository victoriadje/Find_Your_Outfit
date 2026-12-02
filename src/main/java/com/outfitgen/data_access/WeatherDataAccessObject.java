package com.outfitgen.data_access;

import com.outfitgen.entity.WeatherData;
import com.outfitgen.use_case.recommend_outfit.WeatherDataAccessInterface;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public class WeatherDataAccessObject implements WeatherDataAccessInterface {

    private static final String GEOCODING_URL = "https://geocoding-api.open-meteo.com/v1/search";
    private static final String WEATHER_URL = "https://api.open-meteo.com/v1/forecast";
    private final HttpClient client;

    public WeatherDataAccessObject() {
        this.client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(30))
                .build();
    }

    @Override
    public WeatherData getWeather(String location) {

        if (location == null || location.isEmpty()) {
            throw new IllegalArgumentException("Location cannot be null or empty");
        }

        String encodedLocation = URLEncoder.encode(location.trim(), StandardCharsets.UTF_8);

        String geocodingUrl = GEOCODING_URL
                + "?name=" + encodedLocation
                + "&count=1"
                + "&language=en"
                + "&format=json";

        JSONObject geocodingResponse = fetchJson(geocodingUrl);
        JSONArray results = geocodingResponse.optJSONArray("results");

        if (results == null || results.isEmpty()) {
            throw new IllegalArgumentException("Location not found: " + location);
        }

        JSONObject city = results.getJSONObject(0);
        double latitude = city.getDouble("latitude");
        double longitude = city.getDouble("longitude");
        String cityName = city.getString("name");
        String weatherUrl = WEATHER_URL
                + "?latitude=" + latitude
                + "&longitude=" + longitude
                + "&current=temperature_2m,"
                + "apparent_temperature,"
                + "rain,"
                + "snowfall,"
                + "wind_speed_10m,"
                + "weather_code"
                + "&temperature_unit=celsius"
                + "&wind_speed_unit=kmh";

        JSONObject weatherResponse = fetchJson(weatherUrl);
        JSONObject currentWeather = weatherResponse.optJSONObject("current");

        int weatherCode = currentWeather.getInt("weather_code");
        String weatherDescription = getWeatherDescription(weatherCode);


        return new WeatherData(cityName,
                currentWeather.getDouble("temperature_2m"),
                currentWeather.getDouble("apparent_temperature"),
                currentWeather.getDouble("rain"),
                currentWeather.getDouble("snowfall"),
                currentWeather.getDouble("wind_speed_10m"),
                weatherDescription);
    }
    /**
     * Converts a WMO weather code into a readable description.
     */
    private String getWeatherDescription(int weatherCode) {

        switch (weatherCode) {

            case 0:
                return "Clear sky";

            case 1:
                return "Mainly clear";

            case 2:
                return "Partly cloudy";

            case 3:
                return "Overcast";

            case 45:
            case 48:
                return "Foggy";

            case 51:
            case 53:
            case 55:
                return "Drizzle";

            case 56:
            case 57:
                return "Freezing drizzle";

            case 61:
                return "Light rain";

            case 63:
                return "Moderate rain";

            case 65:
                return "Heavy rain";

            case 66:
            case 67:
                return "Freezing rain";

            case 71:
                return "Light snowfall";

            case 73:
                return "Moderate snowfall";

            case 75:
                return "Heavy snowfall";

            case 77:
                return "Snow grains";

            case 80:
            case 81:
            case 82:
                return "Rain showers";

            case 85:
            case 86:
                return "Snow showers";

            case 95:
                return "Thunderstorm";

            case 96:
            case 99:
                return "Thunderstorm with hail";

            default:
                return "Unknown Weather Condition";
        }
    }

    /**
     * Sends an HTTP GET request and returns the JSON response.
     */
    private JSONObject fetchJson(String url) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(10))
                .GET()
                .build();
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                throw new IllegalStateException("Failed : API returned status : " + response.statusCode());
            }
            return new JSONObject(response.body());
        } catch (IOException e) {
            throw new IllegalStateException("Unable to retrieve weather information", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Weather request interrupted", e);
        }
    }
}