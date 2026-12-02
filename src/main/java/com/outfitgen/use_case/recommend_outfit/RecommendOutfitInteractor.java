package com.outfitgen.use_case.recommend_outfit;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Outfit;
import com.outfitgen.entity.WeatherData;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
* The Recommend Outfit Interactor
 */
public class RecommendOutfitInteractor implements RecommendOutfitInputBoundary {

    private final RecommendOutfitDataAccessInterface clothingDataAccessObject;
    private final WeatherDataAccessInterface weatherDataAccessObject;
    private final RecommendOutfitOutputBoundary presenter;

    public RecommendOutfitInteractor(RecommendOutfitDataAccessInterface clothingDataAccessObject, WeatherDataAccessInterface weatherDataAccessObject, RecommendOutfitOutputBoundary presenter) {

        this.clothingDataAccessObject = clothingDataAccessObject;
        this.weatherDataAccessObject = weatherDataAccessObject;
        this.presenter = presenter;
    }

    @Override
    public void execute(RecommendOutfitInputData inputData) {

        Double budget = inputData.getBudget();

        if (budget != null
                && (!Double.isFinite(budget) || budget < 0)) {

            presenter.prepareFailView(
                    "Budget must be a valid non-negative number"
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

        List<ClothingItems> filteredItems;
        try {
            filteredItems = clothingDataAccessObject.getAllItems()
                    .stream()
                    .filter(item -> matchesStyle(
                            item, inputData.getStyle()))
                    .filter(item -> matchesGender(
                            item, inputData.getGender()))
                    .filter(item -> matchesPalette(item, inputData.getColorPalette()))
                    .filter(item -> matchesWeather(item, weather))
                    .collect(Collectors.toList());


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

        List<ClothingItems> selectedItems = new ArrayList<>();

        List<String> requiredTypes = new ArrayList<>(List.of("Top", "Bottom", "Shoes"));

        if (weather.isCold() || weather.isRaining() || weather.isSnowing() || weather.isWindy()) {
            requiredTypes.add("Outerwear");
        }


        // Temporary debugging.
        System.out.println("Apparent temperature: "
                + weather.getApparentTemperature());
        System.out.println("Raining: " + weather.isRaining());
        System.out.println("Snowing: " + weather.isSnowing());
        System.out.println("Windy: " + weather.isWindy());
        System.out.println("Cold: " + weather.isCold());
        System.out.println("Required types: " + requiredTypes);

        System.out.println("Filtered items:");
        for (ClothingItems item : items) {
            System.out.println(
                    item.getName()
                            + " | " + item.getType()
                            + " | $" + item.getPrice()
            );
        }

        for (String type : requiredTypes) {

            ClothingItems selected = findCheapestItem(items, type);
            if (selected == null) {
                System.out.println("Missing clothing type: " + type);

                return null;
            }
            System.out.println("Selected: " + selected.getName());

            selectedItems.add(selected);
        }

        Outfit outfit = new Outfit(selectedItems);

        System.out.println("Total cost: " + outfit.getTotalCost());
        System.out.println("Budget: " + budget);

        if (budget != null && outfit.getTotalCost() > budget) {
            return null;
        }

        return outfit;
    }

    private ClothingItems findCheapestItem(
            List<ClothingItems> items, String type) {
        return items.stream()
                .filter(item -> item.getType()
                        .equalsIgnoreCase(type))
                .min(Comparator.comparingDouble(
                        ClothingItems::getPrice))
                .orElse(null);
    }

    private RecommendOutfitOutputData createOutputData(Outfit outfit, WeatherData weather) {
        List<ClothingItemOutputData> outputItems = new ArrayList<>();

        for (ClothingItems item : outfit.getItems()) {
            outputItems.add(new ClothingItemOutputData(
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
        return new RecommendOutfitOutputData(outputItems,
                outfit.getTotalCost(),
                weather.getLocation(),
                weather.getTemperature(),
                weather.getApparentTemperature(),
                weather.getWeatherCondition());
    }
}
