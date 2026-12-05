package com.outfitgen.use_case.handpick_outfit;

import com.outfitgen.entity.ClothingItems;

/**
 * Data Access Object interface for the Handpick Outfit use case.
 */
public interface HandpickOutfitDataAccessInterface {

    /**
     * Finds a clothing item in the inventory using  id.
     * @param id the id of the item
     * @return the clothing item
     */
    ClothingItems getItemById(String id);
}