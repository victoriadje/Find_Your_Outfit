package com.outfitgen.interface_adapter.browse_inventory;

import com.outfitgen.use_case.browse_inventory.BrowseInventoryItemOutputData;
import com.outfitgen.use_case.browse_inventory.BrowseInventoryOutputBoundary;
import com.outfitgen.use_case.browse_inventory.BrowseInventoryOutputData;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Turns the Browse Inventory result to what the screen displays.
 */
public class BrowseInventoryPresenter implements BrowseInventoryOutputBoundary {
    private final BrowseInventoryViewModel viewModel;

    /**
     * Create a presenter with the screen's view model.
     *
     * @param viewModel Browse inventory view model to update
     */
    public BrowseInventoryPresenter(BrowseInventoryViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(BrowseInventoryOutputData outputData) {
        List<BrowseInventoryDisplayItem> items = new ArrayList<>();
        for (BrowseInventoryItemOutputData item : outputData.getItems()) {
            String price = String.format(Locale.CANADA, "$%.2f", item.getPrice());
            items.add(new BrowseInventoryDisplayItem(item.getId(), item.getName(), item.getType(),
                    item.getStyle(), price, item.getStoreName(), item.getImageLink()));
        }

        BrowseInventoryState state = viewModel.getState();
        state.setItems(items);
        state.setError("");
        // Old saved message from last save shouldn't stay on screen
        state.setMessage("");
        viewModel.setState(state);
        viewModel.firePropertyChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {
        BrowseInventoryState state = viewModel.getState();
        state.setItems(new ArrayList<>());
        state.setError(errorMessage);
        state.setMessage("");
        viewModel.setState(state);
        viewModel.firePropertyChanged();
    }
}
