package com.outfitgen.use_case.browse_inventory;

import com.outfitgen.entity.ClothingItems;
import java.util.List;

/**
 * Output data for Browse use case
 */
public class BrowseInventoryOutputData {
    private final List <ClothingItems> items;

    public BrowseInventoryOutputData(List<ClothingItems> items) {
        this.items = items;
    }

    public List<ClothingItems> getItems() {
        return items;
    }
}