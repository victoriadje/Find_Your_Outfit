package com.outfitgen.use_case.browse_inventory;

/**
 * If filter is null of empty it's open to all options.
 */
public class BrowseInventoryInputData {
    private final String type;
    private final String style;
    private final Double maxPrice;

    public BrowseInventoryInputData(String type, String style, Double max) {
        this.type = type;
        this.style = style;
        this.maxPrice = max;
    }

    public String getType() {
        return type;
    }

    public String getStyle() {
        return style;
    }

    public Double getMaxPrice() {
        return maxPrice;
    }
}