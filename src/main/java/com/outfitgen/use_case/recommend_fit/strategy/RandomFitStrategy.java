package com.outfitgen.use_case.recommend_fit.strategy;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Outfit;
import com.outfitgen.entity.WeatherData;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public class RandomFitStrategy implements FitGenerationStrategy{

    private final Random random;

    public RandomFitStrategy(Random random) {
        this.random = random;
    }
    @Override
    public Outfit generate(List<ClothingItems> items, WeatherData weather, Double budget) {

        List<List<ClothingItems>> categories =  new ArrayList<>();
        for (String type : FitGenerationUtils.getRequiredTypes(weather)) {

            List<ClothingItems> matchingItems = FitGenerationUtils.getItemsByType(items, type);

            if (matchingItems.isEmpty()) {
                return null;
            }

            categories.add(matchingItems);
        }

        List<Outfit> validOutfits = new ArrayList<>();

        generateCombinations(categories, 0, new ArrayList<>(), budget, validOutfits);

        if (validOutfits.isEmpty()) {
            return null;
        }

        return validOutfits.get(random.nextInt(validOutfits.size()));
    }
    private void generateCombinations(List<List<ClothingItems>> categories, int index,
                                      List<ClothingItems> selectedItems, Double budget,
                                      List<Outfit> validOutfits) {
        if (index == categories.size()) {
            Outfit outfit = new Outfit(UUID.randomUUID().toString(),new ArrayList<>(selectedItems));
            if (FitGenerationUtils.isWithinBudget(outfit, budget)) {
                validOutfits.add(outfit);
            }
            return;
        }
        for (ClothingItems item : categories.get(index)) {
            selectedItems.add(item);
            generateCombinations(
                    categories,
                    index + 1,
                    selectedItems,
                    budget,
                    validOutfits
            );

            selectedItems.remove(selectedItems.size() - 1);
        }
    }

}


