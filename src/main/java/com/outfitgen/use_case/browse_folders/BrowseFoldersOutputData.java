package com.outfitgen.use_case.browse_folders;

import java.util.List;

public class BrowseFoldersOutputData {
  private final List<FolderSummaryOutputData> folders;

  public BrowseFoldersOutputData(List<FolderSummaryOutputData> folders) {
    this.folders = folders;
  }

  public List<FolderSummaryOutputData> getFolders() {
    return folders;
  }
}