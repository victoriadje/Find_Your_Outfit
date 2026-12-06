package com.outfitgen.use_case.save_to_folder;

/**
 * Output data for the UserChoices use case
 */
public class SaveToFolderOutputData {
    private final String folderName;
    private final int outfitCount;
    private final String description ;

    public SaveToFolderOutputData(String folderName, int outfitCount, String description) {
        this.folderName = folderName;
        this.outfitCount = outfitCount;
        this.description = description;
    }

    public String getFolderName() { return folderName; }
    public int getOutfitCount() { return outfitCount; }
    public String getDescription() { return description; }
}
