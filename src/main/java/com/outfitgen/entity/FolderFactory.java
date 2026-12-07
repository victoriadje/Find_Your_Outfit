package com.outfitgen.entity;

import java.util.List;

public class FolderFactory {
    public OutfitFolder create(String folderName, String description, List<Outfit> outfits) {
        return new OutfitFolder(folderName, description, outfits);
    }
}
