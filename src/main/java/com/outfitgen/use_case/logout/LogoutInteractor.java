package com.outfitgen.use_case.logout;

/**
 * The Logout Interactor.
 */
public class LogoutInteractor implements LogoutInputBoundary {
    private LogoutUserDataAccessInterface userDataAccessObject;
    private LogoutAutosaveDataAccessInterface autosaveDataAccessInterface;
    private LogoutOutputBoundary logoutPresenter;

    public LogoutInteractor(LogoutUserDataAccessInterface userDataAccessInterface,
                            LogoutAutosaveDataAccessInterface autosaveDataAccessInterface,
                            LogoutOutputBoundary logoutOutputBoundary) {
        this.userDataAccessObject = userDataAccessInterface;
        this.autosaveDataAccessInterface = autosaveDataAccessInterface;
        this.logoutPresenter = logoutOutputBoundary;

    }

    @Override
    public void execute(LogoutInputData inputData) {
        final String username = userDataAccessObject.getCurrentUsername();
        userDataAccessObject.saveChanges(username);
        autosaveDataAccessInterface.saveDraft(username, inputData.getAutosaveItemIds());
        userDataAccessObject.setCurrentUsername(null);
        final LogoutOutputData logoutOutputData = new LogoutOutputData(username);
        logoutPresenter.prepareSuccessView(logoutOutputData);
    }
}