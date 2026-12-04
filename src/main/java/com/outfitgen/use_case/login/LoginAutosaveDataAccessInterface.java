package com.outfitgen.use_case.login;

import com.outfitgen.entity.ClothingItems;

import java.util.List;

public interface LoginAutosaveDataAccessInterface {
    List<ClothingItems> getAutosaveItems(String username);
}