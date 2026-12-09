package com.outfitgen.use_case.browse_folders;

import com.outfitgen.interface_adapter.browse_folders.BrowseFoldersPresenter;
import com.outfitgen.interface_adapter.browse_folders.BrowseFoldersViewModel;
import com.outfitgen.interface_adapter.browse_folders.BrowsingDisplayData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BrowseFoldersPresenterTest {
    private BrowseFoldersPresenter presenter;
    private BrowseFoldersViewModel viewModel;

    @BeforeEach
    void setUp() {
        viewModel = new BrowseFoldersViewModel();
        presenter = new BrowseFoldersPresenter(viewModel);
    }

    @Test
    void prepareSuccessViewShowsFolderAndOutfit() {
        OutfitSummaryOutputData outfit =
                new OutfitSummaryOutputData(List.of("Shirt"), List.of(20.0), 20.0);
        FolderSummaryOutputData folder =
                new FolderSummaryOutputData("Summer", "Warm weather", List.of(outfit));

        presenter.prepareSuccessView(new BrowseFoldersOutputData(List.of(folder)));

        BrowsingDisplayData displayedFolder = viewModel.getState().getFolders().get(0);
        assertEquals("Summer", displayedFolder.getName());
        assertEquals("Warm weather", displayedFolder.getDescription());
        assertEquals("Outfit 1: Shirt ($20.00) | Total: $20.00",
                displayedFolder.getOutfits().get(0));
    }
}