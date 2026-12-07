package com.outfitgen.use_case.recommend_fit;

/**
 * The Input Data for the Recommend Outfit Use Case.
 */

public class RecommendFitInputData {

    private final String preferredStyle;
    private final Double budget;
    private final String location;
    private final String gender;
    private final String colorPalette;
    private final RecommendationType recommendationType;

    public RecommendFitInputData(String preferredStyle, Double budget, String location,
                                 String gender, String colorPalette, RecommendationType recommendationType) {
        this.preferredStyle = preferredStyle;
        this.budget = budget;
        this.location = location;
        this.gender = gender;
        this.colorPalette = colorPalette;
        this.recommendationType = recommendationType;
    }
    //to preserve compatibility with current tests and callers
    public RecommendFitInputData(String preferredStyle, Double budget, String location,
                                 String gender, String colorPalette) {
        this(preferredStyle, budget, location, gender, colorPalette, RecommendationType.RANDOM);
    }


    public String getStyle() {
        return preferredStyle;
    }

    public Double getBudget() {
        return budget;
    }

    public String getLocation() {
        return location;
    }

    public String getGender() { return gender; }

    public String getColorPalette() { return colorPalette; }

    public RecommendationType getRecommendationType() { return recommendationType; }
}
