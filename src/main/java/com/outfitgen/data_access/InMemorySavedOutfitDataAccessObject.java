package com.outfitgen.data_access;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Outfit;
import com.outfitgen.use_case.save_outfit.SaveOutfitDataAccessInterface;

import java.util.HashMap;
import java.util.Map;

/**
 * Used for testing, does not keep data after program closes.
 */
public class InMemorySavedOutfitDataAccessObject implements SaveOutfitDataAccessInterface {
    private final Map<String, Map<String, Outfit>> outfitsByUser = new HashMap<>();
    private final Map<String, ClothingItems> items = new HashMap<>();

    @Override
    public boolean existsByName(String username, String outfitName) {
        return outfitsByUser.containsKey(username) && outfitsByUser.get(username).containsKey(outfitName);
    }

    @Override
    public void save(String username, String outfitName, Outfit outfit) {
        outfitsByUser.putIfAbsent(username, new HashMap<>());
        outfitsByUser.get(username).put(outfitName, outfit);
    }

    public Outfit get(String username, String outfitName) {
        if (!existsByName(username, outfitName)) {
            return null;
        }
        return outfitsByUser.get(username).get(outfitName);
    }

    // When testing items can be put in the fake inventory
    public void addItem(ClothingItems item) {
        items.put(item.getId(), item);
    }

    // Finds an item by its id, returns null if it isn't there
    @Override
    public ClothingItems getItemById(String id) {
        return items.get(id);
    }
}
