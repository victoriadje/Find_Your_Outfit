package com.outfitgen.use_case.save_to_folder;

public interface SaveToFolderOutputBoundary {

    /**
     * the output boundary for the save_user_preferences use case
     * @param outputData output data
     */

    void prepareSuccessView(SaveToFolderOutputData outputData);

    /**
     * Prepares the failure view for the Login Use Case.
     * @param errorMessage the explanation of the failure
     */
    void prepareFailView(String errorMessage);

}
