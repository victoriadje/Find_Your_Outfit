package com.outfitgen.use_case.recommend_outfit;

/**
 * The Input Data for the Recommend Outfit Use Case.
 */

public class RecommendOutfitInputData {

    private final String preferredStyle;
    private final Double budget;
    private final String location;
    private final String gender;
    private final String colorPalette;

    public RecommendOutfitInputData( String preferredStyle, Double budget, String location, String gender, String colorPalette) {
        this.preferredStyle = preferredStyle;
        this.budget = budget;
        this.location = location;
        this.gender = gender;
        this.colorPalette = colorPalette;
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

    public String getGender() {return gender;}

    public String getColorPalette() {return colorPalette;}
}
