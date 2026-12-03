package com.outfitgen.view;

import com.outfitgen.interface_adapter.ViewManagerModel;
import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryViewModel;
import com.outfitgen.interface_adapter.logout.LogoutController;
import com.outfitgen.interface_adapter.recommend_outfit.ClothingItemViewData;
import com.outfitgen.interface_adapter.recommend_outfit.RecommendOutfitController;
import com.outfitgen.interface_adapter.recommend_outfit.RecommendOutfitState;
import com.outfitgen.interface_adapter.recommend_outfit.RecommendOutfitViewModel;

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

public class RecommendOutfitView extends JPanel implements PropertyChangeListener {
    private final RecommendOutfitViewModel viewModel;
    private final RecommendOutfitController controller;
    // Log out use case when user clicks log out
    private LogoutController logoutController;
    // Added to allow the Browse Inventory button to switch screens
    private ViewManagerModel viewManagerModel;
    // Autosave the picked items from the Browse Inventory screen when logging out
    private BrowseInventoryViewModel browseInventoryViewModel;

    //Styles are going to be "pre chosen", they have options, rather than letting users write it out
    private final JComboBox<String> styleInput = new JComboBox<>(new String[]{ "N/A", "Casual", "Formal", "Sporty", "Streetwear"});

    private final JTextField budgetInput = new JTextField(20);

    private final JTextField locationInput = new JTextField(20);

    private final JComboBox<String>  genderInput = new JComboBox<>(new String[]{ "Any", "Women", "Men", "Unisex"});

    private final JComboBox<String> paletteInput = new JComboBox<>(new String[]{ "Any", "Neutral", "Earthy",
            "Pastel", "Monochrome", "Cool", "Warm", "Vibrant"});

    private final JLabel weatherLabel = new JLabel();

    private final JLabel totalCostLabel = new JLabel();

    private final JPanel outfitPanel = new JPanel(new GridLayout(0, 2, 10, 10));

    private final JScrollPane outfitScrollPane = new JScrollPane(outfitPanel);

    private final JButton generateButton = new JButton("Generate Outfit");


    public RecommendOutfitView(RecommendOutfitController controller, RecommendOutfitViewModel viewModel) {
        this.controller = controller;
        this.viewModel = viewModel;

        viewModel.addPropertyChangeListener(this);

        setLayout(new BorderLayout(10,10));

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

        JPanel inputPanel = new JPanel(new GridLayout(0,2,10,10));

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
        // Browse Inventory Button: Opens the Browse Inventory screen
        JButton browseButton = new JButton("Browse Inventory");
        logoutPanel.add(browseButton);
        browseButton.addActionListener(event -> {
            viewManagerModel.setState("Browse Inventory");
            viewManagerModel.notifyViewChanged();
        });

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

    public void recommendOutfit() {
        Double budget;
        try{
            budget = budgetInput.getText().isEmpty() ? null : Double.parseDouble(budgetInput.getText());
        } catch (NumberFormatException e){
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

                try{
                    get();
                } catch (Exception e) {
                    Throwable cause = e.getCause() != null
                            ? e.getCause()
                            : e;

                    cause.printStackTrace();

                    JOptionPane.showMessageDialog(
                            RecommendOutfitView.this,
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

        SwingUtilities.invokeLater(()->{
            RecommendOutfitState state =  viewModel.getState();

            outfitPanel.removeAll();

            if(state.getError() !=null){

                JOptionPane.showMessageDialog(this,state.getError());
                outfitPanel.revalidate();
                outfitPanel.repaint();

                return;
            }
            weatherLabel.setText(state.getLocation()+ " | "
                + state.getTemperature() + " | Feels like: "
                + state.getApparentTemperature() + " | "
                +state.getWeatherCondition());

            totalCostLabel.setText("Total cost: "+ state.getTotalCost());


            System.out.println("View received items: " + state.getItems().size());

            for(ClothingItemViewData item : state.getItems()) {
                outfitPanel.add(createItemPanel(item));
            }

            outfitPanel.revalidate();
            outfitPanel.repaint();
        });

    }

    private JPanel createItemPanel(ClothingItemViewData item){
        JPanel panel = new JPanel(new BorderLayout(5,5));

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
        informationPanel.add(new JLabel("Price: " +item.getPrice()));
        informationPanel.add(new JLabel(("Store: " + item.getStoreName())));

        panel.add(imageLabel, BorderLayout.CENTER);
        panel.add(informationPanel, BorderLayout.SOUTH);

        loadImage(item.getImageLink(), imageLabel);
        return panel;
    }

    private void loadImage(String imageLink, JLabel imageLabel){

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

                    if(icon != null){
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

//
//    private void displayRecommendedOutfits(RecommendOutfitState state) {
//        StringBuilder recommendedResults = new StringBuilder();
//        int outfitNumber = 0;
//        if (state.getRecommendedOutfits() == null || state.getRecommendedOutfits().isEmpty()) {
//            recommendedResults.append("No Outfit Found");
//
//        }
//        for (Outfit outfit : state.getRecommendedOutfits()) {
//            outfitNumber++;
//            recommendedResults.append("Outfit ");
//            recommendedResults.append(outfitNumber);
//            recommendedResults.append("\n");
//
//            for(var item : outfit.getItems()) {
//                recommendedResults.append(item.getName());
//                recommendedResults.append("-- $");
//                recommendedResults.append(item.getPrice());
//                recommendedResults.append("\n");
//            }
//            recommendedResults.append("Total Price: $");
//            recommendedResults.append(outfit.getTotalCost());
//            //recommendedResults.append(outfit);
//            recommendedResults.append("\n\n");
//        }
//
//        outfitResults.setText(recommendedResults.toString());
//        outfitResults.setCaretPosition(0);
//    }

}
