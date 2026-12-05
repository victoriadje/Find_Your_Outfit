package com.outfitgen.interface_adapter.view_folders;

import com.outfitgen.use_case.view_folders.ViewFoldersInputBoundary;

public class ViewFoldersController {
    private final ViewFoldersInputBoundary interactor;

    public ViewFoldersController(ViewFoldersInputBoundary interactor) {
        this.interactor = interactor;
    }

    public void execute() {
        interactor.execute();
    }
}