package com.outfitgen.use_case.view_folders;

import com.outfitgen.entity.Folder;
import java.util.List;

public class ViewFoldersOutputData {
    private final List<Folder> folders;

    public ViewFoldersOutputData(List<Folder> folders) {
        this.folders = folders;
    }

    public List<Folder> getFolders() {
        return folders;
    }
}