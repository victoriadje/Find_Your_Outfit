package com.outfitgen.data_access;

import com.outfitgen.entity.Folder;
import com.outfitgen.use_case.save_to_folder.SaveToFolderDataAccessInterface;

import java.util.HashMap;
import java.util.Map;

/**
 * In-memory implementation of the DAO for storing folder data. This implementation does
 * NOT persist data between runs of the program.
 */
public class InMemoryFolderDataAccessObject implements SaveToFolderDataAccessInterface {

    private final Map<String, Folder> folders = new HashMap<>();

    @Override
    public boolean folderExistsByName(String folderName) {
        return folders.containsKey(folderName);
    }

    @Override
    public void save(Folder folder) {
        folders.put(folder.getFolderName(), folder);
    }

    @Override
    public Folder getFolder(String folderName) {
        return folders.get(folderName);
    }

}