package com.outfitgen.use_case.recommend_fit;

import com.outfitgen.entity.ClothingItems;
import java.util.List;

public interface RecommendFitDataAccessInterface {
    List<ClothingItems> getAllItems();
    ClothingItems getItemById(String id);
}
