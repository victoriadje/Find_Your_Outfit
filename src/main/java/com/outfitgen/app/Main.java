package com.outfitgen.app;

import javax.swing.*;

public class Main {
//test
    public static void main(String[] args) {

        SwingUtilities.invokeLater(()-> {

            AppBuilder appBuilder = new AppBuilder();

            JFrame application = appBuilder
                    .addLoginView()
                    .addSignupView()
                    .addLoggedInView()
                    .addRecommendOutfitView()
                    .addSaveToFolderView()
                    .addSignupUseCase()
                    .addLoginUseCase()
                    .addLogoutUseCase()
                    .addRecommendOutfitUseCase()
                    .addSaveToFolderUseCase()
                    .addBrowseInventoryUseCase()
                    .addFoldersUseCase()
                    .build();

            application.pack();
            application.setLocationRelativeTo(null);
            application.setVisible(true);
        });
    }
}

