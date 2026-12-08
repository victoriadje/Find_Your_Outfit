package com.outfitgen.interface_adapter.browse_folders;

import java.util.List;

/**
 * Data needed to display one folder
 */
public class BrowsingDisplayData {
  private final String name;
  private final String description;
  private final List<String> outfits;

  public BrowsingDisplayData(String name, String description, List<String> outfits) {
    this.name = name;
    this.description = description;
    this.outfits = outfits;
  }

  public String getName() {
    return name;
  }

  public String getDescription() {
    return description;
  }

  // TODO: displlay as a vision board
  public List<String> getOutfits() {
    return outfits;
  }
}
