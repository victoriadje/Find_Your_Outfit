package com.outfitgen.interface_adapter.recommend_fit;

import com.outfitgen.interface_adapter.ViewModel;

public class RecommendFitViewModel extends ViewModel<RecommendFitState> {
    public static final String VIEW_NAME = "Recommend Outfit";
    public RecommendFitViewModel() {
        super(VIEW_NAME);
        setState(new RecommendFitState());
    }
}
