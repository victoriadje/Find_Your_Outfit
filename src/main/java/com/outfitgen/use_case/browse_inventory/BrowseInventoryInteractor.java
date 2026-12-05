package com.outfitgen.use_case.browse_inventory;

import com.outfitgen.entity.ClothingItems;
import java.util.ArrayList;
import java.util.List;

/**
 * Keep the inventory that match the user's filters.
 */
public class BrowseInventoryInteractor implements BrowseInventoryInputBoundary {
    private final BrowseInventoryDataAccessInterface inventory;
    private final BrowseInventoryOutputBoundary presenter;

    /**
     * Create interactor with inventory for user to
     * be able to search while the presenter can display the results.
     *
     * @param inventory where the clothes come from
     * @param presenter where the clothes that match the user's filter are sent
     *                 or an error if nothing matches
     */
    public BrowseInventoryInteractor(BrowseInventoryDataAccessInterface inventory,
                                     BrowseInventoryOutputBoundary presenter) {
        this.inventory = inventory;
        this.presenter = presenter;
    }

    // Helper function: true if user left the box empty in selection
    private boolean isEmpty(String criteria) {
        return criteria == null || criteria.isBlank();
    }

    @Override
    public void execute(BrowseInventoryInputData input) {
        final Double maxPrice = input.getMaxPrice();

        // User put in a negative value
        if (maxPrice != null && maxPrice < 0) {
            presenter.prepareFailView("Max price cannot be negative!");
            return;
        }

        // Checks to see if user picked type, style, price
        // and adds item to the list if all 3 criteria's are fulfilled
        List<BrowseInventoryItemOutputData> result = new ArrayList<>();
        for (ClothingItems item : inventory.getAllItems()) {
            boolean type;
            boolean style;
            boolean price;
            if (isEmpty(input.getType())) {
                type = true;
            } else {
                type = item.getType().equalsIgnoreCase(input.getType());
            }
            if (isEmpty(input.getStyle())) {
                style = true;
            } else {
                style = item.getStyle().equalsIgnoreCase(input.getStyle());
            }
            if (maxPrice == null) {
                price = true;
            } else {
                price = item.getPrice() <= maxPrice;
            }

            if (type && style && price) {
                result.add(new BrowseInventoryItemOutputData(item.getId(), item.getName(), item.getType(),
                        item.getStyle(), item.getColor(), item.getPrice(), item.getStoreName(),
                        item.getItemLink(), item.getImageLink()));
            }
        }

        // User either has no choices since criteria did not match or screen shows choices
        if (result.isEmpty()) {
            presenter.prepareFailView("Sorry! No items match your filters.");
        } else {
            presenter.prepareSuccessView(new BrowseInventoryOutputData(result));
        }
    }
}