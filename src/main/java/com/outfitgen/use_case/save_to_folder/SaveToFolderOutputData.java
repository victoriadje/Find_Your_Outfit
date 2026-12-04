package com.outfitgen.use_case.save_to_folder;

import com.outfitgen.entity.Outfit;

import java.util.List;

/**
 * Output data for the UserChoices use case
 */
public class SaveToFolderOutputData {
    private final String folderName;
    private final List<Outfit> outfits;
    private final String description ;

    public SaveToFolderOutputData(String folderName, List<Outfit> outfits, String description) {
        this.folderName = folderName;
        this.outfits = outfits;
        this.description = description;
    }

    public String getFolderName() { return folderName; }
    public List<Outfit> getOutfits() { return outfits; }
    public String getDescription() { return description; }
}
