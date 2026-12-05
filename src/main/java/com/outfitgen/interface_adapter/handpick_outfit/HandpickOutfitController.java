package com.outfitgen.interface_adapter.handpick_outfit;

import com.outfitgen.use_case.handpick_outfit.HandpickOutfitInputBoundary;
import com.outfitgen.use_case.handpick_outfit.HandpickOutfitInputData;

import java.util.List;

public class HandpickOutfitController {
    private final HandpickOutfitInputBoundary interactor;

    public HandpickOutfitController(HandpickOutfitInputBoundary interactor) {
        this.interactor = interactor;
    }

    public void addItem(List<String> currentItemIds, String itemId) {
        HandpickOutfitInputData inputData = new HandpickOutfitInputData(currentItemIds, itemId);
        interactor.addItem(inputData);
    }

    public void removeItem(List<String> currentItemIds, String itemId) {
        HandpickOutfitInputData inputData = new HandpickOutfitInputData(currentItemIds, itemId);
        interactor.removeItem(inputData);
    }
}