package com.outfitgen.use_case.browse_inventory;

import com.outfitgen.entity.ClothingItems;

/**
 * Looks up clothing items. It does not belong to any one use case, so anything that only needs to find an
 * item (a data access object or a use case) can depend on this instead of on another use case's interface.
 */
public interface ClothingLookupInterface {

    /**
     * Finds a clothing item using its id.
     * @param id the id of the item
     * @return the clothing item, or null if there is no item with that id
     */
    ClothingItems getItemById(String id);
}