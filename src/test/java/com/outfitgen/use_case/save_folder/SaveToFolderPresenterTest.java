package com.outfitgen.use_case.save_folder;

import com.outfitgen.entity.Outfit;
import com.outfitgen.interface_adapter.save_preferences.SaveToFolderPresenter;
import com.outfitgen.interface_adapter.save_preferences.SaveToFolderState;
import com.outfitgen.interface_adapter.save_preferences.SaveToFolderViewModel;
import com.outfitgen.use_case.save_to_folder.SaveToFolderOutputData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class SaveToFolderPresenterTest {
    private SaveToFolderPresenter presenter;
    private SaveToFolderViewModel viewModel;

    @BeforeEach
    public void setUp() {
        viewModel = new SaveToFolderViewModel();
        presenter = new SaveToFolderPresenter(viewModel);
    }

    // Helper function that makes a list with the given number of empty outfits
    private static List<Outfit> outfits(int count) {
        final List<Outfit> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            list.add(new Outfit(new ArrayList<>()));
        }
        return list;
    }

    @Test
    void testPrepareSuccessView() {
        SaveToFolderOutputData outputData =
                new SaveToFolderOutputData("Date night", outfits(2), "Dinner outfits");

        presenter.prepareSuccessView(outputData);
        SaveToFolderState state = viewModel.getState();

        assertEquals("Saved folder \"Date night\" with 2 outfit(s): Dinner outfits", state.getMessage());
        assertNull(state.getError());
    }

    @Test
    void testPrepareSuccessViewSingleOutfit() {
        SaveToFolderOutputData outputData =
                new SaveToFolderOutputData("Gym", outfits(1), "Workout looks");

        presenter.prepareSuccessView(outputData);

        assertEquals("Saved folder \"Gym\" with 1 outfit(s): Workout looks", viewModel.getState().getMessage());
    }

    @Test
    void testPrepareSuccessViewNoOutfits() {
        SaveToFolderOutputData outputData =
                new SaveToFolderOutputData("Empty", outfits(0), "No description");

        presenter.prepareSuccessView(outputData);

        assertEquals("Saved folder \"Empty\" with 0 outfit(s): No description", viewModel.getState().getMessage());
    }

    @Test
    void testPrepareSuccessViewNullDescription() {
        SaveToFolderOutputData outputData =
                new SaveToFolderOutputData("Work", outfits(2), null);

        presenter.prepareSuccessView(outputData);
        SaveToFolderState state = viewModel.getState();

        // message should only display folder name
        assertEquals("Saved folder \"Work\" with 2 outfit(s)", state.getMessage());
        assertNull(state.getError());
    }

    @Test
    void testPrepareSuccessViewBlankDescription() {
        SaveToFolderOutputData outputData =
                new SaveToFolderOutputData("Work", outfits(2), "   ");

        presenter.prepareSuccessView(outputData);

        assertEquals("Saved folder \"Work\" with 2 outfit(s)", viewModel.getState().getMessage());
    }

    @Test
    void testPrepareSuccessViewClearsPreviousError() {
        presenter.prepareFailView("Folder name cannot be empty.");
        assertNotNull(viewModel.getState().getError());

        presenter.prepareSuccessView(new SaveToFolderOutputData("Work", outfits(1), "Office"));
        SaveToFolderState state = viewModel.getState();

        assertNull(state.getError());
        assertNotNull(state.getMessage());
    }

    @Test
    void testPrepareFailView() {
        presenter.prepareFailView("Gym: Folder already exists.");
        SaveToFolderState state = viewModel.getState();

        assertEquals("Gym: Folder already exists.", state.getError());
        assertNull(state.getMessage());
    }

    @Test
    void testPrepareFailViewClearsPreviousMessage() {
        presenter.prepareSuccessView(new SaveToFolderOutputData("Work", outfits(1), "Office"));
        assertNotNull(viewModel.getState().getMessage());

        presenter.prepareFailView("Folder name cannot be empty.");
        SaveToFolderState state = viewModel.getState();

        assertEquals("Folder name cannot be empty.", state.getError());
        assertNull(state.getMessage());
    }

    @Test
    void testSuccessNotifiesView() {
        // The view listens to the view model, so the presenter must fire a property change
        final List<String> fired = new ArrayList<>();
        viewModel.addPropertyChangeListener(event -> fired.add(event.getPropertyName()));

        presenter.prepareSuccessView(new SaveToFolderOutputData("Work", outfits(1), "Office"));

        assertEquals(List.of("state"), fired);
    }

    @Test
    void testFailNotifiesView() {
        final List<String> fired = new ArrayList<>();
        viewModel.addPropertyChangeListener(event -> fired.add(event.getPropertyName()));

        presenter.prepareFailView("Folder name cannot be empty.");

        assertEquals(List.of("state"), fired);
    }

    @Test
    void testInitialState() {
        // Before the presenter does anything, there is nothing to show
        SaveToFolderState state = viewModel.getState();

        assertNotNull(state);
        assertNull(state.getMessage());
        assertNull(state.getError());
    }
}