package com.outfitgen.interface_adapter.save_outfit;

import com.outfitgen.use_case.save_outfit.SaveOutfitInputBoundary;
import com.outfitgen.use_case.save_outfit.SaveOutfitInputData;
import java.util.List;

/**
 * Takes what user wants ot save from screen and sends it to Save outfit use case.
 */
public class SaveOutfitController {
    private final SaveOutfitInputBoundary interactor;

    /**
     * Creates interactor with the use case it calls.
     *
     * @param interactor Save outfit use case
     */
    public SaveOutfitController(SaveOutfitInputBoundary interactor) {
        this.interactor = interactor;
    }

    /**
     * Takes the save request that user makes into input data and does to the use case.
     *
     * @param username user's username
     * @param outfitName User's outfit name
     * @param itemIds the ids of the items that make up the outfit
     */
    public void execute(String username, String outfitName, List<String> itemIds) {
        SaveOutfitInputData inputData = new SaveOutfitInputData(username, outfitName, itemIds);
        interactor.execute(inputData);
    }
}
