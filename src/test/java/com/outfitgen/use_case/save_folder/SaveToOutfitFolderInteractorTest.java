package com.outfitgen.use_case.save_folder;

import com.outfitgen.data_access.InMemoryFolderDataAccessObject;
import com.outfitgen.entity.*;
import com.outfitgen.use_case.save_to_folder.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SaveToOutfitFolderInteractorTest implements SaveToFolderOutputBoundary {

    private SaveToFolderOutputData success;
    private String fail;

    private InMemoryFolderDataAccessObject folderRepository;
    private SaveToFolderInteractor interactor;

    private List<String> itemIds;

    @BeforeEach
    void setUp() {
        folderRepository = new InMemoryFolderDataAccessObject();

        interactor = new SaveToFolderInteractor(
                folderRepository,
                this,
                new FolderFactory()
        );

        success = null;
        fail = null;

        // Create clothing items.
        ClothingItems top = item("T1", "Top", 60);
        ClothingItems bottom = item("B1", "Bottom", 40);

        // Register items in the repository.
        folderRepository.addItem(top);
        folderRepository.addItem(bottom);

        itemIds = List.of("T1", "B1");
    }

    @Test
    void successTest() {
        interactor.execute(new SaveToFolderInputData(
                "Date night",
                "Dinner outfits",
                itemIds
        ));

        assertNull(fail);
        assertNotNull(success);

        assertEquals("Date night", success.getFolderName());
        assertEquals("Dinner outfits", success.getDescription());
        assertEquals(1, success.getOutfitCount());

        OutfitFolder savedOutfitFolder = folderRepository.getFolder("Date night");

        assertNotNull(savedOutfitFolder);

        Outfit savedOutfit = savedOutfitFolder.getOutfitList().get(0);

        assertEquals(2, savedOutfit.getItems().size());
        assertEquals("T1", savedOutfit.getItems().get(0).getId());
        assertEquals("B1", savedOutfit.getItems().get(1).getId());
    }

    @Test
    void folderIsSavedTest() {
        interactor.execute(new SaveToFolderInputData(
                "Date night",
                "Dinner outfits",
                itemIds
        ));

        assertNull(fail);
        assertNotNull(success);

        assertTrue(folderRepository.folderExistsByName("Date night"));

        final OutfitFolder saved = folderRepository.getFolder("Date night");

        assertEquals("Date night", saved.getFolderName());
        assertEquals("Dinner outfits", saved.getDescription());
        assertEquals(1, saved.getOutfitList().size());

        assertEquals(
                100.0,
                saved.getOutfitList().get(0).getTotalCost(),
                0.001
        );
    }

    @Test
    void saveOutfitsOneAtATimeTest() {
        ClothingItems dress = item("D1", "Dress", 80);

        folderRepository.addItem(dress);

        interactor.execute(new SaveToFolderInputData("Summer", "Hot days", itemIds));

        assertNull(fail);
        assertNotNull(success);
        assertEquals(1, folderRepository.getFolder("Summer").getOutfitList().size());

        success = null;
        fail = null;

        interactor.addToExistingFolder(new AddToFolderInputData("Summer", List.of("D1")));
        assertNull(fail);
        assertNotNull(success);
        assertEquals(2, folderRepository.getFolder("Summer").getOutfitList().size());

    }

    @Test
    void emptyOutfitListTest() {
        interactor.execute(new SaveToFolderInputData(
                "Empty",
                "Nothing yet",
                List.of()
        ));

        assertNull(fail);
        assertNotNull(success);
        assertEquals(0, success.getOutfitCount());
        assertTrue(folderRepository.folderExistsByName("Empty"));
    }

    @Test
    void emptyFolderNameTest() {
        interactor.execute(new SaveToFolderInputData(
                "",
                "No name",
                itemIds
        ));

        assertNull(success);
        assertEquals("Folder name cannot be empty.", fail);
        assertFalse(folderRepository.folderExistsByName(""));
    }

    @Test
    void blankFolderNameTest() {
        interactor.execute(new SaveToFolderInputData(
                "   ",
                "Only spaces",
                itemIds
        ));

        assertNull(success);
        assertEquals("Folder name cannot be empty.", fail);
        assertFalse(folderRepository.folderExistsByName("   "));
    }

    @Test
    void nullFolderNameTest() {
        interactor.execute(new SaveToFolderInputData(
                null,
                "No name",
                itemIds
        ));

        assertNull(success);
        assertEquals("Folder name cannot be empty.", fail);
    }

    @Test
    void duplicateFolderNameTest() {
        folderRepository.save(new OutfitFolder(
                "Gym",
                "Original",
                new ArrayList<>()
        ));

        interactor.execute(new SaveToFolderInputData(
                "Gym",
                "Replacement",
                itemIds
        ));

        assertNull(success);
        assertEquals("Gym: Folder already exists.", fail);
    }

    @Test
    void duplicateIsRejectedTest() {
        folderRepository.save(new OutfitFolder(
                "Gym",
                "Original",
                new ArrayList<>()
        ));

        interactor.execute(new SaveToFolderInputData(
                "Gym",
                "Replacement",
                itemIds
        ));

        assertNull(success);
        assertEquals("Gym: Folder already exists.", fail);

        final OutfitFolder existing = folderRepository.getFolder("Gym");

        assertEquals("Original", existing.getDescription());
        assertTrue(existing.getOutfitList().isEmpty());
    }

    @Test
    void savingTwiceWithSameNameTest() {
        interactor.execute(new SaveToFolderInputData(
                "School",
                "University outfit",
                itemIds
        ));

        assertNull(fail);
        assertNotNull(success);

        // Reset the recorded presenter results.
        success = null;
        fail = null;

        interactor.execute(new SaveToFolderInputData(
                "School",
                "Another try",
                itemIds
        ));

        assertNull(success);
        assertEquals("School: Folder already exists.", fail);

        assertEquals(
                "University outfit",
                folderRepository.getFolder("School").getDescription()
        );
    }

    @Test
    void differentNamesTest() {
        interactor.execute(new SaveToFolderInputData("School", "University outfit", itemIds));

        assertNull(fail);
        assertNotNull(success);

        success = null;
        fail = null;

        interactor.execute(new SaveToFolderInputData("Gym", "Workout outfit", itemIds));

        assertNull(fail);
        assertNotNull(success);

        assertTrue(folderRepository.folderExistsByName("School"));
        assertTrue(folderRepository.folderExistsByName("Gym"));
    }

    @Test
    void folderNameIsCaseSensitiveTest() {
        folderRepository.save(new OutfitFolder("Gym", "Original", new ArrayList<>()));

        interactor.execute(new SaveToFolderInputData("gym", "Lowercase", itemIds));

        assertNull(fail);
        assertNotNull(success);
        assertTrue(folderRepository.folderExistsByName("gym"));
    }

    @Test
    void invalidClothingItemInNewFolderTest() {

        interactor.execute(new SaveToFolderInputData("Invalid", "Invalid outfit", List.of("invalid-id")));

        assertNull(success);
        assertEquals("One or more of the items couldnt be found.", fail);
        assertFalse(folderRepository.folderExistsByName("Invalid"));
    }

    @Test
    void addToExistingFolderSuccessTest() {
        ClothingItems top = item("1", "Top", 20.0);
        ClothingItems bottom = item("2", "Bottom", 30.0);
        ClothingItems shoes = item("3", "Shoes", 40.0);

        folderRepository.addItem(top);
        folderRepository.addItem(bottom);
        folderRepository.addItem(shoes);

        OutfitFolder outfitFolder = new OutfitFolder("Casual Outfits", "My outfits", new ArrayList<>());

        folderRepository.save(outfitFolder);

        interactor.addToExistingFolder(new AddToFolderInputData("Casual Outfits", List.of("1", "2", "3")));

        assertNotNull(success);
        assertNull(fail);

        OutfitFolder savedOutfitFolder =
                folderRepository.getFolder("Casual Outfits");

        assertEquals(1, savedOutfitFolder.getOutfitList().size());

        Outfit savedOutfit = savedOutfitFolder.getOutfitList().get(0);

        assertEquals(3, savedOutfit.getItems().size());
        assertEquals(90.0, savedOutfit.getTotalCost(), 0.001);

        assertNotNull(savedOutfit.getId());
        assertFalse(savedOutfit.getId().isBlank());
    }

    @Test
    void addToNonexistentFolderTest() {
        interactor.addToExistingFolder(new AddToFolderInputData("Nonexistent Folder", List.of("1")));

        assertNull(success);

        assertEquals(
                "Nonexistent Folder: Folder does not exist.",
                fail
        );
    }

    @Test
    void addToBlankFolderNameTest() {
        interactor.addToExistingFolder(new AddToFolderInputData("", List.of("1")));

        assertNull(success);
        assertEquals("Please choose a folder.", fail);
    }

    @Test
    void addEmptyOutfitTest() {
        OutfitFolder outfitFolder = new OutfitFolder("Casual Outfits", "My outfits", new ArrayList<>());

        folderRepository.save(outfitFolder);

        interactor.addToExistingFolder(new AddToFolderInputData("Casual Outfits", List.of()));

        assertNull(success);
        assertEquals("There is no outfit to save.", fail);

        assertTrue(folderRepository.getFolder("Casual Outfits").getOutfitList().isEmpty());
    }

    @Test
    void addInvalidClothingItemTest() {
        OutfitFolder outfitFolder = new OutfitFolder("Casual Outfits", "My outfits", new ArrayList<>()
        );

        folderRepository.save(outfitFolder);

        interactor.addToExistingFolder(new AddToFolderInputData("Casual Outfits", List.of("invalid-id")));

        assertNull(success);

        assertEquals("One or more of the items could not be found", fail
        );

        assertTrue(folderRepository.getFolder("Casual Outfits").getOutfitList().isEmpty()
        );
    }

    @Test
    void addDuplicateOutfitTest() {
        ClothingItems top = item("1", "Top", 20.0);
        ClothingItems bottom = item("2", "Bottom", 30.0);

        folderRepository.addItem(top);
        folderRepository.addItem(bottom);

        Outfit existingOutfit = new Outfit("O1", List.of(top, bottom));

        OutfitFolder outfitFolder = new OutfitFolder("Casual Outfits", "My outfits", new ArrayList<>(List.of(existingOutfit)));

        folderRepository.save(outfitFolder);

        interactor.addToExistingFolder(new AddToFolderInputData("Casual Outfits", List.of("1", "2")));

        assertNull(success);

        assertEquals("The outfit is already saved in this folder.", fail);

        assertEquals(1, folderRepository.getFolder("Casual Outfits").getOutfitList().size()
        );
    }

    @Override
    public void prepareSuccessView(SaveToFolderOutputData outputData) {
        success = outputData;
    }

    @Override
    public void prepareFailView(String errorMessage) {
        fail = errorMessage;
    }

    private static ClothingItems item(String id, String type, double price) {

        return new ClothingItems(id, id + " name", type, "Casual", "Black", price, -10,
                30, "Store", "link", "image", "Women", List.of("Neutral"),
                false, false, false, true, "Base"
        );
    }
}