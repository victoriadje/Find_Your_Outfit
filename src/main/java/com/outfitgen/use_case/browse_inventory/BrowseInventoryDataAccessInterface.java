package com.outfitgen.use_case.browse_inventory;

import com.outfitgen.entity.ClothingItems;
import java.util.List;

/**
 * Data Access Object for the Browse Inventory use case.
 */
public interface BrowseInventoryDataAccessInterface {

    /**
     * return all the clothing items in the inventory
     * @return clothing items
     */
    List<ClothingItems> getAllItems();

}