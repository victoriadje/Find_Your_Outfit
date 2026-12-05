package com.outfitgen.interface_adapter.browse_inventory;

import java.util.ArrayList;
import java.util.List;

/**
 * Holds the Browse inventory screen state and tells screen when it changes.
 */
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

    /**
     * Adds a screen that gets notified when state changes.
     *
     * @param listener screen to notify
     */
    public void addListener(BrowseInventoryViewModelListener listener) {
        listeners.add(listener);
    }

    /**
     * Tells listener that the state has changed.
     */
    public void notifyStateChanged() {
        for (BrowseInventoryViewModelListener listener : listeners) {
            listener.stateChanged();
        }
    }
}
