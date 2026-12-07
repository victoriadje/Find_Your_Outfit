package com.outfitgen.use_case.save_to_folder;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.OutfitFolder;

public interface SaveToFolderDataAccessInterface {
    boolean folderExistsByName(String folderName);

    ClothingItems getItemById(String id);

    void save(OutfitFolder outfitFolder);

    OutfitFolder getFolder(String folderName);
}