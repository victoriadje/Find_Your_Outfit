package com.outfitgen.use_case.login;

import com.outfitgen.entity.ClothingItems;
import com.outfitgen.entity.User;

import java.util.ArrayList;
import java.util.List;

/**
 * The Login Interactor.
 */
public class LoginInteractor implements LoginInputBoundary {
    private final LoginUserDataAccessInterface userDataAccessObject;
    private final LoginAutosaveDataAccessInterface autosaveDataAccessObject;
    private final LoginOutputBoundary loginPresenter;

    public LoginInteractor(LoginUserDataAccessInterface userDataAccessInterface,
                           LoginAutosaveDataAccessInterface autosaveDataAccessObject,
                           LoginOutputBoundary loginOutputBoundary) {
        this.userDataAccessObject = userDataAccessInterface;
        this.autosaveDataAccessObject = autosaveDataAccessObject;
        this.loginPresenter = loginOutputBoundary;
    }

    @Override
    public void execute(LoginInputData loginInputData) {
        final String username = loginInputData.getUsername();
        final String password = loginInputData.getPassword();
        if (!userDataAccessObject.existsByName(username)) {
            loginPresenter.prepareFailView(username + ": Account does not exist.");
        }
        else {
            final String pwd = userDataAccessObject.get(username).getPassword();
            if (!password.equals(pwd)) {
                loginPresenter.prepareFailView("Incorrect password for \"" + username + "\".");
            }
            else {
                final User user = userDataAccessObject.get(loginInputData.getUsername());
                userDataAccessObject.setCurrentUsername(username);
                // User's autosave picks as pain data
                List<LoginAutosaveItemOutputData> autosaveItems = new ArrayList<>();
                for (ClothingItems item : autosaveDataAccessObject.getAutosaveItems(username)) {
                    autosaveItems.add(new LoginAutosaveItemOutputData(item.getId(), item.getName(),
                            item.getType(), item.getStyle(), item.getPrice(),
                            item.getStoreName(), item.getImageLink()));
                }

                final LoginOutputData loginOutputData = new LoginOutputData(user.getName(), autosaveItems);
                loginPresenter.prepareSuccessView(loginOutputData);
            }
        }
    }

    @Override
    public void switchToSignupView() {
        loginPresenter.switchToSignupView();
    }
}