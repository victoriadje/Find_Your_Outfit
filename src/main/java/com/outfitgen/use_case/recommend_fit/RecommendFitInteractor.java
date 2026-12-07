package com.outfitgen.use_case.recommend_fit;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Outfit;
import com.outfitgen.entity.WeatherData;
import com.outfitgen.use_case.recommend_fit.strategy.FitGenerationStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
* The Recommend Outfit Interactor
 */
public class RecommendFitInteractor implements RecommendFitInputBoundary {

    private final RecommendFitDataAccessInterface clothingDataAccessObject;
    private final WeatherDataAccessInterface weatherDataAccessObject;
    private final RecommendFitOutputBoundary presenter;
    private final Map<RecommendationType, FitGenerationStrategy> outfitStrategy;

    public RecommendFitInteractor(RecommendFitDataAccessInterface clothingDataAccessObject,
                                  WeatherDataAccessInterface weatherDataAccessObject,
                                  RecommendFitOutputBoundary presenter,

                                  Map<RecommendationType, FitGenerationStrategy> outfitStrategy) {

        this.clothingDataAccessObject = clothingDataAccessObject;
        this.weatherDataAccessObject = weatherDataAccessObject;
        this.presenter = presenter;
        this.outfitStrategy = Map.copyOf(outfitStrategy);
    }

    @Override
    public void execute(RecommendFitInputData inputData) {

        Double budget = inputData.getBudget();

        if (budget != null
                && (!Double.isFinite(budget) || budget < 0)) {

            presenter.prepareFailView(
                    "Budget cannot be negative"
            );
            return;
        }
        if (inputData.getLocation() == null
                || inputData.getLocation().isBlank()) {

            presenter.prepareFailView("Please enter a location");
            return;
        }
        WeatherData weather;

        try {
            weather = weatherDataAccessObject.getWeather(inputData.getLocation());
        } catch (RuntimeException e) {
            presenter.prepareFailView("Unable to fetch weather data");
            return;
        }

        List<ClothingItems> filteredItems = new ArrayList<>();
        try {
            for (ClothingItems item : clothingDataAccessObject.getAllItems()) {
                if (matchesGender(item, inputData.getGender())
                        && matchesStyle(item, inputData.getStyle())
                        && matchesPalette(item, inputData.getColorPalette())
                        && matchesWeather(item, weather)) {

                    filteredItems.add(item);
                }
            }
        } catch (IllegalStateException e) {
            presenter.prepareFailView(e.getMessage());
            return;
        }

        FitGenerationStrategy strategy = outfitStrategy.get(inputData.getRecommendationType());

        if (strategy == null) {
            presenter.prepareFailView("Invalid recommendation strategy");
            return;
        }

        Outfit outfit = strategy.generate(filteredItems, weather, inputData.getBudget());
        if (outfit == null) {
            presenter.prepareFailView("No outfits match your preferences");
        } else {
            presenter.prepareSuccessView(createOutputData(outfit, weather));
        }
    }

    private boolean isUnspecified(String preference) {
        return preference == null || preference.isBlank() || preference.equals("N/A") || preference.equals("Any");
    }

    private boolean matchesStyle(ClothingItems item, String style) {
        return isUnspecified(style) || item.getStyle().equalsIgnoreCase(style);
    }

    private boolean matchesGender(ClothingItems item, String gender) {
        return isUnspecified(gender)
            || item.getGender().equalsIgnoreCase(gender)
            || item.getGender().equalsIgnoreCase("Unisex");
    }

    private boolean matchesPalette(ClothingItems item, String palette) {
        return isUnspecified(palette) || item.getColorPalettes()
                .stream()
                .anyMatch(p -> p.equalsIgnoreCase(palette));
    }

    private boolean matchesWeather(ClothingItems item, WeatherData weather) {
        if (!item.isAppropriateForTemp(weather.getApparentTemperature())) {
            return false;
        }

        boolean outerwear = item.getType().equalsIgnoreCase("Outerwear");
        boolean shoes = item.getType().equalsIgnoreCase("Shoes");

        if (weather.isRaining() && (outerwear || shoes) && !item.isWaterproof()) {
            return false;
        }

        if (weather.isSnowing() && (outerwear || shoes) && !item.isSnowSuitable()) {
            return false;
        }
        if (weather.isWindy() && outerwear && !item.isWindproof()) {

            return false;
        }

        return !weather.isHot() || !item.getType().equalsIgnoreCase("Top") || item.isBreathable();

    }

    private RecommendFitOutputData createOutputData(Outfit outfit, WeatherData weather) {
        List<RecommendFitItemOutputData> outputItems = new ArrayList<>();

        for (ClothingItems item : outfit.getItems()) {
            outputItems.add(new RecommendFitItemOutputData(
                    item.getId(),
                    item.getName(),
                    item.getType(),
                    item.getColor(),
                    item.getPrice(),
                    item.getStoreName(),
                    item.getItemLink(),
                    item.getImageLink()
            ));
        }
        return new RecommendFitOutputData(outputItems,
                outfit.getTotalCost(),
                weather.getLocation(),
                weather.getTemperature(),
                weather.getApparentTemperature(),
                weather.getWeatherCondition());
    }
}
