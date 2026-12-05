package com.outfitgen.interface_adapter.login;

import com.outfitgen.interface_adapter.ViewModel;

/**
 * The View Model for the Login View.
 */
public class LoginViewModel extends ViewModel<LoginState> {

    public static final String VIEW_NAME = "log in";

    public  LoginViewModel() {
        super(VIEW_NAME);
        setState(new LoginState());
    }
}