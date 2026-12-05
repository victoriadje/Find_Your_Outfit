package com.outfitgen.interface_adapter.view_folders;

import java.util.ArrayList;
import java.util.List;

public class ViewFoldersState {
    private List<FolderDisplayData> folders = new ArrayList<>();

    public List<FolderDisplayData> getFolders() { return folders; }

    public void setFolders(List<FolderDisplayData> folders) {
        this.folders = folders;
    }
}