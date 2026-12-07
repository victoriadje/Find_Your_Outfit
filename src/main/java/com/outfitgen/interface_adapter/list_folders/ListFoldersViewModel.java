package com.outfitgen.interface_adapter.list_folders;

import com.outfitgen.interface_adapter.ViewModel;

public class ListFoldersViewModel extends ViewModel<ListFoldersState> {
    public static final String VIEW_NAME = "View Folders";

    public ListFoldersViewModel() {
        super(VIEW_NAME);
        setState(new ListFoldersState());
    }
}
