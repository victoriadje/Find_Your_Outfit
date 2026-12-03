package com.outfitgen.data_access;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.use_case.login.LoginAutosaveDataAccessInterface;
import com.outfitgen.use_case.logout.LogoutAutosaveDataAccessInterface;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryAutosaveDataAccessObject implements LogoutAutosaveDataAccessInterface,
        LoginAutosaveDataAccessInterface {
    private final Map<String, List<String>> autosaveByUser = new HashMap<>();
    private final Map<String, ClothingItems> items = new HashMap<>();

    public void addItem(ClothingItems item) {
        items.put(item.getId(), item);
    }

    public List<String> getAutosaveIds(String username) {
        if (!autosaveByUser.containsKey(username)) {
            return new ArrayList<>();
        }
        return autosaveByUser.get(username);
    }

    @Override
    public void saveDraft(String username, List<String> itemIds) {
        autosaveByUser.put(username, new ArrayList<>(itemIds));
    }

    @Override
    public List<ClothingItems> getAutosaveItems(String username) {
        List<ClothingItems> result = new ArrayList<>();
        for (String id : getAutosaveIds(username)) {
            if (items.containsKey(id)) {
                result.add(items.get(id));
            }
        }
        return result;
    }
}
