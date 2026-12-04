package com.outfitgen.interface_adapter.view_folders;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.Folder;
import com.outfitgen.entity.Outfit;
import com.outfitgen.use_case.view_folders.ViewFoldersOutputBoundary;
import com.outfitgen.use_case.view_folders.ViewFoldersOutputData;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ViewFoldersPresenter implements ViewFoldersOutputBoundary {
    private final ViewFoldersViewModel viewModel;

    public ViewFoldersPresenter(ViewFoldersViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(ViewFoldersOutputData outputData) {
        final List<Folder> sorted = new ArrayList<>(outputData.getFolders());
        sorted.sort(Comparator.comparing(Folder::getFolderName, String.CASE_INSENSITIVE_ORDER));

        final List<FolderDisplayData> display = new ArrayList<>();
        for (Folder folder : sorted) {
            final List<String> outfitLines = new ArrayList<>();
            int number = 1;
            for (Outfit outfit : folder.getOutfitList()) {
                outfitLines.add(describe(number, outfit));
                number++;
            }
            display.add(new FolderDisplayData(folder.getFolderName(), folder.getDescription(), outfitLines));
        }

        final ViewFoldersState state = viewModel.getState();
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
