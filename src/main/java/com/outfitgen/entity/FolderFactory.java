package com.outfitgen.entity;

import java.util.List;

public class FolderFactory {
    public Folder create(String folderName, String description, List<Outfit> outfits) {
        return new Folder(folderName, description, outfits);
    }
}
