package com.outfitgen.use_case.browse_folders;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Folder;
import com.outfitgen.entity.Outfit;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class BrowseFoldersInteractorTest {

    private static class FakeFolderDataAccess implements BrowseFoldersDataAccessInterface {
        private final List<Folder> folders;

        FakeFolderDataAccess(List<Folder> folders) {
            this.folders = folders;
        }

        @Override
        public List<Folder> getAllFolders() {
            return folders;
        }
    }

    private static class FakePresenter implements BrowseFoldersOutputBoundary {
        BrowseFoldersOutputData success;

        @Override
        public void prepareSuccessView(BrowseFoldersOutputData outputData) {
            success = outputData;
        }
    }

    @Test
    void executeReturnsFolderAndOutfitSummaries() {
        ClothingItems shirt = new ClothingItems(
                "1", "Shirt", "Top", "Casual", "Blue", 20.0,
                0, 30, "Store", "link", "image", "Unisex",
                List.of("Neutral"), false, false, false, true, "Base");

        Outfit outfit = new Outfit("outfit-1", List.of(shirt));
        Folder folder = new Folder("Summer", "Warm weather", List.of(outfit));

        FakeFolderDataAccess dataAccess = new FakeFolderDataAccess(List.of(folder));
        FakePresenter presenter = new FakePresenter();
        BrowseFoldersInteractor interactor = new BrowseFoldersInteractor(dataAccess, presenter);

        interactor.execute();

        assertNotNull(presenter.success);
        assertEquals(1, presenter.success.getFolders().size());
        assertEquals("Summer", presenter.success.getFolders().get(0).getName());
        assertEquals(List.of("Shirt"),
                presenter.success.getFolders().get(0).getOutfits().get(0).getItemNames());
    }
}