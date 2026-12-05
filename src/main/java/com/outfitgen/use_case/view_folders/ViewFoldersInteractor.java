package com.outfitgen.use_case.view_folders;

public class ViewFoldersInteractor implements ViewFoldersInputBoundary {
    private final ViewFoldersDataAccessInterface folderDataAccess;
    private final ViewFoldersOutputBoundary presenter;

    public ViewFoldersInteractor(ViewFoldersDataAccessInterface folderDataAccess,
                                 ViewFoldersOutputBoundary presenter) {
        this.folderDataAccess = folderDataAccess;
        this.presenter = presenter;
    }

    @Override
    public void execute() {
        presenter.prepareSuccessView(new ViewFoldersOutputData(folderDataAccess.getAllFolders()));
    }
}