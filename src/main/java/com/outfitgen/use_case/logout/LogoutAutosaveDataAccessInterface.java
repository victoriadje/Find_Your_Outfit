package com.outfitgen.use_case.logout;

import java.util.List;

public interface LogoutAutosaveDataAccessInterface {
    void saveDraft(String username, List<String> itemIds) ;
}
