package com.outfitgen.use_case.browse_folders;

public class BrowseFoldersInteractor implements BrowseFoldersInputBoundary {
    private final BrowseFoldersDataAccessInterface folderDataAccess;
    private final BrowseFoldersOutputBoundary presenter;

    public BrowseFoldersInteractor(BrowseFoldersDataAccessInterface folderDataAccess,
                                   BrowseFoldersOutputBoundary presenter) {
        this.folderDataAccess = folderDataAccess;
        this.presenter = presenter;
    }

    @Override
    public void execute() {
        presenter.prepareSuccessView(new BrowseFoldersOutputData(folderDataAccess.getAllFolders()));
    }
}