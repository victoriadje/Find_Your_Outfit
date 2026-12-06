package com.outfitgen.use_case.recommend_fit.strategy;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Outfit;
import com.outfitgen.entity.WeatherData;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

public class CheapestFitStrategy implements FitGenerationStrategy{

    @Override
    public Outfit generate(List<ClothingItems> items, WeatherData weather, Double budget) {

        List<ClothingItems> selectedItems = new ArrayList<>();

        for (String type : FitGenerationUtils.getRequiredTypes(weather)) {

            ClothingItems cheapestItem = items.stream()
                    .filter(item ->
                            item.getType().equalsIgnoreCase(type))
                    .min(Comparator.comparingDouble(
                            ClothingItems::getPrice))
                    .orElse(null);
            if (cheapestItem == null) {
                return null;
            }
            selectedItems.add(cheapestItem);
        }

        Outfit outfit = new Outfit(UUID.randomUUID().toString(),selectedItems);

        if (!FitGenerationUtils.isWithinBudget(outfit, budget)) {
            return null;
        }
        return outfit;
    }
}

