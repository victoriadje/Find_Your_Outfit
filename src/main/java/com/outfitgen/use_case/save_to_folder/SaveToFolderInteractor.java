package com.outfitgen.use_case.save_to_folder;

import com.outfitgen.entity.*;

import java.util.*;

/**
 *Interactor responsible for saving outfits to folders.
 */
public class SaveToFolderInteractor implements SaveToFolderInputBoundary {
    private final SaveToFolderDataAccessInterface folderDAO;
    private final SaveToFolderOutputBoundary folderPresenter;
    private final FolderFactory folderFactory;

    public SaveToFolderInteractor(SaveToFolderDataAccessInterface folderDAO,
                                  SaveToFolderOutputBoundary folderPresenter, FolderFactory folderFactory) {
        this.folderDAO = folderDAO;
        this.folderPresenter = folderPresenter;
        this.folderFactory = folderFactory;
    }

    @Override
    public void execute(SaveToFolderInputData inputData) {
        final String folderName = inputData.getFolderName();
        final String description = inputData.getDescription();
        final List<String> itemIds = inputData.getItemIds();

        // Validate the folder name
        if (folderName == null || folderName.isBlank()) {
            folderPresenter.prepareFailView("Folder name cannot be empty.");
            return;
        }
        // Check for duplicates
        if (folderDAO.folderExistsByName(folderName)) {
            folderPresenter.prepareFailView(folderName + ": Folder already exists.");
            return;
        }
        //Reconstruct outfits from clothing item IDs.
        final List<Outfit> outfits = new ArrayList<>();
        if (!itemIds.isEmpty()) {
            final Outfit outfit = createOutfit(itemIds);
            if (outfit != null) {
                outfits.add(outfit);
            } else {
                folderPresenter.prepareFailView("One or more of the items couldnt be found.");
                return;
            }
        }

        //create amd save the folder
        final OutfitFolder outfitFolder = folderFactory.create(folderName, description, outfits);

        folderDAO.save(outfitFolder);

        final SaveToFolderOutputData outputData = new SaveToFolderOutputData(
                outfitFolder.getFolderName(), outfitFolder.getOutfitList().size(), outfitFolder.getDescription());

        folderPresenter.prepareSuccessView(outputData);
    }

    @Override
    public void addToExistingFolder(AddToFolderInputData inputData) {
        final String folderName = inputData.getFolderName();
        final List<String> itemIds = inputData.getItemIds();

        if (folderName == null || folderName.isBlank()) {
            folderPresenter.prepareFailView("Please choose a folder.");
            return;
        }

        final OutfitFolder outfitFolder = folderDAO.getFolder(folderName);
        if (outfitFolder == null) {
            folderPresenter.prepareFailView(folderName + ": Folder does not exist.");
            return;
        }

        if (itemIds == null || itemIds.isEmpty()) {
            folderPresenter.prepareFailView("There is no outfit to save.");
            return;
        }

        final Outfit outfit = createOutfit(itemIds);
        if (outfit == null) {
            folderPresenter.prepareFailView("One or more of the items could not be found");
            return;
        }

        if (containsOutfit(outfitFolder, itemIds)) {
            folderPresenter.prepareFailView("The outfit is already saved in this folder.");
            return;
        }

        outfitFolder.addOutfit(outfit);
        folderDAO.save(outfitFolder);
        final SaveToFolderOutputData outputData = new SaveToFolderOutputData(outfitFolder.getFolderName(),
                outfitFolder.getOutfitList().size(), outfitFolder.getDescription());
        folderPresenter.prepareSuccessView(outputData);
    }

    private Outfit createOutfit(List<String> itemIds) {
        final List<ClothingItems> clothingItems = new ArrayList<>();
        for (String itemId : itemIds) {
            final ClothingItems item = folderDAO.getItemById(itemId);
            if (item == null) {
                return null;
            }
            clothingItems.add(item);
        }
        return new Outfit(UUID.randomUUID().toString(), clothingItems);
    }

    private boolean containsOutfit(OutfitFolder outfitFolder, List<String> itemIds) {
        final Set<String> newIds = new HashSet<>(itemIds);
        for (Outfit existingOutfit : outfitFolder.getOutfitList()) {
            final Set<String> existingIds = new HashSet<>();
            for (ClothingItems item : existingOutfit.getItems()) {
                existingIds.add(item.getId());
            }
            if (existingIds.containsAll(newIds)) {
                return true;
            }
        }
        return false;
    }
}
