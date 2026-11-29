package com.outfitgen.interface_adapter.save_preferences;

import com.outfitgen.interface_adapter.recommend_outfit.ViewModel;

public class SaveToFolderViewModel extends ViewModel<SaveToFolderState> {
    public static final String VIEW_NAME = "Save To Folder";
    public static final String titleLabel = "Save Outfit to Folder";
    public static final String folderNameLabel = "Folder name";
    public static final String descriptionLabel = "Description";
    public static final String saveButton = "Save to Folder";

    public SaveToFolderViewModel() {
        super(VIEW_NAME);
        setState(new SaveToFolderState());
    }
}