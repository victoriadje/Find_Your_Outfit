package com.outfitgen.use_case.browse_folders;

import java.util.List;

public class OutfitSummaryOutputData {
    private final List<String> itemNames;
    private final List<Double> itemPrices;
    private final double totalCost;

    public OutfitSummaryOutputData(List<String> itemNames, List<Double> itemPrices, double totalCost) {
        this.itemNames = itemNames;
        this.itemPrices = itemPrices;
        this.totalCost = totalCost;
    }

    public List<String> getItemNames() {
        return itemNames;
    }

    public List<Double> getItemPrices() {
        return itemPrices;
    }

    public double getTotalCost() {
        return totalCost;
    }
}