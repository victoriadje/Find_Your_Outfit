package com.outfitgen.app;

import com.outfitgen.data_access.CSVClothingRepository;
import com.outfitgen.data_access.FileAutosaveDataAccessObject;
import com.outfitgen.data_access.FileFolderDataAccessObject;
import com.outfitgen.data_access.FileSavedOutfitDataAccessObject;
import com.outfitgen.data_access.FileUserDataAccessObject;
import com.outfitgen.data_access.WeatherDataAccessObject;
import com.outfitgen.entity.FolderFactory;
import com.outfitgen.entity.UserFactory;
import com.outfitgen.interface_adapter.ViewManagerModel;
import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryController;
import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryPresenter;
import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryViewModel;
import com.outfitgen.interface_adapter.handpick_outfit.HandpickOutfitController;
import com.outfitgen.interface_adapter.handpick_outfit.HandpickOutfitPresenter;
import com.outfitgen.interface_adapter.logged_in.LoggedInViewModel;
import com.outfitgen.interface_adapter.login.LoginController;
import com.outfitgen.interface_adapter.login.LoginPresenter;
import com.outfitgen.interface_adapter.login.LoginViewModel;
import com.outfitgen.interface_adapter.logout.LogoutController;
import com.outfitgen.interface_adapter.logout.LogoutPresenter;
import com.outfitgen.interface_adapter.recommend_fit.RecommendFitController;
import com.outfitgen.interface_adapter.recommend_fit.RecommendFitPresenter;
import com.outfitgen.interface_adapter.recommend_fit.RecommendFitViewModel;
import com.outfitgen.interface_adapter.save_outfit.SaveOutfitController;
import com.outfitgen.interface_adapter.save_outfit.SaveOutfitPresenter;
import com.outfitgen.interface_adapter.save_to_folder.SaveToFolderController;
import com.outfitgen.interface_adapter.save_to_folder.SaveToFolderPresenter;
import com.outfitgen.interface_adapter.save_to_folder.SaveToFolderViewModel;
import com.outfitgen.interface_adapter.signup.SignupController;
import com.outfitgen.interface_adapter.signup.SignupPresenter;
import com.outfitgen.interface_adapter.signup.SignupViewModel;
import com.outfitgen.interface_adapter.browse_folders.BrowseFoldersController;
import com.outfitgen.interface_adapter.browse_folders.BrowseFoldersPresenter;
import com.outfitgen.interface_adapter.browse_folders.BrowseFoldersViewModel;
import com.outfitgen.use_case.browse_inventory.BrowseInventoryInputBoundary;
import com.outfitgen.use_case.browse_inventory.BrowseInventoryInteractor;
import com.outfitgen.use_case.browse_inventory.BrowseInventoryOutputBoundary;
import com.outfitgen.use_case.handpick_outfit.HandpickOutfitInputBoundary;
import com.outfitgen.use_case.handpick_outfit.HandpickOutfitInteractor;
import com.outfitgen.use_case.handpick_outfit.HandpickOutfitOutputBoundary;
import com.outfitgen.use_case.login.LoginInputBoundary;
import com.outfitgen.use_case.login.LoginInteractor;
import com.outfitgen.use_case.login.LoginOutputBoundary;
import com.outfitgen.use_case.logout.LogoutInputBoundary;
import com.outfitgen.use_case.logout.LogoutInteractor;
import com.outfitgen.use_case.logout.LogoutOutputBoundary;
import com.outfitgen.use_case.recommend_fit.RecommendFitDataAccessInterface;
import com.outfitgen.use_case.recommend_fit.RecommendFitInputBoundary;
import com.outfitgen.use_case.recommend_fit.RecommendFitInteractor;
import com.outfitgen.use_case.recommend_fit.RecommendFitOutputBoundary;
import com.outfitgen.use_case.recommend_fit.RecommendationType;
import com.outfitgen.use_case.recommend_fit.WeatherDataAccessInterface;
import com.outfitgen.use_case.recommend_fit.strategy.CheapestFitStrategy;
import com.outfitgen.use_case.recommend_fit.strategy.FitGenerationStrategy;
import com.outfitgen.use_case.recommend_fit.strategy.RandomFitStrategy;
import com.outfitgen.use_case.save_outfit.SaveOutfitInputBoundary;
import com.outfitgen.use_case.save_outfit.SaveOutfitInteractor;
import com.outfitgen.use_case.save_outfit.SaveOutfitOutputBoundary;
import com.outfitgen.use_case.save_to_folder.SaveToFolderInputBoundary;
import com.outfitgen.use_case.save_to_folder.SaveToFolderInteractor;
import com.outfitgen.use_case.save_to_folder.SaveToFolderOutputBoundary;
import com.outfitgen.use_case.signup.SignupInputBoundary;
import com.outfitgen.use_case.signup.SignupInteractor;
import com.outfitgen.use_case.signup.SignupOutputBoundary;
import com.outfitgen.use_case.browse_folders.BrowseFoldersInputBoundary;
import com.outfitgen.use_case.browse_folders.BrowseFoldersInteractor;
import com.outfitgen.use_case.browse_folders.BrowseFoldersOutputBoundary;
import com.outfitgen.view.BrowseInventoryView;
import com.outfitgen.view.FoldersMenuView;
import com.outfitgen.view.LoggedInView;
import com.outfitgen.view.LoginView;
import com.outfitgen.view.RecommendFitView;
import com.outfitgen.view.SaveToFolderView;
import com.outfitgen.view.SignupView;
import com.outfitgen.view.BrowseFoldersView;
import com.outfitgen.view.ViewManager;

import javax.swing.*;
import java.awt.*;
import java.util.Map;
import java.util.Random;

public class AppBuilder {
  private final JPanel cardPanel = new JPanel();
  private final CardLayout cardLayout = new CardLayout();

  private final UserFactory userFactory = new UserFactory();

  private final ViewManagerModel viewManagerModel = new ViewManagerModel();
  private final ViewManager viewManager = new ViewManager(cardPanel, cardLayout, viewManagerModel);

  // Data access objects
  private final FileUserDataAccessObject userDataAccessObject = new FileUserDataAccessObject("users.csv", userFactory);
  private final RecommendFitDataAccessInterface clothingDAO;
  private final WeatherDataAccessInterface weatherDAO;
  private final FolderFactory folderFactory = new FolderFactory();
  private final FileFolderDataAccessObject folderDataAccessObject;
  private final CSVClothingRepository inventoryDAO;
  private final FileSavedOutfitDataAccessObject savedOutfitDAO;
  private final FileAutosaveDataAccessObject autosaveDAO;

  //SignUp
  private SignupView signupView;
  private SignupViewModel signupViewModel;
  //Login
  private LoginView loginView;
  private LoginViewModel loginViewModel;
  //Logged in
  private LoggedInView loggedInView;
  private LoggedInViewModel loggedInViewModel;
  //Recommend Outfit
  private RecommendFitView recommendFitView;
  private RecommendFitViewModel recommendFitViewModel;
  private RecommendFitController recommendController;
  //Logout
  private LogoutController logoutController;
  //Save To Folder
  private SaveToFolderView saveToFolderView;
  private SaveToFolderViewModel saveToFolderViewModel;
  private SaveToFolderController saveToFolderController;
  //Browse Inventory + Save Outfit
  private BrowseInventoryView browseInventoryView;
  private final BrowseInventoryViewModel browseInventoryViewModel = new BrowseInventoryViewModel();

  public AppBuilder() {
    cardPanel.setLayout(cardLayout);

    clothingDAO = new CSVClothingRepository("src/main/java/com/outfitgen/data_access/SavedRepository");

    weatherDAO = new WeatherDataAccessObject();

//        folderDataAccessObject = new FileFolderDataAccessObject("folders.csv", folderFactory, clothingDAO);
    inventoryDAO = new CSVClothingRepository("src/main/java/com/outfitgen/data_access/SavedRepository");

    folderDataAccessObject = new FileFolderDataAccessObject("folders.csv", folderFactory, inventoryDAO);
    savedOutfitDAO = new FileSavedOutfitDataAccessObject("saved_outfits.csv", inventoryDAO);

    autosaveDAO = new FileAutosaveDataAccessObject("autosave.csv", inventoryDAO);
  }

  public AppBuilder addSignupView() {

    signupViewModel = new SignupViewModel();

    signupView = new SignupView(signupViewModel);

    cardPanel.add(signupView, SignupViewModel.VIEW_NAME);

    return this;
  }

  public AppBuilder addLoginView() {

    loginViewModel = new LoginViewModel();
    loginView = new LoginView(loginViewModel);

    cardPanel.add(loginView, LoginViewModel.VIEW_NAME);

    return this;
  }

  public AppBuilder addLoggedInView() {

    loggedInViewModel = new LoggedInViewModel();
    loggedInView = new LoggedInView(loggedInViewModel);

    cardPanel.add(loggedInView, LoggedInViewModel.VIEW_NAME);

    return this;
  }

  public AppBuilder addRecommendOutfitView() {

    recommendFitViewModel = new RecommendFitViewModel();

    return this;
  }

  public AppBuilder addSignupUseCase() {
    final SignupOutputBoundary signupOutputBoundary = new SignupPresenter(viewManagerModel,
        signupViewModel, loginViewModel);

    final SignupInputBoundary userSignupInteractor = new SignupInteractor(
        userDataAccessObject, signupOutputBoundary, userFactory);

    SignupController controller = new SignupController(userSignupInteractor);

    signupView.setSignupController(controller);

    return this;
  }

  public AppBuilder addLoginUseCase() {
    final LoginOutputBoundary loginOutputBoundary =
        new LoginPresenter(viewManagerModel,
            loggedInViewModel, loginViewModel, browseInventoryViewModel);
    final LoginInputBoundary loginInteractor = new LoginInteractor(
        userDataAccessObject, autosaveDAO, loginOutputBoundary);

    LoginController loginController = new LoginController(loginInteractor);

    loginView.setLoginController(loginController);

    return this;
  }

  /**
   * Adds the Logout Use Case to the application.
   *
   * @return this builder
   */
  public AppBuilder addLogoutUseCase() {
    final LogoutOutputBoundary logoutOutputBoundary = new LogoutPresenter(viewManagerModel,
        loggedInViewModel, loginViewModel, browseInventoryViewModel);

    final LogoutInputBoundary logoutInteractor =
        new LogoutInteractor(userDataAccessObject, autosaveDAO, logoutOutputBoundary);

    logoutController = new LogoutController(logoutInteractor);
    loggedInView.setLogoutController(logoutController);

    return this;
  }

  // Connect the recommend outfit use case
  public AppBuilder addRecommendOutfitUseCase() {
    final RecommendFitOutputBoundary presenter = new RecommendFitPresenter(recommendFitViewModel);
    Map<RecommendationType, FitGenerationStrategy> strategies =
        Map.of(
            RecommendationType.RANDOM,
            new RandomFitStrategy(new Random()),

            RecommendationType.CHEAPEST,
            new CheapestFitStrategy()

//                        RecommendationType.BEST_MATCH,
//                        new BestMatchFitStrategy()
        );
    final RecommendFitInputBoundary recommendFitInteractor = new RecommendFitInteractor(clothingDAO,
        weatherDAO,
        presenter,
        strategies) {

    };

    recommendController = new RecommendFitController(recommendFitInteractor);

    recommendFitView = new RecommendFitView(recommendController, recommendFitViewModel);

    // Log Out button on the Recommend Outfit screen (users land here after logging in).
    recommendFitView.setLogoutController(logoutController);
    cardPanel.add(recommendFitView, com.outfitgen.interface_adapter.recommend_fit.RecommendFitViewModel.VIEW_NAME);

    return this;
  }

  public AppBuilder addSaveToFolderView() {

    saveToFolderViewModel = new SaveToFolderViewModel();
    return this;
  }


  // Connect the view folders use case and the Folders menu screen
  public AppBuilder addFoldersUseCase() {
    final BrowseFoldersViewModel browseFoldersViewModel = new BrowseFoldersViewModel();

    final BrowseFoldersOutputBoundary presenter = new BrowseFoldersPresenter(browseFoldersViewModel);
    final BrowseFoldersInputBoundary interactor = new BrowseFoldersInteractor(folderDataAccessObject, presenter);
    final BrowseFoldersController controller = new BrowseFoldersController(interactor);

    cardPanel.add(new FoldersMenuView(viewManagerModel, controller), FoldersMenuView.VIEW_NAME);
    cardPanel.add(new BrowseFoldersView(browseFoldersViewModel, viewManagerModel,
        saveToFolderController, saveToFolderViewModel), BrowseFoldersViewModel.VIEW_NAME);

    // The generated outfit screen's Save to folder button opens that folder list.
    recommendFitView.setViewFoldersController(controller);
    recommendFitView.setViewFoldersViewModel(browseFoldersViewModel);

    // The handpick screen's Save to folder button opens the same folder list
    browseInventoryView.setViewFoldersController(controller);
    browseInventoryView.setViewFoldersViewModel(browseFoldersViewModel);
    return this;
  }

  // Connect the save to folder use case
  public AppBuilder addSaveToFolderUseCase() {
    final SaveToFolderOutputBoundary presenter = new SaveToFolderPresenter(saveToFolderViewModel);

    final SaveToFolderInputBoundary saveToFolderInteractor = new SaveToFolderInteractor(
        folderDataAccessObject, presenter, folderFactory);

    saveToFolderController = new SaveToFolderController(saveToFolderInteractor);

    saveToFolderView = new SaveToFolderView(saveToFolderController, saveToFolderViewModel);
    saveToFolderView.setViewManagerModel(viewManagerModel);

    cardPanel.add(saveToFolderView, SaveToFolderViewModel.VIEW_NAME);
    return this;
  }

  // Connect the browse inventory and save outfit use cases (same screen)
  public AppBuilder addBrowseInventoryUseCase() {
    browseInventoryView = new BrowseInventoryView(browseInventoryViewModel, loggedInViewModel, viewManagerModel);

    final BrowseInventoryOutputBoundary browsePresenter = new BrowseInventoryPresenter(browseInventoryViewModel);
    final BrowseInventoryInputBoundary browseInteractor = new BrowseInventoryInteractor(inventoryDAO, browsePresenter);
    browseInventoryView.setBrowseController(new BrowseInventoryController(browseInteractor));

    final SaveOutfitOutputBoundary savePresenter = new SaveOutfitPresenter(browseInventoryViewModel);
    final SaveOutfitInputBoundary saveInteractor = new SaveOutfitInteractor(savedOutfitDAO, savePresenter);
    browseInventoryView.setSaveController(new SaveOutfitController(saveInteractor));

    recommendFitView.setViewManagerModel(viewManagerModel);
    recommendFitView.setBrowseInventoryViewModel(browseInventoryViewModel);
    cardPanel.add(browseInventoryView, BrowseInventoryViewModel.VIEW_NAME);

    final HandpickOutfitOutputBoundary handpickPresenter = new HandpickOutfitPresenter(browseInventoryViewModel);
    final HandpickOutfitInputBoundary handpickInteractor = new HandpickOutfitInteractor(inventoryDAO,
        handpickPresenter);
    browseInventoryView.setHandpickController(new HandpickOutfitController(handpickInteractor));
    return this;
  }

  public JFrame build() {

    final JFrame application = new JFrame("Find Your Outfit");

    application.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

    application.add(cardPanel);

    viewManagerModel.setState(SignupViewModel.VIEW_NAME);
    viewManagerModel.notifyViewChanged();

    return application;
  }
}