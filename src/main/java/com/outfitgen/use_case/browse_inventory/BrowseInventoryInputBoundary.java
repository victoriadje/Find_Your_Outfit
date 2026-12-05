package com.outfitgen.use_case.browse_inventory;

/**
 * Input boundary for the Browse Inventory use case.
 */
public interface BrowseInventoryInputBoundary {
    /**
     * Runs Browse Inventory with user's picked filters on items.
     *
     * @param input type, style, and price the user picked
     */
    void execute(BrowseInventoryInputData input);
}