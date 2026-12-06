package com.outfitgen.data_access;
import com.outfitgen.use_case.browse_inventory.ClothingLookupInterface;
import com.outfitgen.use_case.recommend_fit.RecommendFitDataAccessInterface;
import com.outfitgen.use_case.save_to_folder.SaveToFolderDataAccessInterface;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Folder;
import com.outfitgen.entity.FolderFactory;
import com.outfitgen.entity.Outfit;
//import com.outfitgen.use_case.recommend_fit.RecommendFitDataAccessInterface;
import com.outfitgen.entity.ClothingItems;
import com.outfitgen.use_case.view_folders.ViewFoldersDataAccessInterface;

public class FileFolderDataAccessObject implements SaveToFolderDataAccessInterface, ViewFoldersDataAccessInterface {

    private static final String HEADER = "folderName,description,outfits";

    private final File csvFile;
    private final Map<String, Integer> headers = new LinkedHashMap<>();
    private final Map<String, Folder> folders = new HashMap<>();
//    private final Map<String, ClothingItems> itemsById = new HashMap<>();
    private final ClothingLookupInterface clothingLookup;

    /**
     * For saving to and reading from a local file.
     * @param csvPath the path of the file to save to
     * @param folderFactory factory for creating folder objects
     * @param clothingLookup used to turn saved item ids back into clothing items     * @throws RuntimeException if there is an IOException when accessing the file
     */
    public FileFolderDataAccessObject(String csvPath,
                                      FolderFactory folderFactory,
                                      ClothingLookupInterface clothingLookup){

        this.clothingLookup = clothingLookup;
        csvFile = new File(csvPath);

//        for (ClothingItems item : clothingDAO.getAllItems()) {
//            itemsById.put(item.getId(), item);
//        }

        headers.put("folderName", 0);
        headers.put("description", 1);
        headers.put("outfits", 2);

        if (csvFile.length() == 0) {
            save();
        }
        else {

            try (BufferedReader reader = new BufferedReader(new FileReader(csvFile))) {
                final String header = reader.readLine();

                if (!header.equals(HEADER)) {
                    throw new RuntimeException(String.format("header should be%n: %s%n but was:%n%s", HEADER, header));
                }

                String row;
                while ((row = reader.readLine()) != null) {
                    final String[] col = row.split(",", -1);
                    final String folderName = col[headers.get("folderName")];
                    final String description = col[headers.get("description")];
                    final String outfitText = col[headers.get("outfits")];

                    final List<Outfit> outfits = new ArrayList<>();
                    if (!outfitText.isBlank()) {
                        for (String outfitIds : outfitText.split(";")) {
                            final List<ClothingItems> items = new ArrayList<>();
                            for (String id : outfitIds.split("\\|")) {
//                                if (itemsById.containsKey(id)) {
//                                    items.add(itemsById.get(id));
//                                }
                                final ClothingItems item = clothingLookup.getItemById(id);
                                    if (item != null) {
                                        items.add(item);
                                    }
                            }
                            outfits.add(new Outfit(items));
                        }
                    }

                    final Folder folder = folderFactory.create(folderName, description, outfits);
                    folders.put(folderName, folder);
                }
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }

    }
    @Override
    public ClothingItems getItemById(String id) {
//        return itemsById.get(id);}
        return clothingLookup.getItemById(id);}

    private void save() {
        final BufferedWriter writer;
        try {
            writer = new BufferedWriter(new FileWriter(csvFile));
            writer.write(String.join(",", headers.keySet()));
            writer.newLine();

            for (Folder folder : folders.values()) {
                final List<String> outfitTexts = new ArrayList<>();
                for (Outfit outfit : folder.getOutfitList()) {
                    final List<String> ids = new ArrayList<>();
                    for (ClothingItems item : outfit.getItems()) {
                        ids.add(item.getId());
                    }
                    outfitTexts.add(String.join("|", ids));
                }

                final String line = String.format("%s,%s,%s",
                        folder.getFolderName().replace(",", " "),
                        folder.getDescription() == null ? "" : folder.getDescription().replace(",", " "),
                        String.join(";", outfitTexts));
                writer.write(line);
                writer.newLine();
            }

            writer.close();

        }
        catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public void save(Folder folder) {
        folders.put(folder.getFolderName(), folder);
        this.save();
    }

    @Override
    public List<Folder> getAllFolders() {
        return new ArrayList<>(folders.values());
    }

    @Override
    public Folder getFolder(String folderName) {
        return folders.get(folderName);
    }

    @Override
    public boolean folderExistsByName(String folderName) {
        return folders.containsKey(folderName);
    }


}
