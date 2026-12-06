package com.outfitgen.use_case.recommend_fit.strategy;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Outfit;
import com.outfitgen.entity.WeatherData;

import java.util.ArrayList;
import java.util.List;

public class FitGenerationUtils {
    static boolean isWithinBudget(Outfit outfit, Double budget) {
        return budget == null || outfit.getTotalCost() <= budget;
    }

    static boolean requiresOutwear(WeatherData weather) {
        return weather.isCold() || weather.isRaining() || weather.isSnowing() || weather.isWindy();
    }

    static List<ClothingItems> getItemsByType(List<ClothingItems> items, String type) {

        List<ClothingItems> matchingItems = new ArrayList<>();

        for (ClothingItems item : items) {
            if (item.getType().equalsIgnoreCase(type)) {
                matchingItems.add(item);
            }
        }

        return matchingItems;
    }

    static List<String> getRequiredTypes(WeatherData weather) {
        List<String> requiredTypes = new ArrayList<>(List.of("Top", "Bottom", "Shoes"));

        if (requiresOutwear(weather)) {
            requiredTypes.add("Outerwear");
        }

        return requiredTypes;
    }

}
