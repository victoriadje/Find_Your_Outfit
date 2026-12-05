package com.outfitgen.use_case.logout;

import java.util.List;

/**
 * Input data for the logout use case (unsaved items).
 */
public class LogoutInputData {
    private final List<String> autosaveItemIds;

    /**
     * Stores the ids of the unsaved items.
     *
     * @param autosaveItemIds ids of picked but unsaved items
     */
    public LogoutInputData(List<String> autosaveItemIds) {
        this.autosaveItemIds = autosaveItemIds;
    }

    public List<String> getAutosaveItemIds() {
        return autosaveItemIds;
    }
}
