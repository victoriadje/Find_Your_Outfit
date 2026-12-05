package com.outfitgen.interface_adapter.view_folders;

import java.util.ArrayList;
import java.util.List;

public class ViewFoldersState {
    private List<FolderDisplayData> folders = new ArrayList<>();
    private List<String> outfitItemIdsToSave = new ArrayList<>();

    public List<FolderDisplayData> getFolders() { return folders; }

    public void setFolders(List<FolderDisplayData> folders) {
        this.folders = folders;
    }

    public List<String> getOutfitItemIdsToSave() {
        return outfitItemIdsToSave;
    }

    public void setOutfitItemIdsToSave(List<String> outfitItemIdsToSave) {
        this.outfitItemIdsToSave = outfitItemIdsToSave;
    }

    public boolean isSavingOutfit() {
        return !outfitItemIdsToSave.isEmpty();
    }
}