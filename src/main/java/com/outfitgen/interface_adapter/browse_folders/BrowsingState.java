package com.outfitgen.interface_adapter.browse_folders;

import java.util.ArrayList;
import java.util.List;

public class BrowsingState {
    private List<BrowseFolderDisplayData> folders = new ArrayList<>();
    private List<String> outfitItemIdsToSave = new ArrayList<>();
    // The screen to go back to after saving (or cancelling), because more than one screen can open this list
    private String returnViewName;

    public List<BrowseFolderDisplayData> getFolders() { return folders; }

    public void setFolders(List<BrowseFolderDisplayData> folders) {
        this.folders = folders;
    }

    public List<String> getOutfitItemIdsToSave() {
        return new ArrayList<>(outfitItemIdsToSave);
    }

    public void setOutfitItemIdsToSave(List<String> outfitItemIdsToSave) {
        this.outfitItemIdsToSave = new ArrayList<>(outfitItemIdsToSave);
    }

    public String getReturnViewName() {
        return returnViewName;
    }

    public void setReturnViewName(String returnViewName) {
        this.returnViewName = returnViewName;
    }

    public boolean isSavingOutfit() {
        return !outfitItemIdsToSave.isEmpty();
    }
}