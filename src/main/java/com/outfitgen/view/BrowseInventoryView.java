package com.outfitgen.view;

import com.outfitgen.interface_adapter.ViewManagerModel;
import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryController;
import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryDisplayItem;
import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryState;
import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryViewModel;
import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryViewModelListener;
import com.outfitgen.interface_adapter.logged_in.LoggedInViewModel;
import com.outfitgen.interface_adapter.recommend_outfit.RecommendOutfitViewModel;
import com.outfitgen.interface_adapter.save_outfit.SaveOutfitController;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class BrowseInventoryView extends JPanel implements BrowseInventoryViewModelListener {
    private final BrowseInventoryViewModel viewModel;
    private final LoggedInViewModel loggedInViewModel;
    private final ViewManagerModel viewManagerModel;
    private BrowseInventoryController browseController;
    private SaveOutfitController saveController;

    private final JComboBox<String> typeInput = new JComboBox<>(new String[]{
            "Any", "Top", "Bottom", "Dress", "Outerwear", "Shoes", "Accessory"});
    private final JComboBox<String> styleInput = new JComboBox<>(new String[]{
            "Any", "Casual", "Formal", "Sporty", "Streetwear"});
    private final JTextField maxPriceInput = new JTextField(10);
    private final JButton searchButton = new JButton("Search");

    private final JPanel itemsPanel = new JPanel(new GridLayout(0, 2, 10, 10));
    private final JLabel outfitLabel = new JLabel("My Outfit: (empty)");
    private final JTextField outfitNameInput = new JTextField(15);
    private final JButton saveButton = new JButton("Save Outfit");
    private final JButton backButton = new JButton("Back");
    private final JLabel messageLabel = new JLabel(" ");

    public BrowseInventoryView(BrowseInventoryViewModel viewModel, LoggedInViewModel loggedInViewModel,
                               ViewManagerModel viewManagerModel) {
        this.viewModel = viewModel;
        this.loggedInViewModel = loggedInViewModel;
        this.viewManagerModel = viewManagerModel;
        viewModel.addListener(this);

        setLayout(new BorderLayout(10, 10));

        // Top: title and filters
        JLabel titleLabel = new JLabel("Browse Inventory");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filterPanel.add(new JLabel("Type:"));
        filterPanel.add(typeInput);
        filterPanel.add(new JLabel("Style:"));
        filterPanel.add(styleInput);
        filterPanel.add(new JLabel("Max price:"));
        filterPanel.add(maxPriceInput);
        filterPanel.add(searchButton);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.add(titleLabel);
        topPanel.add(filterPanel);
        add(topPanel, BorderLayout.NORTH);

        // Middle: the items
        add(new JScrollPane(itemsPanel), BorderLayout.CENTER);

        // Bottom: my outfit, name, save, back, message
        JPanel savePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        savePanel.add(new JLabel("Outfit name:"));
        savePanel.add(outfitNameInput);
        savePanel.add(saveButton);
        savePanel.add(backButton);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.add(outfitLabel);
        bottomPanel.add(savePanel);
        bottomPanel.add(messageLabel);
        add(bottomPanel, BorderLayout.SOUTH);

        searchButton.addActionListener(event -> search());
        saveButton.addActionListener(event -> save());
        backButton.addActionListener(event -> {
            viewManagerModel.setState(RecommendOutfitViewModel.VIEW_NAME);
            viewManagerModel.notifyViewChanged();
        });
    }

    public void setBrowseController(BrowseInventoryController browseController) {
        this.browseController = browseController;
    }

    public void setSaveController(SaveOutfitController saveController) {
        this.saveController = saveController;
    }

    private void search() {
        Double maxPrice;
        try {
            maxPrice = maxPriceInput.getText().isBlank() ? null : Double.parseDouble(maxPriceInput.getText());
        } catch (NumberFormatException e) {
            messageLabel.setText("Please enter a valid max price.");
            return;
        }
        String type = anyToNull((String) typeInput.getSelectedItem());
        String style = anyToNull((String) styleInput.getSelectedItem());
        browseController.execute(type, style, maxPrice);
    }

    private void save() {
        String username = loggedInViewModel.getState().getUsername();
        List<String> itemIds = new ArrayList<>();
        for (BrowseInventoryDisplayItem item : viewModel.getState().getSelectedItems()) {
            itemIds.add(item.getId());
        }
        saveController.execute(username, outfitNameInput.getText(), itemIds);
    }

    private String anyToNull(String choice) {
        if ("Any".equals(choice)) {
            return null;
        }
        return choice;
    }

    private void addToOutfit(BrowseInventoryDisplayItem item) {
        BrowseInventoryState state = viewModel.getState();
        List<BrowseInventoryDisplayItem> picked = new ArrayList<>(state.getSelectedItems());
        picked.add(item);
        state.setSelectedItems(picked);
        viewModel.setState(state);
        viewModel.notifyStateChanged();
    }

    @Override
    public void stateChanged() {
        BrowseInventoryState state = viewModel.getState();

        itemsPanel.removeAll();
        for (BrowseInventoryDisplayItem item : state.getItems()) {
            itemsPanel.add(createItemPanel(item));
        }
        itemsPanel.revalidate();
        itemsPanel.repaint();

        List<String> names = new ArrayList<>();
        for (BrowseInventoryDisplayItem item : state.getSelectedItems()) {
            names.add(item.getName());
        }
        outfitLabel.setText(names.isEmpty() ? "My Outfit: (empty)" : "My Outfit: " + String.join(", ", names));

        if (!state.getError().isEmpty()) {
            messageLabel.setText(state.getError());
        } else {
            messageLabel.setText(state.getMessage().isEmpty() ? " " : state.getMessage());
        }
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
