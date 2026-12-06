package com.outfitgen.use_case.recommend_fit;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Outfit;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OutfitTest {

    @Test
    void getTotalOutfitCost() {

        ClothingItems blackZaraTop = new ClothingItems(
                "1000", "Going out Top", "Top", "Casual", "Black", 15.66,
                17,
                35,
                "Zara",
                "https.",
                "https",
                "Women",
                List.of("Neutral", "Monochrome"),
                false,
                false,
                false,
                true,
                "Base");

        ClothingItems blackHMJeans = new ClothingItems(
                "2",
                "Black Baggy Jeans",
                "bottom",
                "casual",
                "Bottom",
                30.09,
                10.0, 30.0,
                "H&M", "https",
                "https",
                "Women",
                List.of("Neutral", "Monochrome"),
                false,
                false,
                false,
                true,
                "Base");

        Outfit newOutfit = new Outfit("1", Arrays.asList(blackZaraTop, blackHMJeans));
        assertEquals(45.75, newOutfit.getTotalCost(), 0.001);
    }
    @Test
    void getEmptyOutfitCost() {
        Outfit newOutfit = new Outfit("", Collections.emptyList());
        assertEquals(0, newOutfit.getTotalCost(), 0.001);
    }
}
