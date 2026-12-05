package com.outfitgen.use_case.logout;

import java.util.List;

/**
 * Data access interface the logout use case uses to autosave a user's choices.
 */
public interface LogoutAutosaveDataAccessInterface {

    /**
     * Saves the ids of the items in My Outfit for this user.
     *
     * @param username of the user
     * @param itemIds ids of the item in their unsaved outfit
     */
    void saveDraft(String username, List<String> itemIds);
}
