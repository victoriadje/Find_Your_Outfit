package com.outfitgen.use_case.list_folders;

import com.outfitgen.entity.OutfitFolder;
import java.util.List;

public interface ListFoldersDataAccessInterface {
    List<OutfitFolder> getAllFolders();
}