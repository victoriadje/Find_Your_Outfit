package com.outfitgen.interface_adapter.save_to_folder;

import com.outfitgen.use_case.save_to_folder.AddToFolderInputData;
import com.outfitgen.use_case.save_to_folder.SaveToFolderInputBoundary;
import com.outfitgen.use_case.save_to_folder.SaveToFolderInputData;

import java.util.List;

public class SaveToFolderController {
    private final SaveToFolderInputBoundary interactor;

    public SaveToFolderController(SaveToFolderInputBoundary interactor) {
        this.interactor = interactor;
    }

    public void execute(String folderName, String description, List<String> itemIds) {
        interactor.execute(new SaveToFolderInputData(folderName, description, itemIds));
    }

    public void addToFolder(String folderName, List<String> itemIds) {
        interactor.addToExistingFolder(new AddToFolderInputData(folderName, itemIds));
    }

}
