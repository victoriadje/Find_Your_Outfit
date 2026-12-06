package com.outfitgen.use_case.save_folder;

import com.outfitgen.entity.Folder;
import com.outfitgen.entity.FolderFactory;
import com.outfitgen.entity.Outfit;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Folder entity and the FolderFactory that creates it.
 * Entities do not depend on the rest of the program, so nothing needs to be faked.
 */
public class FolderTest {
    private FolderFactory factory;
    private Outfit outfitOne;
    private Outfit outfitTwo;
    private List<Outfit> outfits;
    private Folder folder;

    @BeforeEach
    public void setUp() {
        factory = new FolderFactory();
        outfitOne = new Outfit("O1", new ArrayList<>());
        outfitTwo = new Outfit("O2", new ArrayList<>());
        outfits = new ArrayList<>();
        outfits.add(outfitOne);
        folder = new Folder("Date night", "Dinner outfits", outfits);
    }

    // Test getter method
    @Test
    void testConstructorStoresFields() {
        assertEquals("Date night", folder.getFolderName());
        assertEquals("Dinner outfits", folder.getDescription());
        assertEquals(1, folder.getOutfitList().size());
        assertSame(outfitOne, folder.getOutfitList().get(0));
    }

    @Test
    void testEmptyNameThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Folder("", "No name", new ArrayList<>()));

        assertEquals("Folder name cannot be empty", error.getMessage());
    }

    @Test
    void testBlankNameIsAccepted() {
        // Current behaviour: only "" is rejected by the entity.
        // Blank names are caught earlier, by SaveToFolderInteractor.
        Folder blank = new Folder("   ", "Only spaces", new ArrayList<>());

        assertEquals("   ", blank.getFolderName());
    }

    @Test
    void testNullNameIsAccepted() {
        // Current behaviour: the entity does not reject null either (the interactor does).
        Folder unnamed = new Folder(null, "No name", new ArrayList<>());

        assertNull(unnamed.getFolderName());
    }

    @Test
    void testNullDescriptionIsAccepted() {
        Folder noDescription = new Folder("Gym", null, new ArrayList<>());

        assertNull(noDescription.getDescription());
    }

    @Test
    void testEmptyOutfitList() {
        Folder empty = new Folder("Gym", "Workout looks", new ArrayList<>());

        assertNotNull(empty.getOutfitList());
        assertTrue(empty.getOutfitList().isEmpty());
    }

    // Tests for adding/removing outfits
    @Test
    void testAddOutfit() {
        folder.addOutfit(outfitTwo);

        assertEquals(2, folder.getOutfitList().size());
        assertSame(outfitTwo, folder.getOutfitList().get(1));
    }

    @Test
    void testAddSameOutfitTwice() {
        // The list allows duplicates, so the same outfit is stored twice.
        folder.addOutfit(outfitOne);

        assertEquals(2, folder.getOutfitList().size());
    }

    @Test
    void testAddOutfitChangesTheListThatWasPassedIn() {
        // The folder keeps the caller's list rather than a copy.
        folder.addOutfit(outfitTwo);

        assertEquals(2, outfits.size());
    }

    @Test
    void testRemoveOutfit() {
        folder.removeOutfit(outfitOne);

        assertTrue(folder.getOutfitList().isEmpty());
    }

    @Test
    void testRemoveOutfitThatIsNotInTheFolder() {
        folder.removeOutfit(outfitTwo);

        assertEquals(1, folder.getOutfitList().size());
        assertSame(outfitOne, folder.getOutfitList().get(0));
    }

    @Test
    void testRemoveOnlyRemovesTheGivenOutfit() {
        folder.addOutfit(outfitTwo);

        folder.removeOutfit(outfitOne);

        assertEquals(1, folder.getOutfitList().size());
        assertSame(outfitTwo, folder.getOutfitList().get(0));
    }

    // Tests for setters
    @Test
    void testSetFolderName() {
        folder.setFolderName("Brunch");

        assertEquals("Brunch", folder.getFolderName());
    }

    @Test
    void testSetFolderNameToEmptyIsAllowed() {
        // Current behaviour: unlike the constructor, the setter does not check for "".
        folder.setFolderName("");

        assertEquals("", folder.getFolderName());
    }

    @Test
    void testSetFolderDescription() {
        folder.setFolderDescription("Brunch looks");

        assertEquals("Brunch looks", folder.getDescription());
    }

    // Tests on FolderFactory

    @Test
    void testFactoryCreate() {
        Folder created = factory.create("Gym", "Workout looks", outfits);

        assertEquals("Gym", created.getFolderName());
        assertEquals("Workout looks", created.getDescription());
        assertSame(outfits, created.getOutfitList());
    }

    @Test
    void testFactoryCreateEmptyNameThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> factory.create("", "No name", new ArrayList<>()));
    }

    @Test
    void testFactoryCreatesNewFolderEachTime() {
        Folder first = factory.create("Gym", "Workout looks", new ArrayList<>());
        Folder second = factory.create("Gym", "Workout looks", new ArrayList<>());

        assertNotSame(first, second);
    }
}