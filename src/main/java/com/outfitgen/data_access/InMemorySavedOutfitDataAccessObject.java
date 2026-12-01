package com.outfitgen.data_access;

import com.outfitgen.entity.Outfit;
import com.outfitgen.use_case.save_outfit.SaveOutfitDataAccessInterface;

import java.util.HashMap;
import java.util.Map;

/**
 * Used for testing, does not keep data after program closes.
 */
public class InMemorySavedOutfitDataAccessObject implements SaveOutfitDataAccessInterface {
    private final Map<String, Map<String, Outfit>> outfitsByUser = new HashMap<>();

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
}
