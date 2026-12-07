package com.outfitgen.use_case.browse_folders;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Folder;
import com.outfitgen.entity.Outfit;

import java.util.ArrayList;
import java.util.List;

public class BrowseFoldersInteractor implements BrowseFoldersInputBoundary {
  private final BrowseFoldersDataAccessInterface folderDataAccess;
  private final BrowseFoldersOutputBoundary presenter;

  public BrowseFoldersInteractor(BrowseFoldersDataAccessInterface folderDataAccess,
                                 BrowseFoldersOutputBoundary presenter) {
    this.folderDataAccess = folderDataAccess;
    this.presenter = presenter;
  }

  @Override
  public void execute() {
    // Turns the folder entities into plain data so the presenter never needs to know about entities
    final List<FolderSummaryOutputData> folders = new ArrayList<>();
    for (Folder folder : folderDataAccess.getAllFolders()) {
      final List<OutfitSummaryOutputData> outfits = new ArrayList<>();
      for (Outfit outfit : folder.getOutfitList()) {
        final List<String> itemNames = new ArrayList<>();
        final List<Double> itemPrices = new ArrayList<>();
        for (ClothingItems item : outfit.getItems()) {
          itemNames.add(item.getName());
          itemPrices.add(item.getPrice());
        }
        outfits.add(new OutfitSummaryOutputData(itemNames, itemPrices, outfit.getTotalCost()));
      }
      folders.add(new FolderSummaryOutputData(folder.getFolderName(), folder.getDescription(), outfits));
    }
    presenter.prepareSuccessView(new BrowseFoldersOutputData(folders));
  }
}