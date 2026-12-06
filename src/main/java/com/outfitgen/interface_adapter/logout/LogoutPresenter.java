package com.outfitgen.interface_adapter.logout;

import com.outfitgen.interface_adapter.ViewManagerModel;
import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryState;
import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryViewModel;
import com.outfitgen.interface_adapter.logged_in.LoggedInState;
import com.outfitgen.interface_adapter.logged_in.LoggedInViewModel;
import com.outfitgen.interface_adapter.login.LoginState;
import com.outfitgen.interface_adapter.login.LoginViewModel;
import com.outfitgen.use_case.logout.LogoutOutputBoundary;
import com.outfitgen.use_case.logout.LogoutOutputData;

/**
 * The Presenter for the Logout Use Case.
 */
public class LogoutPresenter implements LogoutOutputBoundary {

    private final LoggedInViewModel loggedInViewModel;
    private final ViewManagerModel viewManagerModel;
    private final LoginViewModel loginViewModel;
    private final BrowseInventoryViewModel browseInventoryViewModel;

    public LogoutPresenter(ViewManagerModel viewManagerModel,
                           LoggedInViewModel loggedInViewModel,
                           LoginViewModel loginViewModel, BrowseInventoryViewModel browseInventoryViewModel) {
        this.viewManagerModel = viewManagerModel;
        this.loggedInViewModel = loggedInViewModel;
        this.loginViewModel = loginViewModel;
        this.browseInventoryViewModel = browseInventoryViewModel;
    }

    @Override
    public void prepareSuccessView(LogoutOutputData response) {
        // User is logged out, "logged in" screen shouldn't show their name anymore.
        final LoggedInState loggedInState = loggedInViewModel.getState();
        loggedInState.setUsername("");
        loggedInViewModel.firePropertyChanged();

        // Empty the log in boxes, user has to type in the username and password
        loginViewModel.setState(new LoginState());
        loginViewModel.firePropertyChanged();

        // Picks are autosaved, empty the Browse screen for the next user
        browseInventoryViewModel.setState(new BrowseInventoryState());
        browseInventoryViewModel.firePropertyChanged();

        // Code tells the View Manager to switch to the LoginView.
        this.viewManagerModel.setState(LoginViewModel.VIEW_NAME);
        this.viewManagerModel.notifyViewChanged();
    }
}