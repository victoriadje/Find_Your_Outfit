package com.outfitgen.use_case.recommend_fit;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Outfit;
import com.outfitgen.entity.WeatherData;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

/**
* The Recommend Outfit Interactor
 */
public class RecommendFitInteractor implements RecommendFitInputBoundary {

    private final RecommendFitDataAccessInterface clothingDataAccessObject;
    private final WeatherDataAccessInterface weatherDataAccessObject;
    private final RecommendFitOutputBoundary presenter;

    public RecommendFitInteractor(RecommendFitDataAccessInterface clothingDataAccessObject, WeatherDataAccessInterface weatherDataAccessObject, RecommendFitOutputBoundary presenter) {

        this.clothingDataAccessObject = clothingDataAccessObject;
        this.weatherDataAccessObject = weatherDataAccessObject;
        this.presenter = presenter;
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
            for(ClothingItems item : clothingDataAccessObject.getAllItems()) {
                if(matchesGender(item, inputData.getGender())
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

        Outfit outfit = generateOutfit(filteredItems, weather, inputData.getBudget());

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
        return isUnspecified(gender) || item.getGender().equalsIgnoreCase(gender)|| item.getGender().equalsIgnoreCase("Unisex");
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

    private Outfit generateOutfit(List<ClothingItems> items, WeatherData weather, Double budget) {

        List<ClothingItems> tops =  getItemsByType(items, "Top");
        List<ClothingItems> bottoms = getItemsByType(items, "Bottom");
        List<ClothingItems> shoes = getItemsByType(items, "Shoes");
        List<ClothingItems> outerwear = getItemsByType(items, "Outerwear");

        boolean requiresOuterwear= weather.isCold() || weather.isRaining() || weather.isSnowing() || weather.isWindy();

        List<Outfit> validOutfits = new ArrayList<>();

        for (ClothingItems top : tops) {
            for (ClothingItems bottom : bottoms) {
                for (ClothingItems shoe : shoes) {

                    if (requiresOuterwear) {

                        for (ClothingItems coat : outerwear) {
                            Outfit outfit = new Outfit(UUID.randomUUID().toString(),List.of(top, bottom, shoe, coat));

                            if (isWithinBudget(outfit, budget)) {
                                validOutfits.add(outfit);
                            }
                        }

                    } else {

                        Outfit outfit = new Outfit(UUID.randomUUID().toString(),List.of(top, bottom, shoe));

                        if (isWithinBudget(outfit, budget)) {
                            validOutfits.add(outfit);
                        }
                    }
                }
            }
        }
        if (validOutfits.isEmpty()) {
            return null;
        }

        Random random = new Random();

        return validOutfits.get(random.nextInt(validOutfits.size()));
    }

    private boolean isWithinBudget(Outfit outfit, Double budget) {
        return budget == null || outfit.getTotalCost() <= budget;
    }

    private List<ClothingItems> getItemsByType(
            List<ClothingItems> items, String type) {

        List<ClothingItems> matchingItems = new ArrayList<>();

        for (ClothingItems item : items) {
            if (item.getType().equalsIgnoreCase(type)) {
                matchingItems.add(item);
            }
        }

        return matchingItems;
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
