package com.outfitgen.use_case.recommend_outfit;

import java.util.List;

/**
 * Output Data for the Recommend Outfit Use Case.
 */

public class RecommendOutfitOutputData {

    private final List<ClothingItemDataTransferObject> items;
    private final double totalCost;
    private final String location;
    private final double temperature;
    private final double apparentTemperature;
    private final String weatherCondition;
    public RecommendOutfitOutputData(List<ClothingItemDataTransferObject> items,
                                     double totalCost,
                                     String location,
                                     double temperature,
                                     double apparentTemperature,
                                     String weatherCondition) {
        this.items = items;
        this.totalCost = totalCost;
        this.location = location;
        this.temperature = temperature;
        this.apparentTemperature = apparentTemperature;
        this.weatherCondition = weatherCondition;
    }

    public List<ClothingItemDataTransferObject> getClothingItems() {
        return items;
    }

    public double getTotalCost() {
        return totalCost;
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
}
