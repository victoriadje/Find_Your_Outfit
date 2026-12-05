package com.outfitgen.use_case.browse_inventory;

/**
 * If filter is null or empty it's open to all options.
 */
public class BrowseInventoryInputData {
    private final String type;
    private final String style;
    private final Double maxPrice;

    /**
     * Stores the user's filter choice.
     *
     * @param type clothing type (ex "top", "bottom", etc) or null if there are no restrictions
     * @param style style of clothing or null for no decided style
     * @param max highest price user is willing to pay for the item
     *            choice or null if there is no limit
     */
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