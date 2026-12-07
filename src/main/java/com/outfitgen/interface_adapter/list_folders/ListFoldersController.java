package com.outfitgen.interface_adapter.list_folders;

import com.outfitgen.use_case.list_folders.ListFoldersInputBoundary;

public class ListFoldersController {
    private final ListFoldersInputBoundary interactor;

    public ListFoldersController(ListFoldersInputBoundary interactor) {
        this.interactor = interactor;
    }

    public void execute() {
        interactor.execute();
    }
}