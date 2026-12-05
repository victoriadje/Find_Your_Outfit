package com.outfitgen.use_case.save_folder;

import com.outfitgen.data_access.InMemoryFolderDataAccessObject;
import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Folder;
import com.outfitgen.entity.FolderFactory;
import com.outfitgen.entity.Outfit;
import com.outfitgen.use_case.save_to_folder.SaveToFolderInputData;
import com.outfitgen.use_case.save_to_folder.SaveToFolderInteractor;
import com.outfitgen.use_case.save_to_folder.SaveToFolderOutputBoundary;
import com.outfitgen.use_case.save_to_folder.SaveToFolderOutputData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

// What the interactor sends to the presenter
class SaveToFolderInteractorTest implements SaveToFolderOutputBoundary {

    private SaveToFolderOutputData success;
    private String fail;
    private InMemoryFolderDataAccessObject folderRepository;
    private SaveToFolderInteractor interactor;
    private List<Outfit> outfits;
    private final Map<String, ClothingItems> items = new HashMap<>();

    @Override
    public void prepareSuccessView(SaveToFolderOutputData outputData) {
        success = outputData;
    }

    @Override
    public void prepareFailView(String errorMessage) {
        fail = errorMessage;
    }

    // Helper function that makes fake clothes to use in tests
    private static ClothingItems item(String id, String type, double price) {
        return new ClothingItems(id, id + " name", type, "Casual", "Black", price, -10,
                30, "Store", "link", "image", "Women",
                List.of("Neutral"), false, false, false, true,
                "Base");
    }

    @BeforeEach
    void setUp() {
        folderRepository = new InMemoryFolderDataAccessObject();
        interactor = new SaveToFolderInteractor(folderRepository, this, new FolderFactory());

        // One outfit made of a top and a bottom
        final List<ClothingItems> items = new ArrayList<>();
        items.add(item("T1", "top", 60));
        items.add(item("B1", "bottom", 40));
        outfits = new ArrayList<>();
        outfits.add(new Outfit(items));
    }

    @Test
    void successTest() {
        interactor.execute(new SaveToFolderInputData("Date night", "Dinner outfits", outfits));

        assertNull(fail);
        assertNotNull(success);
        assertEquals("Date night", success.getFolderName());
        assertEquals("Dinner outfits", success.getDescription());
        assertEquals(outfits, success.getOutfits());
    }

    @Test
    void folderIsSavedTest() {
        interactor.execute(new SaveToFolderInputData("Date night", "Dinner outfits", outfits));

        assertTrue(folderRepository.folderExistsByName("Date night"));
        final Folder saved = folderRepository.getFolder("Date night");
        assertEquals("Date night", saved.getFolderName());
        assertEquals("Dinner outfits", saved.getDescription());
        assertEquals(1, saved.getOutfitList().size());
        assertEquals(100.0, saved.getOutfitList().get(0).getTotalCost());
    }

    @Test
    void multipleOutfitsTest() {
        outfits.add(new Outfit(List.of(item("D1", "dress", 80))));

        interactor.execute(new SaveToFolderInputData("Summer", "Hot days", outfits));

        assertNull(fail);
        assertEquals(2, success.getOutfits().size());
        assertEquals(2, folderRepository.getFolder("Summer").getOutfitList().size());
    }

    @Test
    void emptyOutfitListTest() {
        interactor.execute(new SaveToFolderInputData("Empty", "Nothing yet", new ArrayList<>()));

        assertNull(fail);
        assertNotNull(success);
        assertTrue(success.getOutfits().isEmpty());
        assertTrue(folderRepository.folderExistsByName("Empty"));
    }

    @Test
    void emptyFolderNameTest() {
        interactor.execute(new SaveToFolderInputData("", "No name", outfits));

        assertNull(success);
        assertEquals("Folder name cannot be empty.", fail);
        assertFalse(folderRepository.folderExistsByName(""));
    }

    @Test
    void blankFolderNameTest() {
        interactor.execute(new SaveToFolderInputData("   ", "Only spaces", outfits));

        assertNull(success);
        assertEquals("Folder name cannot be empty.", fail);
        assertFalse(folderRepository.folderExistsByName("   "));
    }

    @Test
    void nullFolderNameTest() {
        interactor.execute(new SaveToFolderInputData(null, "No name", outfits));

        assertNull(success);
        assertEquals("Folder name cannot be empty.", fail);
    }

    @Test
    void duplicateFolderNameTest() {
        // A folder called "Gym" already exists, so a second one cannot use the same name
        folderRepository.save(new Folder("Gym", "Original", new ArrayList<>()));

        interactor.execute(new SaveToFolderInputData("Gym", "Replacement", outfits));

        assertNull(success);
        assertEquals("Gym: Folder already exists.", fail);
    }

    @Test
    void duplicateIsRejectedTest() {
        // attempt at adding a folder of the same name is not saved
        folderRepository.save(new Folder("Gym", "Original", new ArrayList<>()));
        interactor.execute(new SaveToFolderInputData("Gym", "Replacement", outfits));

        // The folder that was already there should be untouched
        final Folder existing = folderRepository.getFolder("Gym");
        assertEquals("Original", existing.getDescription());
        assertTrue(existing.getOutfitList().isEmpty());
    }

    @Test
    void savingTwiceWithSameNameTest() {
        interactor.execute(new SaveToFolderInputData("School", "University outfit", outfits));
        assertNull(fail);
        assertNotNull(success);

        // Clear what the presenter recorded, then try the same name again
        success = null;
        interactor.execute(new SaveToFolderInputData("School", "Another try", outfits));

        assertNull(success);
        assertEquals("School: Folder already exists.", fail);
        assertEquals("University outfit", folderRepository.getFolder("School").getDescription());
    }

    @Test
    void differentNamesTest() {
        interactor.execute(new SaveToFolderInputData("School", "University outfit", outfits));
        interactor.execute(new SaveToFolderInputData("Gym", "Workout outfit", outfits));

        assertNull(fail);
        assertTrue(folderRepository.folderExistsByName("School"));
        assertTrue(folderRepository.folderExistsByName("Gym"));
    }

    @Test
    void folderNameIsCaseSensitiveTest() {
        // Treat "gym" and "Gym" as different names
        folderRepository.save(new Folder("Gym", "Original", new ArrayList<>()));

        interactor.execute(new SaveToFolderInputData("gym", "Lowercase", outfits));

        assertNull(fail);
        assertNotNull(success);
        assertTrue(folderRepository.folderExistsByName("gym"));
    }
}