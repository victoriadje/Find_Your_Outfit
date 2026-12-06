package com.outfitgen.entity;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/**
 * A simple entity representing an outfit.
 * Outfits are a list of clothing items.
 */
public class Outfit {

    private final String id;
    private final List<ClothingItems> items;

    public Outfit(String id, List<ClothingItems> items) {
        this.id = id;
        this.items = items;
    }

    public String getId() {
        return id;
    }

    public List<ClothingItems> getItems() {
        return items;
    }

    //Gets the cost of the whole outfit.
    public double getTotalCost() {
        BigDecimal total = BigDecimal.ZERO;

        for (ClothingItems item : items) {
            total = total.add(BigDecimal.valueOf(item.getPrice()));
        }

        return total.setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}