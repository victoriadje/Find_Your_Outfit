package com.outfitgen.interface_adapter.signup;

import com.outfitgen.interface_adapter.ViewModel;

/**
 * The RecommendFitViewModel for the Signup View.
 */
public class SignupViewModel extends ViewModel<SignupState> {

    public static final String VIEW_NAME = "sign up";

    public static final String TITLE_LABEL = "Sign up";
    public static final String USERNAME_LABEL = "Choose username";
    public static final String PASSWORD_LABEL = "Choose password";
    public static final String REPEAT_PASSWORD_LABEL = "Enter password again";

    public static final String SIGNUP_BUTTON_LABEL = "Create account";

    public static final String TO_LOGIN_BUTTON_LABEL = "Go to log in";

    public SignupViewModel() {
        super(VIEW_NAME);
        setState(new SignupState());
    }
}