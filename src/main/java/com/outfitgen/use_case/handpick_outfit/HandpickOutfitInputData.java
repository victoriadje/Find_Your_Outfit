package com.outfitgen.use_case.handpick_outfit;

import java.util.List;

public class HandpickOutfitInputData {
    private final List<String> currentItemIds;
    private final String itemId;

    /**
     * @param currentItemIds ids of the items the user has already picked
     * @param itemId the id of the item to add or remove
     */
    public HandpickOutfitInputData(List<String> currentItemIds, String itemId) {
        this.currentItemIds = currentItemIds;
        this.itemId = itemId;
    }

    public List<String> getCurrentItemIds() {
        return currentItemIds;
    }

    public String getItemId() {
        return itemId;
    }
}