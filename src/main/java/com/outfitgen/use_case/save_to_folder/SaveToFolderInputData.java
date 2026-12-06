package com.outfitgen.use_case.save_to_folder;

import java.util.List;
/**
 * Input data for creating a folder containing outfits.
 */
public class SaveToFolderInputData {
    private final String folderName;
    private final String description;
    private final List<String> itemIds;

    public SaveToFolderInputData(String folderName, String description, List<String> itemIds) {
        this.folderName = folderName;
        this.description = description;
        this.itemIds = List.copyOf(itemIds);

    }

    public String getFolderName() { return folderName; }

    public List<String> getItemIds() { return itemIds; }

    public String getDescription() {return description; }
}
