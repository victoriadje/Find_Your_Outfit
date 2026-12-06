package com.outfitgen.use_case.recommend_fit.strategy;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Outfit;
import com.outfitgen.entity.WeatherData;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CheapestOutfitStrategyTest {

    private final CheapestFitStrategy strategy = new CheapestFitStrategy();

    private final WeatherData weather = new WeatherData(
            "Toronto",
            20.0,
            20.0,
            0.0,
            0.0,
            10.0,
            "Sunny"
    );

    private ClothingItems createItem(String id, String type, double price) {
        return new ClothingItems(
                id,
                id,
                type,
                "Casual",
                "Black",
                price,
                10.0,
                30.0,
                "Test Store",
                "",
                "",
                "Unisex",
                List.of("Neutral"),
                true,
                true,
                true,
                true,
                "Base"
        );
    }

    private List<ClothingItems> createInventory() {
        return List.of(
                createItem("Top1", "Top", 10),
                createItem("Top2", "Top", 30),
                createItem("Bottom1", "Bottom", 20),
                createItem("Bottom2", "Bottom", 40),
                createItem("Shoes1", "Shoes", 30),
                createItem("Shoes2", "Shoes", 50)
        );
    }

    @Test
    void selectsCheapestOutfit() {

        Outfit outfit = strategy.generate(createInventory(), weather, 100.0);

        assertNotNull(outfit);
        assertEquals(3, outfit.getItems().size());
        assertEquals(60.0, outfit.getTotalCost(), 0.001);

        assertEquals("Top1", outfit.getItems().get(0).getId());
        assertEquals("Bottom1", outfit.getItems().get(1).getId());
        assertEquals("Shoes1", outfit.getItems().get(2).getId());
    }

    @Test
    void insufficientBudget() {

        Outfit outfit = strategy.generate(createInventory(), weather, 50.0);

        assertNull(outfit);
    }

    @Test
    void exactBudget() {

        Outfit outfit = strategy.generate(createInventory(), weather, 60.0);

        assertNotNull(outfit);
        assertEquals(60.0, outfit.getTotalCost(), 0.001);
    }

    @Test
    void noBudget() {

        Outfit outfit = strategy.generate(createInventory(), weather, null);

        assertNotNull(outfit);
        assertEquals(60.0, outfit.getTotalCost(), 0.001);
    }

    @Test
    void missingCategory() {

        List<ClothingItems> inventory = List.of(
                createItem("Top1", "Top", 10),
                createItem("Bottom1", "Bottom", 20)
        );

        Outfit outfit = strategy.generate(inventory, weather, 100.0);

        assertNull(outfit);
    }
}