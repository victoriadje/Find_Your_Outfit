package com.outfitgen;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.use_case.handpick_outfit.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class HandpickOutfitInteractorTest {

    // Fake inventory for testing, items are put in with add
    private static class FakeInventory implements HandpickOutfitDataAccessInterface {
        Map<String, ClothingItems> items = new HashMap<>();

        void add(ClothingItems item) {
            items.put(item.getId(), item);
        }

        @Override
        public ClothingItems getItemById(String id) {
            return items.get(id);
        }
    }

    //Presenter for testing, records what interactor sends
    private static class OutputRecorder implements HandpickOutfitOutputBoundary {
        HandpickOutfitOutputData success;
        String fail;

        @Override
        public void prepareSuccessView(HandpickOutfitOutputData outputData) {
            success = outputData;
        }

        @Override
        public void prepareFailView(String errorMessage) {
            fail = errorMessage;
        }
    }

    // Helper function makes fake clothes for the testing
    private static ClothingItems item(String id, String type, double price) {
        return new ClothingItems(id, id + " name", type, "Casual", "Black", price, -10,
                30, "Store", "link", "image", "Women",
                List.of("Neutral"), false, false, false, true,
                "Base");
    }

    private FakeInventory inventory;
    private OutputRecorder recorder;
    private HandpickOutfitInteractor interactor;

    @BeforeEach
    void setUp() {
        inventory = new FakeInventory();
        recorder = new OutputRecorder();
        interactor = new HandpickOutfitInteractor(inventory, recorder);

        inventory.add(item("T1", "Top", 20));
        inventory.add(item("T2", "Top", 30));
        inventory.add(item("B1", "Bottom", 40));
        inventory.add(item("B2", "Bottom", 50));
        inventory.add(item("S1", "Shoes", 60));
        inventory.add(item("S2", "Shoes", 70));
        inventory.add(item("D1", "Dress", 80));
        inventory.add(item("O1", "Outerwear", 90));
        inventory.add(item("A1", "Accessory", 10));
    }

    @Test
    void addFirstItemTest() {
        interactor.addItem(new HandpickOutfitInputData(new ArrayList<>(), "T1"));

        assertNull(recorder.fail);
        assertEquals(1, recorder.success.getItems().size());
        assertEquals("T1", recorder.success.getItems().get(0).getId());
        assertEquals("T1 name", recorder.success.getChangedItemName());
        assertTrue(recorder.success.wasAdded());
    }

    @Test
    void addKeepsItemsAlreadyPickedTest() {
        interactor.addItem(new HandpickOutfitInputData(List.of("T1", "B1"), "S1"));

        assertNull(recorder.fail);
        assertEquals(3, recorder.success.getItems().size());
        assertEquals("S1", recorder.success.getItems().get(2).getId());
    }

    @Test
    void addWithNullCurrentItemsTest() {
        interactor.addItem(new HandpickOutfitInputData(null, "T1"));

        assertNull(recorder.fail);
        assertEquals(1, recorder.success.getItems().size());
    }

    @Test
    void addNothingTest() {
        interactor.addItem(new HandpickOutfitInputData(List.of("T1"), ""));

        assertNull(recorder.success);
        assertEquals("Please choose an item to add.", recorder.fail);
    }

    @Test
    void addNullItemTest() {
        interactor.addItem(new HandpickOutfitInputData(List.of("T1"), null));

        assertNull(recorder.success);
        assertEquals("Please choose an item to add.", recorder.fail);
    }

    @Test
    void addItemNotFoundTest() {
        interactor.addItem(new HandpickOutfitInputData(List.of("T1"), "Dance"));

        assertNull(recorder.success);
        assertEquals("Sorry! One of the items could not be found.", recorder.fail);
    }

    @Test
    void addWhenPickedItemNotFoundTest() {
        // One of the items already picked is no longer in the inventory
        interactor.addItem(new HandpickOutfitInputData(List.of("Dance"), "T1"));

        assertNull(recorder.success);
        assertEquals("Sorry! One of the items could not be found.", recorder.fail);
    }

    @Test
    void addDuplicateItemTest() {
        interactor.addItem(new HandpickOutfitInputData(List.of("T1"), "T1"));

        assertNull(recorder.success);
        assertEquals("That item is already in your outfit.", recorder.fail);
    }

    @Test
    void secondBottomTest() {
        interactor.addItem(new HandpickOutfitInputData(List.of("T1", "B1"), "B2"));

        assertNull(recorder.success);
        assertEquals("Your outfit already has a bottom item. Remove it before adding another.", recorder.fail);
    }

    @Test
    void secondShoesTest() {
        interactor.addItem(new HandpickOutfitInputData(List.of("S1"), "S2"));

        assertNull(recorder.success);
        assertEquals("Your outfit already has a shoes item. Remove it before adding another.", recorder.fail);
    }

    @Test
    void secondDressTest() {
        inventory.add(item("D2", "Dress", 100));

        interactor.addItem(new HandpickOutfitInputData(List.of("D1"), "D2"));

        assertNull(recorder.success);
        assertEquals("Your outfit already has a dress item. Remove it before adding another.", recorder.fail);
    }

    @Test
    void layeringTopsIsAllowedTest() {
        // A top can be layered with another top
        interactor.addItem(new HandpickOutfitInputData(List.of("T1"), "T2"));

        assertNull(recorder.fail);
        assertEquals(2, recorder.success.getItems().size());
    }

    @Test
    void outerwearAndAccessoryAllowedTest() {
        interactor.addItem(new HandpickOutfitInputData(List.of("T1", "B1", "O1"), "A1"));

        assertNull(recorder.fail);
        assertEquals(4, recorder.success.getItems().size());
    }

    @Test
    void dressWithTopAllowedTest() {
        interactor.addItem(new HandpickOutfitInputData(List.of("T1"), "D1"));

        assertNull(recorder.fail);
        assertEquals(2, recorder.success.getItems().size());
    }

    @Test
    void typeIsNotCaseSensitiveTest() {
        // Inventory spelled the type in lower case
        inventory.add(item("B3", "bottom", 45));

        interactor.addItem(new HandpickOutfitInputData(List.of("B1"), "B3"));

        assertNull(recorder.success);
        assertNotNull(recorder.fail);
    }

    @Test
    void removeItemTest() {
        interactor.removeItem(new HandpickOutfitInputData(List.of("T1", "B1", "S1"), "B1"));

        assertNull(recorder.fail);
        assertEquals(2, recorder.success.getItems().size());
        assertEquals("T1", recorder.success.getItems().get(0).getId());
        assertEquals("S1", recorder.success.getItems().get(1).getId());
        assertEquals("B1 name", recorder.success.getChangedItemName());
        assertFalse(recorder.success.wasAdded());
    }

    @Test
    void removeLastItemTest() {
        interactor.removeItem(new HandpickOutfitInputData(List.of("T1"), "T1"));

        assertNull(recorder.fail);
        assertTrue(recorder.success.getItems().isEmpty());
    }

    @Test
    void removeItemNotInOutfitTest() {
        interactor.removeItem(new HandpickOutfitInputData(List.of("T1"), "B1"));

        assertNull(recorder.success);
        assertEquals("That item is not in your outfit.", recorder.fail);
    }

    @Test
    void removeFromEmptyOutfitTest() {
        interactor.removeItem(new HandpickOutfitInputData(new ArrayList<>(), "T1"));

        assertNull(recorder.success);
        assertEquals("That item is not in your outfit.", recorder.fail);
    }

    @Test
    void removeWhenPickedItemNotFoundTest() {
        interactor.removeItem(new HandpickOutfitInputData(List.of("Dance", "T1"), "T1"));

        assertNull(recorder.success);
        assertEquals("Sorry! One of the items could not be found.", recorder.fail);
    }

    @Test
    void removeThenAddDifferentBottomTest() {
        // Swapping a bottom: remove the old one first, then the new one is allowed
        interactor.removeItem(new HandpickOutfitInputData(List.of("T1", "B1"), "B1"));
        List<String> afterRemove = new ArrayList<>();
        for (HandpickOutfitItemOutputData picked : recorder.success.getItems()) {
            afterRemove.add(picked.getId());
        }

        interactor.addItem(new HandpickOutfitInputData(afterRemove, "B2"));

        assertEquals(2, recorder.success.getItems().size());
        assertEquals("B2", recorder.success.getItems().get(1).getId());
    }

    @Test
    void outputCarriesItemDetailsTest() {
        interactor.addItem(new HandpickOutfitInputData(new ArrayList<>(), "T1"));
        HandpickOutfitItemOutputData out = recorder.success.getItems().get(0);

        assertEquals("T1 name", out.getName());
        assertEquals("Top", out.getType());
        assertEquals("Casual", out.getStyle());
        assertEquals(20.0, out.getPrice());
        assertEquals("Store", out.getStoreName());
        assertEquals("image", out.getImageLink());
    }
}