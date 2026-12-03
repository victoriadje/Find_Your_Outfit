package com.outfitgen.interface_adapter.save_outfit;

import com.outfitgen.use_case.save_outfit.SaveOutfitInputBoundary;
import com.outfitgen.use_case.save_outfit.SaveOutfitInputData;

import java.util.List;

public class SaveOutfitController {
    private final SaveOutfitInputBoundary interactor;

    public SaveOutfitController(SaveOutfitInputBoundary interactor) {
        this.interactor = interactor;
    }

    public void execute(String username, String outfitName, List<String> itemIds) {
        SaveOutfitInputData inputData = new SaveOutfitInputData(username, outfitName, itemIds);
        interactor.execute(inputData);
    }
}
