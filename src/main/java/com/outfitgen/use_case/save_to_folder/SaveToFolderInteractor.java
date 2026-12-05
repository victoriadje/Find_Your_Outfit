package com.outfitgen.use_case.save_to_folder;
import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Folder;
import com.outfitgen.entity.FolderFactory;
import com.outfitgen.entity.Outfit;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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

    @Override
    public void addToExistingFolder(AddToFolderInputData inputData) {
        final String folderName = inputData.getFolderName();
        final List<String> itemIds = inputData.getItemIds();

        if (folderName == null || folderName.isBlank()) {
            folderPresenter.prepareFailView("Please choose a folder.");
            return;
        }
        if (!folderDAO.folderExistsByName(folderName)) {
            folderPresenter.prepareFailView(folderName + ": Folder does not exist.");
            return;
        }
        if (itemIds == null || itemIds.isEmpty()) {
            folderPresenter.prepareFailView("There is no outfit to save.");
            return;
        }

        // Turn each item id into the real clothing item using the DAO
        final List<ClothingItems> items = new ArrayList<>();
        for (String id : itemIds) {
            final ClothingItems item = folderDAO.getItemById(id);
            if (item == null) {
                folderPresenter.prepareFailView("Sorry! One of the items could not be found.");
                return;
            }
            items.add(item);
        }

        final Folder folder = folderDAO.getFolder(folderName);

        // The same outfit (same items) should not be added to a folder twice
        final Set<String> newIds = new HashSet<>(itemIds);
        for (Outfit existing : folder.getOutfitList()) {
            final Set<String> existingIds = new HashSet<>();
            for (ClothingItems item : existing.getItems()) {
                existingIds.add(item.getId());
            }
            if (existingIds.equals(newIds)) {
                folderPresenter.prepareFailView("That outfit is already in " + folderName + ".");
                return;
            }
        }

        folder.addOutfit(new Outfit(items));
        folderDAO.save(folder);

        folderPresenter.prepareSuccessView(new SaveToFolderOutputData(
                folder.getFolderName(), folder.getOutfitList(), folder.getDescription()));
    }

}
