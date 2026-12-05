package com.outfitgen.interface_adapter.logged_in;

import com.outfitgen.interface_adapter.ViewModel;

/**
 * The View Model for the Logged In View.
 */
public class LoggedInViewModel extends ViewModel<LoggedInState> {

    public static final String VIEW_NAME = "logged in";

    public LoggedInViewModel() {
        super(VIEW_NAME);
        setState(new LoggedInState());
    }
}