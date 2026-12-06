package com.outfitgen.interface_adapter.handpick_outfit;

import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryDisplayItem;
import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryState;
import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryViewModel;
import com.outfitgen.use_case.handpick_outfit.HandpickOutfitItemOutputData;
import com.outfitgen.use_case.handpick_outfit.HandpickOutfitOutputBoundary;
import com.outfitgen.use_case.handpick_outfit.HandpickOutfitOutputData;

import java.util.ArrayList;
import java.util.List;
// Used for money formatting (ex Canada uses "." while other countries use ",")
import java.util.Locale;

/**
 * Updates My Outfit on the Browse Inventory screen. The picked items live in the Browse Inventory state
 * so that Save Outfit and the log out autosave keep working with them.
 */
public class HandpickOutfitPresenter implements HandpickOutfitOutputBoundary {
    private final BrowseInventoryViewModel viewModel;

    public HandpickOutfitPresenter(BrowseInventoryViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(HandpickOutfitOutputData outputData) {
        List<BrowseInventoryDisplayItem> picked = new ArrayList<>();

        for (HandpickOutfitItemOutputData item : outputData.getItems()) {
            String price = String.format(Locale.CANADA, "$%.2f", item.getPrice());
            picked.add(new BrowseInventoryDisplayItem(item.getId(), item.getName(), item.getType(),
                    item.getStyle(), price, item.getStoreName(), item.getImageLink()));
        }

        BrowseInventoryState state = viewModel.getState();
        state.setSelectedItems(picked);
        if (outputData.wasAdded()) {
            state.setMessage("Added " + outputData.getChangedItemName() + " to your outfit.");
        } else {
            state.setMessage("Removed " + outputData.getChangedItemName() + " from your outfit.");
        }
        state.setError("");
        viewModel.setState(state);
        viewModel.firePropertyChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {
        BrowseInventoryState state = viewModel.getState();
        state.setError(errorMessage);
        state.setMessage("");
        viewModel.setState(state);
        viewModel.firePropertyChanged();
    }
}