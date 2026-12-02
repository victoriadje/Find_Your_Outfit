package com.outfitgen.data_access;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Outfit;
import com.outfitgen.use_case.browse_inventory.BrowseInventoryDataAccessInterface;
import com.outfitgen.use_case.save_outfit.SaveOutfitDataAccessInterface;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * CSV file so outfits are kept after the program closes.
 * Structure: username,outfitName,itemIds (Ids separated by a "|")
 */
public class FileSavedOutfitDataAccessObject implements SaveOutfitDataAccessInterface {
    private static final String HEADER = "username,outfitName,itemIds";
    private final File csvFile;
    private final BrowseInventoryDataAccessInterface inventory;
    private final Map<String, Map<String, Outfit>> outfitsByUser = new LinkedHashMap<>();

    /**
     * Create a CSV file if new and then loads saved outfits from the file if it previously had outfits
     * @param csvPath the file to save to
     * @param inventory used to turn saved item ids back into clothing items
     */
    public FileSavedOutfitDataAccessObject(String csvPath, BrowseInventoryDataAccessInterface inventory, BrowseInventoryDataAccessInterface inventory1) {
        csvFile = new File(csvPath);
        this.inventory = inventory1;

        if (csvFile.length() == 0) {
            writeFile();
            return;
        }

        // Quick look up: item id -> clothing item
        Map<String, ClothingItems> itemsById = new HashMap<>();
        for (ClothingItems item : inventory.getAllItems()) {
            itemsById.put(item.getId(), item);
        }

        // Read each row and rebuild the outfit
        try (BufferedReader reader = new BufferedReader(new FileReader(csvFile))) {
            reader.readLine(); // skip the header

            String row;

            while ((row = reader.readLine()) != null) {
                String[] columns = row.split(",", -1);
                String username = columns[0];
                String outfitName = columns[1];

                List<ClothingItems> items = new ArrayList<>();
                for (String id : columns[2].split("\\|")) {
                    if (itemsById.containsKey(id)) {
                        items.add(itemsById.get(id));
                    }
                }
                outfitsByUser.putIfAbsent(username, new LinkedHashMap<>());
                outfitsByUser.get(username).put(outfitName, new Outfit(items));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // Rewrite the file with every outfit saved
    private void writeFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(csvFile))) {
            writer.write(HEADER);
            writer.newLine();

            for (String username : outfitsByUser.keySet()) {
                for (String outfitName : outfitsByUser.get(username).keySet()) {
                    List<String> ids = new ArrayList<>();
                    for (ClothingItems item : outfitsByUser.get(username).get(outfitName).getItems()) {
                        ids.add(item.getId());
                    }
                    writer.write(username + "," + outfitName + "," + String.join("|", ids));
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean existsByName(String username, String outfitName) {
        return outfitsByUser.containsKey(username) && outfitsByUser.get(username).containsKey(outfitName);
    }

    @Override
    public void save(String username, String outfitName, Outfit outfit) {
        outfitsByUser.putIfAbsent(username, new LinkedHashMap<>());
        outfitsByUser.get(username).put(outfitName, outfit);
        writeFile(); // saved to the file right away, so nothing is lost on log out
    }

    @Override
    public ClothingItems getItemById(String id) {
        for (ClothingItems item : inventory.getAllItems()) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        return null;
    }
}