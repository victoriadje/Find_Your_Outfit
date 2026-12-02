package com.outfitgen.use_case.save_outfit;

import java.util.List;

/**
 * Input data for saving outfit use case.
 */
public class SaveOutfitInputData {
    private final String username;
    private final String outfitName;
    private final List<String> itemIds;

    public SaveOutfitInputData(String username, String outfitName, List<String> itemIds) {
        this.username = username;
        this.outfitName = outfitName;
        this.itemIds = itemIds;
    }

    public String getUsername(){
        return username;
    }

    public String getOutfitName() {
        return outfitName;
    }

    public List<String> getItemIds() {
        return itemIds;
    }
}
