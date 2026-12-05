package com.outfitgen.view;

import com.outfitgen.interface_adapter.ViewManagerModel;
import com.outfitgen.interface_adapter.view_folders.FolderDisplayData;
import com.outfitgen.interface_adapter.view_folders.ViewFoldersViewModel;

import javax.swing.*;
import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.ArrayList;
import java.util.List;

/**
 * Shows the saved folders on the left; the selected folder's description and outfits on the right.
 */
public class ViewFoldersView extends JPanel implements PropertyChangeListener {
    private final ViewFoldersViewModel viewModel;
    private final DefaultListModel<String> folderListModel = new DefaultListModel<>();
    private final JList<String> folderList = new JList<>(folderListModel);
    private final JTextArea detailsArea = new JTextArea();

    private List<FolderDisplayData> folders = new ArrayList<>();

    public ViewFoldersView(ViewFoldersViewModel viewModel, ViewManagerModel viewManagerModel) {
        this.viewModel = viewModel;
        viewModel.addPropertyChangeListener(this);

        setLayout(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel("Your Folders");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Select a folder to view its saved outfits.");
        subtitleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.add(titleLabel);
        topPanel.add(Box.createVerticalStrut(5));
        topPanel.add(subtitleLabel);

        folderList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane listScrollPane = new JScrollPane(folderList);
        listScrollPane.setPreferredSize(new Dimension(200, 300));
        listScrollPane.setBorder(BorderFactory.createEtchedBorder());

        detailsArea.setEditable(false);
        detailsArea.setLineWrap(true);
        detailsArea.setWrapStyleWord(true);
        JScrollPane detailsScrollPane = new JScrollPane(detailsArea);
        detailsScrollPane.setBorder(BorderFactory.createEtchedBorder());

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton backButton = new JButton("Back");
        bottomPanel.add(backButton);

        add(topPanel, BorderLayout.NORTH);
        add(listScrollPane, BorderLayout.WEST);
        add(detailsScrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        folderList.addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                showDetails(folderList.getSelectedIndex());
            }
        });

        backButton.addActionListener(event -> {
            viewManagerModel.setState(FoldersMenuView.VIEW_NAME);
            viewManagerModel.notifyViewChanged();
        });
    }

    @Override
    public void propertyChange(PropertyChangeEvent event) {
        if ("state".equals(event.getPropertyName())) {
            SwingUtilities.invokeLater(() -> {
                folders = new ArrayList<>(viewModel.getState().getFolders());

                folderListModel.clear();
                for (FolderDisplayData folder : folders) {
                    folderListModel.addElement(folder.getName());
                }

                if (folders.isEmpty()) {
                    detailsArea.setText("No folders yet. Go back and choose New Folder to make one.");
                } else {
                    folderList.setSelectedIndex(0);
                    showDetails(0);
                }
            });
        }
    }

    private void showDetails(int index) {
        if (index < 0 || index >= folders.size()) {
            return;
        }
        FolderDisplayData folder = folders.get(index);
        StringBuilder text = new StringBuilder();
        text.append(folder.getName()).append(System.lineSeparator());
        if (folder.getDescription() != null && !folder.getDescription().isBlank()) {
            text.append(folder.getDescription()).append(System.lineSeparator());
        }
        text.append(System.lineSeparator());
        if (folder.getOutfits().isEmpty()) {
            text.append("This folder has no outfits yet.");
        } else {
            for (String outfit : folder.getOutfits()) {
                text.append(outfit).append(System.lineSeparator()).append(System.lineSeparator());
            }
        }
        detailsArea.setText(text.toString());
        detailsArea.setCaretPosition(0);
    }
}