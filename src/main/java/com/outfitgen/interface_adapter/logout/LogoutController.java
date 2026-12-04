package com.outfitgen.interface_adapter.logout;

import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryDisplayItem;
import com.outfitgen.interface_adapter.browse_inventory.BrowseInventoryViewModel;
import com.outfitgen.use_case.logout.LogoutInputBoundary;
import com.outfitgen.use_case.logout.LogoutInputData;

import java.util.ArrayList;
import java.util.List;

/**
 * The controller for the Logout Use Case.
 */
public class LogoutController {
    private final LogoutInputBoundary logoutUseCaseInteractor;

    public LogoutController(LogoutInputBoundary logoutUseCaseInteractor) {
        this.logoutUseCaseInteractor = logoutUseCaseInteractor;
    }

    /**
     * Executes the Logout Use Case.
     */
    public void execute(List<String> autosaveItemIds) {
        logoutUseCaseInteractor.execute(new LogoutInputData(autosaveItemIds));
    }
}