package com.outfitgen.data_access;

import com.outfitgen.entity.WeatherData;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class WeatherDataAccessObjectTest {

    private WeatherDataAccessObject weatherDAO;

    @BeforeEach
    void setup() {
        weatherDAO = new WeatherDataAccessObject();
    }

    @Test
    void successTest() {

        WeatherData weather = weatherDAO.getWeather("Toronto");

        assertNotNull(weather);
        assertEquals("Toronto", weather.getLocation());

        assertTrue(Double.isFinite(weather.getTemperature()));
        assertTrue(Double.isFinite(weather.getApparentTemperature()));

        assertTrue(Double.isFinite(weather.getWindSpeed()));
        assertTrue(Double.isFinite(weather.getRain()));
        assertTrue(Double.isFinite(weather.getSnowfall()));

        assertTrue(weather.getWindSpeed() >= 0);
        assertTrue(weather.getRain() >= 0);
        assertTrue(weather.getSnowfall() >= 0);

//        assertTrue(weather.getWeatherCode() >= 0);
//        assertTrue(weather.getWeatherCode() <= 99);
    }

    @Test
    void invalidLocationTest() {

        assertThrows(
                IllegalArgumentException.class,
                () -> weatherDAO.getWeather("InvalidLocationXYZ123")
        );
    }

    @Test
    void emptyLocationTest() {

        assertThrows(
                IllegalArgumentException.class,
                () -> weatherDAO.getWeather("")
        );
    }

    @Test
    void blankLocationTest() {

        assertThrows(
                IllegalArgumentException.class,
                () -> weatherDAO.getWeather("   ")
        );
    }

    @Test
    void nullLocationTest() {

        assertThrows(
                IllegalArgumentException.class,
                () -> weatherDAO.getWeather(null)
        );
    }

    @Test
    void locationWithSpacesTest() {

        WeatherData weather = weatherDAO.getWeather("Sao Paulo");

        assertNotNull(weather);
        assertTrue(Double.isFinite(weather.getTemperature()));
        assertTrue(Double.isFinite(weather.getApparentTemperature()));
    }
}