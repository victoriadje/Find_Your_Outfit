package com.outfitgen.entity;
import java.util.List;
import java.util.ArrayList;

public class Folder {

    private List<Outfit> outfits;
    private String folderName;
    private String description;

    public Folder( String folderName, String description, List<Outfit> outfits) {
        if("".equals(folderName)) {
            throw new IllegalArgumentException(("Folder name cannot be empty"));
        }
        this.folderName = folderName;
        this.description = description;
        this.outfits = outfits;
    }

    public String getFolderName() {return folderName;}

    public List<Outfit> getOutfitList(){
        return this.outfits; }

    public String getDescription() {return description;}

    private void setDescription(String description) {
        this.description = description;
    }

    public void addOutfit(Outfit outfit){
        getOutfitList().add(outfit);
    }

    public void removeOutfit(Outfit outfit) {
        getOutfitList().remove(outfit);
    }

    public void setFolderName(String name){
        this.folderName = name;
    }

    public void setFolderDescription(String description) {
        this.description = description;
    }


}

