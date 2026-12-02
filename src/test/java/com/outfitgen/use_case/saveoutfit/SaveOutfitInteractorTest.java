package com.outfitgen.use_case.saveoutfit;

import com.outfitgen.data_access.InMemorySavedOutfitDataAccessObject;
import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Outfit;
import com.outfitgen.use_case.save_outfit.SaveOutfitInputData;
import com.outfitgen.use_case.save_outfit.SaveOutfitInteractor;
import com.outfitgen.use_case.save_outfit.SaveOutfitOutputBoundary;
import com.outfitgen.use_case.save_outfit.SaveOutfitOutputData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SaveOutfitInteractorTest {

    //Presenter for testing: Records what interactor sends
    private static class OutputRecorder implements SaveOutfitOutputBoundary {
        SaveOutfitOutputData success;
        String fail;

        @Override
        public void prepareSuccessView(SaveOutfitOutputData outputData) {
            success = outputData;
        }

        @Override
        public void prepareFailView(String errorMessage) {
            fail = errorMessage;
        }
    }

    private static ClothingItems item(String id, String type, double price) {
        return new ClothingItems(id, id + " name", type, "Casual", "Black", price,-10,
                30, "Store", "link", "image", "Women",
                java.util.List.of("Neutral"), false, false, false, true,
                "Base");
    }

    private InMemorySavedOutfitDataAccessObject savedOutfit;
    private OutputRecorder recorder;
    private SaveOutfitInteractor interactor;
    private List<ClothingItems> fit;

    @BeforeEach
    void setUp() {
        savedOutfit = new InMemorySavedOutfitDataAccessObject();
        recorder = new OutputRecorder();
        interactor = new SaveOutfitInteractor(savedOutfit, recorder);

        fit = new ArrayList<>();
        fit.add(item("T1", "top", 20));
        fit.add(item("B1", "bottom", 30));
    }

    @Test
    void successTest() {
        SaveOutfitInputData inputData = new SaveOutfitInputData("Disha", "Date night", fit);

        interactor.execute(inputData);

        assertNull(recorder.fail);
        assertEquals("Date night", recorder.success.getOutfitName());
        assertTrue(savedOutfit.existsByName("Disha", "Date night"));
    }

    @Test
    void notLoggedInTest() {
        SaveOutfitInputData inputData = new SaveOutfitInputData("", "Date night", fit);

        interactor.execute(inputData);

        assertNull(recorder.success);
        assertEquals("Please log in to save an outfit.", recorder.fail);
    }

    @Test
    void noOutfitNameTest() {
        SaveOutfitInputData inputData = new SaveOutfitInputData("Victoria", "", fit);

        interactor.execute(inputData);

        assertNull(recorder.success);
        assertEquals("Please give your beautiful outfit a name.", recorder.fail);
    }

    @Test
    void commaTest() {
        SaveOutfitInputData inputData = new SaveOutfitInputData("Victoria", "Birthday, 2029", fit);

        interactor.execute(inputData);

        assertNull(recorder.success);
        assertEquals("Sorry! Outfit names cannot contain commas.", recorder.fail);
    }

    @Test
    void emptyOutfitTest() {
        SaveOutfitInputData inputData = new SaveOutfitInputData("Sufia", "Gym", new ArrayList<>());

        interactor.execute(inputData);

        assertNull(recorder.success);
        assertEquals("The outfit is empty.", recorder.fail);
    }

    @Test
    void missingBottomTest() {
        // List that holds outfit but no bottom for test case
        List<ClothingItems> top = new ArrayList<>();
        top.add(item("T1", "top", 20));

        SaveOutfitInputData inputData = new SaveOutfitInputData("Sufia", "Gym", top);

        interactor.execute(inputData);

        assertNull(recorder.success);
        assertEquals("An outfit needs to have at least a top and a bottom, or be a dress.", recorder.fail);
    }

    @Test
    void dressTest() {
        //Creating an outfit that only holds a dress
        List<ClothingItems> dress = new ArrayList<>();
        dress.add(item("D1", "Dress", 60));

        SaveOutfitInputData inputData = new SaveOutfitInputData("Sufia", "Party", dress);

        interactor.execute(inputData);

        assertNull(recorder.fail);
        assertNotNull(recorder.success);
    }

    @Test
    void duplicateNameTest() {
        // Victoria previously has a gym outfit saved
        savedOutfit.save("Victoria", "Gym", new Outfit(fit));

        SaveOutfitInputData inputData = new SaveOutfitInputData("Victoria", "Gym", fit);

        interactor.execute(inputData);

        assertNull(recorder.success);
        assertEquals("You have previously saved an outfit with this name.", recorder.fail);
    }

    @Test
    void sameNameDiffUserTest() {
        // Sufia is her own user and her outfit should not interrupt Victoria
        savedOutfit.save("Sufia", "Gym", new Outfit(fit));

        SaveOutfitInputData inputData = new SaveOutfitInputData("Victoria", "Gym", fit);

        interactor.execute(inputData);

        assertNull(recorder.fail);
        assertNotNull(recorder.success);
        assertTrue(savedOutfit.existsByName("Victoria", "Gym"));
    }
}
