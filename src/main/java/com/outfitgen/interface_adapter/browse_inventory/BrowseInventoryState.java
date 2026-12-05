package com.outfitgen.interface_adapter.browse_inventory;

import java.util.ArrayList;
import java.util.List;

/**
 * Holds everything Browse Inventory screen needs to remember.
 */
public class BrowseInventoryState {
    private List<BrowseInventoryDisplayItem> items = new ArrayList<>();
    private List<BrowseInventoryDisplayItem> selectedItems = new ArrayList<>();
    private String message = "";
    private String error = "";

    /**
     * Gets the list of items that matched the user's filters.
     *
     * @return list of items to show on screen
     */
    public List<BrowseInventoryDisplayItem> getItems() {
        return items;
    }

    /**
     * Replaces the items shown on screen with new filter results.
     * Makes a copy of the given list and stores it in this class's list.
     *
     * @param items the new list of items to show
     */
    public void setItems(List<BrowseInventoryDisplayItem> items) {

        this.items = new ArrayList<>(items);
    }

    /**
     * Helper function: goes through items in My Outfit and makes a list of the items ids.
     * Used in autosaving when user logs out.
     *
     * @return list of ids of the items.
     */
    public List<String> getSelectedItemIds() {
        List<String> ids = new ArrayList<>();
        for (BrowseInventoryDisplayItem item : selectedItems) {
            ids.add(item.getId());
        }
        return ids;
    }

    /**
     * Gets the items the user picked for their outfit.
     *
     * @return the list of selected items
     */
    public List<BrowseInventoryDisplayItem> getSelectedItems() {
        return selectedItems;
    }

    /**
     * Replaces the user's picked items with the given list.
     * Makes a copy of the given list and stores it in this class's list.
     *
     * @param selectedItems the new list of selected items
     */
    public void setSelectedItems(List<BrowseInventoryDisplayItem> selectedItems) {
        this.selectedItems = new ArrayList<>(selectedItems);
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }
}
