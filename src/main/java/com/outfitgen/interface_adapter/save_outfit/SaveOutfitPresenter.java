package com.outfitgen.interface_adapter.save_outfit;

import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryState;
import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryViewModel;
import com.outfitgen.use_case.save_outfit.SaveOutfitOutputBoundary;
import com.outfitgen.use_case.save_outfit.SaveOutfitOutputData;
import java.util.ArrayList;
// Used for money formatting (ex Canada uses "." while other countries use ",")
import java.util.Locale;

/**
 * Shows the result of saving an outfit in Browse inventory screen.
 */
public class SaveOutfitPresenter implements SaveOutfitOutputBoundary {
    private final BrowseInventoryViewModel viewModel;

    /**
     * Creates the presenter with the Browse Inventory screen's view model.
     *
     * @param viewModel view model of screen where outfits are saved
     */
    public SaveOutfitPresenter(BrowseInventoryViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(SaveOutfitOutputData outputData) {
        String total = String.format(Locale.CANADA, "$%.2f", outputData.getTotalCost());

        BrowseInventoryState state = viewModel.getState();
        state.setMessage("Saved \"" + outputData.getOutfitName() + "\" (" + total + ")");
        state.setError("");
        state.setSelectedItems(new ArrayList<>());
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
