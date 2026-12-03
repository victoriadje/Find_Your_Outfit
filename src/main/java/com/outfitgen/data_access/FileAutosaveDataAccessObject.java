package com.outfitgen.data_access;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.use_case.browse_inventory.BrowseInventoryDataAccessInterface;
import com.outfitgen.use_case.login.LoginAutosaveDataAccessInterface;
import com.outfitgen.use_case.logout.LogoutAutosaveDataAccessInterface;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FileAutosaveDataAccessObject implements LogoutAutosaveDataAccessInterface,
        LoginAutosaveDataAccessInterface {
    private static final String HEADER = "username,itemIds";
    private final File csvFile;
    private final BrowseInventoryDataAccessInterface inventory;
    private final Map<String, List<String>> autosaveByUser = new LinkedHashMap<>();

    public FileAutosaveDataAccessObject(String csvPath, BrowseInventoryDataAccessInterface inventory) {
        csvFile = new File(csvPath);
        this.inventory = inventory;

        if (csvFile.length() == 0) {
            writeFile();
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(csvFile))) {
            reader.readLine(); // skip the header

            String row;
            while ((row = reader.readLine()) != null) {
                String[] columns = row.split(",", -1);
                List<String> ids = new ArrayList<>();
                if (!columns[1].isEmpty()) {
                    ids.addAll(Arrays.asList(columns[1].split("\\|")));
                }
                autosaveByUser.put(columns[0], ids);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void writeFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(csvFile))) {
            writer.write(HEADER);
            writer.newLine();
            for (String username : autosaveByUser.keySet()) {
                writer.write(username + "," + String.join("|", autosaveByUser.get(username)));
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void saveDraft(String username, List<String> itemIds) {
        autosaveByUser.put(username, new ArrayList<>(itemIds));
        writeFile();
    }

    @Override
    public List<ClothingItems> getAutosaveItems(String username) {
        List<ClothingItems> items = new ArrayList<>();
        if (!autosaveByUser.containsKey(username)) {
            return items;
        }
        for (String id : autosaveByUser.get(username)) {
            for (ClothingItems item : inventory.getAllItems()) {
                if (item.getId().equals(id)) {
                    items.add(item);
                }
            }
        }
        return items;
    }
}
