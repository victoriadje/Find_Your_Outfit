package com.outfitgen.interface_adapter.save_to_folder;

import com.outfitgen.interface_adapter.ViewModel;

public class SaveToFolderViewModel extends ViewModel<SavingState> {
  public static final String VIEW_NAME = "Save To Folder";
  public static final String TITLE_NAME = "Save Outfit to Folder";
  public static final String FOLDER_NAME = "Folder name";
  public static final String DESCRIPTION_LABEL = "Description";
  public static final String SAVE_BUTTON = "Save to Folder";

  public SaveToFolderViewModel() {
    super(VIEW_NAME);
    setState(new SavingState());
  }
}