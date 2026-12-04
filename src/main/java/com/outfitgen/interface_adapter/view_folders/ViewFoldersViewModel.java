package com.outfitgen.interface_adapter.view_folders;

import com.outfitgen.interface_adapter.ViewModel;

public class ViewFoldersViewModel extends ViewModel<ViewFoldersState> {
    public static final String VIEW_NAME = "View Folders";

    public ViewFoldersViewModel() {
        super(VIEW_NAME);
        setState(new ViewFoldersState());
    }
}
