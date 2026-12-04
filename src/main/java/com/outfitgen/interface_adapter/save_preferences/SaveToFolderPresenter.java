package com.outfitgen.interface_adapter.save_preferences;
import com.outfitgen.use_case.save_to_folder.SaveToFolderOutputBoundary;
import com.outfitgen.use_case.save_to_folder.SaveToFolderOutputData;

public class SaveToFolderPresenter implements SaveToFolderOutputBoundary {
    private final SaveToFolderViewModel viewModel;

    public SaveToFolderPresenter(SaveToFolderViewModel viewModel) { this.viewModel = viewModel; }

    @Override
    public void prepareSuccessView(SaveToFolderOutputData outputData) {
        SaveToFolderState state = viewModel.getState();
        int outfitCount = outputData.getOutfits().size();
        String description = outputData.getDescription();

        String successMessage = String.format("Saved folder \"%s\" with %d outfit(s)",
                outputData.getFolderName(), outfitCount);

        if (description != null && !description.isBlank()) {
            successMessage += ": " + description;
        }

        state.setMessage(successMessage);

        state.setError(null);

        viewModel.setState(state);

        viewModel.firePropertyChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {
        SaveToFolderState state = viewModel.getState();
        state.setError(errorMessage);
        state.setMessage(null);
        viewModel.setState(state);
        viewModel.firePropertyChanged();
    }
}