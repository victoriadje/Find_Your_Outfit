package com.outfitgen.use_case.save_to_folder;

import java.util.List;

public class AddToFolderInputData {
    private final String folderName;
    private final List<String> itemIds;

    public AddToFolderInputData(String folderName, List<String> itemIds) {
        this.folderName = folderName;
        this.itemIds = List.copyOf(itemIds);
    }

    public String getFolderName() { return folderName; }
    public List<String> getItemIds() { return itemIds; }
}