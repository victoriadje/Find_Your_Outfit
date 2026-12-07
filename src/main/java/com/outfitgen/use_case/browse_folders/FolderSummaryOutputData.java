package com.outfitgen.use_case.browse_folders;

import java.util.List;

public class FolderSummaryOutputData {
    private final String name;
    private final String description;
    private final List<OutfitSummaryOutputData> outfits;

    public FolderSummaryOutputData(String name, String description, List<OutfitSummaryOutputData> outfits) {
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

    public List<OutfitSummaryOutputData> getOutfits() {
        return outfits;
    }
}