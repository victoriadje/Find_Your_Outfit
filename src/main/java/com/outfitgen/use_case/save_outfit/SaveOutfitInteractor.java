package com.outfitgen.use_case.save_outfit;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Outfit;

import java.util.List;

/**
 * Save Outfit Interactor
 */
public class SaveOutfitInteractor implements SaveOutfitInputBoundary {
    private final SaveOutfitDataAccessInterface savedOutfit;
    private final SaveOutfitOutputBoundary presenter;

    public SaveOutfitInteractor(SaveOutfitDataAccessInterface savedOutfit, SaveOutfitOutputBoundary presenter) {
        this.savedOutfit = savedOutfit;
        this.presenter = presenter;
    }

    // Helper function: Checks if items in outfit has atleast on item of each type
    private boolean hasType(List<ClothingItems> items, String type) {
        for (ClothingItems item : items) {
            if (item.getType().equalsIgnoreCase(type)){
                return true;
            }
        }
        return false;
    }

    @Override
    public void execute(SaveOutfitInputData inputData) {
        if (inputData.getUsername() == null || inputData.getUsername().isBlank()) {
            presenter.prepareFailView("Please log in to save an outfit.");
            return;
        }
        if (inputData.getOutfitName() == null || inputData.getOutfitName().isBlank()) {
            presenter.prepareFailView("Please give your beautiful outfit a name.");
            return;
        }
        if (inputData.getOutfitName().contains(",")) {
            presenter.prepareFailView("Sorry! Outfit names cannot contain commas.");
            return;
        }
        if (inputData.getItems() == null || inputData.getItems().isEmpty()) {
            presenter.prepareFailView("The outfit is empty.");
            return;
        }
        if (!hasType(inputData.getItems(), "Top") || !hasType(inputData.getItems(), "bottom")) {
            presenter.prepareFailView("An outfit needs to have at least a top and a bottom.");
            return;
        }
        if (savedOutfit.existsByName(inputData.getUsername(), inputData.getOutfitName())) {
            presenter.prepareFailView("You have previously saved an outfit with this name.");
            return;
        }

        Outfit outfit = new Outfit(inputData.getItems());
        savedOutfit.save(inputData.getUsername(), inputData.getOutfitName(), outfit);
        presenter.prepareSuccessView(new SaveOutfitOutputData(inputData.getOutfitName(), outfit));
    }
}
