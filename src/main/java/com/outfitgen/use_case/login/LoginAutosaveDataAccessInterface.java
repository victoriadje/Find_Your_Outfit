package com.outfitgen.use_case.login;

import com.outfitgen.entity.ClothingItems;
import java.util.List;

/**
 * Data access interface the login use case uses to load a user's autosaved picks.
 */
public interface LoginAutosaveDataAccessInterface {

    /**
     * Gets the items this user had in My Outfit when they last logged out.
     *
     * @param username user's username
     * @return autosaved items, can return nothing if user did not have anything in saved
     */
    List<ClothingItems> getAutosaveItems(String username);
}