package com.outfitgen.view;

import com.outfitgen.interface_adapter.ViewManagerModel;
import com.outfitgen.interface_adapter.recommend_fit.RecommendFitViewModel;
import com.outfitgen.interface_adapter.save_preferences.SaveToFolderViewModel;
import com.outfitgen.interface_adapter.view_folders.ViewFoldersController;
import com.outfitgen.interface_adapter.view_folders.ViewFoldersViewModel;

import javax.swing.*;
import java.awt.*;

/**
 * The screen shown after clicking "Folders": choose to look at existing folders or make a new one.
 */
public class FoldersMenuView extends JPanel {
    public static final String VIEW_NAME = "Folders Menu";

    public FoldersMenuView(ViewManagerModel viewManagerModel, ViewFoldersController viewFoldersController) {
        setLayout(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel("Folders");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("View your saved folders or create a new one.");
        subtitleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.add(titleLabel);
        topPanel.add(Box.createVerticalStrut(5));
        topPanel.add(subtitleLabel);

        JPanel buttonPanel = new JPanel(new GridLayout(0, 1, 10, 10));
        JButton viewFoldersButton = new JButton("View Folders");
        JButton newFolderButton = new JButton("New Folder");
        buttonPanel.add(viewFoldersButton);
        buttonPanel.add(newFolderButton);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton backButton = new JButton("Back");
        bottomPanel.add(backButton);

        add(topPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // Load the latest folders first, then switch screens.
        viewFoldersButton.addActionListener(event -> {
            viewFoldersController.execute();
            viewManagerModel.setState(ViewFoldersViewModel.VIEW_NAME);
            viewManagerModel.notifyViewChanged();
        });

        newFolderButton.addActionListener(event -> {
            viewManagerModel.setState(SaveToFolderViewModel.VIEW_NAME);
            viewManagerModel.notifyViewChanged();
        });

        backButton.addActionListener(event -> {
            viewManagerModel.setState(RecommendFitViewModel.VIEW_NAME);
            viewManagerModel.notifyViewChanged();
        });
    }
}