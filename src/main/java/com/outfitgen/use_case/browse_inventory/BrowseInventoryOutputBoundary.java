package com.outfitgen.use_case.browse_inventory;

/**
 * Output boundary for the browse use case.
 */
public interface BrowseInventoryOutputBoundary {
    /**
     * Successful view of the Browse Inventory Use Case.
     *
     * @param output the items from inventroy that match the filter
     */
    void prepareSuccessView(BrowseInventoryOutputData output);

    /**
     * Failed view of the Browse Inventory Use Case.
     *
     * @param errorMessage which explains the reason for failure
     */
    void prepareFailView(String errorMessage);

    }



