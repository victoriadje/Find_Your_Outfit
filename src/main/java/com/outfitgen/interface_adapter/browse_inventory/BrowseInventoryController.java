package com.outfitgen.interface_adapter.browse_inventory;

import com.outfitgen.use_case.browse_inventory.BrowseInventoryInputBoundary;
import com.outfitgen.use_case.browse_inventory.BrowseInventoryInputData;

/**
 * Takes the filters from the Browse Inventory screen and sends it to the use case.
 */
public class BrowseInventoryController {
    private final BrowseInventoryInputBoundary interactor;

    /**
     * Creates a controller with the use case it called.
     *
     * @param interactor Browse inventory use case
     */
    public BrowseInventoryController(BrowseInventoryInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Takes the user's input data and runs the search.
     *
     * @param type the type of item
     * @param style the style of the item
     * @param maxPrice the max price of the item
     */
    public void execute(String type, String style, Double maxPrice) {
        BrowseInventoryInputData inputData = new BrowseInventoryInputData(type, style, maxPrice);
        interactor.execute(inputData);
    }
}
