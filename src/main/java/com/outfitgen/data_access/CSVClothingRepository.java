//created repository instead of paid API
//TODO: Should we change name for InMemoryClothingRepository?
package com.outfitgen.data_access;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.use_case.browse_inventory.BrowseInventoryDataAccessInterface;
import com.outfitgen.use_case.browse_inventory.ClothingLookupInterface;
import com.outfitgen.use_case.handpick_outfit.HandpickOutfitDataAccessInterface;
import com.outfitgen.use_case.recommend_fit.RecommendFitDataAccessInterface;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Reads the CSV clothing repository and creates ClothingItem objects
 */
public class CSVClothingRepository implements RecommendFitDataAccessInterface, BrowseInventoryDataAccessInterface,
        HandpickOutfitDataAccessInterface, ClothingLookupInterface {

    private final String filePath;

    public CSVClothingRepository(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public List<ClothingItems> getAllItems() {

        List<ClothingItems> clothingItems = new ArrayList<>();

        try (Reader reader = Files.newBufferedReader(Path.of(filePath));
        CSVParser parser = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .build()
                .parse(reader)) {

            for (CSVRecord record : parser) {

                ClothingItems item = new ClothingItems(record.get("id"),
                        record.get("name"),
                        record.get("type"),
                        record.get("style"),
                        record.get("color"),
                        Double.parseDouble(record.get("price")),
                        Double.parseDouble(record.get("minTempCelcius")),
                        Double.parseDouble(record.get("maxTempCelcius")),
                        record.get("storeName"),
                        record.get("itemLink"),
                        record.get("imageLink"),
                        record.get("gender"),
                        Arrays.asList(record.get("colorPalette").split("\\|")),
                        Boolean.parseBoolean(record.get("waterproof")),
                        Boolean.parseBoolean(record.get("windproof")),
                        Boolean.parseBoolean(record.get("snowSuitable")),
                        Boolean.parseBoolean(record.get("breathable")),
                        record.get("layer"));

                clothingItems.add(item);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Unable to read clothing database file", e);
        }
        return clothingItems;
    }

    @Override
    public ClothingItems getItemById(String id) {
        for (ClothingItems item : getAllItems()) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        return null;
    }
}
