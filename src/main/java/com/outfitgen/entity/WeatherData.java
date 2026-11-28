package com.outfitgen.entity;

public class WeatherData {
    private final String location;
    private final double temperature;
    private final double apparentTemperature;
    private final String weatherCondition;
    private final double windSpeed;
    private final double rain;
    private final double snowfall;

    public WeatherData(String location, double temperature, double apparentTemperature, String weatherCondition, double windSpeed, double rain, double snowfall) {
        this.location = location;
        this.temperature = temperature;
        this.apparentTemperature = apparentTemperature;
        this.weatherCondition = weatherCondition;
        this.windSpeed = windSpeed;
        this.rain = rain;
        this.snowfall = snowfall;
    }
    public String getLocation() {
        return location;
    }

    public double getTemperature() {
        return temperature;
    }

    public double getApparentTemperature() {
        return apparentTemperature;
    }

    public String getWeatherCondition() {
        return weatherCondition;
    }

    public double getWindSpeed() {
        return windSpeed;
    }

    public double getRain() {
        return rain;
    }

    public double getSnowfall() {
        return snowfall;
    }
}
