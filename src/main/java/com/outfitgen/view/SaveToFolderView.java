package com.outfitgen.view;

import com.outfitgen.entity.Outfit;
import com.outfitgen.interface_adapter.ViewManagerModel;
import com.outfitgen.interface_adapter.save_preferences.SaveToFolderController;
import com.outfitgen.interface_adapter.save_preferences.SaveToFolderState;
import com.outfitgen.interface_adapter.save_preferences.SaveToFolderViewModel;

import javax.swing.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.ArrayList;
import java.util.List;

public class SaveToFolderView extends JPanel implements PropertyChangeListener {
    private final JTextField folderNameInput = new JTextField(20);
    private final JTextField descriptionInput = new JTextField(20);
    private final JButton saveButton = new JButton(SaveToFolderViewModel.saveButton);
    private final JLabel messageLabel = new JLabel();
    private final JLabel errorLabel = new JLabel();

    private final JButton backButton = new JButton("Back");
    private ViewManagerModel viewManagerModel;

    private List<Outfit> selectedOutfits = new ArrayList<>();

    public SaveToFolderView(SaveToFolderController controller, SaveToFolderViewModel viewModel) {
        viewModel.addPropertyChangeListener(this);

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(new JLabel(SaveToFolderViewModel.titleLabel));
        add(new JLabel(SaveToFolderViewModel.folderNameLabel));
        add(folderNameInput);
        add(new JLabel(SaveToFolderViewModel.descriptionLabel));
        add(descriptionInput);
        add(saveButton);
        add(messageLabel);
        add(errorLabel);
        add(backButton);

        backButton.addActionListener(event -> {
            if (viewManagerModel != null) {
                viewManagerModel.setState(FoldersMenuView.VIEW_NAME);
                viewManagerModel.notifyViewChanged();
            }
        });

        // The view only forwards what the user typed; all validation is in the interactor.
        saveButton.addActionListener(event -> controller.execute(
                folderNameInput.getText(),
                descriptionInput.getText(),
                selectedOutfits));
    }

    public void setViewManagerModel(ViewManagerModel viewManagerModel) {
        this.viewManagerModel = viewManagerModel;
    }

    public void setSelectedOutfits(List<Outfit> outfits){
        this.selectedOutfits = outfits;
    }

    @Override
    public void propertyChange(PropertyChangeEvent event) {
        if ("state".equals(event.getPropertyName())) {
            SaveToFolderState state = (SaveToFolderState) event.getNewValue();
            messageLabel.setText(state.getMessage() == null ? "" : state.getMessage());
            errorLabel.setText(state.getError() == null ? "" : state.getError());
        }

    }
}
