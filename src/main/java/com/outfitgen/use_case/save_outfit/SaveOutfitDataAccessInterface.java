package com.outfitgen.use_case.save_outfit;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Outfit;

/**
 * Data Access Object interface for the Save Outfit use case.
 */
public interface SaveOutfitDataAccessInterface {
    boolean existsByName(String username, String outfitName);
    void save(String username, String outfitName, Outfit fit);
    ClothingItems getItemById(String id);
}


