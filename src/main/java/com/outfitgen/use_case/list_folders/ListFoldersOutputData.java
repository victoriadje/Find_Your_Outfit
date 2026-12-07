package com.outfitgen.use_case.list_folders;

import java.util.List;

public class ListFoldersOutputData {
    private final List<ListFoldersFolderOutputData> folders;

    public ListFoldersOutputData(List<ListFoldersFolderOutputData> folders) {
        this.folders = folders;
    }

    public List<ListFoldersFolderOutputData> getFolders() {
        return folders;
    }
}