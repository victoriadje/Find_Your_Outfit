package com.outfitgen.interface_adapter.browse_folders;

import com.outfitgen.interface_adapter.ViewModel;

public class BrowseFoldersViewModel extends ViewModel<BrowsingState> {
    public static final String VIEW_NAME = "View Folders";

    public BrowseFoldersViewModel() {
        super(VIEW_NAME);
        setState(new BrowsingState());
    }
}
