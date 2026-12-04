package com.outfitgen.use_case.logout;

import java.util.List;

public class LogoutInputData {
    private final List<String> autosaveItemIds;

    public LogoutInputData(List<String> autosaveItemIds) {
        this.autosaveItemIds= autosaveItemIds;
    }

    public List<String> getAutosaveItemIds() {
        return autosaveItemIds;
    }
}
