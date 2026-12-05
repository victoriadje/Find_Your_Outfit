package com.outfitgen.use_case.handpick_outfit;

import java.util.List;

public class HandpickOutfitOutputData {
    private final List<HandpickOutfitItemOutputData> items;
    private final String changedItemName;
    private final boolean added;

    /**
     * @param items every item in the outfit after the change
     * @param changedItemName the name of the item that was added or removed
     * @param added true if the item was added, false if it was removed
     */
    public HandpickOutfitOutputData(List<HandpickOutfitItemOutputData> items, String changedItemName, boolean added) {
        this.items = items;
        this.changedItemName = changedItemName;
        this.added = added;
    }

    public List<HandpickOutfitItemOutputData> getItems() { return items; }

    public String getChangedItemName() { return changedItemName; }

    public boolean wasAdded() { return added; }
}