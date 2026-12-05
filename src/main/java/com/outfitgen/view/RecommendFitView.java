package com.outfitgen.view;

import com.outfitgen.interface_adapter.ViewManagerModel;
import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryViewModel;
import com.outfitgen.interface_adapter.logout.LogoutController;
import com.outfitgen.interface_adapter.recommend_fit.ItemDisplayData;
import com.outfitgen.interface_adapter.recommend_fit.RecommendFitController;
import com.outfitgen.interface_adapter.recommend_fit.RecommendFitState;
import com.outfitgen.interface_adapter.recommend_fit.RecommendFitViewModel;
import com.outfitgen.interface_adapter.save_preferences.SaveToFolderViewModel;
import com.outfitgen.interface_adapter.view_folders.ViewFoldersController;
import com.outfitgen.interface_adapter.view_folders.ViewFoldersViewModel;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;

public class RecommendFitView extends JPanel implements PropertyChangeListener {
    private final RecommendFitViewModel viewModel;
    private final RecommendFitController controller;
    // Log out use case when user clicks log out
    private LogoutController logoutController;
    // Added to allow the Browse Inventory button to switch screens
    private ViewManagerModel viewManagerModel;
    // Autosave the picked items from the Browse Inventory screen when logging out
    private BrowseInventoryViewModel browseInventoryViewModel;

    // Used by the Save to folder button to open the folder list with the generated outfit
    private ViewFoldersController viewFoldersController;
    private ViewFoldersViewModel viewFoldersViewModel;

    //Styles are going to be "pre chosen", they have options, rather than letting users write it out
    private final JComboBox<String> styleInput = new JComboBox<>(new String[]{"N/A", "Casual", "Formal", "Sporty", "Streetwear"});

    private final JTextField budgetInput = new JTextField(20);

    private final JTextField locationInput = new JTextField(20);

    private final JComboBox<String> genderInput = new JComboBox<>(new String[]{"Any", "Women", "Men", "Unisex"});

    private final JComboBox<String> paletteInput = new JComboBox<>(new String[]{"Any", "Neutral", "Earthy",
            "Pastel", "Monochrome", "Cool", "Warm", "Vibrant"});

    private final JLabel weatherLabel = new JLabel();

    private final JLabel totalCostLabel = new JLabel();

    private final JPanel outfitPanel = new JPanel(new GridLayout(0, 2, 10, 10));

    private final JScrollPane outfitScrollPane = new JScrollPane(outfitPanel);

    private final JButton generateButton = new JButton("Generate Outfit");


    public RecommendFitView(RecommendFitController controller, RecommendFitViewModel viewModel) {
        this.controller = controller;
        this.viewModel = viewModel;

        viewModel.addPropertyChangeListener(this);

        setLayout(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel("Find Your Outfit");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));

        JLabel subtitleLabel = new JLabel("Find  outfits based on your style, budget, and weather.");
        subtitleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));

        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        add(titleLabel);
        add(Box.createVerticalStrut(5));
        add(subtitleLabel);
        add(Box.createVerticalStrut(20));

        JPanel inputPanel = new JPanel(new GridLayout(0, 2, 10, 10));

        inputPanel.add(new JLabel("Preferred Style:"));
        inputPanel.add(styleInput);

        inputPanel.add(new JLabel("Budget (optional):"));
        inputPanel.add(budgetInput);

        inputPanel.add(new JLabel("Location:"));
        inputPanel.add(locationInput);

        inputPanel.add(new JLabel("Gender:"));
        inputPanel.add(genderInput);

        inputPanel.add(new JLabel("Colour Palette:"));
        inputPanel.add(paletteInput);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));

        topPanel.add(inputPanel);
        topPanel.add(generateButton);
        topPanel.add(weatherLabel);


        // Log Out button: saves the user's changes and goes back to the login screen.
        JButton logOutButton = new JButton("Log out");
        JPanel logoutPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        logoutPanel.add(logOutButton);

        // View Folders Menu Button: option to view folders and create a folder
        JButton foldersButton = new JButton("Folders");
        logoutPanel.add(foldersButton);
        foldersButton.addActionListener(event -> {
            viewManagerModel.setState(FoldersMenuView.VIEW_NAME);
            viewManagerModel.notifyViewChanged();
        });

        // Save to Folder Button: pick a folder to save the generated outfit to
        JButton saveToFolderButton = new JButton("Save to folder");
        logoutPanel.add(saveToFolderButton);
        saveToFolderButton.addActionListener(event -> saveOutfitToFolder());

        // Browse Inventory Button: Opens the Browse Inventory screen
        JButton browseButton = new JButton("Browse Inventory / Handpick Outfit");
        logoutPanel.add(browseButton);
        browseButton.addActionListener(event -> {
           viewManagerModel.setState(BrowseInventoryViewModel.VIEW_NAME);
            viewManagerModel.notifyViewChanged();
        });

//        // Handpick Outfit button: same screen as Browse Inventory, where items are added to My Outfit
//        JButton handpickButton = new JButton("Handpick Outfit");
//        logoutPanel.add(handpickButton);
//        handpickButton.addActionListener(event -> {
//            viewManagerModel.setState(BrowseInventoryViewModel.VIEW_NAME);
//            viewManagerModel.notifyViewChanged();
//        });

        logOutButton.addActionListener(event -> {
            logoutController.execute(browseInventoryViewModel.getState().getSelectedItemIds());
        });

        add(topPanel, BorderLayout.NORTH);

        outfitPanel.setBorder(BorderFactory.createEtchedBorder());
        this.add(outfitScrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());

        bottomPanel.add(totalCostLabel, BorderLayout.WEST);
        bottomPanel.add(logoutPanel, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);

        generateButton.addActionListener(event -> {
            recommendOutfit();
        });


    }

    public void setLogoutController(LogoutController logoutController) {
        this.logoutController = logoutController;
    }

    // Lets Browse Inventory button switch screens
    public void setViewManagerModel(ViewManagerModel viewManagerModel) {
        this.viewManagerModel = viewManagerModel;
    }

    // Log out button read the Browse screen's picked items so they can be autosaved
    public void setBrowseInventoryViewModel(BrowseInventoryViewModel browseInventoryViewModel) {
        this.browseInventoryViewModel = browseInventoryViewModel;
    }

    // Lets the Save to folder button open the folder list
    public void setViewFoldersController(ViewFoldersController viewFoldersController) {
        this.viewFoldersController = viewFoldersController;
    }

    // Lets the app pass in the folders view model so the selected outfit can be temporarily stored for the next screen
    public void setViewFoldersViewModel(ViewFoldersViewModel viewFoldersViewModel) {
        this.viewFoldersViewModel = viewFoldersViewModel;
    }
    // Runs when the user clicks "Save to folder" so they can pick a folder for their current outfit
    private void saveOutfitToFolder() {
        final List<ItemDisplayData> items = viewModel.getState().getItems();
        if (items.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Generate an outfit first.");
            return;
        }
        final List<String> itemIds = new ArrayList<>();
        for (ItemDisplayData item : items) {
            itemIds.add(item.getId());
        }
        viewFoldersViewModel.getState().setOutfitItemIdsToSave(itemIds);
        viewFoldersViewModel.getState().setReturnViewName(RecommendFitViewModel.VIEW_NAME);
        viewFoldersController.execute();
        viewManagerModel.setState(ViewFoldersViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();
    }

    public void recommendOutfit() {
        Double budget;
        try {
            budget = budgetInput.getText().isEmpty() ? null : Double.parseDouble(budgetInput.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid budget");
            return;
        }
        String location = locationInput.getText().trim();

        String style = (String) styleInput.getSelectedItem();

        String gender = (String) genderInput.getSelectedItem();

        String palette = (String) paletteInput.getSelectedItem();

        generateButton.setEnabled(false);

        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() {
                controller.execute(style, budget, location, gender, palette);
                return null;
            }

            @Override
            protected void done() {
                generateButton.setEnabled(true);

                try {
                    get();
                } catch (Exception e) {
                    Throwable cause = e.getCause() != null
                            ? e.getCause()
                            : e;

                    cause.printStackTrace();

                    JOptionPane.showMessageDialog(
                            RecommendFitView.this,
                            "Could not generate outfit: " + cause,
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        }.execute();

    }


    @Override
    public void propertyChange(PropertyChangeEvent event) {

        SwingUtilities.invokeLater(() -> {
            RecommendFitState state = viewModel.getState();

            outfitPanel.removeAll();

            if (state.getError() != null) {

                JOptionPane.showMessageDialog(this, state.getError());
                outfitPanel.revalidate();
                outfitPanel.repaint();

                return;
            }
            weatherLabel.setText(state.getLocation() + " | "
                    + state.getTemperature() + " | Feels like: "
                    + state.getApparentTemperature() + " | "
                    + state.getWeatherCondition());

            totalCostLabel.setText("Total cost: " + state.getTotalCost());


            System.out.println("View received items: " + state.getItems().size());

            for (ItemDisplayData item : state.getItems()) {
                outfitPanel.add(createItemPanel(item));
            }

            outfitPanel.revalidate();
            outfitPanel.repaint();
        });

    }

    private JPanel createItemPanel(ItemDisplayData item) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));

        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel imageLabel = new JLabel("Loading image...", SwingConstants.CENTER);

        imageLabel.setPreferredSize(new Dimension(180, 180));

        JPanel informationPanel = new JPanel();

        informationPanel.setLayout(new BoxLayout(informationPanel, BoxLayout.X_AXIS));

        informationPanel.add(new JLabel(item.getName()));
        informationPanel.add(new JLabel("Type: " + item.getType()));
        informationPanel.add(new JLabel("Colour: " + item.getColor()));
        informationPanel.add(new JLabel("Price: " + item.getPrice()));
        informationPanel.add(new JLabel(("Store: " + item.getStoreName())));

        panel.add(imageLabel, BorderLayout.CENTER);
        panel.add(informationPanel, BorderLayout.SOUTH);

        loadImage(item.getImageLink(), imageLabel);
        return panel;
    }

    private void loadImage(String imageLink, JLabel imageLabel) {

        if (imageLink == null || imageLink.isBlank()) {
            imageLabel.setText("Image unavailable");
            return;
        }
        new SwingWorker<ImageIcon, Void>() {
            @Override
            protected ImageIcon doInBackground() throws Exception {
                URL url = new URI(imageLink).toURL();

                URLConnection connection = url.openConnection();

                connection.setConnectTimeout(5000);
                connection.setReadTimeout(5000);
                BufferedImage image;

                try (InputStream stream = connection.getInputStream()) {
                    image = ImageIO.read(stream);
                }

                if (image == null) {
                    return null;
                }

                Image resizedImage = image.getScaledInstance(180, 180, Image.SCALE_SMOOTH);

                return new ImageIcon(resizedImage);
            }

            @Override
            protected void done() {
                try {
                    ImageIcon icon = get();

                    if (icon != null) {
                        imageLabel.setIcon(icon);
                        imageLabel.setText("");
                    } else {
                        imageLabel.setText("Image unavailable");
                    }
                } catch (Exception e) {
                    imageLabel.setText("Image Unavailable");
                }
            }
        }.execute();
    }
}