package com.outfitgen.interface_adapter.browse_inventory;

import com.outfitgen.use_case.browse_inventory.BrowseInventoryInputBoundary;
import com.outfitgen.use_case.browse_inventory.BrowseInventoryInputData;

/**
 * 
 */
public class BrowseInventoryController {
    private final BrowseInventoryInputBoundary interactor;

    public BrowseInventoryController(BrowseInventoryInputBoundary interactor) {
        this.interactor = interactor;
    }

    public void execute(String type, String style, double maxPrice) {
        BrowseInventoryInputData inputData = new BrowseInventoryInputData(type, style, maxPrice);
        interactor. execute(inputData);
    }
}
