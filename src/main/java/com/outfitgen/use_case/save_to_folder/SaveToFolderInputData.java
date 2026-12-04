package com.outfitgen.use_case.save_to_folder;

import com.outfitgen.entity.Outfit;

import java.util.List;

public class SaveToFolderInputData {
    private String folderName;
    private String description;
    private List<Outfit> outfits;


    //TODO: update the location once meteorological part of the code is done.
    public SaveToFolderInputData(String folderName, String description, List<Outfit> outfits) {
        this.folderName = folderName;
        this.description = description;
        this.outfits = outfits;

    }

    public String getFolderName() { return folderName; }
    public void setFolderName(String folderName) {
        this.folderName = folderName;
    }

    public List<Outfit> getOutfits() { return outfits; }
    public void setOutfits(List<Outfit> outfits) {
        this.outfits = outfits;
    }
    public void addOutfit(Outfit outfit) {
        this.outfits.add(outfit);
    }

    public String getDescription() {return description; }
    public void setDescription(String description){
        this.description = description;
    }

}
