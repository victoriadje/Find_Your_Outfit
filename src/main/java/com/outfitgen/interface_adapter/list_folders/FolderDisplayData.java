package com.outfitgen.interface_adapter.list_folders;

import java.util.List;

/**
 * Data needed to display one folder
 */
public class FolderDisplayData {
    private final String name;
    private final String description;
    private final List<String> outfits;

    public FolderDisplayData(String name, String description, List<String> outfits) {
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

    // TODO: displlay as a vision board
    public List<String> getOutfits() {
        return outfits;
    }
}