package com.outfitgen.use_case.save_to_folder;
import com.outfitgen.entity.Folder;
import com.outfitgen.entity.FolderFactory;

/**
 * Validates and saves user choices
 */
public class SaveToFolderInteractor implements SaveToFolderInputBoundary {
    private final SaveToFolderDataAccessInterface folderDAO;
    private final SaveToFolderOutputBoundary folderPresenter;
    private final FolderFactory folderFactory;

    public SaveToFolderInteractor(SaveToFolderDataAccessInterface folderDAO,
                                  SaveToFolderOutputBoundary folderPresenter, FolderFactory folderFactory){
        this.folderDAO = folderDAO;
        this.folderPresenter = folderPresenter;
        this.folderFactory = folderFactory;
    }

    @Override
    public void execute(SaveToFolderInputData inputData){
        final String folderName = inputData.getFolderName();
        final String description = inputData.getDescription();

        // Validate the folder name
        if (folderName == null || folderName.isBlank()) {
            folderPresenter.prepareFailView("Folder name cannot be empty.");
        }
        // Check for duplicates
        else if (folderDAO.folderExistsByName(folderName)) {
            folderPresenter.prepareFailView(folderName + ": Folder already exists.");
        }
        else {
            // Create the folder, with the outfit(s) to save (recommended or handpicked)
            final Folder folder = folderFactory.create(folderName, description, inputData.getOutfits());

            // Save via the DAO interface
            folderDAO.save(folder);

            // Tell the OutputBoundary the result
            final SaveToFolderOutputData outputData = new SaveToFolderOutputData(
                    folder.getFolderName(), folder.getOutfitList(), folder.getDescription());
            folderPresenter.prepareSuccessView(outputData);
        }
    }

}
