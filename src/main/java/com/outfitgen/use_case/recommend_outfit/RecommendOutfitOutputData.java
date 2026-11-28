package com.outfitgen.use_case.recommend_outfit;

import com.outfitgen.entity.Outfit;
import com.outfitgen.entity.WeatherData;

import java.util.List;

/**
 * Output Data for the Recommend Outfit Use Case.
 */

public class RecommendOutfitOutputData {

    private final List<Outfit> recommendedOutfit;
//    private final String location;
//    private final double temperature;
//
    private final WeatherData weatherData;

    public RecommendOutfitOutputData(List<Outfit> recommendedOutfit, WeatherData weatherData) {
        this.recommendedOutfit = recommendedOutfit;
        this.weatherData = weatherData;
    }

    public List<Outfit> getOutfit() {
        return recommendedOutfit;
    }

    public WeatherData getWeatherData() {
        return weatherData;
    }

    public double getTemperature() {
        return weatherData.getTemperature();
    }
}
