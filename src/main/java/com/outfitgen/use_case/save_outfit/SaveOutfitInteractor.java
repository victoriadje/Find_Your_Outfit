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

    @Override
    public void execute(SaveOutfitInputBoundary input) {

    }
}
