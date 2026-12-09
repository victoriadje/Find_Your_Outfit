package com.outfitgen.interface_adapter.browse_folders;

import com.outfitgen.use_case.browse_folders.BrowseFoldersOutputBoundary;
import com.outfitgen.use_case.browse_folders.BrowseFoldersOutputData;
import com.outfitgen.use_case.browse_folders.FolderSummaryOutputData;
import com.outfitgen.use_case.browse_folders.OutfitSummaryOutputData;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class BrowseFoldersPresenter implements BrowseFoldersOutputBoundary {
  private final BrowseFoldersViewModel viewModel;

  public BrowseFoldersPresenter(BrowseFoldersViewModel viewModel) {
    this.viewModel = viewModel;
  }

  @Override
  public void prepareSuccessView(BrowseFoldersOutputData outputData) {
    final List<FolderSummaryOutputData> sorted = new ArrayList<>(outputData.getFolders());
    sorted.sort(Comparator.comparing(FolderSummaryOutputData::getName, String.CASE_INSENSITIVE_ORDER));

    final List<BrowsingDisplayData> display = new ArrayList<>();
    for (FolderSummaryOutputData folder : sorted) {
      final List<String> outfitLines = new ArrayList<>();
      int number = 1;
      for (OutfitSummaryOutputData outfit : folder.getOutfits()) {
        outfitLines.add(describe(number, outfit));
        number++;
      }
      display.add(new BrowsingDisplayData(folder.getName(), folder.getDescription(), outfitLines));
    }

    final BrowsingState state = viewModel.getState();
    state.setFolders(display);
    viewModel.setState(state);
    viewModel.firePropertyChanged();
  }

  private static String describe(int number, OutfitSummaryOutputData outfit) {
    final List<String> parts = new ArrayList<>();
    for (int i = 0; i < outfit.getItemNames().size(); i++) {
          parts.add(String.format(Locale.CANADA,"%s ($%.2f)",
              outfit.getItemNames().get(i), outfit.getItemPrices().get(i)));
    }
    return String.format(Locale.CANADA,"Outfit %d: %s | Total: $%.2f", number,
        String.join(", ", parts),
            outfit.getTotalCost());
  }
}