package com.outfitgen.use_case.list_folders;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Outfit;
import com.outfitgen.entity.OutfitFolder;

import java.util.ArrayList;
import java.util.List;

public class ListFoldersInteractor implements ListFoldersInputBoundary {
    private final ListFoldersDataAccessInterface folderDataAccess;
    private final ListFoldersOutputBoundary presenter;

    public ListFoldersInteractor(ListFoldersDataAccessInterface folderDataAccess,
                                 ListFoldersOutputBoundary presenter) {
        this.folderDataAccess = folderDataAccess;
        this.presenter = presenter;
    }

    @Override
    public void execute() {
        final List<ListFoldersFolderOutputData> folders = new ArrayList<>();
        for (OutfitFolder folder : folderDataAccess.getAllFolders()) {
            final List<ListFoldersOutfitOutputData> outfits = new ArrayList<>();
            for (Outfit outfit : folder.getOutfitList()) {
                final List<String> itemNames = new ArrayList<>();
                final List<Double> itemPrices = new ArrayList<>();
                for (ClothingItems item : outfit.getItems()) {
                    itemNames.add(item.getName());
                    itemPrices.add(item.getPrice());
                }
                outfits.add(new ListFoldersOutfitOutputData(itemNames, itemPrices, outfit.getTotalCost()));
            }
            folders.add(new ListFoldersFolderOutputData(folder.getFolderName(), folder.getDescription(), outfits));
        }
        presenter.prepareSuccessView(new ListFoldersOutputData(folders));
    }
}