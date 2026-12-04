package com.outfitgen.entity;

public class WeatherData {
    private final String location;
    private final double temperature;
    private final double apparentTemperature;
    private final String weatherCondition;
    private final double windSpeed;
    private final double rain;
    private final double snowfall;

    public WeatherData(String location, double temperature, double apparentTemperature, double rain, double snowfall, double windSpeed, String weatherCondition) {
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

    public boolean isRaining() {
        return rain > 0;
    }

    public boolean isSnowing() {
        return snowfall > 0;
    }

    public  boolean isWindy() {
        return windSpeed >= 30;
    }

    public boolean isCold() {
        return apparentTemperature <= 5;
    }

    public boolean isHot() {
        return apparentTemperature >= 30;
    }
}
