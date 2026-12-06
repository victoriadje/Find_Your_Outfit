package com.outfitgen.interface_adapter.browse_folders;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Folder;
import com.outfitgen.entity.Outfit;
import com.outfitgen.use_case.browse_folders.BrowseFoldersOutputBoundary;
import com.outfitgen.use_case.browse_folders.BrowseFoldersOutputData;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class BrowseFoldersPresenter implements BrowseFoldersOutputBoundary {
    private final BrowseFoldersViewModel viewModel;

    public BrowseFoldersPresenter(BrowseFoldersViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(BrowseFoldersOutputData outputData) {
        final List<Folder> sorted = new ArrayList<>(outputData.getFolders());
        sorted.sort(Comparator.comparing(Folder::getFolderName, String.CASE_INSENSITIVE_ORDER));

        final List<BrowseFolderDisplayData> display = new ArrayList<>();
        for (Folder folder : sorted) {
            final List<String> outfitLines = new ArrayList<>();
            int number = 1;
            for (Outfit outfit : folder.getOutfitList()) {
                outfitLines.add(describe(number, outfit));
                number++;
            }
            display.add(new BrowseFolderDisplayData(folder.getFolderName(), folder.getDescription(), outfitLines));
        }

        final BrowsingState state = viewModel.getState();
        state.setFolders(display);
        viewModel.setState(state);
        viewModel.firePropertyChanged();
    }

    private static String describe(int number, Outfit outfit) {
        final List<String> parts = new ArrayList<>();
        for (ClothingItems item : outfit.getItems()) {
            parts.add(String.format("%s ($%.2f)", item.getName(), item.getPrice()));
        }
        return String.format("Outfit %d: %s | Total: $%.2f", number, String.join(", ", parts),
                outfit.getTotalCost());
    }
}
