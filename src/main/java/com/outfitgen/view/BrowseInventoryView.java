package com.outfitgen.view;

import com.outfitgen.interface_adapter.ViewManagerModel;
import com.outfitgen.interface_adapter.browse_inventory.*;
import com.outfitgen.interface_adapter.handpick_outfit.HandpickOutfitController;
import com.outfitgen.interface_adapter.logged_in.LoggedInViewModel;
import com.outfitgen.interface_adapter.recommend_fit.RecommendFitViewModel;
import com.outfitgen.interface_adapter.save_outfit.SaveOutfitController;
import com.outfitgen.interface_adapter.view_folders.ViewFoldersController;
import com.outfitgen.interface_adapter.view_folders.ViewFoldersViewModel;

import javax.swing.*;
import java.awt.*;
//import java.util.ArrayList;
import java.util.List;

public class BrowseInventoryView extends JPanel implements PropertyChangeListener {
    private final BrowseInventoryViewModel viewModel;
    private final LoggedInViewModel loggedInViewModel;
    private final ViewManagerModel viewManagerModel;
    private BrowseInventoryController browseController;
    private SaveOutfitController saveController;
    private HandpickOutfitController handpickController;
    private ViewFoldersController viewFoldersController;
    private ViewFoldersViewModel viewFoldersViewModel;

    private final JComboBox<String> typeInput = new JComboBox<>(new String[]{
            "Any", "Top", "Bottom", "Dress", "Outerwear", "Shoes", "Accessory"});
    private final JComboBox<String> styleInput = new JComboBox<>(new String[]{
            "Any", "Casual", "Formal", "Sporty", "Streetwear"});
    private final JTextField maxPriceInput = new JTextField(10);
    private final JButton searchButton = new JButton("Search");

    private final JPanel itemsPanel = new JPanel(new GridLayout(0, 2, 10, 10));
    private final JPanel outfitListPanel = new JPanel();
    private final JTextField outfitNameInput = new JTextField(15);
//    private final JButton saveButton = new JButton("Save Outfit");
    private final JButton saveToFolderButton = new JButton("Save to folder");
    private final JButton backButton = new JButton("Back");
    private final JLabel messageLabel = new JLabel(" ");

    public BrowseInventoryView(BrowseInventoryViewModel viewModel, LoggedInViewModel loggedInViewModel,
                               ViewManagerModel viewManagerModel) {
        this.viewModel = viewModel;
        this.loggedInViewModel = loggedInViewModel;
        this.viewManagerModel = viewManagerModel;
        viewModel.addPropertyChangeListener(this);

        setLayout(new BorderLayout(10, 10));

        // Top: centered title, filters, then message (saved total / errors)
        JLabel titleLabel = new JLabel("Browse Inventory or Handpick an outfit!", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        filterPanel.add(new JLabel("Type:"));
        filterPanel.add(typeInput);
        filterPanel.add(new JLabel("Style:"));
        filterPanel.add(styleInput);
        filterPanel.add(new JLabel("Max price:"));
        filterPanel.add(maxPriceInput);
        filterPanel.add(searchButton);

        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        messageLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(titleLabel, BorderLayout.NORTH);
        topPanel.add(filterPanel, BorderLayout.CENTER);
        topPanel.add(messageLabel, BorderLayout.SOUTH);
        add(topPanel, BorderLayout.NORTH);

        // Middle: the items
        add(new JScrollPane(itemsPanel), BorderLayout.CENTER);

        // Right side: My Outfit list
        outfitListPanel.setLayout(new BoxLayout(outfitListPanel, BoxLayout.Y_AXIS));
        JScrollPane outfitScroll = new JScrollPane(outfitListPanel);
        outfitScroll.setBorder(BorderFactory.createTitledBorder("My Outfit"));
        outfitScroll.setPreferredSize(new Dimension(220, 0));
        add(outfitScroll, BorderLayout.EAST);

        // Bottom: outfit name, save, back
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.add(new JLabel("Outfit name:"));
        bottomPanel.add(outfitNameInput);
//        bottomPanel.add(saveButton);
        bottomPanel.add(saveToFolderButton);
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);


        searchButton.addActionListener(event -> search());
//        saveButton.addActionListener(event -> save());
        saveToFolderButton.addActionListener(event -> saveToFolder());
        backButton.addActionListener(event -> {
            viewManagerModel.setState(RecommendFitViewModel.VIEW_NAME);
            viewManagerModel.notifyViewChanged();
        });
    }

    public void setBrowseController(BrowseInventoryController browseController) {
        this.browseController = browseController;
    }

    public void setSaveController(SaveOutfitController saveController) {
        this.saveController = saveController;
    }

    public void setHandpickController(HandpickOutfitController handpickController) {
        this.handpickController = handpickController;
    }

    public void setViewFoldersController(ViewFoldersController viewFoldersController) {
        this.viewFoldersController = viewFoldersController;
    }

    public void setViewFoldersViewModel(ViewFoldersViewModel viewFoldersViewModel) {
        this.viewFoldersViewModel = viewFoldersViewModel;
    }

    private void search() {
        Double maxPrice;
        try {
            if (maxPriceInput.getText().isBlank()) {
                maxPrice = null;
            }
            else {
                maxPrice = Double.parseDouble(maxPriceInput.getText());
            }
        } catch (NumberFormatException e) {
            messageLabel.setText("Please enter a valid max price!");
            return;
        }
        String type = anyToNull((String) typeInput.getSelectedItem());
        String style = anyToNull((String) styleInput.getSelectedItem());
        browseController.execute(type, style, maxPrice);
    }

//    private void save() {
//        String username = loggedInViewModel.getState().getUsername();
//        List<String> itemIds = new ArrayList<>();
//        for (BrowseInventoryDisplayItem item : viewModel.getState().getSelectedItems()) {
//            itemIds.add(item.getId());
//        }
//        saveController.execute(username, outfitNameInput.getText(), itemIds);
//    }

    // Opens the list of folders so the handpicked outfit can be saved to one of them
    private void saveToFolder() {
        String username = loggedInViewModel.getState().getUsername();
        List<String> itemIds = viewModel.getState().getSelectedItemIds();
        saveController.execute(username, outfitNameInput.getText(), itemIds);
        if (!viewModel.getState().getError().isEmpty()) {
            // The outfit could not be saved (no name, empty outfit...), the error is shown on the screen
            return;
        }
        viewFoldersViewModel.getState().setOutfitItemIdsToSave(itemIds);
        viewFoldersViewModel.getState().setReturnViewName(BrowseInventoryViewModel.VIEW_NAME);
        viewFoldersController.execute();
        viewManagerModel.setState(ViewFoldersViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();
    }

    private String anyToNull(String choice) {
        if (choice.equals("Any")) {
            return null;
        }
        return choice;
    }

    private void addToOutfit(BrowseInventoryDisplayItem item) {
        handpickController.addItem(viewModel.getState().getSelectedItemIds(), item.getId());
    }

    private void removeFromOutfit(BrowseInventoryDisplayItem item) {
        handpickController.removeItem(viewModel.getState().getSelectedItemIds(), item.getId());
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        if (!"state".equals(evt.getPropertyName())) {
            return;
        }

        BrowseInventoryState state = viewModel.getState();

        //update the inventory panel
        itemsPanel.removeAll();

        for (BrowseInventoryDisplayItem item : state.getItems()) {
            itemsPanel.add(createItemPanel(item));
        }

        itemsPanel.revalidate();
        itemsPanel.repaint();

        //update handpicked outfit panel
        outfitListPanel.removeAll();

        if (state.getSelectedItems().isEmpty()) {
            outfitListPanel.add(new JLabel("(empty)"));
        }

        for (BrowseInventoryDisplayItem item : state.getSelectedItems()) {
            outfitListPanel.add(createOutfitRow(item));

        }

        outfitListPanel.revalidate();
        outfitListPanel.repaint();

        if (state.getError() != null && !state.getError().isEmpty()) {
            messageLabel.setText(state.getError());
        } else {
            messageLabel.setText(state.getMessage());
        }
    }

    // One row in My Outfit: the item and a button to take it out of the outfit
    private JPanel createOutfitRow(BrowseInventoryDisplayItem item) {
        JPanel row = new JPanel();
        row.setLayout(new BoxLayout(row, BoxLayout.Y_AXIS));
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.add(new JLabel("• " + item.getName() + "  " + item.getPrice()));
        JButton removeButton = new JButton("Remove");
        removeButton.addActionListener(event -> removeFromOutfit(item));
        row.add(removeButton);
        return row;
    }

    private JPanel createItemPanel(BrowseInventoryDisplayItem item) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        panel.add(new JLabel(item.getName()));
        panel.add(new JLabel("Type: " + item.getType() + " | Style: " + item.getStyle()));
        panel.add(new JLabel("Price: " + item.getPrice() + " | Store: " + item.getStoreName()));
        JButton addButton = new JButton("Add to outfit");
        addButton.addActionListener(event -> addToOutfit(item));
        panel.add(addButton);
        return panel;
    }
}
