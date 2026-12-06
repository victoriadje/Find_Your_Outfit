package com.outfitgen.interface_adapter.recommend_fit;

import java.util.ArrayList;
import java.util.List;

/**
 * The State information representing the user's outfit choices.
 */
public class RecommendFitState {

    private List<ItemDisplayData> items = new ArrayList<>();

    private String location = "";
    private String style = "";
    private Double cost;
    private Double temperature;
    private Double apparentTemperature;
    private String weatherCondition;
    private String error = null;

    public List<ItemDisplayData> getItems() {
        return items;
    }
    public void setItems(List<ItemDisplayData> items) {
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

    public Double getTotalCost() {
        return cost;
    }
    public void setTotalCost(Double cost) {
        this.cost = cost;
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
