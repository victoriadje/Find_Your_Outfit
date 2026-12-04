package com.outfitgen.use_case.recommend_outfit;

import com.outfitgen.entity.WeatherData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WeatherDataTest {
    private WeatherData weatherData;

    @BeforeEach
    public void setup() {

        weatherData = new WeatherData("Toronto",
                10.0,
                8.0,
                0.0, 15.0,
                2.5, "Moderate rain");
    }

    @Test
    public void testGetLocation() {
        assertEquals("Toronto", weatherData.getLocation());
    }

    @Test
    public void testGetTemperature() {
        assertEquals(10.0, weatherData.getTemperature(), 0.01);
    }

    @Test
    public void testGetApparentTemperature() {
        assertEquals(8.0, weatherData.getApparentTemperature(), 0.01);
    }

    @Test
    public void testGetWeatherCondition() {
        assertEquals("Moderate rain", weatherData.getWeatherCondition());
    }

    @Test
    public void testGetWindSpeed() {
        assertEquals(2.5, weatherData.getWindSpeed(), 0.01);
    }

    @Test
    public void testGetRain() {
        assertEquals(0.0, weatherData.getRain(), 0.01);
    }

    @Test
    public void NegativeTemperature() {
        WeatherData coldWeather = new WeatherData("Toronto", -25.9, -30, 0.0, 20.0, 0.0, "Heavy snowfall");
        assertEquals(-25.9, coldWeather.getTemperature(), 0.01);
    }

    @Test
    public void testZeroTemperature() {
        WeatherData coldWeather = new WeatherData("Toronto", 0.0, 1.0, 0.0, 20.0, 0.0, "Heavy snowfall");
        assertEquals(0.0, coldWeather.getTemperature(), 0.01);
    }

    @Test
    public void testZeroRain() {
        WeatherData coldWeather = new WeatherData("Toronto", -25.9, -30, 0.0, 20.0, 0.0, "Heavy snowfall");
        assertEquals(0.0, coldWeather.getRain(), 0.01);
    }

    @Test
    public void testZeroSnowfall() {
        WeatherData coldWeather = new WeatherData("Toronto", -25.9, -30, 0.0, 0.0, 0.0, "Heavy snowfall");
        assertEquals(0.0, coldWeather.getSnowfall(), 0.01);

    }
}
