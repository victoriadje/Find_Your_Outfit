package com.outfitgen.use_case.save_outfit;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Outfit;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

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

    // Helper function: Checks if items in outfit has at least one item of each type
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
        // User is not logged into the code
        if (inputData.getUsername() == null || inputData.getUsername().isBlank()) {
            presenter.prepareFailView("Please log in to save an outfit.");
            return;
        }
        // Left naming the outfit blank
        if (inputData.getOutfitName() == null || inputData.getOutfitName().isBlank()) {
            presenter.prepareFailView("Please give your beautiful outfit a name.");
            return;
        }
        // No commas allowed when naming the outfit, style choice
        if (inputData.getOutfitName().contains(",")) {
            presenter.prepareFailView("Sorry! Outfit names cannot contain commas.");
            return;
        }
        // No items saved to create an outfit
        if (inputData.getItemIds() == null || inputData.getItemIds().isEmpty()) {
            presenter.prepareFailView("The outfit is empty.");
            return;
        }
        // Turn each item id into the real clothing item using the DAO
        List<ClothingItems> items = new ArrayList<>();
        for (String id : inputData.getItemIds()) {
            ClothingItems item = savedOutfit.getItemById(id);
            if (item == null) {
                presenter.prepareFailView("Sorry! One of the items could not be found.");
                return;
            }
            items.add(item);
        }

        // Outfit does not have either a top or bottom, needs at least one of each item.
        // Outfit can be a dress and layering with a top is allowed
        boolean hasDress = hasType(items, "dress");
        boolean hasTopAndBottom = hasType(items, "top") && hasType(items, "bottom");
        if (!hasDress && !hasTopAndBottom) {
            presenter.prepareFailView("An outfit needs to have at least a top and a bottom, or be a dress.");
            return;
        }
        // 2 Outfits can't have the same name
        if (savedOutfit.existsByName(inputData.getUsername(), inputData.getOutfitName())) {
            presenter.prepareFailView("You have previously saved an outfit with this name.");
            return;
        }

        Outfit outfit = new Outfit(UUID.randomUUID().toString(), items);
        savedOutfit.save(inputData.getUsername(), inputData.getOutfitName(), outfit);
        presenter.prepareSuccessView(new SaveOutfitOutputData(inputData.getOutfitName(), outfit.getTotalCost()));
    }
}
