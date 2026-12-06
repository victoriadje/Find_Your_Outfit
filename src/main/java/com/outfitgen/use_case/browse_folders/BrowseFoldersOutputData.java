package com.outfitgen.use_case.browse_folders;

import com.outfitgen.entity.Folder;
import java.util.List;

public class BrowseFoldersOutputData {
    private final List<Folder> folders;

    public BrowseFoldersOutputData(List<Folder> folders) {
        this.folders = folders;
    }

    public List<Folder> getFolders() {
        return folders;
    }
}