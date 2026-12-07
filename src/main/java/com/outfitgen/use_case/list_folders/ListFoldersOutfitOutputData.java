package com.outfitgen.use_case.list_folders;

import java.util.List;

/**
 * One outfit in a folder: the name and price of each item, and the outfit's total cost.
 */
public class ListFoldersOutfitOutputData {
    private final List<String> itemNames;
    private final List<Double> itemPrices;
    private final double totalCost;

    public ListFoldersOutfitOutputData(List<String> itemNames, List<Double> itemPrices, double totalCost) {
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