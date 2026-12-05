package com.outfitgen.use_case.browse_inventory;

import java.util.List;

/**
 * Output data for Browse use case.
 */
public class BrowseInventoryOutputData {
    private final List<BrowseInventoryItemOutputData> items;

    /**
     * Stores the items that match the user's filter choices.
     *
     * @param items that match the filter
     */
    public BrowseInventoryOutputData(List<BrowseInventoryItemOutputData> items) {
        this.items = items;
    }

    public List<BrowseInventoryItemOutputData> getItems() {
        return items;
    }
}