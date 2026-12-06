package com.outfitgen.use_case.browse_folders;

import com.outfitgen.entity.Folder;
import java.util.List;

public interface BrowseFoldersDataAccessInterface {
    List<Folder> getAllFolders();
}