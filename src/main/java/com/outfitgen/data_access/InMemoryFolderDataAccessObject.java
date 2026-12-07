package com.outfitgen.data_access;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.OutfitFolder;
import com.outfitgen.use_case.save_to_folder.SaveToFolderDataAccessInterface;
import com.outfitgen.use_case.list_folders.ListFoldersDataAccessInterface;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * In-memory implementation of the DAO for storing folder data. This implementation does
 * NOT persist data between runs of the program.
 */
public class InMemoryFolderDataAccessObject implements SaveToFolderDataAccessInterface, ListFoldersDataAccessInterface {

    private final Map<String, OutfitFolder> folders = new HashMap<>();
    private final Map<String, ClothingItems> items = new HashMap<>();

    @Override
    public ClothingItems getItemById(String id) {
        return items.get(id);
    }

    /**
     * Makes an item available to getItemById (there is no inventory behind this in-memory version).
     * @param item the item to add
     */
    public void addItem(ClothingItems item) {
        items.put(item.getId(), item);
    }
    @Override
    public List<OutfitFolder> getAllFolders() {
        return new ArrayList<>(folders.values());
    }

    @Override
    public boolean folderExistsByName(String folderName) {
        return folders.containsKey(folderName);
    }

    @Override
    public void save(OutfitFolder outfitFolder) {
        folders.put(outfitFolder.getFolderName(), outfitFolder);
    }

    @Override
    public OutfitFolder getFolder(String folderName) {
        return folders.get(folderName);
    }

}