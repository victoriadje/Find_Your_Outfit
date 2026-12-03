package com.outfitgen.use_case.save_outfit;

/**
 * Output data for save outfit use case.
 */
public class SaveOutfitOutputData {
    private final String outfitName;
    private final double outfitTotal;

    public SaveOutfitOutputData(String outfitName, double outfitTotal) {
        this.outfitName = outfitName;
        this.outfitTotal = outfitTotal;
    }

    public String getOutfitName() {
        return outfitName;
    }

    public double getTotalCost() {
        return outfitTotal;
    }
}
