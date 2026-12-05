package com.outfitgen.use_case.save_to_folder;
import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Folder;

public interface SaveToFolderDataAccessInterface {
    boolean folderExistsByName(String folderName);

    // Finds a clothing item by its id, returns null if there is no such item.
    ClothingItems getItemById(String id);
    void save(Folder outfit);
    Folder getFolder(String folderName);
}