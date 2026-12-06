package com.outfitgen.interface_adapter.signup;

import com.outfitgen.interface_adapter.ViewManagerModel;
import com.outfitgen.interface_adapter.login.LoginState;
import com.outfitgen.interface_adapter.login.LoginViewModel;
import com.outfitgen.use_case.signup.SignupOutputBoundary;
import com.outfitgen.use_case.signup.SignupOutputData;

/**
 * The Presenter for the Signup Use Case.
 */
public class SignupPresenter implements SignupOutputBoundary {

    private final SignupViewModel signupViewModel;
    private final LoginViewModel loginViewModel;
    private final ViewManagerModel viewManagerModel;

    public SignupPresenter(ViewManagerModel viewManagerModel,
                           SignupViewModel signupViewModel,
                           LoginViewModel loginViewModel) {
        this.viewManagerModel = viewManagerModel;
        this.signupViewModel = signupViewModel;
        this.loginViewModel = loginViewModel;
    }

    @Override
    public void prepareSuccessView(SignupOutputData response) {

        // Reset login fields
        loginViewModel.setState(new LoginState());
        loginViewModel.firePropertyChanged();

        // Reset signup fields
        signupViewModel.setState(new SignupState());
        signupViewModel.firePropertyChanged();

        //Navigste login screen
        viewManagerModel.setState(LoginViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();
    }

    @Override
    public void prepareFailView(String error) {
        final SignupState signupState = signupViewModel.getState();

        signupState.setUsernameError(error);

        signupViewModel.setState(signupState);
        signupViewModel.firePropertyChanged();
    }

    @Override
    public void switchToLoginView() {
        viewManagerModel.setState(LoginViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();
    }
}