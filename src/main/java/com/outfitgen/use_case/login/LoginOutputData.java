package com.outfitgen.use_case.login;

import java.util.List;

public class LoginOutputData {
    private final String username;
    private final List<LoginAutosaveItemOutputData> autosaveItems;

    public LoginOutputData (String user, List<LoginAutosaveItemOutputData> autosaveItems) {
        this.username = user;
        this.autosaveItems = autosaveItems;
    }

    public String getUsername() {

        return username;
    }

    public List<LoginAutosaveItemOutputData> getAutosaveItems() {
        return autosaveItems;
    }
}
