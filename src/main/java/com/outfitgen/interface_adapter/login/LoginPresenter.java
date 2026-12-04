package com.outfitgen.interface_adapter.login;

import com.outfitgen.interface_adapter.ViewManagerModel;
import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryDisplayItem;
import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryState;
import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryViewModel;
import com.outfitgen.interface_adapter.logged_in.LoggedInState;
import com.outfitgen.interface_adapter.logged_in.LoggedInViewModel;
import com.outfitgen.interface_adapter.recommend_outfit.RecommendOutfitViewModel;
import com.outfitgen.use_case.login.LoginAutosaveItemOutputData;
import com.outfitgen.use_case.login.LoginOutputBoundary;
import com.outfitgen.use_case.login.LoginOutputData;
import com.outfitgen.interface_adapter.signup.SignupViewModel;

import java.util.List;
import java.util.ArrayList;
import java.util.Locale;

/**
 * The Presenter for the Login Use Case.
 */
public class LoginPresenter implements LoginOutputBoundary {

    private final LoginViewModel loginViewModel;
    private final LoggedInViewModel loggedInViewModel;
    private final ViewManagerModel viewManagerModel;
    private final BrowseInventoryViewModel browseInventoryViewModel;

    public LoginPresenter(ViewManagerModel viewManagerModel,
                          LoggedInViewModel loggedInViewModel,
                          LoginViewModel loginViewModel,
                          BrowseInventoryViewModel browseInventoryViewModel) {
        this.viewManagerModel = viewManagerModel;
        this.loggedInViewModel = loggedInViewModel;
        this.loginViewModel = loginViewModel;
        this.browseInventoryViewModel = browseInventoryViewModel;
    }


    @Override
    public void prepareSuccessView(LoginOutputData response) {
        // On success, update the loggedInViewModel's state
        final LoggedInState loggedInState = loggedInViewModel.getState();
        loggedInState.setUsername(response.getUsername());
        this.loggedInViewModel.notifyStateChanged();

        // and clear everything from the LoginViewModel's state
        this.loginViewModel.setState(new LoginState());
        this.loginViewModel.notifyStateChanged();

        // Put user's autosaved picks back to My Outfit
        List<BrowseInventoryDisplayItem> picked = new ArrayList<>();
        for (LoginAutosaveItemOutputData item : response.getAutosaveItems()) {
            String price = String.format(Locale.CANADA, "$%.2f", item.getPrice());
            picked.add(new BrowseInventoryDisplayItem(item.getId(), item.getName(), item.getType(),
                    item.getStyle(), price, item.getStoreName(), item.getImageLink()));
        }
        BrowseInventoryState browseState = new BrowseInventoryState();
        browseState.setSelectedItems(picked);
        browseInventoryViewModel.setState(browseState);
        browseInventoryViewModel.notifyStateChanged();

        // switch to the logged in view
        this.viewManagerModel.setState(RecommendOutfitViewModel.VIEW_NAME);
        this.viewManagerModel.notifyViewChanged();
    }

    @Override
    public void prepareFailView(String error) {
        final LoginState loginState = loginViewModel.getState();
        loginState.setLoginError(error);
        loginViewModel.notifyStateChanged();
    }

    @Override
    public void switchToSignupView() {
        viewManagerModel.setState(SignupViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();
    }
}