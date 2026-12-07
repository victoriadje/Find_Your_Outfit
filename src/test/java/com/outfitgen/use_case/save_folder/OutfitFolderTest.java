package com.outfitgen.use_case.save_folder;

import com.outfitgen.entity.OutfitFolder;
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
public class OutfitFolderTest {
    private FolderFactory factory;
    private Outfit outfitOne;
    private Outfit outfitTwo;
    private List<Outfit> outfits;
    private OutfitFolder outfitFolder;

    @BeforeEach
    public void setUp() {
        factory = new FolderFactory();
        outfitOne = new Outfit("O1", new ArrayList<>());
        outfitTwo = new Outfit("O2", new ArrayList<>());
        outfits = new ArrayList<>();
        outfits.add(outfitOne);
        outfitFolder = new OutfitFolder("Date night", "Dinner outfits", outfits);
    }

    // Test getter method
    @Test
    void testConstructorStoresFields() {
        assertEquals("Date night", outfitFolder.getFolderName());
        assertEquals("Dinner outfits", outfitFolder.getDescription());
        assertEquals(1, outfitFolder.getOutfitList().size());
        assertSame(outfitOne, outfitFolder.getOutfitList().get(0));
    }

    @Test
    void testEmptyNameThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new OutfitFolder("", "No name", new ArrayList<>()));

        assertEquals("Folder name cannot be empty", error.getMessage());
    }

    @Test
    void testBlankNameIsAccepted() {
        // Current behaviour: only "" is rejected by the entity.
        // Blank names are caught earlier, by SaveToFolderInteractor.
        OutfitFolder blank = new OutfitFolder("   ", "Only spaces", new ArrayList<>());

        assertEquals("   ", blank.getFolderName());
    }

    @Test
    void testNullNameIsAccepted() {
        // Current behaviour: the entity does not reject null either (the interactor does).
        OutfitFolder unnamed = new OutfitFolder(null, "No name", new ArrayList<>());

        assertNull(unnamed.getFolderName());
    }

    @Test
    void testNullDescriptionIsAccepted() {
        OutfitFolder noDescription = new OutfitFolder("Gym", null, new ArrayList<>());

        assertNull(noDescription.getDescription());
    }

    @Test
    void testEmptyOutfitList() {
        OutfitFolder empty = new OutfitFolder("Gym", "Workout looks", new ArrayList<>());

        assertNotNull(empty.getOutfitList());
        assertTrue(empty.getOutfitList().isEmpty());
    }

    // Tests for adding/removing outfits
    @Test
    void testAddOutfit() {
        outfitFolder.addOutfit(outfitTwo);

        assertEquals(2, outfitFolder.getOutfitList().size());
        assertSame(outfitTwo, outfitFolder.getOutfitList().get(1));
    }

    @Test
    void testAddSameOutfitTwice() {
        // The list allows duplicates, so the same outfit is stored twice.
        outfitFolder.addOutfit(outfitOne);

        assertEquals(2, outfitFolder.getOutfitList().size());
    }

    @Test
    void testAddOutfitChangesTheListThatWasPassedIn() {
        // The folder keeps the caller's list rather than a copy.
        outfitFolder.addOutfit(outfitTwo);

        assertEquals(2, outfits.size());
    }

    @Test
    void testRemoveOutfit() {
        outfitFolder.removeOutfit(outfitOne);

        assertTrue(outfitFolder.getOutfitList().isEmpty());
    }

    @Test
    void testRemoveOutfitThatIsNotInTheFolder() {
        outfitFolder.removeOutfit(outfitTwo);

        assertEquals(1, outfitFolder.getOutfitList().size());
        assertSame(outfitOne, outfitFolder.getOutfitList().get(0));
    }

    @Test
    void testRemoveOnlyRemovesTheGivenOutfit() {
        outfitFolder.addOutfit(outfitTwo);

        outfitFolder.removeOutfit(outfitOne);

        assertEquals(1, outfitFolder.getOutfitList().size());
        assertSame(outfitTwo, outfitFolder.getOutfitList().get(0));
    }

    // Tests for setters
    @Test
    void testSetFolderName() {
        outfitFolder.setFolderName("Brunch");

        assertEquals("Brunch", outfitFolder.getFolderName());
    }

    @Test
    void testSetFolderNameToEmptyIsAllowed() {
        // Current behaviour: unlike the constructor, the setter does not check for "".
        outfitFolder.setFolderName("");

        assertEquals("", outfitFolder.getFolderName());
    }

    @Test
    void testSetFolderDescription() {
        outfitFolder.setFolderDescription("Brunch looks");

        assertEquals("Brunch looks", outfitFolder.getDescription());
    }

    // Tests on FolderFactory

    @Test
    void testFactoryCreate() {
        OutfitFolder created = factory.create("Gym", "Workout looks", outfits);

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
        OutfitFolder first = factory.create("Gym", "Workout looks", new ArrayList<>());
        OutfitFolder second = factory.create("Gym", "Workout looks", new ArrayList<>());

        assertNotSame(first, second);
    }
}