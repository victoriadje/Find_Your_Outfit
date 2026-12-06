package com.outfitgen.use_case.save_to_folder;

public interface SaveToFolderInputBoundary {
    /**
     * Execute save_user_preferences use case
     * @param inputData input data
     */

    void execute (SaveToFolderInputData inputData);

    void addToExistingFolder(AddToFolderInputData inputData);
}
