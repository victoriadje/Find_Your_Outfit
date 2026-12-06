package com.outfitgen.interface_adapter.browse_inventory;

import com.outfitgen.interface_adapter.ViewModel;

import java.util.ArrayList;
import java.util.List;

/**
 * Holds the Browse inventory screen state and tells screen when it changes.
 */
public class BrowseInventoryViewModel extends ViewModel<BrowseInventoryState> {
    public static final String VIEW_NAME = "Browse Inventory";

    public BrowseInventoryViewModel() {
        super(VIEW_NAME);
        setState(new BrowseInventoryState());
    }
}