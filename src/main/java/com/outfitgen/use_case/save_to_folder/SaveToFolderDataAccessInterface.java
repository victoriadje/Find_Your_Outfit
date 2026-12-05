package com.outfitgen.use_case.save_to_folder;
import com.outfitgen.entity.Folder;

public interface SaveToFolderDataAccessInterface {
    boolean folderExistsByName(String folderName);
    void save(Folder outfit);
    Folder getFolder(String folderName);
}