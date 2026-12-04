package com.outfitgen.interface_adapter.browse_inventory;

import java.util.ArrayList;
import java.util.List;

public class BrowseInventoryViewModel {
    public static final String VIEW_NAME = "Browse Inventory";

    private final List<BrowseInventoryViewModelListener> listeners = new ArrayList<>();
    private BrowseInventoryState state = new BrowseInventoryState();

    public BrowseInventoryState getState() {
        return state;
    }

    public void setState(BrowseInventoryState state) {
        this.state = state;
    }

    public void addListener(BrowseInventoryViewModelListener listener) {
        listeners.add(listener);
    }

    public void notifyStateChanged() {
        for (BrowseInventoryViewModelListener listener : listeners) {
            listener.stateChanged();
        }
    }
}
