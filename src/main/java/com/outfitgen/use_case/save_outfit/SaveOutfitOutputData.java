package com.outfitgen.use_case.save_outfit;

import com.outfitgen.entity.Outfit;

/**
 * Output data for save outfit use case.
 */
public class SaveOutfitOutputData {
    private final String outfitName;
    private final Outfit outfit;

    public SaveOutfitOutputData(String outfitName, Outfit outfit) {
        this.outfitName = outfitName;
        this.outfit = outfit;
    }

    public String getOutfitName() {
        return outfitName;
    }

    public Outfit getOutfit() {
        return outfit;
    }
}
