package com.outfitgen.use_case.save_to_folder;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Folder;

public interface SaveToFolderDataAccessInterface {
    boolean folderExistsByName(String folderName);

    ClothingItems getItemById(String id);

    void save(Folder folder);

    Folder getFolder(String folderName);
}