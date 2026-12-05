package com.outfitgen.interface_adapter.browse_inventory;

/**
 * Interface that wants to know when Browse inventory state changes.
 */
public interface BrowseInventoryViewModelListener {
    /**
     * Called when Browse inventory state changes.
     */
    void stateChanged();
}
