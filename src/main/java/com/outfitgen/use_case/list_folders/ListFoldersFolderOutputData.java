package com.outfitgen.use_case.list_folders;

import java.util.List;

/**
 * The name, description, and outfits of a singular folder.
 */
public class ListFoldersFolderOutputData {
    private final String name;
    private final String description;
    private final List<ListFoldersOutfitOutputData> outfits;

    public ListFoldersFolderOutputData(String name, String description, List<ListFoldersOutfitOutputData> outfits) {
        this.name = name;
        this.description = description;
        this.outfits = outfits;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public List<ListFoldersOutfitOutputData> getOutfits() {
        return outfits;
    }
}