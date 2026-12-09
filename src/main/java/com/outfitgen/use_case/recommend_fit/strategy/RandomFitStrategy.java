package com.outfitgen.use_case.recommend_fit.strategy;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Outfit;
import com.outfitgen.entity.WeatherData;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public class RandomFitStrategy implements FitGenerationStrategy {

  private final Random random;

  public RandomFitStrategy(Random random) {
    this.random = random;
  }

  @Override
  public Outfit generate(List<ClothingItems> items, WeatherData weather, Double budget) {

    List<List<ClothingItems>> categories = new ArrayList<>();
    for (String type : FitGenerationUtils.getRequiredTypes(weather)) {

      List<ClothingItems> matchingItems = FitGenerationUtils.getItemsByType(items, type);

      if (matchingItems.isEmpty()) {
        return null;
      }

      Collections.shuffle(matchingItems, random);
      categories.add(matchingItems);
    }
    return findOutfit(
        categories,
        0,
        new ArrayList<>(),
        0.0,
        budget
    );
  }
  private Outfit findOutfit(
      List<List<ClothingItems>> categories,
      int index,
      List<ClothingItems> selectedItems,
      double currentCost,
      Double budget) {

    if (index == categories.size()) {
      Outfit outfit = new Outfit(
          UUID.randomUUID().toString(),
          new ArrayList<>(selectedItems));

      return FitGenerationUtils.isWithinBudget(outfit, budget)
          ? outfit : null;
    }

    for (ClothingItems item : categories.get(index)) {
      double newCost = currentCost + item.getPrice();

      if (budget != null && newCost > budget) {
        continue;
      }

      selectedItems.add(item);

      Outfit result = findOutfit(categories, index + 1, selectedItems, newCost, budget);

      selectedItems.remove(selectedItems.size() - 1);

      if (result != null) {
        return result;
      }
    }
    return null;
  }
}
