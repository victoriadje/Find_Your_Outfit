package com.outfitgen.interface_adapter.list_folders;

import com.outfitgen.use_case.list_folders.ListFoldersFolderOutputData;
import com.outfitgen.use_case.list_folders.ListFoldersOutfitOutputData;
import com.outfitgen.use_case.list_folders.ListFoldersOutputBoundary;
import com.outfitgen.use_case.list_folders.ListFoldersOutputData;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ListFoldersPresenter implements ListFoldersOutputBoundary {
    private final ListFoldersViewModel viewModel;

    public ListFoldersPresenter(ListFoldersViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void prepareSuccessView(ListFoldersOutputData outputData) {
        final List<ListFoldersFolderOutputData> sorted = new ArrayList<>(outputData.getFolders());
        sorted.sort(Comparator.comparing(ListFoldersFolderOutputData::getName, String.CASE_INSENSITIVE_ORDER));

        final List<FolderDisplayData> display = new ArrayList<>();
        for (ListFoldersFolderOutputData folder : sorted) {
            final List<String> outfitLines = new ArrayList<>();
            int number = 1;
            for (ListFoldersOutfitOutputData outfit : folder.getOutfits()) {
                outfitLines.add(describe(number, outfit));
                number++;
            }
            display.add(new FolderDisplayData(folder.getName(), folder.getDescription(), outfitLines));
        }

        final ListFoldersState state = viewModel.getState();
        state.setFolders(display);
        viewModel.setState(state);
        viewModel.firePropertyChanged();
    }

    private static String describe(int number, ListFoldersOutfitOutputData outfit) {
        final List<String> parts = new ArrayList<>();
        for (int i = 0; i < outfit.getItemNames().size(); i++) {
            parts.add(String.format("%s ($%.2f)", outfit.getItemNames().get(i), outfit.getItemPrices().get(i)));
        }
        return String.format("Outfit %d: %s | Total: $%.2f", number, String.join(", ", parts),
                outfit.getTotalCost());
    }
}