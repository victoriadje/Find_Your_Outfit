package com.outfitgen.use_case.save_outfit;

import com.outfitgen.entity.ClothingItems;

import java.util.List;

/**
 * Input data for saving outfit use case.
 */
public class SaveOutfitInputData {
    private final String username;
    private final String outfitName;
    private final List<ClothingItems> items;

    public SaveOutfitInputData(String username, String outfitName, List<ClothingItems> items) {
        this.username = username;
        this.outfitName = outfitName;
        this.items = items;
    }

    public String getUsername(){
        return username;
    }

    public String getOutfitName() {
        return outfitName;
    }

    public List<ClothingItems> getItems() {
        return items;
    }
}
