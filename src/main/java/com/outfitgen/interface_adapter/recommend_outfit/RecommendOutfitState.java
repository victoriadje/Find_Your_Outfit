package com.outfitgen.interface_adapter.recommend_outfit;

import java.util.ArrayList;
import java.util.List;

public class RecommendOutfitState {

    private List<ClothingItemViewData> items = new ArrayList<>();

    private String location = "";
    private String style = "";
    private Double budget;
    private Double temperature;
    private Double apparentTemperature;
    private String weatherCondition;
    private String error = null;

    public List<ClothingItemViewData> getItems() {
        return items;
    }
    public void setItems(List<ClothingItemViewData> items) {
        this.items = List.copyOf(items);
    }

    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }

    public String getStyle() {
        return style;
    }
    public void setStyle(String style) {
        this.style = style;
    }

    public Double getBudget() {
        return budget;
    }
    public void setBudget(Double budget) {
        this.budget = budget;
    }

    public Double getTemperature() {
        return temperature;
    }
    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public Double getApparentTemperature() {
        return apparentTemperature;
    }
    public void setApparentTemperature(Double apparentTemperature) {
        this.apparentTemperature = apparentTemperature;
    }

    public String getWeatherCondition() {
        return weatherCondition;
    }
    public void setWeatherCondition(String weatherCondition) {
        this.weatherCondition = weatherCondition;
    }

    public String getError() {
        return error;
    }
    public void setError(String error) {
        this.error = error;
    }
}
