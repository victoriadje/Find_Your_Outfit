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
                .connectTimeout(Duration.ofSeconds(10))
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
                + "weather_code,"
                + "wind_speed_10m,"
                + "rain,"
                + "snowfall"
                + "&timezone=auto";

        JSONObject weatherResponse = fetchJson(weatherUrl);
        JSONObject currentWeather = weatherResponse.optJSONObject("current");
        double temperature = currentWeather.getDouble("temperature_2m");
        double apparentTemperature = currentWeather.getDouble("apparent_temperature");
        int weatherCode = currentWeather.getInt("weather_code");
        double windSpeed = currentWeather.getDouble("wind_speed_10m");
        double rain = currentWeather.getDouble("rain");
        double snowfall = currentWeather.getDouble("snowfall");
        String weatherDescription = getWeatherDescription(weatherCode);

        return new WeatherData(cityName, temperature,  apparentTemperature, weatherDescription, windSpeed, rain, snowfall);
    }
    /**
     * Converts a WMO weather code into a readable description.
     */
    private String getWeatherDescription(int weatherCode) {
        switch (weatherCode) {
            case 0:
                return "Sunny";
            case 1:
              return "Mainly Clear";
               //TODO: complete this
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