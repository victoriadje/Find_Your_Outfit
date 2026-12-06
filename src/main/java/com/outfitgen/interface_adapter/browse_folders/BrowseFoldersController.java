package com.outfitgen.interface_adapter.browse_folders;

import com.outfitgen.use_case.browse_folders.BrowseFoldersInputBoundary;

public class BrowseFoldersController {
    private final BrowseFoldersInputBoundary interactor;

    public BrowseFoldersController(BrowseFoldersInputBoundary interactor) {
        this.interactor = interactor;
    }

    public void execute() {
        interactor.execute();
    }
}