package com.outfitgen.use_case.recommend_outfit;

import com.outfitgen.data_access.CSVClothingRepository;
import com.outfitgen.entity.ClothingItems;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TestCSV {
    @TempDir
    Path tempDir;
    @Test
    void testCSVFieldParsing() throws IOException {

        Path csvFile = tempDir.resolve("test_clothing.csv");

        String csvContent =
                "id,name,type,style,color,price,minTempCelcius,"
                        + "maxTempCelcius,storeName,itemLink,imageLink,"
                        + "gender,colorPalette,waterproof,windproof,"
                        + "snowSuitable,breathable,layer\n"
                        + "1000,Winter Jacket,Outerwear,Casual,Black,"
                        + "75.50,-30.0,10.0,Zara,"
                        + "https://store.com/jacket,"
                        + "https://store.com/jacket.jpg,"
                        + "Unisex,Neutral|Monochrome,"
                        + "true,true,true,false,Outer\n";

        Files.writeString(csvFile, csvContent);

        CSVClothingRepository repo =
                new CSVClothingRepository(csvFile.toString());

        List<ClothingItems> items = repo.getAllItems();

        assertNotNull(items);
        assertEquals(1, items.size());

        ClothingItems item = items.get(0);

        // Original fields.
        assertEquals("1000", item.getId());
        assertEquals("Winter Jacket", item.getName());
        assertEquals("Outerwear", item.getType());
        assertEquals("Casual", item.getStyle());
        assertEquals("Black", item.getColor());
        assertEquals(75.50, item.getPrice(), 0.001);
        assertEquals(-30.0, item.getMinTempCelcius(), 0.001);
        assertEquals(10.0, item.getMaxTempCelcius(), 0.001);
        assertEquals("Zara", item.getStoreName());

        assertEquals(
                "https://store.com/jacket",
                item.getItemLink()
        );

        assertEquals(
                "https://store.com/jacket.jpg",
                item.getImageLink()
        );

        // New fields.
        assertEquals("Unisex", item.getGender());

        assertEquals(
                List.of("Neutral", "Monochrome"),
                item.getColorPalettes()
        );

        assertTrue(item.isWaterproof());
        assertTrue(item.isWindproof());
        assertTrue(item.isSnowSuitable());
        assertFalse(item.isBreathable());

        assertEquals("Outer", item.getLayer());
    }
    @Test
    void testEmptyCSV() throws IOException {

        Path csvFile = tempDir.resolve("empty.csv");

        String header =
                "id,name,type,style,color,price,minTempCelcius,"
                        + "maxTempCelcius,storeName,itemLink,imageLink,"
                        + "gender,colorPalette,waterproof,windproof,"
                        + "snowSuitable,breathable,layer\n";

        Files.writeString(csvFile, header);

        CSVClothingRepository repo =
                new CSVClothingRepository(csvFile.toString());

        List<ClothingItems> items = repo.getAllItems();

        assertNotNull(items);
        assertTrue(items.isEmpty());
    }
}
