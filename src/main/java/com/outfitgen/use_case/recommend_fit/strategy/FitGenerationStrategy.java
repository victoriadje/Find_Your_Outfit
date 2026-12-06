package com.outfitgen.use_case.recommend_fit.strategy;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Outfit;
import com.outfitgen.entity.WeatherData;

import java.util.List;

public interface FitGenerationStrategy {
    Outfit generate(List<ClothingItems> items, WeatherData weatherData, Double budget);
}
